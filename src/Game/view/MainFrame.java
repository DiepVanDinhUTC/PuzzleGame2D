package Game.view;

import Game.sound.SoundEffect;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.border.Border;

public class MainFrame extends JFrame implements ActionListener {
   JButton startButton = new JButton("PLAY GAME");
   JButton outButton = new JButton("EXIT");
   private static final long serialVersionUID = 1L;
   Puzzle pz;
   SoundEffect Sound = new SoundEffect();
   String click;

   public MainFrame() {
      this.setTitle("Puzzle Game");
      this.setDefaultCloseOperation(3);
      this.setLocation(100, 100);
      this.setSize(530, 700);
      this.setResizable(true);
      this.setLocationRelativeTo((Component)null);
      this.startButton.setFont(new Font("Time new Roman", 1, 20));
      this.startButton.setBackground(new Color(255, 182, 193));
      this.startButton.setForeground(new Color(248, 248, 255));
      this.startButton.setFocusPainted(false);
      this.startButton.setBorder((Border)null);
      this.startButton.setBorderPainted(false);
      this.startButton.setBounds(181, 560, 150, 50);
      JLabel background = new JLabel(new ImageIcon("anh2.png"));
      background.setSize(530, 700);
      this.add(background);
      background.add(this.startButton);
      this.setIconImage((new ImageIcon("Pic/logo.png")).getImage());
      this.startButton.addActionListener(this);
      this.click = "soundgame2.wav";
   }

   public void actionPerformed(ActionEvent e) {
      if (e.getSource() == this.startButton) {
         this.pz = new Puzzle();
         this.setVisible(false);
         this.Sound.setFile(this.click);
         this.Sound.play();
         this.Sound.loop();
      }

   }
}
