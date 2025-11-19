import java.util.ArrayList;
import java.util.List;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JPanel;
import javax.swing.Timer;

public class DonutPanel extends JPanel implements ActionListener {
	private final float R1 = 1.0f;
	private final float R2 = 2.5f;
	private final float K1 = 350f;
	private final float K2 = 5f;
	
	private List<Vec3> vectors = new ArrayList<>();
	private List<Vec3> normals = new ArrayList<>();
	private float Ax = 0;
	private float Ay = 0;

	public DonutPanel() {
		generatePoints();
		new Timer(33, this::actionPerformed).start();
	}

	public void generatePoints() {
		for (float theta = 0; theta < Math.TAU; theta += 0.10) {
			for (float phi = 0; phi < Math.TAU; phi += 0.05) {

				float cx = (R2 + R1 * Math.cos(theta));
				float cy = R1 * Math.sin(theta);

				float x = cx * Math.cos(phi);
				float y = cy;
				float z = cx * Math.sin(phi);

				vectors.add(new Vec3(x, y, z));

				// normal (before rotation)
				float nx = Math.cos(theta) * Math.cos(phi);
				float ny = Math.sin(theta);
				float nz = Math.cos(theta) * Math.sin(phi);
				normals.add(new Vec3(nx, ny, nz).normal());
			}
		}
	}

	public Vec3 rotate(Vec3 p) {
		float cA = Math.cos(Ax), sA = Math.sin(Ax);
		float cB = Math.cos(Ay), sB = Math.sin(Ay);

		// rotation around X
		float x1 = p.x;
		float y1 = p.y * cA - p.z * sA;
		float z1 = p.y * sA + p.z * cA;

		// rotation around Y
		float x2 = x1 * cB + z1 * sB;
		float y2 = y1;
		float z2 = -x1 * sB + z1 * cB;

		return new Vec3(x2, y2, z2);
	}

	public Vec3 rotateNormal(Vec3 n) {
		return rotate(n);
	}

	public Point project(Vec3 p, int w, int h) {
		float ooz = 1.0f / (K2 + p.z);
		int x = (int) (w / 2 + K1 * ooz * p.x);
		int y = (int) (h / 2 - K1 * ooz * p.y);
		return new Point(x, y);
	}

	public float light(Vec3 n) {
		Vec3 L = new Vec3(0, 1, -1).normal();
		return Math.max(0, n.dot(L));
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Ax += 0.07;
		Ay += 0.03;
		repaint();
	}

	@Override
	public void paintComponent(Graphics gr) {
		super.paintComponent(gr);
		Graphics2D gc = (Graphics2D) gr;

		gc.setColor(Color.BLACK);
		gc.fillRect(0, 0, getWidth(), getHeight());

		for (int i = 0; i < vectors.size(); i++) {

			Vec3 p = rotate(vectors.get(i));
			Vec3 n = rotateNormal(normals.get(i));

			Point screen = project(p, getWidth(), getHeight());

			float L = light(n);
			if (L > 0) {
				int c = (int) (L * 255);
				gc.setColor(new Color(c, c, c));
				gc.fillOval(screen.x, screen.y, 5, 5);
			}
		}
	}
}