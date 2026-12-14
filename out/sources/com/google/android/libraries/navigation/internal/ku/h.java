package com.google.android.libraries.navigation.internal.ku;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Dialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.libraries.navigation.internal.kz.ba;
import com.mapbox.api.directions.v5.models.StepManeuver;
import net.easyconn.carman.wws.R;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f27872e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f27870a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f27871b = i.f27873c;

    public final void a(Activity activity, Dialog dialog, String str, @Nullable DialogInterface.OnCancelListener onCancelListener) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        c cVar = new c();
        ba.k(dialog, "Cannot display null dialog");
        dialog.setOnCancelListener(null);
        dialog.setOnDismissListener(null);
        cVar.f27862a = dialog;
        cVar.f27863b = onCancelListener;
        cVar.show(fragmentManager, GooglePlayServicesUtil.GMS_ERROR_DIALOG);
    }

    public final void b(Context context, int i7) {
        d(context, i7, c(context, i7, "n"));
    }

    @Override // com.google.android.libraries.navigation.internal.ku.i
    @Nullable
    public final PendingIntent c(Context context, int i7, @Nullable String str) {
        return super.c(context, i7, str);
    }

    @TargetApi(20)
    public final void d(Context context, int i7, @Nullable PendingIntent pendingIntent) {
        int i8;
        new IllegalArgumentException();
        if (i7 == 18) {
            new g(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            return;
        }
        String strF = i7 == 6 ? com.google.android.libraries.navigation.internal.kz.q.f(context, "common_google_play_services_resolution_required_title") : com.google.android.libraries.navigation.internal.kz.q.d(context, i7);
        if (strF == null) {
            strF = context.getResources().getString(R.integer.google_play_services_version);
        }
        String strE = (i7 == 6 || i7 == 19) ? com.google.android.libraries.navigation.internal.kz.q.e(context, "common_google_play_services_resolution_required_text", com.google.android.libraries.navigation.internal.kz.q.a(context)) : com.google.android.libraries.navigation.internal.kz.q.c(context, i7);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService(StepManeuver.NOTIFICATION);
        ba.j(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        NotificationCompat.Builder style = new NotificationCompat.Builder(context).setLocalOnly(true).setAutoCancel(true).setContentTitle(strF).setStyle(new NotificationCompat.BigTextStyle().bigText(strE));
        boolean zA = com.google.android.libraries.navigation.internal.ld.e.a(context);
        int i9 = android.R.drawable.stat_sys_warning;
        if (zA) {
            ba.f(com.google.android.libraries.navigation.internal.ld.i.b());
            int i10 = context.getApplicationInfo().icon;
            if (i10 != 0) {
                i9 = i10;
            }
            style.setSmallIcon(i9).setPriority(2);
            if (com.google.android.libraries.navigation.internal.ld.e.c(context)) {
                style.addAction(R.animator.design_appbar_state_list_animator, resources.getString(R.integer.m3_sys_motion_duration_long2), pendingIntent);
            } else {
                style.setContentIntent(pendingIntent);
            }
        } else {
            style.setSmallIcon(android.R.drawable.stat_sys_warning).setTicker(resources.getString(R.integer.google_play_services_version)).setWhen(System.currentTimeMillis()).setContentIntent(pendingIntent).setContentText(strE);
        }
        if (com.google.android.libraries.navigation.internal.ld.i.d()) {
            ba.f(com.google.android.libraries.navigation.internal.ld.i.d());
            synchronized (f27872e) {
            }
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String string = context.getResources().getString(R.integer.design_tab_indicator_anim_duration_ms);
            if (notificationChannel == null) {
                notificationManager.createNotificationChannel(com.blankj.utilcode.util.k.a("com.google.android.gms.availability", string, 4));
            } else if (!string.contentEquals(notificationChannel.getName())) {
                notificationChannel.setName(string);
                notificationManager.createNotificationChannel(notificationChannel);
            }
            style.setChannelId("com.google.android.gms.availability");
        }
        Notification notificationBuild = style.build();
        if (i7 == 1 || i7 == 2 || i7 == 3) {
            ai.f27854c.set(false);
            i8 = 10436;
        } else {
            i8 = 39789;
        }
        notificationManager.notify(i8, notificationBuild);
    }
}
