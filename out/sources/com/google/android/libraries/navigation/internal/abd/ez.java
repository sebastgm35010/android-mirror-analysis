package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public enum ez implements com.google.android.libraries.navigation.internal.adh.bm {
    UNKNOWN_USER_INCIDENT_TYPE(0),
    INCIDENT_CRASH(1),
    INCIDENT_FIXED_CAMERA(2),
    INCIDENT_MOBILE_CAMERA(3),
    INCIDENT_JAM(4),
    INCIDENT_CONSTRUCTION(5),
    INCIDENT_LANE_CLOSURE(6),
    INCIDENT_DISABLED_VEHICLE(7),
    INCIDENT_OBJECT_ON_ROAD(8),
    INCIDENT_SPEED_LIMIT(9),
    INCIDENT_SUSPECTED_CLOSURE(10),
    INCIDENT_POLICE_PRESENCE(11),
    INCIDENT_MOBILE_SPEED_CAMERA(12);


    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f10321o;

    ez(int i7) {
        this.f10321o = i7;
    }

    public static ez b(int i7) {
        switch (i7) {
            case 0:
                return UNKNOWN_USER_INCIDENT_TYPE;
            case 1:
                return INCIDENT_CRASH;
            case 2:
                return INCIDENT_FIXED_CAMERA;
            case 3:
                return INCIDENT_MOBILE_CAMERA;
            case 4:
                return INCIDENT_JAM;
            case 5:
                return INCIDENT_CONSTRUCTION;
            case 6:
                return INCIDENT_LANE_CLOSURE;
            case 7:
                return INCIDENT_DISABLED_VEHICLE;
            case 8:
                return INCIDENT_OBJECT_ON_ROAD;
            case 9:
                return INCIDENT_SPEED_LIMIT;
            case 10:
                return INCIDENT_SUSPECTED_CLOSURE;
            case 11:
                return INCIDENT_POLICE_PRESENCE;
            case 12:
                return INCIDENT_MOBILE_SPEED_CAMERA;
            default:
                return null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f10321o;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f10321o);
    }
}
