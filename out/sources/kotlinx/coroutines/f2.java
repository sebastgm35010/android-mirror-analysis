package kotlinx.coroutines;

import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class f2 {
    public static final b0 a(z1 z1Var) {
        return new c2(z1Var);
    }

    public static /* synthetic */ b0 b(z1 z1Var, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z1Var = null;
        }
        return d2.a(z1Var);
    }

    public static final void c(CoroutineContext coroutineContext, CancellationException cancellationException) {
        z1 z1Var = (z1) coroutineContext.get(z1.f53241e0);
        if (z1Var != null) {
            z1Var.a(cancellationException);
        }
    }

    public static /* synthetic */ void d(CoroutineContext coroutineContext, CancellationException cancellationException, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            cancellationException = null;
        }
        d2.c(coroutineContext, cancellationException);
    }

    public static final void e(z1 z1Var, CancellationException cancellationException) {
        Iterator f52632a = z1Var.getChildren().getF52632a();
        while (f52632a.hasNext()) {
            ((z1) f52632a.next()).a(cancellationException);
        }
    }

    public static /* synthetic */ void f(z1 z1Var, CancellationException cancellationException, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            cancellationException = null;
        }
        d2.e(z1Var, cancellationException);
    }

    public static final f1 g(z1 z1Var, f1 f1Var) {
        return z1Var.h(new h1(f1Var));
    }

    public static final void h(CoroutineContext coroutineContext) {
        z1 z1Var = (z1) coroutineContext.get(z1.f53241e0);
        if (z1Var != null) {
            d2.j(z1Var);
        }
    }

    public static final void i(z1 z1Var) {
        if (!z1Var.isActive()) {
            throw z1Var.v();
        }
    }

    public static final z1 j(CoroutineContext coroutineContext) {
        z1 z1Var = (z1) coroutineContext.get(z1.f53241e0);
        if (z1Var != null) {
            return z1Var;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + coroutineContext).toString());
    }
}
