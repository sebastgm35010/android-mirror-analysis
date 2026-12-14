package com.google.android.libraries.navigation.internal.aar;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8221f;

    public e(@NonNull String str, int i7, int i8, int i9, int i10, int i11) {
        super(str, i7, i8, i9);
        this.f8220e = i10;
        this.f8221f = i11;
    }

    @Override // com.google.android.libraries.navigation.internal.aar.d
    public final String toString() {
        return String.format("TileKey[%s@x%s,y%s,z%s]:[W%s,H%s]px", this.f8216a, Integer.valueOf(this.f8217b), Integer.valueOf(this.f8218c), Integer.valueOf(this.f8219d), Integer.valueOf(this.f8220e), Integer.valueOf(this.f8221f));
    }
}
