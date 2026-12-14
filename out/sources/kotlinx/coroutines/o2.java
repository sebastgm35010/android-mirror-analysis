package kotlinx.coroutines;

/* JADX INFO: loaded from: classes7.dex */
public final class o2 implements f1, v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o2 f53144b = new o2();

    private o2() {
    }

    @Override // kotlinx.coroutines.v
    public boolean b(Throwable th) {
        return false;
    }

    @Override // kotlinx.coroutines.f1
    public void dispose() {
    }

    @Override // kotlinx.coroutines.v
    public z1 getParent() {
        return null;
    }

    public String toString() {
        return "NonDisposableHandle";
    }
}
