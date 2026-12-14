package net.easyconn.carman;

import java.util.HashMap;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class JNICodec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f53688a = "JNICodec";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f53690c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f53692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f53693f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap f53689b = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static HashMap f53691d = new HashMap();

    static {
        try {
            System.loadLibrary("JNICodec");
            f53693f = true;
        } catch (Throwable th) {
            th.printStackTrace();
            f53693f = false;
        }
        L.e(f53688a, "supportJNICodec:" + f53693f);
    }

    public static synchronized int a(byte[] bArr, int i7, byte[] bArr2, int i8) {
        if (!c(i8)) {
            return -1;
        }
        if (i7 == ((Long) f53691d.get(Integer.valueOf(i8))).longValue()) {
            int iEncodeYUVFrame = encodeYUVFrame(bArr, i7, bArr2, i8);
            if (iEncodeYUVFrame > 0) {
                f53690c++;
            }
            return iEncodeYUVFrame;
        }
        L.e(f53688a, "encodeYUVFrame:" + i7 + " != " + f53691d.get(Integer.valueOf(i8)));
        return -2;
    }

    public static synchronized int b(int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        try {
            if (c(i15)) {
                releaseEncoder(i15);
            }
            f53690c = 0L;
            f53692e = i7;
            int i16 = i12 <= 0 ? 25 : i12;
            L.d(f53688a, "init:" + i8 + "," + i9 + "," + i10 + "," + i8 + "," + i9 + ",slices=" + i14 + ",id=" + i15);
            f53691d.put(Integer.valueOf(i15), Long.valueOf((long) (((i8 * i9) * 3) / 2)));
            int iInitEncoder = initEncoder(i7, i8, i9, i10, i11, i8, i9, i16, i13, i14, i15);
            if (iInitEncoder == 0) {
                f53689b.put(Integer.valueOf(i15), Boolean.TRUE);
                return iInitEncoder;
            }
            L.e(f53688a, "initEncoder error:" + iInitEncoder);
            return iInitEncoder;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static boolean c(int i7) {
        Boolean bool = (Boolean) f53689b.get(Integer.valueOf(i7));
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static synchronized void d(int i7) {
        try {
            if (c(i7)) {
                releaseEncoder(i7);
                L.e(f53688a, "release !" + i7);
            }
            f53689b.remove(Integer.valueOf(i7));
        } catch (Throwable th) {
            throw th;
        }
    }

    public static boolean e() {
        return f53693f;
    }

    private static native int encodeFrame(byte[] bArr, int i7, byte[] bArr2, int i8);

    private static native int encodeYUVFrame(byte[] bArr, int i7, byte[] bArr2, int i8);

    static native int initEncoder(int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17);

    static native void releaseEncoder(int i7);
}
