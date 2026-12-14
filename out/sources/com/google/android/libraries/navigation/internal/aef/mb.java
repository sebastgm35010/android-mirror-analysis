package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public enum mb implements com.google.android.libraries.navigation.internal.adh.bm {
    DEFAULT_MODE(0),
    DASH_NO_TILE_HASHING(1),
    DASH_WITH_TILE_HASHING(2),
    DIRECT_TO_PAINT(3);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.adh.bn f17568f = new com.google.android.libraries.navigation.internal.adh.bn() { // from class: com.google.android.libraries.navigation.internal.aef.lz
        @Override // com.google.android.libraries.navigation.internal.adh.bn
        public final /* synthetic */ com.google.android.libraries.navigation.internal.adh.bm a(int i7) {
            return mb.b(i7);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17570e;

    mb(int i7) {
        this.f17570e = i7;
    }

    public static mb b(int i7) {
        if (i7 == 0) {
            return DEFAULT_MODE;
        }
        if (i7 == 1) {
            return DASH_NO_TILE_HASHING;
        }
        if (i7 == 2) {
            return DASH_WITH_TILE_HASHING;
        }
        if (i7 != 3) {
            return null;
        }
        return DIRECT_TO_PAINT;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f17570e;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f17570e);
    }
}
