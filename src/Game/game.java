package Game;

import Game.view.MainFrame;
import javax.swing.SwingUtilities;

public class game {
   public game() {
      MainFrame Main = new MainFrame();
      Main.setVisible(true);
   }

   public static void main(String[] args) {
      SwingUtilities.invokeLater(game::new);
   }
}
