package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

/* JADX INFO: loaded from: classes7.dex */
public class BitEncoding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f51357a;

    static {
        String property;
        try {
            property = System.getProperty("kotlin.jvm.serialization.use8to7");
        } catch (SecurityException unused) {
            property = null;
        }
        f51357a = "true".equals(property);
    }

    private BitEncoding() {
    }

    private static /* synthetic */ void a(int i7) {
        String str = (i7 == 1 || i7 == 3 || i7 == 6 || i7 == 8 || i7 == 10 || i7 == 12 || i7 == 14) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 1 || i7 == 3 || i7 == 6 || i7 == 8 || i7 == 10 || i7 == 12 || i7 == 14) ? 2 : 3];
        if (i7 == 1 || i7 == 3 || i7 == 6 || i7 == 8 || i7 == 10 || i7 == 12 || i7 == 14) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/BitEncoding";
        } else {
            objArr[0] = "data";
        }
        if (i7 == 1) {
            objArr[1] = "encodeBytes";
        } else if (i7 == 3) {
            objArr[1] = "encode8to7";
        } else if (i7 == 6) {
            objArr[1] = "splitBytesToStringArray";
        } else if (i7 == 8) {
            objArr[1] = "decodeBytes";
        } else if (i7 == 10) {
            objArr[1] = "dropMarker";
        } else if (i7 == 12) {
            objArr[1] = "combineStringArrayIntoBytes";
        } else if (i7 != 14) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/BitEncoding";
        } else {
            objArr[1] = "decode7to8";
        }
        switch (i7) {
            case 1:
            case 3:
            case 6:
            case 8:
            case 10:
            case 12:
            case 14:
                break;
            case 2:
                objArr[2] = "encode8to7";
                break;
            case 4:
                objArr[2] = "addModuloByte";
                break;
            case 5:
                objArr[2] = "splitBytesToStringArray";
                break;
            case 7:
                objArr[2] = "decodeBytes";
                break;
            case 9:
                objArr[2] = "dropMarker";
                break;
            case 11:
                objArr[2] = "combineStringArrayIntoBytes";
                break;
            case 13:
                objArr[2] = "decode7to8";
                break;
            default:
                objArr[2] = "encodeBytes";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 != 1 && i7 != 3 && i7 != 6 && i7 != 8 && i7 != 10 && i7 != 12 && i7 != 14) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    private static void b(byte[] bArr, int i7) {
        if (bArr == null) {
            a(4);
        }
        int length = bArr.length;
        for (int i8 = 0; i8 < length; i8++) {
            bArr[i8] = (byte) ((bArr[i8] + i7) & 127);
        }
    }

    private static byte[] c(String[] strArr) {
        if (strArr == null) {
            a(11);
        }
        int length = 0;
        for (String str : strArr) {
            length += str.length();
        }
        byte[] bArr = new byte[length];
        int i7 = 0;
        for (String str2 : strArr) {
            int length2 = str2.length();
            int i8 = 0;
            while (i8 < length2) {
                bArr[i7] = (byte) str2.charAt(i8);
                i8++;
                i7++;
            }
        }
        return bArr;
    }

    private static byte[] d(byte[] bArr) {
        if (bArr == null) {
            a(13);
        }
        int length = (bArr.length * 7) / 8;
        byte[] bArr2 = new byte[length];
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = i7 + 1;
            int i11 = i8 + 1;
            bArr2[i9] = (byte) (((bArr[i7] & 255) >>> i8) + ((bArr[i10] & ((1 << i11) - 1)) << (7 - i8)));
            if (i8 == 6) {
                i7 += 2;
                i8 = 0;
            } else {
                i7 = i10;
                i8 = i11;
            }
        }
        return bArr2;
    }

    public static byte[] e(String[] strArr) {
        if (strArr == null) {
            a(7);
        }
        if (strArr.length > 0 && !strArr[0].isEmpty()) {
            char cCharAt = strArr[0].charAt(0);
            if (cCharAt == 0) {
                byte[] bArrA = UtfEncodingKt.a(f(strArr));
                if (bArrA == null) {
                    a(8);
                }
                return bArrA;
            }
            if (cCharAt == 65535) {
                strArr = f(strArr);
            }
        }
        byte[] bArrC = c(strArr);
        b(bArrC, 127);
        return d(bArrC);
    }

    private static String[] f(String[] strArr) {
        if (strArr == null) {
            a(9);
        }
        String[] strArr2 = (String[]) strArr.clone();
        strArr2[0] = strArr2[0].substring(1);
        return strArr2;
    }
}
