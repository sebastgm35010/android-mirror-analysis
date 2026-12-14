package com.google.android.libraries.navigation.internal.gh;

import com.google.android.libraries.navigation.internal.adh.cy;
import javax.jmdns.BuildConfig;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends com.google.android.libraries.navigation.internal.kh.c implements com.google.android.libraries.navigation.internal.kh.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f24955a = "com.google.android.apps.gmm.location.navigation.InertialState";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f24956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f24957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f24958d;

    public y(String str, cy cyVar, boolean z6) {
        cyVar.m();
        org.joda.time.b bVarO = org.joda.time.b.o();
        this.f24956b = bVarO.i(EasyDriveProp.DATEFORMATE);
        this.f24957c = bVarO.G();
        this.f24958d = true;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.e, com.google.android.libraries.navigation.internal.it.a
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.c
    public final com.google.android.libraries.navigation.internal.kh.f c() {
        com.google.android.libraries.navigation.internal.kh.f fVar = new com.google.android.libraries.navigation.internal.kh.f("logged-proto");
        fVar.n("messageName", this.f24955a);
        com.google.android.libraries.navigation.internal.kh.f fVarL = fVar.k("localTime", this.f24956b).g("time", this.f24957c).l(BuildConfig.BUILD_TYPE, true);
        fVarL.k("protoMissingReason", "Not logged.");
        return fVarL;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.d
    public final String d() {
        return this.f24955a.concat("-debug");
    }

    @Override // com.google.android.libraries.navigation.internal.kh.c, com.google.android.libraries.navigation.internal.kh.a
    public final String e() {
        return "logged-proto";
    }
}
