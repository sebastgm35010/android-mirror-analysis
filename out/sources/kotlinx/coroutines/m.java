package kotlinx.coroutines;

import java.util.concurrent.Future;
import kotlin.Unit;

/* JADX INFO: loaded from: classes7.dex */
final class m extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Future f53140b;

    public m(Future future) {
        this.f53140b = future;
    }

    @Override // kotlinx.coroutines.o
    public void a(Throwable th) {
        if (th != null) {
            this.f53140b.cancel(false);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return Unit.f48771a;
    }

    public String toString() {
        return "CancelFutureOnCancel[" + this.f53140b + ']';
    }
}
