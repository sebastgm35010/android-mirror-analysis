package c1;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.o1;

/* JADX INFO: loaded from: classes7.dex */
abstract /* synthetic */ class l {
    public static final void a(v vVar, Throwable th) {
        CancellationException cancellationExceptionA = null;
        if (th != null) {
            cancellationExceptionA = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionA == null) {
                cancellationExceptionA = o1.a("Channel was consumed, consumer had failed", th);
            }
        }
        vVar.a(cancellationExceptionA);
    }
}
