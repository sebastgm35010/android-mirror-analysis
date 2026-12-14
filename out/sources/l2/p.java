package l2;

import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f53297a = "p";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f53298b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    private static String a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i7 = 0; i7 < bArr.length; i7++) {
            int i8 = (bArr[i7] >>> 4) & 15;
            int i9 = 0;
            while (true) {
                if (i8 < 0 || i8 > 9) {
                    stringBuffer.append((char) (i8 + 87));
                } else {
                    stringBuffer.append((char) (i8 + 48));
                }
                i8 = bArr[i7] & 15;
                int i10 = i9 + 1;
                if (i9 >= 1) {
                    break;
                }
                i9 = i10;
            }
        }
        return stringBuffer.toString();
    }

    public static String b(File file) {
        if (!file.isFile()) {
            return "";
        }
        byte[] bArr = new byte[8192];
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            while (true) {
                int i7 = fileInputStream.read(bArr, 0, 8192);
                if (i7 == -1) {
                    fileInputStream.close();
                    return a(messageDigest.digest());
                }
                messageDigest.update(bArr, 0, i7);
            }
        } catch (Exception e7) {
            L.e(f53297a, e7);
            return "";
        }
    }
}
