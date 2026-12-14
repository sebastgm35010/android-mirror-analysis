package com.google.android.libraries.navigation.internal.aaf;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class du implements com.google.android.libraries.navigation.internal.aae.g, gh {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aeg.d f6531c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final be f6536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final hw f6537i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private String f6538j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private String f6539k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private String f6540l;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Executor f6535g = com.google.android.libraries.navigation.internal.aad.ah.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f6532d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f6533e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f6534f = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f6529a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f6530b = new CopyOnWriteArrayList();

    public du(be beVar, com.google.android.libraries.navigation.internal.aeg.d dVar, hw hwVar) {
        this.f6536h = beVar;
        this.f6531c = dVar;
        this.f6537i = hwVar;
    }

    private final void h() {
        for (final eo eoVar : this.f6529a) {
            if (!j()) {
                if (this.f6533e && !this.f6534f && this.f6532d) {
                    com.google.android.libraries.navigation.internal.aeg.d dVar = this.f6531c;
                    String strD = d();
                    if (dVar.equals(com.google.android.libraries.navigation.internal.aeg.d.PREMIUM_MAP_LOAD) && eoVar.f6589e.equals(en.TIER_PREMIUM)) {
                        eoVar.f6589e = en.TIER_BASIC;
                        eoVar.c(2);
                        Runnable runnable = new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.ek
                            @Override // java.lang.Runnable
                            public final void run() {
                                eoVar.d();
                            }
                        };
                        eoVar.a();
                        eoVar.f6586b = eo.f6585a.schedule(runnable, 3L, TimeUnit.HOURS);
                        com.google.android.libraries.navigation.internal.aad.p.a(4, "Out of quota for the Map ID.", new Object[0]);
                    } else if (dVar.equals(com.google.android.libraries.navigation.internal.aeg.d.BASE_MAP_CREATE_DYNAMIC) && eoVar.f6589e.equals(en.TIER_BASIC)) {
                        eoVar.b(strD);
                    }
                } else {
                    eoVar.b(d());
                }
                String strC = c();
                if (strC != null) {
                    com.google.android.libraries.navigation.internal.aad.p.c(strC);
                }
            }
        }
    }

    private final void i() {
        Iterator it = this.f6530b.iterator();
        while (it.hasNext()) {
            g((ec) it.next());
        }
    }

    private final boolean j() {
        return (this.f6533e || this.f6534f || !this.f6532d) ? false : true;
    }

    @Override // com.google.android.libraries.navigation.internal.aae.g
    public final synchronized void a() {
        if (this.f6532d) {
            this.f6532d = false;
            if (com.google.android.libraries.navigation.internal.aeo.ab.c()) {
                h();
            } else {
                i();
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aae.g
    public final synchronized void b() {
        if (this.f6532d) {
            return;
        }
        this.f6532d = true;
        if (com.google.android.libraries.navigation.internal.aeo.ab.c()) {
            h();
        } else {
            i();
        }
    }

    @Nullable
    @VisibleForTesting
    protected final String c() {
        String str;
        if (this.f6532d && (str = this.f6540l) != null) {
            return str;
        }
        if (this.f6533e) {
            return "The number of requests has exceeded the usage limits for the Google Maps SDK.";
        }
        if (this.f6534f) {
            return "The Google Maps SDK has been disabled for this application. This might be because of an incorrectly configured project, or an invalid API key. See the Google API console: https://console.developers.google.com, and information about Obtaining an API key: https://developers.google.com/maps/documentation/android-sdk/signup.";
        }
        return null;
    }

    public final String d() {
        String str;
        if (this.f6532d && (str = this.f6539k) != null) {
            return str;
        }
        if (this.f6533e) {
            return this.f6536h.n(com.google.android.gms.maps.am.f3379o);
        }
        if (this.f6534f) {
            return this.f6536h.n(com.google.android.gms.maps.am.f3380p);
        }
        if (this.f6538j == null) {
            this.f6538j = this.f6536h.n(com.google.android.gms.maps.am.f3376l);
        }
        return this.f6538j;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.gh
    public final synchronized void e(boolean z6, boolean z7, @Nullable String str, @Nullable String str2) {
        try {
            this.f6533e = z6;
            this.f6534f = z7;
            this.f6539k = str;
            this.f6540l = str2;
            if (!com.google.android.libraries.navigation.internal.aeo.ab.c()) {
                i();
                return;
            }
            if (this.f6531c == com.google.android.libraries.navigation.internal.aeg.d.PREMIUM_MAP_LOAD) {
                if (z6) {
                    this.f6537i.c(com.google.android.libraries.navigation.internal.aav.b.PREMIUM_QUOTA_REQUEST_EXCEEDED);
                } else if (z7) {
                    this.f6537i.c(com.google.android.libraries.navigation.internal.aav.b.PREMIUM_QUOTA_REQUEST_BLOCKED);
                } else {
                    this.f6537i.c(com.google.android.libraries.navigation.internal.aav.b.PREMIUM_QUOTA_REQUEST_OK);
                }
            }
            h();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void f(eo eoVar) {
        this.f6529a.remove(eoVar);
    }

    public final void g(final ec ecVar) {
        if (j()) {
            Executor executor = this.f6535g;
            Objects.requireNonNull(ecVar);
            executor.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.ds
                @Override // java.lang.Runnable
                public final void run() {
                    ecVar.n();
                }
            });
        } else {
            this.f6535g.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.dt
                @Override // java.lang.Runnable
                public final void run() {
                    ecVar.m(this.f6527a.d());
                }
            });
            String strC = c();
            if (strC != null) {
                com.google.android.libraries.navigation.internal.aad.p.c(strC);
            }
        }
    }
}
