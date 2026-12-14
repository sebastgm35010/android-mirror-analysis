package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public enum db implements com.google.android.libraries.navigation.internal.adh.bm {
    UNKNOWN_CAMERA_TYPE(0),
    CAMERA_3D(1),
    CAMERA_2D_NORTH_UP(2),
    CAMERA_2D_HEADING_UP(3);


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16635e;

    db(int i7) {
        this.f16635e = i7;
    }

    public static db b(int i7) {
        if (i7 == 0) {
            return UNKNOWN_CAMERA_TYPE;
        }
        if (i7 == 1) {
            return CAMERA_3D;
        }
        if (i7 == 2) {
            return CAMERA_2D_NORTH_UP;
        }
        if (i7 != 3) {
            return null;
        }
        return CAMERA_2D_HEADING_UP;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f16635e;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f16635e);
    }
}
