package c1;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f1794b = new b(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f1795c = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f1796a;

    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f1797a;

        public a(Throwable th) {
            this.f1797a = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && Intrinsics.e(this.f1797a, ((a) obj).f1797a);
        }

        public int hashCode() {
            Throwable th = this.f1797a;
            if (th != null) {
                return th.hashCode();
            }
            return 0;
        }

        @Override // c1.j.c
        public String toString() {
            return "Closed(" + this.f1797a + ')';
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Object a(Throwable th) {
            return j.c(new a(th));
        }

        public final Object b() {
            return j.c(j.f1795c);
        }

        public final Object c(Object obj) {
            return j.c(obj);
        }

        private b() {
        }
    }

    public static class c {
        public String toString() {
            return "Failed";
        }
    }

    private /* synthetic */ j(Object obj) {
        this.f1796a = obj;
    }

    public static final /* synthetic */ j b(Object obj) {
        return new j(obj);
    }

    public static boolean d(Object obj, Object obj2) {
        return (obj2 instanceof j) && Intrinsics.e(obj, ((j) obj2).l());
    }

    public static final Throwable e(Object obj) {
        a aVar = obj instanceof a ? (a) obj : null;
        if (aVar != null) {
            return aVar.f1797a;
        }
        return null;
    }

    public static final Object f(Object obj) {
        if (obj instanceof c) {
            return null;
        }
        return obj;
    }

    public static final Object g(Object obj) throws Throwable {
        Throwable th;
        if (!(obj instanceof c)) {
            return obj;
        }
        if ((obj instanceof a) && (th = ((a) obj).f1797a) != null) {
            throw th;
        }
        throw new IllegalStateException(("Trying to call 'getOrThrow' on a failed channel result: " + obj).toString());
    }

    public static int h(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static final boolean i(Object obj) {
        return obj instanceof a;
    }

    public static final boolean j(Object obj) {
        return !(obj instanceof c);
    }

    public static String k(Object obj) {
        if (obj instanceof a) {
            return ((a) obj).toString();
        }
        return "Value(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return d(this.f1796a, obj);
    }

    public int hashCode() {
        return h(this.f1796a);
    }

    public final /* synthetic */ Object l() {
        return this.f1796a;
    }

    public String toString() {
        return k(this.f1796a);
    }

    public static Object c(Object obj) {
        return obj;
    }
}
