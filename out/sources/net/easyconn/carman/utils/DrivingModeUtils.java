package net.easyconn.carman.utils;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class DrivingModeUtils {
    private static final String TAG = "DrivingModeUtils";
    public static boolean isOpen;

    @Nullable
    private static String mFrom;

    public static h4.f.a getDrivingMode(Context context) {
        h4.f.a aVarQ = net.easyconn.carman.sdk_communication.h0.k(context).m().Q();
        if (aVarQ == h4.f.a.Undefine) {
            return SpUtil.getInt(context, "sp_driving_mode", 0) == 1 ? h4.f.a.OPen : h4.f.a.Close;
        }
        return aVarQ;
    }

    public static boolean isDrivingMOde(Context context) {
        return getDrivingMode(context) == h4.f.a.OPen;
    }

    public static boolean isSupportCancelShade(Context context) {
        return OverSeaHelper.isCancelMask(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$openDrivingMode$0() {
        net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.cannot_use_driving_close);
    }

    public static void openDrivingMode(Context context) {
        L.d(TAG, "openDrivingMode");
        if (skipCheckCloseApp()) {
            return;
        }
        if (OverSeaHelper.getInstance().getCanControlAndThrowing(context).contains(mFrom)) {
            L.d(TAG, "mirror from white app: " + mFrom);
            return;
        }
        boolean zT = net.easyconn.carman.common.base.o0.z().T();
        L.d(TAG, "openDrivingMode, true mirror: " + zT);
        if (zT) {
            net.easyconn.carman.common.base.o0.z().C0(false);
            l2.g.p(context);
            net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.utils.u
                @Override // java.lang.Runnable
                public final void run() {
                    DrivingModeUtils.lambda$openDrivingMode$0();
                }
            }, 1000L);
            mFrom = null;
        }
    }

    public static void setMirrorFrom(@Nullable String str) {
        if (skipCheckCloseApp()) {
            mFrom = null;
        } else {
            mFrom = str;
        }
    }

    private static boolean skipCheckCloseApp() {
        return net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().g0() || net.easyconn.carman.common.base.z1.A().p();
    }
}
