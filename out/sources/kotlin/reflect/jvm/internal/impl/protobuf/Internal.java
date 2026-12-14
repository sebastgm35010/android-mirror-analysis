package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class Internal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f51544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ByteBuffer f51545b;

    public interface EnumLite {
        int getNumber();
    }

    public interface EnumLiteMap<T extends EnumLite> {
        EnumLite findValueByNumber(int i7);
    }

    static {
        byte[] bArr = new byte[0];
        f51544a = bArr;
        f51545b = ByteBuffer.wrap(bArr);
    }

    public static boolean a(byte[] bArr) {
        return e.e(bArr);
    }

    public static String b(byte[] bArr) {
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e7) {
            throw new RuntimeException("UTF-8 not supported?", e7);
        }
    }
}
