package com.google.android.libraries.navigation.internal.rf;

import androidx.mediarouter.media.MediaRouteProviderProtocol;
import com.google.android.libraries.navigation.internal.bs.bs;
import com.google.android.libraries.navigation.internal.di.w;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;

/* JADX INFO: loaded from: classes4.dex */
public class b implements com.google.android.libraries.navigation.internal.it.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bs f34034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f34038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f34039f;

    public b(bs bsVar, int i7, int i8, int i9, w wVar, long j7) {
        this.f34034a = bsVar;
        this.f34035b = i7;
        this.f34036c = i8;
        this.f34037d = i9;
        this.f34038e = wVar;
        this.f34039f = j7;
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
        akVarB.g("guidance", this.f34034a);
        ak akVarC = akVarB.c("metersToStep", this.f34035b).c("stepMetersFromStart", this.f34036c).c("furthestStepMetersFromEnd", this.f34037d);
        akVarC.g("locationProbabilityBall", this.f34038e);
        return akVarC.d(MediaRouteProviderProtocol.CLIENT_DATA_ROUTE_ID, this.f34039f).toString();
    }
}
