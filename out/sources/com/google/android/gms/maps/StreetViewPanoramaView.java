package com.google.android.gms.maps;

import android.content.Context;
import android.os.Bundle;
import android.os.StrictMode;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public class StreetViewPanoramaView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ay f3303a;

    public StreetViewPanoramaView(Context context) {
        super(context);
        this.f3303a = new ay(this, context, null);
    }

    public void getStreetViewPanoramaAsync(OnStreetViewPanoramaReadyCallback onStreetViewPanoramaReadyCallback) {
        com.google.android.libraries.navigation.internal.kz.ba.e("getStreetViewPanoramaAsync() must be called on the main thread");
        ay ayVar = this.f3303a;
        com.google.android.libraries.navigation.internal.lg.m mVar = ayVar.f28296a;
        if (mVar != null) {
            ((ax) mVar).l(onStreetViewPanoramaReadyCallback);
        } else {
            ayVar.f3423d.add(onStreetViewPanoramaReadyCallback);
        }
    }

    public final void onCreate(Bundle bundle) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            this.f3303a.b(bundle);
            if (this.f3303a.f28296a == null) {
                com.google.android.libraries.navigation.internal.lg.i.l(this);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public void onDestroy() {
        this.f3303a.c();
    }

    public final void onLowMemory() {
        this.f3303a.f();
    }

    public final void onPause() {
        this.f3303a.g();
    }

    public void onResume() {
        this.f3303a.h();
    }

    public final void onSaveInstanceState(Bundle bundle) {
        this.f3303a.i(bundle);
    }

    public void onStart() {
        this.f3303a.j();
    }

    public void onStop() {
        this.f3303a.k();
    }

    public StreetViewPanoramaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3303a = new ay(this, context, null);
    }

    public StreetViewPanoramaView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f3303a = new ay(this, context, null);
    }

    public StreetViewPanoramaView(Context context, StreetViewPanoramaOptions streetViewPanoramaOptions) {
        super(context);
        this.f3303a = new ay(this, context, streetViewPanoramaOptions);
    }
}
