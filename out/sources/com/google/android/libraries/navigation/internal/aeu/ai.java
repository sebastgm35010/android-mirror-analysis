package com.google.android.libraries.navigation.internal.aeu;

import com.mapbox.api.directions.v5.DirectionsCriteria;
import java.net.InetAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class ai extends com.google.android.libraries.navigation.internal.aer.by {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f18512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f18513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final boolean f18514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final boolean f18515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final boolean f18516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ah f18517f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f18518s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f18519t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f18520u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static String f18521v;
    private final boolean A;
    private com.google.android.libraries.navigation.internal.aer.bu B;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.aer.cd f18522g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f18525j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f18526k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f18527l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aer.cp f18528m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.bm f18529n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected boolean f18530o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aer.bx f18531p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f18532q;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f18534w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final en f18535x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f18536y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Executor f18537z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Random f18523h = new Random();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected volatile int f18533r = ad.f18506a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicReference f18524i = new AtomicReference();

    static {
        Logger logger = Logger.getLogger(ai.class.getName());
        f18512a = logger;
        f18513b = Collections.unmodifiableSet(new HashSet(Arrays.asList("clientLanguage", "percentage", "clientHostname", "serviceConfig")));
        String property = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi", "true");
        f18518s = property;
        String property2 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost", DirectionsCriteria.OVERVIEW_FALSE);
        f18519t = property2;
        String property3 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_service_config", DirectionsCriteria.OVERVIEW_FALSE);
        f18520u = property3;
        f18514c = Boolean.parseBoolean(property);
        f18515d = Boolean.parseBoolean(property2);
        f18516e = Boolean.parseBoolean(property3);
        ah ahVar = null;
        try {
            try {
                try {
                    ah ahVar2 = (ah) Class.forName("io.grpc.internal.JndiResourceResolverFactory", true, ai.class.getClassLoader()).asSubclass(ah.class).getConstructor(new Class[0]).newInstance(new Object[0]);
                    if (ahVar2.b() != null) {
                        logger.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "JndiResourceResolverFactory not available, skipping.", ahVar2.b());
                    } else {
                        ahVar = ahVar2;
                    }
                } catch (Exception e7) {
                    f18512a.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Can't construct JndiResourceResolverFactory, skipping.", (Throwable) e7);
                }
            } catch (Exception e8) {
                f18512a.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Can't find JndiResourceResolverFactory ctor, skipping.", (Throwable) e8);
            }
        } catch (ClassCastException e9) {
            f18512a.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Unable to cast JndiResourceResolverFactory, skipping.", (Throwable) e9);
        } catch (ClassNotFoundException e10) {
            f18512a.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Unable to find JndiResourceResolverFactory, skipping.", (Throwable) e10);
        }
        f18517f = ahVar;
    }

    protected ai(String str, com.google.android.libraries.navigation.internal.aer.br brVar, en enVar, com.google.android.libraries.navigation.internal.ya.bm bmVar, boolean z6) {
        com.google.android.libraries.navigation.internal.ya.ar.r(brVar, "args");
        this.f18535x = enVar;
        com.google.android.libraries.navigation.internal.ya.ar.r(str, "name");
        URI uriCreate = URI.create("//".concat(str));
        com.google.android.libraries.navigation.internal.ya.ar.f(uriCreate.getHost() != null, "Invalid DNS name: %s", str);
        String authority = uriCreate.getAuthority();
        com.google.android.libraries.navigation.internal.ya.ar.s(authority, "nameUri (%s) doesn't have an authority", uriCreate);
        this.f18534w = authority;
        this.f18525j = uriCreate.getHost();
        if (uriCreate.getPort() == -1) {
            this.f18526k = brVar.f18381a;
        } else {
            this.f18526k = uriCreate.getPort();
        }
        com.google.android.libraries.navigation.internal.aer.cd cdVar = brVar.f18382b;
        com.google.android.libraries.navigation.internal.ya.ar.r(cdVar, "proxyDetector");
        this.f18522g = cdVar;
        long nanos = 0;
        if (!z6) {
            String property = System.getProperty("networkaddress.cache.ttl");
            long j7 = 30;
            if (property != null) {
                try {
                    j7 = Long.parseLong(property);
                } catch (NumberFormatException unused) {
                    f18512a.logp(Level.WARNING, "io.grpc.internal.DnsNameResolver", "getNetworkAddressCacheTtlNanos", "Property({0}) valid is not valid number format({1}), fall back to default({2})", new Object[]{"networkaddress.cache.ttl", property, 30L});
                }
            }
            nanos = j7 > 0 ? TimeUnit.SECONDS.toNanos(j7) : j7;
        }
        this.f18527l = nanos;
        this.f18529n = bmVar;
        com.google.android.libraries.navigation.internal.aer.cp cpVar = brVar.f18383c;
        com.google.android.libraries.navigation.internal.ya.ar.r(cpVar, "syncContext");
        this.f18528m = cpVar;
        Executor executor = brVar.f18386f;
        this.f18537z = executor;
        this.A = executor == null;
        com.google.android.libraries.navigation.internal.aer.bx bxVar = brVar.f18384d;
        com.google.android.libraries.navigation.internal.ya.ar.r(bxVar, "serviceConfigParser");
        this.f18531p = bxVar;
    }

    public static String e() {
        if (f18521v == null) {
            try {
                f18521v = InetAddress.getLocalHost().getHostName();
            } catch (UnknownHostException e7) {
                throw new RuntimeException(e7);
            }
        }
        return f18521v;
    }

    private final void f() {
        if (this.f18532q || this.f18536y) {
            return;
        }
        if (this.f18530o) {
            long j7 = this.f18527l;
            if (j7 != 0 && (j7 <= 0 || this.f18529n.a(TimeUnit.NANOSECONDS) <= this.f18527l)) {
                return;
            }
        }
        this.f18532q = true;
        this.f18537z.execute(new af(this, this.B));
    }

    @Override // com.google.android.libraries.navigation.internal.aer.by
    public final String a() {
        return this.f18534w;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.by
    public final void b() {
        com.google.android.libraries.navigation.internal.ya.ar.l(this.B != null, "not started");
        f();
    }

    @Override // com.google.android.libraries.navigation.internal.aer.by
    public final void c() {
        if (this.f18536y) {
            return;
        }
        this.f18536y = true;
        Executor executor = this.f18537z;
        if (executor == null || !this.A) {
            return;
        }
        eo.d(this.f18535x, executor);
        this.f18537z = null;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.concurrent.Executor] */
    @Override // com.google.android.libraries.navigation.internal.aer.by
    public final void d(com.google.android.libraries.navigation.internal.aer.bu buVar) {
        com.google.android.libraries.navigation.internal.ya.ar.l(this.B == null, "already started");
        if (this.A) {
            this.f18537z = eo.a(this.f18535x);
        }
        this.B = buVar;
        f();
    }
}
