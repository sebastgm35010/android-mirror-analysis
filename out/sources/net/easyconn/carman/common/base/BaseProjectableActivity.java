package net.easyconn.carman.common.base;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.work.WorkRequest;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.common.base.mirror.MirrorBasePresentation;
import net.easyconn.carman.common.dialog.VirtualBaseDialog;
import net.easyconn.carman.common.httpapi.HttpCache;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.common.view.DefaultCoverLayout;
import net.easyconn.carman.utils.KeyCodeEventUtil;
import net.easyconn.carman.utils.KeyboardStatus;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BaseProjectableActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static String f54127w0 = "BaseProjectableActivity";

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private static boolean f54128x0 = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Runnable f54131b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    protected Dialog f54132f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    protected VirtualBaseDialog f54133g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    protected boolean f54134h0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f54137k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f54138l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    protected View f54139m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private String f54140n0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    protected BaseCoverLayout f54142p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    protected MirrorBasePresentation f54143q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private Runnable f54144r0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static Handler f54129y0 = new a(Looper.getMainLooper());

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static float f54130z0 = 0.01f;
    public static long A0 = 0;
    public static AtomicBoolean B0 = new AtomicBoolean(false);
    public static AtomicBoolean C0 = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private List f54135i0 = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private volatile boolean f54136j0 = true;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    protected h1 f54141o0 = h1.STANDARD;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    protected d f54145s0 = new b();

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f54146t0 = false;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final Collection f54147u0 = Collections.synchronizedCollection(new ArrayList());

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private final Collection f54148v0 = Collections.synchronizedCollection(new ArrayList());

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 4369) {
                return;
            }
            Object obj = message.obj;
            if (obj instanceof BaseProjectableActivity) {
                BaseProjectableActivity baseProjectableActivity = (BaseProjectableActivity) obj;
                if (baseProjectableActivity.w()) {
                    baseProjectableActivity.B();
                } else {
                    baseProjectableActivity.z();
                }
            }
        }
    }

    class b extends d {
        b() {
            super();
        }

        @Override // net.easyconn.carman.common.base.BaseProjectableActivity.d, java.lang.Runnable
        public void run() {
            L.d(BaseProjectableActivity.f54127w0, "mDarkScreenLaterWithLightRunnable , isShow() = " + BaseProjectableActivity.this.x());
            if (BaseProjectableActivity.this.x()) {
                if (KeyboardStatus.isKeyboardShow()) {
                    BaseProjectableActivity.f54129y0.removeCallbacks(BaseProjectableActivity.this.f54145s0);
                    BaseProjectableActivity.f54129y0.postDelayed(BaseProjectableActivity.this.f54145s0, 1000L);
                    return;
                }
                super.run();
                Window window = BaseProjectableActivity.this.getWindow();
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (attributes.screenBrightness != -1.0f) {
                    attributes.screenBrightness = -1.0f;
                    window.setAttributes(attributes);
                }
                BaseProjectableActivity.this.f54136j0 = false;
                if (BaseProjectableActivity.this.f54131b != null) {
                    BaseProjectableActivity.f54129y0.removeCallbacks(BaseProjectableActivity.this.f54131b);
                    BaseProjectableActivity.f54129y0.postDelayed(BaseProjectableActivity.this.f54131b, this.f54152f0);
                }
            }
        }
    }

    static class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WeakReference f54150b;

        c(BaseProjectableActivity baseProjectableActivity) {
            this.f54150b = new WeakReference(baseProjectableActivity);
        }

        @Override // java.lang.Runnable
        public void run() {
            L.d(BaseProjectableActivity.f54127w0, "DarkAbleActivity");
            BaseProjectableActivity baseProjectableActivity = (BaseProjectableActivity) this.f54150b.get();
            if (baseProjectableActivity != null) {
                if (KeyboardStatus.isKeyboardShow()) {
                    BaseProjectableActivity.f54129y0.removeCallbacks(baseProjectableActivity.f54145s0);
                    BaseProjectableActivity.f54129y0.postDelayed(baseProjectableActivity.f54145s0, 1000L);
                    return;
                }
                if (!baseProjectableActivity.x() || baseProjectableActivity.isDestroyed() || !baseProjectableActivity.w()) {
                    if (baseProjectableActivity.w()) {
                        return;
                    }
                    baseProjectableActivity.z();
                } else {
                    Window window = baseProjectableActivity.getWindow();
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.screenBrightness = BaseProjectableActivity.f54130z0;
                    window.setAttributes(attributes);
                }
            }
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f54151b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public long f54152f0 = 100000;

        public d() {
        }

        public void a(long j7) {
            L.d(BaseProjectableActivity.f54127w0, "setLaterTime === " + j7);
            this.f54152f0 = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f54151b = System.currentTimeMillis();
            L.ps(BaseProjectableActivity.f54127w0, "laterTime === " + this.f54152f0);
        }
    }

    private boolean M(View view, float f7, float f8) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i7 = iArr[0];
        int i8 = iArr[1];
        return f8 >= ((float) i8) && f8 <= ((float) (view.getMeasuredHeight() + i8)) && f7 >= ((float) i7) && f7 <= ((float) (view.getMeasuredWidth() + i7));
    }

    public static boolean v() {
        Activity activityP = net.easyconn.carman.b.n().p();
        if (activityP != null) {
            return net.easyconn.carman.sdk_communication.h0.k(activityP).m().a0();
        }
        return false;
    }

    public synchronized void A(boolean z6) {
        boolean z7;
        if (!z6) {
            try {
                z7 = x();
            } catch (Throwable th) {
                throw th;
            }
        }
        L.d(f54127w0, "lightScreen 当前亮度: " + getWindow().getAttributes().screenBrightness + "  isShowing(): " + C0 + ", ignoreBackground: " + z6);
        f54129y0.removeCallbacksAndMessages(null);
        if (z7 && getWindow().getAttributes().screenBrightness != -1.0f) {
            Window window = getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.screenBrightness = -1.0f;
            window.setAttributes(attributes);
        }
    }

    public synchronized void B() {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(this).m();
        if (!b0VarM.n() || b0VarM.a0()) {
            if (OpenMirrorAppBridge.getImpl().isFloatMirror()) {
                return;
            }
            if (w() && !b0VarM.d0() && this.f54145s0 != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                d dVar = this.f54145s0;
                if (jCurrentTimeMillis - dVar.f54151b > 1000) {
                    f54129y0.removeCallbacks(dVar);
                    this.f54145s0.a(WorkRequest.MIN_BACKOFF_MILLIS);
                    f54129y0.post(this.f54145s0);
                    L.d(f54127w0, "lightScreenAndDarkLater");
                }
            }
        }
    }

    public synchronized void C() {
        d dVar;
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(this).m();
        if (!b0VarM.n() || b0VarM.a0()) {
            if (w() && !b0VarM.g0() && (dVar = this.f54145s0) != null) {
                f54129y0.removeCallbacks(dVar);
                this.f54145s0.a(2000L);
                f54129y0.post(this.f54145s0);
            }
        }
    }

    public void D(boolean z6) {
        L.d(f54127w0, "keyboardState = " + z6 + ",keyboardStateWhenConnected = " + f54128x0);
        if (!w() || z6 == f54128x0) {
            return;
        }
        if (z6) {
            z();
            L.d(f54127w0, "lightScreen");
        } else {
            B();
            L.d(f54127w0, "lightScreenAndDarkLater");
        }
        f54128x0 = z6;
    }

    public void E(Runnable runnable) {
        if (runnable == null || !this.f54148v0.contains(runnable)) {
            return;
        }
        this.f54148v0.remove(runnable);
        L.d(f54127w0, "removeOnResumeRunnable: " + runnable);
    }

    public void F(Runnable runnable) {
        this.f54147u0.remove(runnable);
    }

    public void G(Runnable runnable) {
        if (runnable != null) {
            if (!x()) {
                runnable.run();
            } else {
                if (this.f54147u0.contains(runnable)) {
                    return;
                }
                this.f54147u0.add(runnable);
            }
        }
    }

    public void H(Runnable runnable) {
        if (runnable != null) {
            if (x()) {
                runnable.run();
                return;
            }
            if (!this.f54148v0.contains(runnable)) {
                this.f54148v0.add(runnable);
            }
            if (this.f54148v0.size() > 100) {
                Collection collection = this.f54148v0;
                collection.remove(collection.iterator().next());
            }
        }
    }

    public void I(Runnable runnable) {
        this.f54144r0 = runnable;
    }

    public void J(String str) {
        this.f54140n0 = str;
    }

    public abstract void K();

    public void L(z0 z0Var) {
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        for (int i7 = 0; i7 < motionEvent.getPointerCount(); i7++) {
            if (M(l2.s.c().d(), motionEvent.getX(i7), motionEvent.getY(i7))) {
                return super.dispatchTouchEvent(motionEvent);
            }
        }
        if (!f54129y0.hasMessages(4369)) {
            Handler handler = f54129y0;
            handler.sendMessage(handler.obtainMessage(4369, this));
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i7, int i8, Intent intent) {
        this.f54134h0 = false;
        Iterator it = this.f54135i0.iterator();
        if (it.hasNext()) {
            com.google.android.libraries.navigation.internal.zi.q.a(it.next());
            throw null;
        }
        super.onActivityResult(i7, i8, intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f54131b = new c(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        f54129y0.removeCallbacks(this.f54131b);
        this.f54131b = null;
        this.f54139m0 = null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i7, KeyEvent keyEvent) {
        BaseCoverLayout baseCoverLayout;
        if (i7 == 4 && (baseCoverLayout = this.f54142p0) != null && baseCoverLayout.isShowing() && this.f54142p0.onBackPressed()) {
            return true;
        }
        KeyCodeEventUtil.onKeyDown(i7, keyEvent);
        return super.onKeyDown(i7, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i7, KeyEvent keyEvent) {
        BaseCoverLayout baseCoverLayout;
        if (i7 == 4 && (baseCoverLayout = this.f54142p0) != null && baseCoverLayout.isShowing() && this.f54142p0.onBackPressed()) {
            return true;
        }
        return super.onKeyLongPress(i7, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyMultiple(int i7, int i8, KeyEvent keyEvent) {
        BaseCoverLayout baseCoverLayout;
        if (i7 == 4 && (baseCoverLayout = this.f54142p0) != null && baseCoverLayout.isShowing() && this.f54142p0.onBackPressed()) {
            return true;
        }
        return super.onKeyMultiple(i7, i8, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        z();
        if (!net.easyconn.carman.j.j()) {
            C0.set(false);
            this.f54137k0 = System.currentTimeMillis();
            this.f54138l0 = true;
        }
        synchronized (this.f54147u0) {
            try {
                Iterator it = this.f54147u0.iterator();
                while (it.hasNext()) {
                    runOnUiThread((Runnable) it.next());
                }
                this.f54147u0.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        C0.set(true);
        this.f54138l0 = true;
        if (!w() || OpenMirrorAppBridge.getImpl().isFloatMirror()) {
            z();
        } else {
            B();
        }
        super.onResume();
        o0.z().u0(this);
        l2.g.r(this);
        if (this.f54148v0.size() > 0) {
            for (Runnable runnable : this.f54148v0) {
                L.d(f54127w0, "onResume() waitExecuteRunnable: " + runnable);
                runnable.run();
            }
        }
        this.f54148v0.clear();
        o0.z().q0(o0.z().T());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i7) {
        super.onTrimMemory(i7);
        HttpCache.getInstance().cleanExpireEntry();
    }

    public void p(boolean z6) {
        this.f54146t0 = z6;
        if (z6) {
            return;
        }
        z();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i7) {
        if (i7 > 0) {
            this.f54134h0 = true;
        }
        L.ps(f54127w0, "startActivityForResult requestCode:" + i7);
        super.startActivityForResult(intent, i7);
    }

    public BaseCoverLayout t() {
        if (this.f54142p0 == null) {
            this.f54142p0 = new DefaultCoverLayout(this);
        }
        return this.f54142p0;
    }

    public MirrorBasePresentation u() {
        return this.f54143q0;
    }

    public final boolean w() {
        return this.f54146t0;
    }

    public boolean x() {
        return C0.get();
    }

    public boolean y() {
        return net.easyconn.carman.sdk_communication.h0.k(this).m().w0();
    }

    public void z() {
        A(false);
    }
}
