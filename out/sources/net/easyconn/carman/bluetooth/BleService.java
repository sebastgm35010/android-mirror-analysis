package net.easyconn.carman.bluetooth;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.bluetooth.BluetoothGatt;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.k;
import com.mapbox.api.directions.v5.models.StepManeuver;
import net.easyconn.carman.bluetooth.action.IBleAction;
import net.easyconn.carman.bluetooth.action.IHudAction;
import net.easyconn.carman.bluetooth.action.IWrcAction;
import net.easyconn.carman.bluetooth.bean.IDevice;
import net.easyconn.carman.bluetooth.bean.IWrcDevice;
import net.easyconn.carman.bluetooth.callback.IHudCallback;
import net.easyconn.carman.bluetooth.callback.ILogCallback;
import net.easyconn.carman.bluetooth.callback.IWrcCallback;

/* JADX INFO: loaded from: classes7.dex */
public class BleService extends Service {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static BluetoothGatt f53929m0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f53930b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private net.easyconn.carman.bluetooth.c f53931f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private net.easyconn.carman.bluetooth.a f53932g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final net.easyconn.carman.bluetooth.b f53933h0 = new net.easyconn.carman.bluetooth.b();

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final net.easyconn.carman.bluetooth.callback.b f53934i0 = new net.easyconn.carman.bluetooth.callback.b();

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private IBleAction.Stub f53935j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private IWrcAction.Stub f53936k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private IHudAction.Stub f53937l0;

    class a extends IBleAction.Stub {
        a() {
        }

        @Override // net.easyconn.carman.bluetooth.action.IBleAction.Stub, net.easyconn.carman.bluetooth.action.IBleAction
        public IHudAction getHudAction() {
            return BleService.this.f53937l0;
        }

        @Override // net.easyconn.carman.bluetooth.action.IBleAction.Stub, net.easyconn.carman.bluetooth.action.IBleAction
        public IWrcAction getWrcAction() {
            return BleService.this.f53936k0;
        }

        @Override // net.easyconn.carman.bluetooth.action.IBleAction.Stub, net.easyconn.carman.bluetooth.action.IBleAction
        public void setLogCallback(ILogCallback iLogCallback) {
            w1.b.f(iLogCallback);
        }

        @Override // net.easyconn.carman.bluetooth.action.IBleAction.Stub, net.easyconn.carman.bluetooth.action.IBleAction
        public void unRegister(String str) {
            BleService.this.n();
        }
    }

    class b extends IHudAction.Stub {
        b() {
        }

