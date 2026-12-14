package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public enum fw implements com.google.android.libraries.navigation.internal.adh.bm {
    SUMMARY(1),
    STEPS(2),
    DRAGGING(3),
    TURN_BY_TURN(4),
    MIXED(5),
    TURN_BY_TURN_STEPS(6);


    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f13911g;

    fw(int i7) {
        this.f13911g = i7;
    }

    public static fw b(int i7) {
        switch (i7) {
            case 1:
                return SUMMARY;
            case 2:
                return STEPS;
            case 3:
                return DRAGGING;
            case 4:
                return TURN_BY_TURN;
            case 5:
                return MIXED;
            case 6:
                return TURN_BY_TURN_STEPS;
            default:
                return null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f13911g;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f13911g);
    }
}
