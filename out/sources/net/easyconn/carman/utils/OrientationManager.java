package net.easyconn.carman.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;

/* JADX INFO: loaded from: classes8.dex */
public class OrientationManager {
    public static final int MIRROR_SCREEN_TYPE_OF_LAND_DEFAULT = 0;
    public static final int MIRROR_SCREEN_TYPE_OF_LAND_SQUARE = 2;
    public static final int MIRROR_SCREEN_TYPE_OF_LAND_WIDE = 1;
    public static final int MIRROR_SCREEN_TYPE_OF_PORT_DEFAULT = 3;
    public static final int MIRROR_SCREEN_TYPE_OF_PORT_SQUARE = 4;
    private static OrientationManager mInstance;
    private int mirrorHeight;
    private int mirrorOrientation = 0;
    private float mirrorRatio;
    private int mirrorWidth;

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface MirrorScreenType {
    }

    private OrientationManager() {
    }

    public static Point calculateHomeCardGrid(boolean z6, int i7, int i8) {
        Point point = new Point();
        if (!z6) {
            float f7 = i7 / i8;
            if (f7 >= 1.3f) {
                point.x = 3;
                point.y = 4;
            } else if (f7 > 1.1d) {
                point.x = 4;
                point.y = 4;
            } else {
                point.x = 4;
                point.y = 3;
            }
        } else if (i7 / i8 >= 2.2f) {
            point.x = 5;
            point.y = 2;
        } else {
            point.x = 4;
            point.y = 2;
        }
        return point;
    }

    public static int calculateHomeCardSize(boolean z6, int i7, int i8) {
        if (!z6) {
            float f7 = i8 / i7;
            if (f7 > 0.5f) {
                return f7 <= 0.85f ? 4 : 3;
            }
        }
        float f8 = i7 / i8;
        if (f8 > 1.4f) {
            if (f8 > 1.9f) {
                return f8 <= 2.2f ? 5 : 6;
            }
        }
    }

