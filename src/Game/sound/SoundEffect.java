package Game.sound;

import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class SoundEffect {
   Clip clip;

   public void setFile(String soundFile) {
      try {
         File file = new File(soundFile);
         AudioInputStream Au = AudioSystem.getAudioInputStream(file);
         this.clip = AudioSystem.getClip();
         this.clip.open(Au);
      } catch (Exception var4) {
      }

   }

   public void play() {
      this.clip.start();
   }

   public void loop() {
      this.clip.loop(-1);
   }

   public void Stopsound() {
      this.clip.stop();
   }
}
