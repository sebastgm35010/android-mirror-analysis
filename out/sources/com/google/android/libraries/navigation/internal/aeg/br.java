package com.google.android.libraries.navigation.internal.aeg;

/* JADX INFO: loaded from: classes4.dex */
public enum br implements com.google.android.libraries.navigation.internal.adh.bm {
    DEFAULT_THUMBNAIL(0),
    HQ_THUMBNAIL(1),
    HQ_THUMBNAIL_REPROJECTED(2);


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f17835e;

    br(int i7) {
        this.f17835e = i7;
    }

    public static br b(int i7) {
        if (i7 == 0) {
            return DEFAULT_THUMBNAIL;
        }
        if (i7 == 1) {
            return HQ_THUMBNAIL;
        }
        if (i7 != 2) {
            return null;
        }
        return HQ_THUMBNAIL_REPROJECTED;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f17835e;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f17835e);
    }
}
