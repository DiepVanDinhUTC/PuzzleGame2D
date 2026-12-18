package Game.view;

import Game.fileserver.wFile;
import Game.sound.SoundEffect;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Insets;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;

public class Puzzle extends JFrame implements ItemListener {
   Color ColorBac = new Color(30, 40, 50);
   Color ColorButton = new Color(255, 255, 255);
   Color ColorText = new Color(0, 0, 0);
   Font FontText = new Font("Arial", 0, 18);
   Font FontTitle = new Font("MV Boli", 1, 25);
   SoundEffect Sound = new SoundEffect();
   JLabel title = new JLabel("PICTURE PUZZLE!!!");
   JLabel timeLabel = new JLabel("00:00:00");
   JPanel jPanel1 = new JPanel();
   JPanel s2Panel = new JPanel();
   JPanel SPanel = new JPanel();
   JPanel mPanel = new JPanel();
   JPanel sPanel = new JPanel();
   JPanel s1Panel = new JPanel();
   JLabel JTextCount = new JLabel();
   JButton ButtonOut = new JButton("OutGame");
   JButton ButtonNew = new JButton("NewGame");
   JButton ButtonRanking = new JButton("Bảng xếp hạng");
   JComboBox<String> ComboBox = new JComboBox<>();
   JTextField field1 = new JTextField();
   Control c;
   private static final long serialVersionUID = 1L;

