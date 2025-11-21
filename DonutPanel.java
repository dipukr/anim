import java.util.List;
import java.util.ArrayList;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DonutPanel extends JPanel implements ActionListener {
	private final float R1 = 2.0f;
	private final float R2 = 4.0f;

	private List<Vec3> vectors = new ArrayList<>();
	private List<Vec3> normals = new ArrayList<>();
	private float angleX = 0.0f;
	private float angleY = 0.0f;

	private Vec3 light = new Vec3(0, 1, -1).normal();
	private Vec3 camTarget = new Vec3(0, 0, 0);
	private Vec3 camPos = new Vec3(0, 0, -13);
	private Vec3 camUP = new Vec3(0, 1, 0);
	
	public DonutPanel() {
		generate();
		new Timer(20, this::actionPerformed).start();
	}

	public void generate() {
		for (float theta = 0; theta < Math.TAU; theta += 0.1) {
			for (float phi = 0; phi < Math.TAU; phi += 0.05) {
				float cx = R2 + R1 * Math.cos(theta);
				float cy = R1 * Math.sin(theta);

				float x = cx * Math.cos(phi);
				float y = cy;
				float z = cx * Math.sin(phi);
				
				float nx = Math.cos(theta) * Math.cos(phi);
				float ny = Math.sin(theta);
				float nz = Math.cos(theta) * Math.sin(phi);
				
				vectors.add(new Vec3(x, y, z));
				normals.add(new Vec3(nx, ny, nz).normal());
			}
		}
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		angleX += 0.07;
		angleY += 0.03;
		repaint();
	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);

		Graphics2D ctx = (Graphics2D) g;
		ctx.setColor(Color.BLACK);
		ctx.fillRect(0, 0, getWidth(), getHeight());

		float w = getWidth();
		float h = getHeight();

		Mat4 model = Mat4.yrotation(angleY).mul(Mat4.xrotation(angleX));
		Mat4 view = Mat4.lookAt(camPos, camTarget, camUP);
		Mat4 proj = Mat4.perspective(Math.radian(60), w / h, 0.1f, 100);
		Mat4 mvp = proj.mul(view).mul(model);

		for (int i = 0; i < vectors.size(); i++) {
			Vec3 normalworld = model.mul(normals.get(i)).normal();
			float lum = Math.max(0, normalworld.dot(light));
			if (lum <= 0) continue;

			Vec3 clip = mvp.mul(vectors.get(i));
			int screenX = (int) ((clip.x * 0.5 + 0.5) * w);
			int screenY = (int) ((-clip.y * 0.5 + 0.5) * h);

			int rgb = (int) (lum * 255);
			ctx.setColor(new Color(rgb, rgb, rgb));
			ctx.fillOval(screenX, screenY, 5, 5);
		}
	}
}
