package kotlinx.coroutines.sync;

import com.mapbox.search.result.SearchAddress;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.f1;
import kotlinx.coroutines.internal.k;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.p;
import kotlinx.coroutines.q;
import kotlinx.coroutines.r;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements kotlinx.coroutines.sync.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ AtomicReferenceFieldUpdater f53208a = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_state");

    @NotNull
    volatile /* synthetic */ Object _state;

    private final class a extends b {

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private final p f53209k0;

        /* JADX INFO: renamed from: kotlinx.coroutines.sync.c$a$a, reason: collision with other inner class name */
        static final class C0255a extends Lambda implements Function1 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f53211b;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ a f53212f0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0255a(c cVar, a aVar) {
                super(1);
                this.f53211b = cVar;
                this.f53212f0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f48771a;
            }

            public final void invoke(Throwable th) {
                this.f53211b.c(this.f53212f0.f53214h0);
            }
        }

        public a(Object obj, p pVar) {
            super(obj);
            this.f53209k0 = pVar;
        }

        @Override // kotlinx.coroutines.sync.c.b
        public void C() {
            this.f53209k0.s(r.f53154a);
        }

        @Override // kotlinx.coroutines.sync.c.b
        public boolean E() {
            return D() && this.f53209k0.A(Unit.f48771a, null, new C0255a(c.this, this)) != null;
        }

        @Override // kotlinx.coroutines.internal.m
        public String toString() {
            return "LockCont[" + this.f53214h0 + SearchAddress.SEPARATOR + this.f53209k0 + "] for " + c.this;
        }
    }

    private abstract class b extends m implements f1 {

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f53213j0 = AtomicIntegerFieldUpdater.newUpdater(b.class, "isTaken");

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public final Object f53214h0;

        @NotNull
        private volatile /* synthetic */ int isTaken = 0;

        public b(Object obj) {
            this.f53214h0 = obj;
        }

        public abstract void C();

        public final boolean D() {
            return f53213j0.compareAndSet(this, 0, 1);
        }

        public abstract boolean E();

        @Override // kotlinx.coroutines.f1
        public final void dispose() {
            x();
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.sync.c$c, reason: collision with other inner class name */
    private static final class C0256c extends k {

        @JvmField
        @NotNull
        public volatile Object owner;

        public C0256c(Object obj) {
            this.owner = obj;
        }

        @Override // kotlinx.coroutines.internal.m
        public String toString() {
            return "LockedQueue[" + this.owner + ']';
        }
    }

    private static final class d extends kotlinx.coroutines.internal.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C0256c f53216b;

        public d(C0256c c0256c) {
            this.f53216b = c0256c;
        }

        @Override // kotlinx.coroutines.internal.c
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(c cVar, Object obj) {
            androidx.concurrent.futures.a.a(c.f53208a, cVar, this, obj == null ? kotlinx.coroutines.sync.d.f53224f : this.f53216b);
        }

        @Override // kotlinx.coroutines.internal.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object g(c cVar) {
            if (this.f53216b.C()) {
                return null;
            }
            return kotlinx.coroutines.sync.d.f53220b;
        }
    }

    static final class e extends Lambda implements Function1 {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ Object f53218f0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Object obj) {
            super(1);
            this.f53218f0 = obj;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.f48771a;
        }

        public final void invoke(Throwable th) {
            c.this.c(this.f53218f0);
        }
    }

    public c(boolean z6) {
        this._state = z6 ? kotlinx.coroutines.sync.d.f53223e : kotlinx.coroutines.sync.d.f53224f;
    }

    private final Object d(Object obj, Continuation continuation) {
        q qVarB = s.b(IntrinsicsKt__IntrinsicsJvmKt.b(continuation));
        a aVar = new a(obj, qVarB);
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof kotlinx.coroutines.sync.a) {
                kotlinx.coroutines.sync.a aVar2 = (kotlinx.coroutines.sync.a) obj2;
                if (aVar2.f53207a != kotlinx.coroutines.sync.d.f53222d) {
                    androidx.concurrent.futures.a.a(f53208a, this, obj2, new C0256c(aVar2.f53207a));
                } else {
                    if (androidx.concurrent.futures.a.a(f53208a, this, obj2, obj == null ? kotlinx.coroutines.sync.d.f53223e : new kotlinx.coroutines.sync.a(obj))) {
                        qVarB.b(Unit.f48771a, new e(obj));
                        break;
                    }
                }
            } else if (obj2 instanceof C0256c) {
                C0256c c0256c = (C0256c) obj2;
                if (c0256c.owner == obj) {
                    throw new IllegalStateException(("Already locked by " + obj).toString());
                }
                c0256c.g(aVar);
                if (this._state == obj2 || !aVar.D()) {
                    s.c(qVarB, aVar);
                    break;
                }
                aVar = new a(obj, qVarB);
            } else {
                if (!(obj2 instanceof u)) {
                    throw new IllegalStateException(("Illegal state " + obj2).toString());
                }
                ((u) obj2).c(this);
            }
        }
        Object objU = qVarB.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU == kotlin.coroutines.intrinsics.a.c() ? objU : Unit.f48771a;
    }

    @Override // kotlinx.coroutines.sync.b
    public boolean a() {
        while (true) {
            Object obj = this._state;
            if (obj instanceof kotlinx.coroutines.sync.a) {
                return ((kotlinx.coroutines.sync.a) obj).f53207a != kotlinx.coroutines.sync.d.f53222d;
            }
            if (obj instanceof C0256c) {
                return true;
            }
            if (!(obj instanceof u)) {
                throw new IllegalStateException(("Illegal state " + obj).toString());
            }
            ((u) obj).c(this);
        }
    }

    @Override // kotlinx.coroutines.sync.b
    public Object b(Object obj, Continuation continuation) {
        if (e(obj)) {
            return Unit.f48771a;
        }
        Object objD = d(obj, continuation);
        return objD == kotlin.coroutines.intrinsics.a.c() ? objD : Unit.f48771a;
    }

    @Override // kotlinx.coroutines.sync.b
    public void c(Object obj) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof kotlinx.coroutines.sync.a) {
                if (obj != null) {
                    kotlinx.coroutines.sync.a aVar = (kotlinx.coroutines.sync.a) obj2;
                    if (aVar.f53207a != obj) {
                        throw new IllegalStateException(("Mutex is locked by " + aVar.f53207a + " but expected " + obj).toString());
                    }
                } else if (((kotlinx.coroutines.sync.a) obj2).f53207a == kotlinx.coroutines.sync.d.f53222d) {
                    throw new IllegalStateException("Mutex is not locked".toString());
                }
                if (androidx.concurrent.futures.a.a(f53208a, this, obj2, kotlinx.coroutines.sync.d.f53224f)) {
                    return;
                }
            } else if (obj2 instanceof u) {
                ((u) obj2).c(this);
            } else {
                if (!(obj2 instanceof C0256c)) {
                    throw new IllegalStateException(("Illegal state " + obj2).toString());
                }
                if (obj != null) {
                    C0256c c0256c = (C0256c) obj2;
                    if (c0256c.owner != obj) {
                        throw new IllegalStateException(("Mutex is locked by " + c0256c.owner + " but expected " + obj).toString());
                    }
                }
                C0256c c0256c2 = (C0256c) obj2;
                m mVarY = c0256c2.y();
                if (mVarY == null) {
                    d dVar = new d(c0256c2);
                    if (androidx.concurrent.futures.a.a(f53208a, this, obj2, dVar) && dVar.c(this) == null) {
                        return;
                    }
                } else {
                    b bVar = (b) mVarY;
                    if (bVar.E()) {
                        Object obj3 = bVar.f53214h0;
                        if (obj3 == null) {
                            obj3 = kotlinx.coroutines.sync.d.f53221c;
                        }
                        c0256c2.owner = obj3;
                        bVar.C();
                        return;
                    }
                }
            }
        }
    }

    public boolean e(Object obj) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof kotlinx.coroutines.sync.a) {
                if (((kotlinx.coroutines.sync.a) obj2).f53207a != kotlinx.coroutines.sync.d.f53222d) {
                    return false;
                }
                if (androidx.concurrent.futures.a.a(f53208a, this, obj2, obj == null ? kotlinx.coroutines.sync.d.f53223e : new kotlinx.coroutines.sync.a(obj))) {
                    return true;
                }
            } else {
                if (obj2 instanceof C0256c) {
                    if (((C0256c) obj2).owner != obj) {
                        return false;
                    }
                    throw new IllegalStateException(("Already locked by " + obj).toString());
                }
                if (!(obj2 instanceof u)) {
                    throw new IllegalStateException(("Illegal state " + obj2).toString());
                }
                ((u) obj2).c(this);
            }
        }
    }

    public String toString() {
        while (true) {
            Object obj = this._state;
            if (obj instanceof kotlinx.coroutines.sync.a) {
                return "Mutex[" + ((kotlinx.coroutines.sync.a) obj).f53207a + ']';
            }
            if (!(obj instanceof u)) {
                if (!(obj instanceof C0256c)) {
                    throw new IllegalStateException(("Illegal state " + obj).toString());
                }
                return "Mutex[" + ((C0256c) obj).owner + ']';
            }
            ((u) obj).c(this);
        }
    }
}
