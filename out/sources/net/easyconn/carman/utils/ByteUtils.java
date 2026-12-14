package net.easyconn.carman.utils;

import androidx.annotation.NonNull;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes8.dex */
public class ByteUtils {
    public static String byte2HexString(byte b7) {
        String hexString = Integer.toHexString(b7);
        if (hexString.length() >= 2) {
            return hexString;
        }
        return "0" + hexString;
    }

    public static byte[] getDoubleBytes(long j7) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putDouble(j7 / 1000.0d);
        return byteBufferAllocate.array();
    }

    public static int getInt(byte[] bArr) {
        return ((bArr[3] << 24) & ViewCompat.MEASURED_STATE_MASK) | (bArr[0] & 255) | ((bArr[1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | ((bArr[2] << 16) & 16711680);
    }

    @NonNull
    public static byte[] getIntBytes(byte[] bArr, int i7) {
        bArr[0] = (byte) (i7 & 255);
        bArr[1] = (byte) ((65280 & i7) >> 8);
        bArr[2] = (byte) ((16711680 & i7) >> 16);
        bArr[3] = (byte) ((i7 & ViewCompat.MEASURED_STATE_MASK) >> 24);
        return bArr;
    }

    public static byte[] getIntBytes_2(byte[] bArr, int i7) {
        bArr[0] = (byte) (i7 & 255);
        bArr[1] = (byte) ((i7 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
        return bArr;
    }

    public static String join(CharSequence charSequence, @NonNull byte[] bArr) {
        int length = bArr.length;
        if (length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(byte2HexString(bArr[0]));
        for (int i7 = 1; i7 < length; i7++) {
            sb.append(charSequence);
            sb.append(byte2HexString(bArr[i7]));
        }
        return sb.toString();
    }
}
