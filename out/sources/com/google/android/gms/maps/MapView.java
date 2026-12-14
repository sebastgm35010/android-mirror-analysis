package com.google.android.gms.maps;

import android.content.Context;
import android.os.Bundle;
import android.os.StrictMode;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public class MapView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ah f3287a;

    public MapView(Context context) {
        super(context);
        this.f3287a = new ah(this, context, null);
        a();
    }

    private final void a() {
        setClickable(true);
    }

    public void getMapAsync(OnMapReadyCallback onMapReadyCallback) {
        com.google.android.libraries.navigation.internal.kz.ba.e("getMapAsync() must be called on the main thread");
        ah ahVar = this.f3287a;
        com.google.android.libraries.navigation.internal.lg.m mVar = ahVar.f28296a;
        if (mVar != null) {
            ((ag) mVar).l(onMapReadyCallback);
        } else {
            ahVar.f3320d.add(onMapReadyCallback);
        }
    }

    public final void onCreate(Bundle bundle) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            this.f3287a.b(bundle);
            if (this.f3287a.f28296a == null) {
                com.google.android.libraries.navigation.internal.lg.i.l(this);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void onDestroy() {
        this.f3287a.c();
    }

    public final void onEnterAmbient(Bundle bundle) {
    }

    public final void onExitAmbient() {
    }

    public final void onLowMemory() {
        this.f3287a.f();
    }

    public final void onPause() {
        this.f3287a.g();
    }

    public final void onResume() {
        this.f3287a.h();
    }

    public final void onSaveInstanceState(Bundle bundle) {
        this.f3287a.i(bundle);
    }

    public final void onStart() {
        this.f3287a.j();
    }

    public final void onStop() {
        this.f3287a.k();
    }

    public MapView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3287a = new ah(this, context, GoogleMapOptions.createFromAttributes(context, attributeSet));
        a();
    }

    public MapView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f3287a = new ah(this, context, GoogleMapOptions.createFromAttributes(context, attributeSet));
        a();
    }

    public MapView(Context context, GoogleMapOptions googleMapOptions) {
        super(context);
        this.f3287a = new ah(this, context, googleMapOptions);
        a();
    }
}
