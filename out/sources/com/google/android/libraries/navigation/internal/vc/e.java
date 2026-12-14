package com.google.android.libraries.navigation.internal.vc;

import android.app.Application;
import android.app.NotificationManager;
import com.google.android.libraries.navigation.internal.ya.br;
import com.mapbox.api.directions.v5.models.StepManeuver;

/* JADX INFO: loaded from: classes4.dex */
final class e implements br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Application f37923a;

    public e(Application application) {
        this.f37923a = application;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.br
    public final /* bridge */ /* synthetic */ Object a() {
        return (NotificationManager) this.f37923a.getSystemService(StepManeuver.NOTIFICATION);
    }
}
