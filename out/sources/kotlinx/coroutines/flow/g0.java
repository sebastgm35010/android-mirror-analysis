package kotlinx.coroutines.flow;

import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes7.dex */
final class g0 implements e0 {

    static final class a extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f52872b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private /* synthetic */ Object f52873f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ i0 f52874g0;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.g0$a$a, reason: collision with other inner class name */
        static final class C0243a implements f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Ref.BooleanRef f52875b;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ f f52876f0;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.g0$a$a$a, reason: collision with other inner class name */
            static final class C0244a extends ContinuationImpl {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                /* synthetic */ Object f52877b;

                /* JADX INFO: renamed from: g0, reason: collision with root package name */
                int f52879g0;

                C0244a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f52877b = obj;
                    this.f52879g0 |= Integer.MIN_VALUE;
                    return C0243a.this.b(0, this);
                }
            }

            C0243a(Ref.BooleanRef booleanRef, f fVar) {
                this.f52875b = booleanRef;
                this.f52876f0 = fVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object b(int i7, Continuation continuation) throws Throwable {
                C0244a c0244a;
                if (continuation instanceof C0244a) {
                    c0244a = (C0244a) continuation;
                    int i8 = c0244a.f52879g0;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        c0244a.f52879g0 = i8 - Integer.MIN_VALUE;
                    } else {
                        c0244a = new C0244a(continuation);
                    }
                } else {
                    c0244a = new C0244a(continuation);
                }
                Object obj = c0244a.f52877b;
                Object objC = kotlin.coroutines.intrinsics.a.c();
                int i9 = c0244a.f52879g0;
                if (i9 == 0) {
                    ResultKt.b(obj);
                    if (i7 > 0) {
                        Ref.BooleanRef booleanRef = this.f52875b;
                        if (!booleanRef.f49112b) {
                            booleanRef.f49112b = true;
                            f fVar = this.f52876f0;
                            c0 c0Var = c0.START;
                            c0244a.f52879g0 = 1;
                            if (fVar.emit(c0Var, c0244a) == objC) {
                                return objC;
                            }
                        }
                    }
                    return Unit.f48771a;
                }
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return Unit.f48771a;
            }

            @Override // kotlinx.coroutines.flow.f
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return b(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(i0 i0Var, Continuation continuation) {
            super(2, continuation);
            this.f52874g0 = i0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            a aVar = new a(this.f52874g0, continuation);
            aVar.f52873f0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.f52872b;
            if (i7 == 0) {
                ResultKt.b(obj);
                f fVar = (f) this.f52873f0;
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                i0 i0Var = this.f52874g0;
                C0243a c0243a = new C0243a(booleanRef, fVar);
                this.f52872b = 1;
                if (i0Var.collect(c0243a, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(f fVar, Continuation continuation) {
            return ((a) create(fVar, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    @Override // kotlinx.coroutines.flow.e0
    public e a(i0 i0Var) {
        return g.t(new a(i0Var, null));
    }

    public String toString() {
        return "SharingStarted.Lazily";
    }
}
