package net.easyconn.carman;

import android.app.Activity;
import android.app.Application;
import android.app.Notification;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import androidx.activity.result.ActivityResult;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.Set;
import net.easyconn.carman.common.base.MediaProjectionKeeper;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NotificationCreator;
import net.easyconn.carman.utils.NotifyType;
import net.easyconn.carman.utils.SystemNotifyManager;

/* JADX INFO: loaded from: classes7.dex */
public class TrueMirrorService extends Service implements net.easyconn.carman.common.base.x0.b {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static String f53768h0 = "";

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static net.easyconn.carman.common.base.z0 f53769i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static net.easyconn.carman.common.base.z0 f53770j0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final net.easyconn.carman.sdk_communication.b0 f53771b = net.easyconn.carman.sdk_communication.h0.k(this).m();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final d f53772f0 = new d();

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final BroadcastReceiver f53773g0 = new c();

    class a implements net.easyconn.carman.ec.a.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ net.easyconn.carman.common.base.z0 f53774a;

        a(net.easyconn.carman.common.base.z0 z0Var) {
            this.f53774a = z0Var;
        }

        @Override // net.easyconn.carman.ec.a.d
        public void a(int i7, Intent intent) {
            L.d("TrueMirrorService", "onResult resultCode = " + i7);
            try {
                Intent intent2 = new Intent("net.easyconn.carma.action.MEDIA_PROJECTION_RESULT");
                intent2.putExtra("code", i7);
                intent2.putExtra("data", intent);
                TrueMirrorService.q(net.easyconn.carman.common.base.x.a(), intent2);
            } catch (Throwable th) {
                L.e("TrueMirrorService", th);
            }
        }

