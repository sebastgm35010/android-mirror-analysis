package org.joda.time;

/* JADX INFO: loaded from: classes8.dex */
public class j extends IllegalArgumentException {
    private static final long serialVersionUID = 2858712538216L;

    public j(String str) {
        super(str);
    }

    private static String a(long j7, String str) {
        String str2;
        String strE = org.joda.time.format.a.b("yyyy-MM-dd'T'HH:mm:ss.SSS").e(new k(j7));
        if (str != null) {
            str2 = " (" + str + ")";
        } else {
            str2 = "";
        }
        return "Illegal instant due to time zone offset transition (daylight savings time 'gap'): " + strE + str2;
    }

    public j(long j7, String str) {
        super(a(j7, str));
    }
}
