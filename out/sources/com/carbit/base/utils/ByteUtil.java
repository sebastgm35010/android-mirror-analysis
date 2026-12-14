package com.carbit.base.utils;

/* JADX INFO: loaded from: classes.dex */
public class ByteUtil {
    public static int byte2int(byte[] bArr) {
        int i7 = 0;
        for (int i8 = 0; i8 < 4; i8++) {
            i7 = (i7 << 8) | (bArr[i8] & 255);
        }
        return i7;
    }

    public static short byte2short(byte[] bArr) {
        short s6 = 0;
        for (int i7 = 0; i7 < 2; i7++) {
            s6 = (short) (((short) (s6 << 8)) | (bArr[i7] & 255));
        }
        return s6;
    }

    public static byte[] byteMerger(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static byte[] byteSeparate(byte[] bArr, int i7, int i8) {
        int i9 = i8 - i7;
        byte[] bArr2 = new byte[i9];
        System.arraycopy(bArr, i7, bArr2, 0, i9);
        return bArr2;
    }

    public static short byteToShort(byte[] bArr) {
        return (short) (((short) (((short) (bArr[2] & 255)) << 8)) | ((short) (bArr[3] & 255)));
    }

    public static String bytesToHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder("");
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        for (byte b7 : bArr) {
            String hexString = Integer.toHexString(b7 & 255);
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    private static byte charToByte(char c7) {
        return (byte) "0123456789ABCDEF".indexOf(c7);
    }

    public static byte[] hexStringToBytes(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        String upperCase = str.toUpperCase();
        int length = upperCase.length() / 2;
        char[] charArray = upperCase.toCharArray();
        byte[] bArr = new byte[length];
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = i7 * 2;
            bArr[i7] = (byte) (charToByte(charArray[i8 + 1]) | (charToByte(charArray[i8]) << 4));
        }
        return bArr;
    }

    public static byte[] int2byte(int i7) {
        byte[] bArr = new byte[2];
        int i8 = 0;
        while (i8 < 4) {
            int i9 = i8 + 1;
            bArr[i8] = (byte) ((i7 >> (16 - (i9 * 8))) & 255);
            i8 = i9;
        }
        return bArr;
    }

    public static byte[] short2byte(short s6) {
        byte[] bArr = new byte[2];
        int i7 = 0;
        while (i7 < 2) {
            int i8 = i7 + 1;
            bArr[i7] = (byte) ((s6 >> (16 - (i8 * 8))) & 255);
            i7 = i8;
        }
        return bArr;
    }

    public static int toInt(byte[] bArr) {
        int i7 = 0;
        for (int i8 = 0; i8 < 4; i8++) {
            i7 += bArr[i8] << (i8 * 8);
        }
        return i7;
    }
}
