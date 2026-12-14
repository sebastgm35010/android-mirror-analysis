package com.google.android.libraries.navigation.internal.aaf;

import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes4.dex */
public interface ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CameraPosition f6223a = CameraPosition.fromLatLngZoom(new LatLng(0.0d, 0.0d), 1.0f);

    float a(LatLng latLng);

    float b();

    CameraPosition c();

    CameraPosition d(LatLngBounds latLngBounds);

    gd e();

    void f(com.google.android.libraries.navigation.internal.lq.u uVar);

    void g(bt btVar);

    void h(CameraPosition cameraPosition, int i7);

    void i(CameraPosition cameraPosition, int i7);

    void j(LatLng latLng, int i7);

    void k(LatLngBounds latLngBounds, int i7, int i8);

    void l(LatLngBounds latLngBounds, int i7, int i8, int i9, int i10);

    void m(LatLng latLng, float f7, int i7);

    void n();

    void o(com.google.android.libraries.navigation.internal.lq.u uVar);

    void p(float f7, float f8, int i7);

    void q(@Nullable com.google.android.libraries.navigation.internal.lq.u uVar);

    void r(int i7, int i8, int i9, int i10);

    void s();

    void t(ab abVar, int i7, com.google.android.libraries.navigation.internal.lq.g gVar, hw hwVar);

    void u(float f7, int i7);

    void v(float f7, int i7, int i8, int i9);

    void w(float f7, int i7);

    void x(float f7);
}
