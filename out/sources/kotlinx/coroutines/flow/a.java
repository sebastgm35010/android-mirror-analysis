package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements e {

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.a$a, reason: collision with other inner class name */
    static final class C0241a extends ContinuationImpl {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f52842b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        /* synthetic */ Object f52843f0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        int f52845h0;

        C0241a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f52843f0 = obj;
            this.f52845h0 |= Integer.MIN_VALUE;
            return a.this.collect(null, this);
        }
    }

    public abstract Object c(f fVar, Continuation continuation);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.e
    public final Object collect(f fVar, Continuation continuation) throws Throwable {
        C0241a c0241a;
        Throwable th;
        d1.u uVar;
        if (continuation instanceof C0241a) {
            c0241a = (C0241a) continuation;
            int i7 = c0241a.f52845h0;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c0241a.f52845h0 = i7 - Integer.MIN_VALUE;
            } else {
                c0241a = new C0241a(continuation);
            }
        } else {
            c0241a = new C0241a(continuation);
        }
        Object obj = c0241a.f52843f0;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = c0241a.f52845h0;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uVar = (d1.u) c0241a.f52842b;
            try {
                ResultKt.b(obj);
                uVar.releaseIntercepted();
                return Unit.f48771a;
            } catch (Throwable th2) {
                th = th2;
                uVar.releaseIntercepted();
                throw th;
            }
        }
        ResultKt.b(obj);
        d1.u uVar2 = new d1.u(fVar, c0241a.getContext());
        try {
            c0241a.f52842b = uVar2;
            c0241a.f52845h0 = 1;
            if (c(uVar2, c0241a) == objC) {
                return objC;
            }
            uVar = uVar2;
            uVar.releaseIntercepted();
            return Unit.f48771a;
        } catch (Throwable th3) {
            th = th3;
            uVar = uVar2;
            uVar.releaseIntercepted();
            throw th;
        }
    }
}
