package net.easyconn.carman.utils;

import android.app.Application;
import android.graphics.Point;

/* JADX INFO: loaded from: classes8.dex */
public class DisplayUtils {
    private static final String TAG = "DisplayUtils";
    private static int dpi = -1;

    public static int getDpi() {
        int i7;
        int iF;
        String strT;
        int iHeight;
        int i8 = dpi;
        if (i8 != -1) {
            return i8;
        }
        Application applicationA = net.easyconn.carman.common.base.x.a();
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(applicationA).m();
        net.easyconn.carman.sdk_communication.f0 f0VarO = net.easyconn.carman.sdk_communication.h0.k(applicationA).o();
        Protocol.ReqConfigCapture reqConfigCaptureA = net.easyconn.carman.common.base.o0.z().A();
        boolean zP = false;
        if (reqConfigCaptureA != null) {
            Point cacheVideoSize = reqConfigCaptureA.getCacheVideoSize();
            iF = cacheVideoSize.x;
            i7 = cacheVideoSize.y;
        } else if (f0VarO.n()) {
            int iE = f0VarO.E();
            iF = f0VarO.F();
            i7 = iE;
        } else {
            i7 = 0;
            iF = 0;
        }
        Point point = new Point(iF, i7);
        int iMax = Math.max(point.x, point.y);
        int iMin = Math.min(point.x, point.y);
        if (b0VarM.M() != null) {
            zP = b0VarM.M().p();
            iHeight = b0VarM.M().u();
            strT = b0VarM.M().t();
        } else {
            strT = "";
            iHeight = 0;
        }
        boolean zIsMirrorLand = OrientationManager.get().isMirrorLand();
        if (!zP || iHeight <= 0) {
            int iK = net.easyconn.carman.common.base.f1.k(strT, iMin, iMax, zIsMirrorLand);
            if (iHeight <= 0 || Math.abs(iK - iHeight) / iK > 0.2f) {
                iHeight = iK;
            }
        } else {
            EncodeQuality encodeQualityW = net.easyconn.carman.common.base.o0.z().w();
            if (encodeQualityW == EncodeQuality.LOW) {
                iHeight = (encodeQualityW.height() * iHeight) / EncodeQuality.MIDDLE.height();
            }
        }
        L.d(TAG, "finalDpi = " + iHeight);
        return iHeight;
    }

    public static void reset() {
        dpi = -1;
        L.d(TAG, "reset");
    }
}
