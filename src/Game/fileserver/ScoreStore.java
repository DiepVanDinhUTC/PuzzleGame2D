package Game.fileserver;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Reads both the original results and new results tagged with a difficulty. */
public final class ScoreStore {
    public static final String[] LEVELS = {"3x3", "4x4", "5x5", "6x6"};
    public static final String LEGACY = "Kết quả cũ";
    private static final Path RESULTS = Paths.get("KetQua.txt");
    private static final Pattern RANKED = Pattern.compile(
            "^(3x3|4x4|5x5|6x6)\\t(\\d+):([0-5]\\d):([0-5]\\d)\\t(\\d+)$");
    private static final Pattern OLD = Pattern.compile(
            "^(\\d+):([0-5]\\d):([0-5]\\d)\\(s\\)\\s*-\\s*(\\d+)\\s+Clicks$");

    private ScoreStore() { }

    public static synchronized void save(String level, int seconds, int moves) throws IOException {
        if (!isLevel(level) || seconds < 0 || moves < 1) {
            throw new IllegalArgumentException("Kết quả không hợp lệ");
        }
        // Some old copies have no final newline. Keep their last result intact.
        String prefix = "";
        if (Files.exists(RESULTS)) {
            byte[] existing = Files.readAllBytes(RESULTS);
            if (existing.length > 0 && existing[existing.length - 1] != '\n'
                    && existing[existing.length - 1] != '\r') {
                prefix = System.lineSeparator();
            }
        }
        String line = prefix + level + "\t" + formatTime(seconds) + "\t" + moves + System.lineSeparator();
        Files.write(RESULTS, line.getBytes(StandardCharsets.UTF_8),
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public static List<Score> read(String level) throws IOException {
        List<Score> scores = new ArrayList<>();
        if (!Files.exists(RESULTS)) {
            return scores;
        }
        for (String line : Files.readAllLines(RESULTS, StandardCharsets.UTF_8)) {
            Score score = parse(line.replace("\uFEFF", "").trim());
            if (score != null && score.level.equals(level)) {
                scores.add(score);
            }
        }
        scores.sort(Comparator.comparingLong(Score::getSeconds).thenComparingInt(Score::getMoves));
        return scores;
    }

    private static Score parse(String line) {
        Matcher ranked = RANKED.matcher(line);
        Matcher old = OLD.matcher(line);
        try {
            if (ranked.matches()) {
                int moves = Integer.parseInt(ranked.group(5));
                return moves > 0 ? new Score(ranked.group(1), seconds(ranked, 2), moves) : null;
            }
            if (old.matches()) {
                int moves = Integer.parseInt(old.group(4));
                return moves > 0 ? new Score(LEGACY, seconds(old, 1), moves) : null;
            }
        } catch (NumberFormatException | ArithmeticException ignored) {
            // A damaged line must not prevent the other results from being viewed.
        }
        return null;
    }

    private static long seconds(Matcher match, int hoursIndex) {
        long hours = Long.parseLong(match.group(hoursIndex));
        long minutes = Long.parseLong(match.group(hoursIndex + 1));
        long seconds = Long.parseLong(match.group(hoursIndex + 2));
        return Math.addExact(Math.multiplyExact(hours, 3600), minutes * 60 + seconds);
    }

    private static boolean isLevel(String level) {
        for (String candidate : LEVELS) {
            if (candidate.equals(level)) {
                return true;
            }
        }
        return false;
    }

    public static String formatTime(long seconds) {
        return String.format("%02d:%02d:%02d", seconds / 3600, seconds / 60 % 60, seconds % 60);
    }

    public static final class Score {
        private final String level;
        private final long seconds;
        private final int moves;

        private Score(String level, long seconds, int moves) {
            this.level = level;
            this.seconds = seconds;
            this.moves = moves;
        }

        public long getSeconds() { return seconds; }
        public int getMoves() { return moves; }
    }
}
