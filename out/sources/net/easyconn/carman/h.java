package net.easyconn.carman;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.bridge.BleProtocolBridge;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static h f55478f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private s3.a f55479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o3.n f55480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BluetoothGattCharacteristic f55481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AtomicBoolean f55482d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r3.a f55483e = new a();

    class a implements r3.a {
        a() {
        }

        @Override // r3.a
        public void b(HashMap map) {
            BleProtocolBridge.getImpl().onReceiveVan(map);
        }

        @Override // r3.a
        public void h(q3.b bVar) {
            BleProtocolBridge.getImpl().onReceiveAppMessageConfig(bVar.b(), bVar.a(), bVar.c(), bVar.d());
        }

        @Override // r3.a
        public void i(HashMap map) {
            BleProtocolBridge.getImpl().onReceiveVan(map);
        }

        @Override // r3.a
        public void onBleHandShakeResponse(String str, boolean z6) {
            BleProtocolBridge.getImpl().onBleHandShakeResponse(str, z6);
        }

        @Override // r3.a
        public void onReceiveConsumeOilHistory(String str) {
            BleProtocolBridge.getImpl().onReceiveConsumeOilHistory(str);
        }

        @Override // r3.a
        public void onReceiveCreateVirtualView(String str) {
            BleProtocolBridge.getImpl().onReceiveCreateVirtualView(str);
        }

        @Override // r3.a
        public void onReceiveDestroyVirtualView() {
            BleProtocolBridge.getImpl().onReceiveDestroyVirtualView();
        }

        @Override // r3.a
        public void onReceiveEcBtpNotifyCarNetInfo(String str) {
            BleProtocolBridge.getImpl().onReceiveEcBtpNotifyCarNetInfo(str);
        }

        @Override // r3.a
        public void onReceiveLocation() {
            BleProtocolBridge.getImpl().onReceiveLocation();
        }

        @Override // r3.a
        public void onReceiveNaviHud(boolean z6, int i7, int i8) {
            BleProtocolBridge.getImpl().onReceiveNaviHud(z6, i7, i8);
        }

        @Override // r3.a
        public void onReceiveQueryAltitude() {
            BleProtocolBridge.getImpl().onReceiveQueryAltitude();
        }

        @Override // r3.a
        public void onReceiveQueryGps() {
            BleProtocolBridge.getImpl().onReceiveQueryGps();
        }

        @Override // r3.a
        public void onReceiveQueryTime() {
            BleProtocolBridge.getImpl().onReceiveQueryTime();
        }

        @Override // r3.a
        public void onReceiveQueryWeather() {
            BleProtocolBridge.getImpl().onReceiveQueryWeather();
        }

        @Override // r3.a
        public void onReceiveQueryWeatherNew() {
            BleProtocolBridge.getImpl().onReceiveQueryWeatherNew();
        }

        @Override // r3.a
        public void onReceiveSyncTime() {
            BleProtocolBridge.getImpl().onReceiveSyncTime();
        }

        @Override // r3.a
        public void onReceiveVanReportSupportMode() {
            BleProtocolBridge.getImpl().onReceiveVanReportSupportMode();
        }

        @Override // r3.a
        public void verifyResult(boolean z6, String str) {
            BleProtocolBridge.getImpl().verifyResult(z6, str);
        }
    }

    public interface b {
        void a(String str);
    }

    public static h c() {
        if (f55478f == null) {
            synchronized (h.class) {
                try {
                    if (f55478f == null) {
                        f55478f = new h();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f55478f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(b bVar, int i7, String str) {
        if (bVar != null) {
            bVar.a(str);
        }
    }

    public void A(BluetoothDevice bluetoothDevice, UUID uuid) {
        if (!this.f55482d.get()) {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
        } else if (this.f55480b == null) {
            L.e("setConnected: ", "hudProtocolManager is null");
        } else {
            this.f55480b.e(bluetoothDevice, Collections.singletonList(uuid), null);
        }
    }

    public void B(String str) {
        if (this.f55482d.get()) {
            this.f55480b.k(str);
        } else {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
        }
    }

    public void C(int i7) {
        if (this.f55482d.get()) {
            this.f55480b.h(i7);
        } else {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
        }
    }

    public void D(byte[] bArr) {
        if (this.f55481c == null) {
            t3.h.a("writeVirtual2 : mDataCharacteristic is null ");
        } else if (this.f55482d.get()) {
            this.f55480b.y(this.f55481c, bArr);
        } else {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
        }
    }

    public void b() {
        if (!this.f55482d.get()) {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
        } else {
            this.f55480b.f();
            this.f55481c = null;
        }
    }

    public s3.a d() {
        return this.f55479a;
    }

    public void e(Context context, final b bVar, String str, String str2) {
        if (this.f55482d.get()) {
            return;
        }
        this.f55482d.set(true);
        t3.h.c(new s3.b() { // from class: net.easyconn.carman.g
            @Override // s3.b
            public final void a(int i7, String str3) {
                h.f(bVar, i7, str3);
            }
        });
        o3.n nVar = new o3.n(context, str, str2);
        this.f55480b = nVar;
        nVar.l(this.f55483e);
        BleProtocolBridge.getImpl().init();
    }

    public void g(boolean z6) {
        if (this.f55482d.get()) {
            this.f55480b.b(z6);
        } else {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
        }
    }

    public void h(BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
        if (bluetoothGattCharacteristic.getValue() == null) {
            return;
        }
        if (!this.f55482d.get()) {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
        } else {
            this.f55481c = bluetoothGattCharacteristic;
            this.f55480b.c(bluetoothGattCharacteristic, z6);
        }
    }

    public void i(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        if (this.f55482d.get()) {
            this.f55480b.d(bluetoothGattCharacteristic);
        } else {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
        }
    }

    public void j(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
        if (bluetoothGattCharacteristic == null) {
            t3.h.a("sendHotspot2Car : characteristic is null ");
            return;
        }
        this.f55481c = bluetoothGattCharacteristic;
        t3.h.a("onFoundBluetoothGatt characteristic : " + bluetoothGattCharacteristic.getUuid().toString());
        if (this.f55482d.get()) {
            this.f55480b.g(bluetoothGatt, bluetoothGattCharacteristic, z6);
        } else {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
        }
    }

    public void k(int i7) {
        if (this.f55481c == null) {
            t3.h.a("sendAltitude : mDataCharacteristic is null ");
        } else if (this.f55482d.get()) {
            this.f55480b.m(this.f55481c, i7);
        } else {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
        }
    }

    public void l(String str, String str2) {
        if (this.f55481c == null) {
            t3.h.a("sendAppMessage : mDataCharacteristic is null ");
        } else if (this.f55482d.get()) {
            this.f55480b.n(this.f55481c, str, str2);
        } else {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
        }
    }

    public void m(String str, String str2, String str3, String str4) {
        if (this.f55481c == null) {
            t3.h.a("sendAppMessage : mDataCharacteristic is null ");
            return;
        }
        if (!this.f55482d.get()) {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
            return;
        }
        q3.a aVar = new q3.a();
        aVar.k(str);
        aVar.i(str2);
        aVar.l(str3);
        aVar.j(str4);
        this.f55480b.o(this.f55481c, aVar);
    }

    public void n() {
        if (this.f55481c == null) {
            t3.h.b("sendBuildNetRequest : characteristic is null ");
        } else if (this.f55482d.get()) {
            this.f55480b.p(this.f55481c, true);
        } else {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
        }
    }

    public void o(byte[] bArr) {
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f55481c;
        if (bluetoothGattCharacteristic == null) {
            t3.h.b("sendCarInfoType : mDataCharacteristic is null ");
        } else {
            this.f55480b.x(bluetoothGattCharacteristic, bArr);
        }
    }

    public void p(double d7, double d8, double d9, String str) {
        if (this.f55481c == null) {
            t3.h.a("sendGPS : mDataCharacteristic is null ");
            return;
        }
        if (!this.f55482d.get()) {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
            return;
        }
        q3.j jVar = new q3.j();
        jVar.e(d7);
        jVar.h(d8);
        jVar.f(d9);
        jVar.g(str);
        this.f55480b.s(this.f55481c, jVar);
    }

    public void q(String str, String str2, String str3, String str4) {
        if (this.f55481c == null) {
            t3.h.a("sendHotspot2Car : mDataCharacteristic is null ");
        } else if (this.f55482d.get()) {
            this.f55480b.q(this.f55481c, str, str2, str3, str4);
        } else {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
        }
    }

    public void r(String str, String str2, String str3, String str4, String str5) {
        if (this.f55481c == null) {
            t3.h.a("sendHotspot2Car : mDataCharacteristic is null ");
        } else if (this.f55482d.get()) {
            this.f55480b.r(this.f55481c, str, str2, str3, str4, str5);
        } else {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
        }
    }

    public void s() {
        if (this.f55481c == null) {
            t3.h.b("sendEndNavi : mDataCharacteristic is null ");
        } else if (this.f55482d.get()) {
            this.f55480b.t(this.f55481c);
        } else {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
        }
    }

    public void t(q3.k kVar) {
        if (this.f55481c == null) {
            t3.h.b("sendNaviInfo : mDataCharacteristic is null ");
        } else if (this.f55482d.get()) {
            this.f55480b.u(this.f55481c, kVar);
        } else {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
        }
    }

    public void u() {
        if (this.f55481c == null) {
            t3.h.a("sendTime : mDataCharacteristic is null ");
        } else {
            if (!this.f55482d.get()) {
                L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
                return;
            }
            Date date = new Date();
            this.f55480b.w(this.f55481c, new SimpleDateFormat("dd.MM.yyyy HH:mm:ss:zzz", Locale.getDefault()).format(date));
        }
    }

    public void v() {
        if (this.f55481c == null) {
            t3.h.a("sendTime : mDataCharacteristic is null ");
        } else if (this.f55482d.get()) {
            this.f55480b.v(this.f55481c);
        } else {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
        }
    }

    public void w(String str, int i7, int i8, int i9, int i10, int i11) {
        if (this.f55481c == null) {
            t3.h.a("sendTime : mDataCharacteristic is null ");
            return;
        }
        if (!this.f55482d.get()) {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
            return;
        }
        q3.o oVar = new q3.o();
        oVar.h(str);
        oVar.j(i7);
        oVar.l(i8);
        oVar.k(i9);
        oVar.i(i10);
        oVar.g(i11);
        this.f55480b.A(this.f55481c, oVar);
    }

    public void x(String str, int i7, int i8, int i9, int i10, int i11) {
        if (this.f55481c == null) {
            t3.h.a("sendTime : mDataCharacteristic is null ");
            return;
        }
        if (!this.f55482d.get()) {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
            return;
        }
        q3.o oVar = new q3.o();
        oVar.h(str);
        oVar.j(i7);
        oVar.l(i8);
        oVar.k(i9);
        oVar.i(i10);
        oVar.g(i11);
        this.f55480b.z(this.f55481c, oVar);
    }

    public void y(s3.a aVar) {
        if (!this.f55482d.get()) {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
        } else {
            this.f55479a = aVar;
            this.f55480b.i(aVar);
        }
    }

    public void z(int i7) {
        if (this.f55482d.get()) {
            this.f55480b.j(i7);
        } else {
            L.e("onCharacteristicWrite: ", "BleProtocolManager is not init");
        }
    }
}
