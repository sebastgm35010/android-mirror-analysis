package net.easyconn.carman.common;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.core.app.NotificationCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import com.google.android.exoplayer2.PlaybackException;
import com.huawei.hms.framework.common.ContainerUtils;
import com.mapbox.api.directions.v5.models.StepManeuver;
import java.lang.reflect.Method;
import java.util.Set;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.MediaProjectionKeeper;
import net.easyconn.carman.common.base.c0;
import net.easyconn.carman.common.base.f1;
import net.easyconn.carman.common.base.mirror.l0;
import net.easyconn.carman.common.base.o0;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.base.z0;
import net.easyconn.carman.common.base.z1;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PendingIntentUtil;

/* JADX INFO: loaded from: classes7.dex */
public class ForegroundService extends Service implements k2.c {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final Class[] f54057n0 = {Integer.TYPE, Notification.class};

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final Class[] f54058o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final Class[] f54059p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final Object[] f54060q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final Object[] f54061r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final Object[] f54062s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static CustomLayout f54063t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static z0 f54064u0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Method f54065b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Method f54066f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private Method f54067g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private NotificationManager f54068h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private View f54069i0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f54071k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private MediaProjection f54072l0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final Handler f54070j0 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final MediaProjection.Callback f54073m0 = new a();

    public static class CustomLayout extends WindowManager.LayoutParams {
        CustomLayout(int i7, int i8) {
            super(i7, i8, Build.VERSION.SDK_INT >= 26 ? 2038 : PlaybackException.ERROR_CODE_IO_NO_PERMISSION, 2009, -3);
            ((WindowManager.LayoutParams) this).gravity = 48;
        }

        void a(int i7) {
            ((WindowManager.LayoutParams) this).screenOrientation = i7;
        }
    }

    class a extends MediaProjection.Callback {
        a() {
        }

        @Override // android.media.projection.MediaProjection.Callback
        public void onStop() {
            super.onStop();
            L.ps("ForegroundService", "MediaProjection.Callback onStop()");
            ForegroundService.this.c("REASON_CALLBACK_ON_STOP");
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ WindowManager f54075b;

        b(WindowManager windowManager) {
            this.f54075b = windowManager;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ForegroundService.this.f54069i0 == null || ForegroundService.this.f54069i0.getParent() == null) {
                return;
            }
            this.f54075b.updateViewLayout(ForegroundService.this.f54069i0, ForegroundService.f54063t0);
            ForegroundService.this.f54070j0.postDelayed(this, 2000L);
        }
    }

    static {
        Class cls = Boolean.TYPE;
        f54058o0 = new Class[]{cls};
        f54059p0 = new Class[]{cls};
        f54060q0 = new Object[2];
        f54061r0 = new Object[1];
        f54062s0 = new Object[1];
    }

    public static void A(Context context) {
        Intent intent = new Intent("net.easyconn.carma.action.WHEN_EC_CONNECTED");
        intent.setClass(context, ForegroundService.class);
        I(context, intent);
    }

    public static void B(Context context) {
        Intent intent = new Intent("net.easyconn.carma.action.WHEN_EC_DISCONNECTED");
        intent.setClass(context, ForegroundService.class);
        I(context, intent);
    }

    public static void C(Context context) {
        Intent intent = new Intent("net.easyconn.carma.action.WHEN_PROJECTION_CONNECTED");
        intent.setClass(context, ForegroundService.class);
        I(context, intent);
    }

    public static void D(Context context) {
        Intent intent = new Intent("net.easyconn.carma.action.WHEN_PROJECTION_DISCONNECTED");
        intent.setClass(context, ForegroundService.class);
        I(context, intent);
    }

    private void E(WindowManager windowManager) {
        windowManager.removeViewImmediate(this.f54069i0);
        L.d("ForegroundService", "removeViewImmediate(myView)");
        this.f54069i0 = null;
    }

    private void F() {
        K(16);
    }

    public static void G(z0 z0Var) {
        f54064u0 = z0Var;
    }

