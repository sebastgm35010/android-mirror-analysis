package net.easyconn.carman.permission;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import androidx.activity.result.ActivityResultLauncher;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PermissionCheck;

/* JADX INFO: loaded from: classes7.dex */
public class j extends e {
    @Override // net.easyconn.carman.permission.e
    public e.a f() {
        if (Build.VERSION.SDK_INT >= 30) {
            return Environment.isExternalStorageManager() ? e.a.STATE_GRANT : e.a.STATE_DENY;
        }
        return e.a.STATE_GRANT;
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
        return 24;
    }

    @Override // net.easyconn.carman.permission.e
    public void v(Context context, ActivityResultLauncher activityResultLauncher, ActivityResultLauncher activityResultLauncher2) {
        if (context == null) {
            L.e("CheckingStoryPermission", "requestPermission: activity is null");
        } else if (Build.VERSION.SDK_INT >= 30) {
            PermissionCheck.requestStoryPermission((Activity) context);
        }
    }
}
