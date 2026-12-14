package y5;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final char[] f60839a = "0123456789ABCDEF".toCharArray();

    public static String a(int i7) {
        switch (i7) {
            case 10:
                return "BOND_NONE";
            case 11:
                return "BOND_BONDING";
            case 12:
                return "BOND_BONDED";
            default:
                return "UNKNOWN (" + i7 + ")";
        }
    }

    public static String b(int i7) {
        switch (i7) {
            case 0:
                return "PAIRING_VARIANT_PIN";
            case 1:
                return "PAIRING_VARIANT_PASSKEY";
            case 2:
                return "PAIRING_VARIANT_PASSKEY_CONFIRMATION";
            case 3:
                return "PAIRING_VARIANT_CONSENT";
            case 4:
                return "PAIRING_VARIANT_DISPLAY_PASSKEY";
            case 5:
                return "PAIRING_VARIANT_DISPLAY_PIN";
            case 6:
                return "PAIRING_VARIANT_OOB_CONSENT";
            default:
                return "UNKNOWN (" + i7 + ")";
        }
    }

    public static String c(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        char[] cArr = new char[(bArr.length * 3) - 1];
        for (int i7 = 0; i7 < bArr.length; i7++) {
            byte b7 = bArr[i7];
            int i8 = i7 * 3;
            char[] cArr2 = f60839a;
            cArr[i8] = cArr2[(b7 & 255) >>> 4];
            cArr[i8 + 1] = cArr2[b7 & 15];
            if (i7 != bArr.length - 1) {
                cArr[i8 + 2] = '-';
            }
        }
        return "(0x) " + new String(cArr);
    }

    public static String d(int i7) {
        switch (i7) {
            case 1:
                return "LE 1M";
            case 2:
                return "LE 2M";
            case 3:
                return "LE 1M or LE 2M";
            case 4:
                return "LE Coded";
            case 5:
                return "LE 1M or LE Coded";
            case 6:
                return "LE 2M or LE Coded";
            case 7:
                return "LE 1M, LE 2M or LE Coded";
            default:
                return "UNKNOWN (" + i7 + ")";
        }
    }

    public static String e(int i7) {
        if (i7 == 1) {
            return "LE 1M";
        }
        if (i7 == 2) {
            return "LE 2M";
        }
        if (i7 == 3) {
            return "LE Coded";
        }
        return "UNKNOWN (" + i7 + ")";
    }

    public static String f(int i7) {
        if (i7 == 0) {
            return "DISCONNECTED";
        }
        if (i7 == 1) {
            return "CONNECTING";
        }
        if (i7 == 2) {
            return "CONNECTED";
        }
        if (i7 == 3) {
            return "DISCONNECTING";
        }
        return "UNKNOWN (" + i7 + ")";
    }

    public static String g(int i7) {
        if (i7 == 1) {
            return "WRITE COMMAND";
        }
        if (i7 == 2) {
            return "WRITE REQUEST";
        }
        if (i7 == 4) {
            return "WRITE SIGNED";
        }
        return "UNKNOWN (" + i7 + ")";
    }
}
