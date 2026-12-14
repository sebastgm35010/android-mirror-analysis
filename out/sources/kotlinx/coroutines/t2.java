package kotlinx.coroutines;

import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes7.dex */
final class t2 extends g2 {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final Continuation f53229i0;

    public t2(Continuation continuation) {
        this.f53229i0 = continuation;
    }

    @Override // kotlinx.coroutines.f0
    public void C(Throwable th) {
        Continuation continuation = this.f53229i0;
        Result.Companion companion = Result.INSTANCE;
        continuation.resumeWith(Result.b(Unit.f48771a));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C((Throwable) obj);
        return Unit.f48771a;
    }
}
