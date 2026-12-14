package com.google.android.libraries.navigation.internal.kd;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f27368a;

    static {
        x xVar = x.NOTIFICATIONS;
        f27368a = new t("LocaleUpdatedCount", xVar, 4, 2025);
        new z("TransitStationNotificationElsaConfidence", xVar, 4, 2025);
        new com.google.android.libraries.navigation.internal.kq.ab((int) TimeUnit.SECONDS.toMillis(30L), (int) TimeUnit.HOURS.toMillis(4L));
        new ad("GenericWebviewNotificationLatency", xVar, 4, 2025);
        new z("Maps15NotificationSendLatency", xVar, 4, 2025);
    }
}
