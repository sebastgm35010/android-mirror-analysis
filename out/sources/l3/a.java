package l3;

import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f53327a = "-\n";

    static void a(int i7, String str, String str2) {
        b(i7, str, str2, Boolean.FALSE);
    }

    static void b(int i7, String str, String str2, Boolean bool) {
        if (f53327a.length() + str2.length() > 3000) {
            c(i7, str);
            f53327a = "-\n";
        }
        f53327a += str2 + "\n";
        if (bool.booleanValue()) {
            c(i7, str);
            f53327a = "-\n";
        }
    }

    static void c(int i7, String str) {
        if (i7 != 4) {
            L.w(str, f53327a);
        } else {
            L.i(str, f53327a);
        }
    }
}
