package net.easyconn.carman.common.base;

import android.net.wifi.p2p.WifiP2pDevice;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes7.dex */
public class n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f54550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f54551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f54552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f54553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WifiP2pDevice f54554e;

    public String a() {
        return this.f54550a;
    }

    public String b() {
        return this.f54551b;
    }

    public long c() {
        return this.f54553d;
    }

    public WifiP2pDevice d() {
        return this.f54554e;
    }

    public void e(String str) {
        this.f54550a = str;
    }

    public boolean equals(Object obj) {
        if (obj instanceof n2) {
            return TextUtils.equals(((n2) obj).f54554e.deviceAddress, this.f54554e.deviceAddress);
        }
        return false;
    }

    public void f(String str) {
        this.f54551b = str;
    }

    public void g(long j7) {
        this.f54553d = j7;
    }

    public void h(WifiP2pDevice wifiP2pDevice) {
        this.f54554e = wifiP2pDevice;
    }

    public String toString() {
        return "WifiDirectDevice{id='" + this.f54550a + "', name='" + this.f54551b + "', port='" + this.f54552c + "', time=" + this.f54553d + ", wifiP2pDevice=" + this.f54554e + '}';
    }
}