    public static int calculateMirrorOrientation(int i7, int i8, int i9) {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM;
        int iC;
        L.d("OrientationManager", String.format("getVirtualDisplayOrientation() width:%s height:%s displayId:%s", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9)));
        Protocol.ReqConfigCapture reqConfigCaptureB = net.easyconn.carman.common.base.o0.z().B(i9);
        if (reqConfigCaptureB != null && reqConfigCaptureB.getOrientation() != 0) {
            int orientation = reqConfigCaptureB.getOrientation();
            if (orientation == 1 || orientation == 3) {
                return 1;
            }
            if (orientation == 2 || orientation == 4) {
                return 2;
            }
        }
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
        if (!b0VarM.n() || (ecp_c2p_client_infoM = b0VarM.M()) == null || (iC = ecp_c2p_client_infoM.C()) == 0) {
            return i7 > i8 ? 1 : 2;
        }
        return iC;
    }

    public static String formatMirrorOrientation(int i7) {
        if (i7 == 0) {
            return GrsBaseInfo.CountryCodeSource.UNKNOWN;
        }
        if (i7 == 1) {
            return "LAND";
        }
        return i7 == 2 ? "PORT" : Integer.toString(i7);
    }

    public static OrientationManager get() {
        if (mInstance == null) {
            synchronized (OrientationManager.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new OrientationManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    private boolean isMirrorPort() {
        return !isMirrorLand();
    }

    @Deprecated
    public static boolean isScreenCircle() {
        Protocol.ReqConfigCapture reqConfigCaptureA = net.easyconn.carman.common.base.o0.z().A();
        if (reqConfigCaptureA != null && reqConfigCaptureA.getOrientation() != 0) {
            L.d("OrientationManager", "isScreenCircle 01 " + reqConfigCaptureA.getScreenShape());
            return reqConfigCaptureA.getScreenShape() == 2;
        }
        Protocol.ViewAreaConfig viewAreaConfigD = net.easyconn.carman.common.base.o0.z().D();
        if (viewAreaConfigD != null && viewAreaConfigD.getScreenPhysicsSize() != null) {
            L.d("OrientationManager", "isScreenCircle 02 ");
            return !viewAreaConfigD.calShowNorMode(viewAreaConfigD.getScreenPhysicsSize(), viewAreaConfigD.getMirrorFeature(), viewAreaConfigD.getSafeArea());
        }
        ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().M();
        L.d("OrientationManager", "isScreenCircle 03 ");
        return ecp_c2p_client_infoM != null && ecp_c2p_client_infoM.B() == 2;
    }

    public static boolean isSimpleLayout() {
        boolean z6;
        Protocol.ViewAreaConfig viewAreaConfigD;
        Protocol.ReqConfigCapture reqConfigCaptureA = net.easyconn.carman.common.base.o0.z().A();
        if (reqConfigCaptureA == null || reqConfigCaptureA.getOrientation() == 0) {
            z6 = false;
        } else {
            z6 = reqConfigCaptureA.getScreenShape() == 2;
            L.d("OrientationManager", "isSimpleLayout 01是否是圆形仪表: " + z6);
        }
        if (!z6 && (viewAreaConfigD = net.easyconn.carman.common.base.o0.z().D()) != null && viewAreaConfigD.getScreenPhysicsSize() != null) {
            z6 = !viewAreaConfigD.calShowNorMode(viewAreaConfigD.getScreenPhysicsSize(), viewAreaConfigD.getMirrorFeature(), viewAreaConfigD.getSafeArea());
            L.d("OrientationManager", "isSimpleLayout 02根据配置来计算是否是简易布局: " + z6);
        }
        if (!z6) {
            ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().M();
            boolean z7 = ecp_c2p_client_infoM != null && ecp_c2p_client_infoM.B() == 2;
            L.d("OrientationManager", "isSimpleLayout 03是否是圆形仪表: " + z7);
            z6 = z7;
        }
        if (!net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).q()) {
            return z6;
        }
        boolean zN = net.easyconn.carman.common.base.s.i().n();
        L.d("OrientationManager", "mcu lite isSimpleLayout: " + zN);
        return zN;
    }

    public int getMirrorHeight() {
        return this.mirrorHeight;
    }

    public int getMirrorOrientation() {
        return this.mirrorOrientation;
    }

    public float getMirrorRatio() {
        return this.mirrorRatio;
    }

    @MirrorScreenType
    public int getMirrorScreenType() {
        int mirrorScreenType = getMirrorScreenType(null);
        L.d("OrientationManager", "getMirrorScreenType: " + mirrorScreenType);
        return mirrorScreenType;
    }

    public int getMirrorWidth() {
        return this.mirrorWidth;
    }

    public boolean isLand(Context context) {
        boolean z6 = !isPort(context);
        L.d("OrientationManager", "isLand: " + z6);
        return z6;
    }

    public boolean isMirrorLand() {
        return BuildConfigBridge.getImpl().isLHU() || 1 == this.mirrorOrientation;
    }

    public boolean isPort(Context context) {
        if (context instanceof Activity) {
            return true;
        }
        return isMirrorPort();
    }

    public boolean isSafeAreaPort(Context context) {
        List<Protocol.ViewArea> viewAreas;
        Protocol.ViewArea viewArea;
        Protocol.ReqConfigCapture reqConfigCaptureA = net.easyconn.carman.common.base.o0.z().A();
        if (reqConfigCaptureA == null) {
            return get().isPort(context);
        }
        int deviceWidth = reqConfigCaptureA.getDeviceWidth();
        int deviceHeight = reqConfigCaptureA.getDeviceHeight();
        Protocol.ViewAreaConfig viewAreaConfigD = net.easyconn.carman.common.base.o0.z().D();
        if (viewAreaConfigD != null && (viewAreas = viewAreaConfigD.getViewAreas()) != null && (viewArea = viewAreas.get(0)) != null) {
            deviceWidth = viewArea.getWidth();
            deviceHeight = viewArea.getHeight();
            Protocol.ViewArea safeArea = viewArea.getSafeArea();
            if (safeArea != null) {
                deviceWidth = safeArea.getWidth();
                deviceHeight = safeArea.getHeight();
            }
        }
        return (((float) deviceHeight) * 1.0f) / ((float) deviceWidth) > 1.0f;
    }

    public void setMirrorOrientation(int i7, String str) {
        this.mirrorOrientation = i7;
        L.d("OrientationManager", String.format("setMirrorOrientation() mirrorOrientation:%s from:%s", formatMirrorOrientation(i7), str));
    }

    public void setMirrorSize(int i7, int i8) {
        this.mirrorWidth = i7;
        this.mirrorHeight = i8;
        this.mirrorRatio = i7 / i8;
    }

    @MirrorScreenType
    public int getMirrorScreenType(@Nullable Context context) {
        if (context instanceof Activity) {
            return 3;
        }
        float f7 = this.mirrorWidth;
        float f8 = this.mirrorHeight;
        if (f7 <= 0.0f || f8 <= 0.0f) {
            return 0;
        }
        float f9 = f7 / f8;
        if (!isMirrorLand()) {
            return f9 > 0.84f ? 4 : 3;
        }
        if (f9 >= 2.2f) {
            return 1;
        }
        return f9 > 1.33f ? 0 : 2;
    }
}
