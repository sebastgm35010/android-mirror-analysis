package m0;

import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.Call;
import okhttp3.WebSocket;

/* JADX INFO: loaded from: classes7.dex */
public class c extends n0.a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Logger f53373u = Logger.getLogger(c.class.getName());

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static WebSocket.Factory f53374v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static Call.Factory f53375w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    l f53376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f53377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f53378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f53379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f53380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f53381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f53382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f53383i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private double f53384j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private l0.a f53385k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f53386l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private URI f53387m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List f53388n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Queue f53389o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private k f53390p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    o0.c f53391q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private u0.e.b f53392r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private u0.e.a f53393s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    ConcurrentHashMap f53394t;

    class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j f53395b;

        /* JADX INFO: renamed from: m0.c$a$a, reason: collision with other inner class name */
        class C0258a implements n0.a.InterfaceC0268a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c f53397a;

            C0258a(c cVar) {
                this.f53397a = cVar;
            }

            @Override // n0.a.InterfaceC0268a
            public void call(Object... objArr) {
                this.f53397a.a(NotificationCompat.CATEGORY_TRANSPORT, objArr);
            }
        }

        class b implements n0.a.InterfaceC0268a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c f53399a;

            b(c cVar) {
                this.f53399a = cVar;
            }

            @Override // n0.a.InterfaceC0268a
            public void call(Object... objArr) {
                this.f53399a.J();
                j jVar = a.this.f53395b;
                if (jVar != null) {
                    jVar.a(null);
                }
            }
        }

        /* JADX INFO: renamed from: m0.c$a$c, reason: collision with other inner class name */
        class C0259c implements n0.a.InterfaceC0268a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c f53401a;

            C0259c(c cVar) {
                this.f53401a = cVar;
            }

            @Override // n0.a.InterfaceC0268a
            public void call(Object... objArr) {
                Object obj = objArr.length > 0 ? objArr[0] : null;
                c.f53373u.fine("connect_error");
                this.f53401a.B();
                c cVar = this.f53401a;
                cVar.f53376b = l.CLOSED;
                cVar.a("error", obj);
                if (a.this.f53395b != null) {
                    a.this.f53395b.a(new m0.f("Connection error", obj instanceof Exception ? (Exception) obj : null));
                } else {
                    this.f53401a.F();
                }
            }
        }

        class d implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ long f53403b;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ m0.d.b f53404f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            final /* synthetic */ o0.c f53405g0;

            d(long j7, m0.d.b bVar, o0.c cVar) {
                this.f53403b = j7;
                this.f53404f0 = bVar;
                this.f53405g0 = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.f53373u.fine(String.format("connect attempt timed out after %d", Long.valueOf(this.f53403b)));
                this.f53404f0.destroy();
                this.f53405g0.B();
                this.f53405g0.a("error", new m0.f("timeout"));
            }
        }

        class e extends TimerTask {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Runnable f53407b;

            e(Runnable runnable) {
                this.f53407b = runnable;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                v0.a.i(this.f53407b);
            }
        }

        class f implements m0.d.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Timer f53409a;

            f(Timer timer) {
                this.f53409a = timer;
            }

            @Override // m0.d.b
            public void destroy() {
                this.f53409a.cancel();
            }
        }

        a(j jVar) {
            this.f53395b = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar;
            Logger logger = c.f53373u;
            Level level = Level.FINE;
            if (logger.isLoggable(level)) {
                c.f53373u.fine(String.format("readyState %s", c.this.f53376b));
            }
            l lVar2 = c.this.f53376b;
            if (lVar2 == l.OPEN || lVar2 == (lVar = l.OPENING)) {
                return;
            }
            if (c.f53373u.isLoggable(level)) {
                c.f53373u.fine(String.format("opening %s", c.this.f53387m));
            }
            c.this.f53391q = new i(c.this.f53387m, c.this.f53390p);
            c cVar = c.this;
            o0.c cVar2 = cVar.f53391q;
            cVar.f53376b = lVar;
            cVar.f53378d = false;
            cVar2.e(NotificationCompat.CATEGORY_TRANSPORT, new C0258a(cVar));
            m0.d.b bVarA = m0.d.a(cVar2, TtmlNode.TEXT_EMPHASIS_MARK_OPEN, new b(cVar));
            m0.d.b bVarA2 = m0.d.a(cVar2, "error", new C0259c(cVar));
            long j7 = c.this.f53386l;
            d dVar = new d(j7, bVarA, cVar2);
            if (j7 == 0) {
                v0.a.i(dVar);
                return;
            }
            if (c.this.f53386l > 0) {
                c.f53373u.fine(String.format("connection attempt will timeout after %d", Long.valueOf(j7)));
                Timer timer = new Timer();
                timer.schedule(new e(dVar), j7);
                c.this.f53389o.add(new f(timer));
            }
            c.this.f53389o.add(bVarA);
            c.this.f53389o.add(bVarA2);
            c.this.f53391q.O();
        }
    }

    class b implements n0.a.InterfaceC0268a {
        b() {
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            Object obj = objArr[0];
            try {
                if (obj instanceof String) {
                    c.this.f53393s.add((String) obj);
                } else if (obj instanceof byte[]) {
                    c.this.f53393s.add((byte[]) obj);
                }
            } catch (u0.b e7) {
                c.f53373u.fine("error while decoding the packet: " + e7.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: m0.c$c, reason: collision with other inner class name */
    class C0260c implements n0.a.InterfaceC0268a {
        C0260c() {
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            c.this.I((Exception) objArr[0]);
        }
    }

    class d implements n0.a.InterfaceC0268a {
        d() {
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            c.this.G((String) objArr[0]);
        }
    }

    class e implements u0.e.a.InterfaceC0367a {
        e() {
        }

        @Override // u0.e.a.InterfaceC0367a
        public void a(u0.d dVar) {
            c.this.H(dVar);
        }
    }

    class f implements u0.e.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f53415a;

        f(c cVar) {
            this.f53415a = cVar;
        }

        @Override // u0.e.b.a
        public void call(Object[] objArr) {
            for (Object obj : objArr) {
                if (obj instanceof String) {
                    this.f53415a.f53391q.X((String) obj);
                } else if (obj instanceof byte[]) {
                    this.f53415a.f53391q.Z((byte[]) obj);
                }
            }
            this.f53415a.f53380f = false;
            this.f53415a.O();
        }
    }

    class g extends TimerTask {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f53417b;

        class a implements Runnable {

            /* JADX INFO: renamed from: m0.c$g$a$a, reason: collision with other inner class name */
            class C0261a implements j {
                C0261a() {
                }

                @Override // m0.c.j
                public void a(Exception exc) {
                    if (exc == null) {
                        c.f53373u.fine("reconnect success");
                        g.this.f53417b.K();
                    } else {
                        c.f53373u.fine("reconnect attempt error");
                        g.this.f53417b.f53379e = false;
                        g.this.f53417b.R();
                        g.this.f53417b.a("reconnect_error", exc);
                    }
                }
            }

            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (g.this.f53417b.f53378d) {
                    return;
                }
                c.f53373u.fine("attempting reconnect");
                g.this.f53417b.a("reconnect_attempt", Integer.valueOf(g.this.f53417b.f53385k.b()));
                if (g.this.f53417b.f53378d) {
                    return;
                }
                g.this.f53417b.M(new C0261a());
            }
        }

        g(c cVar) {
            this.f53417b = cVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            v0.a.i(new a());
        }
    }

    class h implements m0.d.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Timer f53421a;

        h(Timer timer) {
            this.f53421a = timer;
        }

        @Override // m0.d.b
        public void destroy() {
            this.f53421a.cancel();
        }
    }

    private static class i extends o0.c {
        i(URI uri, o0.c.t tVar) {
            super(uri, tVar);
        }
    }

    public interface j {
        void a(Exception exc);
    }

    public static class k extends o0.c.t {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f53424t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public long f53425u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public long f53426v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public double f53427w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public u0.e.b f53428x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public u0.e.a f53429y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public Map f53430z;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f53423s = true;
        public long A = SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US;
    }

    enum l {
        CLOSED,
        OPENING,
        OPEN
    }

    public c(URI uri, k kVar) {
        kVar = kVar == null ? new k() : kVar;
        if (kVar.f59078b == null) {
            kVar.f59078b = "/socket.io";
        }
        if (kVar.f59086j == null) {
            kVar.f59086j = f53374v;
        }
        if (kVar.f59087k == null) {
            kVar.f59087k = f53375w;
        }
        this.f53390p = kVar;
        this.f53394t = new ConcurrentHashMap();
        this.f53389o = new LinkedList();
        S(kVar.f53423s);
        int i7 = kVar.f53424t;
        T(i7 == 0 ? Integer.MAX_VALUE : i7);
        long j7 = kVar.f53425u;
        V(j7 == 0 ? 1000L : j7);
        long j8 = kVar.f53426v;
        X(j8 == 0 ? 5000L : j8);
        double d7 = kVar.f53427w;
        Q(d7 == 0.0d ? 0.5d : d7);
        this.f53385k = new l0.a().f(U()).e(W()).d(P());
        Z(kVar.A);
        this.f53376b = l.CLOSED;
        this.f53387m = uri;
        this.f53380f = false;
        this.f53388n = new ArrayList();
        u0.e.b bVar = kVar.f53428x;
        this.f53392r = bVar == null ? new u0.c.C0366c() : bVar;
        u0.e.a aVar = kVar.f53429y;
        this.f53393s = aVar == null ? new u0.c.b() : aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        f53373u.fine("cleanup");
        while (true) {
            m0.d.b bVar = (m0.d.b) this.f53389o.poll();
            if (bVar == null) {
                this.f53393s.a(null);
                this.f53388n.clear();
                this.f53380f = false;
                this.f53393s.destroy();
                return;
            }
            bVar.destroy();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        if (!this.f53379e && this.f53377c && this.f53385k.b() == 0) {
            R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(String str) {
        f53373u.fine("onclose");
        B();
        this.f53385k.c();
        this.f53376b = l.CLOSED;
        a("close", str);
        if (!this.f53377c || this.f53378d) {
            return;
        }
        R();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(u0.d dVar) {
        a("packet", dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(Exception exc) {
        f53373u.log(Level.FINE, "error", (Throwable) exc);
        a("error", exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        f53373u.fine(TtmlNode.TEXT_EMPHASIS_MARK_OPEN);
        B();
        this.f53376b = l.OPEN;
        a(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, new Object[0]);
        o0.c cVar = this.f53391q;
        this.f53389o.add(m0.d.a(cVar, "data", new b()));
        this.f53389o.add(m0.d.a(cVar, "error", new C0260c()));
        this.f53389o.add(m0.d.a(cVar, "close", new d()));
        this.f53393s.a(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        int iB = this.f53385k.b();
        this.f53379e = false;
        this.f53385k.c();
        a("reconnect", Integer.valueOf(iB));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        if (this.f53388n.isEmpty() || this.f53380f) {
            return;
        }
        N((u0.d) this.f53388n.remove(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R() {
        if (this.f53379e || this.f53378d) {
            return;
        }
        if (this.f53385k.b() >= this.f53381g) {
            f53373u.fine("reconnect failed");
            this.f53385k.c();
            a("reconnect_failed", new Object[0]);
            this.f53379e = false;
            return;
        }
        long jA = this.f53385k.a();
        f53373u.fine(String.format("will wait %dms before reconnect attempt", Long.valueOf(jA)));
        this.f53379e = true;
        Timer timer = new Timer();
        timer.schedule(new g(this), jA);
        this.f53389o.add(new h(timer));
    }

    void C() {
        f53373u.fine("disconnect");
        this.f53378d = true;
        this.f53379e = false;
        if (this.f53376b != l.OPEN) {
            B();
        }
        this.f53385k.c();
        this.f53376b = l.CLOSED;
        o0.c cVar = this.f53391q;
        if (cVar != null) {
            cVar.B();
        }
    }

    void D() {
        synchronized (this.f53394t) {
            try {
                Iterator it = this.f53394t.values().iterator();
                while (it.hasNext()) {
                    if (((m0.e) it.next()).E()) {
                        f53373u.fine("socket is still active, skipping close");
                        return;
                    }
                }
                C();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean E() {
        return this.f53379e;
    }

    public c L() {
        return M(null);
    }

    public c M(j jVar) {
        v0.a.i(new a(jVar));
        return this;
    }

    void N(u0.d dVar) {
        Logger logger = f53373u;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(String.format("writing packet %s", dVar));
        }
        if (this.f53380f) {
            this.f53388n.add(dVar);
        } else {
            this.f53380f = true;
            this.f53392r.a(dVar, new f(this));
        }
    }

    public final double P() {
        return this.f53384j;
    }

    public c Q(double d7) {
        this.f53384j = d7;
        l0.a aVar = this.f53385k;
        if (aVar != null) {
            aVar.d(d7);
        }
        return this;
    }

    public c S(boolean z6) {
        this.f53377c = z6;
        return this;
    }

    public c T(int i7) {
        this.f53381g = i7;
        return this;
    }

    public final long U() {
        return this.f53382h;
    }

    public c V(long j7) {
        this.f53382h = j7;
        l0.a aVar = this.f53385k;
        if (aVar != null) {
            aVar.f(j7);
        }
        return this;
    }

    public final long W() {
        return this.f53383i;
    }

    public c X(long j7) {
        this.f53383i = j7;
        l0.a aVar = this.f53385k;
        if (aVar != null) {
            aVar.e(j7);
        }
        return this;
    }

    public m0.e Y(String str, k kVar) {
        m0.e eVar;
        synchronized (this.f53394t) {
            try {
                eVar = (m0.e) this.f53394t.get(str);
                if (eVar == null) {
                    eVar = new m0.e(this, str, kVar);
                    this.f53394t.put(str, eVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    public c Z(long j7) {
        this.f53386l = j7;
        return this;
    }
}
