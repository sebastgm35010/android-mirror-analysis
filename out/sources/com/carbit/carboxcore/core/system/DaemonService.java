package com.carbit.carboxcore.core.system;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.k;
import com.carbit.carbox.CBCore.y.IL;
import com.carbit.carboxcore.IL1Iii;
import com.carbit.carboxcore.R;
import com.mapbox.api.directions.v5.models.StepManeuver;
import java.util.Objects;
import l.d;

/* JADX INFO: loaded from: classes.dex */
public class DaemonService extends Service {

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final int f936Ooo = IL1Iii.Oo().hashCode();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Notification f937O8oO888;

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m839O8oO888() {
        Objects.toString(this.f937O8oO888);
        String string = IL1Iii.m79800oOOo().getApplicationInfo().loadLabel(IL1Iii.m802O8O00oo()).toString();
        if (this.f937O8oO888 == null) {
            int i7 = 0;
            if (Build.VERSION.SDK_INT >= 26) {
                d.a();
                NotificationChannel notificationChannelA = k.a("ID_CarBox_" + string, "CarBox_" + string, 0);
                notificationChannelA.enableLights(true);
                notificationChannelA.setLightColor(-16776961);
                notificationChannelA.setShowBadge(true);
                notificationChannelA.setLockscreenVisibility(0);
                notificationChannelA.enableVibration(false);
                notificationChannelA.enableLights(false);
                ((NotificationManager) getSystemService(StepManeuver.NOTIFICATION)).createNotificationChannel(notificationChannelA);
            }
            this.f937O8oO888 = new NotificationCompat.Builder(this, "ID_CarBox_" + string).setContentTitle(string).setContentText(getString(R.string.carbox_notification)).setSmallIcon(getApplicationInfo().icon).setOngoing(true).setPriority(2).setGroupAlertBehavior(1).setGroup("CarBox_" + string).setGroupSummary(false).setDefaults(-1).build();
            try {
                PackageInfo packageInfo = getApplicationContext().getPackageManager().getPackageInfo(getPackageName(), 0);
                if (packageInfo != null) {
                    i7 = packageInfo.applicationInfo.targetSdkVersion;
                }
            } catch (PackageManager.NameNotFoundException e7) {
                Log.e("DaemonService", "showNotification: getPackageInfo", e7);
            }
            if (Build.VERSION.SDK_INT < 34 || i7 < 34) {
                startForeground(f936Ooo, this.f937O8oO888);
            } else {
                startForeground(f936Ooo, this.f937O8oO888, 2);
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i7, int i8) {
        IL.m763o0O0O();
        if (!IL.m763o0O0O()) {
            return 1;
        }
        m839O8oO888();
        return 1;
    }
}
