package net.easyconn.carman.common.base;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class y implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f54748b = "MainApplicationLifcycle";

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f54749f0 = 0;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        L.d("MainApplicationLifcycle", activity + "onActivityCreated");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        L.d("MainApplicationLifcycle", activity + "onActivityDestroyed");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        L.d("MainApplicationLifcycle", activity + "onActivityPaused");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        L.d("MainApplicationLifcycle", activity + "onActivityResumed");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        L.d("MainApplicationLifcycle", activity + "onActivitySaveInstanceState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        L.d("MainApplicationLifcycle", "onActivityStarted");
        if (this.f54749f0 == 0) {
            L.d("MainApplicationLifcycle", ">>>>>>>>>>>>>>>>>>>切到前台  lifecycle");
        }
        this.f54749f0++;
        l2.a.a().c(activity.getLocalClassName());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        L.d("MainApplicationLifcycle", activity + "onActivityStopped");
        int i7 = this.f54749f0 + (-1);
        this.f54749f0 = i7;
        if (i7 == 0) {
            L.d("MainApplicationLifcycle", ">>>>>>>>>>>>>>>>>>>切到后台  lifecycle");
        }
        l2.a.a().d();
    }
}
