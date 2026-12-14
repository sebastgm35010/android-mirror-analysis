package o3;

import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
abstract class d {
    static a a(int i7) {
        return a.b((byte) 7, t3.f.c(i7));
    }

    static a b(q3.a aVar) {
        if (TextUtils.isEmpty(aVar.e())) {
            byte[] bArrF = t3.f.f(aVar.d(), 120);
            byte[] bArr = new byte[bArrF.length + 2];
            bArr[0] = aVar.b();
            bArr[1] = (byte) bArrF.length;
            System.arraycopy(bArrF, 0, bArr, 2, bArrF.length);
            return a.b((byte) 34, bArr);
        }
        byte[] bArrF2 = t3.f.f(aVar.e(), 120);
        byte[] bArrF3 = t3.f.f(aVar.d(), 120);
        byte[] bArr2 = new byte[bArrF3.length + 6 + bArrF2.length];
        byte[] bArrC = t3.f.c(aVar.c());
        System.arraycopy(bArrC, 0, bArr2, 0, bArrC.length);
        int length = bArrC.length;
        bArr2[length] = (byte) bArrF3.length;
        System.arraycopy(bArrF3, 0, bArr2, length + 1, bArrF3.length);
        int length2 = length + bArrF3.length + 1;
        bArr2[length2] = (byte) bArrF2.length;
        System.arraycopy(bArrF2, 0, bArr2, length2 + 1, bArrF2.length);
        return a.b((byte) 34, bArr2);
    }

