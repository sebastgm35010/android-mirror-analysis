package com.huawei.hms.scankit;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.RemoteException;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.hmsscankit.api.IRemoteFrameDecoderDelegate;

/* JADX INFO: loaded from: classes5.dex */
public class t extends IRemoteFrameDecoderDelegate.Stub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile t f44671a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Point f44672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f44673c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Rect f44674d;

    private t() {
    }

    public static t a() {
        return f44671a;
    }

    public synchronized Rect b(int i7, int i8) {
        try {
            Rect rect = new Rect(a(i7, i8));
            Point point = new Point(i7, i8);
            Point point2 = this.f44672b;
            if (point2 == null) {
                return null;
            }
            int i9 = point2.x;
            int i10 = point2.y;
            if (i9 < i10) {
                int i11 = rect.left;
                int i12 = point.y;
                rect.left = (i11 * i12) / i9;
                rect.right = (rect.right * i12) / i9;
                int i13 = rect.top;
                int i14 = point.x;
                rect.top = (i13 * i14) / i10;
                rect.bottom = (rect.bottom * i14) / i10;
            } else {
                int i15 = rect.top;
                int i16 = point.y;
                rect.top = (i15 * i16) / i10;
                rect.bottom = (rect.bottom * i16) / i10;
                int i17 = rect.left;
                int i18 = point.x;
                rect.left = (i17 * i18) / i9;
                rect.right = (rect.right * i18) / i9;
            }
            return rect;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteFrameDecoderDelegate
    public com.huawei.hms.scankit.aiscan.common.x[] decode(byte[] bArr, int i7, int i8, int i9, int i10, IObjectWrapper iObjectWrapper) throws RemoteException {
        if (iObjectWrapper != null && (ObjectWrapper.unwrap(iObjectWrapper) instanceof Bundle)) {
            Bundle bundle = (Bundle) ObjectWrapper.unwrap(iObjectWrapper);
            this.f44672b = (Point) bundle.getParcelable("Screen");
            this.f44674d = (Rect) bundle.getParcelable("Rect");
        }
        if (this.f44674d == null) {
            this.f44674d = new Rect(-1, -1, -1, -1);
        }
        if (this.f44672b == null) {
            this.f44672b = new Point(1080, 1920);
        }
        com.huawei.hms.scankit.aiscan.common.r rVarA = a(bArr, i7, i8, i9);
        byte[] bArrB = rVarA.b();
        E e7 = new E(rVarA.c(), rVarA.a(), i10);
        int i11 = this.f44673c;
        this.f44673c = i11 + 1;
        return l.b(bArrB, e7.a(i11));
    }

    private com.huawei.hms.scankit.aiscan.common.r a(byte[] bArr, int i7, int i8, int i9) {
        if (i9 == 0) {
            byte[] bArr2 = new byte[bArr.length];
            for (int i10 = 0; i10 < i8; i10++) {
                for (int i11 = 0; i11 < i7; i11++) {
                    bArr2[(((i11 * i8) + i8) - i10) - 1] = bArr[(i10 * i7) + i11];
                }
            }
            return a(bArr2, i8, i7);
        }
        if (i9 == 2) {
            byte[] bArr3 = new byte[bArr.length];
            for (int i12 = 0; i12 < i8; i12++) {
                for (int i13 = 0; i13 < i7; i13++) {
                    bArr3[(((i7 - 1) - i13) * i8) + i12] = bArr[(i12 * i7) + i13];
                }
            }
            return a(bArr3, i8, i7);
        }
        if (i9 != 3) {
            return a(bArr, i7, i8);
        }
        byte[] bArr4 = new byte[bArr.length];
        for (int i14 = 0; i14 < i8; i14++) {
            for (int i15 = 0; i15 < i7; i15++) {
                bArr4[(((((i8 - 1) - i14) * i7) + i7) - 1) - i15] = bArr[(i14 * i7) + i15];
            }
        }
        return a(bArr4, i7, i8);
    }

    public synchronized Rect a(int i7, int i8) {
        int iMin;
        int i9;
        int i10;
        iMin = Math.min(i7, i8);
        i9 = (i7 - iMin) / 2;
        i10 = (i8 - iMin) / 2;
        return new Rect(i9, i10, i9 + iMin, iMin + i10);
    }

    public com.huawei.hms.scankit.aiscan.common.r a(byte[] bArr, int i7, int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        if (b(i7, i8) == null) {
            return null;
        }
        int iMin = (int) (((double) Math.min(i7, i8)) * 0.8d);
        int i17 = (i7 - iMin) / 2;
        int i18 = (i8 - iMin) / 2;
        Rect rect = this.f44674d;
        if (rect == null) {
            i9 = i17;
            i10 = iMin;
        } else {
            if (rect.left == -1 && rect.right == -1 && rect.top == -1 && rect.bottom == -1) {
                iMin = (int) (((double) i7) * 0.85d);
                i17 = (i7 - iMin) / 2;
                double d7 = i8;
                i16 = (int) (0.8d * d7);
                i18 = (int) (d7 * 0.1d);
            } else {
                iMin = (int) (((double) Math.min(i7, i8)) * 0.9d);
                i17 = (i7 - iMin) / 2;
                Rect rect2 = this.f44674d;
                Rect rect3 = new Rect(rect2.left, rect2.top, rect2.right, rect2.bottom);
                int iMax = Math.max(i7, i8);
                Point point = this.f44672b;
                if (point != null) {
                    i15 = point.x;
                    i14 = point.y;
                } else {
                    i14 = iMax;
                    i15 = i14;
                }
                float fMax = iMax / Math.max(i15, i14);
                Rect rect4 = this.f44674d;
                int i19 = (int) (rect4.top * fMax);
                rect3.top = i19;
                int i20 = (int) (rect4.bottom * fMax);
                rect3.bottom = i20;
                float f7 = i8 / 14.0f;
                if (i19 > f7) {
                    i19 -= (int) f7;
                }
                i18 = i19 < 0 ? 0 : i19;
                i16 = i20 - i18;
                if (i18 + i16 > i8) {
                    i18 = (i8 - iMin) / 2;
                    i9 = i17;
                    i10 = iMin;
                }
            }
            int i21 = i17;
            i10 = iMin;
            iMin = i16;
            i9 = i21;
        }
        com.huawei.hms.scankit.util.a.a("ScanSize", "top:" + i18 + "scanSizeHeight" + iMin + "mHeight:" + i8);
        if (i8 < i18 + iMin) {
            i11 = i8;
            i12 = 0;
        } else {
            i11 = iMin;
            i12 = i18;
        }
        if (i7 < i9 + i10) {
            i13 = i7;
            i9 = 0;
        } else {
            i13 = i10;
        }
        return new com.huawei.hms.scankit.aiscan.common.r(bArr, i7, i8, i9, i12, i13, i11, false);
    }
}
