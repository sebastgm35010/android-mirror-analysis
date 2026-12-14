package com.huawei.hianalytics.mn.no.qr;

/* JADX INFO: loaded from: classes5.dex */
public class mn {
    private static no mn = new no();

    public static void mn(int i7) {
        mn.mn(i7);
    }

    public static void no(String str, String str2) {
        if (!no() || str == null || str2 == null) {
            return;
        }
        mn.mn(4, str, str2);
    }

    public static void op(String str, String str2) {
        if (!op() || str == null || str2 == null) {
            return;
        }
        mn.mn(5, str, str2);
    }

    public static void pq(String str, String str2) {
        if (!pq() || str == null || str2 == null) {
            return;
        }
        mn.mn(6, str, str2);
    }

    public static void mn(String str, String str2) {
        if (!mn() || str == null || str2 == null) {
            return;
        }
        mn.mn(3, str, str2);
    }

    private static boolean no() {
        return mn.no(4);
    }

    private static boolean op() {
        return mn.no(5);
    }

    private static boolean pq() {
        return mn.no(6);
    }

    public static void mn(String str, String str2, Object... objArr) {
        if (!no() || str == null || str2 == null) {
            return;
        }
        mn.mn(4, str, String.format(str2, objArr));
    }

    private static boolean mn() {
        return mn.no(3);
    }
}