        @Override // net.easyconn.carman.ec.a.d
        public void onError(String str) {
            L.d("TrueMirrorService", "onError message = " + str);
            net.easyconn.carman.common.base.z0 unused = TrueMirrorService.f53769i0 = null;
            net.easyconn.carman.common.base.z0 z0Var = this.f53774a;
            if (z0Var != null) {
                z0Var.b();
                this.f53774a.a(null, 0);
            }
        }
    }

    class b implements net.easyconn.carman.ec.a.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ net.easyconn.carman.common.base.z0 f53775a;

        b(net.easyconn.carman.common.base.z0 z0Var) {
            this.f53775a = z0Var;
        }

        private void b(int i7, Intent intent) {
            try {
                Intent intent2 = new Intent("net.easyconn.carma.action.MEDIA_PROJECTION_RESULT");
                intent2.putExtra("code", i7);
                intent2.putExtra("data", intent);
                TrueMirrorService.q(net.easyconn.carman.common.base.x.a(), intent2);
            } catch (Throwable th) {
                L.e("TrueMirrorService", th);
            }
        }

        @Override // net.easyconn.carman.ec.a.d
        public void a(int i7, Intent intent) {
            L.d("TrueMirrorService", "onResult resultCode = " + i7);
            b(i7, intent);
        }

        @Override // net.easyconn.carman.ec.a.d
        public void onError(String str) {
            L.d("TrueMirrorService", "onError message = " + str);
            net.easyconn.carman.common.base.z0 unused = TrueMirrorService.f53770j0 = null;
            net.easyconn.carman.common.base.z0 z0Var = this.f53775a;
            if (z0Var != null) {
                z0Var.a(null, 0);
            }
        }
    }

    class c extends BroadcastReceiver {
        c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            L.e("TrueMirrorService", "orientation changed:" + TrueMirrorService.this.getResources().getConfiguration().orientation);
        }
    }

    private static class d implements MediaProjectionKeeper.c {
        @Override // net.easyconn.carman.common.base.MediaProjectionKeeper.c
        public void b() {
            L.ps("TrueMirrorService", "MediaProjection.Callback onStop()");
            TrueMirrorService.v(10);
        }

        @Override // net.easyconn.carman.common.base.MediaProjectionKeeper.c
        public void f(boolean z6) {
        }
    }

    private void f(NotifyType notifyType) {
        NotificationCompat.Builder builderAddNotification = SystemNotifyManager.getInstance().addNotification(notifyType);
        L.d("TrueMirrorService", "addNotification() type:" + notifyType);
        if (builderAddNotification != null) {
            Notification notificationBuild = builderAddNotification.build();
            startForeground(NotificationCreator.NOTIFICATION_ID_EASYCONN, notificationBuild);
            L.d("TrueMirrorService", "addNotification() startForeground() notificationBuild:" + notificationBuild);
        }
    }

    private static String g(int i7) {
        switch (i7) {
            case 10:
                return "REASON_CALLBACK_ON_STOP";
            case 11:
                return "REASON_RELEASE_OLD";
            case 12:
                return "REASON_PXC_DISCONNECT";
            case 13:
                return "REASON_PROJECTION_DISCONNECT";
            case 14:
                return "REASON_PROJECTION_INVALID";
            case 15:
                return "REASON_PROJECTION_TYPE_CHANGED";
            case 16:
                return "REASON_SPLIT_MIRROR_TYPE_CHANGED";
            case 17:
                return "REASON_CALLBACK_ON_STOP_BY_HAND";
            default:
                return GrsBaseInfo.CountryCodeSource.UNKNOWN;
        }
    }

    private MediaProjection h(int i7, Intent intent) {
        MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) getApplicationContext().getSystemService("media_projection");
        if (mediaProjectionManager == null || intent == null) {
            return null;
        }
        try {
            return mediaProjectionManager.getMediaProjection(i7, intent);
        } catch (Throwable th) {
            L.e("TrueMirrorService", th);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private synchronized void i(Intent intent) {
        byte b7;
        String action = intent.getAction();
        if (action == null) {
            L.e("TrueMirrorService", "handleCommand() action is null");
            return;
        }
        switch (action.hashCode()) {
            case 448635645:
                if (!action.equals("net.easyconn.carma.action.MEDIA_PROJECTION_RESET")) {
                    b7 = -1;
                } else {
                    b7 = 5;
                }
                break;
            case 540264073:
                if (!action.equals("net.easyconn.carma.action.WHEN_PROJECTION_DISCONNECTED")) {
                    b7 = -1;
                } else {
                    b7 = 3;
                }
                break;
            case 1022818319:
                if (!action.equals("net.easyconn.carma.action.MEDIA_PROJECTION_RESULT")) {
                    b7 = -1;
                } else {
                    b7 = 4;
                }
                break;
            case 1606903131:
                if (!action.equals("net.easyconn.carma.action.WHEN_PROJECTION_CONNECTED")) {
                    b7 = -1;
                } else {
                    b7 = 2;
                }
                break;
            case 1842668266:
                if (!action.equals("net.easyconn.carma.action.WHEN_EC_CONNECTED")) {
                    b7 = -1;
                } else {
                    b7 = 0;
                }
                break;
            case 1947871898:
                if (!action.equals("net.easyconn.carma.action.WHEN_EC_DISCONNECTED")) {
                    b7 = -1;
                } else {
                    b7 = 1;
                }
                break;
            default:
                b7 = -1;
                break;
        }
        if (b7 == 0) {
            f(NotifyType.EC_RUNNING);
        } else if (b7 == 1) {
            l();
        } else if (b7 == 2) {
            f(NotifyType.PROJECTION_RUNNING);
        } else if (b7 == 3) {
            m(NotifyType.PROJECTION_RUNNING);
        } else if (b7 == 4) {
            f(NotifyType.TRUE_MIRROR_SERVICE_RUNNING);
            j(intent);
        } else if (b7 == 5) {
            m(NotifyType.TRUE_MIRROR_SERVICE_RUNNING);
        }
    }

    private void j(Intent intent) {
        MediaProjection mediaProjectionH;
        int intExtra = intent.getIntExtra("code", -1);
        Intent intent2 = (Intent) intent.getParcelableExtra("data");
        if (net.easyconn.carman.common.base.o0.z().l()) {
            mediaProjectionH = null;
        } else {
            v(11);
            mediaProjectionH = h(intExtra, intent2);
            L.d("TrueMirrorService", "handleCommand: MEDIA_PROJECTION_RESULT: mediaProjection=" + mediaProjectionH);
            if (mediaProjectionH != null) {
                MediaProjectionKeeper.e().p(mediaProjectionH);
            } else if (this.f53771b.g0()) {
                ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = this.f53771b.M();
                if (ecp_c2p_client_infoM == null || !ecp_c2p_client_infoM.Z()) {
                    net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.reject_mirror_permission_hint);
                } else {
                    net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.reject_mirror_permission_hint_and_restart);
                }
            }
        }
        L.d("TrueMirrorService", "topActivity:" + net.easyconn.carman.b.n().o() + "， onRequestMediaProjectionCallback:" + f53769i0 + ", onRequestMediaProjectionCallbackBySelf = " + f53770j0 + ", mediaProjection = " + mediaProjectionH);
        net.easyconn.carman.common.base.z0 z0Var = f53769i0;
        if (z0Var != null) {
            z0Var.a(mediaProjectionH, intExtra);
            f53769i0 = null;
        }
        net.easyconn.carman.common.base.z0 z0Var2 = f53770j0;
        if (z0Var2 != null) {
            z0Var2.a(mediaProjectionH, intExtra);
            f53770j0 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k(ActivityResult activityResult) {
        Intent intent = new Intent("net.easyconn.carma.action.MEDIA_PROJECTION_RESULT");
        intent.putExtra("code", activityResult.getResultCode());
        intent.putExtra("data", activityResult.getData());
        q(net.easyconn.carman.common.base.x.a(), intent);
    }

    private void l() {
        m(null);
    }

    private void m(NotifyType notifyType) {
        NotificationCompat.Builder builderClearNotification = notifyType == null ? SystemNotifyManager.getInstance().clearNotification() : SystemNotifyManager.getInstance().removeNotification(notifyType);
        L.d("TrueMirrorService", "removeNotification() type:" + notifyType);
        if (builderClearNotification == null) {
            stopForeground(true);
            L.d("TrueMirrorService", "removeNotification() stopSelf");
            stopSelf();
        } else {
            Notification notificationBuild = builderClearNotification.build();
            startForeground(NotificationCreator.NOTIFICATION_ID_EASYCONN, notificationBuild);
            L.d("TrueMirrorService", "removeNotification() startForeground() notificationBuild:" + notificationBuild);
        }
    }

    public static void n(FragmentActivity fragmentActivity, net.easyconn.carman.common.base.z0 z0Var) {
        L.d("TrueMirrorService", "requestMediaProjection() activity:" + fragmentActivity + ", callback:" + z0Var);
        MediaProjection mediaProjectionF = MediaProjectionKeeper.e().f();
        if (mediaProjectionF != null && z0Var != null) {
            z0Var.a(mediaProjectionF, -1);
        } else {
            if (f53769i0 != null) {
                return;
            }
            f53769i0 = z0Var;
            f.i();
            new net.easyconn.carman.ec.a(fragmentActivity).f(new a(z0Var));
        }
    }

    public static void o(Activity activity, net.easyconn.carman.common.base.z0 z0Var) {
        L.d("TrueMirrorService", "requestMediaProjectionBySelf() activity:" + activity + ", callback:" + z0Var + ",onRequestMediaProjectionCallbackBySelf = " + f53770j0);
        MediaProjection mediaProjectionF = MediaProjectionKeeper.e().f();
        if (mediaProjectionF != null && z0Var != null) {
            z0Var.a(mediaProjectionF, -1);
        } else {
            if (f53770j0 != null) {
                return;
            }
            f53770j0 = z0Var;
            f.i();
            net.easyconn.carman.ec.b.c(activity, new b(z0Var));
        }
    }

    public static void p(Context context) {
        L.d("TrueMirrorService", "resetMediaProjection()");
        SystemNotifyManager systemNotifyManager = SystemNotifyManager.getInstance();
        NotificationCompat.Builder builderRemoveNotification = systemNotifyManager.removeNotification(NotifyType.PROJECTION_RUNNING);
        if (builderRemoveNotification != null) {
            systemNotifyManager.notifyNotification(builderRemoveNotification.build());
        }
        t(net.easyconn.carman.common.base.x.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void q(Context context, Intent intent) {
        try {
            String action = intent.getAction();
            L.d("TrueMirrorService", "start() curAction:" + f53768h0 + ", action:" + action);
            if (!"net.easyconn.carma.action.WHEN_EC_DISCONNECTED".equals(f53768h0) || action == null || action.equals("net.easyconn.carma.action.WHEN_EC_CONNECTED") || action.equals("net.easyconn.carma.action.WHEN_PROJECTION_CONNECTED") || action.equals("net.easyconn.carma.action.MEDIA_PROJECTION_RESULT")) {
                f53768h0 = intent.getAction();
                intent.setClass(context, TrueMirrorService.class);
                if (Build.VERSION.SDK_INT >= 26) {
                    L.d("TrueMirrorService", "startForegroundService() intent:" + intent);
                    context.startForegroundService(intent);
                    return;
                }
                L.d("TrueMirrorService", "startService() intent:" + intent);
                context.startService(intent);
            }
        } catch (Exception e7) {
            L.e("TrueMirrorService", e7);
        }
    }

    public static void s(final ActivityResult activityResult) {
        if (activityResult == null || activityResult.getResultCode() != -1) {
            return;
        }
        j.p(new Runnable() { // from class: net.easyconn.carman.i2
            @Override // java.lang.Runnable
            public final void run() {
                TrueMirrorService.k(activityResult);
            }
        });
    }

    public static void t(Context context) {
        L.d("TrueMirrorService", "stop()");
        Intent intent = new Intent();
        intent.setClass(context, TrueMirrorService.class);
        context.stopService(intent);
    }

    public static void v(int i7) {
        MediaProjection mediaProjectionF = MediaProjectionKeeper.e().f();
        if (mediaProjectionF != null) {
            net.easyconn.carman.common.base.o0.z().w0(true);
            Application applicationA = net.easyconn.carman.common.base.x.a();
            MediaProjectionKeeper.e().m();
            mediaProjectionF.stop();
            L.d("TrueMirrorService", "stopMediaProjection() reason:" + g(i7));
            MediaProjectionKeeper.e().p(null);
            p(applicationA);
            h1.e().l();
            if (i7 == 10 || 17 == i7) {
                if (net.easyconn.carman.common.base.o0.z().T()) {
                    net.easyconn.carman.common.base.f1.o(0).u(true, false);
                }
                net.easyconn.carman.common.base.c0.p(0).x(true);
                net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
                boolean zN = b0VarM.n();
                boolean zI = net.easyconn.carman.common.base.o0.I();
                boolean zP = net.easyconn.carman.common.base.z1.A().p();
                L.d("TrueMirrorService", "stopMediaProjection() pxcConnected:" + zN + ", isDataReceiving:" + zI + ", supportSplitMirror:" + zP);
                if (zN) {
                    if (zP) {
                        if (k2.b.j() == 100) {
                            k2.b.q(200, net.easyconn.carman.common.base.x.a());
                        }
                    } else {
                        net.easyconn.carman.common.base.o0.z().C0(false);
                        h1.e().l();
                        if (b0VarM.c0() || b0VarM.g0()) {
                            b0VarM.e1("MediaProjection onStop");
                        }
                    }
                }
            }
        }
    }

    @Override // net.easyconn.carman.common.base.x0.b
    public void a(boolean z6) {
        if (net.easyconn.carman.common.base.z1.A().b()) {
            L.d("TrueMirrorService", "not support split mirror,skip overlay mirror fail bitmap");
            return;
        }
        L.d("TrueMirrorService", "onImageVisibleStateChanged() isVisible:" + z6);
        if (net.easyconn.carman.common.base.o0.I()) {
            if (z6) {
                h1.e().l();
                net.easyconn.carman.common.base.o0.z().w0(true);
                return;
            } else {
                h1.e().k();
                net.easyconn.carman.common.base.o0.z().w0(false);
                return;
            }
        }
        net.easyconn.carman.common.base.o0.z().w0(true);
        if (z6) {
            return;
        }
        v(17);
        h1.e().l();
        net.easyconn.carman.common.base.o0.z().N0();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        L.d("TrueMirrorService", "onCreate()");
        r();
        net.easyconn.carman.common.base.x0.i().o(this);
        MediaProjectionKeeper.e().b(this.f53772f0);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        L.d("TrueMirrorService", "onDestroy()");
        MediaProjection mediaProjectionF = MediaProjectionKeeper.e().f();
        if (mediaProjectionF != null) {
            mediaProjectionF.stop();
        }
        net.easyconn.carman.common.base.x0.i().u(this);
        MediaProjectionKeeper.e().n(this.f53772f0);
        u();
        stopForeground(true);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i7, int i8) {
        Set<String> setKeySet;
        if (intent != null) {
            L.d("TrueMirrorService", "onStartCommand() action: " + intent.getAction());
            Bundle extras = intent.getExtras();
            if (extras != null && (setKeySet = extras.keySet()) != null && !setKeySet.isEmpty()) {
                for (String str : setKeySet) {
                    L.d("TrueMirrorService", str + ContainerUtils.KEY_VALUE_DELIMITER + extras.get(str));
                }
            }
            i(intent);
        }
        return super.onStartCommand(intent, i7, i8);
    }

    public void r() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CONFIGURATION_CHANGED");
        if (Build.VERSION.SDK_INT >= 26) {
            registerReceiver(this.f53773g0, intentFilter, 2);
        } else {
            registerReceiver(this.f53773g0, intentFilter);
        }
    }

    public void u() {
        try {
            unregisterReceiver(this.f53773g0);
        } catch (Exception e7) {
            L.e("TrueMirrorService", e7);
        }
    }
}
