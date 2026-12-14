package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.z1;

/* JADX INFO: loaded from: classes7.dex */
abstract /* synthetic */ class r {

    static final class a extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f52960b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ e0 f52961f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ e f52962g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        final /* synthetic */ u f52963h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        final /* synthetic */ Object f52964i0;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.r$a$a, reason: collision with other inner class name */
        static final class C0246a extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f52965b;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            /* synthetic */ int f52966f0;

            C0246a(Continuation continuation) {
                super(2, continuation);
            }

            public final Object c(int i7, Continuation continuation) {
                return ((C0246a) create(Integer.valueOf(i7), continuation)).invokeSuspend(Unit.f48771a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C0246a c0246a = new C0246a(continuation);
                c0246a.f52966f0 = ((Number) obj).intValue();
                return c0246a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return c(((Number) obj).intValue(), (Continuation) obj2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                kotlin.coroutines.intrinsics.a.c();
                if (this.f52965b != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return Boxing.a(this.f52966f0 > 0);
            }
        }

        static final class b extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f52967b;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            /* synthetic */ Object f52968f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            final /* synthetic */ e f52969g0;

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            final /* synthetic */ u f52970h0;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            final /* synthetic */ Object f52971i0;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.r$a$b$a, reason: collision with other inner class name */
            public /* synthetic */ class C0247a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f52972a;

                static {
                    int[] iArr = new int[c0.values().length];
                    iArr[c0.START.ordinal()] = 1;
                    iArr[c0.STOP.ordinal()] = 2;
                    iArr[c0.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                    f52972a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(e eVar, u uVar, Object obj, Continuation continuation) {
                super(2, continuation);
                this.f52969g0 = eVar;
                this.f52970h0 = uVar;
                this.f52971i0 = obj;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(c0 c0Var, Continuation continuation) {
                return ((b) create(c0Var, continuation)).invokeSuspend(Unit.f48771a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                b bVar = new b(this.f52969g0, this.f52970h0, this.f52971i0, continuation);
                bVar.f52968f0 = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objC = kotlin.coroutines.intrinsics.a.c();
                int i7 = this.f52967b;
                if (i7 == 0) {
                    ResultKt.b(obj);
                    int i8 = C0247a.f52972a[((c0) this.f52968f0).ordinal()];
                    if (i8 == 1) {
                        e eVar = this.f52969g0;
                        u uVar = this.f52970h0;
                        this.f52967b = 1;
                        if (eVar.collect(uVar, this) == objC) {
                            return objC;
                        }
                    } else if (i8 == 3) {
                        Object obj2 = this.f52971i0;
                        if (obj2 == a0.f52846a) {
                            this.f52970h0.f();
                        } else {
                            this.f52970h0.g(obj2);
                        }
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(e0 e0Var, e eVar, u uVar, Object obj, Continuation continuation) {
            super(2, continuation);
            this.f52961f0 = e0Var;
            this.f52962g0 = eVar;
            this.f52963h0 = uVar;
            this.f52964i0 = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new a(this.f52961f0, this.f52962g0, this.f52963h0, this.f52964i0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0068 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            e eVar;
            u uVar;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.f52960b;
            if (i7 != 0) {
                if (i7 != 1) {
                    if (i7 == 2) {
                        ResultKt.b(obj);
                        eVar = this.f52962g0;
                        uVar = this.f52963h0;
                        this.f52960b = 3;
                        if (eVar.collect(uVar, this) == objC) {
                            return objC;
                        }
                    } else if (i7 != 3 && i7 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                ResultKt.b(obj);
            } else {
                ResultKt.b(obj);
                e0 e0Var = this.f52961f0;
                e0.a aVar = e0.f52868a;
                if (e0Var == aVar.c()) {
                    e eVar2 = this.f52962g0;
                    u uVar2 = this.f52963h0;
                    this.f52960b = 1;
                    if (eVar2.collect(uVar2, this) == objC) {
                        return objC;
                    }
                } else if (this.f52961f0 == aVar.d()) {
                    i0 i0VarI = this.f52963h0.i();
                    C0246a c0246a = new C0246a(null);
                    this.f52960b = 2;
                    if (g.s(i0VarI, c0246a, this) == objC) {
                        return objC;
                    }
                    eVar = this.f52962g0;
                    uVar = this.f52963h0;
                    this.f52960b = 3;
                    if (eVar.collect(uVar, this) == objC) {
                        return objC;
                    }
                } else {
                    e eVarL = g.l(this.f52961f0.a(this.f52963h0.i()));
                    b bVar = new b(this.f52962g0, this.f52963h0, this.f52964i0, null);
                    this.f52960b = 4;
                    if (g.i(eVarL, bVar, this) == objC) {
                        return objC;
                    }
                }
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(n0 n0Var, Continuation continuation) {
            return ((a) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public static final i0 a(v vVar) {
        return new w(vVar, null);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    private static final d0 b(e eVar, int i7) {
        d1.e eVar2;
        e eVarJ;
        int iF = kotlin.ranges.d.f(i7, c1.f.f1790a0.a()) - i7;
        if (!(eVar instanceof d1.e) || (eVarJ = (eVar2 = (d1.e) eVar).j()) == null) {
            return new d0(eVar, iF, c1.e.SUSPEND, EmptyCoroutineContext.f48964b);
        }
        int i8 = eVar2.f47253f0;
        if (i8 != -3 && i8 != -2 && i8 != 0) {
            iF = i8;
        } else if (eVar2.f47254g0 == c1.e.SUSPEND) {
            if (i8 == 0) {
                iF = 0;
            }
        } else if (i7 == 0) {
            iF = 1;
        } else {
            iF = 0;
        }
        return new d0(eVarJ, iF, eVar2.f47254g0, eVar2.f47252b);
    }

    private static final z1 c(n0 n0Var, CoroutineContext coroutineContext, e eVar, u uVar, e0 e0Var, Object obj) {
        return kotlinx.coroutines.j.c(n0Var, coroutineContext, Intrinsics.e(e0Var, e0.f52868a.c()) ? p0.DEFAULT : p0.UNDISPATCHED, new a(e0Var, eVar, uVar, obj, null));
    }

    public static final i0 d(e eVar, n0 n0Var, e0 e0Var, Object obj) {
        d0 d0VarB = b(eVar, 1);
        v vVarA = k0.a(obj);
        return new w(vVarA, c(n0Var, d0VarB.f52867d, d0VarB.f52864a, vVarA, e0Var, obj));
    }
}
