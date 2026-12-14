package com.google.android.libraries.navigation.internal.eo;

import android.annotation.TargetApi;
import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import android.net.Uri;
import com.blankj.utilcode.util.k;
import com.google.android.libraries.navigation.internal.en.p;
import com.google.android.libraries.navigation.internal.ya.am;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(26)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Uri f24123a = RingtoneManager.getDefaultUri(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final AudioAttributes f24124b = new AudioAttributes.Builder().setUsage(5).build();

    public static void a(Application application, p pVar, NotificationManager notificationManager) {
        NotificationChannel notificationChannel;
        NotificationChannel notificationChannel2 = notificationManager.getNotificationChannel(pVar.e());
        String string = application.getString(pVar.b());
        String string2 = pVar.c().g() ? application.getString(((Integer) pVar.c().c()).intValue()) : null;
        if (notificationChannel2 != null && (!am.a(notificationChannel2.getName(), string) || !am.a(notificationChannel2.getDescription(), string2))) {
            notificationManager.createNotificationChannel(c(notificationChannel2.getId(), string, string2, notificationChannel2));
            return;
        }
        if (notificationChannel2 == null && pVar.d().g() && (notificationChannel = notificationManager.getNotificationChannel(((com.google.android.libraries.navigation.internal.en.e) pVar.d().c()).f24035a)) != null) {
            NotificationChannel notificationChannelC = notificationChannel.getImportance() != ((com.google.android.libraries.navigation.internal.en.e) pVar.d().c()).f24036b ? c(pVar.e(), string, string2, notificationChannel) : d(string, string2, pVar);
            notificationManager.deleteNotificationChannel(notificationChannel.getId());
            notificationManager.createNotificationChannel(notificationChannelC);
        } else if (notificationChannel2 == null) {
            notificationManager.createNotificationChannel(d(string, string2, pVar));
        }
    }

    private static NotificationChannel b(String str, String str2, String str3, int i7, Uri uri, AudioAttributes audioAttributes, boolean z6) {
        NotificationChannel notificationChannelA = k.a(str, str2, i7);
        if (str3 != null) {
            notificationChannelA.setDescription(str3);
        }
        notificationChannelA.setSound(uri, audioAttributes);
        notificationChannelA.setShowBadge(false);
        notificationChannelA.enableVibration(z6);
        return notificationChannelA;
    }

    private static NotificationChannel c(String str, String str2, String str3, NotificationChannel notificationChannel) {
        return b(str, str2, str3, notificationChannel.getImportance(), notificationChannel.getSound(), notificationChannel.getAudioAttributes(), notificationChannel.shouldVibrate());
    }

    private static NotificationChannel d(String str, String str2, p pVar) {
        return b(pVar.e(), str, str2, pVar.a(), pVar.f() ? f24123a : null, pVar.f() ? f24124b : null, pVar.g());
    }
}
