package com.google.android.libraries.navigation.internal.abf;

import com.google.android.libraries.navigation.internal.adh.bm;
import com.google.android.libraries.navigation.internal.adh.bn;

/* JADX INFO: loaded from: classes4.dex */
public enum c implements bm {
    DECORATION_RELEVANCE_STATE_UNSPECIFIED(0),
    UPCOMING(1),
    IN_RANGE(2),
    PASSED(3);


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final bn f10418e = new bn() { // from class: com.google.android.libraries.navigation.internal.abf.a
        @Override // com.google.android.libraries.navigation.internal.adh.bn
        public final /* synthetic */ bm a(int i7) {
            return c.b(i7);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10420f;

    c(int i7) {
        this.f10420f = i7;
    }

    public static c b(int i7) {
        if (i7 == 0) {
            return DECORATION_RELEVANCE_STATE_UNSPECIFIED;
        }
        if (i7 == 1) {
            return UPCOMING;
        }
        if (i7 == 2) {
            return IN_RANGE;
        }
        if (i7 != 3) {
            return null;
        }
        return PASSED;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f10420f;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f10420f);
    }
}
