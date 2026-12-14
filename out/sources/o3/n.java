package o3;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f59131a;

    public n(Context context, String str, String str2) {
        this.f59131a = new p(context);
        a(str, str2);
    }

    private void a(String str, String str2) {
        h.f59108a = str;
        h.f59109b = str2;
    }

    public void A(BluetoothGattCharacteristic bluetoothGattCharacteristic, q3.o oVar) {
        t3.h.a("writeWeatherInfoNew");
        this.f59131a.a0(bluetoothGattCharacteristic, oVar);
    }

    public void b(boolean z6) {
        this.f59131a.w(z6);
    }

    public void c(BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
        this.f59131a.y(bluetoothGattCharacteristic, z6);
    }

    public void d(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        this.f59131a.z(bluetoothGattCharacteristic);
    }

    public void e(BluetoothDevice bluetoothDevice, List list, r3.b bVar) {
        this.f59131a.A(bluetoothDevice, list, bVar);
    }

    public void f() {
        this.f59131a.B();
    }

    public void g(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
        this.f59131a.C(bluetoothGatt, bluetoothGattCharacteristic, z6);
    }

    public void h(int i7) {
        this.f59131a.D(i7);
    }

    public void i(s3.a aVar) {
        this.f59131a.J(aVar);
    }

    public void j(int i7) {
        this.f59131a.K(i7);
    }

    public void k(String str) {
        h.h(str);
    }

    public void l(r3.a aVar) {
        t3.h.a("setReceiveCallback");
        this.f59131a.L(aVar);
    }

    public void m(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i7) {
        t3.h.a("writeAltitude");
        this.f59131a.N(bluetoothGattCharacteristic, i7);
    }

    public void n(BluetoothGattCharacteristic bluetoothGattCharacteristic, String str, String str2) {
        q3.a aVar = new q3.a();
        aVar.k(str);
        aVar.j(str2);
        t3.h.a("writeAppMessage appMessage " + aVar.toString());
        this.f59131a.O(bluetoothGattCharacteristic, aVar);
    }

    public void o(BluetoothGattCharacteristic bluetoothGattCharacteristic, q3.a aVar) {
        t3.h.a("writeAppMessage appMessage " + aVar);
        this.f59131a.O(bluetoothGattCharacteristic, aVar);
    }

    public void p(BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
        t3.h.a("writeBuildNetRequest");
        this.f59131a.P(bluetoothGattCharacteristic, z6);
    }

    public void q(BluetoothGattCharacteristic bluetoothGattCharacteristic, String str, String str2, String str3, String str4) {
        t3.h.a("writeEcBtpRequestBuildNet");
        this.f59131a.Q(bluetoothGattCharacteristic, str, str2, str3, str4);
    }

    public void r(BluetoothGattCharacteristic bluetoothGattCharacteristic, String str, String str2, String str3, String str4, String str5) {
        t3.h.a("writeEcBtpRequestBuildNet");
        this.f59131a.R(bluetoothGattCharacteristic, str, str2, str3, str4, str5);
    }

    public void s(BluetoothGattCharacteristic bluetoothGattCharacteristic, q3.j jVar) {
        t3.h.a("writeGpsInfo");
        this.f59131a.S(bluetoothGattCharacteristic, jVar);
    }

    public void t(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        t3.h.a("writeNaviEnd");
        this.f59131a.T(bluetoothGattCharacteristic);
    }

    public void u(BluetoothGattCharacteristic bluetoothGattCharacteristic, q3.k kVar) {
        t3.h.a("writeNaviInfo");
        this.f59131a.U(bluetoothGattCharacteristic, kVar);
    }

    public void v(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        t3.h.a("writeSyncTime");
        this.f59131a.V(bluetoothGattCharacteristic);
    }

    public void w(BluetoothGattCharacteristic bluetoothGattCharacteristic, String str) {
        t3.h.a("writeTime");
        this.f59131a.W(bluetoothGattCharacteristic, str);
    }

    public void x(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        t3.h.a("writeVanReportSupportMode");
        this.f59131a.X(bluetoothGattCharacteristic, bArr);
    }

    public void y(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        t3.h.a("writeVirtual2");
        this.f59131a.Y(bluetoothGattCharacteristic, bArr);
    }

    public void z(BluetoothGattCharacteristic bluetoothGattCharacteristic, q3.o oVar) {
        t3.h.a("writeWeatherInfo");
        this.f59131a.Z(bluetoothGattCharacteristic, oVar);
    }
}
