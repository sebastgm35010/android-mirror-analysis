package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
final class b extends c {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final Function2 f52847i0;

    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f52848b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        /* synthetic */ Object f52849f0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        int f52851h0;

        a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f52849f0 = obj;
            this.f52851h0 |= Integer.MIN_VALUE;
            return b.this.e(null, this);
        }
    }

    public /* synthetic */ b(Function2 function2, CoroutineContext coroutineContext, int i7, c1.e eVar, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, (i8 & 2) != 0 ? EmptyCoroutineContext.f48964b : coroutineContext, (i8 & 4) != 0 ? -2 : i7, (i8 & 8) != 0 ? c1.e.SUSPEND : eVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.c, d1.e
    protected Object e(c1.t tVar, Continuation continuation) throws Throwable {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i7 = aVar.f52851h0;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                aVar.f52851h0 = i7 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f52849f0;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = aVar.f52851h0;
        if (i8 == 0) {
            ResultKt.b(obj);
            aVar.f52848b = tVar;
            aVar.f52851h0 = 1;
            if (super.e(tVar, aVar) == objC) {
                return objC;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tVar = (c1.t) aVar.f52848b;
            ResultKt.b(obj);
        }
        if (tVar.q()) {
            return Unit.f48771a;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    @Override // kotlinx.coroutines.flow.c, d1.e
    protected d1.e h(CoroutineContext coroutineContext, int i7, c1.e eVar) {
        return new b(this.f52847i0, coroutineContext, i7, eVar);
    }

    public b(Function2 function2, CoroutineContext coroutineContext, int i7, c1.e eVar) {
        super(function2, coroutineContext, i7, eVar);
        this.f52847i0 = function2;
    }
}
