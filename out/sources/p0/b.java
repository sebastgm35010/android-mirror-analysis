package p0;

import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes7.dex */
public class b extends p0.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Logger f59772r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static boolean f59773s;

    class a implements n0.a.InterfaceC0268a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f59774a;

        /* JADX INFO: renamed from: p0.b$a$a, reason: collision with other inner class name */
        class RunnableC0328a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object[] f59776b;

            RunnableC0328a(Object[] objArr) {
                this.f59776b = objArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f59774a.a("responseHeaders", this.f59776b[0]);
            }
        }

        a(b bVar) {
            this.f59774a = bVar;
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            v0.a.i(new RunnableC0328a(objArr));
        }
    }

    /* JADX INFO: renamed from: p0.b$b, reason: collision with other inner class name */
    class C0329b implements n0.a.InterfaceC0268a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f59778a;

        C0329b(b bVar) {
            this.f59778a = bVar;
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            this.f59778a.a("requestHeaders", objArr[0]);
        }
    }

    class c implements n0.a.InterfaceC0268a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f59780a;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f59780a.run();
            }
        }

        c(Runnable runnable) {
            this.f59780a = runnable;
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            v0.a.i(new a());
        }
    }

    class d implements n0.a.InterfaceC0268a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f59783a;

        class a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object[] f59785b;

            a(Object[] objArr) {
                this.f59785b = objArr;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x000f  */
            @Override // java.lang.Runnable
            public void run() {
                Exception exc;
                Object[] objArr = this.f59785b;
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof Exception) {
                        exc = (Exception) obj;
                    } else {
                        exc = null;
                    }
                } else {
                    exc = null;
                }
                d.this.f59783a.n("xhr post error", exc);
            }
        }

        d(b bVar) {
            this.f59783a = bVar;
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            v0.a.i(new a(objArr));
        }
    }

    class e implements n0.a.InterfaceC0268a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f59787a;

        class a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object[] f59789b;

            a(Object[] objArr) {
                this.f59789b = objArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                Object[] objArr = this.f59789b;
                e.this.f59787a.l((String) (objArr.length > 0 ? objArr[0] : null));
            }
        }

        e(b bVar) {
            this.f59787a = bVar;
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            v0.a.i(new a(objArr));
        }
    }

    class f implements n0.a.InterfaceC0268a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f59791a;

        class a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object[] f59793b;

            a(Object[] objArr) {
                this.f59793b = objArr;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x000f  */
            @Override // java.lang.Runnable
            public void run() {
                Exception exc;
                Object[] objArr = this.f59793b;
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof Exception) {
                        exc = (Exception) obj;
                    } else {
                        exc = null;
                    }
                } else {
                    exc = null;
                }
                f.this.f59791a.n("xhr poll error", exc);
            }
        }

        f(b bVar) {
            this.f59791a = bVar;
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            v0.a.i(new a(objArr));
        }
    }

    public static class g extends n0.a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final MediaType f59795i = MediaType.parse("text/plain;charset=UTF-8");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f59796b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f59797c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f59798d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Call.Factory f59799e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Map f59800f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Response f59801g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Call f59802h;

        class a implements Callback {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g f59803b;

            a(g gVar) {
                this.f59803b = gVar;
            }

            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                this.f59803b.n(iOException);
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) {
                this.f59803b.f59801g = response;
                this.f59803b.q(response.headers().toMultimap());
                try {
                    if (response.isSuccessful()) {
                        this.f59803b.o();
                    } else {
                        this.f59803b.n(new IOException(Integer.toString(response.code())));
                    }
                } finally {
                    response.close();
                }
            }
        }

        /* JADX INFO: renamed from: p0.b$g$b, reason: collision with other inner class name */
        public static class C0330b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public String f59805a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public String f59806b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public String f59807c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public Call.Factory f59808d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public Map f59809e;
        }

        public g(C0330b c0330b) {
            String str = c0330b.f59806b;
            this.f59796b = str == null ? "GET" : str;
            this.f59797c = c0330b.f59805a;
            this.f59798d = c0330b.f59807c;
            Call.Factory factory = c0330b.f59808d;
            this.f59799e = factory == null ? new OkHttpClient() : factory;
            this.f59800f = c0330b.f59809e;
        }

        private void m(String str) {
            a("data", str);
            r();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(Exception exc) {
            a("error", exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o() {
            try {
                m(this.f59801g.body().string());
            } catch (IOException e7) {
                n(e7);
            }
        }

        private void p(Map map) {
            a("requestHeaders", map);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q(Map map) {
            a("responseHeaders", map);
        }

        private void r() {
            a("success", new Object[0]);
        }

        public void l() {
            if (b.f59773s) {
                b.f59772r.fine(String.format("xhr open %s: %s", this.f59796b, this.f59797c));
            }
            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            Map map = this.f59800f;
            if (map != null) {
                treeMap.putAll(map);
            }
            if ("POST".equals(this.f59796b)) {
                treeMap.put("Content-type", new LinkedList(Collections.singletonList("text/plain;charset=UTF-8")));
            }
            treeMap.put(HttpHeaders.ACCEPT, new LinkedList(Collections.singletonList("*/*")));
            p(treeMap);
            if (b.f59773s) {
                b.f59772r.fine(String.format("sending xhr with url %s | data %s", this.f59797c, this.f59798d));
            }
            Request.Builder builder = new Request.Builder();
            for (Map.Entry entry : treeMap.entrySet()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    builder.addHeader((String) entry.getKey(), (String) it.next());
                }
            }
            String str = this.f59798d;
            Call callNewCall = this.f59799e.newCall(builder.url(HttpUrl.parse(this.f59797c)).method(this.f59796b, str != null ? RequestBody.create(f59795i, str) : null).build());
            this.f59802h = callNewCall;
            callNewCall.enqueue(new a(this));
        }
    }

    static {
        Logger logger = Logger.getLogger(b.class.getName());
        f59772r = logger;
        f59773s = logger.isLoggable(Level.FINE);
    }

    public b(o0.d.C0316d c0316d) {
        super(c0316d);
    }

    @Override // p0.a
    protected void C() {
        f59772r.fine("xhr poll");
        g gVarL = L();
        gVarL.e("data", new e(this));
        gVarL.e("error", new f(this));
        gVarL.l();
    }

    @Override // p0.a
    protected void D(String str, Runnable runnable) {
        g.C0330b c0330b = new g.C0330b();
        c0330b.f59806b = "POST";
        c0330b.f59807c = str;
        c0330b.f59809e = this.f59072o;
        g gVarM = M(c0330b);
        gVarM.e("success", new c(runnable));
        gVarM.e("error", new d(this));
        gVarM.l();
    }

    protected g L() {
        return M(null);
    }

    protected g M(g.C0330b c0330b) {
        if (c0330b == null) {
            c0330b = new g.C0330b();
        }
        c0330b.f59805a = G();
        c0330b.f59808d = this.f59071n;
        c0330b.f59809e = this.f59072o;
        g gVar = new g(c0330b);
        gVar.e("requestHeaders", new C0329b(this)).e("responseHeaders", new a(this));
        return gVar;
    }
}
