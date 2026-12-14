package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public enum el implements com.google.android.libraries.navigation.internal.adh.bm {
    SUBTITLE_ANNOTATE_UNKNOWN(0),
    SUBTITLE_ANNOTATE_AFTER_LAST_ELEMENT(1);


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f11904d;

    el(int i7) {
        this.f11904d = i7;
    }

    public static el b(int i7) {
        if (i7 == 0) {
            return SUBTITLE_ANNOTATE_UNKNOWN;
        }
        if (i7 != 1) {
            return null;
        }
        return SUBTITLE_ANNOTATE_AFTER_LAST_ELEMENT;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f11904d;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f11904d);
    }
}
