package com.google.android.libraries.navigation.internal.ss;

import android.app.PendingIntent;
import android.app.Service;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.google.android.libraries.navigation.internal.ef.h;
import com.google.android.libraries.navigation.internal.st.i;
import com.google.android.libraries.navigation.internal.vd.e;
import com.google.android.libraries.navigation.internal.vd.g;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f36138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.st.d f36139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Service f36140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f36141d;

    public a(e eVar, com.google.android.libraries.navigation.internal.st.d dVar, g gVar, Service service) {
        this.f36141d = eVar;
        this.f36139b = dVar;
        this.f36138a = gVar;
        this.f36140c = service;
    }

    public final void a(PendingIntent pendingIntent) {
        NotificationCompat.Builder localOnly = new NotificationCompat.Builder(this.f36140c.getApplicationContext()).setSmallIcon(com.google.android.libraries.navigation.internal.ef.c.f23763v).setOngoing(true).setLocalOnly(true);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 28) {
            localOnly.setCategory("navigation");
        }
        if (pendingIntent != null) {
            localOnly.setContentIntent(pendingIntent);
        }
        localOnly.setPriority(2).setGroup("navigation_status_notification_group").setOnlyAlertOnce(true).setVisibility(1);
        if (i7 < 26) {
            i iVar = new i(this.f36140c);
            iVar.a(this.f36141d.a());
            iVar.b(this.f36140c.getString(h.V));
            localOnly.setContent(iVar.f36160a);
        } else if (!this.f36139b.a(localOnly, 0)) {
            return;
        } else {
            localOnly.setContentTitle(this.f36140c.getString(h.V)).setColor(this.f36141d.a()).setColorized(true);
        }
        this.f36138a.c(localOnly.build());
    }
}
