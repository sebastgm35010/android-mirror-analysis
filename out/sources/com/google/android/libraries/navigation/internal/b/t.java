package com.google.android.libraries.navigation.internal.b;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.CallSuper;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class t implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final af f20419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f20423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    @GuardedBy("mLock")
    public x f20424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f20425g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public w f20426h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f20427i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @GuardedBy("mLock")
    public boolean f20428j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public b f20429k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @GuardedBy("mLock")
    public s f20430l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f20431m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @GuardedBy("mLock")
    private boolean f20432n;

    public t(int i7, String str, @Nullable x xVar) {
        Uri uri;
        String host;
        this.f20419a = af.f20368a ? new af() : null;
        this.f20423e = new Object();
        this.f20427i = true;
        int iHashCode = 0;
        this.f20432n = false;
        this.f20428j = false;
        this.f20429k = null;
        this.f20420b = i7;
        this.f20421c = str;
        this.f20424f = xVar;
        this.f20431m = new g(2500, 1, 1.0f);
        if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null && (host = uri.getHost()) != null) {
            iHashCode = host.hashCode();
        }
        this.f20422d = iHashCode;
    }

    public final int a() {
        return this.f20431m.f20395a;
    }

    protected abstract z b(o oVar);

    public String c() {
        return "application/x-www-form-urlencoded; charset=".concat("UTF-8");
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        t tVar = (t) obj;
        int iP = tVar.p();
        int iP2 = p();
        return iP2 == iP ? this.f20425g.intValue() - tVar.f20425g.intValue() : (iP - 1) - (iP2 - 1);
    }

    public final String d() {
        int i7 = this.f20420b;
        String str = this.f20421c;
        if (i7 == 0) {
            return str;
        }
        return Integer.toString(1) + "-" + str;
    }

    public Map e() throws a {
        return Collections.emptyMap();
    }

    public final void f(String str) {
        if (af.f20368a) {
            this.f20419a.a(str, Thread.currentThread().getId());
        }
    }

    @CallSuper
    public void g() {
        synchronized (this.f20423e) {
            this.f20432n = true;
            this.f20424f = null;
        }
    }

    protected abstract void h(Object obj);

    final void i(String str) {
        w wVar = this.f20426h;
        if (wVar != null) {
            synchronized (wVar.f20433a) {
                wVar.f20433a.remove(this);
            }
            synchronized (wVar.f20441i) {
                try {
                    Iterator it = wVar.f20441i.iterator();
                    while (it.hasNext()) {
                        ((v) it.next()).a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            wVar.b(this, 5);
        }
        if (af.f20368a) {
            long id = Thread.currentThread().getId();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                new Handler(Looper.getMainLooper()).post(new r(this, str, id));
            } else {
                this.f20419a.a(str, id);
                this.f20419a.b(toString());
            }
        }
    }

    public final void j() {
        synchronized (this.f20423e) {
            this.f20428j = true;
        }
    }

    final void k() {
        s sVar;
        synchronized (this.f20423e) {
            sVar = this.f20430l;
        }
        if (sVar != null) {
            sVar.a(this);
        }
    }

    final void l(int i7) {
        w wVar = this.f20426h;
        if (wVar != null) {
            wVar.b(this, i7);
        }
    }

    final void m(s sVar) {
        synchronized (this.f20423e) {
            this.f20430l = sVar;
        }
    }

    public final boolean n() {
        boolean z6;
        synchronized (this.f20423e) {
            z6 = this.f20432n;
        }
        return z6;
    }

    public byte[] o() throws a {
        return null;
    }

    public int p() {
        return 2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(Integer.toHexString(this.f20422d));
        String str = true != n() ? "[ ] " : "[X] ";
        String str2 = p() != 1 ? "NORMAL" : "LOW";
        return str + this.f20421c + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + "0x".concat(strValueOf) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f20425g;
    }
}
