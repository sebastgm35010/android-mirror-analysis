package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public enum at implements com.google.android.libraries.navigation.internal.adh.bm {
    SUCCESS(0),
    BAD_WAYPOINT_COUNT(1),
    WAYPOINT_REFINEMENT(2),
    WAYPOINT_FAILURE(3),
    NO_ROUTES_FOUND(4),
    NO_TRIPS_ON_GIVEN_DATE(6),
    NAVIGATION_NOT_ALLOWED(7),
    NOT_ENOUGH_CHARGING_STATIONS_FOUND(8);


    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f13398i;

    at(int i7) {
        this.f13398i = i7;
    }

    public static at b(int i7) {
        switch (i7) {
            case 0:
                return SUCCESS;
            case 1:
                return BAD_WAYPOINT_COUNT;
            case 2:
                return WAYPOINT_REFINEMENT;
            case 3:
                return WAYPOINT_FAILURE;
            case 4:
                return NO_ROUTES_FOUND;
            case 5:
            default:
                return null;
            case 6:
                return NO_TRIPS_ON_GIVEN_DATE;
            case 7:
                return NAVIGATION_NOT_ALLOWED;
            case 8:
                return NOT_ENOUGH_CHARGING_STATIONS_FOUND;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f13398i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f13398i);
    }
}
