package net.easyconn.carman.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.easyconn.carman.bridge.BuildConfigBridge;

/* JADX INFO: loaded from: classes8.dex */
public class Base64Encoder {
    static String TAG = "Base64Encoder";
    public static boolean aesEncode = false;
    private static final char[] chars = {'4', 'W', 'T', '6', 'J', '0', '=', 'u', 'G', 'O', 'H', '7', 'r', '2', 'e', 't', 'w', '9', 'F', 'l', 'Z', '5', '/', 'U', 'Q', 'X', 'q', 'j', 'f', 'P', 'S', 'h', 'R', 'o', 'N', 'i', 'B', 'n', 'Y', 'y', 'a', 'c', 'b', 'D', 'K', 'C', '8', '1', 'E', '3', 'k', 'd', 'm', 'v', 'M', 'z', 'p', '+', 's', 'I', 'V', 'x', 'A', 'g', 'L'};
    private static Map<Character, Byte> decoding;

    public static String GetImageStr(@Nullable String str) {
        if (str == null || str.length() == 0 || !new File(str).exists()) {
            return "";
        }
        byte[] bArr = null;
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            bArr = getByte(fileInputStream);
            fileInputStream.close();
        } catch (IOException e7) {
            L.e(TAG, e7);
        }
        return Base64.encodeToString(bArr, 0);
    }

    public static String decode(@NonNull String str) {
        initializeMaps();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(str.length());
        for (int i7 = 0; i7 < str.length(); i7 += 4) {
            Byte b7 = decoding.get(Character.valueOf(str.charAt(i7)));
            Byte b8 = decoding.get(Character.valueOf(str.charAt(i7 + 1)));
            Byte b9 = decoding.get(Character.valueOf(str.charAt(i7 + 2)));
            Byte b10 = decoding.get(Character.valueOf(str.charAt(i7 + 3)));
            if (b7 != null && b8 != null) {
                byteBufferAllocate.put((byte) (((b7.byteValue() << 2) | (b8.byteValue() >> 4)) ^ 102));
            }
            if (b9 != null && b8 != null && b9.byteValue() != 64) {
                byteBufferAllocate.put((byte) (((b8.byteValue() & 15) << 4) | (b9.byteValue() >> 2)));
                if (b10 != null && b10.byteValue() != 64) {
                    byteBufferAllocate.put((byte) (((b9.byteValue() & 3) << 6) | b10.byteValue()));
                }
            }
        }
        return new String(byteBufferAllocate.array(), 0, byteBufferAllocate.position(), StandardCharsets.UTF_8);
    }

    public static String encode(@NonNull String str) {
        return (BuildConfigBridge.getImpl().isMotorGy() && aesEncode) ? CarbitSignature.aesEncrypt(str) : encode(str.getBytes());
    }

    @Nullable
    public static byte[] getByte(@Nullable InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        ArrayList<byte[]> arrayList = new ArrayList();
        byte[] bArr = new byte[1024];
        int i7 = 0;
        while (true) {
            try {
                int i8 = inputStream.read(bArr);
                if (i8 == -1) {
                    break;
                }
                i7 += i8;
                byte[] bArr2 = new byte[i8];
                System.arraycopy(bArr, 0, bArr2, 0, i8);
                arrayList.add(bArr2);
            } catch (IOException e7) {
                L.e(TAG, e7);
                return null;
            }
        }
        byte[] bArr3 = new byte[i7];
        int length = 0;
        for (byte[] bArr4 : arrayList) {
            System.arraycopy(bArr4, 0, bArr3, length, bArr4.length);
            length += bArr4.length;
        }
        return bArr3;
    }

    @Nullable
    public static String getImageString(String str) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, new BitmapFactory.Options());
        if (bitmapDecodeFile == null) {
            return null;
        }
        Matrix matrix = new Matrix();
        float width = 150.0f / bitmapDecodeFile.getWidth();
        float height = 150.0f / bitmapDecodeFile.getHeight();
        L.i("scale", width + "++++++++++++" + height);
        matrix.postScale(width, height);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        System.out.println(strEncodeToString);
        return strEncodeToString;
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

    public static String encode(@NonNull byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        int i7 = 0;
        while (i7 <= bArr.length - 3) {
            byte b7 = bArr[i7];
            byte b8 = bArr[i7 + 1];
            byte b9 = bArr[i7 + 2];
            char[] cArr = chars;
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
            char[] cArr2 = chars;
            int i9 = b10 ^ 102;
            sb.append(cArr2[(i9 & 252) >> 2]);
            sb.append(cArr2[(i9 & 3) << 4]);
            sb.append(cArr2[64]);
            sb.append(cArr2[64]);
        } else if (length == 2) {
            byte b11 = bArr[i7];
            byte b12 = bArr[i7 + 1];
            char[] cArr3 = chars;
            int i10 = b11 ^ 102;
            sb.append(cArr3[(i10 & 252) >> 2]);
            sb.append(cArr3[((i10 & 3) << 4) | ((b12 & 240) >> 4)]);
            sb.append(cArr3[(b12 & 15) << 2]);
            sb.append(cArr3[64]);
        }
        return sb.toString();
    }
}
