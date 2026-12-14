package kotlinx.coroutines;

import kotlin.Unit;

/* JADX INFO: loaded from: classes7.dex */
final class r2 extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlinx.coroutines.internal.m f53155b;

    public r2(kotlinx.coroutines.internal.m mVar) {
        this.f53155b = mVar;
    }

    @Override // kotlinx.coroutines.o
    public void a(Throwable th) {
        this.f53155b.x();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return Unit.f48771a;
    }

    public String toString() {
        return "RemoveOnCancel[" + this.f53155b + ']';
    }
}
