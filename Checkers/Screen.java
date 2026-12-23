import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.net.URL;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.util.ArrayList;

public class Screen extends JPanel implements ActionListener, MouseListener {
   private JButton pressPlayButton, instructionsButton, exitInstructionsButton;
   private JButton offerDraw, acceptDraw, declineDraw, redResignButton, blackResignButton;
   private boolean displayInstructions, displayStartMenu, gameInProgress;
   private boolean drawOffered, drawAccepted;
   private Checkers game;
   private int row, col, newRow, newCol, turn;
   private ArrayList<Integer> coordinates;
   private Color victoryColor;
   private SmallCar scar;
   // use Mouselistener for each pawn object.

   public Screen() {
      turn = 1;
      scar = new SmallCar(new Color(255, 228, 200), Color.WHITE, 700, 450);
      addMouseListener(this);
      gameInProgress = false;
      coordinates = new ArrayList<Integer>();

      setLayout(null);
      // create starting screen
      pressPlayButton = new JButton("PRESS PLAY");
      pressPlayButton.setBounds(250, 200, 150, 50);
      add(pressPlayButton);
      pressPlayButton.addActionListener(this);
      pressPlayButton.setVisible(true);

      instructionsButton = new JButton("Instructions");
      instructionsButton.setBounds(250, 300, 150, 50);
      add(instructionsButton);
      instructionsButton.addActionListener(this);
      instructionsButton.setVisible(true);

      exitInstructionsButton = new JButton("Exit Instructions");
      exitInstructionsButton.setBounds(250, 500, 150, 50);
      add(exitInstructionsButton);
      exitInstructionsButton.addActionListener(this);
      exitInstructionsButton.setVisible(false);

      acceptDraw = new JButton("Accept Draw");
      acceptDraw.setBounds(550, 400, 100, 50);
      add(acceptDraw);
      acceptDraw.addActionListener(this);
      acceptDraw.setVisible(false);

      offerDraw = new JButton("Offer Draw");
      offerDraw.setBounds(550, 350, 100, 50);
      add(offerDraw);
      offerDraw.addActionListener(this);
      offerDraw.setVisible(false);

      declineDraw = new JButton("Decline Draw");
      declineDraw.setBounds(550, 450, 100, 50);
      add(declineDraw);
      declineDraw.addActionListener(this);
      declineDraw.setVisible(false);

      redResignButton = new JButton("Resign: Red");
      redResignButton.setBounds(650, 350, 100, 50);
      add(redResignButton);
      redResignButton.addActionListener(this);
      redResignButton.setVisible(false);

      blackResignButton = new JButton("Resign: Black");
      blackResignButton.setBounds(650, 400, 100, 50);
      add(blackResignButton);
      blackResignButton.addActionListener(this);
      blackResignButton.setVisible(false);

      displayInstructions = false;
      displayStartMenu = true;
      this.setVisible(true);
   }

   @Override
   public Dimension getPreferredSize() {
      // Sets the size of the panel
      return new Dimension(800, 600);
   }

   @Override
   public void paintComponent(Graphics g) {
      super.paintComponent(g);
      g.setColor(Color.WHITE);
      g.fillRect(0, 0, 800, 600);
      g.setColor(Color.BLACK);
      g.setFont(new Font("Times New Roman", Font.PLAIN, 20));
      if (displayStartMenu) {
         if (displayInstructions) {
            pressPlayButton.setVisible(false);
            instructionsButton.setVisible(false);
            exitInstructionsButton.setVisible(true);
            acceptDraw.setVisible(false);
            offerDraw.setVisible(false);
            declineDraw.setVisible(false);
            redResignButton.setVisible(false);
            blackResignButton.setVisible(false);

            g.drawString("1. Red plays first, black plays second", 50, 100);
            g.drawString("2. Pieces(pawns) can only move diagonally and forwards on dark squares", 50, 150);
            g.drawString(
                  "3. To capture, diagonally jump over piece being captured. You can chain-capture in a turn.",
                  50, 200);
            g.drawString("4. When a pawn reaches the opponent's last rank, it becomes a king", 50, 250);
            g.drawString("5. Kings can move and capture backwards", 50, 300);
            g.drawString("6. 40 moves without a capture or promotion results in a draw", 50, 350);
            g.drawString("7. Whoever captures all the opponent's pieces wins the game", 50, 400);
            g.drawString("8. To move a piece, click the piece you want to move, then click where to move it.", 50, 450);
         } else {
            g.setFont(new Font("Impact", Font.BOLD, 50));
            g.drawString("Checkers", 250, 300);
            pressPlayButton.setVisible(true);
            instructionsButton.setVisible(true);
            exitInstructionsButton.setVisible(false);
         }
      } else {
         // draw board
         if (gameInProgress) {
            game.drawBoard(g, 50, 50, 60);
            offerDraw.setVisible(true);
            redResignButton.setVisible(true);
            blackResignButton.setVisible(true);
            if (game.getWinner() > 0 || game.numMovesToDraw >= 40 || (drawOffered && drawAccepted)) {
               gameInProgress = false;
               drawOffered = false;
               drawAccepted = false;
            }
         } else {
            // Win and Restart Screen
            redResignButton.setVisible(false);
            blackResignButton.setVisible(false);
            offerDraw.setVisible(false);
            acceptDraw.setVisible(false);
            declineDraw.setVisible(false);
            g.setFont(new Font("Impact", Font.BOLD, 50));
            if (game.getWinner() > 0) {
               g.drawString("GAME OVER", 250, 300);
               if (game.getWinner() == 1)
                  g.drawString("Red Wins!", 250, 350);
               else
                  g.drawString("Black Wins!", 250, 350);
               scar.drawMe(g);
            } else
               g.drawString("Draw", 300, 325);
            pressPlayButton.setVisible(true);
         }
      }

   }

