package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class x1 extends b2 {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f53236j0 = AtomicIntegerFieldUpdater.newUpdater(x1.class, "_invoked");

    @NotNull
    private volatile /* synthetic */ int _invoked = 0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final Function1 f53237i0;

    public x1(Function1 function1) {
        this.f53237i0 = function1;
    }

    @Override // kotlinx.coroutines.f0
    public void C(Throwable th) {
        if (f53236j0.compareAndSet(this, 0, 1)) {
            this.f53237i0.invoke(th);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C((Throwable) obj);
        return Unit.f48771a;
    }
}
