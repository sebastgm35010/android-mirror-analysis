package kotlin.text;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    public static int a(int i7) {
        if (2 <= i7 && i7 < 37) {
            return i7;
        }
        throw new IllegalArgumentException("radix " + i7 + " was not in valid range " + new IntRange(2, 36));
    }

    public static final int b(char c7, int i7) {
        return Character.digit((int) c7, i7);
    }

    public static boolean c(char c7) {
        return Character.isWhitespace(c7) || Character.isSpaceChar(c7);
    }

    public static String d(char c7, Locale locale) {
        Intrinsics.j(locale, "locale");
        String strE = e(c7, locale);
        if (strE.length() <= 1) {
            String strValueOf = String.valueOf(c7);
            Intrinsics.h(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = strValueOf.toUpperCase(Locale.ROOT);
            Intrinsics.i(upperCase, "toUpperCase(...)");
            return !Intrinsics.e(strE, upperCase) ? strE : String.valueOf(Character.toTitleCase(c7));
        }
        if (c7 == 329) {
            return strE;
        }
        char cCharAt = strE.charAt(0);
        Intrinsics.h(strE, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = strE.substring(1);
        Intrinsics.i(strSubstring, "substring(...)");
        Intrinsics.h(strSubstring, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
        Intrinsics.i(lowerCase, "toLowerCase(...)");
        return cCharAt + lowerCase;
    }

    public static final String e(char c7, Locale locale) {
        Intrinsics.j(locale, "locale");
        String strValueOf = String.valueOf(c7);
        Intrinsics.h(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(locale);
        Intrinsics.i(upperCase, "toUpperCase(...)");
        return upperCase;
    }
}
