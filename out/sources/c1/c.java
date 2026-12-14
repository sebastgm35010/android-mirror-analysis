package c1;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.internal.j0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c implements z {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f1779g0 = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "onCloseHandler");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Function1 f1780b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final kotlinx.coroutines.internal.k f1781f0 = new kotlinx.coroutines.internal.k();

    @NotNull
    private volatile /* synthetic */ Object onCloseHandler = null;

    public static final class b extends kotlinx.coroutines.internal.m.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f1783d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(kotlinx.coroutines.internal.m mVar, c cVar) {
            super(mVar);
            this.f1783d = cVar;
        }

        @Override // kotlinx.coroutines.internal.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object g(kotlinx.coroutines.internal.m mVar) {
            if (this.f1783d.v()) {
                return null;
            }
            return kotlinx.coroutines.internal.l.a();
        }
    }

    public c(Function1 function1) {
        this.f1780b = function1;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0073 A[EDGE_INSN: B:29:0x0073->B:30:0x0078 BREAK  A[LOOP:0: B:3:0x0008->B:45:?]] */
    /* JADX WARN: Code duplicated, block: B:38:0x008f  */
    /* JADX WARN: Code duplicated, block: B:43:0x005f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x006f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:3:0x0008->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x008f, please report this as an issue */
    private final Object A(Object obj, Continuation continuation) {
        Object objX;
        kotlinx.coroutines.q qVarB = kotlinx.coroutines.s.b(IntrinsicsKt__IntrinsicsJvmKt.b(continuation));
        while (true) {
            if (w()) {
                y a0Var = this.f1780b == null ? new a0(obj, qVarB) : new b0(obj, qVarB, this.f1780b);
                Object objE = e(a0Var);
                if (objE == null) {
                    kotlinx.coroutines.s.c(qVarB, a0Var);
                    break;
                }
                if (objE instanceof m) {
                    s(qVarB, obj, (m) objE);
                    break;
                }
                if (objE != c1.b.f1776e && !(objE instanceof u)) {
                    throw new IllegalStateException(("enqueueSend returned " + objE).toString());
                }
                objX = x(obj);
                if (objX == c1.b.f1773b) {
                    Result.Companion companion = Result.INSTANCE;
                    qVarB.resumeWith(Result.b(Unit.f48771a));
                    break;
                }
                if (objX != c1.b.f1774c) {
                    if (objX instanceof m) {
                        s(qVarB, obj, (m) objX);
                        break;
                    }
                    throw new IllegalStateException(("offerInternal returned " + objX).toString());
                }
            } else {
                objX = x(obj);
                if (objX == c1.b.f1773b) {
                    Result.Companion companion2 = Result.INSTANCE;
                    qVarB.resumeWith(Result.b(Unit.f48771a));
                    break;
                }
                if (objX != c1.b.f1774c) {
                    if (objX instanceof m) {
                        s(qVarB, obj, (m) objX);
                        break;
                    }
                    throw new IllegalStateException(("offerInternal returned " + objX).toString());
                }
            }
        }
        Object objU = qVarB.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU == kotlin.coroutines.intrinsics.a.c() ? objU : Unit.f48771a;
    }

    private final int d() {
        kotlinx.coroutines.internal.k kVar = this.f1781f0;
        int i7 = 0;
        for (kotlinx.coroutines.internal.m mVarS = (kotlinx.coroutines.internal.m) kVar.r(); !Intrinsics.e(mVarS, kVar); mVarS = mVarS.s()) {
            if (mVarS instanceof kotlinx.coroutines.internal.m) {
                i7++;
            }
        }
        return i7;
    }

    private final String l() {
        String string;
        kotlinx.coroutines.internal.m mVarS = this.f1781f0.s();
        if (mVarS == this.f1781f0) {
            return "EmptyQueue";
        }
        if (mVarS instanceof m) {
            string = mVarS.toString();
        } else if (mVarS instanceof u) {
            string = "ReceiveQueued";
        } else if (mVarS instanceof y) {
            string = "SendQueued";
        } else {
            string = "UNEXPECTED:" + mVarS;
        }
        kotlinx.coroutines.internal.m mVarT = this.f1781f0.t();
        if (mVarT == mVarS) {
            return string;
        }
        String str = string + ",queueSize=" + d();
        if (!(mVarT instanceof m)) {
            return str;
        }
        return str + ",closedForSend=" + mVarT;
    }

    private final void n(m mVar) {
        Object objB = kotlinx.coroutines.internal.h.b(null, 1, null);
        while (true) {
            kotlinx.coroutines.internal.m mVarT = mVar.t();
            u uVar = mVarT instanceof u ? (u) mVarT : null;
            if (uVar == null) {
                break;
            } else if (uVar.x()) {
                objB = kotlinx.coroutines.internal.h.c(objB, uVar);
            } else {
                uVar.u();
            }
        }
        if (objB != null) {
            if (objB instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) objB;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    ((u) arrayList.get(size)).E(mVar);
                }
            } else {
                ((u) objB).E(mVar);
            }
        }
        y(mVar);
    }

    private final Throwable r(m mVar) {
        n(mVar);
        return mVar.K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(Continuation continuation, Object obj, m mVar) {
        j0 j0VarD;
        n(mVar);
        Throwable thK = mVar.K();
        Function1 function1 = this.f1780b;
        if (function1 == null || (j0VarD = kotlinx.coroutines.internal.t.d(function1, obj, null, 2, null)) == null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.b(ResultKt.a(thK)));
        } else {
            kotlin.b.a(j0VarD, thK);
            Result.Companion companion2 = Result.INSTANCE;
            continuation.resumeWith(Result.b(ResultKt.a(j0VarD)));
        }
    }

    private final void t(Throwable th) {
        kotlinx.coroutines.internal.z zVar;
        Object obj = this.onCloseHandler;
        if (obj == null || obj == (zVar = c1.b.f1777f) || !androidx.concurrent.futures.a.a(f1779g0, this, obj, zVar)) {
            return;
        }
        ((Function1) TypeIntrinsics.f(obj, 1)).invoke(th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean w() {
        return !(this.f1781f0.s() instanceof w) && v();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.internal.m] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    protected w B() {
        ?? r6;
        kotlinx.coroutines.internal.m mVarZ;
        kotlinx.coroutines.internal.k kVar = this.f1781f0;
        while (true) {
            r6 = (kotlinx.coroutines.internal.m) kVar.r();
            if (r6 == kVar || !(r6 instanceof w)) {
                break;
            }
            if ((!(((w) r6) instanceof m) || r6.w()) && (mVarZ = r6.z()) != null) {
                mVarZ.v();
            }
            return (w) r6;
        }
        r6 = 0;
        return (w) r6;
    }

    @Override // c1.z
    public boolean D(Throwable th) {
        kotlinx.coroutines.internal.m mVarT;
        boolean z6;
        m mVar = new m(th);
        kotlinx.coroutines.internal.m mVar2 = this.f1781f0;
        do {
            mVarT = mVar2.t();
            z6 = true;
            if (!(!(mVarT instanceof m))) {
                z6 = false;
                break;
            }
        } while (!mVarT.i(mVar, mVar2));
        if (!z6) {
            mVar = (m) this.f1781f0.t();
        }
        n(mVar);
        if (z6) {
            t(th);
        }
        return z6;
    }

    @Override // c1.z
    public final Object E(Object obj, Continuation continuation) {
        if (x(obj) == c1.b.f1773b) {
            return Unit.f48771a;
        }
        Object objA = A(obj, continuation);
        return objA == kotlin.coroutines.intrinsics.a.c() ? objA : Unit.f48771a;
    }

    protected final y F() {
        kotlinx.coroutines.internal.m mVar;
        kotlinx.coroutines.internal.m mVarZ;
        kotlinx.coroutines.internal.k kVar = this.f1781f0;
        while (true) {
            mVar = (kotlinx.coroutines.internal.m) kVar.r();
            if (mVar == kVar || !(mVar instanceof y)) {
                break;
            }
            if ((!(((y) mVar) instanceof m) || mVar.w()) && (mVarZ = mVar.z()) != null) {
                mVarZ.v();
            }
            return (y) mVar;
        }
        mVar = null;
        return (y) mVar;
    }

    protected Object e(y yVar) {
        int iB;
        kotlinx.coroutines.internal.m mVarT;
        if (u()) {
            kotlinx.coroutines.internal.m mVar = this.f1781f0;
            do {
                mVarT = mVar.t();
                if (mVarT instanceof w) {
                    return mVarT;
                }
            } while (!mVarT.i(yVar, mVar));
            return null;
        }
        kotlinx.coroutines.internal.m mVar2 = this.f1781f0;
        b bVar = new b(yVar, this);
        do {
            kotlinx.coroutines.internal.m mVarT2 = mVar2.t();
            if (mVarT2 instanceof w) {
                return mVarT2;
            }
            iB = mVarT2.B(yVar, mVar2, bVar);
            if (iB == 1) {
                return null;
            }
        } while (iB != 2);
        return c1.b.f1776e;
    }

    protected String f() {
        return "";
    }

    @Override // c1.z
    public void g(Function1 function1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1779g0;
        if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, null, function1)) {
            m mVarI = i();
            if (mVarI == null || !androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, function1, c1.b.f1777f)) {
                return;
            }
            function1.invoke(mVarI.f1798h0);
            return;
        }
        Object obj = this.onCloseHandler;
        if (obj == c1.b.f1777f) {
            throw new IllegalStateException("Another handler was already registered and successfully invoked");
        }
        throw new IllegalStateException("Another handler was already registered: " + obj);
    }

    protected final m h() {
        kotlinx.coroutines.internal.m mVarS = this.f1781f0.s();
        m mVar = mVarS instanceof m ? (m) mVarS : null;
        if (mVar == null) {
            return null;
        }
        n(mVar);
        return mVar;
    }

    protected final m i() {
        kotlinx.coroutines.internal.m mVarT = this.f1781f0.t();
        m mVar = mVarT instanceof m ? (m) mVarT : null;
        if (mVar == null) {
            return null;
        }
        n(mVar);
        return mVar;
    }

    protected final kotlinx.coroutines.internal.k j() {
        return this.f1781f0;
    }

    @Override // c1.z
    public final Object m(Object obj) {
        Object objX = x(obj);
        if (objX == c1.b.f1773b) {
            return j.f1794b.c(Unit.f48771a);
        }
        if (objX == c1.b.f1774c) {
            m mVarI = i();
            return mVarI == null ? j.f1794b.b() : j.f1794b.a(r(mVarI));
        }
        if (objX instanceof m) {
            return j.f1794b.a(r((m) objX));
        }
        throw new IllegalStateException(("trySend returned " + objX).toString());
    }

    @Override // c1.z
    public final boolean q() {
        return i() != null;
    }

    public String toString() {
        return r0.a(this) + '@' + r0.b(this) + '{' + l() + '}' + f();
    }

    protected abstract boolean u();

    protected abstract boolean v();

    protected Object x(Object obj) {
        w wVarB;
        do {
            wVarB = B();
            if (wVarB == null) {
                return c1.b.f1774c;
            }
        } while (wVarB.e(obj, null) == null);
        wVarB.d(obj);
        return wVarB.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final w z(Object obj) {
        kotlinx.coroutines.internal.m mVarT;
        kotlinx.coroutines.internal.k kVar = this.f1781f0;
        a aVar = new a(obj);
        do {
            mVarT = kVar.t();
            if (mVarT instanceof w) {
                return (w) mVarT;
            }
        } while (!mVarT.i(aVar, kVar));
        return null;
    }

    public static final class a extends y {

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public final Object f1782h0;

        public a(Object obj) {
            this.f1782h0 = obj;
        }

        @Override // c1.y
        public Object D() {
            return this.f1782h0;
        }

        @Override // c1.y
        public kotlinx.coroutines.internal.z F(kotlinx.coroutines.internal.m.b bVar) {
            return kotlinx.coroutines.r.f53154a;
        }

        @Override // kotlinx.coroutines.internal.m
        public String toString() {
            return "SendBuffered@" + r0.b(this) + '(' + this.f1782h0 + ')';
        }

        @Override // c1.y
        public void C() {
        }

        @Override // c1.y
        public void E(m mVar) {
        }
    }

    protected void y(kotlinx.coroutines.internal.m mVar) {
    }
}
