package com.google.android.libraries.navigation.internal.pp;

import com.google.android.libraries.navigation.internal.ps.ai;
import com.google.android.libraries.navigation.internal.ps.bm;
import com.google.android.libraries.navigation.internal.ps.bn;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f32279a = new int[29];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f32280b;

    public a(bn bnVar, boolean z6) {
        int i7 = 16;
        if (z6) {
            for (int i8 = 0; i8 <= 22; i8++) {
                ai aiVarF = bnVar.f(i8);
                int[] iArr = this.f32279a;
                iArr[i8] = aiVarF.f32382j;
                int i9 = (i8 / 4) + 23;
                iArr[i9] = ((true != aiVarF.f32376d ? 255 : 0) << i7) | iArr[i9];
                i7 -= 8;
                if (i7 < 0) {
                    i7 = 24;
                }
            }
        } else {
            for (int i10 = 0; i10 <= 22; i10++) {
                ai aiVarF2 = bnVar.f(i10);
                bm[] bmVarArr = aiVarF2.f32386n;
                if (bmVarArr.length > 0) {
                    this.f32279a[i10] = bmVarArr[0].f32541b;
                } else {
                    this.f32279a[i10] = 0;
                }
                int[] iArr2 = this.f32279a;
                int i11 = (i10 / 4) + 23;
                iArr2[i11] = ((true != aiVarF2.f32377e ? 255 : 0) << i7) | iArr2[i11];
                i7 -= 8;
                if (i7 < 0) {
                    i7 = 24;
                }
            }
        }
        this.f32280b = Arrays.hashCode(this.f32279a);
    }

    public static int a(int i7, int i8, int i9) {
        return ((char) i7) | ((i8 & 255) << 16) | ((i9 & 255) << 24);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return Arrays.equals(this.f32279a, ((a) obj).f32279a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f32280b;
    }
}
