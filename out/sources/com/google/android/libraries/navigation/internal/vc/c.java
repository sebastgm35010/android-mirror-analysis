package com.google.android.libraries.navigation.internal.vc;

import android.app.Application;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import com.mapbox.api.directions.v5.models.StepManeuver;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NotificationManager f37918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f37919c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37917a = 1001;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f37920d = true;

    public c(Application application, a aVar) {
        this.f37919c = aVar;
        this.f37918b = (NotificationManager) application.getSystemService(StepManeuver.NOTIFICATION);
    }

    public static final void e(Service service) {
        service.stopForeground(true);
    }

    public final void a(String str) {
        if (this.f37920d) {
            a aVar = (a) this.f37919c;
            aVar.b();
            aVar.f37913c = str;
        }
    }

    public final void b(Intent intent) {
        if (this.f37920d) {
            a aVar = (a) this.f37919c;
            aVar.b();
            aVar.f37912b = intent;
        }
    }

    public final void c(Service service) {
        service.startForeground(this.f37917a, this.f37919c.a());
    }

    public final void d() {
        this.f37918b.notify(this.f37917a, this.f37919c.a());
    }
}
