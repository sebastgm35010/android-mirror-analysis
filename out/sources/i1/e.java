package i1;

import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f47903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f47904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f47905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f47906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f47907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f47908f;

    public String a() {
        return this.f47904b;
    }

    public String b() {
        String str = this.f47904b + "_" + this.f47905c + FileUtils.FILE_EXTENSION_SEPARATOR + ".txt";
        int i7 = this.f47903a;
        if (i7 == 1) {
            return "pxc_" + str;
        }
        if (i7 == 2) {
            return "ble_" + str;
        }
        if (i7 != 3) {
            return null;
        }
        return "bd_" + str;
    }

    public String c() {
        return f.c(this.f47904b + FileUtils.FILE_EXTENSION_SEPARATOR + this.f47905c);
    }

    public String d() {
        return this.f47907e;
    }

    public String e() {
        return f.c(f.a("Ch5aKYcBvMv7csvw+PKPpH=="));
    }

    public String f() {
        return this.f47906d;
    }

    public String g() {
        return this.f47905c;
    }

    public void h(String str) {
        this.f47904b = str;
    }

    public void i(String str) {
        this.f47907e = str;
    }

    public void j(int i7) {
        this.f47903a = i7;
    }

    public void k(String str) {
        this.f47906d = str;
    }

    public void l(String str) {
        this.f47905c = str;
    }

    public String toString() {
        return "LicenseRequestData{type=" + this.f47903a + ", channel='" + this.f47904b + "', uuid='" + this.f47905c + "', url='" + this.f47906d + "', imei='" + this.f47907e + "', phoneModel='" + this.f47908f + "'}";
    }
}
