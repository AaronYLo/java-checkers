import java.awt.*;

public abstract class Automobile {

   private Color bodyColor, wheelColor;
   private int x;
   private int y;

   public Automobile(Color bodyColor, Color wheelColor, int x, int y) {
      this.bodyColor = bodyColor;
      this.wheelColor = wheelColor;
      this.x = x;
      this.y = y;
   }

   public void drawMe(Graphics g) {
      this.drawFrame(g);
      this.drawWheels(g);
   }

   public abstract void drawFrame(Graphics g);

   public abstract void drawWheels(Graphics g);

   public abstract void move();

   public Color getBodyColor() {
      return bodyColor;
   }

   public void setBodyColor(Color color) {
      bodyColor = color;
   }
   public Color getWheelColor(){
      return wheelColor;
   }
   public void setWheelColor(Color c){
      wheelColor = c;
   }

   public int getX() {
      return x;
   }

   public void setX(int x) {
      this.x = x;
   }

   public void changeX(int n) {
      this.x -= n;
   }

   public int getY() {
      return y;
   }

}
