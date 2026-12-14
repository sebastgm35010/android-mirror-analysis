package org.chromium.net.impl;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.TrafficStats;
import android.os.Build;
import android.util.Log;
import com.google.api.client.http.HttpMethods;
import com.google.common.net.HttpHeaders;
import com.huawei.hms.framework.common.ContainerUtils;
import j$.time.Duration;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.apache.mina.proxy.handlers.http.HttpProxyConstants;

/* JADX INFO: loaded from: classes8.dex */
final class i extends UrlRequestBase {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f59355w = "i";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f59356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f59357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f59358c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f59363h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f59364i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private s f59365j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Executor f59366k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f59368m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ReadableByteChannel f59369n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private q f59370o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f59371p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private HttpURLConnection f59372q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private o f59373r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final org.chromium.net.impl.g f59374s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f59375t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final org.chromium.net.impl.c f59376u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f59377v;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f59359d = new TreeMap(String.CASE_INSENSITIVE_ORDER);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f59360e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicInteger f59361f = new AtomicInteger(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f59362g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile int f59367l = -1;

    class a implements Executor {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Executor f59378b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ int f59379f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ boolean f59380g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        final /* synthetic */ int f59381h0;

        /* JADX INFO: renamed from: org.chromium.net.impl.i$a$a, reason: collision with other inner class name */
        class RunnableC0321a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Runnable f59383b;

            RunnableC0321a(Runnable runnable) {
                this.f59383b = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                int threadStatsTag = TrafficStats.getThreadStatsTag();
                TrafficStats.setThreadStatsTag(a.this.f59379f0);
                a aVar = a.this;
                if (aVar.f59380g0) {
                    e6.n.b(aVar.f59381h0);
                }
                try {
                    this.f59383b.run();
                } finally {
                    if (a.this.f59380g0) {
                        e6.n.a();
                    }
                    TrafficStats.setThreadStatsTag(threadStatsTag);
                }
            }
        }

        a(Executor executor, int i7, boolean z6, int i8) {
            this.f59378b = executor;
            this.f59379f0 = i7;
            this.f59380g0 = z6;
            this.f59381h0 = i8;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f59378b.execute(new RunnableC0321a(runnable));
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ org.chromium.net.impl.j f59385b;

        b(org.chromium.net.impl.j jVar) {
            this.f59385b = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f59385b.run();
            } catch (Throwable th) {
                i.this.e0(th);
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f59387b;

        class a implements org.chromium.net.impl.j {
            a() {
            }

            @Override // org.chromium.net.impl.j
            public void run() throws IOException {
                int i7 = i.this.f59369n == null ? -1 : i.this.f59369n.read(c.this.f59387b);
                c cVar = c.this;
                i.this.r0(i7, cVar.f59387b);
            }
        }

        c(ByteBuffer byteBuffer) {
            this.f59387b = byteBuffer;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.f59357b.execute(i.this.g0(new a()));
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (i.this.f59373r != null) {
                try {
                    i.this.f59373r.w();
                } catch (IOException e7) {
                    Log.e(i.f59355w, "Exception when closing OutputChannel", e7);
                }
            }
            if (i.this.f59372q != null) {
                i.this.f59372q.disconnect();
                i.this.f59372q = null;
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (i.this.f59369n != null) {
                try {
                    i.this.f59369n.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
                i.this.f59369n = null;
            }
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.f59360e.add(i.this.f59368m);
            i.this.m0();
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i iVar = i.this;
            iVar.f59368m = iVar.f59371p;
            i.this.f59371p = null;
            i.this.m0();
        }
    }

    class h implements org.chromium.net.impl.j {
        h() {
        }

        @Override // org.chromium.net.impl.j
        public void run() throws IOException {
            List list;
            if (i.this.f59372q == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            String headerField = "http/1.1";
            int i7 = 0;
            while (true) {
                String headerFieldKey = i.this.f59372q.getHeaderFieldKey(i7);
                if (headerFieldKey == null) {
                    break;
                }
                if ("X-Android-Selected-Transport".equalsIgnoreCase(headerFieldKey)) {
                    headerField = i.this.f59372q.getHeaderField(i7);
                }
                if (!headerFieldKey.startsWith("X-Android")) {
                    arrayList.add(new AbstractMap.SimpleEntry(headerFieldKey, i.this.f59372q.getHeaderField(i7)));
                }
                i7++;
            }
            int responseCode = i.this.f59372q.getResponseCode();
            i.this.f59370o = new q(new ArrayList(i.this.f59360e), responseCode, i.this.f59372q.getResponseMessage(), Collections.unmodifiableList(arrayList), false, headerField, "", 0L);
            if (responseCode >= 300 && responseCode < 400 && (list = (List) i.this.f59370o.a().get(EasyDriveProp.LOC)) != null) {
                i.this.n0((String) list.get(0));
                return;
            }
            i.this.j0();
            if (responseCode < 400) {
                i iVar = i.this;
                iVar.f59369n = org.chromium.net.impl.f.a(iVar.f59372q.getInputStream());
                i.this.f59356a.i(i.this.f59370o);
            } else {
                InputStream errorStream = i.this.f59372q.getErrorStream();
                i.this.f59369n = errorStream == null ? null : org.chromium.net.impl.f.a(errorStream);
                i.this.f59356a.i(i.this.f59370o);
            }
        }
    }

    /* JADX INFO: renamed from: org.chromium.net.impl.i$i, reason: collision with other inner class name */
    class C0322i implements org.chromium.net.impl.j {
        C0322i() {
        }

        @Override // org.chromium.net.impl.j
        public void run() throws IOException {
            i.this.f59365j.close();
        }
    }

    class j implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f59396b;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                i.this.f59356a.h(i.this.f59370o, i.this.f59371p);
            }
        }

        j(String str) {
            this.f59396b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            i iVar = i.this;
            iVar.f59371p = URI.create(iVar.f59368m).resolve(this.f59396b).toString();
            i.this.f59360e.add(i.this.f59371p);
            i.this.t0(2, 3, new a());
        }
    }

    class k implements org.chromium.net.impl.j {
        k() {
        }

        @Override // org.chromium.net.impl.j
        public void run() throws IOException {
            if (i.this.f59361f.get() == 8) {
                return;
            }
            URL url = new URL(i.this.f59368m);
            if (i.this.f59372q != null) {
                i.this.f59372q.disconnect();
                i.this.f59372q = null;
            }
            if (i.this.f59377v != -1) {
                i iVar = i.this;
                Network networkO0 = iVar.o0(iVar.f59377v);
                if (networkO0 == null) {
                    throw new org.chromium.net.impl.m("Network bound to request not found", 9, -4);
                }
                i.this.f59372q = (HttpURLConnection) networkO0.openConnection(url);
            } else {
                i.this.f59372q = (HttpURLConnection) url.openConnection();
            }
            i.this.f59372q.setInstanceFollowRedirects(false);
            if (!i.this.f59359d.containsKey(HttpHeaders.USER_AGENT)) {
                i.this.f59359d.put(HttpHeaders.USER_AGENT, i.this.f59358c);
            }
            for (Map.Entry entry : i.this.f59359d.entrySet()) {
                i.this.f59372q.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            if (i.this.f59364i == null) {
                i.this.f59364i = "GET";
            }
            i.this.f59372q.setRequestMethod(i.this.f59364i);
            if (i.this.f59365j != null) {
                i iVar2 = i.this;
                iVar2.f59373r = iVar2.new o(iVar2.f59366k, i.this.f59357b, i.this.f59372q, i.this.f59365j);
                i.this.f59373r.u(i.this.f59360e.size() == 1);
            } else {
                i.this.f59367l = 10;
                i.this.f59372q.connect();
                i.this.l0();
            }
        }
    }

    class l implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ org.chromium.net.impl.j f59400b;

        l(org.chromium.net.impl.j jVar) {
            this.f59400b = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f59400b.run();
            } catch (Throwable th) {
                i.this.c0(th);
            }
        }
    }

    class m implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ org.chromium.net.impl.j f59402b;

        m(org.chromium.net.impl.j jVar) {
            this.f59402b = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f59402b.run();
            } catch (Throwable th) {
                i.this.f0(th);
            }
        }
    }

    private final class n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final t f59404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f59405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Executor f59406c;

        class a implements org.chromium.net.impl.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e6.r f59408a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f59409b;

            a(e6.r rVar, String str) {
                this.f59408a = rVar;
                this.f59409b = str;
            }

            @Override // org.chromium.net.impl.j
            public void run() {
                n nVar = n.this;
                nVar.f59404a.onRedirectReceived(i.this, this.f59408a, this.f59409b);
            }
        }

        class b implements org.chromium.net.impl.j {
            b() {
            }

            @Override // org.chromium.net.impl.j
            public void run() {
                if (i.this.f59361f.compareAndSet(1, 4)) {
                    n nVar = n.this;
                    t tVar = nVar.f59404a;
                    i iVar = i.this;
                    tVar.onResponseStarted(iVar, iVar.f59370o);
                }
            }
        }

        class c implements org.chromium.net.impl.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e6.r f59412a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ByteBuffer f59413b;

            c(e6.r rVar, ByteBuffer byteBuffer) {
                this.f59412a = rVar;
                this.f59413b = byteBuffer;
            }

            @Override // org.chromium.net.impl.j
            public void run() {
                if (i.this.f59361f.compareAndSet(5, 4)) {
                    n nVar = n.this;
                    nVar.f59404a.onReadCompleted(i.this, this.f59412a, this.f59413b);
                }
            }
        }

        class d implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ e6.r f59415b;

            d(e6.r rVar) {
                this.f59415b = rVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    n nVar = n.this;
                    nVar.f59404a.onCanceled(i.this, this.f59415b);
                    n.this.d();
                } catch (Exception e7) {
                    Log.e(i.f59355w, "Exception in onCanceled method", e7);
                }
                i.this.f59374s.j();
            }
        }

        class e implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ e6.r f59417b;

            e(e6.r rVar) {
                this.f59417b = rVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    n nVar = n.this;
                    nVar.f59404a.onSucceeded(i.this, this.f59417b);
                    n.this.d();
                } catch (Exception e7) {
                    Log.e(i.f59355w, "Exception in onSucceeded method", e7);
                }
                i.this.f59374s.j();
            }
        }

        class f implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ e6.r f59419b;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ e6.c f59420f0;

            f(e6.r rVar, e6.c cVar) {
                this.f59419b = rVar;
                this.f59420f0 = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    n nVar = n.this;
                    nVar.f59404a.onFailed(i.this, this.f59419b, this.f59420f0);
                    n.this.d();
                } catch (Exception e7) {
                    Log.e(i.f59355w, "Exception in onFailed method", e7);
                }
                i.this.f59374s.j();
            }
        }

        n(e6.q.b bVar, Executor executor) {
            this.f59404a = new t(bVar);
            if (i.this.f59363h) {
                this.f59405b = executor;
                this.f59406c = null;
            } else {
                this.f59405b = new org.chromium.net.impl.l(executor);
                this.f59406c = executor;
            }
        }

        private org.chromium.net.impl.c.C0319c b() {
            Map mapEmptyMap;
            boolean zJ;
            int i7;
            String str;
            long jH0;
            long j7;
            long jI0;
            long jQ0;
            if (i.this.f59370o != null) {
                mapEmptyMap = i.this.f59370o.a();
                String strE = i.this.f59370o.e();
                int iB = i.this.f59370o.b();
                zJ = i.this.f59370o.j();
                str = strE;
                i7 = iB;
            } else {
                mapEmptyMap = Collections.emptyMap();
                zJ = false;
                i7 = 0;
                str = "";
            }
            if (zJ) {
                jH0 = 0;
                j7 = 0;
            } else {
                jH0 = i.h0(i.this.f59359d);
                j7 = -1;
            }
            if (zJ) {
                jQ0 = 0;
                jI0 = 0;
            } else {
                jI0 = i.i0(mapEmptyMap);
                jQ0 = mapEmptyMap.containsKey(HttpHeaders.CONTENT_LENGTH) ? i.q0((String) ((List) mapEmptyMap.get(HttpHeaders.CONTENT_LENGTH)).get(0)) : -1L;
            }
            return new org.chromium.net.impl.c.C0319c(jH0, j7, jI0, jQ0, i7, Duration.ofSeconds(0L), Duration.ofSeconds(0L), str, false, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d() {
            if (Build.VERSION.SDK_INT >= 26) {
                try {
                    i.this.f59376u.b(i.this.f59375t, b());
                } catch (RuntimeException e7) {
                    Log.e(i.f59355w, "Error while trying to log CronetTrafficInfo: ", e7);
                }
            }
        }

        void c(org.chromium.net.impl.j jVar) {
            try {
                this.f59405b.execute(i.this.v0(jVar));
            } catch (RejectedExecutionException e7) {
                i.this.d0(new org.chromium.net.impl.b("Exception posting task to executor", e7));
            }
        }

        void e(e6.r rVar) {
            i.this.b0();
            this.f59405b.execute(new d(rVar));
        }

        void f(e6.r rVar, e6.c cVar) {
            i.this.b0();
            f fVar = new f(rVar, cVar);
            try {
                this.f59405b.execute(fVar);
            } catch (e6.i unused) {
                Executor executor = this.f59406c;
                if (executor != null) {
                    executor.execute(fVar);
                }
            }
        }

        void g(e6.r rVar, ByteBuffer byteBuffer) {
            c(new c(rVar, byteBuffer));
        }

        void h(e6.r rVar, String str) {
            c(new a(rVar, str));
        }

        void i(e6.r rVar) {
            c(new b());
        }

        void j(e6.r rVar) {
            this.f59405b.execute(new e(rVar));
        }
    }

    private final class o extends JavaUploadDataSinkBase {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final HttpURLConnection f59422h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final AtomicBoolean f59423i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private WritableByteChannel f59424j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private OutputStream f59425k;

        o(Executor executor, Executor executor2, HttpURLConnection httpURLConnection, s sVar) {
            super(executor, executor2, sVar);
            this.f59423i = new AtomicBoolean(false);
            this.f59422h = httpURLConnection;
        }

        @Override // org.chromium.net.impl.JavaUploadDataSinkBase
        protected void n() throws IOException {
            w();
            i.this.l0();
        }

        @Override // org.chromium.net.impl.JavaUploadDataSinkBase
        protected Runnable o(org.chromium.net.impl.j jVar) {
            return i.this.g0(jVar);
        }

        @Override // org.chromium.net.impl.JavaUploadDataSinkBase
        protected Runnable p(org.chromium.net.impl.j jVar) {
            return i.this.u0(jVar);
        }

        @Override // org.chromium.net.impl.JavaUploadDataSinkBase
        protected void q() throws IOException {
            if (this.f59424j == null) {
                i.this.f59367l = 10;
                this.f59422h.setDoOutput(true);
                this.f59422h.connect();
                i.this.f59367l = 12;
                OutputStream outputStream = this.f59422h.getOutputStream();
                this.f59425k = outputStream;
                this.f59424j = Channels.newChannel(outputStream);
            }
        }

        @Override // org.chromium.net.impl.JavaUploadDataSinkBase
        protected void r(long j7) {
            if (j7 > 0) {
                this.f59422h.setFixedLengthStreamingMode(j7);
            } else {
                this.f59422h.setChunkedStreamingMode(8192);
            }
        }

        @Override // org.chromium.net.impl.JavaUploadDataSinkBase
        protected int s(ByteBuffer byteBuffer) throws IOException {
            int iWrite = 0;
            while (byteBuffer.hasRemaining()) {
                iWrite += this.f59424j.write(byteBuffer);
            }
            this.f59425k.flush();
            return iWrite;
        }

        @Override // org.chromium.net.impl.JavaUploadDataSinkBase
        protected void t(Throwable th) {
            i.this.e0(th);
        }

        void w() throws IOException {
            if (this.f59424j == null || !this.f59423i.compareAndSet(false, true)) {
                return;
            }
            this.f59424j.close();
        }
    }

    private static final class p implements Executor {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f59427b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final Runnable f59428f0 = new a();

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final ArrayDeque f59429g0 = new ArrayDeque();

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private boolean f59430h0;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (p.this.f59429g0) {
                    try {
                        if (p.this.f59430h0) {
                            return;
                        }
                        Runnable runnable = (Runnable) p.this.f59429g0.pollFirst();
                        p.this.f59430h0 = runnable != null;
                        while (runnable != null) {
                            try {
                                runnable.run();
                                synchronized (p.this.f59429g0) {
                                    runnable = (Runnable) p.this.f59429g0.pollFirst();
                                    p.this.f59430h0 = runnable != null;
                                }
                            } catch (Throwable th) {
                                synchronized (p.this.f59429g0) {
                                    p.this.f59430h0 = false;
                                    try {
                                        p.this.f59427b.execute(p.this.f59428f0);
                                    } catch (RejectedExecutionException unused) {
                                    }
                                    throw th;
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        p(Executor executor) {
            this.f59427b = executor;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            synchronized (this.f59429g0) {
                this.f59429g0.addLast(runnable);
                try {
                    this.f59427b.execute(this.f59428f0);
                } catch (RejectedExecutionException unused) {
                    this.f59429g0.removeLast();
                }
            }
        }
    }

    i(org.chromium.net.impl.g gVar, e6.q.b bVar, Executor executor, Executor executor2, String str, String str2, boolean z6, boolean z7, int i7, boolean z8, int i8, long j7) {
        Objects.requireNonNull(str, "URL is required");
        Objects.requireNonNull(bVar, "Listener is required");
        Objects.requireNonNull(executor, "Executor is required");
        Objects.requireNonNull(executor2, "userExecutor is required");
        this.f59363h = z6;
        this.f59356a = new n(bVar, executor2);
        this.f59357b = new p(new a(executor, z7 ? i7 : TrafficStats.getThreadStatsTag(), z8, i8));
        this.f59374s = gVar;
        this.f59375t = gVar.l();
        this.f59376u = gVar.m();
        this.f59368m = str;
        this.f59358c = str2;
        this.f59377v = j7;
    }

    private void a0() {
        int i7 = this.f59361f.get();
        if (i7 == 0) {
            return;
        }
        throw new IllegalStateException("Request is already started. State is: " + i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0() {
        this.f59357b.execute(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(Throwable th) {
        d0(new org.chromium.net.impl.b("System error", th));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(e6.c cVar) {
        if (s0(6)) {
            k0();
            j0();
            this.f59356a.f(this.f59370o, cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0(Throwable th) {
        d0(new org.chromium.net.impl.a("Exception received from UploadDataProvider", th));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(Throwable th) {
        d0(new org.chromium.net.impl.a("Exception received from UrlRequest.Callback", th));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Runnable g0(org.chromium.net.impl.j jVar) {
        return new l(jVar);
    }

    static long h0(Map map) {
        long length = 0;
        if (map == null) {
            return 0L;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                length += (long) str.length();
            }
            String str2 = (String) entry.getValue();
            if (str2 != null) {
                length += (long) str2.length();
            }
        }
        return length;
    }

    static long i0(Map map) {
        long length = 0;
        if (map == null) {
            return 0L;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                length += (long) str.length();
            }
            if (entry.getValue() != null) {
                for (String str2 : (List) entry.getValue()) {
                    if (str2 != null) {
                        length += (long) str2.length();
                    }
                }
            }
        }
        return length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0() {
        if (this.f59365j == null || !this.f59362g.compareAndSet(false, true)) {
            return;
        }
        try {
            this.f59366k.execute(u0(new C0322i()));
        } catch (RejectedExecutionException e7) {
            Log.e(f59355w, "Exception when closing uploadDataProvider", e7);
        }
    }

    private void k0() {
        this.f59357b.execute(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0() {
        this.f59367l = 13;
        this.f59357b.execute(g0(new h()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0() {
        this.f59357b.execute(g0(new k()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0(String str) {
        t0(1, 2, new j(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Network o0(long j7) {
        for (Network network : ((ConnectivityManager) this.f59374s.k().getSystemService("connectivity")).getAllNetworks()) {
            if (network.getNetworkHandle() == j7) {
                return network;
            }
        }
        return null;
    }

    private boolean p0(String str) {
        for (int i7 = 0; i7 < str.length(); i7++) {
            char cCharAt = str.charAt(i7);
            if (cCharAt != ',' && cCharAt != '/' && cCharAt != '{' && cCharAt != '}') {
                switch (cCharAt) {
                    case '\'':
                    case '(':
                    case ')':
                        break;
                    default:
                        switch (cCharAt) {
                            case ':':
                            case ';':
                            case '<':
                            case '=':
                            case '>':
                            case '?':
                            case '@':
                                break;
                            default:
                                switch (cCharAt) {
                                    case '[':
                                    case '\\':
                                    case ']':
                                        break;
                                    default:
                                        if (!Character.isISOControl(cCharAt) && !Character.isWhitespace(cCharAt)) {
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long q0(String str) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r0(int i7, ByteBuffer byteBuffer) throws IOException {
        if (i7 != -1) {
            this.f59356a.g(this.f59370o, byteBuffer);
            return;
        }
        ReadableByteChannel readableByteChannel = this.f59369n;
        if (readableByteChannel != null) {
            readableByteChannel.close();
        }
        if (this.f59361f.compareAndSet(5, 7)) {
            k0();
            this.f59356a.j(this.f59370o);
        }
    }

    private boolean s0(int i7) {
        int i8;
        do {
            i8 = this.f59361f.get();
            if (i8 == 0) {
                throw new IllegalStateException("Can't enter error state before start");
            }
            if (i8 == 6 || i8 == 7 || i8 == 8) {
                return false;
            }
        } while (!this.f59361f.compareAndSet(i8, i7));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t0(int i7, int i8, Runnable runnable) {
        if (this.f59361f.compareAndSet(i7, i8)) {
            runnable.run();
            return;
        }
        int i9 = this.f59361f.get();
        if (i9 == 8 || i9 == 6) {
            return;
        }
        throw new IllegalStateException("Invalid state transition - expected " + i7 + " but was " + i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Runnable u0(org.chromium.net.impl.j jVar) {
        return new b(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Runnable v0(org.chromium.net.impl.j jVar) {
        return new m(jVar);
    }

    @Override // e6.q
    public void a() {
        int andSet = this.f59361f.getAndSet(8);
        if (andSet == 1 || andSet == 2 || andSet == 3 || andSet == 4 || andSet == 5) {
            k0();
            j0();
            this.f59356a.e(this.f59370o);
        }
    }

    @Override // e6.q
    public void b() {
        t0(3, 1, new g());
    }

    @Override // e6.q
    public void c(ByteBuffer byteBuffer) {
        org.chromium.net.impl.o.a(byteBuffer);
        org.chromium.net.impl.o.b(byteBuffer);
        t0(4, 5, new c(byteBuffer));
    }

    @Override // e6.q
    public void d() {
        this.f59367l = 10;
        this.f59374s.o();
        t0(0, 1, new f());
    }

    @Override // org.chromium.net.impl.UrlRequestBase
    public void e(String str, String str2) {
        a0();
        if (p0(str) && !str2.contains(HttpProxyConstants.CRLF)) {
            if (this.f59359d.containsKey(str)) {
                this.f59359d.remove(str);
            }
            this.f59359d.put(str, str2);
        } else {
            throw new IllegalArgumentException("Invalid header " + str + ContainerUtils.KEY_VALUE_DELIMITER + str2);
        }
    }

    @Override // org.chromium.net.impl.UrlRequestBase
    public void f(String str) {
        a0();
        if (str == null) {
            throw new NullPointerException("Method is required.");
        }
        if (HttpMethods.OPTIONS.equalsIgnoreCase(str) || "GET".equalsIgnoreCase(str) || HttpMethods.HEAD.equalsIgnoreCase(str) || "POST".equalsIgnoreCase(str) || "PUT".equalsIgnoreCase(str) || HttpMethods.DELETE.equalsIgnoreCase(str) || HttpMethods.TRACE.equalsIgnoreCase(str) || "PATCH".equalsIgnoreCase(str)) {
            this.f59364i = str;
            return;
        }
        throw new IllegalArgumentException("Invalid http method " + str);
    }

    @Override // org.chromium.net.impl.UrlRequestBase
    public void g(e6.o oVar, Executor executor) {
        if (oVar == null) {
            throw new NullPointerException("Invalid UploadDataProvider.");
        }
        if (!this.f59359d.containsKey("Content-Type")) {
            throw new IllegalArgumentException("Requests with upload data must have a Content-Type.");
        }
        a0();
        if (this.f59364i == null) {
            this.f59364i = "POST";
        }
        this.f59365j = new s(oVar);
        if (this.f59363h) {
            this.f59366k = executor;
        } else {
            this.f59366k = new org.chromium.net.impl.l(executor);
        }
    }
}
