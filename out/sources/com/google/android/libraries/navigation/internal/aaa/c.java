package com.google.android.libraries.navigation.internal.aaa;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.InputDeviceCompat;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.HashMap;
import java.util.Map;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[][] f6020a = {new byte[]{16, 11, 12, 14, 12, 10, 16, 14, 13, 14, 18, 17, 16, 19, 24, 40, Ascii.SUB, 24, 22, 22, 24, 49, 35, 37, Ascii.GS, 40, 58, 51, 61, 60, 57, 51, 56, 55, SignedBytes.MAX_POWER_OF_TWO, 72, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_NO_IDENTD, 78, SignedBytes.MAX_POWER_OF_TWO, 68, 87, 69, 55, 56, 80, 109, 81, 87, 95, 98, 103, 104, 103, 62, 77, 113, 121, 112, 100, 120, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_NO_IDENTD, 101, 103, 99}, new byte[]{17, 18, 18, 24, 21, 24, 47, Ascii.SUB, Ascii.SUB, 47, 99, 66, 56, 66, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99, 99}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f6021b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f6022c = {-1, 1677721601, 838860801, 559240577, 419430401, 335544321, 279620289, 239674513, 209715201, 186413505, 167772161, 152520145, 139810145, 129055513, 119837257, 111848105, 104857601, 98689505, 93206753, 88301137, 83886081, 79891505, 76260073, 72944417, 69905073, 67108865, 64527757, 62137837, 59918629, 57852473, 55924053, 54120053, 52428801, 50840049, 49344753, 47934905, 46603377, 45343829, 44150569, 43018505, 41943041, 40920041, 39945753, 39016781, 38130037, 37282705, 36472209, 35696205, 34952537, 34239217, InputDeviceCompat.SOURCE_HDMI, 32883345, 32212257, 31541169, 30870077, 30198989, 29527901, 28856813, 28185725, 27514637, 26843545, 26172457, 25501369, 24830281, 24159193, 23488105, 22817013, 22145925, 21474837, 20803749, 20132661, 19461573, 18790481, 18119393, 17448305, 16777217, 16106129, 15435041, 14763953, 14092861, 13421773, 12750685, 12079597, 11408509, 10737421, 10066329, 9395241, 8724153, 8053065, 7381977, 6710889, 6039797, 5368709, 4697621, 4026533, 3355445, 2684357, 2013265, 1342177, 671089, 1};

    public static synchronized byte[] a(int i7, int i8, int i9) {
        byte[] bArr;
        int iMin;
        try {
            int i10 = (i7 * 154) + (i9 * 77) + (i8 - 24);
            bArr = (byte[]) f6021b.get(Integer.valueOf(i10));
            if (bArr == null) {
                byte[] bArr2 = new byte[64];
                byte[] bArr3 = f6020a[i7];
                for (int i11 = 0; i11 < 64; i11++) {
                    int i12 = 255;
                    int i13 = bArr3[i11] & 255;
                    if (i9 != 0) {
                        iMin = ((i13 * (i8 < 50 ? Math.min(5000 / i8, 5000) : Math.max(200 - (i8 + i8), 0))) + 50) / 100;
                    } else if (i13 != 99) {
                        iMin = (int) ((((((long) i13) * ((long) f6022c[i8])) / 16777216) + 1) / 2);
                    } else if (i8 == 36) {
                        iMin = 138;
                    } else {
                        i13 = 99;
                        iMin = (int) ((((((long) i13) * ((long) f6022c[i8])) / 16777216) + 1) / 2);
                    }
                    if (iMin <= 0) {
                        i12 = 1;
                    } else if (iMin <= 255) {
                        i12 = iMin;
                    }
                    bArr2[i11] = (byte) i12;
                }
                f6021b.put(Integer.valueOf(i10), bArr2);
                bArr = bArr2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return bArr;
    }

    public static byte[] b(byte[] bArr, int i7, int i8) {
        byte b7 = bArr[i7];
        if (b7 == -1) {
            if (bArr[i7 + 1] == -40) {
                byte[] bArr2 = new byte[i8];
                System.arraycopy(bArr, i7, bArr2, 0, i8);
                return bArr2;
            }
        } else if (b7 == 67 && bArr[i7 + 1] == 74 && bArr[i7 + 2] == 80 && bArr[i7 + 3] == 71) {
            int i9 = bArr[i7 + 4] & 255;
            int i10 = bArr[i7 + 5] & 255;
            int i11 = bArr[i7 + 6] & 255;
            int i12 = bArr[i7 + 7] & 255;
            int i13 = bArr[i7 + 8] & 255;
            int i14 = bArr[i7 + 9] & 255;
            int i15 = bArr[i7 + 10] & 255;
            try {
                a.b(i9);
                int i16 = (i12 << 8) | i13;
                int i17 = (i10 << 8) | i11;
                int i18 = i8 + TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR_ID;
                byte[] bArr3 = new byte[i18];
                b bVar = new b(i9, i17, i16, i14, i15);
                int i19 = i7 + 11;
                int i20 = i8 - 11;
                int i21 = bVar.f6015a;
                int i22 = bVar.f6016b;
                int i23 = bVar.f6017c;
                int i24 = bVar.f6018d;
                int i25 = bVar.f6019e;
                if (i21 != 0) {
                    throw new IllegalArgumentException("variant");
                }
                a.b(0);
                System.arraycopy(bArr, i19, bArr3, 623, i20);
                if (i24 < 24 || i24 > 100) {
                    throw new IllegalArgumentException("quality");
                }
                if (i25 != 0) {
                    i25 = 1;
                }
                if (i18 < 623) {
                    throw new ArrayIndexOutOfBoundsException("dest");
                }
                System.arraycopy(a.f6014a, 0, bArr3, 0, 623);
                bArr3[163] = (byte) (i23 >> 8);
                bArr3[164] = (byte) (i23 & 255);
                bArr3[165] = (byte) (i22 >> 8);
                bArr3[166] = (byte) (i22 & 255);
                if (i24 != 75) {
                    a.a(bArr3, 25, 0, i24, i25);
                    a.a(bArr3, 94, 1, i24, i25);
                }
                return bArr3;
            } catch (IllegalArgumentException unused) {
                throw new UnsupportedOperationException(com.google.android.libraries.navigation.internal.b.b.b(i9, "Unknown variant "));
            }
        }
        throw new UnsupportedOperationException("Input is not in compact JPEG format");
    }
}
