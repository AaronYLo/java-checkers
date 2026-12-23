import javax.swing.JFrame;

public class Runner {
   public static void main(String[] args) {
      Screen checkers = new Screen();
      JFrame frame = new JFrame("Checkers");

      frame.add(checkers);

      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.pack();
      frame.setVisible(true);
      checkers.animate();
   }
}
