package kotlinx.coroutines.internal;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.m0;

/* JADX INFO: loaded from: classes7.dex */
public abstract class t {

    static final class a extends Lambda implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f53115b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ Object f53116f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ CoroutineContext f53117g0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function1 function1, Object obj, CoroutineContext coroutineContext) {
            super(1);
            this.f53115b = function1;
            this.f53116f0 = obj;
            this.f53117g0 = coroutineContext;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.f48771a;
        }

        public final void invoke(Throwable th) {
            t.b(this.f53115b, this.f53116f0, this.f53117g0);
        }
    }

    public static final Function1 a(Function1 function1, Object obj, CoroutineContext coroutineContext) {
        return new a(function1, obj, coroutineContext);
    }

    public static final void b(Function1 function1, Object obj, CoroutineContext coroutineContext) {
        j0 j0VarC = c(function1, obj, null);
        if (j0VarC != null) {
            m0.a(coroutineContext, j0VarC);
        }
    }

    public static final j0 c(Function1 function1, Object obj, j0 j0Var) {
        try {
            function1.invoke(obj);
        } catch (Throwable th) {
            if (j0Var == null || j0Var.getCause() == th) {
                return new j0("Exception in undelivered element handler for " + obj, th);
            }
            kotlin.b.a(j0Var, th);
        }
        return j0Var;
    }

    public static /* synthetic */ j0 d(Function1 function1, Object obj, j0 j0Var, int i7, Object obj2) {
        if ((i7 & 2) != 0) {
            j0Var = null;
        }
        return c(function1, obj, j0Var);
    }
}
