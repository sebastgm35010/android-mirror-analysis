package com.google.android.libraries.navigation.internal.kz;

import android.accounts.Account;
import android.content.AttributionSource;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ku.d[] f28180s = new com.google.android.libraries.navigation.internal.ku.d[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    ai f28181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f28182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Handler f28183c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public as f28186f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @VisibleForTesting
    protected e f28187g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f28190j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public volatile String f28191k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public volatile com.google.android.libraries.navigation.internal.lf.a f28192l;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public final z f28197q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public final aa f28198r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ad f28200u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private IInterface f28201v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private g f28202w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private final String f28203x;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    private volatile String f28199t = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f28184d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f28185e = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f28188h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f28189i = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.ku.a f28193m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f28194n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public volatile r f28195o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @VisibleForTesting
    protected final AtomicInteger f28196p = new AtomicInteger(0);

    @VisibleForTesting
    protected k(Context context, Looper looper, ad adVar, com.google.android.libraries.navigation.internal.ku.i iVar, int i7, @Nullable z zVar, @Nullable aa aaVar, @Nullable String str) {
        ba.k(context, "Context must not be null");
        this.f28182b = context;
        ba.k(looper, "Looper must not be null");
        ba.k(adVar, "Supervisor must not be null");
        this.f28200u = adVar;
        ba.k(iVar, "API availability must not be null");
        this.f28183c = new c(this, looper);
        this.f28190j = i7;
        this.f28197q = zVar;
        this.f28198r = aaVar;
        this.f28203x = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(int i7, @Nullable IInterface iInterface) {
        ai aiVar;
        ba.a((i7 == 4) == (iInterface != null));
        synchronized (this.f28184d) {
            try {
                this.f28189i = i7;
                this.f28201v = iInterface;
                if (i7 == 1) {
                    g gVar = this.f28202w;
                    if (gVar != null) {
                        ad adVar = this.f28200u;
                        String str = this.f28181a.f28123a;
                        ba.j(str);
                        adVar.a(str, this.f28181a.f28124b, ad.f28101a, gVar, v(), this.f28181a.f28126d);
                        this.f28202w = null;
                    }
                } else if (i7 == 2 || i7 == 3) {
                    g gVar2 = this.f28202w;
                    if (gVar2 != null && (aiVar = this.f28181a) != null) {
                        String str2 = aiVar.f28123a;
                        ad adVar2 = this.f28200u;
                        ba.j(str2);
                        adVar2.a(str2, this.f28181a.f28124b, ad.f28101a, gVar2, v(), this.f28181a.f28126d);
                        this.f28196p.incrementAndGet();
                    }
                    g gVar3 = new g(this, this.f28196p.get());
                    this.f28202w = gVar3;
                    ai aiVar2 = new ai("com.google.android.gms", d(), ad.f28101a, y());
                    this.f28181a = aiVar2;
                    if (aiVar2.f28126d && a() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(aiVar2.f28123a)));
                    }
                    ad adVar3 = this.f28200u;
                    String str3 = aiVar2.f28123a;
                    ba.j(str3);
                    String str4 = this.f28181a.f28124b;
                    String strV = v();
                    boolean z6 = this.f28181a.f28126d;
                    D();
                    if (!adVar3.b(new ac(str3, str4, ad.f28101a, z6), gVar3, strV)) {
                        String str5 = this.f28181a.f28123a;
                        F(16, this.f28196p.get());
                    }
                } else if (i7 == 4) {
                    ba.j(iInterface);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean A() {
        return false;
    }

    public com.google.android.libraries.navigation.internal.ku.d[] B() {
        throw null;
    }

    @Nullable
    protected void D() {
        throw null;
    }

    @CallSuper
    protected void E() {
    }

    protected final void F(int i7, int i8) {
        this.f28183c.sendMessage(this.f28183c.obtainMessage(7, i8, -1, new j(this, i7)));
    }

    @Nullable
    public Account I() {
        throw null;
    }

    public com.google.android.libraries.navigation.internal.ku.d[] J() {
        return f28180s;
    }

    public int a() {
        throw null;
    }

    @Nullable
    protected abstract IInterface b(IBinder iBinder);

    @NonNull
    protected abstract String c();

    @NonNull
    protected abstract String d();

    @Nullable
    public final String f() {
        return this.f28199t;
    }

    public final void h(@NonNull e eVar) {
        this.f28187g = eVar;
        H(2, null);
    }

    public void i() {
        this.f28196p.incrementAndGet();
        synchronized (this.f28188h) {
            try {
                int size = this.f28188h.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ((d) this.f28188h.get(i7)).e();
                }
                this.f28188h.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f28185e) {
            this.f28186f = null;
        }
        H(1, null);
    }

    public final void j(String str) {
        this.f28199t = str;
        i();
    }

    @WorkerThread
    public final void k(@Nullable al alVar, Set set) {
        AttributionSource attributionSource;
        Bundle bundleT = t();
        String attributionTag = (Build.VERSION.SDK_INT < 31 || this.f28192l == null || (attributionSource = this.f28192l.f28274a) == null || attributionSource.getAttributionTag() == null) ? this.f28191k : attributionSource.getAttributionTag();
        String str = attributionTag;
        int i7 = this.f28190j;
        int i8 = com.google.android.libraries.navigation.internal.ku.i.f27873c;
        com.google.android.libraries.navigation.internal.kv.aa[] aaVarArr = x.f28234a;
        Bundle bundle = new Bundle();
        com.google.android.libraries.navigation.internal.ku.d[] dVarArr = x.f28235b;
        x xVar = new x(6, i7, i8, null, null, aaVarArr, bundle, null, dVarArr, dVarArr, true, 0, false, str);
        xVar.f28239f = this.f28182b.getPackageName();
        xVar.f28242i = bundleT;
        if (set != null) {
            xVar.f28241h = (com.google.android.libraries.navigation.internal.kv.aa[]) set.toArray(new com.google.android.libraries.navigation.internal.kv.aa[0]);
        }
        if (n()) {
            Account accountI = I();
            if (accountI == null) {
                accountI = new Account("<<default account>>", "com.google");
            }
            xVar.f28243j = accountI;
            if (alVar != null) {
                xVar.f28240g = alVar.asBinder();
            }
        }
        xVar.f28244k = B();
        xVar.f28245l = J();
        if (A()) {
            xVar.f28248o = true;
        }
        try {
            try {
                synchronized (this.f28185e) {
                    try {
                        as asVar = this.f28186f;
                        if (asVar != null) {
                            asVar.a(new f(this, this.f28196p.get()), xVar);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (RemoteException | RuntimeException unused) {
                w(8, null, null, this.f28196p.get());
            }
        } catch (DeadObjectException unused2) {
            Handler handler = this.f28183c;
            handler.sendMessage(handler.obtainMessage(6, this.f28196p.get(), 3));
        } catch (SecurityException e7) {
            throw e7;
        }
    }

    public final boolean l() {
        boolean z6;
        synchronized (this.f28184d) {
            z6 = this.f28189i == 4;
        }
        return z6;
    }

    public final boolean m() {
        boolean z6;
        synchronized (this.f28184d) {
            int i7 = this.f28189i;
            z6 = true;
            if (i7 != 2 && i7 != 3) {
                z6 = false;
            }
        }
        return z6;
    }

    public boolean n() {
        return false;
    }

    @Nullable
    public final com.google.android.libraries.navigation.internal.ku.d[] o() {
        r rVar = this.f28195o;
        if (rVar == null) {
            return null;
        }
        return rVar.f28223b;
    }

    public final void p(@NonNull com.google.android.libraries.navigation.internal.kw.ad adVar) {
        adVar.f27943a.f27952i.f27983p.post(new com.google.android.libraries.navigation.internal.kw.ac(adVar));
    }

    public final void q() {
        if (!l() || this.f28181a == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
    }

    public final void r() {
    }

    protected Bundle t() {
        return new Bundle();
    }

    public final IInterface u() throws DeadObjectException {
        IInterface iInterface;
        synchronized (this.f28184d) {
            try {
                if (this.f28189i == 5) {
                    throw new DeadObjectException();
                }
                if (!l()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.f28201v;
                ba.k(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    protected final String v() {
        String str = this.f28203x;
        return str == null ? this.f28182b.getClass().getName() : str;
    }

    protected final void w(int i7, @Nullable IBinder iBinder, @Nullable Bundle bundle, int i8) {
        this.f28183c.sendMessage(this.f28183c.obtainMessage(1, i8, -1, new i(this, i7, iBinder, bundle)));
    }

    public final boolean x(int i7, int i8, @Nullable IInterface iInterface) {
        synchronized (this.f28184d) {
            try {
                if (this.f28189i != i7) {
                    return false;
                }
                H(i8, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected boolean y() {
        return false;
    }

    public final boolean z() {
        return this.f28195o != null;
    }
}
