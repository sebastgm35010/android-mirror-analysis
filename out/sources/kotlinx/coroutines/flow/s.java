package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;

/* JADX INFO: loaded from: classes7.dex */
abstract /* synthetic */ class s {

    public static final class a implements e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f52973b;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.s$a$a, reason: collision with other inner class name */
        public static final class C0248a implements f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f52974b;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.s$a$a$a, reason: collision with other inner class name */
            public static final class C0249a extends ContinuationImpl {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                /* synthetic */ Object f52975b;

                /* JADX INFO: renamed from: f0, reason: collision with root package name */
                int f52976f0;

                public C0249a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f52975b = obj;
                    this.f52976f0 |= Integer.MIN_VALUE;
                    return C0248a.this.emit(null, this);
                }
            }

            public C0248a(f fVar) {
                this.f52974b = fVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.f
            public final Object emit(Object obj, Continuation continuation) throws Throwable {
                C0249a c0249a;
                if (continuation instanceof C0249a) {
                    c0249a = (C0249a) continuation;
                    int i7 = c0249a.f52976f0;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        c0249a.f52976f0 = i7 - Integer.MIN_VALUE;
                    } else {
                        c0249a = new C0249a(continuation);
                    }
                } else {
                    c0249a = new C0249a(continuation);
                }
                Object obj2 = c0249a.f52975b;
                Object objC = kotlin.coroutines.intrinsics.a.c();
                int i8 = c0249a.f52976f0;
                if (i8 == 0) {
                    ResultKt.b(obj2);
                    f fVar = this.f52974b;
                    if (obj != null) {
                        c0249a.f52976f0 = 1;
                        if (fVar.emit(obj, c0249a) == objC) {
                            return objC;
                        }
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj2);
                }
                return Unit.f48771a;
            }
        }

        public a(e eVar) {
            this.f52973b = eVar;
        }

        @Override // kotlinx.coroutines.flow.e
        public Object collect(f fVar, Continuation continuation) {
            Object objCollect = this.f52973b.collect(new C0248a(fVar), continuation);
            return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
        }
    }

    public static final class b implements e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f52978b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ Function2 f52979f0;

        public static final class a implements f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f52980b;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ Function2 f52981f0;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.s$b$a$a, reason: collision with other inner class name */
            public static final class C0250a extends ContinuationImpl {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                /* synthetic */ Object f52982b;

                /* JADX INFO: renamed from: f0, reason: collision with root package name */
                int f52983f0;

                /* JADX INFO: renamed from: h0, reason: collision with root package name */
                Object f52985h0;

                /* JADX INFO: renamed from: i0, reason: collision with root package name */
                Object f52986i0;

                public C0250a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f52982b = obj;
                    this.f52983f0 |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(f fVar, Function2 function2) {
                this.f52980b = fVar;
                this.f52981f0 = function2;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.f
            public final Object emit(Object obj, Continuation continuation) throws Throwable {
                C0250a c0250a;
                Object obj2;
                f fVar;
                if (continuation instanceof C0250a) {
                    c0250a = (C0250a) continuation;
                    int i7 = c0250a.f52983f0;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        c0250a.f52983f0 = i7 - Integer.MIN_VALUE;
                    } else {
                        c0250a = new C0250a(continuation);
                    }
                } else {
                    c0250a = new C0250a(continuation);
                }
                Object obj3 = c0250a.f52982b;
                Object objC = kotlin.coroutines.intrinsics.a.c();
                int i8 = c0250a.f52983f0;
                if (i8 != 0) {
                    if (i8 == 1) {
                        fVar = (f) c0250a.f52986i0;
                        obj2 = c0250a.f52985h0;
                        ResultKt.b(obj3);
                    } else {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.b(obj3);
                    }
                    return Unit.f48771a;
                }
                ResultKt.b(obj3);
                f fVar2 = this.f52980b;
                Function2 function2 = this.f52981f0;
                c0250a.f52985h0 = obj;
                c0250a.f52986i0 = fVar2;
                c0250a.f52983f0 = 1;
                InlineMarker.c(6);
                Object objInvoke = function2.invoke(obj, c0250a);
                InlineMarker.c(7);
                if (objInvoke == objC) {
                    return objC;
                }
                obj2 = obj;
                fVar = fVar2;
                c0250a.f52985h0 = null;
                c0250a.f52986i0 = null;
                c0250a.f52983f0 = 2;
                if (fVar.emit(obj2, c0250a) == objC) {
                    return objC;
                }
                return Unit.f48771a;
            }
        }

        public b(e eVar, Function2 function2) {
            this.f52978b = eVar;
            this.f52979f0 = function2;
        }

        @Override // kotlinx.coroutines.flow.e
        public Object collect(f fVar, Continuation continuation) {
            Object objCollect = this.f52978b.collect(new a(fVar, this.f52979f0), continuation);
            return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
        }
    }

    public static final e a(e eVar) {
        return new a(eVar);
    }

    public static final e b(e eVar, Function2 function2) {
        return new b(eVar, function2);
    }
}
