package net.easyconn.carman;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.utils.KeyCodeEventUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.ScreenBrightnessUtils;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile b f53895j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Application f53896a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Activity f53900e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f53897b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CopyOnWriteArrayList f53898c = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f53899d = new Handler();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Runnable f53901f = new Runnable() { // from class: net.easyconn.carman.a
        @Override // java.lang.Runnable
        public final void run() {
            this.f53792b.r();
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f53902g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Application.ActivityLifecycleCallbacks f53903h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f53904i = -1;

    class a implements Application.ActivityLifecycleCallbacks {
        a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            L.cd("ActivityStackManager", "onActivityCreated() activity: " + activity);
            b.this.f53898c.add(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            L.cd("ActivityStackManager", "onActivityDestroyed() activity: " + activity);
            b.this.f53898c.remove(activity);
            if (activity == b.this.f53900e) {
                b.this.f53900e = null;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            L.cd("ActivityStackManager", "onActivityPaused() activity: " + activity);
            b.this.s(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            L.cd("ActivityStackManager", "onActivityResumed() activity: " + activity);
            b.this.f53900e = activity;
            b.this.t(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            L.cd("ActivityStackManager", "onActivityStarted() activity: " + activity);
            if (!b.this.f53897b.contains(activity) && !b.this.f53897b.addIfAbsent(activity)) {
                L.w("ActivityStackManager", "onActivityStarted: mActivityStartStack.addIfAbsent failed, activity: " + activity);
            }
            if (BuildConfigBridge.getImpl().supportFrontMirror() || BuildConfigBridge.getImpl().isOnlySupportMirror()) {
                L.w("ActivityStackManager", "onActivityStarted: retain trueMirror!");
            } else {
                L.w("ActivityStackManager", "onActivityStarted: quit trueMirror!");
                b.this.f53899d.removeCallbacks(b.this.f53901f);
                b.this.f53899d.postDelayed(b.this.f53901f, 200L);
            }
            b.this.u(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            L.cd("ActivityStackManager", "onActivityStopped() activity: " + activity);
            if (!b.this.f53897b.remove(activity)) {
                L.w("ActivityStackManager", "onActivityStopped: mActivityStartStack.remove failed, activity=" + activity);
            }
            if (b.this.f53897b.size() == 0) {
                KeyCodeEventUtil.onApp2Background();
                L.e("ActivityStackManager", "onActivityStopped: app isBackground, flush log", true);
                VMBridge.getImpl().writeLog("ActivityStackManager onActivityStopped: app isBackground, [FLUSH LOG]", true);
                b.k(b.this);
            }
            b bVar = b.this;
            bVar.v(activity, bVar.f53897b.size());
        }
    }

    /* JADX INFO: renamed from: net.easyconn.carman.b$b, reason: collision with other inner class name */
    public static abstract class AbstractC0272b {
        public void onActivityPause(Activity activity) {
        }

        public void onActivityResume(Activity activity) {
        }

        public void onActivityStart(Activity activity) {
        }

        public void onActivityStop(Activity activity, int i7) {
        }

        public boolean removeWhenCallback(String str) {
            return false;
        }
    }

    public interface c {
    }

    private b() {
    }

    static /* synthetic */ c k(b bVar) {
        bVar.getClass();
        return null;
    }

    public static b n() {
        if (f53895j == null) {
            synchronized (b.class) {
                try {
                    if (f53895j == null) {
                        f53895j = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f53895j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        if (BuildConfigBridge.getImpl().isSdk()) {
            boolean zT = net.easyconn.carman.common.base.o0.z().T();
            L.d("ActivityStackManager", "mStopMirrorProjectionRunnable() isTrueMirror:" + zT);
            if (net.easyconn.carman.sdk_communication.h0.k(this.f53896a).m().d0()) {
                L.d("ActivityStackManager", "skip stop mirror when true mirror mode");
                return;
            }
            if (net.easyconn.carman.sdk_communication.h0.k(this.f53896a).m().U0() && BuildConfigBridge.getImpl().isPxcFloatMirror()) {
                L.d("ActivityStackManager", "skip stop mirror when float mirror mode");
                return;
            }
            if (zT) {
                net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(this.f53896a).m();
                if (b0VarM.c0()) {
                    b0VarM.e1("DAProduct type with onActivityStart");
                    return;
                }
                boolean zIsScreenOffOrLocked = ScreenBrightnessUtils.isScreenOffOrLocked();
                L.d("ActivityStackManager", "StopOverlayRunnable run() screenOffOrLocked: " + zIsScreenOffOrLocked);
                if (!zIsScreenOffOrLocked) {
                    net.easyconn.carman.sdk_communication.m.a().g(Integer.MAX_VALUE);
                }
                net.easyconn.carman.common.base.o0.z().C0(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(Activity activity) {
        synchronized (this.f53902g) {
            try {
                Iterator it = this.f53902g.iterator();
                while (it.hasNext()) {
                    AbstractC0272b abstractC0272b = (AbstractC0272b) it.next();
                    if (abstractC0272b != null) {
                        abstractC0272b.onActivityPause(activity);
                        if (abstractC0272b.removeWhenCallback("pause")) {
                            it.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(Activity activity) {
        synchronized (this.f53902g) {
            try {
                Iterator it = this.f53902g.iterator();
                while (it.hasNext()) {
                    AbstractC0272b abstractC0272b = (AbstractC0272b) it.next();
                    if (abstractC0272b != null) {
                        abstractC0272b.onActivityResume(activity);
                        if (abstractC0272b.removeWhenCallback("resume")) {
                            it.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(Activity activity) {
        synchronized (this.f53902g) {
            try {
                Iterator it = this.f53902g.iterator();
                while (it.hasNext()) {
                    AbstractC0272b abstractC0272b = (AbstractC0272b) it.next();
                    if (abstractC0272b != null) {
                        abstractC0272b.onActivityStart(activity);
                        if (abstractC0272b.removeWhenCallback(TtmlNode.START)) {
                            it.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(Activity activity, int i7) {
        synchronized (this.f53902g) {
            try {
                Iterator it = this.f53902g.iterator();
                while (it.hasNext()) {
                    AbstractC0272b abstractC0272b = (AbstractC0272b) it.next();
                    if (abstractC0272b != null) {
                        abstractC0272b.onActivityStop(activity, i7);
                        if (abstractC0272b.removeWhenCallback("pause")) {
                            it.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void m(AbstractC0272b abstractC0272b) {
        synchronized (this.f53902g) {
            try {
                if (!this.f53902g.contains(abstractC0272b)) {
                    this.f53902g.add(abstractC0272b);
                    L.d("ActivityStackManager", "addActivityLifeListener() listener:" + abstractC0272b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Activity o() {
        if (this.f53900e != null) {
            L.d("ActivityStackManager", "getLastRemainActivity: mCurrentActivity=" + this.f53900e);
            return this.f53900e;
        }
        int size = this.f53898c.size();
        if (size <= 0) {
            L.d("ActivityStackManager", "getLastRemainActivity: null");
            return null;
        }
        Activity activity = (Activity) this.f53898c.get(size - 1);
        L.d("ActivityStackManager", "getLastRemainActivity: activity=" + activity);
        return activity;
    }

    public Activity p() {
        return this.f53900e;
    }

    public boolean q() {
        return this.f53897b.size() > 0;
    }

    public void w(Application application) {
        this.f53896a = application;
        application.registerActivityLifecycleCallbacks(this.f53903h);
        L.d("ActivityStackManager", "onCreate() -->> application: " + application);
    }

    public void x(AbstractC0272b abstractC0272b) {
        synchronized (this.f53902g) {
            this.f53902g.remove(abstractC0272b);
            L.d("ActivityStackManager", "removeActivityLifeListener() listener:" + abstractC0272b);
        }
    }
}
