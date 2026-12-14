package com.google.android.libraries.navigation.internal.ys;

/* JADX INFO: loaded from: classes4.dex */
public enum ca implements com.google.android.libraries.navigation.internal.adh.bm {
    VISIBILITY_VISIBLE(0),
    VISIBILITY_HIDDEN(1),
    VISIBILITY_REPRESSED_COUNTERFACTUAL(2),
    VISIBILITY_CHILDREN_HIDDEN(3),
    VISIBILITY_REPRESSED_PRIVACY(4);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f40802f;

    ca(int i7) {
        this.f40802f = i7;
    }

    public static ca b(int i7) {
        if (i7 == 0) {
            return VISIBILITY_VISIBLE;
        }
        if (i7 == 1) {
            return VISIBILITY_HIDDEN;
        }
        if (i7 == 2) {
            return VISIBILITY_REPRESSED_COUNTERFACTUAL;
        }
        if (i7 == 3) {
            return VISIBILITY_CHILDREN_HIDDEN;
        }
        if (i7 != 4) {
            return null;
        }
        return VISIBILITY_REPRESSED_PRIVACY;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f40802f;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f40802f);
    }
}
