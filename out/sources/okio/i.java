package okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public class i implements Serializable, Comparable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient int f59223b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private transient String f59224f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final byte[] f59225g0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final a f59222i0 = new a(null);

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final i f59221h0 = new i(new byte[0]);

    public static final class a {
        private a() {
        }

        public static /* synthetic */ i g(a aVar, byte[] bArr, int i7, int i8, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                i7 = 0;
            }
            if ((i9 & 2) != 0) {
                i8 = bArr.length;
            }
            return aVar.f(bArr, i7, i8);
        }

        public final i a(String decodeBase64) {
            Intrinsics.j(decodeBase64, "$this$decodeBase64");
            byte[] bArrA = okio.a.a(decodeBase64);
            if (bArrA != null) {
                return new i(bArrA);
            }
            return null;
        }

        public final i b(String decodeHex) {
            Intrinsics.j(decodeHex, "$this$decodeHex");
            if (!(decodeHex.length() % 2 == 0)) {
                throw new IllegalArgumentException(("Unexpected hex string: " + decodeHex).toString());
            }
            int length = decodeHex.length() / 2;
            byte[] bArr = new byte[length];
            for (int i7 = 0; i7 < length; i7++) {
                int i8 = i7 * 2;
                bArr[i7] = (byte) ((a6.b.e(decodeHex.charAt(i8)) << 4) + a6.b.e(decodeHex.charAt(i8 + 1)));
            }
            return new i(bArr);
        }

        public final i c(String encode, Charset charset) {
            Intrinsics.j(encode, "$this$encode");
            Intrinsics.j(charset, "charset");
            byte[] bytes = encode.getBytes(charset);
            Intrinsics.i(bytes, "(this as java.lang.String).getBytes(charset)");
            return new i(bytes);
        }

        public final i d(String encodeUtf8) {
            Intrinsics.j(encodeUtf8, "$this$encodeUtf8");
            i iVar = new i(b.a(encodeUtf8));
            iVar.M(encodeUtf8);
            return iVar;
        }

        public final i e(byte... data) {
            Intrinsics.j(data, "data");
            byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
            Intrinsics.i(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
            return new i(bArrCopyOf);
        }

        public final i f(byte[] toByteString, int i7, int i8) {
            Intrinsics.j(toByteString, "$this$toByteString");
            c.b(toByteString.length, i7, i8);
            return new i(ArraysKt___ArraysJvmKt.l(toByteString, i7, i8 + i7));
        }

        public final i h(InputStream readByteString, int i7) throws IOException {
            Intrinsics.j(readByteString, "$this$readByteString");
            int i8 = 0;
            if (!(i7 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + i7).toString());
            }
            byte[] bArr = new byte[i7];
            while (i8 < i7) {
                int i9 = readByteString.read(bArr, i8, i7 - i8);
                if (i9 == -1) {
                    throw new EOFException();
                }
                i8 += i9;
            }
            return new i(bArr);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public i(byte[] data) {
        Intrinsics.j(data, "data");
        this.f59225g0 = data;
    }

    public static final i I(byte... bArr) {
        return f59222i0.e(bArr);
    }

    public static final i i(String str) {
        return f59222i0.a(str);
    }

    public static final i k(String str) {
        return f59222i0.d(str);
    }

    private final void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, NoSuchFieldException, IOException {
        i iVarH = f59222i0.h(objectInputStream, objectInputStream.readInt());
        Field field = i.class.getDeclaredField("g0");
        Intrinsics.i(field, "field");
        field.setAccessible(true);
        field.set(this, iVarH.f59225g0);
    }

    private final void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.f59225g0.length);
        objectOutputStream.write(this.f59225g0);
    }

    public String B() {
        char[] cArr = new char[s().length * 2];
        int i7 = 0;
        for (byte b7 : s()) {
            int i8 = i7 + 1;
            cArr[i7] = a6.b.f()[(b7 >> 4) & 15];
            i7 += 2;
            cArr[i8] = a6.b.f()[b7 & 15];
        }
        return new String(cArr);
    }

    public byte[] C() {
        return s();
    }

    public byte D(int i7) {
        return s()[i7];
    }

    public i E() {
        return j("MD5");
    }

    public boolean J(int i7, i other, int i8, int i9) {
        Intrinsics.j(other, "other");
        return other.K(i8, s(), i7, i9);
    }

    public boolean K(int i7, byte[] other, int i8, int i9) {
        Intrinsics.j(other, "other");
        return i7 >= 0 && i7 <= s().length - i9 && i8 >= 0 && i8 <= other.length - i9 && c.a(s(), i7, other, i8, i9);
    }

    public final void L(int i7) {
        this.f59223b = i7;
    }

    public final void M(String str) {
        this.f59224f0 = str;
    }

    public i N() {
        return j("SHA-1");
    }

    public i P() {
        return j("SHA-256");
    }

    public final int Q() {
        return u();
    }

    public final boolean R(i prefix) {
        Intrinsics.j(prefix, "prefix");
        return J(0, prefix, 0, prefix.Q());
    }

    public i S() {
        byte b7;
        for (int i7 = 0; i7 < s().length; i7++) {
            byte b8 = s()[i7];
            byte b9 = (byte) 65;
            if (b8 >= b9 && b8 <= (b7 = (byte) 90)) {
                byte[] bArrS = s();
                byte[] bArrCopyOf = Arrays.copyOf(bArrS, bArrS.length);
                Intrinsics.i(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
                bArrCopyOf[i7] = (byte) (b8 + 32);
                for (int i8 = i7 + 1; i8 < bArrCopyOf.length; i8++) {
                    byte b10 = bArrCopyOf[i8];
                    if (b10 >= b9 && b10 <= b7) {
                        bArrCopyOf[i8] = (byte) (b10 + 32);
                    }
                }
                return new i(bArrCopyOf);
            }
        }
        return this;
    }

    public byte[] T() {
        byte[] bArrS = s();
        byte[] bArrCopyOf = Arrays.copyOf(bArrS, bArrS.length);
        Intrinsics.i(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
        return bArrCopyOf;
    }

    public String U() {
        String strV = v();
        if (strV != null) {
            return strV;
        }
        String strB = b.b(C());
        M(strB);
        return strB;
    }

    public void V(f buffer, int i7, int i8) {
        Intrinsics.j(buffer, "buffer");
        a6.b.d(this, buffer, i7, i8);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (iVar.Q() == s().length && iVar.K(0, s(), 0, s().length)) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        return okio.a.c(s(), null, 1, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (r0 < r1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        if (r7 < r8) goto L9;
     */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int compareTo(okio.i r10) {
        /*
            r9 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.Intrinsics.j(r10, r0)
            int r0 = r9.Q()
            int r1 = r10.Q()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = r3
        L13:
            r5 = -1
            r6 = 1
            if (r4 >= r2) goto L2e
            byte r7 = r9.r(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.r(r4)
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r7 != r8) goto L28
            int r4 = r4 + 1
            goto L13
        L28:
            if (r7 >= r8) goto L2c
        L2a:
            r3 = r5
            goto L34
        L2c:
            r3 = r6
            goto L34
        L2e:
            if (r0 != r1) goto L31
            goto L34
        L31:
            if (r0 >= r1) goto L2c
            goto L2a
        L34:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.i.compareTo(okio.i):int");
    }

    public int hashCode() {
        int iT = t();
        if (iT != 0) {
            return iT;
        }
        int iHashCode = Arrays.hashCode(s());
        L(iHashCode);
        return iHashCode;
    }

    public i j(String algorithm) {
        Intrinsics.j(algorithm, "algorithm");
        byte[] bArrDigest = MessageDigest.getInstance(algorithm).digest(this.f59225g0);
        Intrinsics.i(bArrDigest, "MessageDigest.getInstance(algorithm).digest(data)");
        return new i(bArrDigest);
    }

    public final byte r(int i7) {
        return D(i7);
    }

    public final byte[] s() {
        return this.f59225g0;
    }

    public final int t() {
        return this.f59223b;
    }

    public String toString() {
        if (s().length == 0) {
            return "[size=0]";
        }
        int iC = a6.b.c(s(), 64);
        if (iC == -1) {
            if (s().length <= 64) {
                return "[hex=" + B() + ']';
            }
            StringBuilder sb = new StringBuilder();
            sb.append("[size=");
            sb.append(s().length);
            sb.append(" hex=");
            if (64 <= s().length) {
                sb.append((64 == s().length ? this : new i(ArraysKt___ArraysJvmKt.l(s(), 0, 64))).B());
                sb.append("…]");
                return sb.toString();
            }
            throw new IllegalArgumentException(("endIndex > length(" + s().length + ')').toString());
        }
        String strU = U();
        if (strU == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = strU.substring(0, iC);
        Intrinsics.i(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        String strE = kotlin.text.m.E(kotlin.text.m.E(kotlin.text.m.E(strSubstring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
        if (iC >= strU.length()) {
            return "[text=" + strE + ']';
        }
        return "[size=" + s().length + " text=" + strE + "…]";
    }

    public int u() {
        return s().length;
    }

    public final String v() {
        return this.f59224f0;
    }
}