        @Override // net.easyconn.carman.bluetooth.action.IHudAction.Stub, net.easyconn.carman.bluetooth.action.IHudAction
        public void changeMtu(int i7) {
            if (BleService.this.f53932g0 != null) {
                BleService.this.f53932g0.c(i7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.action.IHudAction.Stub, net.easyconn.carman.bluetooth.action.IHudAction
        public void connectDevice(IDevice iDevice) {
            if (BleService.this.f53932g0 != null) {
                BleService.this.f53932g0.d(iDevice);
            }
        }

        @Override // net.easyconn.carman.bluetooth.action.IHudAction.Stub, net.easyconn.carman.bluetooth.action.IHudAction
        public void disconnectYetDevice(boolean z6) {
            if (BleService.this.f53932g0 != null) {
                BleService.this.f53932g0.e(z6);
            }
        }

        @Override // net.easyconn.carman.bluetooth.action.IHudAction.Stub, net.easyconn.carman.bluetooth.action.IHudAction
        public IDevice getConnectedDevice() {
            if (BleService.this.f53932g0 != null) {
                return BleService.this.f53932g0.f();
            }
            return null;
        }

        @Override // net.easyconn.carman.bluetooth.action.IHudAction.Stub, net.easyconn.carman.bluetooth.action.IHudAction
        public IDevice getConnectingDevice() {
            if (BleService.this.f53932g0 != null) {
                return BleService.this.f53932g0.g();
            }
            return null;
        }

        @Override // net.easyconn.carman.bluetooth.action.IHudAction.Stub, net.easyconn.carman.bluetooth.action.IHudAction
        public void overrideMtu(int i7) {
            if (BleService.this.f53932g0 != null) {
                BleService.this.f53932g0.j(i7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.action.IHudAction.Stub, net.easyconn.carman.bluetooth.action.IHudAction
        public void readCharacteristic() {
            if (BleService.this.f53932g0 != null) {
                BleService.this.f53932g0.k();
            }
        }

        @Override // net.easyconn.carman.bluetooth.action.IHudAction.Stub, net.easyconn.carman.bluetooth.action.IHudAction
        public void registerHud(IHudCallback iHudCallback) {
            BleService.this.f53934i0.f(iHudCallback);
        }

        @Override // net.easyconn.carman.bluetooth.action.IHudAction.Stub, net.easyconn.carman.bluetooth.action.IHudAction
        public void sendHudInfo(byte[] bArr, int i7) {
            if (BleService.this.f53932g0 == null || bArr == null || bArr.length <= 0) {
                return;
            }
            BleService.this.f53932g0.l(bArr, i7);
        }

        @Override // net.easyconn.carman.bluetooth.action.IHudAction.Stub, net.easyconn.carman.bluetooth.action.IHudAction
        public void setNotificationEnabled(boolean z6) {
            if (BleService.this.f53932g0 != null) {
                BleService.this.f53932g0.m(z6);
            }
        }

        @Override // net.easyconn.carman.bluetooth.action.IHudAction.Stub, net.easyconn.carman.bluetooth.action.IHudAction
        public void startBackgroundScan() {
            if (BleService.this.f53932g0 != null) {
                BleService.this.f53932g0.n();
            }
        }

        @Override // net.easyconn.carman.bluetooth.action.IHudAction.Stub, net.easyconn.carman.bluetooth.action.IHudAction
        public void startUiScan() {
            if (BleService.this.f53932g0 != null) {
                BleService.this.f53932g0.o();
            }
        }

        @Override // net.easyconn.carman.bluetooth.action.IHudAction.Stub, net.easyconn.carman.bluetooth.action.IHudAction
        public void stopScan() {
            if (BleService.this.f53932g0 != null) {
                BleService.this.f53932g0.p();
            }
        }
    }

    class c extends IWrcAction.Stub {
        c() {
        }

        @Override // net.easyconn.carman.bluetooth.action.IWrcAction.Stub, net.easyconn.carman.bluetooth.action.IWrcAction
        public void connectDevice(IDevice iDevice) {
            if (BleService.this.f53931f0 != null) {
                BleService.this.f53931f0.c(iDevice);
            }
        }

        @Override // net.easyconn.carman.bluetooth.action.IWrcAction.Stub, net.easyconn.carman.bluetooth.action.IWrcAction
        public void disconnectYetDevice(boolean z6) {
            if (BleService.this.f53931f0 != null) {
                BleService.this.f53931f0.d(z6);
            }
        }

        @Override // net.easyconn.carman.bluetooth.action.IWrcAction.Stub, net.easyconn.carman.bluetooth.action.IWrcAction
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public IWrcDevice getConnectedDevice() {
            if (BleService.this.f53931f0 != null) {
                return BleService.this.f53931f0.e();
            }
            return null;
        }

        @Override // net.easyconn.carman.bluetooth.action.IWrcAction.Stub, net.easyconn.carman.bluetooth.action.IWrcAction
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public IWrcDevice getConnectingDevice() {
            if (BleService.this.f53931f0 != null) {
                return BleService.this.f53931f0.f();
            }
            return null;
        }

        @Override // net.easyconn.carman.bluetooth.action.IWrcAction.Stub, net.easyconn.carman.bluetooth.action.IWrcAction
        public void registerWrc(IWrcCallback iWrcCallback) {
            BleService.this.f53934i0.h(iWrcCallback);
        }

        @Override // net.easyconn.carman.bluetooth.action.IWrcAction.Stub, net.easyconn.carman.bluetooth.action.IWrcAction
        public void startBackgroundScan() {
            if (BleService.this.f53931f0 != null) {
                BleService.this.f53931f0.i();
            }
        }

        @Override // net.easyconn.carman.bluetooth.action.IWrcAction.Stub, net.easyconn.carman.bluetooth.action.IWrcAction
        public void startUiScan() {
            if (BleService.this.f53931f0 != null) {
                BleService.this.f53931f0.j();
            }
        }

        @Override // net.easyconn.carman.bluetooth.action.IWrcAction.Stub, net.easyconn.carman.bluetooth.action.IWrcAction
        public void stopScan() {
            if (BleService.this.f53931f0 != null) {
                BleService.this.f53931f0.k();
            }
        }
    }

    private class d extends BroadcastReceiver {
        private d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            w1.b.g("BleService", "onReceive() action:" + action);
            if (("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED".equals(action) || "android.bluetooth.device.action.ACL_CONNECTED".equals(action)) && w1.c.c(context)) {
                w1.c.a(context, intent, BleService.this.l());
            }
            int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1);
            if (intExtra == 10) {
                if (BleService.this.f53932g0 != null) {
                    BleService.this.f53932g0.h(false);
                }
                if (BleService.this.f53931f0 != null) {
                    BleService.this.f53931f0.g(false);
                    return;
                }
                return;
            }
            if (intExtra != 12) {
                return;
            }
            if (BleService.this.f53932g0 != null) {
                BleService.this.f53932g0.h(true);
            }
            if (BleService.this.f53931f0 != null) {
                BleService.this.f53931f0.g(true);
            }
        }

        /* synthetic */ d(BleService bleService, a aVar) {
            this();
        }
    }

    private String g(String str, String str2) {
        NotificationChannel notificationChannelA = k.a(str, str2, 0);
        notificationChannelA.setLockscreenVisibility(0);
        notificationChannelA.setVibrationPattern(new long[]{0});
        notificationChannelA.enableVibration(false);
        notificationChannelA.enableLights(false);
        NotificationManager notificationManager = (NotificationManager) getSystemService(StepManeuver.NOTIFICATION);
        if (notificationManager != null) {
            notificationManager.createNotificationChannel(notificationChannelA);
        }
        w1.b.g("BleService", "createNotificationChannel() channelId:" + str + " channelName:" + str2);
        return str;
    }

    private void h() {
        this.f53935j0 = new a();
    }

    private void i() {
        this.f53937l0 = new b();
    }

    private void j(Intent intent) {
        boolean booleanExtra = intent.getBooleanExtra("startForegroundService", false);
        w1.b.g("BleService", "initNotification() startForeground:" + booleanExtra);
        if (booleanExtra) {
            if (Build.VERSION.SDK_INT >= 26) {
                startForeground(1, com.liulishuo.filedownloader.services.a.a(this, g("ble", "ble service")).setContentTitle(getString(R.string.app_name)).setContentText(getString(R.string.app_name)).setGroupAlertBehavior(1).setGroup("EasyConn").setGroupSummary(false).setVibrate(new long[]{0}).setAutoCancel(true).setDefaults(8).build());
                w1.b.g("BleService", "startForeground!");
            } else {
                startForeground(1, new NotificationCompat.Builder(this).setContentTitle(getString(R.string.app_name)).setPriority(0).setAutoCancel(true).build());
                w1.b.g("BleService", "startForeground!!");
            }
        }
    }

    private void k() {
        this.f53936k0 = new c();
    }

    private void m() {
        if (this.f53930b == null) {
            this.f53930b = new d(this, null);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
            intentFilter.addAction("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED");
            registerReceiver(this.f53930b, intentFilter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        this.f53934i0.h(null);
        this.f53934i0.g(null);
        this.f53934i0.e(null);
        this.f53934i0.f(null);
    }

    private void o() {
        d dVar = this.f53930b;
        if (dVar != null) {
            unregisterReceiver(dVar);
            this.f53930b = null;
        }
    }

    public boolean l() {
        if (this.f53934i0.i().n() != null) {
            try {
                this.f53934i0.i().onWrcKeyEvent(0, 0);
                return true;
            } catch (RemoteException e7) {
                w1.b.c("BleService", e7);
            }
        }
        return false;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        w1.b.g("BleService", "onBind()");
        if (w1.a.f(this)) {
            m();
            this.f53933h0.a(intent.getStringArrayListExtra("KEY_SUPPORT"));
            if (this.f53933h0.c()) {
                h();
                if (this.f53933h0.d()) {
                    if (this.f53931f0 == null) {
                        this.f53931f0 = new net.easyconn.carman.bluetooth.c(getApplicationContext(), this.f53934i0);
                    }
                    k();
                }
                if (this.f53933h0.b()) {
                    if (this.f53932g0 == null) {
                        this.f53932g0 = new net.easyconn.carman.bluetooth.a(getApplicationContext(), this.f53934i0);
                    }
                    i();
                }
            }
        }
        return this.f53935j0;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        w1.b.g("BleService", "onDestroy");
        stopForeground(true);
        o();
        net.easyconn.carman.bluetooth.c cVar = this.f53931f0;
        if (cVar != null) {
            cVar.h();
        }
        net.easyconn.carman.bluetooth.a aVar = this.f53932g0;
        if (aVar != null) {
            aVar.i();
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i7, int i8) {
        w1.b.g("BleService", "onStartCommand()");
        try {
            j(intent);
            return 1;
        } catch (Throwable th) {
            w1.b.c("BleService", th);
            return 1;
        }
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        w1.b.g("BleService", "onUnbind()");
        n();
        return super.onUnbind(intent);
    }
}
