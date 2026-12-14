package com.google.android.libraries.navigation.internal.dc;

import android.content.Context;
import android.location.LocationManager;
import com.google.android.libraries.navigation.internal.ael.f;
import com.google.android.libraries.navigation.internal.ael.g;
import com.google.android.libraries.navigation.internal.ya.an;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f22421a;

    public b(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f22421a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        LocationManager locationManager = (LocationManager) ((Context) ((g) this.f22421a).f18183a).getSystemService(EasyDriveProp.LOC);
        return locationManager != null ? an.i(new a(locationManager)) : com.google.android.libraries.navigation.internal.ya.a.f39427a;
    }
}
