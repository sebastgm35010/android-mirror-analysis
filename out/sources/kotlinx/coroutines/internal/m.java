package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final /* synthetic */ AtomicReferenceFieldUpdater f53098b = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_next");

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    static final /* synthetic */ AtomicReferenceFieldUpdater f53099f0 = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_prev");

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f53100g0 = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_removedRef");

    @NotNull
    volatile /* synthetic */ Object _next = this;

    @NotNull
    volatile /* synthetic */ Object _prev = this;

    @NotNull
    private volatile /* synthetic */ Object _removedRef = null;

    public static abstract class a extends kotlinx.coroutines.internal.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final m f53101b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public m f53102c;

        public a(m mVar) {
            this.f53101b = mVar;
        }

        @Override // kotlinx.coroutines.internal.c
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(m mVar, Object obj) {
            boolean z6 = obj == null;
            m mVar2 = z6 ? this.f53101b : this.f53102c;
            if (mVar2 != null && androidx.concurrent.futures.a.a(m.f53098b, mVar, this, mVar2) && z6) {
                m mVar3 = this.f53101b;
                m mVar4 = this.f53102c;
                Intrinsics.g(mVar4);
                mVar3.q(mVar4);
            }
        }
    }

    public static final class b extends u {
    }

    private final v A() {
        v vVar = (v) this._removedRef;
        if (vVar != null) {
            return vVar;
        }
        v vVar2 = new v(this);
        f53100g0.lazySet(this, vVar2);
        return vVar2;
    }

    private final m o(u uVar) {
        Object obj;
        while (true) {
            m mVar = (m) this._prev;
            m mVar2 = mVar;
            while (true) {
                m mVar3 = null;
                while (true) {
                    obj = mVar2._next;
                    if (obj == this) {
                        if (mVar == mVar2) {
                            return mVar2;
                        }
                        if (!androidx.concurrent.futures.a.a(f53099f0, this, mVar, mVar2)) {
                            break;
                        }
                        return mVar2;
                    }
                    if (w()) {
                        return null;
                    }
                    if (obj == uVar) {
                        return mVar2;
                    }
                    if (obj instanceof u) {
                        if (uVar != null && uVar.b((u) obj)) {
                            return null;
                        }
                        ((u) obj).c(mVar2);
                        break;
                    }
                    if (!(obj instanceof v)) {
                        mVar3 = mVar2;
                        mVar2 = (m) obj;
                    } else {
                        if (mVar3 != null) {
                            break;
                        }
                        mVar2 = (m) mVar2._prev;
                    }
                }
                if (!androidx.concurrent.futures.a.a(f53098b, mVar3, mVar2, ((v) obj).f53118a)) {
                    break;
                }
                mVar2 = mVar3;
            }
        }
    }

    private final m p(m mVar) {
        while (mVar.w()) {
            mVar = (m) mVar._prev;
        }
        return mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(m mVar) {
        m mVar2;
        do {
            mVar2 = (m) mVar._prev;
            if (r() != mVar) {
                return;
            }
        } while (!androidx.concurrent.futures.a.a(f53099f0, mVar, mVar2, this));
        if (w()) {
            mVar.o(null);
        }
    }

    public final int B(m mVar, m mVar2, a aVar) {
        f53099f0.lazySet(mVar, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53098b;
        atomicReferenceFieldUpdater.lazySet(mVar, mVar2);
        aVar.f53102c = mVar2;
        if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, mVar2, aVar)) {
            return aVar.c(this) == null ? 1 : 2;
        }
        return 0;
    }

    public final void g(m mVar) {
        while (!t().i(mVar, this)) {
        }
    }

    public final boolean i(m mVar, m mVar2) {
        f53099f0.lazySet(mVar, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53098b;
        atomicReferenceFieldUpdater.lazySet(mVar, mVar2);
        if (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, mVar2, mVar)) {
            return false;
        }
        mVar.q(mVar2);
        return true;
    }

    public final boolean l(m mVar) {
        f53099f0.lazySet(mVar, this);
        f53098b.lazySet(mVar, this);
        while (r() == this) {
            if (androidx.concurrent.futures.a.a(f53098b, this, this, mVar)) {
                mVar.q(this);
                return true;
            }
        }
        return false;
    }

    public final Object r() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof u)) {
                return obj;
            }
            ((u) obj).c(this);
        }
    }

    public final m s() {
        return l.b(r());
    }

    public final m t() {
        m mVarO = o(null);
        return mVarO == null ? p((m) this._prev) : mVarO;
    }

    public String toString() {
        return new PropertyReference0Impl(this) { // from class: kotlinx.coroutines.internal.m.c
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return r0.a(this.receiver);
            }
        } + '@' + r0.b(this);
    }

    public final void u() {
        ((v) r()).f53118a.v();
    }

    public final void v() {
        m mVar = this;
        while (true) {
            Object objR = mVar.r();
            if (!(objR instanceof v)) {
                mVar.o(null);
                return;
            }
            mVar = ((v) objR).f53118a;
        }
    }

    public boolean w() {
        return r() instanceof v;
    }

    public boolean x() {
        return z() == null;
    }

    public final m y() {
        while (true) {
            m mVar = (m) r();
            if (mVar == this) {
                return null;
            }
            if (mVar.x()) {
                return mVar;
            }
            mVar.u();
        }
    }

    public final m z() {
        Object objR;
        m mVar;
        do {
            objR = r();
            if (objR instanceof v) {
                return ((v) objR).f53118a;
            }
            if (objR == this) {
                return (m) objR;
            }
            mVar = (m) objR;
        } while (!androidx.concurrent.futures.a.a(f53098b, this, objR, mVar.A()));
        mVar.o(null);
        return null;
    }
}
