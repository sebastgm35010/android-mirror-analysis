package kotlinx.coroutines;

import kotlin.Unit;

/* JADX INFO: loaded from: classes7.dex */
final class u2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j0 f53231b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final p f53232f0;

    public u2(j0 j0Var, p pVar) {
        this.f53231b = j0Var;
        this.f53232f0 = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f53232f0.B(this.f53231b, Unit.f48771a);
    }
}
