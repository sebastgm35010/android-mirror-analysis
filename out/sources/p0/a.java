package p0;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends o0.d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Logger f59751q = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f59752p;

    /* JADX INFO: renamed from: p0.a$a, reason: collision with other inner class name */
    class RunnableC0326a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f59753b;

        /* JADX INFO: renamed from: p0.a$a$a, reason: collision with other inner class name */
        class RunnableC0327a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f59755b;

            RunnableC0327a(a aVar) {
                this.f59755b = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.f59751q.fine("paused");
                ((o0.d) this.f59755b).f59069l = o0.d.e.PAUSED;
                RunnableC0326a.this.f59753b.run();
            }
        }

        /* JADX INFO: renamed from: p0.a$a$b */
        class b implements n0.a.InterfaceC0268a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int[] f59757a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Runnable f59758b;

            b(int[] iArr, Runnable runnable) {
                this.f59757a = iArr;
                this.f59758b = runnable;
            }

            @Override // n0.a.InterfaceC0268a
            public void call(Object... objArr) {
                a.f59751q.fine("pre-pause polling complete");
                int[] iArr = this.f59757a;
                int i7 = iArr[0] - 1;
                iArr[0] = i7;
                if (i7 == 0) {
                    this.f59758b.run();
                }
            }
        }

        /* JADX INFO: renamed from: p0.a$a$c */
        class c implements n0.a.InterfaceC0268a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int[] f59760a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Runnable f59761b;

            c(int[] iArr, Runnable runnable) {
                this.f59760a = iArr;
                this.f59761b = runnable;
            }

            @Override // n0.a.InterfaceC0268a
            public void call(Object... objArr) {
                a.f59751q.fine("pre-pause writing complete");
                int[] iArr = this.f59760a;
                int i7 = iArr[0] - 1;
                iArr[0] = i7;
                if (i7 == 0) {
                    this.f59761b.run();
                }
            }
        }

        RunnableC0326a(Runnable runnable) {
            this.f59753b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            ((o0.d) aVar).f59069l = o0.d.e.PAUSED;
            RunnableC0327a runnableC0327a = new RunnableC0327a(aVar);
            if (!a.this.f59752p && a.this.f59059b) {
                runnableC0327a.run();
                return;
            }
            int[] iArr = {0};
            if (a.this.f59752p) {
                a.f59751q.fine("we are currently polling - waiting to pause");
                iArr[0] = iArr[0] + 1;
                a.this.f("pollComplete", new b(iArr, runnableC0327a));
            }
            if (a.this.f59059b) {
                return;
            }
            a.f59751q.fine("we are currently writing - waiting to pause");
            iArr[0] = iArr[0] + 1;
            a.this.f("drain", new c(iArr, runnableC0327a));
        }
    }

    class b implements q0.c.InterfaceC0335c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f59763a;

        b(a aVar) {
            this.f59763a = aVar;
        }

        @Override // q0.c.InterfaceC0335c
        public boolean a(q0.b bVar, int i7, int i8) {
            if (((o0.d) this.f59763a).f59069l == o0.d.e.OPENING && TtmlNode.TEXT_EMPHASIS_MARK_OPEN.equals(bVar.f59861a)) {
                this.f59763a.o();
            }
            if ("close".equals(bVar.f59861a)) {
                this.f59763a.k();
                return false;
            }
            this.f59763a.p(bVar);
            return true;
        }
    }

    class c implements n0.a.InterfaceC0268a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f59765a;

        c(a aVar) {
            this.f59765a = aVar;
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            a.f59751q.fine("writing close packet");
            this.f59765a.s(new q0.b[]{new q0.b("close")});
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f59767b;

        d(a aVar) {
            this.f59767b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = this.f59767b;
            aVar.f59059b = true;
            aVar.a("drain", new Object[0]);
        }
    }

    class e implements q0.c.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f59769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f59770b;

        e(a aVar, Runnable runnable) {
            this.f59769a = aVar;
            this.f59770b = runnable;
        }

        @Override // q0.c.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void call(String str) {
            this.f59769a.D(str, this.f59770b);
        }
    }

    public a(o0.d.C0316d c0316d) {
        super(c0316d);
        this.f59060c = "polling";
    }

    private void F() {
        f59751q.fine("polling");
        this.f59752p = true;
        C();
        a("poll", new Object[0]);
    }

    private void t(Object obj) {
        Logger logger = f59751q;
        Level level = Level.FINE;
        if (logger.isLoggable(level)) {
            logger.fine(String.format("polling got data %s", obj));
        }
        q0.c.d((String) obj, new b(this));
        if (this.f59069l != o0.d.e.CLOSED) {
            this.f59752p = false;
            a("pollComplete", new Object[0]);
            if (this.f59069l == o0.d.e.OPEN) {
                F();
            } else if (logger.isLoggable(level)) {
                logger.fine(String.format("ignoring poll - transport state '%s'", this.f59069l));
            }
        }
    }

    protected abstract void C();

    protected abstract void D(String str, Runnable runnable);

    public void E(Runnable runnable) {
        v0.a.i(new RunnableC0326a(runnable));
    }

    protected String G() {
        String str;
        String str2;
        Map map = this.f59061d;
        if (map == null) {
            map = new HashMap();
        }
        String str3 = this.f59062e ? "https" : "http";
        if (this.f59063f) {
            map.put(this.f59067j, w0.a.b());
        }
        String strB = t0.a.b(map);
        if (this.f59064g <= 0 || ((!"https".equals(str3) || this.f59064g == 443) && (!"http".equals(str3) || this.f59064g == 80))) {
            str = "";
        } else {
            str = ":" + this.f59064g;
        }
        if (strB.length() > 0) {
            strB = "?" + strB;
        }
        boolean zContains = this.f59066i.contains(":");
        StringBuilder sb = new StringBuilder();
        sb.append(str3);
        sb.append("://");
        if (zContains) {
            str2 = "[" + this.f59066i + "]";
        } else {
            str2 = this.f59066i;
        }
        sb.append(str2);
        sb.append(str);
        sb.append(this.f59065h);
        sb.append(strB);
        return sb.toString();
    }

    @Override // o0.d
    protected void i() {
        c cVar = new c(this);
        if (this.f59069l == o0.d.e.OPEN) {
            f59751q.fine("transport open - closing");
            cVar.call(new Object[0]);
        } else {
            f59751q.fine("transport not open - deferring close");
            f(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, cVar);
        }
    }

    @Override // o0.d
    protected void j() {
        F();
    }

    @Override // o0.d
    protected void l(String str) {
        t(str);
    }

    @Override // o0.d
    protected void s(q0.b[] bVarArr) {
        this.f59059b = false;
        q0.c.g(bVarArr, new e(this, new d(this)));
    }
}
