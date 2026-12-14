package com.google.android.libraries.navigation;

/* JADX INFO: loaded from: classes4.dex */
public final class ArrivalEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Waypoint f5573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5574b;

    public ArrivalEvent(Waypoint waypoint, boolean z6) {
        try {
            this.f5573a = waypoint;
            this.f5574b = z6;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public Waypoint getWaypoint() {
        try {
            return this.f5573a;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public boolean isFinalDestination() {
        try {
            return this.f5574b;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
