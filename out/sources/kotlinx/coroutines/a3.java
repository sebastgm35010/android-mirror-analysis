package kotlinx.coroutines;

/* JADX INFO: loaded from: classes7.dex */
public final class a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a3 f52808a = new a3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f52809b = new ThreadLocal();

    private a3() {
    }

    public final j1 a() {
        return (j1) f52809b.get();
    }

    public final j1 b() {
        ThreadLocal threadLocal = f52809b;
        j1 j1Var = (j1) threadLocal.get();
        if (j1Var != null) {
            return j1Var;
        }
        j1 j1VarA = m1.a();
        threadLocal.set(j1VarA);
        return j1VarA;
    }

    public final void c() {
        f52809b.set(null);
    }

    public final void d(j1 j1Var) {
        f52809b.set(j1Var);
    }
}
