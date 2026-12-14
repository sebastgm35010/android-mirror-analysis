package kotlinx.coroutines.flow;

import java.util.Arrays;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f1;

/* JADX INFO: loaded from: classes7.dex */
public abstract class z extends d1.b implements u, e, d1.q {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final int f53004i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final int f53005j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final c1.e f53006k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private Object[] f53007l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private long f53008m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private long f53009n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f53010o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f53011p0;

    private static final class a implements f1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final z f53012b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public long f53013f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public final Object f53014g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public final Continuation f53015h0;

        public a(z zVar, long j7, Object obj, Continuation continuation) {
            this.f53012b = zVar;
            this.f53013f0 = j7;
            this.f53014g0 = obj;
            this.f53015h0 = continuation;
        }

        @Override // kotlinx.coroutines.f1
        public void dispose() {
            this.f53012b.y(this);
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f53016a;

        static {
            int[] iArr = new int[c1.e.values().length];
            iArr[c1.e.SUSPEND.ordinal()] = 1;
            iArr[c1.e.DROP_LATEST.ordinal()] = 2;
            iArr[c1.e.DROP_OLDEST.ordinal()] = 3;
            f53016a = iArr;
        }
    }

    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f53017b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        Object f53018f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        Object f53019g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        Object f53020h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        /* synthetic */ Object f53021i0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        int f53023k0;

