package w0;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static char[] f60759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f60760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f60761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f60762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Map f60763e;

    static {
        char[] charArray = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz-_".toCharArray();
        f60759a = charArray;
        f60760b = charArray.length;
        f60761c = 0;
        f60763e = new HashMap(f60760b);
        for (int i7 = 0; i7 < f60760b; i7++) {
            f60763e.put(Character.valueOf(f60759a[i7]), Integer.valueOf(i7));
        }
    }

    public static String a(long j7) {
        StringBuilder sb = new StringBuilder();
        do {
            sb.insert(0, f60759a[(int) (j7 % ((long) f60760b))]);
            j7 /= (long) f60760b;
        } while (j7 > 0);
        return sb.toString();
    }

    public static String b() {
        String strA = a(new Date().getTime());
        if (!strA.equals(f60762d)) {
            f60761c = 0;
            f60762d = strA;
            return strA;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strA);
        sb.append(FileUtils.FILE_EXTENSION_SEPARATOR);
        int i7 = f60761c;
        f60761c = i7 + 1;
        sb.append(a(i7));
        return sb.toString();
    }
}
