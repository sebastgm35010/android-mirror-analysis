package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes7.dex */
public interface z1 extends CoroutineContext.Element {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final b f53241e0 = b.f53242b;

    public static final class a {
        public static /* synthetic */ void a(z1 z1Var, CancellationException cancellationException, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i7 & 1) != 0) {
                cancellationException = null;
            }
            z1Var.a(cancellationException);
        }

        public static Object b(z1 z1Var, Object obj, Function2 function2) {
            return CoroutineContext.Element.DefaultImpls.a(z1Var, obj, function2);
        }

        public static CoroutineContext.Element c(z1 z1Var, CoroutineContext.Key key) {
            return CoroutineContext.Element.DefaultImpls.b(z1Var, key);
        }

        public static /* synthetic */ f1 d(z1 z1Var, boolean z6, boolean z7, Function1 function1, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
            }
            if ((i7 & 1) != 0) {
                z6 = false;
            }
            if ((i7 & 2) != 0) {
                z7 = true;
            }
            return z1Var.u(z6, z7, function1);
        }

        public static CoroutineContext e(z1 z1Var, CoroutineContext.Key key) {
            return CoroutineContext.Element.DefaultImpls.c(z1Var, key);
        }

        public static CoroutineContext f(z1 z1Var, CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.d(z1Var, coroutineContext);
        }
    }

    public static final class b implements CoroutineContext.Key {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ b f53242b = new b();

        private b() {
        }
    }

    void a(CancellationException cancellationException);

    Sequence getChildren();

    f1 h(Function1 function1);

    boolean isActive();

    boolean isCancelled();

    v r(x xVar);

    boolean start();

    f1 u(boolean z6, boolean z7, Function1 function1);

    CancellationException v();

    Object z(Continuation continuation);
}
