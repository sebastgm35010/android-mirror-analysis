package com.google.android.libraries.navigation;

/* JADX INFO: loaded from: classes4.dex */
public class DisplayOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f5583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5585c;

    public boolean getHideDestinationMarkers() {
        try {
            return this.f5583a;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public boolean getShowStopSigns() {
        try {
            return this.f5585c;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public boolean getShowTrafficLights() {
        try {
            return this.f5584b;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public DisplayOptions hideDestinationMarkers(boolean z6) {
        try {
            this.f5583a = z6;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public DisplayOptions showStopSigns(boolean z6) {
        try {
            this.f5585c = z6;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public DisplayOptions showTrafficLights(boolean z6) {
        try {
            this.f5584b = z6;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
