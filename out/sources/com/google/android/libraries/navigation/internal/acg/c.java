package com.google.android.libraries.navigation.internal.acg;

/* JADX INFO: loaded from: classes4.dex */
public enum c implements com.google.android.libraries.navigation.internal.adh.bm {
    MULTIZOOM_STYLE_TABLE(0),
    COMPACT_MULTIZOOM_STYLE_TABLE(1),
    COMPACT_MULTIZOOM_STYLE_TABLE_WITH_INLINING(2);


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12802d;

    c(int i7) {
        this.f12802d = i7;
    }

    public static c b(int i7) {
        if (i7 == 0) {
            return MULTIZOOM_STYLE_TABLE;
        }
        if (i7 == 1) {
            return COMPACT_MULTIZOOM_STYLE_TABLE;
        }
        if (i7 != 2) {
            return null;
        }
        return COMPACT_MULTIZOOM_STYLE_TABLE_WITH_INLINING;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f12802d;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f12802d);
    }
}
