package kotlinx.coroutines;

import kotlin.Unit;

/* JADX INFO: loaded from: classes7.dex */
public final class h1 extends g2 {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final f1 f53029i0;

    public h1(f1 f1Var) {
        this.f53029i0 = f1Var;
    }

    @Override // kotlinx.coroutines.f0
    public void C(Throwable th) {
        this.f53029i0.dispose();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C((Throwable) obj);
        return Unit.f48771a;
    }
}
