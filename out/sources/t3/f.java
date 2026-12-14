package t3;

import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {
    public static String a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (byte b7 : bArr) {
            String hexString = Integer.toHexString(b7 & 255);
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append(hexString.toUpperCase());
            sb.append(",");
        }
        return sb.replace(sb.length() - 1, sb.length(), "]").toString();
    }

    public static int b(byte[] bArr) {
        return ((bArr[3] << 24) & ViewCompat.MEASURED_STATE_MASK) | (bArr[0] & 255) | ((bArr[1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | ((bArr[2] << 16) & 16711680);
    }

    public static byte[] c(int i7) {
        return new byte[]{(byte) (i7 & 255), (byte) ((i7 >> 8) & 255), (byte) ((i7 >> 16) & 255), (byte) (i7 >>> 24)};
    }

    public static String d(CharSequence charSequence, byte[] bArr) {
        if (bArr.length <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b7 : bArr) {
            sb.append(g(b7));
            if (charSequence.length() > 0) {
                sb.append(charSequence);
            }
        }
        if (charSequence.length() > 0) {
            sb.delete(sb.length() - charSequence.length(), sb.length());
        }
        return sb.toString();
    }

    public static byte[] e(long j7) {
        return new byte[]{(byte) (j7 & 255), (byte) ((j7 >> 8) & 255), (byte) ((j7 >> 16) & 255), (byte) ((j7 >> 24) & 255), (byte) ((j7 >> 32) & 255), (byte) ((j7 >> 40) & 255), (byte) (255 & (j7 >> 48)), (byte) (j7 >> 56)};
    }

    public static byte[] f(String str, int i7) {
        if (str == null) {
            return new byte[0];
        }
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        if (bytes.length <= i7) {
            return bytes;
        }
        byte[] bArr = new byte[i7];
        System.arraycopy(bytes, 0, bArr, 0, i7);
        return bArr;
    }

    public static String g(int i7) {
        String upperCase = Integer.toHexString(i7 & 255).toUpperCase();
        if (upperCase.length() >= 2) {
            return upperCase;
        }
        return "0" + upperCase;
    }

    public static String h(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b7 : bArr) {
            sb.append(g(b7));
            sb.append(",");
        }
        sb.delete(sb.length() - 1, sb.length());
        return sb.toString();
    }
}
