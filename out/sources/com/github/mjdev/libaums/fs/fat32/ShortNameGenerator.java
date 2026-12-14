package com.github.mjdev.libaums.fs.fat32;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mapbox.maps.MapboxMap;
import com.umeng.analytics.pro.bc;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.m;
import net.easyconn.carman.utils.FileUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u001c\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\u0017"}, d2 = {"Lcom/github/mjdev/libaums/fs/fat32/ShortNameGenerator;", "", "()V", "containShortName", "", "shortNames", "", "Lcom/github/mjdev/libaums/fs/fat32/ShortName;", "shortName", "containsInvalidChars", "str", "", "generateShortName", "lfnName", "existingShortNames", "getNextHexPart", "hexPart", MapboxMap.QFE_LIMIT, "", "isValidChar", bc.aL, "", "replaceInvalidChars", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class ShortNameGenerator {
    public static final ShortNameGenerator INSTANCE = new ShortNameGenerator();

    private ShortNameGenerator() {
    }

    private final boolean containShortName(Collection<ShortName> shortNames, ShortName shortName) {
        Iterator<ShortName> it = shortNames.iterator();
        while (it.hasNext()) {
            if (m.v(it.next().getString(), shortName.getString(), true)) {
                return true;
            }
        }
        return false;
    }

    private final boolean containsInvalidChars(String str) {
        int length = str.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (!isValidChar(str.charAt(i7))) {
                return true;
            }
        }
        return false;
    }

    private final String getNextHexPart(String hexPart, int limit) {
        String hexString = Long.toHexString(Long.parseLong(hexPart, 16) + 1);
        Intrinsics.f(hexString, "java.lang.Long.toHexString(hexValue)");
        if (hexString.length() > limit) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int length = limit - hexString.length();
        for (int i7 = 0; i7 < length; i7++) {
            sb.append("0");
        }
        return sb.toString() + hexString;
    }

    private final boolean isValidChar(char c7) {
        if ('0' <= c7 && '9' >= c7) {
            return true;
        }
        return ('A' <= c7 && 'Z' >= c7) || c7 == '$' || c7 == '%' || c7 == '\'' || c7 == '-' || c7 == '_' || c7 == '@' || c7 == '~' || c7 == '`' || c7 == '!' || c7 == '(' || c7 == ')' || c7 == '{' || c7 == '}' || c7 == '^' || c7 == '#' || c7 == '&';
    }

    private final String replaceInvalidChars(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = str.charAt(i7);
            if (isValidChar(cCharAt)) {
                sb.append(cCharAt);
            } else {
                sb.append("_");
            }
        }
        String string = sb.toString();
        Intrinsics.f(string, "builder.toString()");
        return string;
    }

    @NotNull
    public final ShortName generateShortName(@NotNull String lfnName, @NotNull Collection<ShortName> existingShortNames) {
        String strSubstring;
        Intrinsics.k(lfnName, "lfnName");
        Intrinsics.k(existingShortNames, "existingShortNames");
        Locale locale = Locale.ROOT;
        Intrinsics.f(locale, "Locale.ROOT");
        String upperCase = lfnName.toUpperCase(locale);
        Intrinsics.f(upperCase, "(this as java.lang.String).toUpperCase(locale)");
        int length = upperCase.length() - 1;
        int i7 = 0;
        int i8 = 0;
        boolean z6 = false;
        while (i8 <= length) {
            boolean z7 = upperCase.charAt(!z6 ? i8 : length) <= ' ';
            if (z6) {
                if (!z7) {
                    break;
                }
                length--;
            } else if (z7) {
                i8++;
            } else {
                z6 = true;
            }
        }
        String string = upperCase.subSequence(i8, length + 1).toString();
        int i9 = 0;
        while (i9 < string.length() && string.charAt(i9) == '.') {
            i9++;
        }
        String strSubstring2 = string.substring(i9);
        Intrinsics.f(strSubstring2, "(this as java.lang.String).substring(startIndex)");
        String strE = m.E(strSubstring2, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "", false, 4, null);
        int iH0 = StringsKt__StringsKt.h0(strE, FileUtils.FILE_EXTENSION_SEPARATOR, 0, false, 6, null);
        if (iH0 == -1) {
            strSubstring = "";
        } else {
            if (strE == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring3 = strE.substring(0, iH0);
            Intrinsics.f(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            String strSubstring4 = strE.substring(iH0 + 1);
            Intrinsics.f(strSubstring4, "(this as java.lang.String).substring(startIndex)");
            if (strSubstring4.length() > 3) {
                strSubstring = strSubstring4.substring(0, 3);
                Intrinsics.f(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            } else {
                strSubstring = strSubstring4;
            }
            strE = strSubstring3;
        }
        if (containsInvalidChars(strE)) {
            strE = replaceInvalidChars(strE);
        }
        if (containsInvalidChars(strSubstring)) {
            strSubstring = replaceInvalidChars(strSubstring);
        }
        if (strE.length() == 0) {
            strE = "__";
        } else if (strE.length() == 1) {
            strE = strE + "_";
        } else if (strE.length() != 2 && strE.length() > 2) {
            strE = strE.substring(0, 2);
            Intrinsics.f(strE, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        if (strSubstring.length() == 0) {
            strSubstring = "000";
        } else if (strSubstring.length() == 1) {
            strSubstring = strSubstring + "00";
        } else if (strSubstring.length() == 2) {
            strSubstring = strSubstring + "0";
        }
        ShortName shortName = new ShortName(strE + "0000~0", strSubstring);
        String nextHexPart = "0000";
        while (containShortName(existingShortNames, shortName)) {
            nextHexPart = getNextHexPart(nextHexPart, 4);
            if (nextHexPart == null) {
                i7++;
                if (i7 >= 10) {
                    break;
                }
                nextHexPart = "0000";
            }
            shortName = new ShortName(strE + nextHexPart + '~' + i7, strSubstring);
        }
        return shortName;
    }
}
