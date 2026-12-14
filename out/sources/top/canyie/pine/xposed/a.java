package top.canyie.pine.xposed;

import java.lang.reflect.Member;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a extends top.canyie.pine.xposed.callbacks.a {

    /* JADX INFO: renamed from: top.canyie.pine.xposed.a$a, reason: collision with other inner class name */
    public static final class C0362a extends top.canyie.pine.xposed.callbacks.a.AbstractC0364a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Member f60281b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f60282c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object[] f60283d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Object f60284e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Throwable f60285f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f60286g = false;

        public Object a() {
            return this.f60284e;
        }

        public Throwable b() {
            return this.f60285f;
        }

        public boolean c() {
            return this.f60285f != null;
        }

        public void d(Object obj) {
            this.f60284e = obj;
            this.f60285f = null;
            this.f60286g = true;
        }

        public void e(Throwable th) {
            this.f60285f = th;
            this.f60284e = null;
            this.f60286g = true;
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Member f60287a;

        b(Member member) {
            this.f60287a = member;
        }
    }

    protected void afterHookedMethod(C0362a c0362a) throws Throwable {
    }

    protected void beforeHookedMethod(C0362a c0362a) throws Throwable {
    }
}
