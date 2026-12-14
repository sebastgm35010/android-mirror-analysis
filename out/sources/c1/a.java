package c1;

import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends c1.c implements c1.f {

    /* JADX INFO: renamed from: c1.a$a, reason: collision with other inner class name */
    private static final class C0019a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f1757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f1758b = c1.b.f1775d;

        public C0019a(a aVar) {
            this.f1757a = aVar;
        }

        private final boolean b(Object obj) throws Throwable {
            if (!(obj instanceof m)) {
                return true;
            }
            m mVar = (m) obj;
            if (mVar.f1798h0 == null) {
                return false;
            }
            throw kotlinx.coroutines.internal.y.a(mVar.J());
        }

        private final Object c(Continuation continuation) {
            kotlinx.coroutines.q qVarB = kotlinx.coroutines.s.b(IntrinsicsKt__IntrinsicsJvmKt.b(continuation));
            d dVar = new d(this, qVarB);
            while (true) {
                if (this.f1757a.J(dVar)) {
                    this.f1757a.U(qVarB, dVar);
                    break;
                }
                Object objS = this.f1757a.S();
                d(objS);
                if (objS instanceof m) {
                    m mVar = (m) objS;
                    if (mVar.f1798h0 != null) {
                        Result.Companion companion = Result.INSTANCE;
                        qVarB.resumeWith(Result.b(ResultKt.a(mVar.J())));
                        break;
                    }
                    Result.Companion companion2 = Result.INSTANCE;
                    qVarB.resumeWith(Result.b(Boxing.a(false)));
                    break;
                }
                if (objS != c1.b.f1775d) {
                    Boolean boolA = Boxing.a(true);
                    Function1 function1 = this.f1757a.f1780b;
                    qVarB.b(boolA, function1 != null ? kotlinx.coroutines.internal.t.a(function1, objS, qVarB.getF48726b()) : null);
                    break;
                }
            }
            Object objU = qVarB.u();
            if (objU == kotlin.coroutines.intrinsics.a.c()) {
                DebugProbesKt.c(continuation);
            }
            return objU;
        }

        @Override // c1.h
        public Object a(Continuation continuation) {
            Object obj = this.f1758b;
            kotlinx.coroutines.internal.z zVar = c1.b.f1775d;
            if (obj != zVar) {
                return Boxing.a(b(obj));
            }
            Object objS = this.f1757a.S();
            this.f1758b = objS;
            return objS != zVar ? Boxing.a(b(objS)) : c(continuation);
        }

        public final void d(Object obj) {
            this.f1758b = obj;
        }

        @Override // c1.h
        public Object next() throws Throwable {
            Object obj = this.f1758b;
            if (obj instanceof m) {
                throw kotlinx.coroutines.internal.y.a(((m) obj).J());
            }
            kotlinx.coroutines.internal.z zVar = c1.b.f1775d;
            if (obj == zVar) {
                throw new IllegalStateException("'hasNext' should be called prior to 'next' invocation");
            }
            this.f1758b = zVar;
            return obj;
        }
    }

    private static class b extends u {

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public final kotlinx.coroutines.p f1759h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public final int f1760i0;

        public b(kotlinx.coroutines.p pVar, int i7) {
            this.f1759h0 = pVar;
            this.f1760i0 = i7;
        }

        @Override // c1.u
        public void E(m mVar) {
            if (this.f1760i0 == 1) {
                this.f1759h0.resumeWith(Result.b(j.b(j.f1794b.a(mVar.f1798h0))));
                return;
            }
            kotlinx.coroutines.p pVar = this.f1759h0;
            Result.Companion companion = Result.INSTANCE;
            pVar.resumeWith(Result.b(ResultKt.a(mVar.J())));
        }

        public final Object F(Object obj) {
            return this.f1760i0 == 1 ? j.b(j.f1794b.c(obj)) : obj;
        }

        @Override // c1.w
        public void d(Object obj) {
            this.f1759h0.s(kotlinx.coroutines.r.f53154a);
        }

        @Override // c1.w
        public kotlinx.coroutines.internal.z e(Object obj, kotlinx.coroutines.internal.m.b bVar) {
            if (this.f1759h0.A(F(obj), null, D(obj)) == null) {
                return null;
            }
            return kotlinx.coroutines.r.f53154a;
        }

        @Override // kotlinx.coroutines.internal.m
        public String toString() {
            return "ReceiveElement@" + r0.b(this) + "[receiveMode=" + this.f1760i0 + ']';
        }
    }

    private static final class c extends b {

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public final Function1 f1761j0;

        public c(kotlinx.coroutines.p pVar, int i7, Function1 function1) {
            super(pVar, i7);
            this.f1761j0 = function1;
        }

        @Override // c1.u
        public Function1 D(Object obj) {
            return kotlinx.coroutines.internal.t.a(this.f1761j0, obj, this.f1759h0.getF48726b());
        }
    }

    private static class d extends u {

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public final C0019a f1762h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public final kotlinx.coroutines.p f1763i0;

        public d(C0019a c0019a, kotlinx.coroutines.p pVar) {
            this.f1762h0 = c0019a;
            this.f1763i0 = pVar;
        }

        @Override // c1.u
        public Function1 D(Object obj) {
            Function1 function1 = this.f1762h0.f1757a.f1780b;
            if (function1 != null) {
                return kotlinx.coroutines.internal.t.a(function1, obj, this.f1763i0.getF48726b());
            }
            return null;
        }

        @Override // c1.u
        public void E(m mVar) {
            Object objA = mVar.f1798h0 == null ? kotlinx.coroutines.p.a.a(this.f1763i0, Boolean.FALSE, null, 2, null) : this.f1763i0.x(mVar.J());
            if (objA != null) {
                this.f1762h0.d(mVar);
                this.f1763i0.s(objA);
            }
        }

        @Override // c1.w
        public void d(Object obj) {
            this.f1762h0.d(obj);
            this.f1763i0.s(kotlinx.coroutines.r.f53154a);
        }

        @Override // c1.w
        public kotlinx.coroutines.internal.z e(Object obj, kotlinx.coroutines.internal.m.b bVar) {
            if (this.f1763i0.A(Boolean.TRUE, null, D(obj)) == null) {
                return null;
            }
            return kotlinx.coroutines.r.f53154a;
        }

        @Override // kotlinx.coroutines.internal.m
        public String toString() {
            return "ReceiveHasNext@" + r0.b(this);
        }
    }

    private final class e extends kotlinx.coroutines.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final u f1764b;

        public e(u uVar) {
            this.f1764b = uVar;
        }

        @Override // kotlinx.coroutines.o
        public void a(Throwable th) {
            if (this.f1764b.x()) {
                a.this.Q();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return Unit.f48771a;
        }

        public String toString() {
            return "RemoveReceiveOnCancel[" + this.f1764b + ']';
        }
    }

    public static final class f extends kotlinx.coroutines.internal.m.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a f1766d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(kotlinx.coroutines.internal.m mVar, a aVar) {
            super(mVar);
            this.f1766d = aVar;
        }

        @Override // kotlinx.coroutines.internal.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object g(kotlinx.coroutines.internal.m mVar) {
            if (this.f1766d.M()) {
                return null;
            }
            return kotlinx.coroutines.internal.l.a();
        }
    }

    static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f1767b;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        int f1769g0;

        g(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.f1767b = obj;
            this.f1769g0 |= Integer.MIN_VALUE;
            Object objP = a.this.p(this);
            return objP == kotlin.coroutines.intrinsics.a.c() ? objP : j.b(objP);
        }
    }

    public a(Function1 function1) {
        super(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean J(u uVar) {
        boolean zK = K(uVar);
        if (zK) {
            R();
        }
        return zK;
    }

    private final Object T(int i7, Continuation continuation) {
        kotlinx.coroutines.q qVarB = kotlinx.coroutines.s.b(IntrinsicsKt__IntrinsicsJvmKt.b(continuation));
        b bVar = this.f1780b == null ? new b(qVarB, i7) : new c(qVarB, i7, this.f1780b);
        while (true) {
            if (J(bVar)) {
                U(qVarB, bVar);
                break;
            }
            Object objS = S();
            if (objS instanceof m) {
                bVar.E((m) objS);
                break;
            }
            if (objS != c1.b.f1775d) {
                qVarB.b(bVar.F(objS), bVar.D(objS));
                break;
            }
        }
        Object objU = qVarB.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U(kotlinx.coroutines.p pVar, u uVar) {
        pVar.w(new e(uVar));
    }

    @Override // c1.c
    protected w B() {
        w wVarB = super.B();
        if (wVarB != null && !(wVarB instanceof m)) {
            Q();
        }
        return wVarB;
    }

    @Override // c1.v
    public final Object C(Continuation continuation) {
        Object objS = S();
        return (objS == c1.b.f1775d || (objS instanceof m)) ? T(0, continuation) : objS;
    }

    public final boolean I(Throwable th) {
        boolean zD = D(th);
        O(zD);
        return zD;
    }

    protected boolean K(u uVar) {
        int iB;
        kotlinx.coroutines.internal.m mVarT;
        if (!L()) {
            kotlinx.coroutines.internal.k kVarJ = j();
            f fVar = new f(uVar, this);
            do {
                kotlinx.coroutines.internal.m mVarT2 = kVarJ.t();
                if (!(!(mVarT2 instanceof y))) {
                    return false;
                }
                iB = mVarT2.B(uVar, kVarJ, fVar);
                if (iB != 1) {
                }
            } while (iB != 2);
            return false;
        }
        kotlinx.coroutines.internal.k kVarJ2 = j();
        do {
            mVarT = kVarJ2.t();
            if (!(!(mVarT instanceof y))) {
                return false;
            }
        } while (!mVarT.i(uVar, kVarJ2));
        return true;
    }

    protected abstract boolean L();

    protected abstract boolean M();

    public boolean N() {
        return h() != null && M();
    }

    protected void O(boolean z6) {
        m mVarI = i();
        if (mVarI == null) {
            throw new IllegalStateException("Cannot happen".toString());
        }
        Object objB = kotlinx.coroutines.internal.h.b(null, 1, null);
        while (true) {
            kotlinx.coroutines.internal.m mVarT = mVarI.t();
            if (mVarT instanceof kotlinx.coroutines.internal.k) {
                P(objB, mVarI);
                return;
            } else if (mVarT.x()) {
                objB = kotlinx.coroutines.internal.h.c(objB, (y) mVarT);
            } else {
                mVarT.u();
            }
        }
    }

    protected void P(Object obj, m mVar) {
        if (obj == null) {
            return;
        }
        if (!(obj instanceof ArrayList)) {
            ((y) obj).E(mVar);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        int size = arrayList.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            } else {
                ((y) arrayList.get(size)).E(mVar);
            }
        }
    }

    protected Object S() {
        while (true) {
            y yVarF = F();
            if (yVarF == null) {
                return c1.b.f1775d;
            }
            if (yVarF.F(null) != null) {
                yVarF.C();
                return yVarF.D();
            }
            yVarF.G();
        }
    }

    @Override // c1.v
    public final void a(CancellationException cancellationException) {
        if (N()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new CancellationException(r0.a(this) + " was cancelled");
        }
        I(cancellationException);
    }

    @Override // c1.v
    public final h iterator() {
        return new C0019a(this);
    }

    @Override // c1.v
    public final Object o() {
        Object objS = S();
        if (objS == c1.b.f1775d) {
            return j.f1794b.b();
        }
        return objS instanceof m ? j.f1794b.a(((m) objS).f1798h0) : j.f1794b.c(objS);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // c1.v
    public final Object p(Continuation continuation) throws Throwable {
        g gVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i7 = gVar.f1769g0;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                gVar.f1769g0 = i7 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object objT = gVar.f1767b;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = gVar.f1769g0;
        if (i8 == 0) {
            ResultKt.b(objT);
            Object objS = S();
            if (objS != c1.b.f1775d) {
                return objS instanceof m ? j.f1794b.a(((m) objS).f1798h0) : j.f1794b.c(objS);
            }
            gVar.f1769g0 = 1;
            objT = T(1, gVar);
            if (objT == objC) {
                return objC;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(objT);
        }
        return ((j) objT).l();
    }

    protected void Q() {
    }

    protected void R() {
    }
}
