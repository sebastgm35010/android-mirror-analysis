package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class j0 extends d1.b implements v, e, d1.q {

    @NotNull
    private volatile /* synthetic */ Object _state;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f52896i0;

    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f52897b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        Object f52898f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        Object f52899g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        Object f52900h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        Object f52901i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        /* synthetic */ Object f52902j0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        int f52904l0;

        a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f52902j0 = obj;
            this.f52904l0 |= Integer.MIN_VALUE;
            return j0.this.collect(null, this);
        }
    }

    public j0(Object obj) {
        this._state = obj;
    }

    private final boolean p(Object obj, Object obj2) {
        int i7;
        d1.d[] dVarArrM;
        m();
        synchronized (this) {
            Object obj3 = this._state;
            if (obj != null && !Intrinsics.e(obj3, obj)) {
                return false;
            }
            if (Intrinsics.e(obj3, obj2)) {
                return true;
            }
            this._state = obj2;
            int i8 = this.f52896i0;
            if ((i8 & 1) != 0) {
                this.f52896i0 = i8 + 2;
                return true;
            }
            int i9 = i8 + 1;
            this.f52896i0 = i9;
            d1.d[] dVarArrM2 = m();
            Unit unit = Unit.f48771a;
            while (true) {
                l0[] l0VarArr = (l0[]) dVarArrM2;
                if (l0VarArr != null) {
                    for (l0 l0Var : l0VarArr) {
                        if (l0Var != null) {
                            l0Var.f();
                        }
                    }
                }
                synchronized (this) {
                    i7 = this.f52896i0;
                    if (i7 == i9) {
                        this.f52896i0 = i9 + 1;
                        return true;
                    }
                    dVarArrM = m();
                    Unit unit2 = Unit.f48771a;
                }
                dVarArrM2 = dVarArrM;
                i9 = i7;
            }
        }
    }

    @Override // kotlinx.coroutines.flow.v
    public boolean a(Object obj, Object obj2) {
        if (obj == null) {
            obj = d1.t.f47314a;
        }
        if (obj2 == null) {
            obj2 = d1.t.f47314a;
        }
        return p(obj, obj2);
    }

    @Override // d1.q
    public e b(CoroutineContext coroutineContext, int i7, c1.e eVar) {
        return k0.d(this, coroutineContext, i7, eVar);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0093 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0093, B:33:0x0098, B:43:0x00b9, B:45:0x00bf, B:35:0x009e, B:39:0x00a5, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0098 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0093, B:33:0x0098, B:43:0x00b9, B:45:0x00bf, B:35:0x009e, B:39:0x00a5, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x009e A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0093, B:33:0x0098, B:43:0x00b9, B:45:0x00bf, B:35:0x009e, B:39:0x00a5, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bf A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0093, B:33:0x0098, B:43:0x00b9, B:45:0x00bf, B:35:0x009e, B:39:0x00a5, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00bd -> B:29:0x008f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00cf -> B:29:0x008f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:42:0x00b8
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlinx.coroutines.flow.y, kotlinx.coroutines.flow.e
    public java.lang.Object collect(kotlinx.coroutines.flow.f r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.j0.collect(kotlinx.coroutines.flow.f, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.flow.f
    public Object emit(Object obj, Continuation continuation) {
        setValue(obj);
        return Unit.f48771a;
    }

    @Override // kotlinx.coroutines.flow.u
    public void f() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // kotlinx.coroutines.flow.u
    public boolean g(Object obj) {
        setValue(obj);
        return true;
    }

    @Override // kotlinx.coroutines.flow.v, kotlinx.coroutines.flow.i0
    public Object getValue() {
        kotlinx.coroutines.internal.z zVar = d1.t.f47314a;
        Object obj = this._state;
        if (obj == zVar) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d1.b
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public l0 h() {
        return new l0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d1.b
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public l0[] j(int i7) {
        return new l0[i7];
    }

    @Override // kotlinx.coroutines.flow.v
    public void setValue(Object obj) {
        if (obj == null) {
            obj = d1.t.f47314a;
        }
        p(null, obj);
    }
}
