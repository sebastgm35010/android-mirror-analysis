package o0;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;
import okhttp3.Call;
import okhttp3.WebSocket;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d extends n0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f59059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f59060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map f59061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f59062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f59063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f59064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected String f59065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected String f59066i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected String f59067j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected o0.c f59068k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected e f59069l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected WebSocket.Factory f59070m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected Call.Factory f59071n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected Map f59072o;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVar = d.this;
            e eVar = dVar.f59069l;
            if (eVar == e.CLOSED || eVar == null) {
                dVar.f59069l = e.OPENING;
                dVar.j();
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVar = d.this;
            e eVar = dVar.f59069l;
            if (eVar == e.OPENING || eVar == e.OPEN) {
                dVar.i();
                d.this.k();
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q0.b[] f59075b;

        c(q0.b[] bVarArr) {
            this.f59075b = bVarArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVar = d.this;
            if (dVar.f59069l != e.OPEN) {
                throw new RuntimeException("Transport not open");
            }
            dVar.s(this.f59075b);
        }
    }

    /* JADX INFO: renamed from: o0.d$d, reason: collision with other inner class name */
    public static class C0316d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f59077a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f59078b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f59079c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f59080d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f59081e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f59082f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f59083g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Map f59084h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected o0.c f59085i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public WebSocket.Factory f59086j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Call.Factory f59087k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Map f59088l;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public enum e {
        OPENING,
        OPEN,
        CLOSED,
        PAUSED;

        @Override // java.lang.Enum
        public String toString() {
            return super.toString().toLowerCase();
        }
    }

    public d(C0316d c0316d) {
        this.f59065h = c0316d.f59078b;
        this.f59066i = c0316d.f59077a;
        this.f59064g = c0316d.f59082f;
        this.f59062e = c0316d.f59080d;
        this.f59061d = c0316d.f59084h;
        this.f59067j = c0316d.f59079c;
        this.f59063f = c0316d.f59081e;
        this.f59068k = c0316d.f59085i;
        this.f59070m = c0316d.f59086j;
        this.f59071n = c0316d.f59087k;
        this.f59072o = c0316d.f59088l;
    }

    public d h() {
        v0.a.i(new b());
        return this;
    }

    protected abstract void i();

    protected abstract void j();

    protected void k() {
        this.f59069l = e.CLOSED;
        a("close", new Object[0]);
    }

    protected void l(String str) {
        p(q0.c.b(str));
    }

    protected void m(byte[] bArr) {
        p(q0.c.c(bArr));
    }

    protected d n(String str, Exception exc) {
        a("error", new o0.a(str, exc));
        return this;
    }

    protected void o() {
        this.f59069l = e.OPEN;
        this.f59059b = true;
        a(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, new Object[0]);
    }

    protected void p(q0.b bVar) {
        a("packet", bVar);
    }

    public d q() {
        v0.a.i(new a());
        return this;
    }

    public void r(q0.b[] bVarArr) {
        v0.a.i(new c(bVarArr));
    }

    protected abstract void s(q0.b[] bVarArr);
}
