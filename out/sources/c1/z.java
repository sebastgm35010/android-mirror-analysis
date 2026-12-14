package c1;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public interface z {

    public static final class a {
        public static /* synthetic */ boolean a(z zVar, Throwable th, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
            }
            if ((i7 & 1) != 0) {
                th = null;
            }
            return zVar.D(th);
        }
    }

    boolean D(Throwable th);

    Object E(Object obj, Continuation continuation);

    void g(Function1 function1);

    Object m(Object obj);

    boolean q();
}
