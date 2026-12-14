package com.google.android.libraries.navigation.internal.aeu;

import android.support.v4.media.session.PlaybackStateCompat;
import io.grpc.internal.GrpcUtil;
import java.lang.reflect.Method;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class cu extends com.google.android.libraries.navigation.internal.aer.bf {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f18693e;
    public boolean A;
    List B;
    ep C;
    ep D;
    public final com.google.android.libraries.navigation.internal.aet.a E;
    public final cs F;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f18694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aer.cb f18695g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final List f18696h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f18697i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.aer.f f18698j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.aer.d f18699k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    String f18700l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.aer.y f18701m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.aer.o f18702n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    long f18703o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f18704p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f18705q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    long f18706r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    long f18707s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f18708t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.aer.ag f18709u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f18710v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f18711w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f18712x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f18713y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f18714z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f18689a = Logger.getLogger(cu.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final long f18690b = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final long f18691c = TimeUnit.SECONDS.toMillis(1);
    private static final ep I = new ep(av.f18551b);
    private static final com.google.android.libraries.navigation.internal.aer.y G = com.google.android.libraries.navigation.internal.aer.y.f18469b;
    private static final com.google.android.libraries.navigation.internal.aer.o H = com.google.android.libraries.navigation.internal.aer.o.f18451a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Pattern f18692d = Pattern.compile("[a-zA-Z][a-zA-Z0-9+.-]*:/.*");

    static {
        Method declaredMethod = null;
        try {
            Class cls = Boolean.TYPE;
            declaredMethod = com.google.android.libraries.navigation.internal.aes.a.class.getDeclaredMethod("getClientInterceptor", cls, cls, cls, cls);
        } catch (ClassNotFoundException e7) {
            f18689a.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "<clinit>", "Unable to apply census stats", (Throwable) e7);
        } catch (NoSuchMethodException e8) {
            f18689a.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "<clinit>", "Unable to apply census stats", (Throwable) e8);
        }
        f18693e = declaredMethod;
    }

    public cu(SocketAddress socketAddress, String str, com.google.android.libraries.navigation.internal.aet.a aVar) {
        ep epVar = I;
        this.C = epVar;
        this.D = epVar;
        this.f18694f = new ArrayList();
        this.f18695g = com.google.android.libraries.navigation.internal.aer.cb.b();
        this.f18696h = new ArrayList();
        this.f18700l = GrpcUtil.DEFAULT_LB_POLICY;
        this.f18701m = G;
        this.f18702n = H;
        this.f18703o = f18690b;
        this.f18704p = 5;
        this.f18705q = 5;
        this.f18706r = 16777216L;
        this.f18707s = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        this.f18708t = true;
        this.f18709u = com.google.android.libraries.navigation.internal.aer.ag.f18327a;
        this.f18710v = true;
        this.f18711w = true;
        this.f18712x = true;
        this.f18713y = true;
        this.f18714z = true;
        this.A = true;
        this.B = new ArrayList();
        this.f18697i = b(socketAddress);
        this.f18698j = null;
        this.f18699k = null;
        this.E = aVar;
        com.google.android.libraries.navigation.internal.aer.cb cbVar = new com.google.android.libraries.navigation.internal.aer.cb();
        cbVar.e(new cq(socketAddress, str));
        this.f18695g = cbVar;
        this.F = new cs();
        Iterator it = com.google.android.libraries.navigation.internal.aer.q.a().b().iterator();
        while (it.hasNext()) {
            ((com.google.android.libraries.navigation.internal.aer.p) it.next()).a();
        }
    }

    public static ct a(String str, com.google.android.libraries.navigation.internal.aer.cb cbVar, Collection collection) {
        URI uri;
        StringBuilder sb = new StringBuilder();
        try {
            uri = new URI(str);
        } catch (URISyntaxException e7) {
            sb.append(e7.getMessage());
            uri = null;
        }
        com.google.android.libraries.navigation.internal.aer.bz bzVarA = uri != null ? cbVar.a(uri.getScheme()) : null;
        if (bzVarA == null && !f18692d.matcher(str).matches()) {
            try {
                uri = new URI(cbVar.c(), "", "/" + str, null);
                bzVarA = cbVar.a(uri.getScheme());
            } catch (URISyntaxException e8) {
                throw new IllegalArgumentException(e8);
            }
        }
        if (bzVarA == null) {
            Object[] objArr = new Object[2];
            objArr[0] = str;
            objArr[1] = sb.length() > 0 ? com.google.android.libraries.navigation.internal.b.b.n(sb, " (", ")") : "";
            throw new IllegalArgumentException(String.format("Could not find a NameResolverProvider for %s%s", objArr));
        }
        if (collection == null || collection.containsAll(bzVarA.c())) {
            return new ct(uri, bzVarA);
        }
        throw new IllegalArgumentException(String.format("Address types of NameResolver '%s' for '%s' not supported by transport", uri.getScheme(), str));
    }

    static String b(SocketAddress socketAddress) {
        try {
            return new URI("directaddress", "", "/" + String.valueOf(socketAddress), null).toString();
        } catch (URISyntaxException e7) {
            throw new RuntimeException(e7);
        }
    }
}
