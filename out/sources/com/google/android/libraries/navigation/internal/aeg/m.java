package com.google.android.libraries.navigation.internal.aeg;

/* JADX INFO: loaded from: classes4.dex */
public enum m implements com.google.android.libraries.navigation.internal.adh.bm {
    PNG(0),
    GIF(1),
    JPEG(2),
    CJPEG(3);


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18058e;

    m(int i7) {
        this.f18058e = i7;
    }

    public static m b(int i7) {
        if (i7 == 0) {
            return PNG;
        }
        if (i7 == 1) {
            return GIF;
        }
        if (i7 == 2) {
            return JPEG;
        }
        if (i7 != 3) {
            return null;
        }
        return CJPEG;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f18058e;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f18058e);
    }
}
