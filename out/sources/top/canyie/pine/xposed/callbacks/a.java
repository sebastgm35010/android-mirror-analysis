package top.canyie.pine.xposed.callbacks;

import top.canyie.pine.xposed.b;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a implements Comparable {
    public static final int PRIORITY_DEFAULT = 50;
    public static final int PRIORITY_HIGHEST = 10000;
    public static final int PRIORITY_LOWEST = -10000;
    public final int priority = 50;

    /* JADX INFO: renamed from: top.canyie.pine.xposed.callbacks.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0364a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object[] f60307a = null;

        protected AbstractC0364a() {
        }
    }

    public static void callAll(AbstractC0364a abstractC0364a) {
        if (abstractC0364a.f60307a == null) {
            throw new IllegalStateException("This object was not created for use with callAll");
        }
        int i7 = 0;
        while (true) {
            Object[] objArr = abstractC0364a.f60307a;
            if (i7 >= objArr.length) {
                return;
            }
            try {
                ((a) objArr[i7]).call(abstractC0364a);
            } catch (Throwable th) {
                b.b(th);
            }
            i7++;
        }
    }

    protected void call(AbstractC0364a abstractC0364a) throws Throwable {
    }

    @Override // java.lang.Comparable
    public int compareTo(a aVar) {
        if (this == aVar) {
            return 0;
        }
        int i7 = aVar.priority;
        int i8 = this.priority;
        if (i7 != i8) {
            return i7 - i8;
        }
        return System.identityHashCode(this) < System.identityHashCode(aVar) ? -1 : 1;
    }
}
