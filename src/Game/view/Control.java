package Game.view;

import Game.fileserver.ScoreStore;
import Game.point.Point2D;
import Game.sound.SoundEffect;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.io.InputStream;
import java.io.IOException;
import java.util.Random;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.Timer;

public class Control {
   Color ColorButton = new Color(255, 182, 193);
   SoundEffect Sound = new SoundEffect();
   Puzzle pz;
   public int SIZE = 30;
   private JButton[][] matrix;
   private BufferedImage[][] imagePieces;
   private int move1 = 0;
   private BufferedImage originalImage;
   public boolean started = false;
   boolean isStartGame = true;
   int isStartGame1 = 0;
   int elapsedTime = 0;
   int seconds = 0;
   int minutes = 0;
   int hours = 0;
   Timer time;
   String soundMove = "move.wav";

   public Control(Puzzle pz) {
      this.pz = pz;
      this.time = new Timer(1000, e -> {
         this.elapsedTime += 1000;
         this.hours = this.elapsedTime / 3600000;
         this.minutes = this.elapsedTime / 60000 % 60;
         this.seconds = this.elapsedTime / 1000 % 60;
         this.pz.timeLabel.setText(String.format("%02d:%02d:%02d", this.hours, this.minutes, this.seconds));
      });
      this.add();
   }

   public void StartGame() {
      if (this.started) {
         return;
      }
      this.reset();
      this.started = true;
      this.pz.ButtonNew.setText("Reset");
      this.isStartGame1 = 1;
      this.isStartGame = true;
      this.move1 = 0;
      this.pz.JTextCount.setText("0");
      this.start();
   }

   public void ResetGame() {
      this.reset();
      this.add();
      this.move1 = 0;
      this.pz.JTextCount.setText("0");
      this.pz.ButtonNew.setText("NewGame");
      this.isStartGame1 = 0;
      this.started = false;
      this.isStartGame = false;
   }

   public void NewGame() {
      this.ResetGame();
      this.mixButton();
      this.pz.ButtonNew.setText("Reset");
      this.isStartGame1 = 0;
   }

   void start() {
      this.time.start();
   }

   void stop() {
      if (this.time != null) {
         this.time.stop();
      }

   }

   void reset() {
      this.stop();
      this.elapsedTime = 0;
      this.seconds = 0;
      this.minutes = 0;
      this.hours = 0;
      this.pz.timeLabel.setText("00:00:00");
   }

   private ImageIcon getResizedIcon(BufferedImage image, int width, int height) {
      Image scaled = image.getScaledInstance(width, height, 4);
      return new ImageIcon(scaled);
   }

