package net.easyconn.carman.permission;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.activity.result.ActivityResultLauncher;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class g extends e {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static boolean f56443s0 = false;

    @Override // net.easyconn.carman.permission.e
    public e.a f() {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        if (Build.VERSION.SDK_INT < 33 || applicationA.getApplicationInfo().targetSdkVersion < 33) {
            return NotificationManagerCompat.from(net.easyconn.carman.common.base.x.a()).areNotificationsEnabled() ? e.a.STATE_GRANT : e.a.STATE_DENY;
        }
        return ContextCompat.checkSelfPermission(applicationA, "android.permission.POST_NOTIFICATIONS") == 0 ? e.a.STATE_GRANT : e.a.STATE_DENY;
    }

    @Override // net.easyconn.carman.permission.e
    public String[] p() {
        return (Build.VERSION.SDK_INT < 33 || net.easyconn.carman.common.base.x.a().getApplicationInfo().targetSdkVersion < 33) ? new String[0] : new String[]{"android.permission.POST_NOTIFICATIONS"};
    }

    @Override // net.easyconn.carman.permission.e
    public boolean s() {
        return Build.VERSION.SDK_INT < 33 || net.easyconn.carman.common.base.x.a().getApplicationInfo().targetSdkVersion < 33;
    }

    @Override // net.easyconn.carman.permission.e
    public boolean t() {
        return Build.VERSION.SDK_INT < 33 || net.easyconn.carman.common.base.x.a().getApplicationInfo().targetSdkVersion < 33;
    }

    @Override // net.easyconn.carman.permission.e
    public int u() {
        return 18;
    }

    @Override // net.easyconn.carman.permission.e
    public void v(Context context, ActivityResultLauncher activityResultLauncher, ActivityResultLauncher activityResultLauncher2) {
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO == null) {
            L.e("CheckingNotificationBarPermission", "topActivity null");
            return;
        }
        try {
            boolean z6 = SpUtil.getBoolean(context, q(), false);
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 33 && context.getApplicationInfo().targetSdkVersion >= 33 && activityResultLauncher != null && !z6) {
                activityResultLauncher.launch(new String[]{"android.permission.POST_NOTIFICATIONS"});
                f56443s0 = true;
                return;
            }
            Intent intent = new Intent();
            if (i7 >= 26) {
                intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                intent.putExtra("android.provider.extra.APP_PACKAGE", activityO.getPackageName());
                intent.putExtra("android.provider.extra.CHANNEL_ID", activityO.getApplicationInfo().uid);
            }
            intent.putExtra("app_package", activityO.getPackageName());
            intent.putExtra("app_uid", activityO.getApplicationInfo().uid);
            activityO.startActivity(intent);
        } catch (Exception e7) {
            e7.printStackTrace();
            Intent intent2 = new Intent();
            intent2.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent2.setData(Uri.fromParts(WiseOpenHianalyticsData.UNION_PACKAGE, activityO.getPackageName(), null));
            activityO.startActivity(intent2);
        }
    }
}
