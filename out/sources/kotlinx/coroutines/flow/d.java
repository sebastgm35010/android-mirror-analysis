package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes7.dex */
final class d implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f52855b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Function1 f52856f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Function2 f52857g0;

    static final class a implements f {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f52859f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ f f52860g0;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.d$a$a, reason: collision with other inner class name */
        static final class C0242a extends ContinuationImpl {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f52861b;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            int f52863g0;

            C0242a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f52861b = obj;
                this.f52863g0 |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        a(Ref.ObjectRef objectRef, f fVar) {
            this.f52859f0 = objectRef;
            this.f52860g0 = fVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.f
        public final Object emit(Object obj, Continuation continuation) throws Throwable {
            C0242a c0242a;
            if (continuation instanceof C0242a) {
                c0242a = (C0242a) continuation;
                int i7 = c0242a.f52863g0;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    c0242a.f52863g0 = i7 - Integer.MIN_VALUE;
                } else {
                    c0242a = new C0242a(continuation);
                }
            } else {
                c0242a = new C0242a(continuation);
            }
            Object obj2 = c0242a.f52861b;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i8 = c0242a.f52863g0;
            if (i8 == 0) {
                ResultKt.b(obj2);
                Object objInvoke = d.this.f52856f0.invoke(obj);
                Object obj3 = this.f52859f0.f49119b;
                if (obj3 != d1.t.f47314a && ((Boolean) d.this.f52857g0.invoke(obj3, objInvoke)).booleanValue()) {
                    return Unit.f48771a;
                }
                this.f52859f0.f49119b = objInvoke;
                f fVar = this.f52860g0;
                c0242a.f52863g0 = 1;
                if (fVar.emit(obj, c0242a) == objC) {
                    return objC;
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

    public d(e eVar, Function1 function1, Function2 function2) {
        this.f52855b = eVar;
        this.f52856f0 = function1;
        this.f52857g0 = function2;
    }

    @Override // kotlinx.coroutines.flow.e
    public Object collect(f fVar, Continuation continuation) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f49119b = d1.t.f47314a;
        Object objCollect = this.f52855b.collect(new a(objectRef, fVar), continuation);
        return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
    }
}
