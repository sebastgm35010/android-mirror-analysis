package o0;

import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.umeng.analytics.pro.ay;
import com.umeng.analytics.pro.bc;
import io.grpc.internal.GrpcUtil;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.WebSocket;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c extends n0.a {
    private static final Logger C = Logger.getLogger(c.class.getName());
    private static boolean D = false;
    private static WebSocket.Factory E;
    private static Call.Factory F;
    private static OkHttpClient G;
    private ScheduledExecutorService A;
    private final n0.a.InterfaceC0268a B;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f58959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f58960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f58961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f58962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f58963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f58964g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f58965h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f58966i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f58967j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f58968k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f58969l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    String f58970m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f58971n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f58972o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List f58973p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Map f58974q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List f58975r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Map f58976s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinkedList f58977t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    o0.d f58978u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Future f58979v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private WebSocket.Factory f58980w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Call.Factory f58981x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Map f58982y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private u f58983z;

    class a implements n0.a.InterfaceC0268a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0.a.InterfaceC0268a f58984a;

        a(n0.a.InterfaceC0268a interfaceC0268a) {
            this.f58984a = interfaceC0268a;
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            this.f58984a.call("transport closed");
        }
    }

    class b implements n0.a.InterfaceC0268a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0.a.InterfaceC0268a f58986a;

        b(n0.a.InterfaceC0268a interfaceC0268a) {
            this.f58986a = interfaceC0268a;
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            this.f58986a.call("socket closed");
        }
    }

    /* JADX INFO: renamed from: o0.c$c, reason: collision with other inner class name */
    class C0313c implements n0.a.InterfaceC0268a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o0.d[] f58988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n0.a.InterfaceC0268a f58989b;

        C0313c(o0.d[] dVarArr, n0.a.InterfaceC0268a interfaceC0268a) {
            this.f58988a = dVarArr;
            this.f58989b = interfaceC0268a;
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            o0.d dVar = (o0.d) objArr[0];
            o0.d dVar2 = this.f58988a[0];
            if (dVar2 == null || dVar.f59060c.equals(dVar2.f59060c)) {
                return;
            }
            if (c.C.isLoggable(Level.FINE)) {
                c.C.fine(String.format("'%s' works - aborting '%s'", dVar.f59060c, this.f58988a[0].f59060c));
            }
            this.f58989b.call(new Object[0]);
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o0.d[] f58991b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ n0.a.InterfaceC0268a f58992f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ n0.a.InterfaceC0268a f58993g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        final /* synthetic */ n0.a.InterfaceC0268a f58994h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        final /* synthetic */ c f58995i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        final /* synthetic */ n0.a.InterfaceC0268a f58996j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        final /* synthetic */ n0.a.InterfaceC0268a f58997k0;

        d(o0.d[] dVarArr, n0.a.InterfaceC0268a interfaceC0268a, n0.a.InterfaceC0268a interfaceC0268a2, n0.a.InterfaceC0268a interfaceC0268a3, c cVar, n0.a.InterfaceC0268a interfaceC0268a4, n0.a.InterfaceC0268a interfaceC0268a5) {
            this.f58991b = dVarArr;
            this.f58992f0 = interfaceC0268a;
            this.f58993g0 = interfaceC0268a2;
            this.f58994h0 = interfaceC0268a3;
            this.f58995i0 = cVar;
            this.f58996j0 = interfaceC0268a4;
            this.f58997k0 = interfaceC0268a5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f58991b[0].d(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, this.f58992f0);
            this.f58991b[0].d("error", this.f58993g0);
            this.f58991b[0].d("close", this.f58994h0);
            this.f58995i0.d("close", this.f58996j0);
            this.f58995i0.d("upgrading", this.f58997k0);
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.S("pong", null);
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f59000b;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (f.this.f59000b.f58983z == u.CLOSED) {
                    return;
                }
                f.this.f59000b.G("ping timeout");
            }
        }

        f(c cVar) {
            this.f59000b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            v0.a.i(new a());
        }
    }

    class g implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f59003b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ Runnable f59004f0;

        g(String str, Runnable runnable) {
            this.f59003b = str;
            this.f59004f0 = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.T(CrashHianalyticsData.MESSAGE, this.f59003b, this.f59004f0);
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ byte[] f59006b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ Runnable f59007f0;

        h(byte[] bArr, Runnable runnable) {
            this.f59006b = bArr;
            this.f59007f0 = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.U(CrashHianalyticsData.MESSAGE, this.f59006b, this.f59007f0);
        }
    }

    class i implements n0.a.InterfaceC0268a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f59009a;

        i(Runnable runnable) {
            this.f59009a = runnable;
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            this.f59009a.run();
        }
    }

    class j implements Runnable {

        class a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f59012b;

            a(c cVar) {
                this.f59012b = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f59012b.G("forced close");
                c.C.fine("socket closing - telling transport to close");
                this.f59012b.f58978u.h();
            }
        }

        class b implements n0.a.InterfaceC0268a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c f59014a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ n0.a.InterfaceC0268a[] f59015b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Runnable f59016c;

            b(c cVar, n0.a.InterfaceC0268a[] interfaceC0268aArr, Runnable runnable) {
                this.f59014a = cVar;
                this.f59015b = interfaceC0268aArr;
                this.f59016c = runnable;
            }

            @Override // n0.a.InterfaceC0268a
            public void call(Object... objArr) {
                this.f59014a.d("upgrade", this.f59015b[0]);
                this.f59014a.d("upgradeError", this.f59015b[0]);
                this.f59016c.run();
            }
        }

        /* JADX INFO: renamed from: o0.c$j$c, reason: collision with other inner class name */
        class RunnableC0314c implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f59018b;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ n0.a.InterfaceC0268a[] f59019f0;

            RunnableC0314c(c cVar, n0.a.InterfaceC0268a[] interfaceC0268aArr) {
                this.f59018b = cVar;
                this.f59019f0 = interfaceC0268aArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f59018b.f("upgrade", this.f59019f0[0]);
                this.f59018b.f("upgradeError", this.f59019f0[0]);
            }
        }

        class d implements n0.a.InterfaceC0268a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f59021a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Runnable f59022b;

            d(Runnable runnable, Runnable runnable2) {
                this.f59021a = runnable;
                this.f59022b = runnable2;
            }

            @Override // n0.a.InterfaceC0268a
            public void call(Object... objArr) {
                if (c.this.f58962e) {
                    this.f59021a.run();
                } else {
                    this.f59022b.run();
                }
            }
        }

        j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.f58983z == u.OPENING || c.this.f58983z == u.OPEN) {
                c.this.f58983z = u.CLOSING;
                c cVar = c.this;
                a aVar = new a(cVar);
                n0.a.InterfaceC0268a[] interfaceC0268aArr = new n0.a.InterfaceC0268a[1];
                interfaceC0268aArr[0] = new b(cVar, interfaceC0268aArr, aVar);
                RunnableC0314c runnableC0314c = new RunnableC0314c(cVar, interfaceC0268aArr);
                if (c.this.f58977t.size() > 0) {
                    c.this.f("drain", new d(runnableC0314c, aVar));
                } else if (c.this.f58962e) {
                    runnableC0314c.run();
                } else {
                    aVar.run();
                }
            }
        }
    }

    class k implements n0.a.InterfaceC0268a {
        k() {
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            c.this.L();
        }
    }

    class l implements Runnable {

        class a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f59026b;

            a(c cVar) {
                this.f59026b = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f59026b.a("error", new o0.a("No transports available"));
            }
        }

        l() {
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0029  */
        /* JADX WARN: Code duplicated, block: B:13:0x0034  */
        /* JADX WARN: Code duplicated, block: B:9:0x001d  */
        @Override // java.lang.Runnable
        public void run() {
            String str;
            if (c.this.f58963f && c.D) {
                str = "websocket";
                if (!c.this.f58973p.contains("websocket")) {
                    if (c.this.f58973p.size() == 0) {
                        v0.a.k(new a(c.this));
                        return;
                    }
                    str = (String) c.this.f58973p.get(0);
                }
            } else {
                if (c.this.f58973p.size() == 0) {
                    v0.a.k(new a(c.this));
                    return;
                }
                str = (String) c.this.f58973p.get(0);
            }
            c.this.f58983z = u.OPENING;
            o0.d dVarC = c.this.C(str);
            c.this.W(dVarC);
            dVarC.q();
        }
    }

    class m implements n0.a.InterfaceC0268a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f59028a;

        m(c cVar) {
            this.f59028a = cVar;
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            this.f59028a.G("transport close");
        }
    }

    class n implements n0.a.InterfaceC0268a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f59030a;

        n(c cVar) {
            this.f59030a = cVar;
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            this.f59030a.J(objArr.length > 0 ? (Exception) objArr[0] : null);
        }
    }

    class o implements n0.a.InterfaceC0268a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f59032a;

        o(c cVar) {
            this.f59032a = cVar;
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            this.f59032a.N(objArr.length > 0 ? (q0.b) objArr[0] : null);
        }
    }

    class p implements n0.a.InterfaceC0268a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f59034a;

        p(c cVar) {
            this.f59034a = cVar;
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            this.f59034a.I();
        }
    }

    class q implements n0.a.InterfaceC0268a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean[] f59036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f59037b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o0.d[] f59038c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f59039d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Runnable[] f59040e;

        class a implements n0.a.InterfaceC0268a {

            /* JADX INFO: renamed from: o0.c$q$a$a, reason: collision with other inner class name */
            class RunnableC0315a implements Runnable {
                RunnableC0315a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    q qVar = q.this;
                    if (qVar.f59036a[0] || u.CLOSED == qVar.f59039d.f58983z) {
                        return;
                    }
                    c.C.fine("changing transport and sending upgrade packet");
                    q.this.f59040e[0].run();
                    q qVar2 = q.this;
                    qVar2.f59039d.W(qVar2.f59038c[0]);
                    q.this.f59038c[0].r(new q0.b[]{new q0.b("upgrade")});
                    q qVar3 = q.this;
                    qVar3.f59039d.a("upgrade", qVar3.f59038c[0]);
                    q qVar4 = q.this;
                    qVar4.f59038c[0] = null;
                    qVar4.f59039d.f58962e = false;
                    q.this.f59039d.E();
                }
            }

            a() {
            }

            @Override // n0.a.InterfaceC0268a
            public void call(Object... objArr) {
                if (q.this.f59036a[0]) {
                    return;
                }
                q0.b bVar = (q0.b) objArr[0];
                if (!"pong".equals(bVar.f59861a) || !ay.f46002s.equals(bVar.f59862b)) {
                    if (c.C.isLoggable(Level.FINE)) {
                        c.C.fine(String.format("probe transport '%s' failed", q.this.f59037b));
                    }
                    o0.a aVar = new o0.a("probe error");
                    q qVar = q.this;
                    aVar.f58953b = qVar.f59038c[0].f59060c;
                    qVar.f59039d.a("upgradeError", aVar);
                    return;
                }
                Logger logger = c.C;
                Level level = Level.FINE;
                if (logger.isLoggable(level)) {
                    c.C.fine(String.format("probe transport '%s' pong", q.this.f59037b));
                }
                q.this.f59039d.f58962e = true;
                q qVar2 = q.this;
                qVar2.f59039d.a("upgrading", qVar2.f59038c[0]);
                o0.d dVar = q.this.f59038c[0];
                if (dVar == null) {
                    return;
                }
                boolean unused = c.D = "websocket".equals(dVar.f59060c);
                if (c.C.isLoggable(level)) {
                    c.C.fine(String.format("pausing current transport '%s'", q.this.f59039d.f58978u.f59060c));
                }
                ((p0.a) q.this.f59039d.f58978u).E(new RunnableC0315a());
            }
        }

        q(boolean[] zArr, String str, o0.d[] dVarArr, c cVar, Runnable[] runnableArr) {
            this.f59036a = zArr;
            this.f59037b = str;
            this.f59038c = dVarArr;
            this.f59039d = cVar;
            this.f59040e = runnableArr;
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            if (this.f59036a[0]) {
                return;
            }
            if (c.C.isLoggable(Level.FINE)) {
                c.C.fine(String.format("probe transport '%s' opened", this.f59037b));
            }
            this.f59038c[0].r(new q0.b[]{new q0.b("ping", ay.f46002s)});
            this.f59038c[0].f("packet", new a());
        }
    }

    class r implements n0.a.InterfaceC0268a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean[] f59044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable[] f59045b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o0.d[] f59046c;

        r(boolean[] zArr, Runnable[] runnableArr, o0.d[] dVarArr) {
            this.f59044a = zArr;
            this.f59045b = runnableArr;
            this.f59046c = dVarArr;
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            boolean[] zArr = this.f59044a;
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            this.f59045b[0].run();
            this.f59046c[0].h();
            this.f59046c[0] = null;
        }
    }

    class s implements n0.a.InterfaceC0268a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o0.d[] f59048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n0.a.InterfaceC0268a f59049b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f59050c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f59051d;

        s(o0.d[] dVarArr, n0.a.InterfaceC0268a interfaceC0268a, String str, c cVar) {
            this.f59048a = dVarArr;
            this.f59049b = interfaceC0268a;
            this.f59050c = str;
            this.f59051d = cVar;
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            o0.a aVar;
            Object obj = objArr[0];
            if (obj instanceof Exception) {
                aVar = new o0.a("probe error", (Exception) obj);
            } else if (obj instanceof String) {
                aVar = new o0.a("probe error: " + ((String) obj));
            } else {
                aVar = new o0.a("probe error");
            }
            aVar.f58953b = this.f59048a[0].f59060c;
            this.f59049b.call(new Object[0]);
            if (c.C.isLoggable(Level.FINE)) {
                c.C.fine(String.format("probe transport \"%s\" failed because of error: %s", this.f59050c, obj));
            }
            this.f59051d.a("upgradeError", aVar);
        }
    }

    public static class t extends o0.d.C0316d {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public String[] f59053m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f59054n = true;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f59055o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public String f59056p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public String f59057q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public Map f59058r;

        /* JADX INFO: Access modifiers changed from: private */
        public static t b(URI uri, t tVar) {
            if (tVar == null) {
                tVar = new t();
            }
            tVar.f59056p = uri.getHost();
            tVar.f59080d = "https".equals(uri.getScheme()) || "wss".equals(uri.getScheme());
            tVar.f59082f = uri.getPort();
            String rawQuery = uri.getRawQuery();
            if (rawQuery != null) {
                tVar.f59057q = rawQuery;
            }
            return tVar;
        }
    }

    private enum u {
        OPENING,
        OPEN,
        CLOSING,
        CLOSED;

        @Override // java.lang.Enum
        public String toString() {
            return super.toString().toLowerCase();
        }
    }

    public c(URI uri, t tVar) {
        this(uri != null ? t.b(uri, tVar) : tVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public o0.d C(String str) {
        o0.d bVar;
        Logger logger = C;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(String.format("creating transport '%s'", str));
        }
        HashMap map = new HashMap(this.f58976s);
        map.put("EIO", String.valueOf(4));
        map.put(NotificationCompat.CATEGORY_TRANSPORT, str);
        String str2 = this.f58969l;
        if (str2 != null) {
            map.put("sid", str2);
        }
        o0.d.C0316d c0316d = (o0.d.C0316d) this.f58974q.get(str);
        o0.d.C0316d c0316d2 = new o0.d.C0316d();
        c0316d2.f59084h = map;
        c0316d2.f59085i = this;
        c0316d2.f59077a = c0316d != null ? c0316d.f59077a : this.f58970m;
        c0316d2.f59082f = c0316d != null ? c0316d.f59082f : this.f58964g;
        c0316d2.f59080d = c0316d != null ? c0316d.f59080d : this.f58959b;
        c0316d2.f59078b = c0316d != null ? c0316d.f59078b : this.f58971n;
        c0316d2.f59081e = c0316d != null ? c0316d.f59081e : this.f58961d;
        c0316d2.f59079c = c0316d != null ? c0316d.f59079c : this.f58972o;
        c0316d2.f59083g = c0316d != null ? c0316d.f59083g : this.f58965h;
        c0316d2.f59087k = c0316d != null ? c0316d.f59087k : this.f58981x;
        c0316d2.f59086j = c0316d != null ? c0316d.f59086j : this.f58980w;
        c0316d2.f59088l = this.f58982y;
        if ("websocket".equals(str)) {
            bVar = new p0.c(c0316d2);
        } else {
            if (!"polling".equals(str)) {
                throw new RuntimeException();
            }
            bVar = new p0.b(c0316d2);
        }
        a(NotificationCompat.CATEGORY_TRANSPORT, bVar);
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        if (this.f58983z == u.CLOSED || !this.f58978u.f59059b || this.f58962e || this.f58977t.size() == 0) {
            return;
        }
        Logger logger = C;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(String.format("flushing %d packets in socket", Integer.valueOf(this.f58977t.size())));
        }
        this.f58966i = this.f58977t.size();
        o0.d dVar = this.f58978u;
        LinkedList linkedList = this.f58977t;
        dVar.r((q0.b[]) linkedList.toArray(new q0.b[linkedList.size()]));
        a("flush", new Object[0]);
    }

    private ScheduledExecutorService F() {
        ScheduledExecutorService scheduledExecutorService = this.A;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            this.A = Executors.newSingleThreadScheduledExecutor();
        }
        return this.A;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(String str) {
        H(str, null);
    }

    private void H(String str, Exception exc) {
        u uVar = u.OPENING;
        u uVar2 = this.f58983z;
        if (uVar == uVar2 || u.OPEN == uVar2 || u.CLOSING == uVar2) {
            Logger logger = C;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(String.format("socket close with reason: %s", str));
            }
            Future future = this.f58979v;
            if (future != null) {
                future.cancel(false);
            }
            ScheduledExecutorService scheduledExecutorService = this.A;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdown();
            }
            this.f58978u.c("close");
            this.f58978u.h();
            this.f58978u.b();
            this.f58983z = u.CLOSED;
            this.f58969l = null;
            a("close", str, exc);
            this.f58977t.clear();
            this.f58966i = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        for (int i7 = 0; i7 < this.f58966i; i7++) {
            this.f58977t.poll();
        }
        this.f58966i = 0;
        if (this.f58977t.size() == 0) {
            a("drain", new Object[0]);
        } else {
            E();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(Exception exc) {
        Logger logger = C;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(String.format("socket error %s", exc));
        }
        D = false;
        a("error", exc);
        H("transport error", exc);
    }

    private void K(o0.b bVar) {
        a("handshake", bVar);
        String str = bVar.f58955a;
        this.f58969l = str;
        this.f58978u.f59061d.put("sid", str);
        this.f58975r = D(Arrays.asList(bVar.f58956b));
        this.f58967j = bVar.f58957c;
        this.f58968k = bVar.f58958d;
        M();
        if (u.CLOSED == this.f58983z) {
            return;
        }
        L();
        d("heartbeat", this.B);
        e("heartbeat", this.B);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        Future future = this.f58979v;
        if (future != null) {
            future.cancel(false);
        }
        this.f58979v = F().schedule(new f(this), this.f58967j + this.f58968k, TimeUnit.MILLISECONDS);
    }

    private void M() {
        Logger logger = C;
        logger.fine("socket open");
        u uVar = u.OPEN;
        this.f58983z = uVar;
        D = "websocket".equals(this.f58978u.f59060c);
        a(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, new Object[0]);
        E();
        if (this.f58983z == uVar && this.f58960c && (this.f58978u instanceof p0.a)) {
            logger.fine("starting upgrade probes");
            Iterator it = this.f58975r.iterator();
            while (it.hasNext()) {
                P((String) it.next());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(q0.b bVar) {
        u uVar = this.f58983z;
        if (uVar != u.OPENING && uVar != u.OPEN && uVar != u.CLOSING) {
            Logger logger = C;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(String.format("packet received with socket readyState '%s'", this.f58983z));
                return;
            }
            return;
        }
        Logger logger2 = C;
        if (logger2.isLoggable(Level.FINE)) {
            logger2.fine(String.format("socket received: type '%s', data '%s'", bVar.f59861a, bVar.f59862b));
        }
        a("packet", bVar);
        a("heartbeat", new Object[0]);
        if (TtmlNode.TEXT_EMPHASIS_MARK_OPEN.equals(bVar.f59861a)) {
            try {
                K(new o0.b((String) bVar.f59862b));
                return;
            } catch (JSONException e7) {
                a("error", new o0.a(e7));
                return;
            }
        }
        if ("ping".equals(bVar.f59861a)) {
            a("ping", new Object[0]);
            v0.a.i(new e());
        } else if ("error".equals(bVar.f59861a)) {
            o0.a aVar = new o0.a("server error");
            aVar.f58954f0 = bVar.f59862b;
            J(aVar);
        } else if (CrashHianalyticsData.MESSAGE.equals(bVar.f59861a)) {
            a("data", bVar.f59862b);
            a(CrashHianalyticsData.MESSAGE, bVar.f59862b);
        }
    }

    private void P(String str) {
        Logger logger = C;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(String.format("probing transport '%s'", str));
        }
        o0.d[] dVarArr = {C(str)};
        boolean[] zArr = {false};
        D = false;
        Runnable[] runnableArr = {new d(dVarArr, qVar, sVar, aVar, this, bVar, c0313c)};
        q qVar = new q(zArr, str, dVarArr, this, runnableArr);
        r rVar = new r(zArr, runnableArr, dVarArr);
        s sVar = new s(dVarArr, rVar, str, this);
        a aVar = new a(sVar);
        b bVar = new b(sVar);
        C0313c c0313c = new C0313c(dVarArr, rVar);
        dVarArr[0].f(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, qVar);
        dVarArr[0].f("error", sVar);
        dVarArr[0].f("close", aVar);
        f("close", bVar);
        f("upgrading", c0313c);
        dVarArr[0].q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(String str, Runnable runnable) {
        V(new q0.b(str), runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(String str, String str2, Runnable runnable) {
        V(new q0.b(str, str2), runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(String str, byte[] bArr, Runnable runnable) {
        V(new q0.b(str, bArr), runnable);
    }

    private void V(q0.b bVar, Runnable runnable) {
        u uVar = u.CLOSING;
        u uVar2 = this.f58983z;
        if (uVar == uVar2 || u.CLOSED == uVar2) {
            return;
        }
        a("packetCreate", bVar);
        this.f58977t.offer(bVar);
        if (runnable != null) {
            f("flush", new i(runnable));
        }
        E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(o0.d dVar) {
        Logger logger = C;
        Level level = Level.FINE;
        if (logger.isLoggable(level)) {
            logger.fine(String.format("setting transport %s", dVar.f59060c));
        }
        if (this.f58978u != null) {
            if (logger.isLoggable(level)) {
                logger.fine(String.format("clearing existing transport %s", this.f58978u.f59060c));
            }
            this.f58978u.b();
        }
        this.f58978u = dVar;
        dVar.e("drain", new p(this)).e("packet", new o(this)).e("error", new n(this)).e("close", new m(this));
    }

    public c B() {
        v0.a.i(new j());
        return this;
    }

    List D(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (this.f58973p.contains(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public c O() {
        v0.a.i(new l());
        return this;
    }

    public void Q(String str, Runnable runnable) {
        v0.a.i(new g(str, runnable));
    }

    public void R(byte[] bArr, Runnable runnable) {
        v0.a.i(new h(bArr, runnable));
    }

    public void X(String str) {
        Y(str, null);
    }

    public void Y(String str, Runnable runnable) {
        Q(str, runnable);
    }

    public void Z(byte[] bArr) {
        a0(bArr, null);
    }

    public void a0(byte[] bArr, Runnable runnable) {
        R(bArr, runnable);
    }

    public c(t tVar) {
        this.f58977t = new LinkedList();
        this.B = new k();
        String strSubstring = tVar.f59056p;
        if (strSubstring != null) {
            if (strSubstring.split(":").length > 2) {
                int iIndexOf = strSubstring.indexOf(91);
                strSubstring = iIndexOf != -1 ? strSubstring.substring(iIndexOf + 1) : strSubstring;
                int iLastIndexOf = strSubstring.lastIndexOf(93);
                if (iLastIndexOf != -1) {
                    strSubstring = strSubstring.substring(0, iLastIndexOf);
                }
            }
            tVar.f59077a = strSubstring;
        }
        boolean z6 = tVar.f59080d;
        this.f58959b = z6;
        if (tVar.f59082f == -1) {
            tVar.f59082f = z6 ? GrpcUtil.DEFAULT_PORT_SSL : 80;
        }
        String str = tVar.f59077a;
        this.f58970m = str == null ? "localhost" : str;
        this.f58964g = tVar.f59082f;
        String str2 = tVar.f59057q;
        this.f58976s = str2 != null ? t0.a.a(str2) : new HashMap();
        this.f58960c = tVar.f59054n;
        StringBuilder sb = new StringBuilder();
        String str3 = tVar.f59078b;
        sb.append((str3 == null ? "/engine.io" : str3).replaceAll("/$", ""));
        sb.append("/");
        this.f58971n = sb.toString();
        String str4 = tVar.f59079c;
        this.f58972o = str4 == null ? bc.aO : str4;
        this.f58961d = tVar.f59081e;
        String[] strArr = tVar.f59053m;
        this.f58973p = new ArrayList(Arrays.asList(strArr == null ? new String[]{"polling", "websocket"} : strArr));
        Map map = tVar.f59058r;
        this.f58974q = map == null ? new HashMap() : map;
        int i7 = tVar.f59083g;
        this.f58965h = i7 == 0 ? 843 : i7;
        this.f58963f = tVar.f59055o;
        Call.Factory factory = tVar.f59087k;
        factory = factory == null ? F : factory;
        this.f58981x = factory;
        WebSocket.Factory factory2 = tVar.f59086j;
        this.f58980w = factory2 == null ? E : factory2;
        if (factory == null) {
            if (G == null) {
                G = new OkHttpClient();
            }
            this.f58981x = G;
        }
        if (this.f58980w == null) {
            if (G == null) {
                G = new OkHttpClient();
            }
            this.f58980w = G;
        }
        this.f58982y = tVar.f59088l;
    }
}
