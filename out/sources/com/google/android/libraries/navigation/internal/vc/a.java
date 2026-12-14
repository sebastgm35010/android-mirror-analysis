package com.google.android.libraries.navigation.internal.vc;

import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.os.BuildCompat;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.mapbox.api.directions.v5.models.StepManeuver;
import com.spotify.android.appremote.api.ContentApi;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Notification f37911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Intent f37912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f37913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Application f37914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f37915e;

    public a(Application application) {
        this.f37914d = application;
    }

    @Override // com.google.android.libraries.navigation.internal.vc.h
    public final Notification a() {
        String str;
        if (this.f37911a == null) {
            Application application = this.f37914d;
            if (Build.VERSION.SDK_INT >= 26) {
                if (this.f37915e == null) {
                    NotificationManager notificationManager = (NotificationManager) application.getSystemService(StepManeuver.NOTIFICATION);
                    NotificationChannel notificationChannelA = com.blankj.utilcode.util.k.a(ContentApi.ContentType.DEFAULT, "Default persistent notification", 3);
                    notificationManager.createNotificationChannel(notificationChannelA);
                    this.f37915e = notificationChannelA.getId();
                }
                str = this.f37915e;
            } else {
                str = "";
            }
            NotificationCompat.Builder smallIcon = new NotificationCompat.Builder(application, str).setContentTitle(aq.b(this.f37913c)).setSmallIcon(com.google.android.libraries.navigation.internal.ef.c.f23763v);
            Intent intent = this.f37912b;
            if (intent != null) {
                smallIcon.setContentIntent(PendingIntent.getActivity(this.f37914d, 0, intent, true != BuildCompat.isAtLeastS() ? 0 : NTLMConstants.FLAG_UNIDENTIFIED_8));
            }
            this.f37911a = smallIcon.build();
        }
        return this.f37911a;
    }

    public final void b() {
        this.f37911a = null;
    }
}
