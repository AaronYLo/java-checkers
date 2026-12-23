public interface Game {
   public void move(int r, int c, int r2, int c2);

   public boolean canMove(int r, int c, int r2, int c2);

   public void capture(int r, int c, int r2, int c2);

   public boolean canCapture(int r, int c, int r2, int c2);

   public void kill(int r, int c);

   public int[][] getBoard();

   public int getWinner();

   public int getTurn();
}
