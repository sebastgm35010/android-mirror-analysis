package net.easyconn.carman.permission;

import android.content.Context;
import android.os.Build;
import androidx.activity.result.ActivityResultLauncher;
import net.easyconn.carman.utils.BackgroundStartUtil;
import net.easyconn.carman.utils.SettingsCompat;

/* JADX INFO: loaded from: classes7.dex */
public class d extends e {
    @Override // net.easyconn.carman.permission.e
    public e.a f() {
        return SettingsCompat.hasSystemAlertWindowPermission(net.easyconn.carman.b.n().o()) ? e.a.STATE_GRANT : e.a.STATE_DENY;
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
        return 17;
    }

    @Override // net.easyconn.carman.permission.e
    public void v(Context context, ActivityResultLauncher activityResultLauncher, ActivityResultLauncher activityResultLauncher2) {
        if (!BackgroundStartUtil.isVivo() || Build.VERSION.SDK_INT > 25) {
            SettingsCompat.requestOverLay(context);
        } else {
            SettingsCompat.manageDrawOverlaysForVivo(context);
        }
    }
}
