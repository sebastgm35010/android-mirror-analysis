package com.google.android.libraries.navigation.internal.aaf;

import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewPanoramaLocation;
import com.google.android.gms.maps.model.StreetViewPanoramaOrientation;

/* JADX INFO: loaded from: classes4.dex */
public interface hi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final StreetViewPanoramaCamera f6900a = new StreetViewPanoramaCamera(0.0f, 0.0f, 0.0f);

    StreetViewPanoramaCamera a();

    @Nullable
    StreetViewPanoramaLocation b();

    @Nullable
    StreetViewPanoramaOrientation c(int i7, int i8);

    void d(@Nullable com.google.android.libraries.navigation.internal.lq.bv bvVar);

    void e(@Nullable com.google.android.libraries.navigation.internal.lq.bx bxVar);

    void f(@Nullable com.google.android.libraries.navigation.internal.lq.bz bzVar);

    void g(@Nullable com.google.android.libraries.navigation.internal.lq.cb cbVar);

    void h(@Nullable hh hhVar);

    boolean i();

    void onPause();

    void onResume();
}
