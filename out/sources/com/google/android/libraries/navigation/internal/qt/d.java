package com.google.android.libraries.navigation.internal.qt;

import com.mapbox.search.result.SearchAddress;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f33887a;

    public d() {
        this.f33887a = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            return Arrays.equals(((d) obj).f33887a, this.f33887a);
        }
        return false;
    }

    public final String toString() {
        float[] fArr = this.f33887a;
        return "[" + fArr[0] + SearchAddress.SEPARATOR + fArr[1] + SearchAddress.SEPARATOR + fArr[2] + "]";
    }

    public d(d dVar) {
        this.f33887a = new float[]{fArr[0], fArr[1], fArr[2], 0.0f};
        float[] fArr = dVar.f33887a;
    }

    public d(byte[] bArr) {
        this.f33887a = new float[]{0.0f, 0.0f, 1.0f, 0.0f};
    }
}
