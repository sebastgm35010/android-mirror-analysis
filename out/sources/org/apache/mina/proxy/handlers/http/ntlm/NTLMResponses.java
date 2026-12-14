package org.apache.mina.proxy.handlers.http.ntlm;

import androidx.work.WorkRequest;
import com.google.android.exoplayer2.C;
import com.google.common.primitives.SignedBytes;
import java.security.Key;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import net.easyconn.carman.ble.model.PacketCommand;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* JADX INFO: loaded from: classes8.dex */
public class NTLMResponses {
    public static final byte[] LM_HASH_MAGIC_CONSTANT = {75, 71, PacketCommand.COMMAND_EC_BTP_NOTIFY_CAR_NET_INFO, 33, SignedBytes.MAX_POWER_OF_TWO, 35, 36, 37};

    private static byte[] createBlob(byte[] bArr, byte[] bArr2, long j7) {
        byte[] bArr3 = {1, 1, 0, 0};
        byte[] bArr4 = {0, 0, 0, 0};
        byte[] bArr5 = {0, 0, 0, 0};
        byte[] bArr6 = {0, 0, 0, 0};
        long j8 = (j7 + 11644473600000L) * WorkRequest.MIN_BACKOFF_MILLIS;
        byte[] bArr7 = new byte[8];
        for (int i7 = 0; i7 < 8; i7++) {
            bArr7[i7] = (byte) j8;
            j8 >>>= 8;
        }
        byte[] bArr8 = new byte[bArr2.length + 20 + bArr.length + 4];
        System.arraycopy(bArr3, 0, bArr8, 0, 4);
        System.arraycopy(bArr4, 0, bArr8, 4, 4);
        System.arraycopy(bArr7, 0, bArr8, 8, 8);
        System.arraycopy(bArr2, 0, bArr8, 16, bArr2.length);
        int length = bArr2.length;
        System.arraycopy(bArr5, 0, bArr8, 16 + length, 4);
        int i8 = length + 20;
        System.arraycopy(bArr, 0, bArr8, i8, bArr.length);
        System.arraycopy(bArr6, 0, bArr8, i8 + bArr.length, 4);
        return bArr8;
    }

    private static Key createDESKey(byte[] bArr, int i7) {
        byte[] bArr2 = new byte[7];
        System.arraycopy(bArr, i7, bArr2, 0, 7);
        byte b7 = bArr2[0];
        byte b8 = bArr2[1];
        byte b9 = bArr2[2];
        byte b10 = bArr2[3];
        byte b11 = bArr2[4];
        byte b12 = bArr2[5];
        byte b13 = bArr2[6];
        byte[] bArr3 = {b7, (byte) ((b7 << 7) | ((b8 & 255) >>> 1)), (byte) ((b8 << 6) | ((b9 & 255) >>> 2)), (byte) ((b9 << 5) | ((b10 & 255) >>> 3)), (byte) ((b10 << 4) | ((b11 & 255) >>> 4)), (byte) (((b12 & 255) >>> 5) | (b11 << 3)), (byte) ((b12 << 2) | ((b13 & 255) >>> 6)), (byte) (b13 << 1)};
        oddParity(bArr3);
        return new SecretKeySpec(bArr3, "DES");
    }

    public static byte[] getLMResponse(String str, byte[] bArr) throws Exception {
        return lmResponse(lmHash(str), bArr);
    }

    public static byte[] getLMv2Response(String str, String str2, String str3, byte[] bArr, byte[] bArr2) throws Exception {
        return lmv2Response(ntlmv2Hash(str, str2, str3), bArr2, bArr);
    }

    public static byte[] getNTLM2SessionResponse(String str, byte[] bArr, byte[] bArr2) throws Exception {
        byte[] bArrNtlmHash = ntlmHash(str);
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        messageDigest.update(bArr);
        messageDigest.update(bArr2);
        byte[] bArr3 = new byte[8];
        System.arraycopy(messageDigest.digest(), 0, bArr3, 0, 8);
        return lmResponse(bArrNtlmHash, bArr3);
    }

    public static byte[] getNTLMResponse(String str, byte[] bArr) throws Exception {
        return lmResponse(ntlmHash(str), bArr);
    }

    public static byte[] getNTLMv2Response(String str, String str2, String str3, byte[] bArr, byte[] bArr2, byte[] bArr3) throws Exception {
        return getNTLMv2Response(str, str2, str3, bArr, bArr2, bArr3, System.currentTimeMillis());
    }

