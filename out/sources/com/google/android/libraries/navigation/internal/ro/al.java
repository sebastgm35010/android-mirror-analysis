package com.google.android.libraries.navigation.internal.ro;

import androidx.mediarouter.media.MediaControlIntent;
import androidx.mediarouter.media.MediaRouteSelector;
import androidx.mediarouter.media.MediaRouter;

/* JADX INFO: loaded from: classes4.dex */
final class al implements aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MediaRouteSelector f34272a = new MediaRouteSelector.Builder().addControlCategory(MediaControlIntent.CATEGORY_LIVE_AUDIO).build();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediaRouter f34273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MediaRouter.RouteInfo f34274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ak f34275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public be f34277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f34278g;

    public al(com.google.android.libraries.navigation.internal.hi.d dVar, MediaRouter mediaRouter) {
        com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
        com.google.android.libraries.navigation.internal.ya.ar.q(dVar);
        this.f34278g = dVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(mediaRouter);
        this.f34273b = mediaRouter;
        this.f34276e = 1;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.aj
    public final boolean a() {
        com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
        return com.google.android.libraries.navigation.internal.qw.d.f33903a && !this.f34278g.x(com.google.android.libraries.navigation.internal.hi.y.aK, true) && !this.f34273b.getSelectedRoute().getId().equals(this.f34273b.getDefaultRoute().getId()) && this.f34276e == 1;
    }
}
