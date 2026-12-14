package com.google.android.libraries.navigation.internal.gb;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

/* JADX INFO: loaded from: classes4.dex */
final class c implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f24628a;

    public c(f fVar) {
        this.f24628a = fVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i7) {
        if (i7 >= 80) {
            this.f24628a.b(e.COMPLETE);
            return;
        }
        if (i7 >= 60) {
            this.f24628a.b(e.MODERATE);
            return;
        }
        if (i7 >= 40) {
            this.f24628a.b(e.BACKGROUND);
            return;
        }
        if (i7 >= 20) {
            this.f24628a.b(e.UI_HIDDEN);
            return;
        }
        if (i7 >= 15) {
            this.f24628a.b(e.RUNNING_CRITICAL);
        } else if (i7 >= 10) {
            this.f24628a.b(e.RUNNING_LOW);
        } else if (i7 >= 5) {
            this.f24628a.b(e.RUNNING_MODERATE);
        }
    }
}
