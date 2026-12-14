package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
abstract /* synthetic */ class t {

    public static final class a implements e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e[] f52987b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ Function4 f52988f0;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.t$a$a, reason: collision with other inner class name */
        public static final class C0251a extends SuspendLambda implements Function3 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f52989b;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            private /* synthetic */ Object f52990f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            /* synthetic */ Object f52991g0;

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            final /* synthetic */ Function4 f52992h0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0251a(Continuation continuation, Function4 function4) {
                super(3, continuation);
                this.f52992h0 = function4;
            }

            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(f fVar, Object[] objArr, Continuation continuation) {
                C0251a c0251a = new C0251a(continuation, this.f52992h0);
                c0251a.f52990f0 = fVar;
                c0251a.f52991g0 = objArr;
                return c0251a.invokeSuspend(Unit.f48771a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                f fVar;
                Object objC = kotlin.coroutines.intrinsics.a.c();
                int i7 = this.f52989b;
                if (i7 != 0) {
                    if (i7 == 1) {
                        fVar = (f) this.f52990f0;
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
                fVar = (f) this.f52990f0;
                Object[] objArr = (Object[]) this.f52991g0;
                Function4 function4 = this.f52992h0;
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                Object obj4 = objArr[2];
                this.f52990f0 = fVar;
                this.f52989b = 1;
                InlineMarker.c(6);
                obj = function4.invoke(obj2, obj3, obj4, this);
                InlineMarker.c(7);
                if (obj == objC) {
                    return objC;
                }
                this.f52990f0 = null;
                this.f52989b = 2;
                if (fVar.emit(obj, this) == objC) {
                    return objC;
                }
                return Unit.f48771a;
            }
        }

        public a(e[] eVarArr, Function4 function4) {
            this.f52987b = eVarArr;
            this.f52988f0 = function4;
        }

        @Override // kotlinx.coroutines.flow.e
        public Object collect(f fVar, Continuation continuation) {
            Object objA = d1.l.a(fVar, this.f52987b, t.e(), new C0251a(null, this.f52988f0), continuation);
            return objA == kotlin.coroutines.intrinsics.a.c() ? objA : Unit.f48771a;
        }
    }

    public static final class b implements e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f52993b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ e f52994f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ Function3 f52995g0;

        public b(e eVar, e eVar2, Function3 function3) {
            this.f52993b = eVar;
            this.f52994f0 = eVar2;
            this.f52995g0 = function3;
        }

        @Override // kotlinx.coroutines.flow.e
        public Object collect(f fVar, Continuation continuation) {
            Object objA = d1.l.a(fVar, new e[]{this.f52993b, this.f52994f0}, t.e(), new c(this.f52995g0, null), continuation);
            return objA == kotlin.coroutines.intrinsics.a.c() ? objA : Unit.f48771a;
        }
    }

    static final class c extends SuspendLambda implements Function3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f52996b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private /* synthetic */ Object f52997f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        /* synthetic */ Object f52998g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        final /* synthetic */ Function3 f52999h0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Function3 function3, Continuation continuation) {
            super(3, continuation);
            this.f52999h0 = function3;
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(f fVar, Object[] objArr, Continuation continuation) {
            c cVar = new c(this.f52999h0, continuation);
            cVar.f52997f0 = fVar;
            cVar.f52998g0 = objArr;
            return cVar.invokeSuspend(Unit.f48771a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            f fVar;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.f52996b;
            if (i7 != 0) {
                if (i7 == 1) {
                    fVar = (f) this.f52997f0;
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
            fVar = (f) this.f52997f0;
            Object[] objArr = (Object[]) this.f52998g0;
            Function3 function3 = this.f52999h0;
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            this.f52997f0 = fVar;
            this.f52996b = 1;
            obj = function3.invoke(obj2, obj3, this);
            if (obj == objC) {
                return objC;
            }
            this.f52997f0 = null;
            this.f52996b = 2;
            if (fVar.emit(obj, this) == objC) {
                return objC;
            }
            return Unit.f48771a;
        }
    }

    static final class d extends Lambda implements Function0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f53000b = new d();

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Void invoke() {
            return null;
        }
    }

    public static final e b(e eVar, e eVar2, Function3 function3) {
        return g.u(eVar, eVar2, function3);
    }

    public static final e c(e eVar, e eVar2, e eVar3, Function4 function4) {
        return new a(new e[]{eVar, eVar2, eVar3}, function4);
    }

    public static final e d(e eVar, e eVar2, Function3 function3) {
        return new b(eVar, eVar2, function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0 e() {
        return d.f53000b;
    }
}