        c(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f53021i0 = obj;
            this.f53023k0 |= Integer.MIN_VALUE;
            return z.A(z.this, null, this);
        }
    }

    public z(int i7, int i8, c1.e eVar) {
        this.f53004i0 = i7;
        this.f53005j0 = i8;
        this.f53006k0 = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009a A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:15:0x003b, B:32:0x0092, B:34:0x009a, B:38:0x00ad, B:39:0x00b0, B:22:0x005d), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:15:0x003b, B:32:0x0092, B:34:0x009a, B:38:0x00ad, B:39:0x00b0, B:22:0x005d), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, kotlinx.coroutines.flow.f] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [d1.b] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, kotlinx.coroutines.flow.z] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlinx.coroutines.flow.f] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2, types: [d1.d] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object, kotlinx.coroutines.flow.b0] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9, types: [kotlinx.coroutines.flow.b0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00be -> B:16:0x003e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:34:0x009a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    static /* synthetic */ java.lang.Object A(kotlinx.coroutines.flow.z r8, kotlinx.coroutines.flow.f r9, kotlin.coroutines.Continuation r10) {
        /*
            boolean r0 = r10 instanceof kotlinx.coroutines.flow.z.c
            if (r0 == 0) goto L13
            r0 = r10
            kotlinx.coroutines.flow.z$c r0 = (kotlinx.coroutines.flow.z.c) r0
            int r1 = r0.f53023k0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f53023k0 = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.z$c r0 = new kotlinx.coroutines.flow.z$c
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f53021i0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.c()
            int r2 = r0.f53023k0
            r3 = 3
            r4 = 2
            if (r2 == 0) goto L77
            r8 = 1
            if (r2 == r8) goto L61
            if (r2 == r4) goto L4d
            if (r2 != r3) goto L45
            java.lang.Object r8 = r0.f53020h0
            kotlinx.coroutines.z1 r8 = (kotlinx.coroutines.z1) r8
            java.lang.Object r9 = r0.f53019g0
            kotlinx.coroutines.flow.b0 r9 = (kotlinx.coroutines.flow.b0) r9
            java.lang.Object r2 = r0.f53018f0
            kotlinx.coroutines.flow.f r2 = (kotlinx.coroutines.flow.f) r2
            java.lang.Object r5 = r0.f53017b
            kotlinx.coroutines.flow.z r5 = (kotlinx.coroutines.flow.z) r5
            kotlin.ResultKt.b(r10)     // Catch: java.lang.Throwable -> L42
        L3e:
            r10 = r2
            r2 = r8
            r8 = r5
            goto L8f
        L42:
            r8 = move-exception
            goto Lc4
        L45:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L4d:
            java.lang.Object r8 = r0.f53020h0
            kotlinx.coroutines.z1 r8 = (kotlinx.coroutines.z1) r8
            java.lang.Object r9 = r0.f53019g0
            kotlinx.coroutines.flow.b0 r9 = (kotlinx.coroutines.flow.b0) r9
            java.lang.Object r2 = r0.f53018f0
            kotlinx.coroutines.flow.f r2 = (kotlinx.coroutines.flow.f) r2
            java.lang.Object r5 = r0.f53017b
            kotlinx.coroutines.flow.z r5 = (kotlinx.coroutines.flow.z) r5
            kotlin.ResultKt.b(r10)     // Catch: java.lang.Throwable -> L42
            goto L92
        L61:
            java.lang.Object r8 = r0.f53019g0
            r9 = r8
            kotlinx.coroutines.flow.b0 r9 = (kotlinx.coroutines.flow.b0) r9
            java.lang.Object r8 = r0.f53018f0
            kotlinx.coroutines.flow.f r8 = (kotlinx.coroutines.flow.f) r8
            java.lang.Object r2 = r0.f53017b
            kotlinx.coroutines.flow.z r2 = (kotlinx.coroutines.flow.z) r2
            kotlin.ResultKt.b(r10)     // Catch: java.lang.Throwable -> L74
            r10 = r8
            r8 = r2
            goto L83
        L74:
            r8 = move-exception
            r5 = r2
            goto Lc4
        L77:
            kotlin.ResultKt.b(r10)
            d1.d r10 = r8.e()
            kotlinx.coroutines.flow.b0 r10 = (kotlinx.coroutines.flow.b0) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L83:
            kotlin.coroutines.CoroutineContext r2 = r0.getF48726b()     // Catch: java.lang.Throwable -> Lc1
            kotlinx.coroutines.z1$b r5 = kotlinx.coroutines.z1.f53241e0     // Catch: java.lang.Throwable -> Lc1
            kotlin.coroutines.CoroutineContext$Element r2 = r2.get(r5)     // Catch: java.lang.Throwable -> Lc1
            kotlinx.coroutines.z1 r2 = (kotlinx.coroutines.z1) r2     // Catch: java.lang.Throwable -> Lc1
        L8f:
            r5 = r8
            r8 = r2
            r2 = r10
        L92:
            java.lang.Object r10 = r5.U(r9)     // Catch: java.lang.Throwable -> L42
            kotlinx.coroutines.internal.z r6 = kotlinx.coroutines.flow.a0.f52846a     // Catch: java.lang.Throwable -> L42
            if (r10 != r6) goto Lab
            r0.f53017b = r5     // Catch: java.lang.Throwable -> L42
            r0.f53018f0 = r2     // Catch: java.lang.Throwable -> L42
            r0.f53019g0 = r9     // Catch: java.lang.Throwable -> L42
            r0.f53020h0 = r8     // Catch: java.lang.Throwable -> L42
            r0.f53023k0 = r4     // Catch: java.lang.Throwable -> L42
            java.lang.Object r10 = r5.x(r9, r0)     // Catch: java.lang.Throwable -> L42
            if (r10 != r1) goto L92
            return r1
        Lab:
            if (r8 == 0) goto Lb0
            kotlinx.coroutines.d2.j(r8)     // Catch: java.lang.Throwable -> L42
        Lb0:
            r0.f53017b = r5     // Catch: java.lang.Throwable -> L42
            r0.f53018f0 = r2     // Catch: java.lang.Throwable -> L42
            r0.f53019g0 = r9     // Catch: java.lang.Throwable -> L42
            r0.f53020h0 = r8     // Catch: java.lang.Throwable -> L42
            r0.f53023k0 = r3     // Catch: java.lang.Throwable -> L42
            java.lang.Object r10 = r2.emit(r10, r0)     // Catch: java.lang.Throwable -> L42
            if (r10 != r1) goto L3e
            return r1
        Lc1:
            r10 = move-exception
            r5 = r8
            r8 = r10
        Lc4:
            r5.k(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.z.A(kotlinx.coroutines.flow.z, kotlinx.coroutines.flow.f, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void B(long j7) {
        d1.d[] dVarArr;
        if (((d1.b) this).f47248f0 != 0 && (dVarArr = ((d1.b) this).f47247b) != null) {
            for (d1.d dVar : dVarArr) {
                if (dVar != null) {
                    b0 b0Var = (b0) dVar;
                    long j8 = b0Var.f52852a;
                    if (j8 >= 0 && j8 < j7) {
                        b0Var.f52852a = j7;
                    }
                }
            }
        }
        this.f53009n0 = j7;
    }

    private final void E() {
        Object[] objArr = this.f53007l0;
        Intrinsics.g(objArr);
        a0.e(objArr, K(), null);
        this.f53010o0--;
        long jK = K() + 1;
        if (this.f53008m0 < jK) {
            this.f53008m0 = jK;
        }
        if (this.f53009n0 < jK) {
            B(jK);
        }
    }

    static /* synthetic */ Object F(z zVar, Object obj, Continuation continuation) {
        if (zVar.g(obj)) {
            return Unit.f48771a;
        }
        Object objG = zVar.G(obj, continuation);
        return objG == kotlin.coroutines.intrinsics.a.c() ? objG : Unit.f48771a;
    }

    private final Object G(Object obj, Continuation continuation) {
        Continuation[] continuationArrI;
        a aVar;
        kotlinx.coroutines.q qVar = new kotlinx.coroutines.q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        Continuation[] continuationArrI2 = d1.c.f47251a;
        synchronized (this) {
            try {
                if (R(obj)) {
                    Result.Companion companion = Result.INSTANCE;
                    qVar.resumeWith(Result.b(Unit.f48771a));
                    continuationArrI = I(continuationArrI2);
                    aVar = null;
                } else {
                    a aVar2 = new a(this, ((long) P()) + K(), obj, qVar);
                    H(aVar2);
                    this.f53011p0++;
                    if (this.f53005j0 == 0) {
                        continuationArrI2 = I(continuationArrI2);
                    }
                    continuationArrI = continuationArrI2;
                    aVar = aVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            kotlinx.coroutines.s.a(qVar, aVar);
        }
        for (Continuation continuation2 : continuationArrI) {
            if (continuation2 != null) {
                Result.Companion companion2 = Result.INSTANCE;
                continuation2.resumeWith(Result.b(Unit.f48771a));
            }
        }
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU == kotlin.coroutines.intrinsics.a.c() ? objU : Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(Object obj) {
        int iP = P();
        Object[] objArrQ = this.f53007l0;
        if (objArrQ == null) {
            objArrQ = Q(null, 0, 2);
        } else if (iP >= objArrQ.length) {
            objArrQ = Q(objArrQ, iP, objArrQ.length * 2);
        }
        a0.e(objArrQ, K() + ((long) iP), obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.coroutines.Continuation[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final Continuation[] I(Continuation[] continuationArr) {
        d1.d[] dVarArr;
        b0 b0Var;
        Continuation continuation;
        int length = continuationArr.length;
        if (((d1.b) this).f47248f0 != 0 && (dVarArr = ((d1.b) this).f47247b) != null) {
            int length2 = dVarArr.length;
            int i7 = 0;
            continuationArr = continuationArr;
            while (i7 < length2) {
                d1.d dVar = dVarArr[i7];
                if (dVar != null && (continuation = (b0Var = (b0) dVar).f52853b) != null && T(b0Var) >= 0) {
                    int length3 = continuationArr.length;
                    continuationArr = continuationArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) continuationArr, Math.max(2, continuationArr.length * 2));
                        Intrinsics.i(objArrCopyOf, "copyOf(this, newSize)");
                        continuationArr = objArrCopyOf;
                    }
                    ((Continuation[]) continuationArr)[length] = continuation;
                    b0Var.f52853b = null;
                    length++;
                }
                i7++;
                continuationArr = continuationArr;
            }
        }
        return (Continuation[]) continuationArr;
    }

    private final long J() {
        return K() + ((long) this.f53010o0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long K() {
        return Math.min(this.f53009n0, this.f53008m0);
    }

    private final Object M(long j7) {
        Object[] objArr = this.f53007l0;
        Intrinsics.g(objArr);
        Object objD = a0.d(objArr, j7);
        return objD instanceof a ? ((a) objD).f53014g0 : objD;
    }

    private final long N() {
        return K() + ((long) this.f53010o0) + ((long) this.f53011p0);
    }

    private final int O() {
        return (int) ((K() + ((long) this.f53010o0)) - this.f53008m0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int P() {
        return this.f53010o0 + this.f53011p0;
    }

    private final Object[] Q(Object[] objArr, int i7, int i8) {
        if (i8 <= 0) {
            throw new IllegalStateException("Buffer size overflow".toString());
        }
        Object[] objArr2 = new Object[i8];
        this.f53007l0 = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long jK = K();
        for (int i9 = 0; i9 < i7; i9++) {
            long j7 = ((long) i9) + jK;
            a0.e(objArr2, j7, a0.d(objArr, j7));
        }
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean R(Object obj) {
        if (l() == 0) {
            return S(obj);
        }
        if (this.f53010o0 >= this.f53005j0 && this.f53009n0 <= this.f53008m0) {
            int i7 = b.f53016a[this.f53006k0.ordinal()];
            if (i7 == 1) {
                return false;
            }
            if (i7 == 2) {
                return true;
            }
        }
        H(obj);
        int i8 = this.f53010o0 + 1;
        this.f53010o0 = i8;
        if (i8 > this.f53005j0) {
            E();
        }
        if (O() > this.f53004i0) {
            V(this.f53008m0 + 1, this.f53009n0, J(), N());
        }
        return true;
    }

    private final boolean S(Object obj) {
        if (this.f53004i0 == 0) {
            return true;
        }
        H(obj);
        int i7 = this.f53010o0 + 1;
        this.f53010o0 = i7;
        if (i7 > this.f53004i0) {
            E();
        }
        this.f53009n0 = K() + ((long) this.f53010o0);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long T(b0 b0Var) {
        long j7 = b0Var.f52852a;
        if (j7 < J()) {
            return j7;
        }
        if (this.f53005j0 <= 0 && j7 <= K() && this.f53011p0 != 0) {
            return j7;
        }
        return -1L;
    }

    private final Object U(b0 b0Var) {
        Object obj;
        Continuation[] continuationArrW = d1.c.f47251a;
        synchronized (this) {
            try {
                long jT = T(b0Var);
                if (jT < 0) {
                    obj = a0.f52846a;
                } else {
                    long j7 = b0Var.f52852a;
                    Object objM = M(jT);
                    b0Var.f52852a = jT + 1;
                    continuationArrW = W(j7);
                    obj = objM;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation continuation : continuationArrW) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.b(Unit.f48771a));
            }
        }
        return obj;
    }

    private final void V(long j7, long j8, long j9, long j10) {
        long jMin = Math.min(j8, j7);
        for (long jK = K(); jK < jMin; jK++) {
            Object[] objArr = this.f53007l0;
            Intrinsics.g(objArr);
            a0.e(objArr, jK, null);
        }
        this.f53008m0 = j7;
        this.f53009n0 = j8;
        this.f53010o0 = (int) (j9 - jMin);
        this.f53011p0 = (int) (j10 - j9);
    }

    private final Object x(b0 b0Var, Continuation continuation) {
        kotlinx.coroutines.q qVar = new kotlinx.coroutines.q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        synchronized (this) {
            try {
                if (T(b0Var) < 0) {
                    b0Var.f52853b = qVar;
                } else {
                    Result.Companion companion = Result.INSTANCE;
                    qVar.resumeWith(Result.b(Unit.f48771a));
                }
                Unit unit = Unit.f48771a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU == kotlin.coroutines.intrinsics.a.c() ? objU : Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(a aVar) {
        synchronized (this) {
            if (aVar.f53013f0 < K()) {
                return;
            }
            Object[] objArr = this.f53007l0;
            Intrinsics.g(objArr);
            if (a0.d(objArr, aVar.f53013f0) != aVar) {
                return;
            }
            a0.e(objArr, aVar.f53013f0, a0.f52846a);
            z();
            Unit unit = Unit.f48771a;
        }
    }

    private final void z() {
        if (this.f53005j0 != 0 || this.f53011p0 > 1) {
            Object[] objArr = this.f53007l0;
            Intrinsics.g(objArr);
            while (this.f53011p0 > 0 && a0.d(objArr, (K() + ((long) P())) - 1) == a0.f52846a) {
                this.f53011p0--;
                a0.e(objArr, K() + ((long) P()), null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d1.b
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public b0 h() {
        return new b0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d1.b
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public b0[] j(int i7) {
        return new b0[i7];
    }

    protected final Object L() {
        Object[] objArr = this.f53007l0;
        Intrinsics.g(objArr);
        return a0.d(objArr, (this.f53008m0 + ((long) O())) - 1);
    }

    public final Continuation[] W(long j7) {
        long j8;
        long j9;
        long j10;
        d1.d[] dVarArr;
        if (j7 > this.f53009n0) {
            return d1.c.f47251a;
        }
        long jK = K();
        long j11 = ((long) this.f53010o0) + jK;
        if (this.f53005j0 == 0 && this.f53011p0 > 0) {
            j11++;
        }
        if (((d1.b) this).f47248f0 != 0 && (dVarArr = ((d1.b) this).f47247b) != null) {
            for (d1.d dVar : dVarArr) {
                if (dVar != null) {
                    long j12 = ((b0) dVar).f52852a;
                    if (j12 >= 0 && j12 < j11) {
                        j11 = j12;
                    }
                }
            }
        }
        if (j11 <= this.f53009n0) {
            return d1.c.f47251a;
        }
        long J = J();
        int iMin = l() > 0 ? Math.min(this.f53011p0, this.f53005j0 - ((int) (J - j11))) : this.f53011p0;
        Continuation[] continuationArr = d1.c.f47251a;
        long j13 = ((long) this.f53011p0) + J;
        if (iMin > 0) {
            continuationArr = new Continuation[iMin];
            Object[] objArr = this.f53007l0;
            Intrinsics.g(objArr);
            long j14 = J;
            int i7 = 0;
            while (true) {
                if (J >= j13) {
                    j8 = j11;
                    j9 = j13;
                    break;
                }
                Object objD = a0.d(objArr, J);
                j8 = j11;
                kotlinx.coroutines.internal.z zVar = a0.f52846a;
                if (objD == zVar) {
                    j9 = j13;
                    j10 = 1;
                } else {
                    if (objD == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    }
                    a aVar = (a) objD;
                    int i8 = i7 + 1;
                    j9 = j13;
                    continuationArr[i7] = aVar.f53015h0;
                    a0.e(objArr, J, zVar);
                    a0.e(objArr, j14, aVar.f53014g0);
                    j10 = 1;
                    j14++;
                    if (i8 >= iMin) {
                        break;
                    }
                    i7 = i8;
                }
                J += j10;
                j11 = j8;
                j13 = j9;
            }
            J = j14;
        } else {
            j8 = j11;
            j9 = j13;
        }
        int i9 = (int) (J - jK);
        long j15 = l() == 0 ? J : j8;
        long jMax = Math.max(this.f53008m0, J - ((long) Math.min(this.f53004i0, i9)));
        if (this.f53005j0 == 0 && jMax < j9) {
            Object[] objArr2 = this.f53007l0;
            Intrinsics.g(objArr2);
            if (Intrinsics.e(a0.d(objArr2, jMax), a0.f52846a)) {
                J++;
                jMax++;
            }
        }
        V(jMax, j15, J, j9);
        z();
        return (continuationArr.length == 0) ^ true ? I(continuationArr) : continuationArr;
    }

    public final long X() {
        long j7 = this.f53008m0;
        if (j7 < this.f53009n0) {
            this.f53009n0 = j7;
        }
        return j7;
    }

    @Override // d1.q
    public e b(CoroutineContext coroutineContext, int i7, c1.e eVar) {
        return a0.c(this, coroutineContext, i7, eVar);
    }

    @Override // kotlinx.coroutines.flow.y, kotlinx.coroutines.flow.e
    public Object collect(f fVar, Continuation continuation) {
        return A(this, fVar, continuation);
    }

    @Override // kotlinx.coroutines.flow.f
    public Object emit(Object obj, Continuation continuation) {
        return F(this, obj, continuation);
    }

    @Override // kotlinx.coroutines.flow.u
    public void f() {
        synchronized (this) {
            V(J(), this.f53009n0, J(), N());
            Unit unit = Unit.f48771a;
        }
    }

    @Override // kotlinx.coroutines.flow.u
    public boolean g(Object obj) {
        int i7;
        boolean z6;
        Continuation[] continuationArrI = d1.c.f47251a;
        synchronized (this) {
            if (R(obj)) {
                continuationArrI = I(continuationArrI);
                z6 = true;
            } else {
                z6 = false;
            }
        }
        for (Continuation continuation : continuationArrI) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.b(Unit.f48771a));
            }
        }
        return z6;
    }
}
