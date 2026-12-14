package t3;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f60213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f60214b;

    static {
        char[] cArr = {'4', 'W', 'T', '6', 'J', '0', '=', 'u', 'G', 'O', 'H', '7', 'r', '2', 'e', 't', 'w', '9', 'F', 'l', 'Z', '5', '/', 'U', 'Q', 'X', 'q', 'j', 'f', 'P', 'S', 'h', 'R', 'o', 'N', 'i', 'B', 'n', 'Y', 'y', 'a', 'c', 'b', 'D', 'K', 'C', '8', '1', 'E', '3', 'k', 'd', 'm', 'v', 'M', 'z', 'p', '+', 's', 'I', 'V', 'x', 'A', 'g', 'L'};
        f60213a = cArr;
        f60214b = new HashMap(cArr.length);
        byte b7 = 0;
        while (true) {
            char[] cArr2 = f60213a;
            if (b7 >= cArr2.length) {
                return;
            }
            f60214b.put(Character.valueOf(cArr2[b7]), Byte.valueOf(b7));
            b7 = (byte) (b7 + 1);
        }
    }

    public static String a(String str) {
        return b(str.getBytes());
    }

    public static String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        int i7 = 0;
        while (i7 <= bArr.length - 3) {
            byte b7 = bArr[i7];
            byte b8 = bArr[i7 + 1];
            byte b9 = bArr[i7 + 2];
            char[] cArr = f60213a;
            int i8 = b7 ^ 102;
            sb.append(cArr[(i8 & 252) >> 2]);
            sb.append(cArr[((i8 & 3) << 4) | ((b8 & 240) >> 4)]);
            sb.append(cArr[((b8 & 15) << 2) | ((b9 & 192) >> 6)]);
            sb.append(cArr[b9 & 63]);
            i7 += 3;
        }
        int length = bArr.length % 3;
        if (length == 1) {
            byte b10 = bArr[i7];
            char[] cArr2 = f60213a;
            int i9 = b10 ^ 102;
            sb.append(cArr2[(i9 & 252) >> 2]);
            sb.append(cArr2[(i9 & 3) << 4]);
            sb.append(cArr2[64]);
            sb.append(cArr2[64]);
        } else if (length == 2) {
            byte b11 = bArr[i7];
            byte b12 = bArr[i7 + 1];
            char[] cArr3 = f60213a;
            int i10 = b11 ^ 102;
            sb.append(cArr3[(i10 & 252) >> 2]);
            sb.append(cArr3[((i10 & 3) << 4) | ((b12 & 240) >> 4)]);
            sb.append(cArr3[(b12 & 15) << 2]);
            sb.append(cArr3[64]);
        }
        return sb.toString();
    }
}
