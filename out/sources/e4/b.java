package e4;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f47390a;

    private b() {
    }

    public static synchronized b a() {
        try {
            if (f47390a == null) {
                f47390a = new b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f47390a;
    }

    public i2.g b() {
        return null;
    }
}
