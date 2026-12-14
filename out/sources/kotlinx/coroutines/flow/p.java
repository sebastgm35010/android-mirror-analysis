package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes7.dex */
abstract /* synthetic */ class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f52938a = kotlinx.coroutines.internal.a0.b("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, Integer.MAX_VALUE);

    static final class a extends SuspendLambda implements Function3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f52939b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private /* synthetic */ Object f52940f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        /* synthetic */ Object f52941g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        final /* synthetic */ Function2 f52942h0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function2 function2, Continuation continuation) {
            super(3, continuation);
            this.f52942h0 = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            f fVar;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.f52939b;
            if (i7 != 0) {
                if (i7 == 1) {
                    fVar = (f) this.f52940f0;
                    ResultKt.b(obj);
                } else {
                    if (i7 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return Unit.f48771a;
            }
            ResultKt.b(obj);
            fVar = (f) this.f52940f0;
            Object obj2 = this.f52941g0;
            Function2 function2 = this.f52942h0;
            this.f52940f0 = fVar;
            this.f52939b = 1;
            obj = function2.invoke(obj2, this);
            if (obj == objC) {
                return objC;
            }
            this.f52940f0 = null;
            this.f52939b = 2;
            if (fVar.emit(obj, this) == objC) {
                return objC;
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(f fVar, Object obj, Continuation continuation) {
            a aVar = new a(this.f52942h0, continuation);
            aVar.f52940f0 = fVar;
            aVar.f52941g0 = obj;
            return aVar.invokeSuspend(Unit.f48771a);
        }
    }

    public static final e a(e eVar, Function2 function2) {
        return g.C(eVar, new a(function2, null));
    }

    public static final e b(Iterable iterable) {
        return new d1.j(iterable, null, 0, null, 14, null);
    }

    public static final e c(e... eVarArr) {
        return g.y(ArraysKt___ArraysKt.x(eVarArr));
    }

    public static final e d(e eVar, Function3 function3) {
        return new d1.i(function3, eVar, null, 0, null, 28, null);
    }
}
