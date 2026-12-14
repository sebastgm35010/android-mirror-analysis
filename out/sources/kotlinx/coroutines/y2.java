package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
public interface y2 extends CoroutineContext.Element {

    public static final class a {
        public static Object a(y2 y2Var, Object obj, Function2 function2) {
            return CoroutineContext.Element.DefaultImpls.a(y2Var, obj, function2);
        }

        public static CoroutineContext b(y2 y2Var, CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.d(y2Var, coroutineContext);
        }
    }

    Object G(CoroutineContext coroutineContext);

    void i(CoroutineContext coroutineContext, Object obj);
}
