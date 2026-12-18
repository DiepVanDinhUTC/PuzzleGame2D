package Game.view;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JColorChooser;
import javax.swing.JOptionPane;

public class PuzzleAction implements ActionListener {
   private Puzzle pz;
   Control c;
   JColorChooser colorChoose;

   public PuzzleAction(Puzzle pz) {
      this.pz = pz;
   }

   public void actionPerformed(ActionEvent e) {
      switch (e.getActionCommand()) {
         case "NewGame":
            this.pz.c.NewGame();
            this.pz.c.StartGame();
            break;
         case "Reset":
            int confirmed1 = JOptionPane.showConfirmDialog((Component)null, "Do you want to Reset", "Reset", 0);
            if (confirmed1 == 0) {
               this.pz.c.ResetGame();
            }
            break;
         case "OutGame":
            int confirmed2 = JOptionPane.showConfirmDialog((Component)null, "Do you want to Exit", "Exit", 0);
            if (confirmed2 == 0) {
               System.exit(0);
            }
      }

   }
}
