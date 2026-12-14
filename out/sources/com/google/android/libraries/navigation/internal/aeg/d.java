package com.google.android.libraries.navigation.internal.aeg;

/* JADX INFO: loaded from: classes4.dex */
public enum d implements com.google.android.libraries.navigation.internal.adh.bm {
    UNKNOWN_EVENT_TYPE(0),
    MAP_CREATE(1),
    NAVIGATION_INIT(2),
    NAVIGATION_SET_WAYPOINTS(3),
    NAVIGATION_SET_WAYPOINTS_WITH_ROUTE_TOKEN(8),
    BASE_MAP_CREATE_DYNAMIC(4),
    BASE_MAP_CREATE_STATIC(5),
    STREETVIEW_CREATE_DYNAMIC(6),
    PREMIUM_MAP_LOAD(7);


    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f17977j;

    d(int i7) {
        this.f17977j = i7;
    }

    public static d b(int i7) {
        switch (i7) {
            case 0:
                return UNKNOWN_EVENT_TYPE;
            case 1:
                return MAP_CREATE;
            case 2:
                return NAVIGATION_INIT;
            case 3:
                return NAVIGATION_SET_WAYPOINTS;
            case 4:
                return BASE_MAP_CREATE_DYNAMIC;
            case 5:
                return BASE_MAP_CREATE_STATIC;
            case 6:
                return STREETVIEW_CREATE_DYNAMIC;
            case 7:
                return PREMIUM_MAP_LOAD;
            case 8:
                return NAVIGATION_SET_WAYPOINTS_WITH_ROUTE_TOKEN;
            default:
                return null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f17977j;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f17977j);
    }
}
