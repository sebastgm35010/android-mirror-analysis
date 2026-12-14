package net.easyconn.carman.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes8.dex */
public class MD5Utils {
    public static final String TAG = "MD5Utils";
    private static final char[] hexDigits = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    @NonNull
    public static String Md5(@Nullable String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b7 : bArrDigest) {
                char[] cArr = hexDigits;
                int i7 = b7 & 255;
                sb.append(cArr[i7 / 16]);
                sb.append(cArr[i7 % 16]);
            }
            return sb.toString();
        } catch (Exception e7) {
            L.e(TAG, e7);
            return "";
        }
    }

    private static String convertToHex(@NonNull byte[] bArr) {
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

    @NonNull
    public static String getFileMD5(@NonNull File file) {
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
                    return convertToHex(messageDigest.digest());
                }
                messageDigest.update(bArr, 0, i7);
            }
        } catch (Exception e7) {
            L.e(TAG, e7);
            return "";
        }
    }

    public static String getInputStreamMD5(@NonNull InputStream inputStream) {
        byte[] bArr = new byte[8192];
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            while (true) {
                int i7 = inputStream.read(bArr, 0, 8192);
                if (i7 == -1) {
                    inputStream.close();
                    return convertToHex(messageDigest.digest());
                }
                messageDigest.update(bArr, 0, i7);
            }
        } catch (Exception e7) {
            L.e(TAG, e7);
            return null;
        }
    }

    @NonNull
    public static String Md5(@NonNull byte[] bArr) {
        if (bArr.length > 0) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(bArr);
                StringBuilder sb = new StringBuilder();
                for (byte b7 : bArrDigest) {
                    char[] cArr = hexDigits;
                    int i7 = b7 & 255;
                    sb.append(cArr[i7 / 16]);
                    sb.append(cArr[i7 % 16]);
                }
                return sb.toString();
            } catch (Exception e7) {
                L.e(TAG, e7);
            }
        }
        return "";
    }
}
