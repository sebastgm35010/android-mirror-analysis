package t3;

import android.util.Log;
import com.google.common.primitives.UnsignedBytes;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {
    private static byte a(int i7, boolean z6) {
        int i8 = i7 & 127;
        Log.d("ProtocolGenerator", "创建头部: seq=" + i8 + ", tail=" + z6);
        byte b7 = (byte) i8;
        Log.d("ProtocolGenerator", "创建头部: seq=" + i8 + ", tail=" + z6);
        if (z6) {
            b7 = (byte) (b7 | UnsignedBytes.MAX_POWER_OF_TWO);
        }
        Log.d("ProtocolGenerator", "创建头部完成: 0x" + String.format("%02X", Byte.valueOf(b7)));
        return b7;
    }

    public static List b(byte[] bArr, int i7) {
        ArrayList arrayList = new ArrayList();
        if (bArr == null || bArr.length == 0) {
            Log.d("ProtocolGenerator", "数据为空");
            return arrayList;
        }
        if (i7 <= 0) {
            Log.d("ProtocolGenerator", "数据包大小必须大于0");
            return arrayList;
        }
        int length = bArr.length;
        Log.d("ProtocolGenerator", "开始分割数据，总大小: " + length + " 字节");
        Log.d("ProtocolGenerator", "每个包最大数据大小: " + i7 + " 字节");
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            int i10 = length - i8;
            int iMin = Math.min(i10, i7);
            boolean z6 = i10 <= i7;
            byte[] bArr2 = new byte[iMin + 1];
            bArr2[0] = a(i9, z6);
            System.arraycopy(bArr, i8, bArr2, 1, iMin);
            arrayList.add(bArr2);
            c(i9, z6, iMin, bArr2[0]);
            i8 += iMin;
            i9++;
            if (i9 > 127) {
                Log.d("ProtocolGenerator", "序列号重置为0");
                i9 = 0;
            }
        }
        Log.d("ProtocolGenerator", "数据分割完成，共生成 " + arrayList.size() + " 个包");
        return arrayList;
    }

    private static void c(int i7, boolean z6, int i8, byte b7) {
        int i9 = b7 & 255;
        Log.d("ProtocolGenerator", String.format("包 %d: tail=%d, seq=%d, 数据大小=%d, 头部=0x%02X(%s), 总大小=%d字节", Integer.valueOf(i7), Integer.valueOf(z6 ? 1 : 0), Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9), String.format("%8s", Integer.toBinaryString(i9)).replace(' ', '0'), Integer.valueOf(i8 + 1)));
    }
}
