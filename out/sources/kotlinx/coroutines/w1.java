package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
final class w1 extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f53235b;

    public w1(Function1 function1) {
        this.f53235b = function1;
    }

    @Override // kotlinx.coroutines.o
    public void a(Throwable th) {
        this.f53235b.invoke(th);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return Unit.f48771a;
    }

    public String toString() {
        return "InvokeOnCancel[" + r0.a(this.f53235b) + '@' + r0.b(this) + ']';
    }
}
