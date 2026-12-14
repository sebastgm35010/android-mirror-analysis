package kotlinx.coroutines;

/* JADX INFO: loaded from: classes7.dex */
public abstract class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f53226a = kotlinx.coroutines.internal.a0.e("kotlinx.coroutines.main.delay", false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final w0 f53227b = b();

    public static final w0 a() {
        return f53227b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final w0 b() {
        if (!f53226a) {
            return s0.f53156j0;
        }
        l2 l2VarC = d1.c();
        return (kotlinx.coroutines.internal.r.c(l2VarC) || !(l2VarC instanceof w0)) ? s0.f53156j0 : (w0) l2VarC;
    }
}
