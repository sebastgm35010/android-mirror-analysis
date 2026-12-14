package m3;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f53545f = {5, 6, 7, 9, 10, 11, 12, 17};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static a f53546g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f53547a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f53548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f53549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f53550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f53551e;

    public interface b {
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f53552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f53553b;

        private c() {
            this.f53552a = false;
            this.f53553b = false;
        }
    }

    private static class d {
        private d() {
        }
    }

    private static class e {
        private e() {
        }
    }

    private a() {
        this.f53548b = new c();
        this.f53549c = new e();
        this.f53550d = new d();
        n3.a.h(false);
        this.f53551e = null;
    }

    public static a b() {
        if (f53546g == null) {
            synchronized (a.class) {
                try {
                    if (f53546g == null) {
                        f53546g = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f53546g;
    }

    public void a(b bVar) {
        this.f53547a.add(bVar);
    }

    public void c(b bVar) {
        this.f53547a.remove(bVar);
    }
}
