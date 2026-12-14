package t3;

/* JADX INFO: loaded from: classes7.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static s3.b f60219a;

    public static void a(String str) {
        s3.b bVar = f60219a;
        if (bVar != null) {
            bVar.a(3, str);
        }
    }

    public static void b(String str) {
        s3.b bVar = f60219a;
        if (bVar != null) {
            bVar.a(6, str);
        }
    }

    public static void c(s3.b bVar) {
        f60219a = bVar;
    }

    public static void d(String str) {
        s3.b bVar = f60219a;
        if (bVar != null) {
            bVar.a(2, str);
        }
    }
}
