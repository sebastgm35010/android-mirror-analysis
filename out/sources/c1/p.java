package c1;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.j0;

/* JADX INFO: loaded from: classes7.dex */
public class p extends a {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final ReentrantLock f1799h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private Object f1800i0;

    public p(Function1 function1) {
        super(function1);
        this.f1799h0 = new ReentrantLock();
        this.f1800i0 = b.f1772a;
    }

    private final j0 V(Object obj) {
        Function1 function1;
        Object obj2 = this.f1800i0;
        j0 j0VarD = null;
        if (obj2 != b.f1772a && (function1 = this.f1780b) != null) {
            j0VarD = kotlinx.coroutines.internal.t.d(function1, obj2, null, 2, null);
        }
        this.f1800i0 = obj;
        return j0VarD;
    }

    @Override // c1.a
    protected boolean K(u uVar) {
        ReentrantLock reentrantLock = this.f1799h0;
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
        ReentrantLock reentrantLock = this.f1799h0;
        reentrantLock.lock();
        try {
            return this.f1800i0 == b.f1772a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // c1.a
    protected void O(boolean z6) {
        ReentrantLock reentrantLock = this.f1799h0;
        reentrantLock.lock();
        try {
            j0 j0VarV = V(b.f1772a);
            Unit unit = Unit.f48771a;
            reentrantLock.unlock();
            super.O(z6);
            if (j0VarV != null) {
                throw j0VarV;
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // c1.a
    protected Object S() {
        ReentrantLock reentrantLock = this.f1799h0;
        reentrantLock.lock();
        try {
            Object obj = this.f1800i0;
            kotlinx.coroutines.internal.z zVar = b.f1772a;
            if (obj != zVar) {
                this.f1800i0 = zVar;
                Unit unit = Unit.f48771a;
                return obj;
            }
            Object objI = i();
            if (objI == null) {
                objI = b.f1775d;
            }
            return objI;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // c1.c
    protected String f() {
        ReentrantLock reentrantLock = this.f1799h0;
        reentrantLock.lock();
        try {
            return "(value=" + this.f1800i0 + ')';
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // c1.c
    protected final boolean u() {
        return false;
    }

    @Override // c1.c
    protected final boolean v() {
        return false;
    }

    @Override // c1.c
    protected Object x(Object obj) {
        ReentrantLock reentrantLock = this.f1799h0;
        reentrantLock.lock();
        try {
            m mVarI = i();
            if (mVarI != null) {
                reentrantLock.unlock();
                return mVarI;
            }
            if (this.f1800i0 == b.f1772a) {
                while (true) {
                    w wVarB = B();
                    if (wVarB == null) {
                        break;
                    }
                    if (wVarB instanceof m) {
                        reentrantLock.unlock();
                        return wVarB;
                    }
                    Intrinsics.g(wVarB);
                    if (wVarB.e(obj, null) != null) {
                        Unit unit = Unit.f48771a;
                        reentrantLock.unlock();
                        wVarB.d(obj);
                        return wVarB.a();
                    }
                }
            }
            j0 j0VarV = V(obj);
            if (j0VarV != null) {
                throw j0VarV;
            }
            kotlinx.coroutines.internal.z zVar = b.f1773b;
            reentrantLock.unlock();
            return zVar;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