    private void H(int i7, Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            startForeground(i7, notification);
            return;
        }
        if (this.f54065b != null) {
            Object[] objArr = f54060q0;
            objArr[0] = Integer.valueOf(i7);
            objArr[1] = notification;
            u(this.f54065b, objArr);
            return;
        }
        Method method = this.f54067g0;
        if (method != null) {
            Object[] objArr2 = f54062s0;
            objArr2[0] = Boolean.TRUE;
            u(method, objArr2);
            NotificationManager notificationManager = this.f54068h0;
            if (notificationManager != null) {
                notificationManager.notify(i7, notification);
            }
        }
    }

    private static void I(Context context, Intent intent) {
        try {
            context.startService(intent);
        } catch (Exception e7) {
            L.e("ForegroundService", e7);
        }
    }

    public static void J(Context context) {
        try {
            Intent intent = new Intent();
            intent.setClass(context, ForegroundService.class);
            context.stopService(intent);
        } catch (Exception e7) {
            L.e("ForegroundService", e7);
        }
    }

    private void K(int i7) {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                stopForeground(true);
                return;
            }
            Method method = this.f54066f0;
            if (method != null) {
                Object[] objArr = f54061r0;
                objArr[0] = Boolean.TRUE;
                u(method, objArr);
                return;
            }
            Method method2 = this.f54067g0;
            if (method2 != null) {
                Object[] objArr2 = f54062s0;
                objArr2[0] = Boolean.FALSE;
                u(method2, objArr2);
                NotificationManager notificationManager = this.f54068h0;
                if (notificationManager != null) {
                    notificationManager.cancel(i7);
                }
            }
        } catch (Throwable th) {
            L.e("ForegroundService", th);
        }
    }

    private void q() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(getPackageName(), "net.easyconn.carman.HomeActivity"));
        intent.setFlags(270532608);
        PendingIntent activity = PendingIntentUtil.getActivity(this, 0, intent, 0);
        if (Build.VERSION.SDK_INT >= 26) {
            r("1");
        }
        H(16, new NotificationCompat.Builder(this, "1").setContentTitle(getPackageManager().getApplicationLabel(getApplicationInfo())).setContentText(getString(R.string.app_running)).setSmallIcon(net.easyconn.carman.theme.dark.R.drawable.small_icon).setGroupAlertBehavior(1).setGroup("EasyConn").setGroupSummary(false).setDefaults(-1).setContentIntent(activity).build());
    }

    private void r(String str) {
        NotificationChannel notificationChannelA = com.blankj.utilcode.util.k.a(str, "channel", 0);
        notificationChannelA.enableLights(true);
        notificationChannelA.setLightColor(-16776961);
        notificationChannelA.setShowBadge(true);
        notificationChannelA.setLockscreenVisibility(0);
        NotificationManager notificationManager = (NotificationManager) getSystemService(StepManeuver.NOTIFICATION);
        if (notificationManager != null) {
            notificationManager.createNotificationChannel(notificationChannelA);
        }
    }

    private MediaProjection s(int i7, Intent intent) {
        MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) getSystemService("media_projection");
        if (mediaProjectionManager == null || intent == null) {
            return null;
        }
        try {
            return mediaProjectionManager.getMediaProjection(i7, intent);
        } catch (Throwable th) {
            L.e("ForegroundService", th);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x02fd A[Catch: all -> 0x02cb, TRY_LEAVE, TryCatch #1 {all -> 0x02cb, blocks: (B:107:0x02b9, B:109:0x02bd, B:111:0x02c3, B:115:0x02d4, B:114:0x02cd, B:116:0x02e5, B:118:0x02fd), top: B:125:0x02b9 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01e4  */
    private void t(Intent intent) {
        boolean zCanWrite;
        View view;
        Set<String> setKeySet;
        if (intent == null) {
            L.d("ForegroundService", "intent is null");
            return;
        }
        String action = intent.getAction();
        L.d("ForegroundService", "handleCommand() action: " + action);
        Bundle extras = intent.getExtras();
        if (extras != null && (setKeySet = extras.keySet()) != null && setKeySet.size() > 0) {
            for (String str : setKeySet) {
                L.d("ForegroundService", str + ContainerUtils.KEY_VALUE_DELIMITER + extras.get(str));
            }
        }
        if (TextUtils.equals("net.easyconn.carma.action.MEDIA_PROJECTION_RESULT", action)) {
            q();
            c("REASON_RELEASE_OLD");
            int intExtra = intent.getIntExtra("code", -1);
            this.f54072l0 = s(intExtra, (Intent) intent.getParcelableExtra("data"));
            L.d("ForegroundService", "handleCommand: MEDIA_PROJECTION_RESULT: mediaProjection=" + this.f54072l0);
            MediaProjection mediaProjection = this.f54072l0;
            if (mediaProjection == null) {
                L.e("ForegroundService", "mediaProjection is null");
            } else {
                mediaProjection.registerCallback(this.f54073m0, this.f54070j0);
                MediaProjectionKeeper.e().p(this.f54072l0);
            }
            L.d("ForegroundService", "topActivity:" + net.easyconn.carman.b.n().o() + ", onRequestMediaProjectionCallback:" + f54064u0);
            z0 z0Var = f54064u0;
            if (z0Var != null) {
                z0Var.a(this.f54072l0, intExtra);
                f54064u0 = null;
                return;
            }
            return;
        }
        if (TextUtils.equals("net.easyconn.carma.action.WHEN_EC_CONNECTED", action)) {
            return;
        }
        if (TextUtils.equals("net.easyconn.carma.action.WHEN_EC_DISCONNECTED", action)) {
            F();
            return;
        }
        if (TextUtils.equals("net.easyconn.carma.action.WHEN_PROJECTION_CONNECTED", action)) {
            L.d("ForegroundService", "WHEN_PROJECTION_CONNECTED");
            return;
        }
        if (TextUtils.equals("net.easyconn.carma.action.WHEN_PROJECTION_DISCONNECTED", action)) {
            L.d("ForegroundService", "WHEN_PROJECTION_DISCONNECTED");
            return;
        }
        if (k2.b.h(this)) {
            WindowManager windowManager = (WindowManager) getSystemService("window");
            boolean z6 = false;
            int intExtra2 = intent.getIntExtra("command", 0);
            if (intExtra2 == 100 || intExtra2 == 50 || intExtra2 == 60) {
                Activity activityP = net.easyconn.carman.b.n().p();
                if ((activityP instanceof BaseActivity) && ((BaseActivity) activityP).x() && intExtra2 != 60) {
                    L.e("ForegroundService", "Activity is showing ,skip cmd :" + intExtra2);
                    return;
                }
                int i7 = f2.b.e().w() ? 100 : 0;
                int i8 = i7;
                if (this.f54069i0 == null) {
                    this.f54069i0 = new View(this);
                }
                if (f54063t0 == null) {
                    f54063t0 = new CustomLayout(i7, i8);
                }
                if (intExtra2 == 100) {
                    View viewE = l0.d().e();
                    if (viewE != null && viewE.getLayoutDirection() == 1) {
                        z6 = true;
                    }
                    L.d("ForegroundService", "change orientation isRTL: " + z6);
                    if (z6) {
                        f54063t0.a(6);
                    } else {
                        f54063t0.a(8);
                    }
                    this.f54069i0.setBackgroundColor(SupportMenu.CATEGORY_MASK);
                } else if (intExtra2 == 50) {
                    f54063t0.a(0);
                    this.f54069i0.setBackgroundColor(InputDeviceCompat.SOURCE_ANY);
                } else {
                    f54063t0.a(1);
                    this.f54069i0.setBackgroundColor(-16711936);
                }
                if (windowManager != null) {
                    try {
                        View view2 = this.f54069i0;
                        if (view2 != null) {
                            if (view2.getParent() == null) {
                                windowManager.addView(this.f54069i0, f54063t0);
                            } else {
                                windowManager.updateViewLayout(this.f54069i0, f54063t0);
                            }
                            this.f54070j0.removeCallbacksAndMessages(null);
                            this.f54070j0.postDelayed(new b(windowManager), 2000L);
                        }
                        zCanWrite = Settings.System.canWrite(this);
                        L.d("ForegroundService", "handleCommand() Settings.System.canWrite ret: " + zCanWrite);
                        if (zCanWrite) {
                            Settings.System.putInt(getContentResolver(), "user_rotation", 1);
                        }
                    } catch (Throwable th) {
                        L.e("ForegroundService", th);
                    }
                } else {
                    zCanWrite = Settings.System.canWrite(this);
                    L.d("ForegroundService", "handleCommand() Settings.System.canWrite ret: " + zCanWrite);
                    if (zCanWrite) {
                        Settings.System.putInt(getContentResolver(), "user_rotation", 1);
                    }
                }
            } else if (intExtra2 == 200 || intExtra2 == 300) {
                try {
                    L.d("ForegroundService", "mWindow:" + windowManager + ", myView:" + this.f54069i0 + ", mCustomLayout:" + f54063t0);
                    this.f54070j0.removeCallbacksAndMessages(null);
                    if (windowManager == null || (view = this.f54069i0) == null || view.getParent() == null) {
                        z6 = true;
                    } else {
                        ViewGroup.LayoutParams layoutParams = this.f54069i0.getLayoutParams();
                        if (layoutParams instanceof WindowManager.LayoutParams) {
                            int i9 = ((WindowManager.LayoutParams) layoutParams).screenOrientation;
                            L.d("ForegroundService", "screenOrientation:" + i9);
                            if (intExtra2 == 300 && i9 == 1) {
                                E(windowManager);
                            } else if (intExtra2 == 200 && (i9 == 6 || i9 == 8 || i9 == 0)) {
                                E(windowManager);
                            } else {
                                L.w("ForegroundService", "screenOrientation (" + i9 + ")!= cmd(" + intExtra2 + ")");
                            }
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                    }
                    if (z6) {
                        boolean zCanWrite2 = Settings.System.canWrite(this);
                        L.d("ForegroundService", "handleCommand() Settings.System.canWrite ret: " + zCanWrite2);
                        if (zCanWrite2) {
                            Settings.System.putInt(getContentResolver(), "user_rotation", this.f54071k0);
                        }
                    }
                } catch (Throwable th2) {
                    L.e("ForegroundService", th2);
                }
            }
            L.v("ForegroundService", "ChangeOrientationService-->onStartCommand:" + intExtra2);
        }
    }

    private void u(Method method, Object[] objArr) {
        try {
            method.invoke(this, objArr);
        } catch (Exception e7) {
            L.e("ForegroundService", e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v() {
        Intent intent = new Intent();
        intent.putExtra("command", 200);
        t(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        Intent intent = new Intent();
        intent.putExtra("command", 300);
        t(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x() {
        Intent intent = new Intent();
        intent.putExtra("command", 100);
        t(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y() {
        Intent intent = new Intent();
        intent.putExtra("command", 50);
        t(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z() {
        Intent intent = new Intent();
        intent.putExtra("command", 60);
        t(intent);
    }

    @Override // k2.c
    public boolean a() {
        View view = this.f54069i0;
        return (view == null || view.getParent() == null) ? false : true;
    }

    @Override // k2.c
    public boolean b() {
        View view = this.f54069i0;
        if (view == null || view.getParent() == null) {
            return false;
        }
        ViewGroup.LayoutParams layoutParams = this.f54069i0.getLayoutParams();
        if (!(layoutParams instanceof WindowManager.LayoutParams)) {
            return false;
        }
        int i7 = ((WindowManager.LayoutParams) layoutParams).screenOrientation;
        return i7 == 6 || i7 == 8 || i7 == 0;
    }

    @Override // k2.c
    public void c(String str) {
        MediaProjection mediaProjection = this.f54072l0;
        if (mediaProjection != null) {
            mediaProjection.unregisterCallback(this.f54073m0);
            this.f54072l0.stop();
            this.f54072l0 = null;
            L.d("ForegroundService", "stopMediaProjection() reason:" + str);
            MediaProjectionKeeper.e().p(null);
            if ("REASON_CALLBACK_ON_STOP".equals(str)) {
                if (o0.z().T()) {
                    f1.o(0).u(true, false);
                }
                c0.p(0).x(true);
                b0 b0VarM = h0.k(x.a()).m();
                boolean zN = b0VarM.n();
                boolean zI = o0.I();
                boolean zP = z1.A().p();
                L.d("ForegroundService", "stopMediaProjection() pxcConnected:" + zN + ", isDataReceiving:" + zI + ", supportSplitMirror:" + zP);
                if (zN) {
                    if (zP) {
                        if (k2.b.j() == 100) {
                            k2.b.q(200, x.a());
                        }
                        if (zI) {
                            return;
                        }
                        l0.d().q();
                        return;
                    }
                    if (b0VarM.c0() || b0VarM.g0()) {
                        b0VarM.e1("MediaProjection onStop");
                    } else {
                        o0.z().C0(false);
                    }
                }
            }
        }
    }

    @Override // k2.c
    public void d(Context context) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f54873b.y();
            }
        });
    }

    @Override // k2.c
    public void e(Context context) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f54125b.x();
            }
        });
    }

    @Override // k2.c
    public void f(Context context) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f54874b.v();
            }
        });
    }

    @Override // k2.c
    public void g(Context context) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f54907b.z();
            }
        });
    }

    @Override // k2.c
    public void h(Context context) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f54906b.w();
            }
        });
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            this.f54071k0 = Settings.System.getInt(getContentResolver(), "user_rotation");
        } catch (Settings.SettingNotFoundException e7) {
            e7.printStackTrace();
            this.f54071k0 = 0;
        }
        k2.b.p(this);
        this.f54068h0 = (NotificationManager) getSystemService(StepManeuver.NOTIFICATION);
        try {
            this.f54065b = getClass().getMethod("startForeground", f54057n0);
            this.f54066f0 = getClass().getMethod("stopForeground", f54058o0);
        } catch (NoSuchMethodException e8) {
            L.e("ForegroundService", e8);
            this.f54066f0 = null;
            this.f54065b = null;
            try {
                this.f54067g0 = getClass().getMethod("setForeground", f54059p0);
            } catch (NoSuchMethodException e9) {
                L.e("ForegroundService", e9);
            }
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i7) {
        super.onStart(intent, i7);
        t(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i7, int i8) {
        t(intent);
        return 1;
    }
}
