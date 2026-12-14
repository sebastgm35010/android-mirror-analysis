package com.umeng.analytics.pro;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.umeng.commonsdk.debug.UMRTLog;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
@TargetApi(14)
public class o implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static o f46463a = new o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f46464b = 3000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f46465c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f46466d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f46467e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<p> f46468f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f46469g = new a();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!o.this.f46465c || !o.this.f46466d) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> still foreground.");
                return;
            }
            o.this.f46465c = false;
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> went background.");
            for (int i7 = 0; i7 < o.this.f46468f.size(); i7++) {
                ((p) o.this.f46468f.get(i7)).n();
            }
        }
    }

    private o() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f46466d = true;
        a aVar = this.f46469g;
        if (aVar != null) {
            this.f46467e.removeCallbacks(aVar);
            this.f46467e.postDelayed(this.f46469g, 3000L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f46466d = false;
        this.f46465c = true;
        a aVar = this.f46469g;
        if (aVar != null) {
            this.f46467e.removeCallbacks(aVar);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    public synchronized void b(p pVar) {
        if (pVar != null) {
            for (int i7 = 0; i7 < this.f46468f.size(); i7++) {
                if (this.f46468f.get(i7) == pVar) {
                    this.f46468f.remove(i7);
                }
            }
        }
    }

    public static void a(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(f46463a);
        }
    }

    public static o a() {
        return f46463a;
    }

    public synchronized void a(p pVar) {
        if (pVar != null) {
            this.f46468f.add(pVar);
        }
    }
}
