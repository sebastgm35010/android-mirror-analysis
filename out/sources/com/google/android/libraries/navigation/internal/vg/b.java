package com.google.android.libraries.navigation.internal.vg;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.abb.ln;
import com.google.android.libraries.navigation.internal.abb.t;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.yc.go;
import com.google.android.libraries.navigation.internal.ys.as;
import com.google.android.libraries.navigation.internal.ys.av;
import com.google.android.libraries.navigation.internal.ys.bc;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f37977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f37978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aav.b f37979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final String f37980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f37981e = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f37982f = new ArrayList();

    public b(c cVar, @Nullable com.google.android.libraries.navigation.internal.aav.b bVar, String str) {
        this.f37978b = cVar;
        this.f37979c = bVar;
        this.f37980d = str;
    }

    @Override // com.google.android.libraries.navigation.internal.vg.d
    public final com.google.android.libraries.navigation.internal.aav.b a() {
        return this.f37979c;
    }

    @Override // com.google.android.libraries.navigation.internal.vg.d
    public final void b(int i7) {
        if (this.f37978b.k(this)) {
            int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.f37981e);
            this.f37977a = iElapsedRealtime;
            av avVarC = this.f37978b.c(this.f37979c, iElapsedRealtime, i7);
            String str = this.f37980d;
            if (str != null) {
                if (!avVarC.f15117b.G()) {
                    avVarC.x();
                }
                bc bcVar = (bc) avVarC.f15117b;
                bc bcVar2 = bc.f40705a;
                bcVar.f40707b |= 4194304;
                bcVar.f40725t = str;
            }
            for (as asVar : this.f37982f) {
                if (!avVarC.f15117b.G()) {
                    avVarC.x();
                }
                bc bcVar3 = (bc) avVarC.f15117b;
                bc bcVar4 = bc.f40705a;
                asVar.getClass();
                bz bzVar = bcVar3.f40727v;
                if (!bzVar.c()) {
                    bcVar3.f40727v = bi.y(bzVar);
                }
                bcVar3.f40727v.add(asVar);
            }
            c(avVarC);
            this.f37978b.f((bc) avVarC.v());
            bi biVar = avVarC.f15117b;
            int i8 = ((bc) biVar).f40723r;
            int i9 = ((bc) biVar).f40724s;
            this.f37978b.j(this);
        }
    }

    public final void c(av avVar) {
        c cVar = this.f37978b;
        long j7 = cVar.f37986b;
        if (j7 == 0 || j7 > this.f37981e || cVar.f37987c.isEmpty()) {
            int i7 = ln.f9339b;
            if (!avVar.f15117b.G()) {
                avVar.x();
            }
            bc bcVar = (bc) avVar.f15117b;
            bc bcVar2 = bc.f40705a;
            int i8 = i7 - 1;
            if (i7 == 0) {
                throw null;
            }
            bcVar.f40723r = i8;
            bcVar.f40707b |= 524288;
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f37978b.f37985a.getSystemService("connectivity");
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities((Network) go.d(this.f37978b.f37987c));
        if (networkCapabilities == null) {
            return;
        }
        if (networkCapabilities.hasTransport(1)) {
            int i9 = ln.f9340c;
            if (!avVar.f15117b.G()) {
                avVar.x();
            }
            bc bcVar3 = (bc) avVar.f15117b;
            bc bcVar4 = bc.f40705a;
            int i10 = i9 - 1;
            if (i9 == 0) {
                throw null;
            }
            bcVar3.f40723r = i10;
            bcVar3.f40707b |= 524288;
            return;
        }
        if (networkCapabilities.hasTransport(0)) {
            int i11 = ln.f9341d;
            if (!avVar.f15117b.G()) {
                avVar.x();
            }
            bc bcVar5 = (bc) avVar.f15117b;
            bc bcVar6 = bc.f40705a;
            int i12 = i11 - 1;
            if (i11 == 0) {
                throw null;
            }
            bcVar5.f40723r = i12;
            bcVar5.f40707b |= 524288;
            int subtype = connectivityManager.getNetworkInfo((Network) go.d(this.f37978b.f37987c)).getSubtype();
            c cVar2 = this.f37978b;
            Integer numValueOf = Integer.valueOf(subtype);
            if (cVar2.f37989e.containsKey(numValueOf)) {
                t tVar = (t) this.f37978b.f37989e.get(numValueOf);
                if (!avVar.f15117b.G()) {
                    avVar.x();
                }
                bc bcVar7 = (bc) avVar.f15117b;
                bcVar7.f40724s = tVar.f9909s;
                bcVar7.f40707b |= 1048576;
            }
        }
    }
}