    static a c(q3.a aVar) {
        byte[] bArrF = t3.f.f(aVar.a(), 120);
        byte[] bArrF2 = t3.f.f(aVar.e(), 120);
        byte[] bArrF3 = t3.f.f(aVar.d(), 120);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArrF.length + 2 + bArrF2.length + 1 + bArrF3.length);
        byteBufferAllocate.put((byte) bArrF.length);
        byteBufferAllocate.put(bArrF);
        byteBufferAllocate.put((byte) bArrF2.length);
        byteBufferAllocate.put(bArrF2);
        byteBufferAllocate.put((byte) bArrF3.length);
        byteBufferAllocate.put(bArrF3);
        return a.b((byte) 99, byteBufferAllocate.array());
    }

    static a d(q3.i iVar) {
        List listA = iVar.a();
        byte size = (byte) listA.size();
        byte[] bArr = new byte[(size * 8) + 33];
        byte[] bArrF = t3.f.f(iVar.b(), 32);
        System.arraycopy(bArrF, 0, bArr, 0, bArrF.length);
        bArr[32] = size;
        for (int i7 = 0; i7 < listA.size(); i7++) {
            q3.i.a aVar = (q3.i.a) listA.get(i7);
            if (aVar != null) {
                String strA = aVar.a();
                String strB = aVar.b();
                if (strA != null && strB != null) {
                    byte[] bArrP = p(strA);
                    System.arraycopy(bArrP, 0, bArr, (i7 * 4) + 33, bArrP.length);
                    byte[] bArrP2 = p(strB);
                    System.arraycopy(bArrP2, 0, bArr, (i7 * 8) + 33, bArrP2.length);
                }
            }
        }
        return a.b((byte) 84, bArr);
    }

    static a e(q3.j jVar) {
        byte[] bArrF = t3.f.f(jVar.c(), 64);
        byte[] bArr = new byte[bArrF.length + 37];
        byte[] bArrF2 = t3.f.f(String.valueOf(jVar.d()), 12);
        System.arraycopy(bArrF2, 0, bArr, 0, bArrF2.length);
        byte[] bArrF3 = t3.f.f(String.valueOf(jVar.b()), 12);
        System.arraycopy(bArrF3, 0, bArr, 12, bArrF3.length);
        byte[] bArrF4 = t3.f.f(String.valueOf(jVar.a()), 12);
        System.arraycopy(bArrF4, 0, bArr, 24, bArrF4.length);
        bArr[36] = (byte) bArrF.length;
        System.arraycopy(bArrF, 0, bArr, 37, bArrF.length);
        return a.b((byte) 87, bArr);
    }

    static a f(q3.m mVar) {
        return a.b((byte) 48, mVar.b());
    }

    static a g() {
        return a.b((byte) 20, new byte[]{53});
    }

    static a h(q3.k kVar, boolean z6, boolean z7) {
        byte[] bArr;
        byte bA = (byte) kVar.a();
        byte[] bArrC = t3.f.c(kVar.b());
        byte[] bArrF = t3.f.f(kVar.f(), 60);
        byte[] bArrC2 = t3.f.c((int) kVar.g());
        byte[] bArrC3 = t3.f.c(kVar.d());
        byte[] bArrF2 = t3.f.f(o(kVar.e()), 19);
        byte[] bArrF3 = t3.f.f(kVar.c(), 60);
        if (z6) {
            bArr = new byte[bArrF.length + 36 + (z7 ? bArrF3.length + 1 : 0)];
            byte[] bArrArray = ByteBuffer.allocate(2).order(ByteOrder.LITTLE_ENDIAN).putShort((short) (kVar.e() / 60)).array();
            t3.h.a("createNaviInfoCommand  minute = " + Arrays.toString(bArrArray) + "  supportNaviDestination = " + z7);
            bArr[0] = kVar.h();
            bArr[1] = bA;
            System.arraycopy(bArrC, 0, bArr, 2, bArrC.length);
            int length = bArrC.length;
            bArr[2 + length] = (byte) bArrF.length;
            int i7 = length + 3;
            System.arraycopy(bArrF, 0, bArr, i7, bArrF.length);
            int length2 = i7 + bArrF.length;
            System.arraycopy(bArrC2, 0, bArr, length2, bArrC2.length);
            int length3 = length2 + bArrC2.length;
            System.arraycopy(bArrC3, 0, bArr, length3, bArrC3.length);
            int length4 = length3 + bArrC3.length;
            System.arraycopy(bArrF2, 0, bArr, length4, bArrF2.length);
            int length5 = length4 + bArrF2.length;
            System.arraycopy(bArrArray, 0, bArr, length5, bArrArray.length);
            int length6 = length5 + bArrArray.length;
            if (z7) {
                bArr[length6] = (byte) bArrF3.length;
                System.arraycopy(bArrF3, 0, bArr, length6 + 1, bArrF3.length);
            }
        } else {
            int[] iArrN = n(kVar.e());
            t3.h.a("  createNaviInfoCommand  temp = " + Arrays.toString(iArrN));
            byte b7 = (byte) (iArrN == null ? 0 : iArrN[0]);
            int i8 = iArrN == null ? 0 : iArrN[1];
            byte[] bArr2 = new byte[bArrF.length + 17];
            bArr2[0] = kVar.h();
            bArr2[1] = bA;
            System.arraycopy(bArrC, 0, bArr2, 2, bArrC.length);
            int length7 = bArrC.length;
            bArr2[2 + length7] = (byte) bArrF.length;
            int i9 = length7 + 3;
            System.arraycopy(bArrF, 0, bArr2, i9, bArrF.length);
            int length8 = i9 + bArrF.length;
            System.arraycopy(bArrC2, 0, bArr2, length8, bArrC2.length);
            int length9 = length8 + bArrC2.length;
            System.arraycopy(bArrC3, 0, bArr2, length9, bArrC3.length);
            int length10 = length9 + bArrC3.length;
            bArr2[length10] = b7;
            bArr2[length10 + 1] = (byte) i8;
            bArr = bArr2;
        }
        return a.b((byte) 20, bArr);
    }

    static a i(String str) {
        return a.b((byte) 85, t3.f.f(str, 120));
    }

    static a j(q3.n nVar) {
        byte[] bArrF = t3.f.f(nVar.b(), 120);
        byte[] bArr = new byte[bArrF.length + 1];
        bArr[0] = nVar.a();
        System.arraycopy(bArrF, 0, bArr, 1, bArrF.length);
        return a.b((byte) 96, bArr);
    }

    static a k(byte[] bArr) {
        return a.b((byte) 100, bArr);
    }

    static a l(q3.o oVar) {
        byte[] bArrF = t3.f.f(oVar.b(), 60);
        byte[] bArr = new byte[bArrF.length + 6];
        bArr[0] = (byte) bArrF.length;
        System.arraycopy(bArrF, 0, bArr, 1, bArrF.length);
        int length = bArrF.length;
        bArr[length + 1] = (byte) oVar.d();
        bArr[length + 2] = (byte) oVar.f();
        bArr[length + 3] = (byte) oVar.e();
        bArr[length + 4] = (byte) oVar.c();
        bArr[length + 5] = (byte) oVar.a();
        return a.b((byte) 2, bArr);
    }

    static a m(q3.o oVar) {
        byte[] bArrF = t3.f.f(oVar.b(), 60);
        byte[] bArr = new byte[bArrF.length + 6];
        bArr[0] = (byte) bArrF.length;
        System.arraycopy(bArrF, 0, bArr, 1, bArrF.length);
        int length = bArrF.length;
        bArr[length + 1] = (byte) oVar.d();
        bArr[length + 2] = (byte) oVar.f();
        bArr[length + 3] = (byte) oVar.e();
        bArr[length + 4] = (byte) oVar.c();
        bArr[length + 5] = (byte) oVar.a();
        return a.b((byte) 86, bArr);
    }

    static int[] n(int i7) {
        if (i7 == 0) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() + (((long) i7) * 1000);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm");
        Date date = new Date(jCurrentTimeMillis);
        t3.h.a("  getArrivalHourMinute = " + simpleDateFormat.format(date));
        String[] strArrSplit = simpleDateFormat.format(date).split(":");
        return new int[]{TextUtils.isEmpty(strArrSplit[0]) ? 0 : Integer.parseInt(strArrSplit[0]), TextUtils.isEmpty(strArrSplit[1]) ? 0 : Integer.parseInt(strArrSplit[1])};
    }

    static String o(int i7) {
        if (i7 == 0) {
            return "0";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() + (((long) i7) * 1000);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");
        Date date = new Date(jCurrentTimeMillis);
        t3.h.a("  getArrivalTime = " + simpleDateFormat.format(date));
        return simpleDateFormat.format(date);
    }

    public static byte[] p(String str) {
        byte[] bArr = new byte[4];
        try {
            String[] strArrSplit = str.split("\\.");
            bArr[0] = (byte) (Integer.parseInt(strArrSplit[0]) & 255);
            bArr[1] = (byte) (Integer.parseInt(strArrSplit[1]) & 255);
            bArr[2] = (byte) (Integer.parseInt(strArrSplit[2]) & 255);
            bArr[3] = (byte) (Integer.parseInt(strArrSplit[3]) & 255);
            return bArr;
        } catch (Exception unused) {
            t3.h.b(" invalid ip = " + str);
            return bArr;
        }
    }
}
