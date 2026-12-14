package com.google.android.libraries.navigation.internal.sn;

import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.di.o f35853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35856d;

    public d(c cVar) {
        this.f35853a = cVar.f35849a;
        this.f35854b = cVar.f35850b;
        this.f35855c = cVar.f35851c;
        this.f35856d = cVar.f35852d;
    }

    final ak a() {
        ak akVarB = al.b(this);
        akVarB.g("myLocation", this.f35853a);
        akVarB.g("currentRoadName", this.f35854b);
        return akVarB.e("dataConnectionReady", this.f35855c).e("gpsReady", this.f35856d);
    }

    public String toString() {
        return a().toString();
    }
}
