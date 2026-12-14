package okhttp3.internal;

import com.mapbox.maps.MapboxMap;
import java.net.IDN;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.m;
import net.easyconn.carman.utils.FileUtils;
import okio.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0002\u001a\"\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u001a\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\f\u0010\r\u001a\u00020\u0001*\u00020\u0003H\u0002\u001a\f\u0010\u000e\u001a\u0004\u0018\u00010\u0003*\u00020\u0003¨\u0006\u000f"}, d2 = {"decodeIpv4Suffix", "", "input", "", "pos", "", MapboxMap.QFE_LIMIT, "address", "", "addressOffset", "decodeIpv6", "Ljava/net/InetAddress;", "inet6AddressToAscii", "containsInvalidHostnameAsciiCodes", "toCanonicalHost", "okhttp"}, k = 2, mv = {1, 4, 0})
public final class HostnamesKt {
    private static final boolean containsInvalidHostnameAsciiCodes(String str) {
        int length = str.length();
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = str.charAt(i7);
            if (Intrinsics.l(cCharAt, 31) <= 0 || Intrinsics.l(cCharAt, 127) >= 0 || StringsKt__StringsKt.Z(" #%/:?@[\\]", cCharAt, 0, false, 6, null) != -1) {
                return true;
            }
        }
        return false;
    }

    private static final boolean decodeIpv4Suffix(String str, int i7, int i8, byte[] bArr, int i9) {
        int i10 = i9;
        while (i7 < i8) {
            if (i10 == bArr.length) {
                return false;
            }
            if (i10 != i9) {
                if (str.charAt(i7) != '.') {
                    return false;
                }
                i7++;
            }
            int i11 = i7;
            int i12 = 0;
            while (i11 < i8) {
                char cCharAt = str.charAt(i11);
                if (Intrinsics.l(cCharAt, 48) < 0 || Intrinsics.l(cCharAt, 57) > 0) {
                    break;
                }
                if ((i12 == 0 && i7 != i11) || (i12 = ((i12 * 10) + cCharAt) - 48) > 255) {
                    return false;
                }
                i11++;
            }
            if (i11 - i7 == 0) {
                return false;
            }
            bArr[i10] = (byte) i12;
            i10++;
            i7 = i11;
        }
        return i10 == i9 + 4;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0076 A[LOOP:1: B:30:0x0069->B:34:0x0076, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x007c A[EDGE_INSN: B:55:0x007c->B:35:0x007c BREAK  A[LOOP:1: B:30:0x0069->B:34:0x0076], SYNTHETIC] */
    private static final InetAddress decodeIpv6(String str, int i7, int i8) {
        int i9;
        int i10;
        int hexDigit;
        byte[] bArr = new byte[16];
        int i11 = i7;
        int i12 = -1;
        int i13 = -1;
        int i14 = 0;
        while (i11 < i8) {
            if (i14 == 16) {
                return null;
            }
            int i15 = i11 + 2;
            if (i15 <= i8 && m.H(str, "::", i11, false, 4, null)) {
                if (i12 != -1) {
                    return null;
                }
                i14 += 2;
                if (i15 == i8) {
                    i12 = i14;
                    break;
                }
                i13 = i15;
                i12 = i14;
                i11 = i13;
                i9 = 0;
                while (i11 < i8) {
                    hexDigit = Util.parseHexDigit(str.charAt(i11));
                    if (hexDigit == -1) {
                        break;
                        break;
                    }
                    i9 = (i9 << 4) + hexDigit;
                    i11++;
                }
                i10 = i11 - i13;
                if (i10 != 0) {
                }
                return null;
            }
            if (i14 != 0) {
                if (!m.H(str, ":", i11, false, 4, null)) {
                    if (!m.H(str, FileUtils.FILE_EXTENSION_SEPARATOR, i11, false, 4, null) || !decodeIpv4Suffix(str, i13, i8, bArr, i14 - 2)) {
                        return null;
                    }
                    i14 += 2;
                    break;
                }
                i11++;
            }
            i13 = i11;
            i11 = i13;
            i9 = 0;
            while (i11 < i8) {
                hexDigit = Util.parseHexDigit(str.charAt(i11));
                if (hexDigit == -1) {
                    break;
                }
                i9 = (i9 << 4) + hexDigit;
                i11++;
            }
            i10 = i11 - i13;
            if (i10 != 0 || i10 > 4) {
                return null;
            }
            int i16 = i14 + 1;
            bArr[i14] = (byte) ((i9 >>> 8) & 255);
            i14 += 2;
            bArr[i16] = (byte) (i9 & 255);
        }
        if (i14 != 16) {
            if (i12 == -1) {
                return null;
            }
            int i17 = i14 - i12;
            System.arraycopy(bArr, i12, bArr, 16 - i17, i17);
            Arrays.fill(bArr, i12, (16 - i14) + i12, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    private static final String inet6AddressToAscii(byte[] bArr) {
        int i7 = -1;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i9 < bArr.length) {
            int i11 = i9;
            while (i11 < 16 && bArr[i11] == 0 && bArr[i11 + 1] == 0) {
                i11 += 2;
            }
            int i12 = i11 - i9;
            if (i12 > i10 && i12 >= 4) {
                i7 = i9;
                i10 = i12;
            }
            i9 = i11 + 2;
        }
        f fVar = new f();
        while (i8 < bArr.length) {
            if (i8 == i7) {
                fVar.writeByte(58);
                i8 += i10;
                if (i8 == 16) {
                    fVar.writeByte(58);
                }
            } else {
                if (i8 > 0) {
                    fVar.writeByte(58);
                }
                fVar.J((Util.and(bArr[i8], 255) << 8) | Util.and(bArr[i8 + 1], 255));
                i8 += 2;
            }
        }
        return fVar.G();
    }

    @Nullable
    public static final String toCanonicalHost(@NotNull String toCanonicalHost) {
        Intrinsics.j(toCanonicalHost, "$this$toCanonicalHost");
        if (!StringsKt__StringsKt.N(toCanonicalHost, ":", false, 2, null)) {
            try {
                String ascii = IDN.toASCII(toCanonicalHost);
                Intrinsics.i(ascii, "IDN.toASCII(host)");
                Locale locale = Locale.US;
                Intrinsics.i(locale, "Locale.US");
                if (ascii == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                String lowerCase = ascii.toLowerCase(locale);
                Intrinsics.i(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() != 0 && !containsInvalidHostnameAsciiCodes(lowerCase)) {
                    return lowerCase;
                }
                return null;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressDecodeIpv6 = (m.I(toCanonicalHost, "[", false, 2, null) && m.u(toCanonicalHost, "]", false, 2, null)) ? decodeIpv6(toCanonicalHost, 1, toCanonicalHost.length() - 1) : decodeIpv6(toCanonicalHost, 0, toCanonicalHost.length());
        if (inetAddressDecodeIpv6 == null) {
            return null;
        }
        byte[] address = inetAddressDecodeIpv6.getAddress();
        if (address.length == 16) {
            Intrinsics.i(address, "address");
            return inet6AddressToAscii(address);
        }
        if (address.length == 4) {
            return inetAddressDecodeIpv6.getHostAddress();
        }
        throw new AssertionError("Invalid IPv6 address: '" + toCanonicalHost + '\'');
    }
}
