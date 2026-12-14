package com.google.android.libraries.navigation.internal.rf;

import androidx.mediarouter.media.MediaRouteProviderProtocol;
import com.google.android.libraries.navigation.internal.bs.bs;
import com.google.android.libraries.navigation.internal.di.w;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;

/* JADX INFO: loaded from: classes4.dex */
public class a implements com.google.android.libraries.navigation.internal.it.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bs f34030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f34032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f34033d;

    public a(bs bsVar, int i7, w wVar, long j7) {
        this.f34030a = bsVar;
        this.f34031b = i7;
        this.f34032c = wVar;
        this.f34033d = j7;
    }

    @Override // com.google.android.libraries.navigation.internal.it.a
    public final /* synthetic */ boolean a() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.it.a
    public final /* synthetic */ boolean ag() {
        return false;
    }

    public final String toString() {
        ak akVarB = al.b(this);
        akVarB.g("guidance", this.f34030a);
        ak akVarC = akVarB.c("metersFromGuidanceEventToStep", this.f34031b);
        akVarC.g("locationProbabilityBall", this.f34032c);
        return akVarC.d(MediaRouteProviderProtocol.CLIENT_DATA_ROUTE_ID, this.f34033d).toString();
    }
}
