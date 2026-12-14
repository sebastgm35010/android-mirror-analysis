package net.easyconn.server;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f58646a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ArrayList f58647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SparseArray f58648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static SparseIntArray f58649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char[] f58650e = {'B', 'n', 'Y', 'y', 'a', 'c', 'b', 'D', 'K', 'C', '0', '2', 'E', '5', 'k', 'd', 'm', 'v', 'M', 'z', 'p', '+', 's', 'I', 'V', 'x', 'A', 'g', 'L', 'u', 'G', 'O', 'H', '7', 'r', '1', 'e', 't', 'w', '8', 'F', 'l', 'Z', '4', '/', 'U', 'Q', 'X', 'q', 'j', 'f', 'P', 'S', 'h', 'R', 'o', 'N', 'i', '3', 'W', 'T', '6', 'J', '9', '='};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final char[] f58651f = {'4', 'W', 'T', '6', 'J', '0', '=', 'u', 'G', 'O', 'H', '7', 'r', '2', 'e', 't', 'w', '9', 'F', 'l', 'Z', '5', '/', 'U', 'Q', 'X', 'q', 'j', 'f', 'P', 'S', 'h', 'R', 'o', 'N', 'i', 'B', 'n', 'Y', 'y', 'a', 'c', 'b', 'D', 'K', 'C', '8', '1', 'E', '3', 'k', 'd', 'm', 'v', 'M', 'z', 'p', '+', 's', 'I', 'V', 'x', 'A', 'g', 'L'};

    public static String a(String str) {
        c();
        StringBuilder sb = new StringBuilder();
        for (int i7 = 0; i7 < str.length(); i7 += 4) {
            int i8 = f58649d.get(str.charAt(i7));
            int i9 = f58649d.get(str.charAt(i7 + 1));
            int i10 = f58649d.get(str.charAt(i7 + 2));
            int i11 = f58649d.get(str.charAt(i7 + 3));
            sb.append((char) (((i8 << 2) | (i9 >> 4)) ^ 102));
            if (i10 != 64) {
                sb.append((char) (((i9 & 15) << 4) | (i10 >> 2)));
                if (i11 != 64) {
                    sb.append((char) (((i10 & 3) << 6) | i11));
                }
            }
        }
        return sb.toString();
    }

    public static String b(String str) {
        byte[] bytes = str.getBytes();
        StringBuilder sb = new StringBuilder();
        int i7 = 0;
        while (i7 <= bytes.length - 3) {
            byte b7 = bytes[i7];
            byte b8 = bytes[i7 + 1];
            byte b9 = bytes[i7 + 2];
            char[] cArr = f58651f;
            int i8 = b7 ^ 102;
            sb.append(cArr[(i8 & 252) >> 2]);
            sb.append(cArr[((i8 & 3) << 4) | ((b8 & 240) >> 4)]);
            sb.append(cArr[((b8 & 15) << 2) | ((b9 & 192) >> 6)]);
            sb.append(cArr[b9 & 63]);
            i7 += 3;
        }
        int length = bytes.length % 3;
        if (length == 1) {
            byte b10 = bytes[i7];
            char[] cArr2 = f58651f;
            int i9 = b10 ^ 102;
            sb.append(cArr2[(i9 & 252) >> 2]);
            sb.append(cArr2[(i9 & 3) << 4]);
            sb.append(cArr2[64]);
            sb.append(cArr2[64]);
        } else if (length == 2) {
            byte b11 = bytes[i7];
            byte b12 = bytes[i7 + 1];
            char[] cArr3 = f58651f;
            int i10 = b11 ^ 102;
            sb.append(cArr3[(i10 & 252) >> 2]);
            sb.append(cArr3[((i10 & 3) << 4) | ((b12 & 240) >> 4)]);
            sb.append(cArr3[(b12 & 15) << 2]);
            sb.append(cArr3[64]);
        }
        return sb.toString();
    }

    public static void c() {
        if (f58646a) {
            return;
        }
        f58646a = true;
        char[] cArr = f58650e;
        f58647b = new ArrayList(cArr.length);
        for (char c7 : cArr) {
            f58647b.add(Character.valueOf(c7));
        }
        f58648c = new SparseArray();
        f58649d = new SparseIntArray();
        for (int i7 = 0; i7 < f58650e.length; i7++) {
            f58648c.put(i7, (Character) f58647b.get(i7));
            f58649d.put(((Character) f58647b.get(i7)).charValue(), i7);
        }
    }
}
