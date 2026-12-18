package Game.view;

import Game.fileserver.ScoreStore;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.io.IOException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class LeaderboardDialog extends JDialog {
    public LeaderboardDialog(JFrame owner, String selectedLevel) {
        super(owner, "Bảng xếp hạng", false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        JTabbedPane tabs = new JTabbedPane();
        for (String level : ScoreStore.LEVELS) {
            tabs.addTab(level, createRanking(level));
        }
        tabs.addTab(ScoreStore.LEGACY, createRanking(ScoreStore.LEGACY));
        for (int i = 0; i < ScoreStore.LEVELS.length; i++) {
            if (ScoreStore.LEVELS[i].equals(selectedLevel)) {
                tabs.setSelectedIndex(i);
            }
        }
        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        content.add(new JLabel("Xếp theo thời gian tăng dần, rồi đến số bước."), BorderLayout.NORTH);
        content.add(tabs, BorderLayout.CENTER);
        JButton close = new JButton("Đóng");
        close.addActionListener(e -> dispose());
        JPanel footer = new JPanel();
        footer.add(close);
        content.add(footer, BorderLayout.SOUTH);
        setContentPane(content);
        setMinimumSize(new Dimension(560, 360));
        setSize(650, 450);
        setLocationRelativeTo(owner);
    }

    private JPanel createRanking(String level) {
        DefaultTableModel model = new DefaultTableModel(new String[]{"Hạng", "Thời gian", "Số bước"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        String status;
        try {
            List<ScoreStore.Score> scores = ScoreStore.read(level);
            for (int i = 0; i < scores.size(); i++) {
                ScoreStore.Score score = scores.get(i);
                model.addRow(new Object[]{i + 1, ScoreStore.formatTime(score.getSeconds()), score.getMoves()});
            }
            status = scores.isEmpty() ? "Chưa có kết quả ở mức này. Thắng một ván để ghi thành tích."
                    : scores.size() + " kết quả";
            if (ScoreStore.LEGACY.equals(level)) {
                status = "Kết quả cũ không ghi độ khó nên được giữ riêng ở đây.";
            }
        } catch (IOException ex) {
            status = "Không đọc được kết quả: " + ex.getMessage();
        }
        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.setFillsViewportHeight(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setReorderingAllowed(false);
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        panel.add(new JLabel(status), BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }
}
