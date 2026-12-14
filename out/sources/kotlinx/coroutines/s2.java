package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* JADX INFO: loaded from: classes7.dex */
final class s2 extends g2 {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final q f53159i0;

    public s2(q qVar) {
        this.f53159i0 = qVar;
    }

    @Override // kotlinx.coroutines.f0
    public void C(Throwable th) {
        Object objG0 = D().g0();
        if (objG0 instanceof d0) {
            q qVar = this.f53159i0;
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.b(ResultKt.a(((d0) objG0).f52820a)));
        } else {
            q qVar2 = this.f53159i0;
            Result.Companion companion2 = Result.INSTANCE;
            qVar2.resumeWith(Result.b(i2.h(objG0)));
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C((Throwable) obj);
        return Unit.f48771a;
    }
}