   public void add() {
      String s = (String)this.pz.ComboBox.getSelectedItem();
      String[] Out = s.split("x");
      this.SIZE = Integer.parseInt(Out[0]);
      this.pz.jPanel1.removeAll();
      this.pz.jPanel1.setLayout(new GridLayout(this.SIZE, this.SIZE, 0, 0));
      this.matrix = new JButton[this.SIZE][this.SIZE];
      this.loadAndSplitImage("/anh1.png");

      for(int i = 0; i < this.SIZE; ++i) {
         for(int j = 0; j < this.SIZE; ++j) {
            final JButton btn = new JButton();
            int pieceWidth = this.originalImage.getWidth() / this.SIZE;
            int pieceHeight = this.originalImage.getHeight() / this.SIZE;
            btn.setIcon(this.getResizedIcon(this.imagePieces[i][j], pieceWidth, pieceHeight));
            btn.setText(String.valueOf(i * this.SIZE + j + 1));
            btn.setPreferredSize(new Dimension(pieceWidth, pieceHeight));
            btn.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));
            btn.setMargin(new Insets(0, 0, 0, 0));
            btn.setContentAreaFilled(false);
            btn.setFocusPainted(false);
            btn.setOpaque(true);
            btn.setForeground(new Color(0, 0, 0, 0));
            this.matrix[i][j] = btn;
            this.pz.jPanel1.add(btn);
            btn.addActionListener(new ActionListener() {
               public void actionPerformed(ActionEvent e) {
                  if (Control.this.isStartGame && Control.this.isStartGame1 != 0 && Control.this.checkMove(btn)) {
                     Control.this.moveButton(btn);
                     if (Control.this.checkWin()) {
                        Control.this.stop();
                        Control.this.isStartGame = false;
                        Control.this.isStartGame1 = 0;
                        Control.this.started = false;
                        Control.this.pz.ButtonNew.setText("NewGame");
                        String message = "You Won";
                        try {
                           ScoreStore.save(Control.this.SIZE + "x" + Control.this.SIZE,
                                 Control.this.elapsedTime / 1000, Control.this.move1);
                        } catch (IOException ex) {
                           message += "\nKhông lưu được kết quả: " + ex.getMessage();
                        }
                        JOptionPane.showMessageDialog(Control.this.pz, message);
                     }
                  }

               }

            });
         }
      }

      this.matrix[this.SIZE - 1][this.SIZE - 1].setIcon((Icon)null);
      this.matrix[this.SIZE - 1][this.SIZE - 1].setText("");
      this.pz.jPanel1.revalidate();
      this.pz.jPanel1.repaint();
   }

   private BufferedImage resizeImage(BufferedImage original, int width, int height) {
      Image tmp = original.getScaledInstance(width, height, 4);
      BufferedImage resized = new BufferedImage(width, height, 2);
      Graphics2D g2d = resized.createGraphics();
      g2d.drawImage(tmp, 0, 0, (ImageObserver)null);
      g2d.dispose();
      return resized;
   }

   public void loadAndSplitImage(String resourcePath) {
      try {
         InputStream stream = this.getClass().getResourceAsStream(resourcePath);
         if (stream == null) {
            throw new Exception("Không tìm thấy ảnh tại " + resourcePath);
         }

         BufferedImage loaded = ImageIO.read(stream);
         int imageSize = 600;
         int tileSize = imageSize / this.SIZE;
         this.originalImage = this.resizeImage(loaded, imageSize, imageSize);
         this.imagePieces = new BufferedImage[this.SIZE][this.SIZE];

         for(int i = 0; i < this.SIZE; ++i) {
            for(int j = 0; j < this.SIZE; ++j) {
               this.imagePieces[i][j] = this.originalImage.getSubimage(j * tileSize, i * tileSize, tileSize, tileSize);
            }
         }

         int pieceWidth = imageSize / this.SIZE;
         int pieceHeight = imageSize / this.SIZE;

         for(int row = 0; row < this.SIZE; ++row) {
            for(int col = 0; col < this.SIZE; ++col) {
               this.imagePieces[row][col] = this.originalImage.getSubimage(col * pieceWidth, row * pieceHeight, pieceWidth, pieceHeight);
            }
         }

         this.pz.jPanel1.setPreferredSize(new Dimension(imageSize, imageSize));
         this.pz.jPanel1.setMinimumSize(new Dimension(imageSize, imageSize));
         this.pz.jPanel1.setMaximumSize(new Dimension(imageSize, imageSize));
         this.pz.jPanel1.setOpaque(true);
         this.pz.jPanel1.setBackground(Color.BLACK);
         this.pz.jPanel1.revalidate();
      } catch (Exception e) {
         e.printStackTrace();
         JOptionPane.showMessageDialog((Component)null, "Lỗi khi tải ảnh: " + e.getMessage());
      }

   }

   public Point2D getEmptyPos() {
      for(int i = 0; i < this.SIZE; ++i) {
         for(int j = 0; j < this.SIZE; ++j) {
            if (this.matrix[i][j].getText().equals("")) {
               return new Point2D(i, j);
            }
         }
      }

      return null;
   }

   public void mixButton() {
      for(int k = 0; k < 500; ++k) {
         Point2D p = this.getEmptyPos();
         Random r = new Random();
         int choice = r.nextInt(4);
         switch (choice) {
            case 0:
               if (p.getX() > 0) {
                  this.swap(p, p.getX() - 1, p.getY());
               }
               break;
            case 1:
               if (p.getY() < this.SIZE - 1) {
                  this.swap(p, p.getX(), p.getY() + 1);
               }
               break;
            case 2:
               if (p.getX() < this.SIZE - 1) {
                  this.swap(p, p.getX() + 1, p.getY());
               }
               break;
            case 3:
               if (p.getY() > 0) {
                  this.swap(p, p.getX(), p.getY() - 1);
               }
         }
      }

   }

   private void swap(Point2D empty, int x, int y) {
      this.matrix[empty.getX()][empty.getY()].setIcon(this.matrix[x][y].getIcon());
      this.matrix[empty.getX()][empty.getY()].setText(this.matrix[x][y].getText());
      this.matrix[x][y].setIcon((Icon)null);
      this.matrix[x][y].setText("");
   }

   public boolean checkWin() {
      int count = 1;

      for(int i = 0; i < this.SIZE; ++i) {
         for(int j = 0; j < this.SIZE; ++j) {
            if (i != this.SIZE - 1 || j != this.SIZE - 1) {
               if (!this.matrix[i][j].getText().equals(Integer.toString(count))) {
                  return false;
               }

               ++count;
            }
         }
      }

      return true;
   }

   public void moveButton(JButton button) {
      Point2D empty = this.getEmptyPos();
      this.matrix[empty.getX()][empty.getY()].setIcon(button.getIcon());
      this.matrix[empty.getX()][empty.getY()].setText(button.getText());
      button.setIcon((Icon)null);
      button.setText("");
      ++this.move1;
      this.pz.JTextCount.setText(String.valueOf(this.move1));
      this.Sound.setFile(this.soundMove);
      this.Sound.play();
   }

   public boolean checkMove(JButton button) {
      if (button.getText().equals("")) {
         return false;
      } else {
         Point2D empty = this.getEmptyPos();
         Point2D clicked = null;

         for(int i = 0; i < this.SIZE; ++i) {
            for(int j = 0; j < this.SIZE; ++j) {
               if (this.matrix[i][j] == button) {
                  clicked = new Point2D(i, j);
               }
            }
         }

         if (empty.getX() == clicked.getX() && Math.abs(empty.getY() - clicked.getY()) == 1 || empty.getY() == clicked.getY() && Math.abs(empty.getX() - clicked.getX()) == 1) {
            return true;
         } else {
            return false;
         }
      }
   }
}
