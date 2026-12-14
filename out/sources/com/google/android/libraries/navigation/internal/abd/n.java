package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public enum n implements com.google.android.libraries.navigation.internal.adh.bm {
    UNKNOWN_ENABLED_STATE(0),
    ENABLED(1),
    COUNTERFACTUAL(2);


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f10385e;

    n(int i7) {
        this.f10385e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f10385e;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f10385e);
    }
}
