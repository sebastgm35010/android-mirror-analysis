package kotlinx.coroutines;

import kotlin.Unit;

/* JADX INFO: loaded from: classes7.dex */
final class g1 extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f1 f53024b;

    public g1(f1 f1Var) {
        this.f53024b = f1Var;
    }

    @Override // kotlinx.coroutines.o
    public void a(Throwable th) {
        this.f53024b.dispose();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return Unit.f48771a;
    }

    public String toString() {
        return "DisposeOnCancel[" + this.f53024b + ']';
    }
}
