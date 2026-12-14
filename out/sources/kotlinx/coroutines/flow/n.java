package kotlinx.coroutines.flow;

import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.z1;

/* JADX INFO: loaded from: classes7.dex */
abstract /* synthetic */ class n {

    public static final class a implements e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f52912b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ Function3 f52913f0;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.n$a$a, reason: collision with other inner class name */
        public static final class C0245a extends ContinuationImpl {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f52914b;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            int f52915f0;

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            Object f52917h0;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            Object f52918i0;

            public C0245a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f52914b = obj;
                this.f52915f0 |= Integer.MIN_VALUE;
                return a.this.collect(null, this);
            }
        }

        public a(e eVar, Function3 function3) {
            this.f52912b = eVar;
            this.f52913f0 = function3;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.e
        public Object collect(f fVar, Continuation continuation) throws Throwable {
            C0245a c0245a;
            a aVar;
            if (continuation instanceof C0245a) {
                c0245a = (C0245a) continuation;
                int i7 = c0245a.f52915f0;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    c0245a.f52915f0 = i7 - Integer.MIN_VALUE;
                } else {
                    c0245a = new C0245a(continuation);
                }
            } else {
                c0245a = new C0245a(continuation);
            }
            Object objF = c0245a.f52914b;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i8 = c0245a.f52915f0;
            if (i8 != 0) {
                if (i8 == 1) {
                    fVar = (f) c0245a.f52918i0;
                    aVar = (a) c0245a.f52917h0;
                    ResultKt.b(objF);
                } else {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(objF);
                }
                return Unit.f48771a;
            }
            ResultKt.b(objF);
            e eVar = this.f52912b;
            c0245a.f52917h0 = this;
            c0245a.f52918i0 = fVar;
            c0245a.f52915f0 = 1;
            objF = g.f(eVar, fVar, c0245a);
            if (objF == objC) {
                return objC;
            }
            aVar = this;
            Throwable th = (Throwable) objF;
            if (th != null) {
                Function3 function3 = aVar.f52913f0;
                c0245a.f52917h0 = null;
                c0245a.f52918i0 = null;
                c0245a.f52915f0 = 2;
                InlineMarker.c(6);
                Object objInvoke = function3.invoke(fVar, th, c0245a);
                InlineMarker.c(7);
                if (objInvoke == objC) {
                    return objC;
                }
            }
            return Unit.f48771a;
        }
    }

    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f52919b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        /* synthetic */ Object f52920f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        int f52921g0;

        b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f52920f0 = obj;
            this.f52921g0 |= Integer.MIN_VALUE;
            return g.f(null, null, this);
        }
    }

    static final class c implements f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f52922b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f52923f0;

        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f52924b;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            /* synthetic */ Object f52925f0;

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            int f52927h0;

            a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f52925f0 = obj;
                this.f52927h0 |= Integer.MIN_VALUE;
                return c.this.emit(null, this);
            }
        }

        c(f fVar, Ref.ObjectRef objectRef) {
            this.f52922b = fVar;
            this.f52923f0 = objectRef;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.f
        public final Object emit(Object obj, Continuation continuation) throws Throwable {
            a aVar;
            c cVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i7 = aVar.f52927h0;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    aVar.f52927h0 = i7 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            } else {
                aVar = new a(continuation);
            }
            Object obj2 = aVar.f52925f0;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i8 = aVar.f52927h0;
            if (i8 != 0) {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cVar = (c) aVar.f52924b;
                try {
                    ResultKt.b(obj2);
                    return Unit.f48771a;
                } catch (Throwable th) {
                    th = th;
                    cVar.f52923f0.f49119b = th;
                    throw th;
                }
            }
            ResultKt.b(obj2);
            try {
                f fVar = this.f52922b;
                aVar.f52924b = this;
                aVar.f52927h0 = 1;
                if (fVar.emit(obj, aVar) == objC) {
                    return objC;
                }
                return Unit.f48771a;
            } catch (Throwable th2) {
                th = th2;
                cVar = this;
                cVar.f52923f0.f49119b = th;
                throw th;
            }
        }
    }

    public static final e a(e eVar, Function3 function3) {
        return new a(eVar, function3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(e eVar, f fVar, Continuation continuation) throws Throwable {
        b bVar;
        Ref.ObjectRef objectRef;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i7 = bVar.f52921g0;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                bVar.f52921g0 = i7 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f52920f0;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = bVar.f52921g0;
        if (i8 == 0) {
            ResultKt.b(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            try {
                f cVar = new c(fVar, objectRef2);
                bVar.f52919b = objectRef2;
                bVar.f52921g0 = 1;
                if (eVar.collect(cVar, bVar) == objC) {
                    return objC;
                }
                return null;
            } catch (Throwable th) {
                th = th;
                objectRef = objectRef2;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) bVar.f52919b;
            try {
                ResultKt.b(obj);
                return null;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        Throwable th3 = (Throwable) objectRef.f49119b;
        if (d(th, th3) || c(th, bVar.getF48726b())) {
            throw th;
        }
        if (th3 == null) {
            return th;
        }
        if (th instanceof CancellationException) {
            kotlin.b.a(th3, th);
            throw th3;
        }
        kotlin.b.a(th, th3);
        throw th;
    }

    private static final boolean c(Throwable th, CoroutineContext coroutineContext) {
        z1 z1Var = (z1) coroutineContext.get(z1.f53241e0);
        if (z1Var == null || !z1Var.isCancelled()) {
            return false;
        }
        return d(th, z1Var.v());
    }

    private static final boolean d(Throwable th, Throwable th2) {
        return th2 != null && Intrinsics.e(th2, th);
    }
}
