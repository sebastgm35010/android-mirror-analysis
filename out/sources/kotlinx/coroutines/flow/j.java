package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.z1;

/* JADX INFO: loaded from: classes7.dex */
abstract /* synthetic */ class j {

    static final class a extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f52894b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ e f52895f0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(e eVar, Continuation continuation) {
            super(2, continuation);
            this.f52895f0 = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new a(this.f52895f0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.f52894b;
            if (i7 == 0) {
                ResultKt.b(obj);
                e eVar = this.f52895f0;
                this.f52894b = 1;
                if (g.h(eVar, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(n0 n0Var, Continuation continuation) {
            return ((a) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public static final Object a(e eVar, Continuation continuation) {
        Object objCollect = eVar.collect(d1.s.f47313b, continuation);
        return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
    }

    public static final Object b(e eVar, Function2 function2, Continuation continuation) {
        Object objH = g.h(k.b(g.x(eVar, function2), 0, null, 2, null), continuation);
        return objH == kotlin.coroutines.intrinsics.a.c() ? objH : Unit.f48771a;
    }

    public static final Object c(f fVar, e eVar, Continuation continuation) {
        g.p(fVar);
        Object objCollect = eVar.collect(fVar, continuation);
        return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
    }

    public static final z1 d(e eVar, n0 n0Var) {
        return kotlinx.coroutines.l.d(n0Var, null, null, new a(eVar, null), 3, null);
    }
}
