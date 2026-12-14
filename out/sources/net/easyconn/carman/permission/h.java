package net.easyconn.carman.permission;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import androidx.activity.result.ActivityResultLauncher;
import net.easyconn.carman.common.base.o0;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SPConstant;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class h extends e {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f56444s0 = true;

    private static boolean H() {
        return SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), SPConstant.WECHATENABLE, false);
    }

    @Override // net.easyconn.carman.permission.e
    public e.a f() {
        if (o0.z().k()) {
            return e.a.STATE_GRANT;
        }
        if (!H() && this.f56444s0) {
            return e.a.STATE_GRANT;
        }
        String strI = f2.a.i();
        String string = Settings.Secure.getString(net.easyconn.carman.common.base.x.a().getContentResolver(), "enabled_notification_listeners");
        L.d("CheckingNotificationPermission", "permissions:" + string + "   packageName:" + strI);
        if (string != null) {
            if (string.contains(strI + "/")) {
                return e.a.STATE_GRANT;
            }
        }
        return e.a.STATE_DENY;
    }

    @Override // net.easyconn.carman.permission.e
    public boolean s() {
        return true;
    }

    @Override // net.easyconn.carman.permission.e
    public boolean t() {
        return true;
    }

    @Override // net.easyconn.carman.permission.e
    public int u() {
        return 19;
    }

    @Override // net.easyconn.carman.permission.e
    public void v(Context context, ActivityResultLauncher activityResultLauncher, ActivityResultLauncher activityResultLauncher2) {
        Intent intent = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO != null) {
            activityO.startActivity(intent);
        } else {
            L.e("CheckingNotificationPermission", "activity null");
        }
    }
}
