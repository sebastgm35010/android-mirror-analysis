package d1;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.internal.d0;

/* JADX INFO: loaded from: classes7.dex */
final class a0 implements kotlinx.coroutines.flow.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CoroutineContext f47241b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final Object f47242f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Function2 f47243g0;

    static final class a extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f47244b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        /* synthetic */ Object f47245f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.f f47246g0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(kotlinx.coroutines.flow.f fVar, Continuation continuation) {
            super(2, continuation);
            this.f47246g0 = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            a aVar = new a(this.f47246g0, continuation);
            aVar.f47245f0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.f47244b;
            if (i7 == 0) {
                ResultKt.b(obj);
                Object obj2 = this.f47245f0;
                kotlinx.coroutines.flow.f fVar = this.f47246g0;
                this.f47244b = 1;
                if (fVar.emit(obj2, this) == objC) {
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
        public final Object invoke(Object obj, Continuation continuation) {
            return ((a) create(obj, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public a0(kotlinx.coroutines.flow.f fVar, CoroutineContext coroutineContext) {
        this.f47241b = coroutineContext;
        this.f47242f0 = d0.b(coroutineContext);
        this.f47243g0 = new a(fVar, null);
    }

    @Override // kotlinx.coroutines.flow.f
    public Object emit(Object obj, Continuation continuation) {
        Object objB = f.b(this.f47241b, obj, this.f47242f0, this.f47243g0, continuation);
        return objB == kotlin.coroutines.intrinsics.a.c() ? objB : Unit.f48771a;
    }
}
