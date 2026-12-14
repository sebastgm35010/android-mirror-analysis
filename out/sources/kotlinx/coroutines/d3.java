package kotlinx.coroutines;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d3 {

    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f52825b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        Object f52826f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        Object f52827g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        /* synthetic */ Object f52828h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        int f52829i0;

        a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f52828h0 = obj;
            this.f52829i0 |= Integer.MIN_VALUE;
            return d3.c(0L, null, this);
        }
    }

    public static final b3 a(long j7, z1 z1Var) {
        return new b3("Timed out waiting for " + j7 + " ms", z1Var);
    }

    private static final Object b(c3 c3Var, Function2 function2) {
        d2.h(c3Var, x0.b(c3Var.f53119g0.getF48726b()).m(c3Var.f52817h0, c3Var, c3Var.getF48726b()));
        return e1.b.c(c3Var, c3Var, function2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(long j7, Function2 function2, Continuation continuation) throws Throwable {
        a aVar;
        Ref.ObjectRef objectRef;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i7 = aVar.f52829i0;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                aVar.f52829i0 = i7 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f52828h0;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = aVar.f52829i0;
        if (i8 == 0) {
            ResultKt.b(obj);
            if (j7 <= 0) {
                return null;
            }
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            try {
                aVar.f52826f0 = function2;
                aVar.f52827g0 = objectRef2;
                aVar.f52825b = j7;
                aVar.f52829i0 = 1;
                c3 c3Var = new c3(j7, aVar);
                objectRef2.f49119b = c3Var;
                Object objB = b(c3Var, function2);
                if (objB == kotlin.coroutines.intrinsics.a.c()) {
                    DebugProbesKt.c(aVar);
                }
                return objB == objC ? objC : objB;
            } catch (b3 e7) {
                e = e7;
                objectRef = objectRef2;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) aVar.f52827g0;
            try {
                ResultKt.b(obj);
                return obj;
            } catch (b3 e8) {
                e = e8;
            }
        }
        if (e.f52810b == objectRef.f49119b) {
            return null;
        }
        throw e;
    }
}
