package kotlinx.coroutines;

import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes7.dex */
final class e1 implements f1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Future f52839b;

    public e1(Future future) {
        this.f52839b = future;
    }

    @Override // kotlinx.coroutines.f1
    public void dispose() {
        this.f52839b.cancel(false);
    }

    public String toString() {
        return "DisposableFutureHandle[" + this.f52839b + ']';
    }
}
