package com.google.android.libraries.navigation.internal.p002do;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float[] f23119a = new float[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f23120b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f23121c = false;

    public final boolean a(float[] fArr) {
        boolean z6 = false;
        for (int i7 = 0; i7 < fArr.length; i7++) {
            float f7 = fArr[i7];
            z6 |= !(f7 <= 0.0f);
            if (f7 % 1.0f != 0.0f) {
                this.f23121c = true;
            }
        }
        if (this.f23120b && Arrays.equals(fArr, this.f23119a) && z6 && this.f23121c) {
            return true;
        }
        this.f23119a = fArr;
        this.f23120b = true;
        return false;
    }
}
