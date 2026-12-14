package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class t extends d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f53225c = AtomicIntegerFieldUpdater.newUpdater(t.class, "_resumed");

    @NotNull
    private volatile /* synthetic */ int _resumed;

    public t(Continuation continuation, Throwable th, boolean z6) {
        if (th == null) {
            th = new CancellationException("Continuation " + continuation + " was cancelled normally");
        }
        super(th, z6);
        this._resumed = 0;
    }

    public final boolean c() {
        return f53225c.compareAndSet(this, 0, 1);
    }
}