   public Puzzle() {
      this.setTitle("Puzzle Game");
      this.setSize(950, 750);
      this.setDefaultCloseOperation(3);
      this.setResizable(false);
      this.setLocationRelativeTo((Component)null);
      this.setIconImage((new ImageIcon("Pic/logo.png")).getImage());
      this.mPanel.setLayout(new BorderLayout());
      this.setResizable(false);
      JLabel fJLabel1 = new JLabel("Moves");
      JLabel fJLabel2 = new JLabel("Level");
      JLabel fJLabel3 = new JLabel("Time:");
      this.JTextCount = new JLabel("0");
      this.title.setFont(this.FontTitle);
      this.timeLabel.setFont(this.FontText);
      this.JTextCount.setFont(this.FontText);
      fJLabel1.setFont(this.FontText);
      fJLabel2.setFont(this.FontText);
      fJLabel3.setFont(this.FontText);
      Color ColorLabelText = new Color(255, 255, 255);
      fJLabel1.setForeground(ColorLabelText);
      fJLabel2.setForeground(ColorLabelText);
      fJLabel3.setForeground(ColorLabelText);
      this.ButtonNew.setFont(this.FontText);
      this.ButtonOut.setFont(this.FontText);
      this.jPanel1.setBorder((Border)null);
      FlowLayout flowLayout = new FlowLayout();
      flowLayout.setAlignment(1);
      flowLayout.setHgap(30);
      flowLayout.setVgap(10);
      this.sPanel.setLayout(flowLayout);
      this.sPanel.add(fJLabel3);
      this.sPanel.add(this.timeLabel);
      Color ColorTimer = new Color(0, 255, 200);
      this.timeLabel.setForeground(ColorTimer);
      this.s1Panel.setLayout(flowLayout);
      this.s1Panel.add(fJLabel2);
      this.s1Panel.add(this.ComboBox);
      this.s1Panel.add(fJLabel1);
      this.s1Panel.add(this.JTextCount);
      Color ColorMove = new Color(0, 255, 200);
      this.JTextCount.setForeground(ColorMove);
      this.s2Panel.setLayout(flowLayout);
      this.s2Panel.add(this.ButtonNew);
      this.s2Panel.add(this.ButtonOut);
      BoxLayout boxlayout = new BoxLayout(this.SPanel, 1);
      this.SPanel.setLayout(boxlayout);
      this.SPanel.setBorder(new EmptyBorder(new Insets(20, 20, 20, 20)));
      this.SPanel.add(this.sPanel);
      this.SPanel.add(this.s1Panel);
      this.SPanel.add(this.s2Panel);
      this.title.setHorizontalAlignment(0);
      this.timeLabel.setHorizontalAlignment(0);
      this.SPanel.setBorder(new EmptyBorder(new Insets(20, 20, 20, 20)));
      this.title.setBorder(new EmptyBorder(new Insets(20, 20, 20, 20)));
      this.sPanel.setBackground(this.ColorBac);
      this.s1Panel.setBackground(this.ColorBac);
      this.s2Panel.setBackground(this.ColorBac);
      this.SPanel.setBackground(this.ColorBac);
      this.mPanel.setBackground(this.ColorBac);
      this.ButtonNew.setBackground(this.ColorButton);
      this.ButtonOut.setBackground(this.ColorButton);
      this.ComboBox.setBackground(this.ColorButton);
      this.ButtonNew.setForeground(this.ColorText);
      this.ButtonOut.setForeground(this.ColorText);
      this.title.setForeground(this.ColorButton);
      this.ComboBox.setForeground(this.ColorText);
      this.ButtonNew.setFocusPainted(false);
      this.ButtonOut.setFocusPainted(false);
      this.ButtonNew.setBorderPainted(false);

      for(String string : wFile.ReadFile()) {
         this.ComboBox.addItem(string);
      }

      JPanel titlePanel = new JPanel(new BorderLayout());
      this.title.setHorizontalAlignment(0);
      titlePanel.add(this.title, "Center");
      titlePanel.setBackground(this.ColorBac);
      this.mPanel.add(titlePanel, "North");
      JPanel centerPanel = new JPanel();
      centerPanel.setLayout(new BorderLayout(1, 0));
      JPanel puzzleWrapper = new JPanel(new FlowLayout(0, 0, 0));
      puzzleWrapper.setBackground(this.ColorBac);
      int puzzleSize = 600;
      this.jPanel1.setPreferredSize(new Dimension(600, 600));
      this.jPanel1.setMaximumSize(new Dimension(puzzleSize, puzzleSize));
      this.jPanel1.setMinimumSize(new Dimension(puzzleSize, puzzleSize));
      puzzleWrapper.setPreferredSize(new Dimension(puzzleSize, puzzleSize));
      puzzleWrapper.add(this.jPanel1);
      centerPanel.add(puzzleWrapper, "West");
      JPanel rightPanel = new JPanel();
      rightPanel.setLayout(new BoxLayout(rightPanel, 1));
      rightPanel.setBackground(this.ColorBac);
      ImageIcon sampleImage = new ImageIcon("Pic/anh1.png");
      JLabel sampleLabel = new JLabel(new ImageIcon(sampleImage.getImage().getScaledInstance(
            280, 280, java.awt.Image.SCALE_SMOOTH)));
      sampleLabel.setAlignmentX(0.5F);
      rightPanel.add(sampleLabel);
      rightPanel.add(Box.createVerticalStrut(30));
      this.sPanel.setAlignmentX(0.5F);
      this.s1Panel.setAlignmentX(0.5F);
      this.s2Panel.setAlignmentX(0.5F);
      this.SPanel.setBackground(this.ColorBac);
      this.SPanel.setLayout(new BoxLayout(this.SPanel, 1));
      this.SPanel.setBorder(new EmptyBorder(20, 10, 10, 10));
      this.SPanel.add(this.sPanel);
      this.SPanel.add(Box.createVerticalStrut(10));
      this.SPanel.add(this.s1Panel);
      this.SPanel.add(Box.createVerticalStrut(10));
      this.SPanel.add(this.s2Panel);
      rightPanel.add(this.SPanel);
      JPanel rankingPanel = new JPanel();
      rankingPanel.setBackground(this.ColorBac);
      this.ButtonRanking.setFont(this.FontText);
      this.ButtonRanking.setBackground(this.ColorButton);
      this.ButtonRanking.setFocusPainted(false);
      this.ButtonRanking.addActionListener(e -> new LeaderboardDialog(this,
            (String)this.ComboBox.getSelectedItem()).setVisible(true));
      rankingPanel.add(this.ButtonRanking);
      rightPanel.add(rankingPanel);
      centerPanel.add(rightPanel, "East");
      this.mPanel.add(centerPanel, "Center");
      this.mPanel.setBorder((Border)null);
      this.setContentPane(this.mPanel);
      this.c = new Control(this);
      PuzzleAction p = new PuzzleAction(this);
      this.ButtonNew.addActionListener(p);
      this.ButtonOut.addActionListener(p);
      this.ComboBox.addItemListener(this);
      this.setVisible(true);
   }

   public void itemStateChanged(ItemEvent e) {
      if (e.getStateChange() == ItemEvent.SELECTED) {
         this.c.ResetGame();
      }
   }

   @Override
   public void dispose() {
      if (this.c != null) {
         this.c.stop();
      }
      super.dispose();
   }
}
