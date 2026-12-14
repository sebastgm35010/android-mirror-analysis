package com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl;

import com.google.android.libraries.navigation.internal.ps.ai;
import com.google.android.libraries.navigation.internal.ps.bm;
import com.google.android.libraries.navigation.internal.ps.bn;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f3855a = i.f3921d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f3856i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final byte[] f3857j;

    public a(float f7, int i7, boolean z6) {
        super(f7, i7, z6);
        this.f3856i = new byte[64];
        this.f3857j = new byte[64];
        for (int i8 = 0; i8 < 64; i8++) {
            this.f3856i[i8] = -1;
        }
    }

    public final byte[] a(int i7) {
        byte[] bArr;
        byte[] bArr2 = new byte[2048];
        for (int i8 = 0; i8 < this.f3935c.size() && i8 < 8; i8++) {
            ai aiVarF = ((bn) this.f3935c.get(i8)).f(i7);
            for (int i9 = 0; i9 < d(aiVarF) && i9 < 4; i9++) {
                bm bmVarF = f(aiVarF, i9);
                int[] iArr = bmVarF.f32544e;
                if (iArr.length == 0) {
                    bArr = this.f3856i;
                } else {
                    byte[] bArr3 = new byte[64];
                    int i10 = bmVarF.f32545f;
                    int i11 = bmVarF.f32546g;
                    while (i10 / i11 > 64) {
                        i11 += i11;
                    }
                    int i12 = 0;
                    for (int i13 = 0; i13 < iArr.length; i13++) {
                        byte[] bArr4 = (i13 & 1) == 0 ? this.f3856i : this.f3857j;
                        int i14 = iArr[i13] / i11;
                        System.arraycopy(bArr4, 0, bArr3, i12, i14);
                        i12 += i14;
                    }
                    if (i12 != 64) {
                        bArr3[i12] = bArr3[0];
                        bArr3[63] = bArr3[i12 - 1];
                    }
                    bArr = bArr3;
                }
                System.arraycopy(bArr, 0, bArr2, ((i8 * 4) + i9) * 64, 64);
            }
        }
        return bArr2;
    }

    public final byte[] b() {
        byte[] bArr = new byte[f3855a * 384];
        int i7 = 0;
        while (i7 < this.f3935c.size() && i7 < 8) {
            for (int i8 = 0; i8 < 22; i8++) {
                ai aiVarF = ((bn) this.f3935c.get(i7)).f(i8);
                ai aiVarF2 = i7 < this.f3936d.size() ? ((bn) this.f3936d.get(i7)).f(i8) : ai.f32375c;
                for (int i9 = 0; i9 < d(aiVarF) && i9 < 4; i9++) {
                    bm bmVarF = f(aiVarF, i9);
                    int i10 = bmVarF.f32541b;
                    int i11 = bmVarF.f32542c;
                    int i12 = f(aiVarF2, i9).f32541b;
                    int i13 = ((i7 * 4) + i9) * 3;
                    int i14 = f3855a;
                    int i15 = ((i13 * i14) + i8) * 4;
                    int i16 = (((i13 + 1) * i14) + i8) * 4;
                    int i17 = (((i13 + 2) * i14) + i8) * 4;
                    bArr[i15] = (byte) ((i10 >> 16) & 255);
                    bArr[i15 + 1] = (byte) ((i10 >> 8) & 255);
                    bArr[i15 + 2] = (byte) (i10 & 255);
                    bArr[i15 + 3] = (byte) ((i10 >> 24) & 255);
                    bArr[i16] = (byte) ((i11 >> 16) & 255);
                    bArr[i16 + 1] = (byte) ((i11 >> 8) & 255);
                    bArr[i16 + 2] = (byte) (i11 & 255);
                    bArr[i16 + 3] = (byte) ((i11 >> 24) & 255);
                    bArr[i17] = (byte) ((i12 >> 16) & 255);
                    bArr[i17 + 1] = (byte) ((i12 >> 8) & 255);
                    bArr[i17 + 2] = (byte) (i12 & 255);
                    bArr[i17 + 3] = (byte) ((i12 >> 24) & 255);
                }
            }
            i7++;
        }
        return bArr;
    }
}
