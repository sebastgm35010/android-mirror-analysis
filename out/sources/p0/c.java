package p0;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.logging.Logger;
import o0.d;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.i;

/* JADX INFO: loaded from: classes7.dex */
public class c extends d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Logger f59810q = Logger.getLogger(p0.b.class.getName());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private WebSocket f59811p;

    class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f59823b;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c cVar = b.this.f59823b;
                cVar.f59059b = true;
                cVar.a("drain", new Object[0]);
            }
        }

        b(c cVar) {
            this.f59823b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            v0.a.k(new a());
        }
    }

    /* JADX INFO: renamed from: p0.c$c, reason: collision with other inner class name */
    class C0333c implements q0.c.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f59826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int[] f59827b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Runnable f59828c;

        C0333c(c cVar, int[] iArr, Runnable runnable) {
            this.f59826a = cVar;
            this.f59827b = iArr;
            this.f59828c = runnable;
        }

        @Override // q0.c.d
        public void call(Object obj) {
            try {
                if (obj instanceof String) {
                    this.f59826a.f59811p.send((String) obj);
                } else if (obj instanceof byte[]) {
                    this.f59826a.f59811p.send(i.I((byte[]) obj));
                }
            } catch (IllegalStateException unused) {
                c.f59810q.fine("websocket closed before we could write");
            }
            int[] iArr = this.f59827b;
            int i7 = iArr[0] - 1;
            iArr[0] = i7;
            if (i7 == 0) {
                this.f59828c.run();
            }
        }
    }

    public c(d.C0316d c0316d) {
        super(c0316d);
        this.f59060c = "websocket";
    }

    protected String A() {
        String str;
        String str2;
        Map map = this.f59061d;
        if (map == null) {
            map = new HashMap();
        }
        String str3 = this.f59062e ? "wss" : "ws";
        if (this.f59064g <= 0 || ((!"wss".equals(str3) || this.f59064g == 443) && (!"ws".equals(str3) || this.f59064g == 80))) {
            str = "";
        } else {
            str = ":" + this.f59064g;
        }
        if (this.f59063f) {
            map.put(this.f59067j, w0.a.b());
        }
        String strB = t0.a.b(map);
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
        WebSocket webSocket = this.f59811p;
        if (webSocket != null) {
            webSocket.close(1000, "");
            this.f59811p = null;
        }
    }

    @Override // o0.d
    protected void j() {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        Map map = this.f59072o;
        if (map != null) {
            treeMap.putAll(map);
        }
        a("requestHeaders", treeMap);
        WebSocket.Factory okHttpClient = this.f59070m;
        if (okHttpClient == null) {
            okHttpClient = new OkHttpClient();
        }
        Request.Builder builderUrl = new Request.Builder().url(A());
        for (Map.Entry entry : treeMap.entrySet()) {
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                builderUrl.addHeader((String) entry.getKey(), (String) it.next());
            }
        }
        this.f59811p = okHttpClient.newWebSocket(builderUrl.build(), new a(this));
    }

    @Override // o0.d
    protected void s(q0.b[] bVarArr) {
        this.f59059b = false;
        b bVar = new b(this);
        int[] iArr = {bVarArr.length};
        for (q0.b bVar2 : bVarArr) {
            d.e eVar = this.f59069l;
            if (eVar != d.e.OPENING && eVar != d.e.OPEN) {
                return;
            }
            q0.c.e(bVar2, new C0333c(this, iArr, bVar));
        }
    }

    class a extends WebSocketListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f59812a;

        /* JADX INFO: renamed from: p0.c$a$a, reason: collision with other inner class name */
        class RunnableC0331a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Map f59814b;

            RunnableC0331a(Map map) {
                this.f59814b = map;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f59812a.a("responseHeaders", this.f59814b);
                a.this.f59812a.o();
            }
        }

        class b implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f59816b;

            b(String str) {
                this.f59816b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f59812a.l(this.f59816b);
            }
        }

        /* JADX INFO: renamed from: p0.c$a$c, reason: collision with other inner class name */
        class RunnableC0332c implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i f59818b;

            RunnableC0332c(i iVar) {
                this.f59818b = iVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f59812a.m(this.f59818b.T());
            }
        }

        class d implements Runnable {
            d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f59812a.k();
            }
        }

        class e implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Throwable f59821b;

            e(Throwable th) {
                this.f59821b = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f59812a.n("websocket error", (Exception) this.f59821b);
            }
        }

        a(c cVar) {
            this.f59812a = cVar;
        }

        @Override // okhttp3.WebSocketListener
        public void onClosed(WebSocket webSocket, int i7, String str) {
            v0.a.i(new d());
        }

        @Override // okhttp3.WebSocketListener
        public void onFailure(WebSocket webSocket, Throwable th, Response response) {
            if (th instanceof Exception) {
                v0.a.i(new e(th));
            }
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, String str) {
            if (str == null) {
                return;
            }
            v0.a.i(new b(str));
        }

        @Override // okhttp3.WebSocketListener
        public void onOpen(WebSocket webSocket, Response response) {
            v0.a.i(new RunnableC0331a(response.headers().toMultimap()));
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, i iVar) {
            if (iVar == null) {
                return;
            }
            v0.a.i(new RunnableC0332c(iVar));
        }
    }
}
