package kotlinx.coroutines;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends k1 {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final Thread f53046j0;

    public i(Thread thread) {
        this.f53046j0 = thread;
    }

    @Override // kotlinx.coroutines.l1
    protected Thread f0() {
        return this.f53046j0;
    }
}
