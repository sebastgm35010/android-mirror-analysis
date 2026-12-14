package c1;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.z1;

/* JADX INFO: loaded from: classes7.dex */
public abstract class r {

    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f1801b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        Object f1802f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        /* synthetic */ Object f1803g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        int f1804h0;

        a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f1803g0 = obj;
            this.f1804h0 |= Integer.MIN_VALUE;
            return r.a(null, null, this);
        }
    }

    static final class b extends Lambda implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.p f1805b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(kotlinx.coroutines.p pVar) {
            super(1);
            this.f1805b = pVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.f48771a;
        }

        public final void invoke(Throwable th) {
            kotlinx.coroutines.p pVar = this.f1805b;
            Result.Companion companion = Result.INSTANCE;
            pVar.resumeWith(Result.b(Unit.f48771a));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(t tVar, Function0 function0, Continuation continuation) throws Throwable {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i7 = aVar.f1804h0;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                aVar.f1804h0 = i7 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f1803g0;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = aVar.f1804h0;
        try {
            if (i8 == 0) {
                ResultKt.b(obj);
                if (aVar.getF48726b().get(z1.f53241e0) != tVar) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context".toString());
                }
                aVar.f1801b = tVar;
                aVar.f1802f0 = function0;
                aVar.f1804h0 = 1;
                kotlinx.coroutines.q qVar = new kotlinx.coroutines.q(IntrinsicsKt__IntrinsicsJvmKt.b(aVar), 1);
                qVar.z();
                tVar.g(new b(qVar));
                Object objU = qVar.u();
                if (objU == kotlin.coroutines.intrinsics.a.c()) {
                    DebugProbesKt.c(aVar);
                }
                if (objU == objC) {
                    return objC;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function0 = (Function0) aVar.f1802f0;
                ResultKt.b(obj);
            }
            function0.invoke();
            return Unit.f48771a;
        } catch (Throwable th) {
            function0.invoke();
            throw th;
        }
    }

    public static final v b(n0 n0Var, CoroutineContext coroutineContext, int i7, e eVar, p0 p0Var, Function1 function1, Function2 function2) {
        s sVar = new s(i0.e(n0Var, coroutineContext), i.b(i7, eVar, null, 4, null));
        if (function1 != null) {
            sVar.h(function1);
        }
        sVar.P0(p0Var, sVar, function2);
        return sVar;
    }

    public static final v c(n0 n0Var, CoroutineContext coroutineContext, int i7, Function2 function2) {
        return b(n0Var, coroutineContext, i7, e.SUSPEND, p0.DEFAULT, null, function2);
    }

    public static /* synthetic */ v d(n0 n0Var, CoroutineContext coroutineContext, int i7, e eVar, p0 p0Var, Function1 function1, Function2 function2, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f48964b;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if ((i8 & 2) != 0) {
            i7 = 0;
        }
        int i9 = i7;
        if ((i8 & 4) != 0) {
            eVar = e.SUSPEND;
        }
        e eVar2 = eVar;
        if ((i8 & 8) != 0) {
            p0Var = p0.DEFAULT;
        }
        p0 p0Var2 = p0Var;
        if ((i8 & 16) != 0) {
            function1 = null;
        }
        return b(n0Var, coroutineContext2, i9, eVar2, p0Var2, function1, function2);
    }
}
