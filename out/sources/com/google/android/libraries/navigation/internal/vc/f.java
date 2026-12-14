package com.google.android.libraries.navigation.internal.vc;

import android.annotation.TargetApi;
import android.app.Application;
import android.app.NotificationManager;
import androidx.core.os.BuildCompat;
import com.google.android.libraries.navigation.internal.en.n;
import com.google.android.libraries.navigation.internal.en.p;
import com.google.android.libraries.navigation.internal.yc.er;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(26)
public final class f implements com.google.android.libraries.navigation.internal.ep.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p f37924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Application f37925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ew.a f37926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f37927e;

    static {
        n nVarH = p.h(2);
        nVarH.b("OtherChannel");
        nVarH.d(com.google.android.libraries.navigation.internal.ev.a.T);
        f37924b = nVarH.a();
    }

    public f(Application application, com.google.android.libraries.navigation.internal.ew.a aVar) {
        this.f37925c = application;
        this.f37926d = aVar;
        this.f37927e = com.google.android.libraries.navigation.internal.iv.a.b(new e(application));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.ep.a
    public final void a() {
        if (BuildCompat.isAtLeastO()) {
            NotificationManager notificationManager = (NotificationManager) this.f37927e.a();
            er erVar = ((com.google.android.libraries.navigation.internal.en.b) this.f37926d.a()).f24019a;
            int size = erVar.size();
            for (int i7 = 0; i7 < size; i7++) {
                com.google.android.libraries.navigation.internal.eo.a.a(this.f37925c, (p) erVar.get(i7), notificationManager);
            }
            String str = com.google.android.libraries.navigation.internal.en.k.f24080a;
            if (notificationManager.getNotificationChannel(str) != null) {
                notificationManager.deleteNotificationChannel(str);
            }
            com.google.android.libraries.navigation.internal.eo.a.a(this.f37925c, f37924b, notificationManager);
        }
    }
}
