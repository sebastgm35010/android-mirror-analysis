package g5;

import net.easyconn.carman.common.base.x;
import net.easyconn.carman.utils.PageSetting;

/* JADX INFO: loaded from: classes8.dex */
public abstract class g extends net.easyconn.carman.common.base.c {
    public static int B() {
        int i7 = 0;
        for (int i8 = 0; i8 < PageSetting.getHomeArray().size(); i8++) {
            if (l2.i.a(x.a(), "AppListNewPositionHelper" + i8, true)) {
                i7++;
            }
        }
        return i7;
    }
}
