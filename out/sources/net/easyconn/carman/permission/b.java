package net.easyconn.carman.permission;

import android.app.Activity;
import android.content.Context;
import androidx.activity.result.ActivityResultLauncher;
import net.easyconn.carman.utils.PermissionCheck;

/* JADX INFO: loaded from: classes7.dex */
public class b extends e {
    @Override // net.easyconn.carman.permission.e
    public e.a f() {
        return PermissionCheck.hasIgnoreBatteryOptimization(net.easyconn.carman.common.base.x.a()) ? e.a.STATE_GRANT : e.a.STATE_DENY;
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
        return 23;
    }

    @Override // net.easyconn.carman.permission.e
    public void v(Context context, ActivityResultLauncher activityResultLauncher, ActivityResultLauncher activityResultLauncher2) {
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO != null) {
            PermissionCheck.requestIgnoreBatteryOptimization(activityO);
        }
    }
}
