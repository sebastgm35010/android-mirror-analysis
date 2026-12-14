package com.google.android.gms.maps;

import com.google.android.libraries.navigation.internal.lq.cc;
import com.google.android.libraries.navigation.internal.lq.cj;

/* JADX INFO: loaded from: classes3.dex */
final class bc extends cc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ OnStreetViewPanoramaReadyCallback f3436a;

    public bc(OnStreetViewPanoramaReadyCallback onStreetViewPanoramaReadyCallback) {
        this.f3436a = onStreetViewPanoramaReadyCallback;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cd
    public final void a(cj cjVar) {
        this.f3436a.onStreetViewPanoramaReady(new StreetViewPanorama(cjVar));
    }
}
