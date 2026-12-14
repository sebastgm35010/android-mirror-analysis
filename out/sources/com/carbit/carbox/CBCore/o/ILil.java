package com.carbit.carbox.CBCore.o;

import android.app.Activity;
import android.app.Application;
import android.app.Instrumentation;
import android.app.UiAutomation;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.PersistableBundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.RequiresApi;
import com.carbit.carbox.CBCore.u0.iILLL1;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.core.system.pm.FBootData;
import com.carbit.carboxcore.fake.service.FIActivityProxy;
import com.mapbox.search.result.SearchAddress;
import g.b;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ILil extends Instrumentation {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Instrumentation f490O8oO888;

    @Override // android.app.Instrumentation
    public Instrumentation.ActivityMonitor addMonitor(IntentFilter intentFilter, Instrumentation.ActivityResult activityResult, boolean z6) {
        return this.f490O8oO888.addMonitor(intentFilter, activityResult, z6);
    }

    @Override // android.app.Instrumentation
    @RequiresApi(api = 26)
    public void addResults(Bundle bundle) {
        this.f490O8oO888.addResults(bundle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle bundle) {
        LlLLL.m693O8oO888("BaseInstrumentationDelegate", "callActivityOnCreate: activity=" + activity + ", taskId=" + activity.getTaskId() + " ,icicle=" + bundle);
        StringBuilder sb = new StringBuilder();
        sb.append("FAN:VS:[relayout:hook:view:putVDIPProcessList:callActivityOnCreate][activity=");
        sb.append(activity);
        sb.append("][000]");
        LlLLL.m695O8("BaseInstrumentationDelegate", sb.toString());
        LlLLL.m695O8("BaseInstrumentationDelegate", "FAN:VS:[callActivityOnCreate][activity=" + activity.getPackageName() + "][001]");
        FIActivityProxy fIActivityProxy = new FIActivityProxy(activity);
        com.carbit.carbox.CBCore.q.I1I.m586O8oO888().m587O8oO888(fIActivityProxy);
        fIActivityProxy.mo351Ooo();
        iILLL1 iL1Iii = iILLL1.m637O8oO888().getInstance(activity.getWindow());
        if (iL1Iii != null) {
            LlLLL.m693O8oO888("BaseInstrumentationDelegate", "fiActivityProxy.mActProxyInvocation=" + fIActivityProxy.f123200oOOo + " ,isActivity=" + (fIActivityProxy.f123200oOOo instanceof Activity));
            iL1Iii.f766Ooo.m119Ooo(fIActivityProxy.f123200oOOo);
            try {
                if (com.carbit.carboxcore.IL1Iii.m795OO8().m498O80Oo0O() == null) {
                    LlLLL.m695O8("BaseInstrumentationDelegate", "FAN:VS:[onActivityCreated:newActivity][activity= " + activity.getTaskId() + "][003-000-001]");
                    LlLLL.m693O8oO888("BaseInstrumentationDelegate", "callActivityOnCreate: moveTaskToFront setBootData activity=" + activity + ", taskId=" + activity.getTaskId());
                    Intent intent = new Intent();
                    intent.putExtra("int_temp", activity.getTaskId());
                    com.carbit.carboxcore.IL1Iii.m795OO8().m482O8oO888(FBootData.m982O8oO888(new Binder(), null, intent));
                    LlLLL.m695O8("BaseInstrumentationDelegate", "FAN:VS:[onActivityCreated:newActivity][activity=" + com.carbit.carboxcore.IL1Iii.m795OO8().m498O80Oo0O().m984O8oO888().getIntExtra("int_temp", 0) + "][003-000-002]");
                }
            } catch (RemoteException e7) {
                e7.printStackTrace();
            }
        }
        this.f490O8oO888.callActivityOnCreate(activity, bundle);
        Iterator<com.carbit.carbox.CBCore.b.IL1Iii> it = com.carbit.carboxcore.IL1Iii.m801O8().m828o0o0().iterator();
        while (it.hasNext()) {
            it.next().onActivityCreated(activity, bundle);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnDestroy(Activity activity) {
        LlLLL.m693O8oO888("BaseInstrumentationDelegate", "callActivityOnDestroy: " + activity + ", taskId=" + activity.getTaskId());
        this.f490O8oO888.callActivityOnDestroy(activity);
        Iterator<com.carbit.carbox.CBCore.b.IL1Iii> it = com.carbit.carboxcore.IL1Iii.m801O8().m828o0o0().iterator();
        while (it.hasNext()) {
            it.next().onActivityDestroyed(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnNewIntent(Activity activity, Intent intent) {
        LlLLL.m693O8oO888("BaseInstrumentationDelegate", "callActivityOnNewIntent: " + activity + ", taskId=" + activity.getTaskId() + SearchAddress.SEPARATOR + intent);
        this.f490O8oO888.callActivityOnNewIntent(activity, intent);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPause(Activity activity) {
        LlLLL.m693O8oO888("BaseInstrumentationDelegate", "callActivityOnPause: " + activity + ", taskId=" + activity.getTaskId());
        this.f490O8oO888.callActivityOnPause(activity);
        Iterator<com.carbit.carbox.CBCore.b.IL1Iii> it = com.carbit.carboxcore.IL1Iii.m801O8().m828o0o0().iterator();
        while (it.hasNext()) {
            it.next().onActivityPaused(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPostCreate(Activity activity, Bundle bundle) {
        this.f490O8oO888.callActivityOnPostCreate(activity, bundle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestart(Activity activity) {
        LlLLL.m693O8oO888("BaseInstrumentationDelegate", "callActivityOnRestart: " + activity + ", taskId=" + activity.getTaskId());
        this.f490O8oO888.callActivityOnRestart(activity);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestoreInstanceState(Activity activity, Bundle bundle) {
        this.f490O8oO888.callActivityOnRestoreInstanceState(activity, bundle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnResume(Activity activity) {
        LlLLL.m693O8oO888("BaseInstrumentationDelegate", "callActivityOnResume: " + activity + ", taskId=" + activity.getTaskId());
        this.f490O8oO888.callActivityOnResume(activity);
        Iterator<com.carbit.carbox.CBCore.b.IL1Iii> it = com.carbit.carboxcore.IL1Iii.m801O8().m828o0o0().iterator();
        while (it.hasNext()) {
            it.next().onActivityResumed(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnSaveInstanceState(Activity activity, Bundle bundle) {
        this.f490O8oO888.callActivityOnSaveInstanceState(activity, bundle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnStart(Activity activity) {
        LlLLL.m693O8oO888("BaseInstrumentationDelegate", "callActivityOnStart: " + activity + ", taskId=" + activity.getTaskId());
        this.f490O8oO888.callActivityOnStart(activity);
        Iterator<com.carbit.carbox.CBCore.b.IL1Iii> it = com.carbit.carboxcore.IL1Iii.m801O8().m828o0o0().iterator();
        while (it.hasNext()) {
            it.next().onActivityStarted(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnStop(Activity activity) {
        LlLLL.m693O8oO888("BaseInstrumentationDelegate", "callActivityOnStop: " + activity + ", taskId=" + activity.getTaskId());
        this.f490O8oO888.callActivityOnStop(activity);
        Iterator<com.carbit.carbox.CBCore.b.IL1Iii> it = com.carbit.carboxcore.IL1Iii.m801O8().m828o0o0().iterator();
        while (it.hasNext()) {
            it.next().onActivityStopped(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnUserLeaving(Activity activity) {
        this.f490O8oO888.callActivityOnUserLeaving(activity);
    }

    @Override // android.app.Instrumentation
    public void callApplicationOnCreate(Application application) {
        LlLLL.m693O8oO888("BaseInstrumentationDelegate", "callApplicationOnCreate: app=" + application);
        this.f490O8oO888.callApplicationOnCreate(application);
    }

    @Override // android.app.Instrumentation
    public boolean checkMonitorHit(Instrumentation.ActivityMonitor activityMonitor, int i7) {
        return this.f490O8oO888.checkMonitorHit(activityMonitor, i7);
    }

    @Override // android.app.Instrumentation
    public void endPerformanceSnapshot() {
        this.f490O8oO888.endPerformanceSnapshot();
    }

    @Override // android.app.Instrumentation
    public void finish(int i7, Bundle bundle) {
        LlLLL.m695O8("BaseInstrumentationDelegate", "FAN:VS:[finish][resultCode=" + i7 + "][001]");
        this.f490O8oO888.finish(i7, bundle);
    }

    @Override // android.app.Instrumentation
    public Bundle getAllocCounts() {
        return this.f490O8oO888.getAllocCounts();
    }

    @Override // android.app.Instrumentation
    public Bundle getBinderCounts() {
        return this.f490O8oO888.getBinderCounts();
    }

    @Override // android.app.Instrumentation
    public ComponentName getComponentName() {
        return this.f490O8oO888.getComponentName();
    }

    @Override // android.app.Instrumentation
    public Context getContext() {
        return this.f490O8oO888.getContext();
    }

    @Override // android.app.Instrumentation
    public Context getTargetContext() {
        return this.f490O8oO888.getTargetContext();
    }

    @Override // android.app.Instrumentation
    public UiAutomation getUiAutomation() {
        return this.f490O8oO888.getUiAutomation();
    }

    @Override // android.app.Instrumentation
    public boolean invokeContextMenuAction(Activity activity, int i7, int i8) {
        return this.f490O8oO888.invokeContextMenuAction(activity, i7, i8);
    }

    @Override // android.app.Instrumentation
    public boolean invokeMenuActionSync(Activity activity, int i7, int i8) {
        return this.f490O8oO888.invokeMenuActionSync(activity, i7, i8);
    }

    @Override // android.app.Instrumentation
    public boolean isProfiling() {
        return this.f490O8oO888.isProfiling();
    }

    @Override // android.app.Instrumentation
    public Activity newActivity(Class<?> cls, Context context, IBinder iBinder, Application application, Intent intent, ActivityInfo activityInfo, CharSequence charSequence, Activity activity, String str, Object obj) throws IllegalAccessException, InstantiationException {
        return this.f490O8oO888.newActivity(cls, context, iBinder, application, intent, activityInfo, charSequence, activity, str, obj);
    }

    @Override // android.app.Instrumentation
    public Application newApplication(ClassLoader classLoader, String str, Context context) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Throwable th;
        Application applicationInstantiateApplication;
        LlLLL.m693O8oO888("BaseInstrumentationDelegate", "newApplication: className=" + str + " ,context=" + context + " ,cl=" + classLoader);
        Application application = null;
        if (TextUtils.equals(context.getPackageName(), "com.ximalaya.ting.android")) {
            try {
                if (Build.VERSION.SDK_INT >= 28) {
                    Method declaredMethod = Instrumentation.class.getDeclaredMethod("getFactory", String.class);
                    declaredMethod.setAccessible(true);
                    applicationInstantiateApplication = b.a(declaredMethod.invoke(this.f490O8oO888, context.getPackageName())).instantiateApplication(classLoader, str);
                    try {
                        LlLLL.m693O8oO888("BaseInstrumentationDelegate", "newApplication: application=" + applicationInstantiateApplication);
                    } catch (Throwable th2) {
                        th = th2;
                        LlLLL.m698Ooo("BaseInstrumentationDelegate", "newApplication: ", th);
                    }
                } else {
                    applicationInstantiateApplication = (Application) classLoader.loadClass(str).newInstance();
                }
                Field declaredField = ContextWrapper.class.getDeclaredField("mBase");
                declaredField.setAccessible(true);
                declaredField.set(applicationInstantiateApplication, context);
                LlLLL.m693O8oO888("BaseInstrumentationDelegate", "newApplication: ContextWrapper.attachBaseContext() " + context);
                Class<?> cls = Class.forName("android.app.ContextImpl", false, classLoader);
                Method declaredMethod2 = cls.getDeclaredMethod("getImpl", Context.class);
                declaredMethod2.setAccessible(true);
                Object objInvoke = declaredMethod2.invoke(null, context);
                LlLLL.m693O8oO888("BaseInstrumentationDelegate", "newApplication: ContextImplObj=" + objInvoke);
                Field declaredField2 = cls.getDeclaredField("mPackageInfo");
                declaredField2.setAccessible(true);
                Object obj = declaredField2.get(objInvoke);
                LlLLL.m693O8oO888("BaseInstrumentationDelegate", "newApplication: ContextImpl.mPackageInfoObj=" + obj);
                Field declaredField3 = Application.class.getDeclaredField("mLoadedApk");
                declaredField3.setAccessible(true);
                declaredField3.set(applicationInstantiateApplication, obj);
                LlLLL.m693O8oO888("BaseInstrumentationDelegate", "newApplication: Application.mLoadedApk=" + declaredField3.get(applicationInstantiateApplication));
            } catch (Throwable th3) {
                th = th3;
                applicationInstantiateApplication = null;
            }
            application = applicationInstantiateApplication;
        }
        if (application != null) {
            return application;
        }
        LlLLL.m693O8oO888("BaseInstrumentationDelegate", "newApplication: call app.attach(context)");
        return this.f490O8oO888.newApplication(classLoader, str, context);
    }

    @Override // android.app.Instrumentation
    public void onCreate(Bundle bundle) {
        this.f490O8oO888.onCreate(bundle);
    }

    @Override // android.app.Instrumentation
    public void onDestroy() {
        this.f490O8oO888.onDestroy();
    }

    @Override // android.app.Instrumentation
    public boolean onException(Object obj, Throwable th) {
        return this.f490O8oO888.onException(obj, th);
    }

    @Override // android.app.Instrumentation
    public void onStart() {
        this.f490O8oO888.onStart();
    }

    @Override // android.app.Instrumentation
    public void removeMonitor(Instrumentation.ActivityMonitor activityMonitor) {
        this.f490O8oO888.removeMonitor(activityMonitor);
    }

    @Override // android.app.Instrumentation
    public void runOnMainSync(Runnable runnable) {
        this.f490O8oO888.runOnMainSync(runnable);
    }

    @Override // android.app.Instrumentation
    public void sendCharacterSync(int i7) {
        this.f490O8oO888.sendCharacterSync(i7);
    }

    @Override // android.app.Instrumentation
    public void sendKeyDownUpSync(int i7) {
        this.f490O8oO888.sendKeyDownUpSync(i7);
    }

    @Override // android.app.Instrumentation
    public void sendKeySync(KeyEvent keyEvent) {
        this.f490O8oO888.sendKeySync(keyEvent);
    }

    @Override // android.app.Instrumentation
    public void sendPointerSync(MotionEvent motionEvent) {
        this.f490O8oO888.sendPointerSync(motionEvent);
    }

    @Override // android.app.Instrumentation
    public void sendStatus(int i7, Bundle bundle) {
        this.f490O8oO888.sendStatus(i7, bundle);
    }

    @Override // android.app.Instrumentation
    public void sendStringSync(String str) {
        this.f490O8oO888.sendStringSync(str);
    }

    @Override // android.app.Instrumentation
    public void sendTrackballEventSync(MotionEvent motionEvent) {
        this.f490O8oO888.sendTrackballEventSync(motionEvent);
    }

    @Override // android.app.Instrumentation
    public void setAutomaticPerformanceSnapshots() {
        this.f490O8oO888.setAutomaticPerformanceSnapshots();
    }

    @Override // android.app.Instrumentation
    public void setInTouchMode(boolean z6) {
        this.f490O8oO888.setInTouchMode(z6);
    }

    @Override // android.app.Instrumentation
    public void start() {
        this.f490O8oO888.start();
    }

    @Override // android.app.Instrumentation
    public Activity startActivitySync(Intent intent) {
        return this.f490O8oO888.startActivitySync(intent);
    }

    @Override // android.app.Instrumentation
    public void startAllocCounting() {
        this.f490O8oO888.startAllocCounting();
    }

    @Override // android.app.Instrumentation
    public void startPerformanceSnapshot() {
        this.f490O8oO888.startPerformanceSnapshot();
    }

    @Override // android.app.Instrumentation
    public void startProfiling() {
        this.f490O8oO888.startProfiling();
    }

    @Override // android.app.Instrumentation
    public void stopAllocCounting() {
        this.f490O8oO888.stopAllocCounting();
    }

    @Override // android.app.Instrumentation
    public void stopProfiling() {
        this.f490O8oO888.stopProfiling();
    }

    @Override // android.app.Instrumentation
    public void waitForIdle(Runnable runnable) {
        this.f490O8oO888.waitForIdle(runnable);
    }

    @Override // android.app.Instrumentation
    public void waitForIdleSync() {
        this.f490O8oO888.waitForIdleSync();
    }

    @Override // android.app.Instrumentation
    public Activity waitForMonitor(Instrumentation.ActivityMonitor activityMonitor) {
        return this.f490O8oO888.waitForMonitor(activityMonitor);
    }

    @Override // android.app.Instrumentation
    public Activity waitForMonitorWithTimeout(Instrumentation.ActivityMonitor activityMonitor, long j7) {
        return this.f490O8oO888.waitForMonitorWithTimeout(activityMonitor, j7);
    }

    @Override // android.app.Instrumentation
    public Instrumentation.ActivityMonitor addMonitor(String str, Instrumentation.ActivityResult activityResult, boolean z6) {
        return this.f490O8oO888.addMonitor(str, activityResult, z6);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        LlLLL.m693O8oO888("BaseInstrumentationDelegate", "callActivityOnCreate: " + activity + ", taskId=" + activity.getTaskId() + ", icicle=" + bundle + ", persistentState=" + persistableBundle);
        this.f490O8oO888.callActivityOnCreate(activity, bundle, persistableBundle);
        Iterator<com.carbit.carbox.CBCore.b.IL1Iii> it = com.carbit.carboxcore.IL1Iii.m801O8().m828o0o0().iterator();
        while (it.hasNext()) {
            it.next().onActivityCreated(activity, bundle);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPostCreate(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        this.f490O8oO888.callActivityOnPostCreate(activity, bundle, persistableBundle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestoreInstanceState(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        this.f490O8oO888.callActivityOnRestoreInstanceState(activity, bundle, persistableBundle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnSaveInstanceState(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        this.f490O8oO888.callActivityOnSaveInstanceState(activity, bundle, persistableBundle);
        Iterator<com.carbit.carbox.CBCore.b.IL1Iii> it = com.carbit.carboxcore.IL1Iii.m801O8().m828o0o0().iterator();
        while (it.hasNext()) {
            it.next().onActivitySaveInstanceState(activity, bundle);
        }
    }

    @Override // android.app.Instrumentation
    public Activity newActivity(ClassLoader classLoader, String str, Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        LlLLL.m693O8oO888("BaseInstrumentationDelegate", "newActivity: className=" + str + " intent=" + intent + " ,cl=" + classLoader);
        Activity activityNewActivity = this.f490O8oO888.newActivity(classLoader, str, intent);
        StringBuilder sb = new StringBuilder();
        sb.append("newActivity: act=");
        sb.append(activityNewActivity);
        LlLLL.m693O8oO888("BaseInstrumentationDelegate", sb.toString());
        if (com.carbit.carboxcore.IL1Iii.m801O8().OoO08o()) {
            LlLLL.m695O8("BaseInstrumentationDelegate", "FAN:VS:[newActivity][act=" + activityNewActivity.toString() + "][001]");
            if (activityNewActivity.toString().contains("XXXcom.example.my_virtualdisplay.MainActivity@")) {
                LlLLL.m695O8("BaseInstrumentationDelegate", "FAN:VS:[newActivity][act=" + activityNewActivity.toString() + "][002]");
                FIActivityProxy fIActivityProxy = new FIActivityProxy(activityNewActivity);
                com.carbit.carbox.CBCore.q.I1I.m586O8oO888().m587O8oO888(fIActivityProxy);
                fIActivityProxy.mo351Ooo();
            }
        }
        return activityNewActivity;
    }

    @Override // android.app.Instrumentation
    public void addMonitor(Instrumentation.ActivityMonitor activityMonitor) {
        this.f490O8oO888.addMonitor(activityMonitor);
    }
}
