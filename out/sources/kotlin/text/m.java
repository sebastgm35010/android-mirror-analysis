package kotlin.text;

import java.util.Comparator;
import java.util.Locale;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class m extends l {
    public static String A(CharSequence charSequence, int i7) {
        Intrinsics.j(charSequence, "<this>");
        if (i7 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i7 + '.').toString());
        }
        if (i7 == 0) {
            return "";
        }
        int i8 = 1;
        if (i7 == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i7];
            for (int i9 = 0; i9 < i7; i9++) {
                cArr[i9] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(charSequence.length() * i7);
        if (1 <= i7) {
            while (true) {
                sb.append(charSequence);
                if (i8 == i7) {
                    break;
                }
                i8++;
            }
        }
        String string = sb.toString();
        Intrinsics.g(string);
        return string;
    }

    public static final String B(String str, char c7, char c8, boolean z6) {
        Intrinsics.j(str, "<this>");
        if (!z6) {
            String strReplace = str.replace(c7, c8);
            Intrinsics.i(strReplace, "replace(...)");
            return strReplace;
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i7 = 0; i7 < str.length(); i7++) {
            char cCharAt = str.charAt(i7);
            if (b.f(cCharAt, c7, z6)) {
                cCharAt = c8;
            }
            sb.append(cCharAt);
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public static final String C(String str, String oldValue, String newValue, boolean z6) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(oldValue, "oldValue");
        Intrinsics.j(newValue, "newValue");
        int i7 = 0;
        int iW = StringsKt__StringsKt.W(str, oldValue, 0, z6);
        if (iW < 0) {
            return str;
        }
        int length = oldValue.length();
        int iF = kotlin.ranges.d.f(length, 1);
        int length2 = (str.length() - length) + newValue.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i7, iW);
            sb.append(newValue);
            i7 = iW + length;
            if (iW >= str.length()) {
                break;
            }
            iW = StringsKt__StringsKt.W(str, oldValue, iW + iF, z6);
        } while (iW > 0);
        sb.append((CharSequence) str, i7, str.length());
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String D(String str, char c7, char c8, boolean z6, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            z6 = false;
        }
        return B(str, c7, c8, z6);
    }

    public static /* synthetic */ String E(String str, String str2, String str3, boolean z6, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            z6 = false;
        }
        return C(str, str2, str3, z6);
    }

    public static boolean F(String str, String prefix, int i7, boolean z6) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(prefix, "prefix");
        return !z6 ? str.startsWith(prefix, i7) : y(str, i7, prefix, 0, prefix.length(), z6);
    }

    public static boolean G(String str, String prefix, boolean z6) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(prefix, "prefix");
        return !z6 ? str.startsWith(prefix) : y(str, 0, prefix, 0, prefix.length(), z6);
    }

    public static /* synthetic */ boolean H(String str, String str2, int i7, boolean z6, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            z6 = false;
        }
        return F(str, str2, i7, z6);
    }

    public static /* synthetic */ boolean I(String str, String str2, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        return G(str, str2, z6);
    }

    public static String o(String str) {
        Intrinsics.j(str, "<this>");
        Locale locale = Locale.getDefault();
        Intrinsics.i(locale, "getDefault(...)");
        return p(str, locale);
    }

    public static final String p(String str, Locale locale) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(locale, "locale");
        if (str.length() <= 0) {
            return str;
        }
        char cCharAt = str.charAt(0);
        if (!Character.isLowerCase(cCharAt)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char titleCase = Character.toTitleCase(cCharAt);
        if (titleCase != Character.toUpperCase(cCharAt)) {
            sb.append(titleCase);
        } else {
            String strSubstring = str.substring(0, 1);
            Intrinsics.i(strSubstring, "substring(...)");
            Intrinsics.h(strSubstring, "null cannot be cast to non-null type java.lang.String");
            String upperCase = strSubstring.toUpperCase(locale);
            Intrinsics.i(upperCase, "toUpperCase(...)");
            sb.append(upperCase);
        }
        String strSubstring2 = str.substring(1);
        Intrinsics.i(strSubstring2, "substring(...)");
        sb.append(strSubstring2);
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public static int q(String str, String other, boolean z6) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(other, "other");
        return z6 ? str.compareToIgnoreCase(other) : str.compareTo(other);
    }

    public static String r(char[] cArr) {
        Intrinsics.j(cArr, "<this>");
        return new String(cArr);
    }

    public static String s(char[] cArr, int i7, int i8) {
        Intrinsics.j(cArr, "<this>");
        AbstractList.INSTANCE.a(i7, i8, cArr.length);
        return new String(cArr, i7, i8 - i7);
    }

    public static final boolean t(String str, String suffix, boolean z6) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(suffix, "suffix");
        return !z6 ? str.endsWith(suffix) : y(str, str.length() - suffix.length(), suffix, 0, suffix.length(), true);
    }

    public static /* synthetic */ boolean u(String str, String str2, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        return t(str, str2, z6);
    }

    public static boolean v(String str, String str2, boolean z6) {
        if (str == null) {
            return str2 == null;
        }
        return !z6 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static /* synthetic */ boolean w(String str, String str2, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        return v(str, str2, z6);
    }

    public static Comparator x(StringCompanionObject stringCompanionObject) {
        Intrinsics.j(stringCompanionObject, "<this>");
        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        Intrinsics.i(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
        return CASE_INSENSITIVE_ORDER;
    }

    public static final boolean y(String str, int i7, String other, int i8, int i9, boolean z6) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(other, "other");
        return !z6 ? str.regionMatches(i7, other, i8, i9) : str.regionMatches(z6, i7, other, i8, i9);
    }

    public static /* synthetic */ boolean z(String str, int i7, String str2, int i8, int i9, boolean z6, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z6 = false;
        }
        return y(str, i7, str2, i8, i9, z6);
    }
}
