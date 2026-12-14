package net.easyconn.carman.common.bluetoothpair;

/* JADX INFO: loaded from: classes7.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f54866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f54867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f54868c;

    public void a(s sVar) {
        if (sVar != null) {
            this.f54868c = sVar.b();
            this.f54867b = sVar.d();
            this.f54866a = sVar.c();
        }
    }

    public String b() {
        return this.f54868c;
    }

    public String c() {
        return this.f54866a;
    }

    public String d() {
        return this.f54867b;
    }

    public void e(String str) {
        this.f54868c = str;
    }

    public void f(String str) {
        this.f54866a = str;
    }

    public void g(String str) {
        this.f54867b = str;
    }

    public String toString() {
        return "EcBlueToothDevice{name='" + this.f54866a + "', pin='" + this.f54867b + "', mac='" + this.f54868c + "'}";
    }
}
