package kotlinx.coroutines;

import kotlin.Unit;

/* JADX INFO: loaded from: classes7.dex */
public final class w extends b2 implements v {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final x f53234i0;

    public w(x xVar) {
        this.f53234i0 = xVar;
    }

    @Override // kotlinx.coroutines.f0
    public void C(Throwable th) {
        this.f53234i0.d(D());
    }

    @Override // kotlinx.coroutines.v
    public boolean b(Throwable th) {
        return D().T(th);
    }

    @Override // kotlinx.coroutines.v
    public z1 getParent() {
        return D();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C((Throwable) obj);
        return Unit.f48771a;
    }
}
