package org.chromium.net.impl;

import android.util.Log;
import android.util.Pair;
import com.google.common.net.HttpHeaders;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes8.dex */
public class p extends e6.g.a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f59438u = "p";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CronetEngineBase f59439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f59440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e6.q.b f59441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f59442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f59443e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f59445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f59446h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Collection f59448j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e6.o f59449k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Executor f59450l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f59451m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f59452n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f59453o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f59454p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f59455q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private e6.m.a f59456r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayList f59444f = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f59447i = 3;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f59457s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f59458t = 0;

    p(String str, e6.q.b bVar, Executor executor, CronetEngineBase cronetEngineBase) {
        if (str == null) {
            throw new NullPointerException("URL is required.");
        }
        if (bVar == null) {
            throw new NullPointerException("Callback is required.");
        }
        if (executor == null) {
            throw new NullPointerException("Executor is required.");
        }
        if (cronetEngineBase == null) {
            throw new NullPointerException("CronetEngine is required.");
        }
        this.f59440b = str;
        this.f59441c = bVar;
        this.f59442d = executor;
        this.f59439a = cronetEngineBase;
    }

    @Override // e6.q.a
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public e6.g.a d(String str) {
        if (str == null) {
            throw new NullPointerException("Method is required.");
        }
        this.f59443e = str;
        return this;
    }

    @Override // e6.q.a
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public p a(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Invalid header name.");
        }
        if (str2 == null) {
            throw new NullPointerException("Invalid header value.");
        }
        if (HttpHeaders.ACCEPT_ENCODING.equalsIgnoreCase(str)) {
            Log.w(f59438u, "It's not necessary to set Accept-Encoding on requests - cronet will do this automatically for you, and setting it yourself has no effect. See https://crbug.com/581399 for details.", new Exception());
            return this;
        }
        this.f59444f.add(Pair.create(str, str2));
        return this;
    }

    @Override // e6.g.a
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public p f(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Invalid metrics annotation.");
        }
        if (this.f59448j == null) {
            this.f59448j = new ArrayList();
        }
        this.f59448j.add(obj);
        return this;
    }

    @Override // e6.q.a
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public p b() {
        this.f59451m = true;
        return this;
    }

    @Override // e6.g.a
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public UrlRequestBase g() {
        UrlRequestBase urlRequestBaseG = this.f59439a.g(this.f59440b, this.f59441c, this.f59442d, this.f59447i, this.f59448j, this.f59445g, this.f59446h, this.f59451m, this.f59452n, this.f59453o, this.f59454p, this.f59455q, this.f59456r, this.f59458t, this.f59457s);
        String str = this.f59443e;
        if (str != null) {
            urlRequestBaseG.f(str);
        }
        for (Pair pair : this.f59444f) {
            urlRequestBaseG.e((String) pair.first, (String) pair.second);
        }
        e6.o oVar = this.f59449k;
        if (oVar != null) {
            urlRequestBaseG.g(oVar, this.f59450l);
        }
        return urlRequestBaseG;
    }

    @Override // e6.g.a
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public p i(e6.o oVar, Executor executor) {
        if (oVar == null) {
            throw new NullPointerException("Invalid UploadDataProvider.");
        }
        if (executor == null) {
            throw new NullPointerException("Invalid UploadDataProvider Executor.");
        }
        if (this.f59443e == null) {
            this.f59443e = "POST";
        }
        this.f59449k = oVar;
        this.f59450l = executor;
        return this;
    }
}
