package h1;

import android.content.Context;
import android.os.Build;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OverSeaHelper;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    public static void a(Context context) {
        if (Config.isMoto()) {
            L.d("AccessibilityEventControl", "motofun not show accessibility dialog");
            return;
        }
        if (Config.isStandard()) {
            L.d("AccessibilityEventControl", "standard app skip show accessibility dialog");
        } else if (context != null && b(context)) {
            a.e(context);
        }
    }

    private static boolean b(Context context) {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM;
        if (context == null || (ecp_c2p_client_infoM = h0.k(context).m().M()) == null) {
            return false;
        }
        boolean zD = a.d(context);
        if (ecp_c2p_client_infoM.H() == 2 || ecp_c2p_client_infoM.H() == 6) {
            return !zD;
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 > 28 && ecp_c2p_client_infoM.H() == 0) {
            return !zD;
        }
        if (i7 <= 28 || OverSeaHelper.getInstance().noWhiteAndBlack(context)) {
            return false;
        }
        return !zD;
    }
}
