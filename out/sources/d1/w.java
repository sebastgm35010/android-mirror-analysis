package d1;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.z1;

/* JADX INFO: loaded from: classes7.dex */
public abstract class w {

    static final class a extends Lambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u f47325b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(u uVar) {
            super(2);
            this.f47325b = uVar;
        }

        public final Integer a(int i7, CoroutineContext.Element element) {
            CoroutineContext.Key key = element.getKey();
            CoroutineContext.Element element2 = this.f47325b.f47318f0.get(key);
            if (key != z1.f53241e0) {
                return Integer.valueOf(element != element2 ? Integer.MIN_VALUE : i7 + 1);
            }
            z1 z1Var = (z1) element2;
            z1 z1VarB = w.b((z1) element, z1Var);
            if (z1VarB == z1Var) {
                if (z1Var != null) {
                    i7++;
                }
                return Integer.valueOf(i7);
            }
            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + z1VarB + ", expected child of " + z1Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Number) obj).intValue(), (CoroutineContext.Element) obj2);
        }
    }

    public static final void a(u uVar, CoroutineContext coroutineContext) {
        if (((Number) coroutineContext.fold(0, new a(uVar))).intValue() == uVar.f47319g0) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + uVar.f47318f0 + ",\n\t\tbut emission happened in " + coroutineContext + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    public static final z1 b(z1 z1Var, z1 z1Var2) {
        while (z1Var != null) {
            if (z1Var == z1Var2) {
                return z1Var;
            }
            if (!(z1Var instanceof kotlinx.coroutines.internal.x)) {
                return z1Var;
            }
            z1Var = ((kotlinx.coroutines.internal.x) z1Var).Q0();
        }
        return null;
    }
}
