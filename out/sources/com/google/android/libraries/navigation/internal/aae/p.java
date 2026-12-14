package com.google.android.libraries.navigation.internal.aae;

import android.content.SharedPreferences;
import android.os.StrictMode;
import android.os.SystemClock;
import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.BuildConfig;
import com.google.android.libraries.navigation.internal.aaf.ba;
import com.google.android.libraries.navigation.internal.adh.ar;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.aef.aa;
import com.google.android.libraries.navigation.internal.aef.ad;
import com.google.android.libraries.navigation.internal.aef.af;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.yu.de;
import com.google.android.libraries.navigation.internal.ze.bc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements q, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f6152a = "p";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f6153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f6154g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f6155h;
    private boolean C;
    private int D;
    private final com.google.android.libraries.navigation.internal.vy.c E;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f6156b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @VisibleForTesting
    public final CopyOnWriteArrayList f6158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f6159e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Random f6160i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f6161j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f6162k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f6163l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final br f6164m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private final f f6165n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final com.google.android.libraries.navigation.internal.vf.b f6166o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.b.w f6167p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ThreadFactory f6168q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aad.a f6169r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ad f6170s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ArrayList f6171t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f6172u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f6173v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ArrayList f6174w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f6175x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f6176y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f6177z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f6157c = null;
    private long A = Long.MIN_VALUE;
    private volatile int B = 0;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f6153f = timeUnit.toMillis(15L);
        f6154g = timeUnit.toMillis(2L);
        f6155h = timeUnit.toMillis(30L);
    }

    @VisibleForTesting
    public p(String str, String str2, br brVar, ad adVar, SharedPreferences sharedPreferences, com.google.android.libraries.navigation.internal.b.w wVar, @Nullable f fVar, com.google.android.libraries.navigation.internal.aad.a aVar, Random random, ThreadFactory threadFactory, @Nullable com.google.android.libraries.navigation.internal.vf.b bVar, com.google.android.libraries.navigation.internal.vy.c cVar) {
        com.google.android.libraries.navigation.internal.aad.s.k(str, "serverAddress");
        this.f6161j = str;
        com.google.android.libraries.navigation.internal.aad.s.k(str2, "platformID");
        this.f6162k = str2;
        this.f6163l = BuildConfig.VERSION_NAME;
        com.google.android.libraries.navigation.internal.aad.s.k(brVar, "distributionChannelSupplier");
        this.f6164m = brVar;
        com.google.android.libraries.navigation.internal.aad.s.k(adVar, "ClientPropertiesRequestProto");
        this.f6170s = adVar;
        com.google.android.libraries.navigation.internal.aad.s.k(sharedPreferences, "SharedPreferences");
        this.f6159e = sharedPreferences;
        com.google.android.libraries.navigation.internal.aad.s.k(wVar, "RequestQueue");
        this.f6167p = wVar;
        this.f6165n = fVar;
        this.f6169r = aVar;
        this.f6160i = random;
        this.f6168q = threadFactory;
        this.f6166o = bVar;
        this.E = cVar;
        synchronized (this) {
            this.f6158d = new CopyOnWriteArrayList();
            this.f6171t = new ArrayList();
            this.f6174w = new ArrayList();
            this.f6175x = false;
            this.f6172u = false;
            this.f6173v = true;
            this.f6177z = 0L;
            this.f6176y = false;
            this.C = false;
            this.D = -1;
            this.f6156b = new m(this);
        }
    }

    private final synchronized void B() {
        this.A = Long.MIN_VALUE;
        this.f6176y = false;
        this.f6177z = 0L;
        this.D = -1;
    }

    private static void C(SharedPreferences sharedPreferences, String str, String str2) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(str, str2);
        StrictMode.ThreadPolicy threadPolicyB = com.google.android.libraries.navigation.internal.aad.w.f6123a.b();
        try {
            editorEdit.commit();
        } finally {
            com.google.android.libraries.navigation.internal.aad.w.f6123a.d(threadPolicyB);
        }
    }

    private static void D(de deVar) {
        if (com.google.android.libraries.navigation.internal.aad.p.f(f6152a, 3)) {
            Base64.encodeToString(deVar.m(), 2);
        }
    }

    public final synchronized void A(int i7) {
        boolean z6;
        com.google.android.libraries.navigation.internal.aad.p.f(f6152a, 6);
        synchronized (this) {
            try {
                this.D = i7;
                z6 = false;
                if (i7 == 4) {
                    long j7 = this.f6177z;
                    if (j7 == 0 || this.f6176y) {
                        B();
                        this.D = 4;
                        this.f6177z = 200L;
                    } else if (j7 < f6155h) {
                        this.f6177z = j7 + j7;
                    }
                } else if (this.f6176y) {
                    long j8 = this.f6177z;
                    long j9 = f6154g;
                    if (j8 >= j9) {
                        j9 = (j8 * 5) / 4;
                    }
                    this.f6177z = j9;
                    long j10 = f6155h;
                    if (j9 > j10) {
                        this.f6177z = j10;
                    }
                } else {
                    this.f6177z = 200L;
                    long j11 = this.A;
                    if (j11 == Long.MIN_VALUE) {
                        this.A = SystemClock.elapsedRealtime();
                    } else if (j11 + f6153f < SystemClock.elapsedRealtime()) {
                        z6 = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z6) {
            n(i7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aae.e
    public final void a(f fVar) {
        String strA = fVar.a();
        synchronized (this) {
            try {
                ad adVar = this.f6170s;
                bb bbVar = (bb) adVar.H(5);
                bbVar.z(adVar);
                aa aaVar = (aa) bbVar;
                if (strA != null) {
                    if (!aaVar.f15117b.G()) {
                        aaVar.x();
                    }
                    ad adVar2 = (ad) aaVar.f15117b;
                    ad adVar3 = ad.f16291a;
                    adVar2.f16293c |= 32;
                    adVar2.f16311u = strA;
                } else {
                    if (!aaVar.f15117b.G()) {
                        aaVar.x();
                    }
                    ad adVar4 = (ad) aaVar.f15117b;
                    ad adVar5 = ad.f16291a;
                    adVar4.f16293c &= -33;
                    adVar4.f16311u = ad.f16291a.f16311u;
                }
                this.f6170s = (ad) aaVar.v();
            } catch (Throwable th) {
                throw th;
            }
        }
        g();
    }

    public final synchronized long b() {
        try {
            Long l6 = this.f6157c;
            if (l6 != null) {
                return l6.longValue();
            }
            long j7 = this.f6159e.getLong("SessionID", 0L);
            if (j7 == 0) {
                com.google.android.libraries.navigation.internal.aad.p.f(f6152a, 4);
                j(new w(this));
            } else {
                com.google.android.libraries.navigation.internal.aad.p.f(f6152a, 4);
            }
            Long lValueOf = Long.valueOf(j7);
            this.f6157c = lValueOf;
            return lValueOf.longValue();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long c() {
        if (this.D != 4) {
            return this.f6177z;
        }
        return this.f6177z + 800 + (this.f6160i.nextLong() % this.f6177z);
    }

    public final synchronized ad d() {
        return this.f6170s;
    }

    @Nullable
    public final synchronized String e() {
        ad adVar = this.f6170s;
        if ((adVar.f16293c & 64) == 0) {
            return null;
        }
        return adVar.f16312v;
    }

    @Nullable
    public final synchronized String f() {
        ad adVar = this.f6170s;
        if ((adVar.f16292b & 1024) == 0) {
            return null;
        }
        return adVar.f16298h;
    }

    public final void g() {
        s sVar;
        if (w()) {
            synchronized (this) {
                sVar = null;
                if (!this.f6174w.isEmpty() && this.f6175x) {
                    ArrayList arrayList = this.f6174w;
                    this.f6174w = new ArrayList();
                    this.f6175x = false;
                    String strA = this.f6165n.a();
                    if (strA != null) {
                        synchronized (this) {
                            try {
                                ad adVar = this.f6170s;
                                if (!com.google.android.libraries.navigation.internal.aad.r.a((adVar.f16293c & 32) != 0 ? adVar.f16311u : null, strA)) {
                                    ad adVar2 = this.f6170s;
                                    bb bbVar = (bb) adVar2.H(5);
                                    bbVar.z(adVar2);
                                    aa aaVar = (aa) bbVar;
                                    if (!aaVar.f15117b.G()) {
                                        aaVar.x();
                                    }
                                    ad adVar3 = (ad) aaVar.f15117b;
                                    adVar3.f16293c |= 32;
                                    adVar3.f16311u = strA;
                                    this.f6170s = (ad) aaVar.v();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    sVar = new s(this, arrayList, com.google.android.libraries.navigation.internal.aad.e.f6097g, this.f6165n, this.f6167p, this.f6169r, this.f6161j, this.f6162k, this.f6163l, this.f6164m, this.f6168q);
                }
            }
            if (sVar != null) {
                sVar.f6184b.l();
                sVar.f6187e.newThread(sVar).start();
            }
        }
    }

    public final void h() {
        if (x()) {
            g();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aae.q
    public final synchronized void i(g gVar) {
        if (this.f6171t.contains(gVar)) {
            return;
        }
        this.f6171t.add(gVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aae.q
    public final void j(n nVar) {
        nVar.d();
        if (com.google.android.libraries.navigation.internal.aad.p.f(f6152a, 3)) {
            nVar.h();
        }
        synchronized (this) {
            try {
                if (nVar.e()) {
                    this.f6175x = true;
                }
                this.f6174w.add(nVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (nVar.e()) {
            g();
        }
    }

    public final synchronized void k() {
        this.B--;
    }

    public final synchronized void l() {
        this.B++;
    }

    @VisibleForTesting
    public final synchronized void m() {
        if (this.f6166o == null) {
            com.google.android.libraries.navigation.internal.aad.p.f(f6152a, 3);
            return;
        }
        com.google.android.libraries.navigation.internal.aad.p.f(f6152a, 3);
        String string = this.f6159e.getString("ServerVersionMetadata", null);
        if (string != null) {
            byte[] bArrDecode = Base64.decode(string, 0);
            try {
                bi biVarV = bi.v(de.f41241a, bArrDecode, 0, bArrDecode.length, ar.b());
                bi.I(biVarV);
                de deVar = (de) biVarV;
                this.f6166o.f37974a = deVar;
                D(deVar);
            } catch (cc e7) {
                if (com.google.android.libraries.navigation.internal.aad.p.f(f6152a, 3)) {
                    e7.getMessage();
                }
            }
        }
    }

    public final void n(int i7) {
        boolean z6;
        synchronized (this) {
            try {
                if (this.f6176y) {
                    z6 = false;
                } else {
                    com.google.android.libraries.navigation.internal.aad.p.f(f6152a, 6);
                    z6 = true;
                    this.f6176y = true;
                    this.A = Long.MIN_VALUE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z6) {
            for (ba baVar : this.f6158d) {
            }
        }
    }

    public final synchronized void o() {
        String string = null;
        String string2 = (this.f6170s.f16292b & 1) != 0 ? null : this.f6159e.getString("Cohort", null);
        String string3 = (this.f6170s.f16292b & 4) != 0 ? null : this.f6159e.getString("LegalCountry", null);
        if ((this.f6170s.f16292b & 4096) == 0) {
            if (com.google.android.libraries.navigation.internal.aeo.d.i()) {
                try {
                    string = (String) ((bc) this.E.a()).f42322b;
                } catch (InterruptedException | ExecutionException e7) {
                    if (com.google.android.libraries.navigation.internal.aad.p.f(f6152a, 6)) {
                        e7.getMessage();
                    }
                }
            } else {
                string = this.f6159e.getString("ZwiebackNid", null);
            }
        }
        if (string2 == null && string3 == null && string == null) {
            return;
        }
        ad adVar = this.f6170s;
        bb bbVar = (bb) adVar.H(5);
        bbVar.z(adVar);
        aa aaVar = (aa) bbVar;
        if (string2 != null) {
            if (!aaVar.f15117b.G()) {
                aaVar.x();
            }
            ad adVar2 = (ad) aaVar.f15117b;
            adVar2.f16292b |= 1;
            adVar2.f16295e = string2;
        }
        if (string3 != null) {
            if (!aaVar.f15117b.G()) {
                aaVar.x();
            }
            ad adVar3 = (ad) aaVar.f15117b;
            adVar3.f16292b |= 4;
            adVar3.f16296f = string3;
        }
        if (!aq.c(string)) {
            com.google.android.libraries.navigation.internal.aad.p.f(f6152a, 4);
            if (!aaVar.f15117b.G()) {
                aaVar.x();
            }
            ad adVar4 = (ad) aaVar.f15117b;
            string.getClass();
            adVar4.f16292b |= 4096;
            adVar4.f16300j = string;
        }
        this.f6170s = (ad) aaVar.v();
    }

    public final synchronized void p(af afVar) {
        try {
            com.google.android.libraries.navigation.internal.aad.s.k(afVar, "ClientPropertiesResponseProto");
            com.google.android.libraries.navigation.internal.vf.b bVar = this.f6166o;
            if (bVar == null || (afVar.f16319b & 128) == 0) {
                com.google.android.libraries.navigation.internal.aad.p.f(f6152a, 3);
            } else {
                de deVar = afVar.f16326i;
                if (deVar == null) {
                    deVar = de.f41241a;
                }
                bVar.b(deVar);
                com.google.android.libraries.navigation.internal.vf.b bVar2 = this.f6166o;
                if (bVar2 != null) {
                    C(this.f6159e, "ServerVersionMetadata", Base64.encodeToString(bVar2.f37975b.m(), 0));
                    D(this.f6166o.f37975b);
                }
                de deVar2 = afVar.f16326i;
                if (deVar2 == null) {
                    deVar2 = de.f41241a;
                }
                D(deVar2);
            }
            int i7 = afVar.f16319b;
            String str = (i7 & 1) != 0 ? afVar.f16320c : null;
            String str2 = (i7 & 2) != 0 ? afVar.f16321d : null;
            String str3 = (i7 & 8) != 0 ? afVar.f16322e : null;
            if (str == null && str2 == null && str3 == null) {
                return;
            }
            ad adVar = this.f6170s;
            bb bbVar = (bb) adVar.H(5);
            bbVar.z(adVar);
            aa aaVar = (aa) bbVar;
            if (str != null) {
                if (!aaVar.f15117b.G()) {
                    aaVar.x();
                }
                ad adVar2 = (ad) aaVar.f15117b;
                ad adVar3 = ad.f16291a;
                adVar2.f16292b |= 1;
                adVar2.f16295e = str;
                C(this.f6159e, "Cohort", str);
            }
            if (str2 != null) {
                if (!aaVar.f15117b.G()) {
                    aaVar.x();
                }
                ad adVar4 = (ad) aaVar.f15117b;
                ad adVar5 = ad.f16291a;
                adVar4.f16292b |= 4;
                adVar4.f16296f = str2;
                C(this.f6159e, "LegalCountry", str2);
            }
            if (str3 != null) {
                com.google.android.libraries.navigation.internal.aad.p.f(f6152a, 4);
                if (!aaVar.f15117b.G()) {
                    aaVar.x();
                }
                ad adVar6 = (ad) aaVar.f15117b;
                ad adVar7 = ad.f16291a;
                adVar6.f16292b |= 4096;
                adVar6.f16300j = str3;
                if (com.google.android.libraries.navigation.internal.aeo.d.i()) {
                    this.E.b(str3);
                } else {
                    C(this.f6159e, "ZwiebackNid", str3);
                }
            }
            this.f6170s = (ad) aaVar.v();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void q() {
        ArrayList arrayList = this.f6171t;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((g) arrayList.get(i7)).a();
        }
    }

    public final synchronized void r() {
        ArrayList arrayList = this.f6171t;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((g) arrayList.get(i7)).b();
        }
    }

    public final void s(n nVar) {
        Iterator it = this.f6158d.iterator();
        while (it.hasNext()) {
            ((ba) it.next()).b(nVar);
        }
    }

    public final synchronized void t() {
        this.C = true;
        B();
    }

    @Override // com.google.android.libraries.navigation.internal.aae.q
    public final void u() {
        synchronized (this) {
            this.f6172u = true;
        }
        h();
    }

    @Override // com.google.android.libraries.navigation.internal.aae.q
    public final synchronized void v() {
        this.f6172u = false;
    }

    public final synchronized boolean w() {
        boolean z6 = false;
        if (y() && this.B < 10) {
            if (this.C) {
                z6 = true;
            } else if (this.B == 0) {
                return true;
            }
        }
        return z6;
    }

    public final synchronized boolean x() {
        return this.f6175x;
    }

    public final synchronized boolean y() {
        return this.f6172u;
    }

    public final synchronized boolean z() {
        return this.f6173v;
    }
}
