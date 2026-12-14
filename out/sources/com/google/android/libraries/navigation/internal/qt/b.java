package com.google.android.libraries.navigation.internal.qt;

import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f33884a = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};

    public final void a(int i7, int i8, float f7) {
        this.f33884a[(i7 * 3) + i8] = f7;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i7 = 0; i7 < 9; i7 += 3) {
            float[] fArr = this.f33884a;
            sb.append(fArr[i7] + SearchAddress.SEPARATOR + fArr[i7 + 1] + SearchAddress.SEPARATOR + fArr[i7 + 2] + "\n");
        }
        return sb.toString();
    }
}
