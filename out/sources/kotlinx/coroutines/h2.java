package kotlinx.coroutines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class h2 implements z1, x, q2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f53030b = AtomicReferenceFieldUpdater.newUpdater(h2.class, Object.class, "_state");

    @NotNull
    private volatile /* synthetic */ Object _parentHandle;

    @NotNull
    private volatile /* synthetic */ Object _state;

    private static final class a extends q {

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        private final h2 f53031m0;

        public a(Continuation continuation, h2 h2Var) {
            super(continuation, 1);
            this.f53031m0 = h2Var;
        }

        @Override // kotlinx.coroutines.q
        protected String G() {
            return "AwaitContinuation";
        }

        @Override // kotlinx.coroutines.q
        public Throwable r(z1 z1Var) {
            Throwable thE;
            Object objG0 = this.f53031m0.g0();
            if (!(objG0 instanceof c) || (thE = ((c) objG0).e()) == null) {
                return objG0 instanceof d0 ? ((d0) objG0).f52820a : z1Var.v();
            }
            return thE;
        }
    }

    private static final class b extends g2 {

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private final h2 f53032i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private final c f53033j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private final w f53034k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private final Object f53035l0;

        public b(h2 h2Var, c cVar, w wVar, Object obj) {
            this.f53032i0 = h2Var;
            this.f53033j0 = cVar;
            this.f53034k0 = wVar;
            this.f53035l0 = obj;
        }

        @Override // kotlinx.coroutines.f0
        public void C(Throwable th) {
            this.f53032i0.V(this.f53033j0, this.f53034k0, this.f53035l0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            C((Throwable) obj);
            return Unit.f48771a;
        }
    }

    private static final class c implements u1 {

        @NotNull
        private volatile /* synthetic */ Object _exceptionsHolder = null;

        @NotNull
        private volatile /* synthetic */ int _isCompleting;

        @NotNull
        private volatile /* synthetic */ Object _rootCause;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final m2 f53036b;

        public c(m2 m2Var, boolean z6, Throwable th) {
            this.f53036b = m2Var;
            this._isCompleting = z6 ? 1 : 0;
            this._rootCause = th;
        }

        private final ArrayList b() {
            return new ArrayList(4);
        }

        private final Object d() {
            return this._exceptionsHolder;
        }

        private final void k(Object obj) {
            this._exceptionsHolder = obj;
        }

        public final void a(Throwable th) {
            Throwable thE = e();
            if (thE == null) {
                l(th);
                return;
            }
            if (th == thE) {
                return;
            }
            Object objD = d();
            if (objD == null) {
                k(th);
                return;
            }
            if (objD instanceof Throwable) {
                if (th == objD) {
                    return;
                }
                ArrayList arrayListB = b();
                arrayListB.add(objD);
                arrayListB.add(th);
                k(arrayListB);
                return;
            }
            if (objD instanceof ArrayList) {
                ((ArrayList) objD).add(th);
                return;
            }
            throw new IllegalStateException(("State is " + objD).toString());
        }

        @Override // kotlinx.coroutines.u1
        public m2 c() {
            return this.f53036b;
        }

        public final Throwable e() {
            return (Throwable) this._rootCause;
        }

        public final boolean f() {
            return e() != null;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
        public final boolean g() {
            return this._isCompleting;
        }

        public final boolean h() {
            return d() == i2.f53056e;
        }

        public final List i(Throwable th) {
            ArrayList arrayListB;
            Object objD = d();
            if (objD == null) {
                arrayListB = b();
            } else if (objD instanceof Throwable) {
                ArrayList arrayListB2 = b();
                arrayListB2.add(objD);
                arrayListB = arrayListB2;
            } else {
                if (!(objD instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objD).toString());
                }
                arrayListB = (ArrayList) objD;
            }
            Throwable thE = e();
            if (thE != null) {
                arrayListB.add(0, thE);
            }
            if (th != null && !Intrinsics.e(th, thE)) {
                arrayListB.add(th);
            }
            k(i2.f53056e);
            return arrayListB;
        }

        @Override // kotlinx.coroutines.u1
        public boolean isActive() {
            return e() == null;
        }

        public final void j(boolean z6) {
            this._isCompleting = z6 ? 1 : 0;
        }

        public final void l(Throwable th) {
            this._rootCause = th;
        }

        public String toString() {
            return "Finishing[cancelling=" + f() + ", completing=" + g() + ", rootCause=" + e() + ", exceptions=" + d() + ", list=" + c() + ']';
        }
    }

    public static final class d extends kotlinx.coroutines.internal.m.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h2 f53037d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f53038e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(kotlinx.coroutines.internal.m mVar, h2 h2Var, Object obj) {
            super(mVar);
            this.f53037d = h2Var;
            this.f53038e = obj;
        }

        @Override // kotlinx.coroutines.internal.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object g(kotlinx.coroutines.internal.m mVar) {
            if (this.f53037d.g0() == this.f53038e) {
                return null;
            }
            return kotlinx.coroutines.internal.l.a();
        }
    }

    static final class e extends RestrictedSuspendLambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f53039b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        Object f53040f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        int f53041g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private /* synthetic */ Object f53042h0;

        e(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            e eVar = h2.this.new e(continuation);
            eVar.f53042h0 = obj;
            return eVar;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0064  */
        /* JADX WARN: Code duplicated, block: B:24:0x0068  */
        /* JADX WARN: Code duplicated, block: B:26:0x007b A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0066 -> B:27:0x007c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0079 -> B:27:0x007c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.c()
                int r1 = r6.f53041g0
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L26
                if (r1 != r2) goto L1e
                java.lang.Object r1 = r6.f53040f0
                kotlinx.coroutines.internal.m r1 = (kotlinx.coroutines.internal.m) r1
                java.lang.Object r3 = r6.f53039b
                kotlinx.coroutines.internal.k r3 = (kotlinx.coroutines.internal.k) r3
                java.lang.Object r4 = r6.f53042h0
                kotlin.sequences.SequenceScope r4 = (kotlin.sequences.SequenceScope) r4
                kotlin.ResultKt.b(r7)
                goto L7c
            L1e:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L26:
                kotlin.ResultKt.b(r7)
                goto L81
            L2a:
                kotlin.ResultKt.b(r7)
                java.lang.Object r7 = r6.f53042h0
                kotlin.sequences.SequenceScope r7 = (kotlin.sequences.SequenceScope) r7
                kotlinx.coroutines.h2 r1 = kotlinx.coroutines.h2.this
                java.lang.Object r1 = r1.g0()
                boolean r4 = r1 instanceof kotlinx.coroutines.w
                if (r4 == 0) goto L48
                kotlinx.coroutines.w r1 = (kotlinx.coroutines.w) r1
                kotlinx.coroutines.x r1 = r1.f53234i0
                r6.f53041g0 = r3
                java.lang.Object r7 = r7.c(r1, r6)
                if (r7 != r0) goto L81
                return r0
            L48:
                boolean r3 = r1 instanceof kotlinx.coroutines.u1
                if (r3 == 0) goto L81
                kotlinx.coroutines.u1 r1 = (kotlinx.coroutines.u1) r1
                kotlinx.coroutines.m2 r1 = r1.c()
                if (r1 == 0) goto L81
                java.lang.Object r3 = r1.r()
                kotlinx.coroutines.internal.m r3 = (kotlinx.coroutines.internal.m) r3
                r4 = r7
                r5 = r3
                r3 = r1
                r1 = r5
            L5e:
                boolean r7 = kotlin.jvm.internal.Intrinsics.e(r1, r3)
                if (r7 != 0) goto L81
                boolean r7 = r1 instanceof kotlinx.coroutines.w
                if (r7 == 0) goto L7c
                r7 = r1
                kotlinx.coroutines.w r7 = (kotlinx.coroutines.w) r7
                kotlinx.coroutines.x r7 = r7.f53234i0
                r6.f53042h0 = r4
                r6.f53039b = r3
                r6.f53040f0 = r1
                r6.f53041g0 = r2
                java.lang.Object r7 = r4.c(r7, r6)
                if (r7 != r0) goto L7c
                return r0
            L7c:
                kotlinx.coroutines.internal.m r1 = r1.s()
                goto L5e
            L81:
                kotlin.Unit r7 = kotlin.Unit.f48771a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.h2.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope sequenceScope, Continuation continuation) {
            return ((e) create(sequenceScope, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public h2(boolean z6) {
        this._state = z6 ? i2.f53058g : i2.f53057f;
        this._parentHandle = null;
    }

    private final int C0(Object obj) {
        if (obj instanceof i1) {
            if (((i1) obj).isActive()) {
                return 0;
            }
            if (!androidx.concurrent.futures.a.a(f53030b, this, obj, i2.f53058g)) {
                return -1;
            }
            x0();
            return 1;
        }
        if (!(obj instanceof t1)) {
            return 0;
        }
        if (!androidx.concurrent.futures.a.a(f53030b, this, obj, ((t1) obj).c())) {
            return -1;
        }
        x0();
        return 1;
    }

    private final String D0(Object obj) {
        if (!(obj instanceof c)) {
            if (obj instanceof u1) {
                return ((u1) obj).isActive() ? "Active" : "New";
            }
            return obj instanceof d0 ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        if (cVar.f()) {
            return "Cancelling";
        }
        return cVar.g() ? "Completing" : "Active";
    }

    public static /* synthetic */ CancellationException F0(h2 h2Var, Throwable th, String str, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i7 & 1) != 0) {
            str = null;
        }
        return h2Var.E0(th, str);
    }

    private final boolean H0(u1 u1Var, Object obj) throws Throwable {
        if (!androidx.concurrent.futures.a.a(f53030b, this, u1Var, i2.g(obj))) {
            return false;
        }
        v0(null);
        w0(obj);
        U(u1Var, obj);
        return true;
    }

    private final boolean I(Object obj, m2 m2Var, g2 g2Var) {
        int iB;
        d dVar = new d(g2Var, this, obj);
        do {
            iB = m2Var.t().B(g2Var, m2Var, dVar);
            if (iB == 1) {
                return true;
            }
        } while (iB != 2);
        return false;
    }

    private final boolean I0(u1 u1Var, Throwable th) throws Throwable {
        m2 m2VarE0 = e0(u1Var);
        if (m2VarE0 == null) {
            return false;
        }
        if (!androidx.concurrent.futures.a.a(f53030b, this, u1Var, new c(m2VarE0, false, th))) {
            return false;
        }
        t0(m2VarE0, th);
        return true;
    }

    private final void J(Throwable th, List list) {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Throwable th2 = (Throwable) it.next();
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                kotlin.b.a(th, th2);
            }
        }
    }

    private final Object J0(Object obj, Object obj2) {
        if (!(obj instanceof u1)) {
            return i2.f53052a;
        }
        if ((!(obj instanceof i1) && !(obj instanceof g2)) || (obj instanceof w) || (obj2 instanceof d0)) {
            return K0((u1) obj, obj2);
        }
        return H0((u1) obj, obj2) ? obj2 : i2.f53054c;
    }

    private final Object K0(u1 u1Var, Object obj) throws Throwable {
        m2 m2VarE0 = e0(u1Var);
        if (m2VarE0 == null) {
            return i2.f53054c;
        }
        c cVar = u1Var instanceof c ? (c) u1Var : null;
        if (cVar == null) {
            cVar = new c(m2VarE0, false, null);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (cVar) {
            if (cVar.g()) {
                return i2.f53052a;
            }
            cVar.j(true);
            if (cVar != u1Var && !androidx.concurrent.futures.a.a(f53030b, this, u1Var, cVar)) {
                return i2.f53054c;
            }
            boolean zF = cVar.f();
            d0 d0Var = obj instanceof d0 ? (d0) obj : null;
            if (d0Var != null) {
                cVar.a(d0Var.f52820a);
            }
            Throwable thE = true ^ zF ? cVar.e() : null;
            objectRef.f49119b = thE;
            Unit unit = Unit.f48771a;
            if (thE != null) {
                t0(m2VarE0, thE);
            }
            w wVarY = Y(u1Var);
            return (wVarY == null || !L0(cVar, wVarY, obj)) ? X(cVar, obj) : i2.f53053b;
        }
    }

    private final boolean L0(c cVar, w wVar, Object obj) {
        while (z1.a.d(wVar.f53234i0, false, false, new b(this, cVar, wVar, obj), 1, null) == o2.f53144b) {
            wVar = s0(wVar);
            if (wVar == null) {
                return false;
            }
        }
        return true;
    }

    private final Object M(Continuation continuation) {
        a aVar = new a(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), this);
        aVar.z();
        s.a(aVar, h(new s2(aVar)));
        Object objU = aVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }

    private final Object Q(Object obj) {
        Object objJ0;
        do {
            Object objG0 = g0();
            if (!(objG0 instanceof u1) || ((objG0 instanceof c) && ((c) objG0).g())) {
                return i2.f53052a;
            }
            objJ0 = J0(objG0, new d0(W(obj), false, 2, null));
        } while (objJ0 == i2.f53054c);
        return objJ0;
    }

    private final boolean R(Throwable th) {
        if (k0()) {
            return true;
        }
        boolean z6 = th instanceof CancellationException;
        v vVarF0 = f0();
        if (vVarF0 == null || vVarF0 == o2.f53144b) {
            return z6;
        }
        return vVarF0.b(th) || z6;
    }

    private final void U(u1 u1Var, Object obj) throws Throwable {
        v vVarF0 = f0();
        if (vVarF0 != null) {
            vVarF0.dispose();
            B0(o2.f53144b);
        }
        d0 d0Var = obj instanceof d0 ? (d0) obj : null;
        Throwable th = d0Var != null ? d0Var.f52820a : null;
        if (!(u1Var instanceof g2)) {
            m2 m2VarC = u1Var.c();
            if (m2VarC != null) {
                u0(m2VarC, th);
                return;
            }
            return;
        }
        try {
            ((g2) u1Var).C(th);
        } catch (Throwable th2) {
            i0(new g0("Exception in completion handler " + u1Var + " for " + this, th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V(c cVar, w wVar, Object obj) {
        w wVarS0 = s0(wVar);
        if (wVarS0 == null || !L0(cVar, wVarS0, obj)) {
            K(X(cVar, obj));
        }
    }

    private final Throwable W(Object obj) {
        if (obj == null || (obj instanceof Throwable)) {
            Throwable th = (Throwable) obj;
            return th == null ? new a2(S(), null, this) : th;
        }
        if (obj != null) {
            return ((q2) obj).y();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
    }

    private final Object X(c cVar, Object obj) throws Throwable {
        boolean zF;
        Throwable thB0;
        d0 d0Var = obj instanceof d0 ? (d0) obj : null;
        Throwable th = d0Var != null ? d0Var.f52820a : null;
        synchronized (cVar) {
            zF = cVar.f();
            List listI = cVar.i(th);
            thB0 = b0(cVar, listI);
            if (thB0 != null) {
                J(thB0, listI);
            }
        }
        if (thB0 != null && thB0 != th) {
            obj = new d0(thB0, false, 2, null);
        }
        if (thB0 != null && (R(thB0) || h0(thB0))) {
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            }
            ((d0) obj).b();
        }
        if (!zF) {
            v0(thB0);
        }
        w0(obj);
        androidx.concurrent.futures.a.a(f53030b, this, cVar, i2.g(obj));
        U(cVar, obj);
        return obj;
    }

    private final w Y(u1 u1Var) {
        w wVar = u1Var instanceof w ? (w) u1Var : null;
        if (wVar != null) {
            return wVar;
        }
        m2 m2VarC = u1Var.c();
        if (m2VarC != null) {
            return s0(m2VarC);
        }
        return null;
    }

    private final Throwable a0(Object obj) {
        d0 d0Var = obj instanceof d0 ? (d0) obj : null;
        if (d0Var != null) {
            return d0Var.f52820a;
        }
        return null;
    }

    private final Throwable b0(c cVar, List list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (cVar.f()) {
                return new a2(S(), null, this);
            }
            return null;
        }
        List list2 = list;
        Iterator it = list2.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(!(((Throwable) next) instanceof CancellationException)));
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) list.get(0);
        if (th2 instanceof b3) {
            for (Object obj2 : list2) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof b3)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    private final m2 e0(u1 u1Var) {
        m2 m2VarC = u1Var.c();
        if (m2VarC != null) {
            return m2VarC;
        }
        if (u1Var instanceof i1) {
            return new m2();
        }
        if (u1Var instanceof g2) {
            z0((g2) u1Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + u1Var).toString());
    }

    private final boolean l0() {
        Object objG0;
        do {
            objG0 = g0();
            if (!(objG0 instanceof u1)) {
                return false;
            }
        } while (C0(objG0) < 0);
        return true;
    }

    private final Object m0(Continuation continuation) {
        q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        s.a(qVar, h(new t2(qVar)));
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU == kotlin.coroutines.intrinsics.a.c() ? objU : Unit.f48771a;
    }

    private final Object n0(Object obj) throws Throwable {
        Throwable thW = null;
        while (true) {
            Object objG0 = g0();
            if (objG0 instanceof c) {
                synchronized (objG0) {
                    if (((c) objG0).h()) {
                        return i2.f53055d;
                    }
                    boolean zF = ((c) objG0).f();
                    if (obj != null || !zF) {
                        if (thW == null) {
                            thW = W(obj);
                        }
                        ((c) objG0).a(thW);
                    }
                    Throwable thE = zF ^ true ? ((c) objG0).e() : null;
                    if (thE != null) {
                        t0(((c) objG0).c(), thE);
                    }
                    return i2.f53052a;
                }
            }
            if (!(objG0 instanceof u1)) {
                return i2.f53055d;
            }
            if (thW == null) {
                thW = W(obj);
            }
            u1 u1Var = (u1) objG0;
            if (!u1Var.isActive()) {
                Object objJ0 = J0(objG0, new d0(thW, false, 2, null));
                if (objJ0 == i2.f53052a) {
                    throw new IllegalStateException(("Cannot happen in " + objG0).toString());
                }
                if (objJ0 != i2.f53054c) {
                    return objJ0;
                }
            } else if (I0(u1Var, thW)) {
                return i2.f53052a;
            }
        }
    }

    private final g2 q0(Function1 function1, boolean z6) {
        g2 y1Var;
        if (z6) {
            y1Var = function1 instanceof b2 ? (b2) function1 : null;
            if (y1Var == null) {
                y1Var = new x1(function1);
            }
        } else {
            y1Var = function1 instanceof g2 ? (g2) function1 : null;
            if (y1Var == null) {
                y1Var = new y1(function1);
            }
        }
        y1Var.E(this);
        return y1Var;
    }

    private final w s0(kotlinx.coroutines.internal.m mVar) {
        while (mVar.w()) {
            mVar = mVar.t();
        }
        while (true) {
            mVar = mVar.s();
            if (!mVar.w()) {
                if (mVar instanceof w) {
                    return (w) mVar;
                }
                if (mVar instanceof m2) {
                    return null;
                }
            }
        }
    }

    private final void t0(m2 m2Var, Throwable th) throws Throwable {
        v0(th);
        g0 g0Var = null;
        for (kotlinx.coroutines.internal.m mVarS = (kotlinx.coroutines.internal.m) m2Var.r(); !Intrinsics.e(mVarS, m2Var); mVarS = mVarS.s()) {
            if (mVarS instanceof b2) {
                g2 g2Var = (g2) mVarS;
                try {
                    g2Var.C(th);
                } catch (Throwable th2) {
                    if (g0Var != null) {
                        kotlin.b.a(g0Var, th2);
                    } else {
                        g0Var = new g0("Exception in completion handler " + g2Var + " for " + this, th2);
                        Unit unit = Unit.f48771a;
                    }
                }
            }
        }
        if (g0Var != null) {
            i0(g0Var);
        }
        R(th);
    }

    private final void u0(m2 m2Var, Throwable th) throws Throwable {
        g0 g0Var = null;
        for (kotlinx.coroutines.internal.m mVarS = (kotlinx.coroutines.internal.m) m2Var.r(); !Intrinsics.e(mVarS, m2Var); mVarS = mVarS.s()) {
            if (mVarS instanceof g2) {
                g2 g2Var = (g2) mVarS;
                try {
                    g2Var.C(th);
                } catch (Throwable th2) {
                    if (g0Var != null) {
                        kotlin.b.a(g0Var, th2);
                    } else {
                        g0Var = new g0("Exception in completion handler " + g2Var + " for " + this, th2);
                        Unit unit = Unit.f48771a;
                    }
                }
            }
        }
        if (g0Var != null) {
            i0(g0Var);
        }
    }

    private final void y0(i1 i1Var) {
        m2 m2Var = new m2();
        Object t1Var = m2Var;
        if (!i1Var.isActive()) {
            t1Var = new t1(m2Var);
        }
        androidx.concurrent.futures.a.a(f53030b, this, i1Var, t1Var);
    }

    private final void z0(g2 g2Var) {
        g2Var.l(new m2());
        androidx.concurrent.futures.a.a(f53030b, this, g2Var, g2Var.s());
    }

    public final void A0(g2 g2Var) {
        Object objG0;
        do {
            objG0 = g0();
            if (!(objG0 instanceof g2)) {
                if (!(objG0 instanceof u1) || ((u1) objG0).c() == null) {
                    return;
                }
                g2Var.x();
                return;
            }
            if (objG0 != g2Var) {
                return;
            }
        } while (!androidx.concurrent.futures.a.a(f53030b, this, objG0, i2.f53058g));
    }

    public final void B0(v vVar) {
        this._parentHandle = vVar;
    }

    protected final CancellationException E0(Throwable th, String str) {
        CancellationException a2Var = th instanceof CancellationException ? (CancellationException) th : null;
        if (a2Var == null) {
            if (str == null) {
                str = S();
            }
            a2Var = new a2(str, th, this);
        }
        return a2Var;
    }

    public final String G0() {
        return r0() + '{' + D0(g0()) + '}';
    }

    protected void K(Object obj) {
    }

    public final Object L(Continuation continuation) throws Throwable {
        Object objG0;
        do {
            objG0 = g0();
            if (!(objG0 instanceof u1)) {
                if (objG0 instanceof d0) {
                    throw ((d0) objG0).f52820a;
                }
                return i2.h(objG0);
            }
        } while (C0(objG0) < 0);
        return M(continuation);
    }

    public final boolean N(Throwable th) {
        return O(th);
    }

    public final boolean O(Object obj) throws Throwable {
        Object objN0 = i2.f53052a;
        if (d0() && (objN0 = Q(obj)) == i2.f53053b) {
            return true;
        }
        if (objN0 == i2.f53052a) {
            objN0 = n0(obj);
        }
        if (objN0 == i2.f53052a || objN0 == i2.f53053b) {
            return true;
        }
        if (objN0 == i2.f53055d) {
            return false;
        }
        K(objN0);
        return true;
    }

    public void P(Throwable th) throws Throwable {
        O(th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String S() {
        return "Job was cancelled";
    }

    public boolean T(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return O(th) && c0();
    }

    public final Object Z() throws Throwable {
        Object objG0 = g0();
        if (!(!(objG0 instanceof u1))) {
            throw new IllegalStateException("This job has not completed yet".toString());
        }
        if (objG0 instanceof d0) {
            throw ((d0) objG0).f52820a;
        }
        return i2.h(objG0);
    }

    @Override // kotlinx.coroutines.z1, c1.v
    public void a(CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new a2(S(), null, this);
        }
        P(cancellationException);
    }

    public boolean c0() {
        return true;
    }

    @Override // kotlinx.coroutines.x
    public final void d(q2 q2Var) throws Throwable {
        O(q2Var);
    }

    public boolean d0() {
        return false;
    }

    public final v f0() {
        return (v) this._parentHandle;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return z1.a.b(this, obj, function2);
    }

    public final Object g0() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof kotlinx.coroutines.internal.u)) {
                return obj;
            }
            ((kotlinx.coroutines.internal.u) obj).c(this);
        }
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.Key key) {
        return z1.a.c(this, key);
    }

    @Override // kotlinx.coroutines.z1
    public final Sequence getChildren() {
        return SequencesKt__SequenceBuilderKt.b(new e(null));
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final CoroutineContext.Key getKey() {
        return z1.f53241e0;
    }

    @Override // kotlinx.coroutines.z1
    public final f1 h(Function1 function1) {
        return u(false, true, function1);
    }

    protected boolean h0(Throwable th) {
        return false;
    }

    @Override // kotlinx.coroutines.z1
    public boolean isActive() {
        Object objG0 = g0();
        return (objG0 instanceof u1) && ((u1) objG0).isActive();
    }

    @Override // kotlinx.coroutines.z1
    public final boolean isCancelled() {
        Object objG0 = g0();
        return (objG0 instanceof d0) || ((objG0 instanceof c) && ((c) objG0).f());
    }

    public final boolean isCompleted() {
        return !(g0() instanceof u1);
    }

    protected final void j0(z1 z1Var) {
        if (z1Var == null) {
            B0(o2.f53144b);
            return;
        }
        z1Var.start();
        v vVarR = z1Var.r(this);
        B0(vVarR);
        if (isCompleted()) {
            vVarR.dispose();
            B0(o2.f53144b);
        }
    }

    protected boolean k0() {
        return false;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key key) {
        return z1.a.e(this, key);
    }

    public final boolean o0(Object obj) {
        Object objJ0;
        do {
            objJ0 = J0(g0(), obj);
            if (objJ0 == i2.f53052a) {
                return false;
            }
            if (objJ0 == i2.f53053b) {
                return true;
            }
        } while (objJ0 == i2.f53054c);
        K(objJ0);
        return true;
    }

    public final Object p0(Object obj) {
        Object objJ0;
        do {
            objJ0 = J0(g0(), obj);
            if (objJ0 == i2.f53052a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, a0(obj));
            }
        } while (objJ0 == i2.f53054c);
        return objJ0;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return z1.a.f(this, coroutineContext);
    }

    @Override // kotlinx.coroutines.z1
    public final v r(x xVar) {
        return (v) z1.a.d(this, true, false, new w(xVar), 2, null);
    }

    public String r0() {
        return r0.a(this);
    }

    @Override // kotlinx.coroutines.z1
    public final boolean start() {
        int iC0;
        do {
            iC0 = C0(g0());
            if (iC0 == 0) {
                return false;
            }
        } while (iC0 != 1);
        return true;
    }

    public String toString() {
        return G0() + '@' + r0.b(this);
    }

    @Override // kotlinx.coroutines.z1
    public final f1 u(boolean z6, boolean z7, Function1 function1) {
        g2 g2VarQ0 = q0(function1, z6);
        while (true) {
            Object objG0 = g0();
            if (objG0 instanceof i1) {
                i1 i1Var = (i1) objG0;
                if (!i1Var.isActive()) {
                    y0(i1Var);
                } else if (androidx.concurrent.futures.a.a(f53030b, this, objG0, g2VarQ0)) {
                    return g2VarQ0;
                }
            } else {
                Throwable thE = null;
                if (!(objG0 instanceof u1)) {
                    if (z7) {
                        d0 d0Var = objG0 instanceof d0 ? (d0) objG0 : null;
                        function1.invoke(d0Var != null ? d0Var.f52820a : null);
                    }
                    return o2.f53144b;
                }
                m2 m2VarC = ((u1) objG0).c();
                if (m2VarC != null) {
                    f1 f1Var = o2.f53144b;
                    if (z6 && (objG0 instanceof c)) {
                        synchronized (objG0) {
                            try {
                                thE = ((c) objG0).e();
                                if (thE == null || ((function1 instanceof w) && !((c) objG0).g())) {
                                    if (I(objG0, m2VarC, g2VarQ0)) {
                                        if (thE == null) {
                                            return g2VarQ0;
                                        }
                                        f1Var = g2VarQ0;
                                    }
                                }
                                Unit unit = Unit.f48771a;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    if (thE != null) {
                        if (z7) {
                            function1.invoke(thE);
                        }
                        return f1Var;
                    }
                    if (I(objG0, m2VarC, g2VarQ0)) {
                        return g2VarQ0;
                    }
                } else {
                    if (objG0 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    }
                    z0((g2) objG0);
                }
            }
        }
    }

    @Override // kotlinx.coroutines.z1
    public final CancellationException v() {
        Object objG0 = g0();
        if (!(objG0 instanceof c)) {
            if (objG0 instanceof u1) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objG0 instanceof d0) {
                return F0(this, ((d0) objG0).f52820a, null, 1, null);
            }
            return new a2(r0.a(this) + " has completed normally", null, this);
        }
        Throwable thE = ((c) objG0).e();
        if (thE != null) {
            CancellationException cancellationExceptionE0 = E0(thE, r0.a(this) + " is cancelling");
            if (cancellationExceptionE0 != null) {
                return cancellationExceptionE0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    protected void v0(Throwable th) {
    }

    protected void w0(Object obj) {
    }

    protected void x0() {
    }

    @Override // kotlinx.coroutines.q2
    public CancellationException y() {
        Throwable thE;
        Object objG0 = g0();
        if (objG0 instanceof c) {
            thE = ((c) objG0).e();
        } else if (objG0 instanceof d0) {
            thE = ((d0) objG0).f52820a;
        } else {
            if (objG0 instanceof u1) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objG0).toString());
            }
            thE = null;
        }
        CancellationException cancellationException = thE instanceof CancellationException ? (CancellationException) thE : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new a2("Parent job is " + D0(objG0), thE, this);
    }

    @Override // kotlinx.coroutines.z1
    public final Object z(Continuation continuation) {
        if (l0()) {
            Object objM0 = m0(continuation);
            return objM0 == kotlin.coroutines.intrinsics.a.c() ? objM0 : Unit.f48771a;
        }
        d2.i(continuation.getF48726b());
        return Unit.f48771a;
    }

    public void i0(Throwable th) throws Throwable {
        throw th;
    }
}
