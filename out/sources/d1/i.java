package d1;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.z1;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends g {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final Function3 f47266i0;

    static final class a extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f47267b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private /* synthetic */ Object f47268f0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.f f47270h0;

        /* JADX INFO: renamed from: d1.i$a$a, reason: collision with other inner class name */
        static final class C0201a implements kotlinx.coroutines.flow.f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef f47271b;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ n0 f47272f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            final /* synthetic */ i f47273g0;

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.f f47274h0;

            /* JADX INFO: renamed from: d1.i$a$a$a, reason: collision with other inner class name */
            static final class C0202a extends SuspendLambda implements Function2 {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f47275b;

                /* JADX INFO: renamed from: f0, reason: collision with root package name */
                final /* synthetic */ i f47276f0;

                /* JADX INFO: renamed from: g0, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.flow.f f47277g0;

                /* JADX INFO: renamed from: h0, reason: collision with root package name */
                final /* synthetic */ Object f47278h0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0202a(i iVar, kotlinx.coroutines.flow.f fVar, Object obj, Continuation continuation) {
                    super(2, continuation);
                    this.f47276f0 = iVar;
                    this.f47277g0 = fVar;
                    this.f47278h0 = obj;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C0202a(this.f47276f0, this.f47277g0, this.f47278h0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objC = kotlin.coroutines.intrinsics.a.c();
                    int i7 = this.f47275b;
                    if (i7 == 0) {
                        ResultKt.b(obj);
                        Function3 function3 = this.f47276f0.f47266i0;
                        kotlinx.coroutines.flow.f fVar = this.f47277g0;
                        Object obj2 = this.f47278h0;
                        this.f47275b = 1;
                        if (function3.invoke(fVar, obj2, this) == objC) {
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
                    return ((C0202a) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
                }
            }

            /* JADX INFO: renamed from: d1.i$a$a$b */
            static final class b extends ContinuationImpl {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f47279b;

                /* JADX INFO: renamed from: f0, reason: collision with root package name */
                Object f47280f0;

                /* JADX INFO: renamed from: g0, reason: collision with root package name */
                Object f47281g0;

                /* JADX INFO: renamed from: h0, reason: collision with root package name */
                /* synthetic */ Object f47282h0;

                /* JADX INFO: renamed from: j0, reason: collision with root package name */
                int f47284j0;

                b(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f47282h0 = obj;
                    this.f47284j0 |= Integer.MIN_VALUE;
                    return C0201a.this.emit(null, this);
                }
            }

            C0201a(Ref.ObjectRef objectRef, n0 n0Var, i iVar, kotlinx.coroutines.flow.f fVar) {
                this.f47271b = objectRef;
                this.f47272f0 = n0Var;
                this.f47273g0 = iVar;
                this.f47274h0 = fVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.f
            public final Object emit(Object obj, Continuation continuation) throws Throwable {
                b bVar;
                C0201a c0201a;
                if (continuation instanceof b) {
                    bVar = (b) continuation;
                    int i7 = bVar.f47284j0;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        bVar.f47284j0 = i7 - Integer.MIN_VALUE;
                    } else {
                        bVar = new b(continuation);
                    }
                } else {
                    bVar = new b(continuation);
                }
                Object obj2 = bVar.f47282h0;
                Object objC = kotlin.coroutines.intrinsics.a.c();
                int i8 = bVar.f47284j0;
                if (i8 == 0) {
                    ResultKt.b(obj2);
                    z1 z1Var = (z1) this.f47271b.f49119b;
                    if (z1Var != null) {
                        z1Var.a(new k());
                        bVar.f47279b = this;
                        bVar.f47280f0 = obj;
                        bVar.f47281g0 = z1Var;
                        bVar.f47284j0 = 1;
                        if (z1Var.z(bVar) == objC) {
                            return objC;
                        }
                    }
                    c0201a = this;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = bVar.f47280f0;
                    c0201a = (C0201a) bVar.f47279b;
                    ResultKt.b(obj2);
                }
                c0201a.f47271b.f49119b = kotlinx.coroutines.l.d(c0201a.f47272f0, null, p0.UNDISPATCHED, new C0202a(c0201a.f47273g0, c0201a.f47274h0, obj, null), 1, null);
                return Unit.f48771a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(kotlinx.coroutines.flow.f fVar, Continuation continuation) {
            super(2, continuation);
            this.f47270h0 = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            a aVar = i.this.new a(this.f47270h0, continuation);
            aVar.f47268f0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.f47267b;
            if (i7 == 0) {
                ResultKt.b(obj);
                n0 n0Var = (n0) this.f47268f0;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                i iVar = i.this;
                kotlinx.coroutines.flow.e eVar = iVar.f47262h0;
                C0201a c0201a = new C0201a(objectRef, n0Var, iVar, this.f47270h0);
                this.f47267b = 1;
                if (eVar.collect(c0201a, this) == objC) {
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

    public /* synthetic */ i(Function3 function3, kotlinx.coroutines.flow.e eVar, CoroutineContext coroutineContext, int i7, c1.e eVar2, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(function3, eVar, (i8 & 4) != 0 ? EmptyCoroutineContext.f48964b : coroutineContext, (i8 & 8) != 0 ? -2 : i7, (i8 & 16) != 0 ? c1.e.SUSPEND : eVar2);
    }

    @Override // d1.e
    protected e h(CoroutineContext coroutineContext, int i7, c1.e eVar) {
        return new i(this.f47266i0, this.f47262h0, coroutineContext, i7, eVar);
    }

    @Override // d1.g
    protected Object q(kotlinx.coroutines.flow.f fVar, Continuation continuation) {
        Object objE = o0.e(new a(fVar, null), continuation);
        return objE == kotlin.coroutines.intrinsics.a.c() ? objE : Unit.f48771a;
    }

    public i(Function3 function3, kotlinx.coroutines.flow.e eVar, CoroutineContext coroutineContext, int i7, c1.e eVar2) {
        super(eVar, coroutineContext, i7, eVar2);
        this.f47266i0 = function3;
    }
}
