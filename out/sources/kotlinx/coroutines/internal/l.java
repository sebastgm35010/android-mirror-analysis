package kotlinx.coroutines.internal;

/* JADX INFO: loaded from: classes7.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f53096a = new z("CONDITION_FALSE");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f53097b = new z("LIST_EMPTY");

    public static final Object a() {
        return f53096a;
    }

    public static final m b(Object obj) {
        m mVar;
        v vVar = obj instanceof v ? (v) obj : null;
        return (vVar == null || (mVar = vVar.f53118a) == null) ? (m) obj : mVar;
    }
}
