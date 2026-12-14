package c1;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes7.dex */
public interface v {

    public static final class a {
        public static /* synthetic */ void a(v vVar, CancellationException cancellationException, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i7 & 1) != 0) {
                cancellationException = null;
            }
            vVar.a(cancellationException);
        }
    }

    Object C(Continuation continuation);

    void a(CancellationException cancellationException);

    h iterator();

    Object o();

    Object p(Continuation continuation);
}
