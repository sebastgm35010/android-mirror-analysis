package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public interface p extends Continuation {

    public static final class a {
        public static /* synthetic */ Object a(p pVar, Object obj, Object obj2, int i7, Object obj3) {
            if (obj3 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryResume");
            }
            if ((i7 & 2) != 0) {
                obj2 = null;
            }
            return pVar.t(obj, obj2);
        }
    }

    Object A(Object obj, Object obj2, Function1 function1);

    void B(j0 j0Var, Object obj);

    void b(Object obj, Function1 function1);

    boolean e(Throwable th);

    boolean isActive();

    boolean isCancelled();

    boolean isCompleted();

    void s(Object obj);

    Object t(Object obj, Object obj2);

    void w(Function1 function1);

    Object x(Throwable th);
}
