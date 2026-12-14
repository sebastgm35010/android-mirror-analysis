package com.google.android.libraries.navigation.internal.gh;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.google.android.libraries.navigation.internal.kd.am;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class ab implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ac f24858a;

    public ab(ac acVar) {
        this.f24858a = acVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        ac acVar = this.f24858a;
        if (acVar.f24861c) {
            acVar.f24861c = false;
            long seconds = TimeUnit.MILLISECONDS.toSeconds(acVar.f24859a.c() - acVar.f24862d);
            if (seconds > 0) {
                ((com.google.android.libraries.navigation.internal.kb.k) acVar.f24860b.a(am.C)).a(acVar.f24864f);
                ((com.google.android.libraries.navigation.internal.kb.k) acVar.f24860b.a(am.D)).a(acVar.f24863e);
                ((com.google.android.libraries.navigation.internal.kb.k) acVar.f24860b.a(am.E)).a(acVar.f24865g);
                ((com.google.android.libraries.navigation.internal.kb.k) acVar.f24860b.a(am.F)).a(acVar.f24866h);
                ((com.google.android.libraries.navigation.internal.kb.k) acVar.f24860b.a(am.H)).a(acVar.f24864f / seconds);
                ((com.google.android.libraries.navigation.internal.kb.k) acVar.f24860b.a(am.G)).a(acVar.f24863e / seconds);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        ac acVar = this.f24858a;
        if (acVar.f24861c) {
            return;
        }
        acVar.f24861c = true;
        acVar.f24862d = acVar.f24859a.c();
        acVar.f24866h = 0L;
        acVar.f24865g = 0L;
        acVar.f24864f = 0L;
        acVar.f24863e = 0L;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
