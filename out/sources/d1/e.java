package d1;

import com.mapbox.search.result.SearchAddress;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e implements q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CoroutineContext f47252b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final int f47253f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final c1.e f47254g0;

    static final class a extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f47255b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private /* synthetic */ Object f47256f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.f f47257g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        final /* synthetic */ e f47258h0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(kotlinx.coroutines.flow.f fVar, e eVar, Continuation continuation) {
            super(2, continuation);
            this.f47257g0 = fVar;
            this.f47258h0 = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            a aVar = new a(this.f47257g0, this.f47258h0, continuation);
            aVar.f47256f0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.f47255b;
            if (i7 == 0) {
                ResultKt.b(obj);
                n0 n0Var = (n0) this.f47256f0;
                kotlinx.coroutines.flow.f fVar = this.f47257g0;
                c1.v vVarM = this.f47258h0.m(n0Var);
                this.f47255b = 1;
                if (kotlinx.coroutines.flow.g.n(fVar, vVarM, this) == objC) {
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

    static final class b extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f47259b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        /* synthetic */ Object f47260f0;

        b(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            b bVar = e.this.new b(continuation);
            bVar.f47260f0 = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(c1.t tVar, Continuation continuation) {
            return ((b) create(tVar, continuation)).invokeSuspend(Unit.f48771a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.f47259b;
            if (i7 == 0) {
                ResultKt.b(obj);
                c1.t tVar = (c1.t) this.f47260f0;
                e eVar = e.this;
                this.f47259b = 1;
                if (eVar.e(tVar, this) == objC) {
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
    }

    public e(CoroutineContext coroutineContext, int i7, c1.e eVar) {
        this.f47252b = coroutineContext;
        this.f47253f0 = i7;
        this.f47254g0 = eVar;
    }

    static /* synthetic */ Object d(e eVar, kotlinx.coroutines.flow.f fVar, Continuation continuation) {
        Object objE = o0.e(new a(fVar, eVar, null), continuation);
        return objE == kotlin.coroutines.intrinsics.a.c() ? objE : Unit.f48771a;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    @Override // d1.q
    public kotlinx.coroutines.flow.e b(CoroutineContext coroutineContext, int i7, c1.e eVar) {
        CoroutineContext coroutineContextPlus = coroutineContext.plus(this.f47252b);
        if (eVar == c1.e.SUSPEND) {
            int i8 = this.f47253f0;
            if (i8 != -3) {
                if (i7 == -3) {
                    i7 = i8;
                } else if (i8 != -2) {
                    if (i7 == -2) {
                        i7 = i8;
                    } else {
                        i7 += i8;
                        if (i7 < 0) {
                            i7 = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            eVar = this.f47254g0;
        }
        return (Intrinsics.e(coroutineContextPlus, this.f47252b) && i7 == this.f47253f0 && eVar == this.f47254g0) ? this : h(coroutineContextPlus, i7, eVar);
    }

    protected String c() {
        return null;
    }

    @Override // kotlinx.coroutines.flow.e
    public Object collect(kotlinx.coroutines.flow.f fVar, Continuation continuation) {
        return d(this, fVar, continuation);
    }

    protected abstract Object e(c1.t tVar, Continuation continuation);

    protected abstract e h(CoroutineContext coroutineContext, int i7, c1.e eVar);

    public kotlinx.coroutines.flow.e j() {
        return null;
    }

    public final Function2 k() {
        return new b(null);
    }

    public final int l() {
        int i7 = this.f47253f0;
        if (i7 == -3) {
            return -2;
        }
        return i7;
    }

    public c1.v m(n0 n0Var) {
        return c1.r.d(n0Var, this.f47252b, l(), this.f47254g0, p0.ATOMIC, null, k(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strC = c();
        if (strC != null) {
            arrayList.add(strC);
        }
        if (this.f47252b != EmptyCoroutineContext.f48964b) {
            arrayList.add("context=" + this.f47252b);
        }
        if (this.f47253f0 != -3) {
            arrayList.add("capacity=" + this.f47253f0);
        }
        if (this.f47254g0 != c1.e.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.f47254g0);
        }
        return r0.a(this) + '[' + CollectionsKt___CollectionsKt.p0(arrayList, SearchAddress.SEPARATOR, null, null, 0, null, null, 62, null) + ']';
    }
}
