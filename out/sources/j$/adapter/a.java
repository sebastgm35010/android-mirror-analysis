package j$.adapter;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f47996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f47997b;

    static {
        boolean z6;
        try {
            Class.forName("java.util.StringJoiner");
        } catch (ClassNotFoundException unused) {
        }
        boolean z7 = false;
        try {
            Class.forName("java.nio.file.FileSystems");
            z6 = true;
        } catch (ClassNotFoundException unused2) {
            z6 = false;
        }
        f47996a = z6;
        try {
            Class.forName("android.os.Build");
            z7 = true;
        } catch (ClassNotFoundException unused3) {
        }
        f47997b = z7;
    }
}
