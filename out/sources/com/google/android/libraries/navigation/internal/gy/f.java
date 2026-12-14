package com.google.android.libraries.navigation.internal.gy;

import android.accounts.Account;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.by;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements com.google.android.libraries.navigation.internal.gt.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f25519a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private by f25521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile com.google.android.libraries.navigation.internal.ya.an f25522d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f25520b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Map f25523e = new HashMap();

    public f(com.google.android.libraries.navigation.internal.ir.e eVar, Account account) {
        this.f25519a = eVar;
        this.f25522d = com.google.android.libraries.navigation.internal.ya.an.h(account);
    }

    private final void e(String str) {
        by byVar;
        synchronized (this) {
            try {
                byVar = this.f25521c;
                if (byVar != null) {
                    this.f25521c = null;
                } else {
                    byVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (byVar != null) {
            byVar.d(new com.google.android.libraries.navigation.internal.gt.a("Authorization", str));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.gt.f
    public final synchronized bh a() {
        bh bhVarH;
        com.google.android.libraries.navigation.internal.gh.o oVar;
        com.google.android.libraries.navigation.internal.gt.b bVarC = c();
        if (bVarC != null) {
            return ax.g(bVarC);
        }
        if (this.f25522d.g() && (oVar = (com.google.android.libraries.navigation.internal.gh.o) this.f25523e.get(this.f25522d.c())) != null) {
            oVar.b();
        }
        synchronized (this) {
            try {
                if (this.f25521c == null) {
                    this.f25521c = new by();
                }
                bhVarH = ax.h(this.f25521c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bhVarH;
    }

    final synchronized Account b() {
        if (!this.f25522d.g()) {
            return null;
        }
        return (Account) this.f25522d.c();
    }

    public final com.google.android.libraries.navigation.internal.gt.b c() {
        com.google.android.libraries.navigation.internal.gh.o oVar;
        String strA;
        if (!this.f25520b.getAndSet(true)) {
            com.google.android.libraries.navigation.internal.ir.e eVar = this.f25519a;
            fv fvVar = new fv();
            com.google.android.libraries.navigation.internal.io.ap apVar = com.google.android.libraries.navigation.internal.io.ap.DANGEROUS_PUBLISHER_THREAD;
            fvVar.b(com.google.android.libraries.navigation.internal.o.a.class, new i(0, com.google.android.libraries.navigation.internal.o.a.class, this, apVar));
            fvVar.b(com.google.android.libraries.navigation.internal.gh.n.class, new i(1, com.google.android.libraries.navigation.internal.gh.n.class, this, apVar));
            eVar.c(this, fvVar.a());
        }
        synchronized (this) {
            try {
                if (!this.f25522d.g() || (oVar = (com.google.android.libraries.navigation.internal.gh.o) this.f25523e.get(this.f25522d.c())) == null || (strA = oVar.a()) == null) {
                    return null;
                }
                return new com.google.android.libraries.navigation.internal.gt.a("Authorization", strA);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void d() {
        com.google.android.libraries.navigation.internal.gh.o oVar;
        String strA;
        if (!this.f25522d.g() || (oVar = (com.google.android.libraries.navigation.internal.gh.o) this.f25523e.get(this.f25522d.c())) == null || (strA = oVar.a()) == null) {
            return;
        }
        e(strA);
    }
}
