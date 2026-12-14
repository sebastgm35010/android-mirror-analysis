package com.google.android.libraries.navigation.internal.st;

import androidx.core.app.NotificationCompat;
import com.google.android.libraries.navigation.internal.acr.m;
import com.google.android.libraries.navigation.internal.en.u;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f36153a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.st.d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ep.a f36154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.eq.d f36155c;

    public d(com.google.android.libraries.navigation.internal.ep.a aVar, com.google.android.libraries.navigation.internal.eq.d dVar) {
        this.f36154b = aVar;
        this.f36155c = dVar;
    }

    public final boolean a(NotificationCompat.Builder builder, int i7) {
        this.f36154b.a();
        u uVarA = this.f36155c.a(m.NAVIGATION_STATUS.eP);
        if (uVarA == null) {
            return false;
        }
        String strC = uVarA.a().c(i7);
        if (strC != null) {
            builder.setChannelId(strC);
            return true;
        }
        ((com.google.android.libraries.navigation.internal.ye.h) f36153a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1779)).p("ChannelId for the navigation status notification type should be non null.");
        builder.setChannelId("OtherChannel");
        return true;
    }
}
