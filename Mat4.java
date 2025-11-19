public class Mat4 {
	public float[][] data = new float[4][4];

	public static Mat4 identity() {
		Mat4 r = new Mat4();
		for (int i = 0; i < 4; i++)
			r.data[i][i] = 1;
		return r;
	}

	public static Mat4 xrotation(float a) {
		float s = Math.sin(a);
		float c = Math.cos(a);
		Mat4 r = identity();
		r.data[1][1] = c;
		r.data[1][2] = -s;
		r.data[2][1] = s;
		r.data[2][2] = c;
		return r;
	}

	public static Mat4 yrotation(float a) {
		float s = Math.sin(a);
		float c = Math.cos(a);
		Mat4 r = identity();
		r.data[0][0] = c;
		r.data[0][2] = s;
		r.data[2][0] = -s;
		r.data[2][2] = c;
		return r;
	}

	public static Mat4 translation(float x, float y, float z) {
		Mat4 r = identity();
		r.data[0][3] = x;
		r.data[1][3] = y;
		r.data[2][3] = z;
		return r;
	}

	public static Mat4 perspective(float fov, float aspect, float near, float far) {
		Mat4 r = new Mat4();
		float f = 1.0f / Math.tan(fov / 2);
		r.data[0][0] = f / aspect;
		r.data[1][1] = f;
		r.data[2][2] = (far + near) / (near - far);
		r.data[2][3] = (2 * far * near) / (near - far);
		r.data[3][2] = -1;
		return r;
	}

	public static Mat4 lookAt(Vec3 eye, Vec3 target, Vec3 up) {
		Vec3 z = eye.sub(target).normal(); // forward
		Vec3 x = up.cross(z).normal(); // right
		Vec3 y = z.cross(x); // corrected up

		Mat4 r = identity();

		r.data[0][0] = x.x;
		r.data[0][1] = x.y;
		r.data[0][2] = x.z;
		r.data[1][0] = y.x;
		r.data[1][1] = y.y;
		r.data[1][2] = y.z;
		r.data[2][0] = z.x;
		r.data[2][1] = z.y;
		r.data[2][2] = z.z;

		r.data[0][3] = -x.dot(eye);
		r.data[1][3] = -y.dot(eye);
		r.data[2][3] = -z.dot(eye);

		return r;
	}

	public Vec3 mul(Vec3 v) {
		float[] r = new float[4];
		float[] p = { v.x, v.y, v.z, 1.0f };
		for (int row = 0; row < 4; row++)
			r[row] = data[row][0] * p[0] +
					data[row][1] * p[1] +
					data[row][2] * p[2] +
					data[row][3] * p[3];
		return new Vec3(r[0] / r[3], r[1] / r[3], r[2] / r[3]);
	}

	public Mat4 mul(Mat4 o) {
		Mat4 r = new Mat4();
		for (int i = 0; i < 4; i++)
			for (int j = 0; j < 4; j++)
				for (int k = 0; k < 4; k++)
					r.data[i][j] += data[i][k] * o.data[k][j];
		return r;
	}
}
