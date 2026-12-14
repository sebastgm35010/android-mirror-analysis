package net.easyconn.carman.common.ftp;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f54946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f54947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f54948c;

    public d(String str) {
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length == 3) {
            this.f54946a = strArrSplit[0];
            this.f54947b = Integer.parseInt(strArrSplit[1]);
            this.f54948c = strArrSplit[2];
        } else {
            throw new IndexOutOfBoundsException("fileName format error: " + str);
        }
    }

    public String a() {
        return this.f54946a;
    }

    public int b() {
        return this.f54947b;
    }

    public String toString() {
        return "OtaLocalFileData{sid='" + this.f54946a + "', version=" + this.f54947b + ", suffix='" + this.f54948c + "'}";
    }
}
