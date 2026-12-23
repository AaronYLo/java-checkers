import java.awt.*;

public class SmallCar extends Automobile {
   public SmallCar(Color bodyColor, Color wheelColor, int x, int y) {
      super(bodyColor, wheelColor, x, y);
   }

   @Override
   public void drawFrame(Graphics g) {
      // code to draw frame
      g.setColor(getBodyColor());
      g.fillRect(getX(), getY(), 225, 60);

      g.setColor(Color.BLACK);
      g.drawRect(getX(), getY(), 225, 60);
      // window divider
      g.drawLine(getX() + 110, getY() - 35, getX() + 110, getY());
      // window top bounded by wheels' x
      g.drawLine(getX() + 50, getY() - 35, getX() + 175, getY() - 35);
      // window connectors
      g.drawLine(getX() + 50, getY() - 35, getX() + 40, getY());
      g.drawLine(getX() + 175, getY() - 35, getX() + 185, getY());
      /*
       * g.setColor(Color.YELLOW);
       * g.fillOval(getX() - 10, getY() + 15, 20, 25);
       * g.setColor(Color.BLACK);
       * g.drawOval(getX() - 10, getY() + 15, 20, 25);
       */
   }

   @Override
   public void drawWheels(Graphics g) {
      // code to draw wheels
      g.setColor(super.getWheelColor());
      g.fillOval(getX() + 150, getY() + 35, 50, 50);
      g.fillOval(getX() + 25, getY() + 35, 50, 50);
      drawKing(g, getX() + 150, getY() + 35);
      drawKing(g, getX() + 25, getY() + 35);
   }

   @Override
   public void move() {
      changeX(5);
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