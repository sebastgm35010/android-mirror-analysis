package com.huawei.hms.scankit;

import android.graphics.Bitmap;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.p.C0593ib;
import com.huawei.hms.scankit.p.Fb;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile D f43590a;

    public static D a() {
        if (f43590a == null) {
            synchronized (D.class) {
                try {
                    if (f43590a == null) {
                        f43590a = new D();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f43590a;
    }

    public HmsScan[] b(Bitmap bitmap, int i7, boolean z6, C0593ib c0593ib) {
        C0593ib.a aVarA;
        if (c0593ib != null) {
            c0593ib.a("single");
            aVarA = c0593ib.a(z6, bitmap.getHeight() * bitmap.getWidth());
            if (bitmap.getHeight() < 30 || bitmap.getWidth() < 30) {
                aVarA.a(-1005);
            }
        } else {
            aVarA = null;
        }
        HmsScan[] hmsScanArrA = Fb.a(l.b(bitmap, new E(i7, z6)));
        if (c0593ib != null) {
            c0593ib.a(hmsScanArrA, aVarA);
        }
        return hmsScanArrA;
    }

    public HmsScan[] a(Bitmap bitmap, int i7, boolean z6, C0593ib c0593ib) {
        C0593ib.a aVarA;
        if (c0593ib != null) {
            c0593ib.a("multi");
            aVarA = c0593ib.a(z6, bitmap.getHeight() * bitmap.getWidth());
            if (bitmap.getHeight() < 30 || bitmap.getWidth() < 30) {
                aVarA.a(-1005);
            }
        } else {
            aVarA = null;
        }
        HmsScan[] hmsScanArrA = Fb.a(l.a(bitmap, new E(i7, z6)));
        if (c0593ib != null) {
            c0593ib.a(hmsScanArrA, aVarA);
        }
        return hmsScanArrA;
    }

    public HmsScan[] a(ByteBuffer byteBuffer, int i7, int i8, int i9, boolean z6, C0593ib c0593ib) {
        C0593ib.a aVarA;
        if (c0593ib != null) {
            c0593ib.a("multi");
            int i10 = i8 * i7;
            aVarA = c0593ib.a(z6, i10);
            if (i7 >= 30 && i8 >= 30) {
                if (byteBuffer.array().length < i10) {
                    aVarA.a(-1008);
                }
            } else {
                aVarA.a(-1007);
            }
        } else {
            aVarA = null;
        }
        HmsScan[] hmsScanArrA = Fb.a(l.a(byteBuffer, new E(i7, i8, i9, true, z6)));
        if (c0593ib != null) {
            c0593ib.a(hmsScanArrA, aVarA);
        }
        return hmsScanArrA;
    }
}
