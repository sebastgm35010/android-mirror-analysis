package q3;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f60027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f60028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f60029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f60030d;

    public f(int i7) {
        this.f60027a = i7;
    }

    public int a() {
        return this.f60030d;
    }

    public int b() {
        return this.f60027a;
    }

    public String c() {
        return this.f60028b;
    }

    public void d(int i7) {
        this.f60030d = i7;
    }

    public void e(String str) {
        this.f60029c = str;
    }

    public void f(String str) {
        this.f60028b = str;
    }

    public String toString() {
        return "BleHandShakeResponse{responseHead=" + this.f60027a + ", uuid='" + this.f60028b + "', pwd='" + this.f60029c + "', mtu=" + this.f60030d + '}';
    }
}
