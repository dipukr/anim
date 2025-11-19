import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JFrame;

public class Main {
	public static void main(String[] args) {
		JFrame frame = new JFrame("Donut");
		frame.add(new DonutPanels());
		frame.setSize(1200, 900);
		frame.setVisible(true);
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Graphics2D ctx = (Graphics2D) frame.getGraphics();
		ctx.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
				RenderingHints.VALUE_ANTIALIAS_ON);
	}
}