   public void animate() {
      while (true) {
         try {
            Thread.sleep(10); // milliseconds
         } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
         }

         // Draw Victory Bus

         if (game != null && game.getWinner() > 0) {
            if (game.getWinner() == 1) {
               victoryColor = Color.RED;
            } else if (game.getWinner() == 2) {
               victoryColor = Color.BLACK;
            }
            scar.setWheelColor(victoryColor);
            scar.move();
            if (scar.getX() < -200) {
               scar.setX(700);
            }

         }
         repaint();

      }
   }

   public void moveSound() {
      try {
         URL url = this.getClass().getClassLoader().getResource("move.wav");
         Clip clip = AudioSystem.getClip();
         clip.open(AudioSystem.getAudioInputStream(url));
         clip.start();
      } catch (Exception exc) {
         exc.printStackTrace(System.out);
      }
   }

   public void captureSound() {
      try {
         URL url = this.getClass().getClassLoader().getResource("capture.wav");
         Clip clip = AudioSystem.getClip();
         clip.open(AudioSystem.getAudioInputStream(url));
         clip.start();
      } catch (Exception exc) {
         exc.printStackTrace(System.out);
      }
   }

   public void actionPerformed(ActionEvent e) {
      if (e.getSource() == pressPlayButton) {
         // how to make the buttons disappear after pressing play
         // make pressPlay and instructions Buttons disappear
         displayStartMenu = false;
         gameInProgress = true;
         instructionsButton.setVisible(false);
         pressPlayButton.setVisible(false);
         game = new Checkers();
         scar = new SmallCar(new Color(255, 228, 200), Color.WHITE, 700, 450);
      }
      if (e.getSource() == instructionsButton) {
         displayInstructions = true;
         instructionsButton.setVisible(false);
         exitInstructionsButton.setVisible(true);
         pressPlayButton.setVisible(false);
         // show Instructions appear
      }
      if (e.getSource() == exitInstructionsButton) {
         displayInstructions = false;
         pressPlayButton.setVisible(true);
         instructionsButton.setVisible(true);
         exitInstructionsButton.setVisible(false);
      }
      if (e.getSource() == redResignButton) {
         game.genocide(1);
      }
      if (e.getSource() == blackResignButton) {
         game.genocide(2);
      }
      if (e.getSource() == offerDraw) {
         drawOffered = true;
         acceptDraw.setVisible(true);
         declineDraw.setVisible(true);
      }
      if (e.getSource() == acceptDraw) {
         drawAccepted = true;
      }
      if (e.getSource() == declineDraw) {
         drawAccepted = false;
         acceptDraw.setVisible(false);
         declineDraw.setVisible(false);
      }

      repaint();
   }

   @Override
   public void mousePressed(MouseEvent e) {
      if (gameInProgress) {
         int row = (e.getY() - 50) / 60;
         int col = (e.getX() - 50) / 60;

         if (row > 7 || row < 0 || col > 7 || col < 0) {
            return;
         }
         turn = game.getTurn();
         if (coordinates.size() == 0) {
            if ((game.getBoard()[row][col] == turn || game.getBoard()[row][col] - 2 == turn)
                  && game.getBoard()[row][col] > 0) {
               coordinates.add(row);
               coordinates.add(col);
            }
         } else {
            coordinates.add(row);
            coordinates.add(col);
         }
         if (coordinates.size() >= 4) {
            if (game.canMove(coordinates.get(0), coordinates.get(1), coordinates.get(2), coordinates.get(3))) {
               game.move(coordinates.get(0), coordinates.get(1), coordinates.get(2), coordinates.get(3));
               moveSound();
            } else if (game.canCapture(coordinates.get(0), coordinates.get(1), coordinates.get(2),
                  coordinates.get(3))) {
               game.capture(coordinates.get(0), coordinates.get(1), coordinates.get(2), coordinates.get(3));
               captureSound();
            }
            if (game.canKingMe(coordinates.get(2), coordinates.get(3))) {
               game.kingMe(coordinates.get(2), coordinates.get(3));
            }
            coordinates.clear();
         }

      }
      repaint();
   }

   @Override
   public void mouseExited(MouseEvent e) {

   }

   @Override
   public void mouseClicked(MouseEvent e) {

   }

   @Override
   public void mouseReleased(MouseEvent e) {

   }

   @Override
   public void mouseEntered(MouseEvent e) {

   }
}