    public static byte[] hmacMD5(byte[] bArr, byte[] bArr2) throws Exception {
        byte[] bArr3 = new byte[64];
        byte[] bArr4 = new byte[64];
        for (int i7 = 0; i7 < 64; i7++) {
            if (i7 < bArr2.length) {
                bArr3[i7] = (byte) (bArr2[i7] ^ 54);
                bArr4[i7] = (byte) (bArr2[i7] ^ SocksProxyConstants.V4_REPLY_REQUEST_FAILED_NO_IDENTD);
            } else {
                bArr3[i7] = 54;
                bArr4[i7] = SocksProxyConstants.V4_REPLY_REQUEST_FAILED_NO_IDENTD;
            }
        }
        byte[] bArr5 = new byte[bArr.length + 64];
        System.arraycopy(bArr3, 0, bArr5, 0, 64);
        System.arraycopy(bArr, 0, bArr5, 64, bArr.length);
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        byte[] bArrDigest = messageDigest.digest(bArr5);
        byte[] bArr6 = new byte[bArrDigest.length + 64];
        System.arraycopy(bArr4, 0, bArr6, 0, 64);
        System.arraycopy(bArrDigest, 0, bArr6, 64, bArrDigest.length);
        return messageDigest.digest(bArr6);
    }

    private static byte[] lmHash(String str) throws Exception {
        byte[] bytes = str.toUpperCase().getBytes(C.ASCII_NAME);
        byte[] bArr = new byte[14];
        System.arraycopy(bytes, 0, bArr, 0, Math.min(bytes.length, 14));
        Key keyCreateDESKey = createDESKey(bArr, 0);
        Key keyCreateDESKey2 = createDESKey(bArr, 7);
        Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");
        cipher.init(1, keyCreateDESKey);
        byte[] bArr2 = LM_HASH_MAGIC_CONSTANT;
        byte[] bArrDoFinal = cipher.doFinal(bArr2);
        cipher.init(1, keyCreateDESKey2);
        byte[] bArrDoFinal2 = cipher.doFinal(bArr2);
        byte[] bArr3 = new byte[16];
        System.arraycopy(bArrDoFinal, 0, bArr3, 0, 8);
        System.arraycopy(bArrDoFinal2, 0, bArr3, 8, 8);
        return bArr3;
    }

    private static byte[] lmResponse(byte[] bArr, byte[] bArr2) throws Exception {
        byte[] bArr3 = new byte[21];
        System.arraycopy(bArr, 0, bArr3, 0, 16);
        Key keyCreateDESKey = createDESKey(bArr3, 0);
        Key keyCreateDESKey2 = createDESKey(bArr3, 7);
        Key keyCreateDESKey3 = createDESKey(bArr3, 14);
        Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");
        cipher.init(1, keyCreateDESKey);
        byte[] bArrDoFinal = cipher.doFinal(bArr2);
        cipher.init(1, keyCreateDESKey2);
        byte[] bArrDoFinal2 = cipher.doFinal(bArr2);
        cipher.init(1, keyCreateDESKey3);
        byte[] bArrDoFinal3 = cipher.doFinal(bArr2);
        byte[] bArr4 = new byte[24];
        System.arraycopy(bArrDoFinal, 0, bArr4, 0, 8);
        System.arraycopy(bArrDoFinal2, 0, bArr4, 8, 8);
        System.arraycopy(bArrDoFinal3, 0, bArr4, 16, 8);
        return bArr4;
    }

    private static byte[] lmv2Response(byte[] bArr, byte[] bArr2, byte[] bArr3) throws Exception {
        byte[] bArr4 = new byte[bArr3.length + bArr2.length];
        System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
        System.arraycopy(bArr2, 0, bArr4, bArr3.length, bArr2.length);
        byte[] bArrHmacMD5 = hmacMD5(bArr4, bArr);
        byte[] bArr5 = new byte[bArrHmacMD5.length + bArr2.length];
        System.arraycopy(bArrHmacMD5, 0, bArr5, 0, bArrHmacMD5.length);
        System.arraycopy(bArr2, 0, bArr5, bArrHmacMD5.length, bArr2.length);
        return bArr5;
    }

    private static byte[] ntlmHash(String str) throws Exception {
        return MessageDigest.getInstance("MD4").digest(str.getBytes("UnicodeLittleUnmarked"));
    }

    private static byte[] ntlmv2Hash(String str, String str2, String str3) throws Exception {
        return hmacMD5((str2.toUpperCase() + str).getBytes("UnicodeLittleUnmarked"), ntlmHash(str3));
    }

    private static void oddParity(byte[] bArr) {
        for (int i7 = 0; i7 < bArr.length; i7++) {
            byte b7 = bArr[i7];
            if (((((((((b7 >>> 7) ^ (b7 >>> 6)) ^ (b7 >>> 5)) ^ (b7 >>> 4)) ^ (b7 >>> 3)) ^ (b7 >>> 2)) ^ (b7 >>> 1)) & 1) == 0) {
                bArr[i7] = (byte) (b7 | 1);
            } else {
                bArr[i7] = (byte) (b7 & (-2));
            }
        }
    }

    public static byte[] getNTLMv2Response(String str, String str2, String str3, byte[] bArr, byte[] bArr2, byte[] bArr3, long j7) throws Exception {
        return lmv2Response(ntlmv2Hash(str, str2, str3), createBlob(bArr, bArr3, j7), bArr2);
    }
}
