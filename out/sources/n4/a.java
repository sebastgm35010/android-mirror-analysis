package n4;

import android.bluetooth.BluetoothDevice;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BluetoothDevice f53581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C0269a f53582b;

    /* JADX INFO: renamed from: n4.a$a, reason: collision with other inner class name */
    public static class C0269a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f53583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f53584b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f53585c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f53586d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f53587e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f53588f;

        public static C0269a a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            C0269a c0269a = new C0269a();
            c0269a.f53583a = jSONObject.optString("ssid");
            c0269a.f53584b = jSONObject.optString("pwd");
            c0269a.f53585c = jSONObject.optString("auth");
            c0269a.f53586d = jSONObject.optString("mac");
            c0269a.f53587e = jSONObject.optString("name");
            c0269a.f53588f = jSONObject.optInt("mode");
            return c0269a;
        }

        public String b() {
            return this.f53585c;
        }

        public String c() {
            return this.f53586d;
        }

        public int d() {
            return this.f53588f;
        }

        public String e() {
            return this.f53587e;
        }

        public String f() {
            return this.f53584b;
        }

        public String g() {
            return this.f53583a;
        }

        public String toString() {
            return "CarNetDeviceInfo{ssid='" + this.f53583a + "', pwd='" + this.f53584b + "', auth='" + this.f53585c + "', mac='" + this.f53586d + "', name='" + this.f53587e + "', mode=" + this.f53588f + '}';
        }
    }

    public a(BluetoothDevice bluetoothDevice, C0269a c0269a) {
        this.f53581a = bluetoothDevice;
        this.f53582b = c0269a;
    }

    public C0269a a() {
        return this.f53582b;
    }

    public BluetoothDevice b() {
        return this.f53581a;
    }

    public String toString() {
        return "BluetoothP2pDevice{phoneBtDevice=" + this.f53581a + ", carNetDeviceInfo=" + this.f53582b + '}';
    }
}
