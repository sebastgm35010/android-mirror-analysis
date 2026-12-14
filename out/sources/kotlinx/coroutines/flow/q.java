package kotlinx.coroutines.flow;

import java.util.NoSuchElementException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes7.dex */
abstract /* synthetic */ class q {

    public static final class a implements f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f52943b;

        public a(Ref.ObjectRef objectRef) {
            this.f52943b = objectRef;
        }

        @Override // kotlinx.coroutines.flow.f
        public Object emit(Object obj, Continuation continuation) {
            this.f52943b.f49119b = obj;
            throw new d1.a(this);
        }
    }

    public static final class b implements f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2 f52944b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f52945f0;

        public static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f52946b;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            /* synthetic */ Object f52947f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            int f52948g0;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            Object f52950i0;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f52947f0 = obj;
                this.f52948g0 |= Integer.MIN_VALUE;
                return b.this.emit(null, this);
            }
        }

        public b(Function2 function2, Ref.ObjectRef objectRef) {
            this.f52944b = function2;
            this.f52945f0 = objectRef;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.f
        public Object emit(Object obj, Continuation continuation) throws Throwable {
            a aVar;
            b bVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i7 = aVar.f52948g0;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    aVar.f52948g0 = i7 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            } else {
                aVar = new a(continuation);
            }
            Object objInvoke = aVar.f52947f0;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i8 = aVar.f52948g0;
            if (i8 == 0) {
                ResultKt.b(objInvoke);
                Function2 function2 = this.f52944b;
                aVar.f52946b = this;
                aVar.f52950i0 = obj;
                aVar.f52948g0 = 1;
                InlineMarker.c(6);
                objInvoke = function2.invoke(obj, aVar);
                InlineMarker.c(7);
                if (objInvoke == objC) {
                    return objC;
                }
                bVar = this;
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = aVar.f52950i0;
                bVar = (b) aVar.f52946b;
                ResultKt.b(objInvoke);
            }
            if (!((Boolean) objInvoke).booleanValue()) {
                return Unit.f48771a;
            }
            bVar.f52945f0.f49119b = obj;
            throw new d1.a(bVar);
        }
    }

    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f52951b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        Object f52952f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        /* synthetic */ Object f52953g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        int f52954h0;

        c(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f52953g0 = obj;
            this.f52954h0 |= Integer.MIN_VALUE;
            return g.r(null, this);
        }
    }

    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f52955b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        Object f52956f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        Object f52957g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        /* synthetic */ Object f52958h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        int f52959i0;

        d(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f52958h0 = obj;
            this.f52959i0 |= Integer.MIN_VALUE;
            return g.s(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(e eVar, Continuation continuation) throws Throwable {
        c cVar;
        Ref.ObjectRef objectRef;
        d1.a e7;
        f fVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i7 = cVar.f52954h0;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                cVar.f52954h0 = i7 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.f52953g0;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = cVar.f52954h0;
        if (i8 == 0) {
            ResultKt.b(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.f49119b = d1.t.f47314a;
            f aVar = new a(objectRef2);
            try {
                cVar.f52951b = objectRef2;
                cVar.f52952f0 = aVar;
                cVar.f52954h0 = 1;
                if (eVar.collect(aVar, cVar) == objC) {
                    return objC;
                }
                objectRef = objectRef2;
            } catch (d1.a e8) {
                objectRef = objectRef2;
                e7 = e8;
                fVar = aVar;
                d1.p.a(e7, fVar);
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fVar = (a) cVar.f52952f0;
            objectRef = (Ref.ObjectRef) cVar.f52951b;
            try {
                ResultKt.b(obj);
            } catch (d1.a e9) {
                e7 = e9;
                d1.p.a(e7, fVar);
            }
        }
        Object obj2 = objectRef.f49119b;
        if (obj2 != d1.t.f47314a) {
            return obj2;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(e eVar, Function2 function2, Continuation continuation) throws Throwable {
        d dVar;
        Function2 function3;
        Ref.ObjectRef objectRef;
        d1.a e7;
        f fVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i7 = dVar.f52959i0;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                dVar.f52959i0 = i7 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object obj = dVar.f52958h0;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = dVar.f52959i0;
        if (i8 == 0) {
            ResultKt.b(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.f49119b = d1.t.f47314a;
            f bVar = new b(function2, objectRef2);
            try {
                dVar.f52955b = function2;
                dVar.f52956f0 = objectRef2;
                dVar.f52957g0 = bVar;
                dVar.f52959i0 = 1;
                if (eVar.collect(bVar, dVar) == objC) {
                    return objC;
                }
                function3 = function2;
                objectRef = objectRef2;
            } catch (d1.a e8) {
                function3 = function2;
                objectRef = objectRef2;
                e7 = e8;
                fVar = bVar;
                d1.p.a(e7, fVar);
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fVar = (b) dVar.f52957g0;
            objectRef = (Ref.ObjectRef) dVar.f52956f0;
            function3 = (Function2) dVar.f52955b;
            try {
                ResultKt.b(obj);
            } catch (d1.a e9) {
                e7 = e9;
                d1.p.a(e7, fVar);
            }
        }
        Object obj2 = objectRef.f49119b;
        if (obj2 != d1.t.f47314a) {
            return obj2;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate " + function3);
    }
}
