package com.google.android.libraries.navigation.internal.sq;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.google.android.libraries.navigation.internal.au.k;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f36028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f36029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.vd.g f36030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.st.d f36031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k f36032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Service f36033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.vd.a f36034g;

    public b(Intent intent, g gVar, com.google.android.libraries.navigation.internal.vd.a aVar, com.google.android.libraries.navigation.internal.st.d dVar, com.google.android.libraries.navigation.internal.vd.g gVar2, k kVar, Service service, com.google.android.libraries.navigation.internal.sn.f fVar) {
        this.f36028a = gVar;
        this.f36034g = aVar;
        this.f36029b = gVar.a(fVar);
        this.f36031d = dVar;
        this.f36030c = gVar2;
        this.f36032e = kVar;
        this.f36033f = service;
        ar.q(com.google.android.libraries.navigation.internal.ww.a.b(service, intent, com.google.android.libraries.navigation.internal.ww.a.f39120a | 134217728));
    }

    public final void a(PendingIntent pendingIntent) {
        NotificationCompat.Builder localOnly = new NotificationCompat.Builder(this.f36033f.getApplicationContext()).setSmallIcon(com.google.android.libraries.navigation.internal.ef.c.f23763v).setOngoing(true).setLocalOnly(true);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 28) {
            localOnly.setCategory("navigation");
        }
        if (pendingIntent != null) {
            localOnly.setContentIntent(pendingIntent);
        }
        localOnly.setPriority(2);
        localOnly.setGroup("navigation_status_notification_group");
        localOnly.setOnlyAlertOnce(true);
        localOnly.setVisibility(1);
        if (i7 >= 26) {
            if (!this.f36031d.a(localOnly, 0)) {
                return;
            }
            localOnly.setContentTitle(((a) this.f36029b).f36024a);
            localOnly.setColor(this.f36034g.a());
            localOnly.setColorized(true);
            PendingIntent pendingIntentB = this.f36034g.b(((a) this.f36029b).f36025b);
            if (pendingIntentB != null) {
                localOnly.setContentIntent(pendingIntentB);
            }
        }
        Notification notificationBuild = localOnly.build();
        if (i7 < 26) {
            com.google.android.libraries.navigation.internal.st.i iVar = new com.google.android.libraries.navigation.internal.st.i(this.f36033f);
            iVar.a(this.f36034g.a());
            iVar.b(((a) this.f36029b).f36024a);
            iVar.c(null);
            notificationBuild.contentView = iVar.f36160a;
            if (!this.f36032e.a().a()) {
                com.google.android.libraries.navigation.internal.st.g gVar = new com.google.android.libraries.navigation.internal.st.g(this.f36033f);
                gVar.a(((a) this.f36029b).f36024a);
                gVar.f36158a.setViewVisibility(com.google.android.libraries.navigation.internal.ef.d.f23779l, 8);
                notificationBuild.bigContentView = gVar.f36158a;
            }
        }
        this.f36030c.c(notificationBuild);
    }
}
