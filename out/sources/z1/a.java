package z1;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f60840a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f60841b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f60842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f60843d;

    public static String c(int i7) {
        if (i7 == 0) {
            return "A_UP";
        }
        if (i7 != 1) {
            return i7 != 2 ? "" : "A_MOVE";
        }
        return "A_DOWN";
    }

    public boolean a(int i7) {
        return this.f60841b == i7;
    }

    public int b() {
        return this.f60841b;
    }

    public int d() {
        return this.f60840a;
    }

    public float e() {
        return this.f60842c;
    }

    public float f() {
        return this.f60843d;
    }

    public void g(int i7) {
        this.f60841b = i7;
    }

    public void h(int i7) {
        this.f60840a = i7;
    }

    public void i(float f7, float f8) {
        this.f60842c = f7;
        this.f60843d = f8;
    }

    public String toString() {
        return "PointerEvent{" + c(this.f60841b) + "(" + this.f60840a + ") (" + this.f60842c + "," + this.f60843d + ")}";
    }
}
