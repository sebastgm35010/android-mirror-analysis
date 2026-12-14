package net.easyconn.carman.common.stats;

import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class Base64Encoder {
    private static final byte SPECIAL_CHAR = 102;
    private static final char[] chars = {'4', 'W', 'T', '6', 'J', '0', '=', 'u', 'G', 'O', 'H', '7', 'r', '2', 'e', 't', 'w', '9', 'F', 'l', 'Z', '5', '/', 'U', 'Q', 'X', 'q', 'j', 'f', 'P', 'S', 'h', 'R', 'o', 'N', 'i', 'B', 'n', 'Y', 'y', 'a', 'c', 'b', 'D', 'K', 'C', '8', '1', 'E', '3', 'k', 'd', 'm', 'v', 'M', 'z', 'p', '+', 's', 'I', 'V', 'x', 'A', 'g', 'L'};
    private static Map<Character, Byte> decoding;

    public static String decode(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (decoding == null) {
            initializeMaps();
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(str.length());
        for (int i7 = 0; i7 < str.length(); i7 += 4) {
            byte bByteValue = decoding.get(Character.valueOf(str.charAt(i7))).byteValue();
            byte bByteValue2 = decoding.get(Character.valueOf(str.charAt(i7 + 1))).byteValue();
            byte bByteValue3 = decoding.get(Character.valueOf(str.charAt(i7 + 2))).byteValue();
            byte bByteValue4 = decoding.get(Character.valueOf(str.charAt(i7 + 3))).byteValue();
            byteBufferAllocate.put((byte) (((bByteValue << 2) | (bByteValue2 >> 4)) ^ 102));
            if (bByteValue3 != 64) {
                byteBufferAllocate.put((byte) (((bByteValue2 & 15) << 4) | (bByteValue3 >> 2)));
                if (bByteValue4 != 64) {
                    byteBufferAllocate.put((byte) (((bByteValue3 & 3) << 6) | bByteValue4));
                }
            }
        }
        return new String(byteBufferAllocate.array(), 0, byteBufferAllocate.position(), StandardCharsets.UTF_8);
    }

    public static String encode(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        byte[] bytes = str.getBytes();
        StringBuilder sb = new StringBuilder();
        int i7 = 0;
        while (i7 <= bytes.length - 3) {
            byte b7 = bytes[i7];
            byte b8 = bytes[i7 + 1];
            byte b9 = bytes[i7 + 2];
            char[] cArr = chars;
            int i8 = b7 ^ SPECIAL_CHAR;
            sb.append(cArr[(i8 & 252) >> 2]);
            sb.append(cArr[((i8 & 3) << 4) | ((b8 & 240) >> 4)]);
            sb.append(cArr[((b8 & 15) << 2) | ((b9 & 192) >> 6)]);
            sb.append(cArr[b9 & 63]);
            i7 += 3;
        }
        int length = bytes.length % 3;
        if (length == 1) {
            byte b10 = bytes[i7];
            char[] cArr2 = chars;
            int i9 = b10 ^ SPECIAL_CHAR;
            sb.append(cArr2[(i9 & 252) >> 2]);
            sb.append(cArr2[(i9 & 3) << 4]);
            sb.append(cArr2[64]);
            sb.append(cArr2[64]);
        } else if (length == 2) {
            byte b11 = bytes[i7];
            byte b12 = bytes[i7 + 1];
            char[] cArr3 = chars;
            int i10 = b11 ^ SPECIAL_CHAR;
            sb.append(cArr3[(i10 & 252) >> 2]);
            sb.append(cArr3[((i10 & 3) << 4) | ((b12 & 240) >> 4)]);
            sb.append(cArr3[(b12 & 15) << 2]);
            sb.append(cArr3[64]);
        }
        return sb.toString();
    }

    public static synchronized void initializeMaps() {
        if (decoding != null) {
            return;
        }
        decoding = new HashMap(chars.length);
        byte b7 = 0;
        while (true) {
            char[] cArr = chars;
            if (b7 >= cArr.length) {
                return;
            }
            decoding.put(Character.valueOf(cArr[b7]), Byte.valueOf(b7));
            b7 = (byte) (b7 + 1);
        }
    }
}
