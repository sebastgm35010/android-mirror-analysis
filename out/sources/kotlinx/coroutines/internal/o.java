package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class o {

    @NotNull
    private volatile /* synthetic */ Object _next = null;

    @NotNull
    private volatile /* synthetic */ long _state = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f53108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f53109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f53110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private /* synthetic */ AtomicReferenceArray f53111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f53104e = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final z f53107h = new z("REMOVE_FROZEN");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f53105f = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "_next");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f53106g = AtomicLongFieldUpdater.newUpdater(o.class, "_state");

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(long j7) {
            return (j7 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        public final long b(long j7, int i7) {
            return d(j7, 1073741823L) | ((long) i7);
        }

        public final long c(long j7, int i7) {
            return d(j7, 1152921503533105152L) | (((long) i7) << 30);
        }

        public final long d(long j7, long j8) {
            return j7 & (~j8);
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f53112a;

        public b(int i7) {
            this.f53112a = i7;
        }
    }

    public o(int i7, boolean z6) {
        this.f53108a = i7;
        this.f53109b = z6;
        int i8 = i7 - 1;
        this.f53110c = i8;
        this.f53111d = new AtomicReferenceArray(i7);
        if (i8 > 1073741823) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if ((i7 & i8) != 0) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    private final o b(long j7) {
        o oVar = new o(this.f53108a * 2, this.f53109b);
        int i7 = (int) (1073741823 & j7);
        int i8 = (int) ((1152921503533105152L & j7) >> 30);
        while (true) {
            int i9 = this.f53110c;
            if ((i7 & i9) == (i8 & i9)) {
                oVar._state = f53104e.d(j7, 1152921504606846976L);
                return oVar;
            }
            Object bVar = this.f53111d.get(i9 & i7);
            if (bVar == null) {
                bVar = new b(i7);
            }
            oVar.f53111d.set(oVar.f53110c & i7, bVar);
            i7++;
        }
    }

    private final o c(long j7) {
        while (true) {
            o oVar = (o) this._next;
            if (oVar != null) {
                return oVar;
            }
            androidx.concurrent.futures.a.a(f53105f, this, null, b(j7));
        }
    }

    private final o e(int i7, Object obj) {
        Object obj2 = this.f53111d.get(this.f53110c & i7);
        if (!(obj2 instanceof b) || ((b) obj2).f53112a != i7) {
            return null;
        }
        this.f53111d.set(i7 & this.f53110c, obj);
        return this;
    }

    private final long h() {
        long j7;
        long j8;
        do {
            j7 = this._state;
            if ((j7 & 1152921504606846976L) != 0) {
                return j7;
            }
            j8 = j7 | 1152921504606846976L;
        } while (!f53106g.compareAndSet(this, j7, j8));
        return j8;
    }

    private final o k(int i7, int i8) {
        long j7;
        int i9;
        do {
            j7 = this._state;
            i9 = (int) (1073741823 & j7);
            if ((1152921504606846976L & j7) != 0) {
                return i();
            }
        } while (!f53106g.compareAndSet(this, j7, f53104e.b(j7, i8)));
        this.f53111d.set(i9 & this.f53110c, null);
        return null;
    }

    public final int a(Object obj) {
        while (true) {
            long j7 = this._state;
            if ((3458764513820540928L & j7) != 0) {
                return f53104e.a(j7);
            }
            int i7 = (int) (1073741823 & j7);
            int i8 = (int) ((1152921503533105152L & j7) >> 30);
            int i9 = this.f53110c;
            if (((i8 + 2) & i9) == (i7 & i9)) {
                return 1;
            }
            if (!this.f53109b && this.f53111d.get(i8 & i9) != null) {
                int i10 = this.f53108a;
                if (i10 < 1024 || ((i8 - i7) & 1073741823) > (i10 >> 1)) {
                    return 1;
                }
            } else if (f53106g.compareAndSet(this, j7, f53104e.c(j7, (i8 + 1) & 1073741823))) {
                this.f53111d.set(i8 & i9, obj);
                o oVarE = this;
                while ((oVarE._state & 1152921504606846976L) != 0 && (oVarE = oVarE.i().e(i8, obj)) != null) {
                }
                return 0;
            }
        }
    }

    public final boolean d() {
        long j7;
        do {
            j7 = this._state;
            if ((j7 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j7) != 0) {
                return false;
            }
        } while (!f53106g.compareAndSet(this, j7, j7 | 2305843009213693952L));
        return true;
    }

    public final int f() {
        long j7 = this._state;
        return (((int) ((j7 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j7))) & 1073741823;
    }

    public final boolean g() {
        long j7 = this._state;
        return ((int) (1073741823 & j7)) == ((int) ((j7 & 1152921503533105152L) >> 30));
    }

    public final o i() {
        return c(h());
    }

    public final Object j() {
        while (true) {
            long j7 = this._state;
            if ((1152921504606846976L & j7) != 0) {
                return f53107h;
            }
            int i7 = (int) (1073741823 & j7);
            int i8 = this.f53110c;
            if ((((int) ((1152921503533105152L & j7) >> 30)) & i8) == (i7 & i8)) {
                return null;
            }
            Object obj = this.f53111d.get(i8 & i7);
            if (obj == null) {
                if (this.f53109b) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i9 = (i7 + 1) & 1073741823;
                if (f53106g.compareAndSet(this, j7, f53104e.b(j7, i9))) {
                    this.f53111d.set(this.f53110c & i7, null);
                    return obj;
                }
                if (this.f53109b) {
                    o oVarK = this;
                    do {
                        oVarK = oVarK.k(i7, i9);
                    } while (oVarK != null);
                    return obj;
                }
            }
        }
    }
}
