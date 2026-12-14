package d1;

import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.n0;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends e {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final Iterable f47285h0;

    static final class a extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f47286b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.e f47287f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ x f47288g0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(kotlinx.coroutines.flow.e eVar, x xVar, Continuation continuation) {
            super(2, continuation);
            this.f47287f0 = eVar;
            this.f47288g0 = xVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new a(this.f47287f0, this.f47288g0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.f47286b;
            if (i7 == 0) {
                ResultKt.b(obj);
                kotlinx.coroutines.flow.e eVar = this.f47287f0;
                x xVar = this.f47288g0;
                this.f47286b = 1;
                if (eVar.collect(xVar, this) == objC) {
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

    public /* synthetic */ j(Iterable iterable, CoroutineContext coroutineContext, int i7, c1.e eVar, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(iterable, (i8 & 2) != 0 ? EmptyCoroutineContext.f48964b : coroutineContext, (i8 & 4) != 0 ? -2 : i7, (i8 & 8) != 0 ? c1.e.SUSPEND : eVar);
    }

    @Override // d1.e
    protected Object e(c1.t tVar, Continuation continuation) {
        x xVar = new x(tVar);
        Iterator it = this.f47285h0.iterator();
        while (it.hasNext()) {
            kotlinx.coroutines.l.d(tVar, null, null, new a((kotlinx.coroutines.flow.e) it.next(), xVar, null), 3, null);
        }
        return Unit.f48771a;
    }

    @Override // d1.e
    protected e h(CoroutineContext coroutineContext, int i7, c1.e eVar) {
        return new j(this.f47285h0, coroutineContext, i7, eVar);
    }

    @Override // d1.e
    public c1.v m(n0 n0Var) {
        return c1.r.c(n0Var, this.f47252b, this.f47253f0, k());
    }

    public j(Iterable iterable, CoroutineContext coroutineContext, int i7, c1.e eVar) {
        super(coroutineContext, i7, eVar);
        this.f47285h0 = iterable;
    }
}
