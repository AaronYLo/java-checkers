import java.awt.*;
import java.util.ArrayList;
import java.net.URL;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Checkers implements Game {
   private int[][] board;
   private int turn;
   private boolean mustCapture;
   static int numMovesToDraw = 0;

   public Checkers() {
      // logical drawing of the game that can be converted to graphical
      // 0=free space, 1=red, 2=black, 3=red king, 4=black king
      mustCapture = false;
      turn = 1;
      numMovesToDraw = 0;
      board = new int[8][8];
      for (int r = 0; r < 8; r++) {
         for (int c = 0; c < 8; c++) {
            board[r][c] = 0;
         }
      }
      for (int r = 0; r < 8; r++) {
         for (int c = 0; c < 8; c += 2) {
            if (r >= 5) {
               if (r == 6) {
                  if (c < 7)
                     board[r][c + 1] = 1;
               } else
                  board[r][c] = 1;
            } else if (r <= 2) {
               if (r == 1)
                  board[r][c] = 2;
               else {
                  if (c < 7)
                     board[r][c + 1] = 2;
               }
            }
         }
      }

   }

   public void endTurn() {
      turn = (turn == 1 ? 2 : 1);
   }

   public void move(int r, int c, int r2, int c2) {
      // swap the slots
      int temp = board[r][c];
      board[r][c] = board[r2][c2];
      board[r2][c2] = temp;

      if (canKingMe(r2, c2)) {
         kingMe(r2, c2);
      }
      endTurn();
      numMovesToDraw++;
   }

   public boolean canMove(int r, int c, int r2, int c2) {
      boolean isAvailable = ((board[r][c] == turn || board[r][c] - 2 == turn) && board[r2][c2] == 0);
      boolean isDiagonal = false;
      if (mustCapture) {
         return false;
      }
      if (board[r][c] == 1)// not king
         isDiagonal = (r2 == r - 1) && (c2 == c - 1 || c2 == c + 1);
      else if (board[r][c] == 2)
         isDiagonal = (r2 == r + 1) && (c2 == c - 1 || c2 == c + 1);
      else if (board[r][c] > 2)
         isDiagonal = (r2 == r + 1 || r2 == r - 1) && (c2 == c - 1 || c2 == c + 1);
      return isAvailable && isDiagonal;
   }

   public void capture(int r, int c, int r2, int c2) {
      // moves diagonally
      int r1 = (r + r2) / 2; // r1,c1 are location of piece to capture
      int c1 = (c + c2) / 2;
      kill(r1, c1);
      // swap the slots
      int temp = board[r][c];
      board[r][c] = board[r2][c2];
      board[r2][c2] = temp;

      if (canKingMe(r2, c2)) {
         kingMe(r2, c2);
      }
      if (canChainCapture(r2, c2)) {
         mustCapture = true;
      } else {
         endTurn();
         mustCapture = false;
      }
      numMovesToDraw = 0;
   }

   public boolean canChainCapture(int r, int c) {
      if (board[r][c] == 1) {
         if (canCapture(r, c, r - 2, c - 2) || canCapture(r, c, r - 2, c + 2)) {
            return true;
         }
      } else if (board[r][c] == 2) {
         if (canCapture(r, c, r + 2, c - 2) || canCapture(r, c, r + 2, c + 2)) {
            return true;
         }
      } else {
         // king
         if (canCapture(r, c, r + 2, c - 2) || canCapture(r, c, r + 2, c + 2) || canCapture(r, c, r - 2, c - 2)
               || canCapture(r, c, r - 2, c + 2)) {
            return true;
         }
      }
      return false;
   }

   public boolean canCapture(int r, int c, int r2, int c2) {
      // r2 c2 are the coordinates of the capture place
      if (r2 > 7 || r2 < 0 || c2 > 7 || c2 < 0) {
         return false;
      }
      if (board[r2][c2] != 0) {
         return false;
      }
      int r1 = (r + r2) / 2; // r1,c1 are location of piece to capture
      int c1 = (c + c2) / 2;
      boolean enemies = board[r][c] % 2 != board[r1][c1] % 2 && board[r1][c1] != 0 && board[r][c] != 0;
      // tell if enemy: r1,c1 != odd/even
      if ((board[r2][c2] == 0 && (c2 == c + 2 || c2 == c - 2)) && enemies) {
         if (board[r][c] == 1) {
            if (r2 == r - 2) {
               return true;
            }
         } else if (board[r][c] == 2) {
            if (r2 == r + 2) {
               return true;
            }
         } else {// king
            if (r2 == r + 2 || r2 == r - 2) {
               return true;
            }

         }

      }
      return false;
   }

   public void kill(int r, int c) {
      board[r][c] = 0;
   }

   public void genocide(int player) {
      for (int r = 0; r < board.length; r++) {
         for (int c = 0; c < board[0].length; c++) {
            if (board[r][c] == player || board[r][c] == player + 2) {
               board[r][c] = 0;
            }
         }
      }
   }

   public int[][] getBoard() {
      return board;
   }

   public int getWinner() {// determine game end
      boolean redGone = true;
      boolean blackGone = true;
      for (int[] r : board) {
         for (int c : r) {
            if (c == 1 || c == 3)
               redGone = false;
            if (c == 2 || c == 4)
               blackGone = false;
         }
      }
      if (blackGone)
         return 1;
      else if (redGone)
         return 2;
      else
         return 0;

   }

   public int getTurn() {
      return turn;
   }

   public void kingMe(int r, int c) {
      board[r][c] += 2;
      numMovesToDraw = 0;
   }

   public boolean canKingMe(int r, int c) {
      // if at final rank
      if (board[r][c] == 1) {
         if (r == 0)
            return true;
      } else if (board[r][c] == 2) {
         if (r == 7)
            return true;
      }
      return false;
   }

   public void drawBoard(Graphics g, int x, int y, int side) {
      int boardX = x;
      int oddOrEven = 0;
      for (int r = 0; r < 8; r++) {
         if (r % 2 == 0)
            oddOrEven = 0;
         else
            oddOrEven = 1;
         for (int c = 0; c < 8; c++) {
            if (c % 2 == oddOrEven) {
               g.setColor(new Color(255, 228, 200));// light brown
            } else {
               g.setColor(new Color(100, 50, 0));// dark brown
            }
            g.fillRect(boardX, y, side, side);
            // board[r][c] corresponds with r and c
            if (board[r][c] == 1) {
               g.setColor(Color.RED);
               g.fillOval(boardX + 5, y + 5, 50, 50);
            } else if (board[r][c] == 2) {
               g.setColor(Color.BLACK);
               g.fillOval(boardX + 5, y + 5, 50, 50);
            } else if (board[r][c] == 3) {
               g.setColor(Color.RED);
               g.fillOval(boardX + 5, y + 5, 50, 50);
               drawKing(g, boardX + 5, y + 5);
            } else if (board[r][c] == 4) {
               g.setColor(Color.BLACK);
               g.fillOval(boardX + 5, y + 5, 50, 50);
               drawKing(g, boardX + 5, y + 5);
            }

            boardX += side;
         }
         y += side;
         boardX = x;
      }
   }

   private void drawKing(Graphics g, int x, int y) {
      g.setColor(new Color(255, 187, 36));
      int[] kingX = { x + 15, x + 22, x + 25, x + 28, x + 35, x + 33, x + 28, x + 25, x + 22, x + 17 };
      int[] kingY = { y + 16, y + 22, y + 12, y + 22, y + 16, y + 28, y + 28, y + 25, y + 28, y + 28 };
      g.fillPolygon(kingX, kingY, 10);
      int[] kingX2 = { x + 17, x + 22, x + 25, x + 28, x + 33, x + 33, x + 17 };
      int[] kingY2 = { y + 30, y + 30, y + 33, y + 30, y + 30, y + 35, y + 35 };
      g.fillPolygon(kingX2, kingY2, 7);
      int[] kingX3 = { x + 23, x + 25, x + 27, x + 25 };
      int[] kingY3 = { y + 29, y + 27, y + 29, y + 31 };
      g.fillPolygon(kingX3, kingY3, 4);
      Graphics2D g2 = (Graphics2D) g;
      g2.setStroke(new BasicStroke(3));
      g2.drawOval(x + 10, y + 10, 30, 30);
      g2.setStroke(new BasicStroke(2));
      g.drawOval(x, y, 50, 50);
      g2.setStroke(new BasicStroke(1));
   }
}
