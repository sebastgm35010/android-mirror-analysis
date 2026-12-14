package com.google.android.libraries.navigation.internal.ps;

/* JADX INFO: loaded from: classes4.dex */
public enum at implements com.google.android.libraries.navigation.internal.adh.bm {
    DEFAULT(0),
    DRAW_OVER_LABELS(1),
    DRAW_OVER_LABELS_AND_CALLOUTS(2),
    DRAW_OVER_BUILDINGS(3);


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.adh.bn f32463e = new com.google.android.libraries.navigation.internal.adh.bn() { // from class: com.google.android.libraries.navigation.internal.ps.as
        @Override // com.google.android.libraries.navigation.internal.adh.bn
        public final /* synthetic */ com.google.android.libraries.navigation.internal.adh.bm a(int i7) {
            if (i7 == 0) {
                return at.DEFAULT;
            }
            if (i7 == 1) {
                return at.DRAW_OVER_LABELS;
            }
            if (i7 == 2) {
                return at.DRAW_OVER_LABELS_AND_CALLOUTS;
            }
            if (i7 != 3) {
                return null;
            }
            return at.DRAW_OVER_BUILDINGS;
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f32465g;

    at(int i7) {
        this.f32465g = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f32465g;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f32465g);
    }
}
