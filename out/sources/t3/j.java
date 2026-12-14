package t3;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes7.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f60220a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String a(String str) {
        return str.length() > 0 ? b(str.getBytes(StandardCharsets.UTF_8)) : str;
    }

    public static String b(byte[] bArr) {
        if (bArr.length > 0) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(bArr);
                StringBuilder sb = new StringBuilder();
                for (byte b7 : bArrDigest) {
                    char[] cArr = f60220a;
                    int i7 = b7 & 255;
                    sb.append(cArr[i7 / 16]);
                    sb.append(cArr[i7 % 16]);
                }
                return sb.toString();
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
        return "";
    }
}
