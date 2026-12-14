package kotlinx.coroutines;

/* JADX INFO: loaded from: classes7.dex */
public abstract class i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final kotlinx.coroutines.internal.z f53052a = new kotlinx.coroutines.internal.z("COMPLETING_ALREADY");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final kotlinx.coroutines.internal.z f53053b = new kotlinx.coroutines.internal.z("COMPLETING_WAITING_CHILDREN");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final kotlinx.coroutines.internal.z f53054c = new kotlinx.coroutines.internal.z("COMPLETING_RETRY");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final kotlinx.coroutines.internal.z f53055d = new kotlinx.coroutines.internal.z("TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final kotlinx.coroutines.internal.z f53056e = new kotlinx.coroutines.internal.z("SEALED");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final i1 f53057f = new i1(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final i1 f53058g = new i1(true);

    public static final Object g(Object obj) {
        return obj instanceof u1 ? new v1((u1) obj) : obj;
    }

    public static final Object h(Object obj) {
        u1 u1Var;
        v1 v1Var = obj instanceof v1 ? (v1) obj : null;
        return (v1Var == null || (u1Var = v1Var.f53233a) == null) ? obj : u1Var;
    }
}
