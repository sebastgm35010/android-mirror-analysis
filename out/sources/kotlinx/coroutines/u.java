package kotlinx.coroutines;

import kotlin.Unit;

/* JADX INFO: loaded from: classes7.dex */
public final class u extends b2 {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final q f53230i0;

    public u(q qVar) {
        this.f53230i0 = qVar;
    }

    @Override // kotlinx.coroutines.f0
    public void C(Throwable th) {
        q qVar = this.f53230i0;
        qVar.H(qVar.r(D()));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C((Throwable) obj);
        return Unit.f48771a;
    }
}
