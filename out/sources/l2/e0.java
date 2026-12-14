package l2;

import android.app.Activity;
import net.easyconn.carman.common.base.z1;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e0 {
    public static boolean b(String str) {
        return SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), "split_mirror_channel" + str, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c() {
        Activity activityO;
        boolean zQ = net.easyconn.carman.b.n().q();
        if (z1.A().b() && zQ && (activityO = net.easyconn.carman.b.n().o()) != null) {
            L.d("SplitMirrorUtils", "moveToBackGround: moveTaskToBack: topActivity=" + activityO);
            activityO.moveTaskToBack(true);
        }
    }

    public static void d(String str) {
        L.ps("SplitMirrorUtils", "moveToBackGround: " + str);
        net.easyconn.carman.j.p(new Runnable() { // from class: l2.d0
            @Override // java.lang.Runnable
            public final void run() {
                e0.c();
            }
        });
    }

    public static void e(String str, boolean z6) {
        SpUtil.put(net.easyconn.carman.common.base.x.a(), "split_mirror_channel" + str, Boolean.valueOf(z6));
        L.d("SplitMirrorUtils", "setSplitMirrorChannel: channel=" + str + ", isSplitMirror=" + z6);
    }
}
