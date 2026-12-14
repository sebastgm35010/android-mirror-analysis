package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes7.dex */
abstract /* synthetic */ class o {

    public static final class a implements e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f52928b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ Function2 f52929f0;

        public a(e eVar, Function2 function2) {
            this.f52928b = eVar;
            this.f52929f0 = function2;
        }

        @Override // kotlinx.coroutines.flow.e
        public Object collect(f fVar, Continuation continuation) {
            Object objCollect = this.f52928b.collect(new b(new Ref.BooleanRef(), fVar, this.f52929f0), continuation);
            return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
        }
    }

    static final class b implements f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.BooleanRef f52930b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ f f52931f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ Function2 f52932g0;

        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f52933b;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            Object f52934f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            /* synthetic */ Object f52935g0;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            int f52937i0;

            a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f52935g0 = obj;
                this.f52937i0 |= Integer.MIN_VALUE;
                return b.this.emit(null, this);
            }
        }

        b(Ref.BooleanRef booleanRef, f fVar, Function2 function2) {
            this.f52930b = booleanRef;
            this.f52931f0 = fVar;
            this.f52932g0 = function2;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x0074  */
        /* JADX WARN: Code duplicated, block: B:33:0x0087 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:36:0x008b  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.f
        public final Object emit(Object obj, Continuation continuation) throws Throwable {
            a aVar;
            b bVar;
            f fVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i7 = aVar.f52937i0;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    aVar.f52937i0 = i7 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            } else {
                aVar = new a(continuation);
            }
            Object objInvoke = aVar.f52935g0;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i8 = aVar.f52937i0;
            if (i8 == 0) {
                ResultKt.b(objInvoke);
                if (this.f52930b.f49112b) {
                    f fVar2 = this.f52931f0;
                    aVar.f52937i0 = 1;
                    if (fVar2.emit(obj, aVar) == objC) {
                        return objC;
                    }
                    return Unit.f48771a;
                }
                Function2 function2 = this.f52932g0;
                aVar.f52933b = this;
                aVar.f52934f0 = obj;
                aVar.f52937i0 = 2;
                objInvoke = function2.invoke(obj, aVar);
                if (objInvoke == objC) {
                    return objC;
                }
                bVar = this;
                if (!((Boolean) objInvoke).booleanValue()) {
                    return Unit.f48771a;
                }
                bVar.f52930b.f49112b = true;
                fVar = bVar.f52931f0;
                aVar.f52933b = null;
                aVar.f52934f0 = null;
                aVar.f52937i0 = 3;
                if (fVar.emit(obj, aVar) == objC) {
                    return objC;
                }
            } else {
                if (i8 == 1) {
                    ResultKt.b(objInvoke);
                    return Unit.f48771a;
                }
                if (i8 == 2) {
                    obj = aVar.f52934f0;
                    bVar = (b) aVar.f52933b;
                    ResultKt.b(objInvoke);
                    if (!((Boolean) objInvoke).booleanValue()) {
                        return Unit.f48771a;
                    }
                    bVar.f52930b.f49112b = true;
                    fVar = bVar.f52931f0;
                    aVar.f52933b = null;
                    aVar.f52934f0 = null;
                    aVar.f52937i0 = 3;
                    if (fVar.emit(obj, aVar) == objC) {
                        return objC;
                    }
                } else {
                    if (i8 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(objInvoke);
                }
            }
            return Unit.f48771a;
        }
    }

    public static final e a(e eVar, Function2 function2) {
        return new a(eVar, function2);
    }
}
