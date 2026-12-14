package net.easyconn.carman.utils;

import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.google.common.net.HttpHeaders;
import com.mapbox.api.directions.v5.models.StepManeuver;

/* JADX INFO: loaded from: classes8.dex */
public class NotificationCreator {
    public static final int NOTIFICATION_ID_EASYCONN = 555;
    public static final int NOTIFICATION_ID_LOCATION = 666;
    public static final int NOTIFICATION_ID_PARALLEL_WORLD_APP = 102;
    public static final int NOTIFICATION_ID_PARALLEL_WORLD_SYSTEM = 101;
    public static final int NOTIFICATION_ID_SOCKS5 = 100;

    public static NotificationCompat.Builder createEasyconnNotification(String str) {
        return createNotification("Easyconn", "互联", "Easyconn", str);
    }

    public static NotificationCompat.Builder createLocationNotification(String str) {
        return createNotification(HttpHeaders.LOCATION, "定位", "Easyconn", str);
    }

    private static NotificationCompat.Builder createNotification(String str, String str2, String str3, String str4) {
        L.d("NotificationCreator", String.format("createNotification() channelId:%s, channelName:%s, group:%s content:%s", str, str2, str3, str4));
        Application applicationA = net.easyconn.carman.common.base.x.a();
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 26) {
            NotificationChannel notificationChannelA = com.blankj.utilcode.util.k.a(str, str2, 3);
            notificationChannelA.enableLights(false);
            notificationChannelA.setLightColor(0);
            notificationChannelA.setShowBadge(true);
            notificationChannelA.setLockscreenVisibility(0);
            notificationChannelA.enableVibration(false);
            notificationChannelA.setSound(null, null);
            notificationChannelA.setVibrationPattern(new long[]{0});
            ((NotificationManager) applicationA.getSystemService(StepManeuver.NOTIFICATION)).createNotificationChannel(notificationChannelA);
        }
        return new NotificationCompat.Builder(applicationA, str).setSmallIcon(applicationA.getApplicationInfo().icon).setContentText(str4).setAutoCancel(false).setWhen(System.currentTimeMillis()).setOngoing(true).setPriority(i7 < 26 ? 0 : 3).setCategory(NotificationCompat.CATEGORY_MESSAGE).setDefaults(-1).setGroup(str3).setVisibility(1);
    }

    public static NotificationCompat.Builder createParallelWorldNotification(String str) {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        return createNotification("ParallelWorld", "com.navinfo.gw".equals(str) ? applicationA.getString(net.easyconn.carman.carmanlib.R.string.phone_app_vm_gwm05) : applicationA.getString(net.easyconn.carman.carmanlib.R.string.phone_app_vm), "ParallelWorld", str);
    }
}
