package c1;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.j0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class d extends c1.a {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final int f1784h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final e f1785i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final ReentrantLock f1786j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private Object[] f1787k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f1788l0;

    @NotNull
    private volatile /* synthetic */ int size;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1789a;

        static {
            int[] iArr = new int[e.values().length];
            iArr[e.SUSPEND.ordinal()] = 1;
            iArr[e.DROP_LATEST.ordinal()] = 2;
            iArr[e.DROP_OLDEST.ordinal()] = 3;
            f1789a = iArr;
        }
    }

    public d(int i7, e eVar, Function1 function1) {
        super(function1);
        this.f1784h0 = i7;
        this.f1785i0 = eVar;
        if (i7 < 1) {
            throw new IllegalArgumentException(("ArrayChannel capacity must be at least 1, but " + i7 + " was specified").toString());
        }
        this.f1786j0 = new ReentrantLock();
        Object[] objArr = new Object[Math.min(i7, 8)];
        ArraysKt___ArraysJvmKt.q(objArr, b.f1772a, 0, 0, 6, null);
        this.f1787k0 = objArr;
        this.size = 0;
    }

    private final void V(int i7, Object obj) {
        if (i7 < this.f1784h0) {
            W(i7);
            Object[] objArr = this.f1787k0;
            objArr[(this.f1788l0 + i7) % objArr.length] = obj;
        } else {
            Object[] objArr2 = this.f1787k0;
            int i8 = this.f1788l0;
            objArr2[i8 % objArr2.length] = null;
            objArr2[(i7 + i8) % objArr2.length] = obj;
            this.f1788l0 = (i8 + 1) % objArr2.length;
        }
    }

    private final void W(int i7) {
        Object[] objArr = this.f1787k0;
        if (i7 >= objArr.length) {
            int iMin = Math.min(objArr.length * 2, this.f1784h0);
            Object[] objArr2 = new Object[iMin];
            for (int i8 = 0; i8 < i7; i8++) {
                Object[] objArr3 = this.f1787k0;
                objArr2[i8] = objArr3[(this.f1788l0 + i8) % objArr3.length];
            }
            ArraysKt___ArraysJvmKt.o(objArr2, b.f1772a, i7, iMin);
            this.f1787k0 = objArr2;
            this.f1788l0 = 0;
        }
    }

    private final kotlinx.coroutines.internal.z X(int i7) {
        if (i7 < this.f1784h0) {
            this.size = i7 + 1;
            return null;
        }
        int i8 = a.f1789a[this.f1785i0.ordinal()];
        if (i8 == 1) {
            return b.f1774c;
        }
        if (i8 == 2) {
            return b.f1773b;
        }
        if (i8 == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // c1.a
    protected boolean K(u uVar) {
        ReentrantLock reentrantLock = this.f1786j0;
        reentrantLock.lock();
        try {
            return super.K(uVar);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // c1.a
    protected final boolean L() {
        return false;
    }

    @Override // c1.a
    protected final boolean M() {
        return this.size == 0;
    }

    @Override // c1.a
    public boolean N() {
        ReentrantLock reentrantLock = this.f1786j0;
        reentrantLock.lock();
        try {
            return super.N();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // c1.a
    protected void O(boolean z6) {
        Function1 function1 = this.f1780b;
        ReentrantLock reentrantLock = this.f1786j0;
        reentrantLock.lock();
        try {
            int i7 = this.size;
            j0 j0VarC = null;
            for (int i8 = 0; i8 < i7; i8++) {
                Object obj = this.f1787k0[this.f1788l0];
                if (function1 != null && obj != b.f1772a) {
                    j0VarC = kotlinx.coroutines.internal.t.c(function1, obj, j0VarC);
                }
                Object[] objArr = this.f1787k0;
                int i9 = this.f1788l0;
                objArr[i9] = b.f1772a;
                this.f1788l0 = (i9 + 1) % objArr.length;
            }
            this.size = 0;
            Unit unit = Unit.f48771a;
            reentrantLock.unlock();
            super.O(z6);
            if (j0VarC != null) {
                throw j0VarC;
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // c1.a
    protected Object S() {
        ReentrantLock reentrantLock = this.f1786j0;
        reentrantLock.lock();
        try {
            int i7 = this.size;
            if (i7 == 0) {
                Object objI = i();
                if (objI == null) {
                    objI = b.f1775d;
                }
                reentrantLock.unlock();
                return objI;
            }
            Object[] objArr = this.f1787k0;
            int i8 = this.f1788l0;
            Object obj = objArr[i8];
            y yVar = null;
            objArr[i8] = null;
            this.size = i7 - 1;
            Object objD = b.f1775d;
            boolean z6 = false;
            if (i7 == this.f1784h0) {
                y yVar2 = null;
                while (true) {
                    y yVarF = F();
                    if (yVarF == null) {
                        yVar = yVar2;
                        break;
                    }
                    Intrinsics.g(yVarF);
                    if (yVarF.F(null) != null) {
                        objD = yVarF.D();
                        z6 = true;
                        yVar = yVarF;
                        break;
                    }
                    yVarF.G();
                    yVar2 = yVarF;
                }
            }
            if (objD != b.f1775d && !(objD instanceof m)) {
                this.size = i7;
                Object[] objArr2 = this.f1787k0;
                objArr2[(this.f1788l0 + i7) % objArr2.length] = objD;
            }
            this.f1788l0 = (this.f1788l0 + 1) % this.f1787k0.length;
            Unit unit = Unit.f48771a;
            reentrantLock.unlock();
            if (z6) {
                Intrinsics.g(yVar);
                yVar.C();
            }
            return obj;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // c1.c
    protected Object e(y yVar) {
        ReentrantLock reentrantLock = this.f1786j0;
        reentrantLock.lock();
        try {
            return super.e(yVar);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // c1.c
    protected String f() {
        return "(buffer:capacity=" + this.f1784h0 + ",size=" + this.size + ')';
    }

    @Override // c1.c
    protected final boolean u() {
        return false;
    }

    @Override // c1.c
    protected final boolean v() {
        return this.size == this.f1784h0 && this.f1785i0 == e.SUSPEND;
    }

    @Override // c1.c
    protected Object x(Object obj) {
        ReentrantLock reentrantLock = this.f1786j0;
        reentrantLock.lock();
        try {
            int i7 = this.size;
            m mVarI = i();
            if (mVarI != null) {
                reentrantLock.unlock();
                return mVarI;
            }
            kotlinx.coroutines.internal.z zVarX = X(i7);
            if (zVarX != null) {
                reentrantLock.unlock();
                return zVarX;
            }
            if (i7 == 0) {
                while (true) {
                    w wVarB = B();
                    if (wVarB == null) {
                        break;
                    }
                    if (wVarB instanceof m) {
                        this.size = i7;
                        reentrantLock.unlock();
                        return wVarB;
                    }
                    Intrinsics.g(wVarB);
                    if (wVarB.e(obj, null) != null) {
                        this.size = i7;
                        Unit unit = Unit.f48771a;
                        reentrantLock.unlock();
                        wVarB.d(obj);
                        return wVarB.a();
                    }
                }
            }
            V(i7, obj);
            kotlinx.coroutines.internal.z zVar = b.f1773b;
            reentrantLock.unlock();
            return zVar;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
