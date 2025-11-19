public class Vec3 implements Cloneable {
	public float x;
	public float y;
	public float z;

	public Vec3(float x, float y, float z) {
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public Vec3 add(Vec3 o) {
		return new Vec3(x + o.x, y + o.y, z + o.z);
	}

	public Vec3 sub(Vec3 o) {
		return new Vec3(x - o.x, y - o.y, z - o.z);
	}

	public Vec3 mul(float s) {
		return new Vec3(x * s, y * s, z * s);
	}

	public Vec3 clone() {
		return new Vec3(x, y, z);
	}

	public Vec3 normal() {
		float m = Math.sqrt(x * x + y * y + z * z);
		return new Vec3(x / m, y / m, z / m);
	}

	public float dot(Vec3 o) {
		return x * o.x + y * o.y + z * o.z;
	}

	public Vec3 cross(Vec3 o) {
		return new Vec3(y * o.z - z * o.y, z * o.x - x * o.z, x * o.y - y * o.x);
	}
}
