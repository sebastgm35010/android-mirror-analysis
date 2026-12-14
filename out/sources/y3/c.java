package y3;

import net.easyconn.carman.bridge.VM2Bridge;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.SPConstant;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {
    public static boolean a() {
        return false;
    }

    public static boolean b() {
        if (Config.isSdk()) {
            return false;
        }
        return VM2Bridge.getImpl().supportVM();
    }

    public static void c(int i7) {
        SpUtil.put(x.a(), SPConstant.SP_SHOW_TWIN_SPACE, Boolean.valueOf(i7 == 1));
        VM2Bridge.getImpl().checkDeviceLevel("saveCustomData");
    }
}
