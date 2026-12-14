package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
final class y1 extends g2 {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final Function1 f53239i0;

    public y1(Function1 function1) {
        this.f53239i0 = function1;
    }

    @Override // kotlinx.coroutines.f0
    public void C(Throwable th) {
        this.f53239i0.invoke(th);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C((Throwable) obj);
        return Unit.f48771a;
    }
}
