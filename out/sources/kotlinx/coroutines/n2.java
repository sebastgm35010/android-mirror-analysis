package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;

/* JADX INFO: loaded from: classes7.dex */
public final class n2 extends AbstractCoroutineContextElement implements z1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n2 f53143b = new n2();

    private n2() {
        super(z1.f53241e0);
    }

    @Override // kotlinx.coroutines.z1, c1.v
    public void a(CancellationException cancellationException) {
    }

    @Override // kotlinx.coroutines.z1
    public Sequence getChildren() {
        return SequencesKt__SequencesKt.e();
    }

    @Override // kotlinx.coroutines.z1
    public f1 h(Function1 function1) {
        return o2.f53144b;
    }

    @Override // kotlinx.coroutines.z1
    public boolean isActive() {
        return true;
    }

    @Override // kotlinx.coroutines.z1
    public boolean isCancelled() {
        return false;
    }

    @Override // kotlinx.coroutines.z1
    public v r(x xVar) {
        return o2.f53144b;
    }

    @Override // kotlinx.coroutines.z1
    public boolean start() {
        return false;
    }

    public String toString() {
        return "NonCancellable";
    }

    @Override // kotlinx.coroutines.z1
    public f1 u(boolean z6, boolean z7, Function1 function1) {
        return o2.f53144b;
    }

    @Override // kotlinx.coroutines.z1
    public CancellationException v() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // kotlinx.coroutines.z1
    public Object z(Continuation continuation) {
        throw new UnsupportedOperationException("This job is always active");
    }
}
