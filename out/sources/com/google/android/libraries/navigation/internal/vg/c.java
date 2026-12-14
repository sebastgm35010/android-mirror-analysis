package com.google.android.libraries.navigation.internal.vg;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.abb.t;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.kq.ar;
import com.google.android.libraries.navigation.internal.kq.h;
import com.google.android.libraries.navigation.internal.kq.k;
import com.google.android.libraries.navigation.internal.kq.l;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.ye.j;
import com.google.android.libraries.navigation.internal.ys.av;
import com.google.android.libraries.navigation.internal.ys.bc;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class c implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final j f37983f = j.e("com.google.android.libraries.navigation.internal.vg.c");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final NetworkRequest f37984g = new NetworkRequest.Builder().addCapability(12).build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f37985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f37986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final List f37987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    Object f37988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ez f37989e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final k f37990h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f37991i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f37992j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Set f37993k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f37994l;

    public c(Context context, int i7, String str, l lVar) {
        k kVarC = ((h) ((h) new h(context.getApplicationContext(), "MAPS_API").b(ar.f27737b)).a(lVar)).c();
        this.f37993k = new HashSet();
        this.f37987c = new ArrayList();
        ev evVar = new ev();
        evVar.e(2, t.EDGE);
        evVar.e(4, t.CDMA);
        evVar.e(11, t.IDEN);
        evVar.e(8, t.HSDPA);
        evVar.e(9, t.HSUPA);
        evVar.e(10, t.HSPA);
        evVar.e(15, t.HSPAP);
        evVar.e(14, t.EHRPD);
        evVar.e(13, t.LTE);
        this.f37989e = evVar.d();
        this.f37992j = context.getPackageName();
        this.f37991i = str;
        this.f37994l = i7;
        this.f37985a = context.getApplicationContext();
        this.f37990h = kVarC;
        g();
    }

    @Override // com.google.android.libraries.navigation.internal.vg.e
    public final synchronized d a(com.google.android.libraries.navigation.internal.aav.b bVar) {
        return b(bVar, null);
    }

    @Override // com.google.android.libraries.navigation.internal.vg.e
    public final synchronized d b(com.google.android.libraries.navigation.internal.aav.b bVar, String str) {
        b bVar2;
        bVar2 = new b(this, bVar, str);
        this.f37993k.add(bVar2);
        return bVar2;
    }

    public av c(com.google.android.libraries.navigation.internal.aav.b bVar, int i7, int i8) {
        av avVar = (av) bc.f40705a.q();
        if (!avVar.f15117b.G()) {
            avVar.x();
        }
        String str = this.f37992j;
        bc bcVar = (bc) avVar.f15117b;
        str.getClass();
        bcVar.f40707b |= 8;
        bcVar.f40711f = str;
        String str2 = this.f37991i;
        if (!avVar.f15117b.G()) {
            avVar.x();
        }
        bi biVar = avVar.f15117b;
        bc bcVar2 = (bc) biVar;
        bcVar2.f40707b |= 2;
        bcVar2.f40709d = str2;
        int i9 = this.f37994l;
        if (!biVar.G()) {
            avVar.x();
        }
        bi biVar2 = avVar.f15117b;
        bc bcVar3 = (bc) biVar2;
        int i10 = i9 - 1;
        if (i9 == 0) {
            throw null;
        }
        bcVar3.f40722q = i10;
        bcVar3.f40707b |= 262144;
        if (!biVar2.G()) {
            avVar.x();
        }
        bi biVar3 = avVar.f15117b;
        bc bcVar4 = (bc) biVar3;
        bcVar4.f40707b |= 131072;
        bcVar4.f40721p = 0;
        if (!biVar3.G()) {
            avVar.x();
        }
        bi biVar4 = avVar.f15117b;
        bc bcVar5 = (bc) biVar4;
        bcVar5.f40707b |= 32768;
        bcVar5.f40719n = i7;
        if (!biVar4.G()) {
            avVar.x();
        }
        bi biVar5 = avVar.f15117b;
        bc bcVar6 = (bc) biVar5;
        bcVar6.f40707b |= 65536;
        bcVar6.f40720o = i8;
        if (!biVar5.G()) {
            avVar.x();
        }
        bc bcVar7 = (bc) avVar.f15117b;
        bcVar7.f40718m = bVar.fS;
        bcVar7.f40707b |= 8192;
        return avVar;
    }

    public final synchronized void d(d dVar) {
        this.f37993k.add(dVar);
    }

    @Override // com.google.android.libraries.navigation.internal.vg.e
    public final synchronized void e(com.google.android.libraries.navigation.internal.aav.b bVar) {
        Iterator it = this.f37993k.iterator();
        while (it.hasNext()) {
            if (((d) it.next()).a() == bVar) {
                it.remove();
            }
        }
    }

    public void f(bc bcVar) {
        this.f37990h.e(bcVar).b();
    }

    public final synchronized void g() {
        if (this.f37988d == null) {
            this.f37988d = new a(this);
            ((ConnectivityManager) this.f37985a.getSystemService("connectivity")).registerNetworkCallback(f37984g, (ConnectivityManager.NetworkCallback) this.f37988d);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.vg.e
    public final synchronized void h() {
        try {
            if (this.f37988d != null) {
                ((ConnectivityManager) this.f37985a.getSystemService("connectivity")).unregisterNetworkCallback((ConnectivityManager.NetworkCallback) this.f37988d);
                this.f37988d = null;
                this.f37987c.clear();
                this.f37986b = 0L;
            }
            ArrayList arrayList = new ArrayList(this.f37993k);
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                ((d) arrayList.get(i7)).b(100);
            }
            this.f37993k.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.vg.e
    public final void i() {
        g();
    }

    public final synchronized void j(d dVar) {
        this.f37993k.remove(dVar);
    }

    public final synchronized boolean k(d dVar) {
        return this.f37993k.contains(dVar);
    }

    @Override // com.google.android.libraries.navigation.internal.vg.e
    public final void l(com.google.android.libraries.navigation.internal.aav.b bVar, int i7) {
        f((bc) c(bVar, i7, 0).v());
    }
}
