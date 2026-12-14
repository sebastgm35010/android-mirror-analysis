package com.google.android.libraries.navigation.internal.tp;

import com.google.android.libraries.navigation.internal.bs.af;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.ej.d;
import com.google.android.libraries.navigation.internal.rl.h;
import com.google.android.libraries.navigation.internal.ti.g;
import com.google.android.libraries.navigation.internal.tl.c;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f36759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f36760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f36761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f36762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Float f36763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Float f36764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f36765g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f36766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f36767i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h f36768j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final af f36769k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f36770l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.se.a f36771m;

    public b(g gVar, boolean z6, bn bnVar, Float f7, Float f8, boolean z7, c cVar, d dVar, h hVar, af afVar, boolean z8, com.google.android.libraries.navigation.internal.se.a aVar) {
        int iHashCode;
        this.f36759a = gVar;
        this.f36760b = z6;
        if (bnVar != null) {
            this.f36761c = bnVar.f21041i;
            iHashCode = bnVar.hashCode();
        } else {
            iHashCode = -1;
            this.f36761c = -1;
        }
        this.f36762d = iHashCode;
        this.f36763e = f7;
        this.f36764f = f8;
        this.f36765g = z7;
        this.f36766h = cVar;
        this.f36767i = dVar;
        this.f36768j = hVar;
        this.f36769k = afVar;
        this.f36770l = z8;
        this.f36771m = aVar;
    }
}
