package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public enum p implements com.google.android.libraries.navigation.internal.adh.bm {
    UNKNOWN_LOCATION_SHARING_STATE(0),
    NOT_SHARING(1),
    SHARING_BUT_NOT_REPORTING(2),
    SHARING_AND_REPORTING(3);


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17647e;

    p(int i7) {
        this.f17647e = i7;
    }

    public static p b(int i7) {
        if (i7 == 0) {
            return UNKNOWN_LOCATION_SHARING_STATE;
        }
        if (i7 == 1) {
            return NOT_SHARING;
        }
        if (i7 == 2) {
            return SHARING_BUT_NOT_REPORTING;
        }
        if (i7 != 3) {
            return null;
        }
        return SHARING_AND_REPORTING;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f17647e;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f17647e);
    }
}
