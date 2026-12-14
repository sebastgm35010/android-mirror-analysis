package kotlin.text;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class o extends n {
    public static final String a1(String str, int i7) {
        Intrinsics.j(str, "<this>");
        if (i7 >= 0) {
            String strSubstring = str.substring(kotlin.ranges.d.j(i7, str.length()));
            Intrinsics.i(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i7 + " is less than zero.").toString());
    }

    public static String b1(String str, int i7) {
        Intrinsics.j(str, "<this>");
        if (i7 >= 0) {
            return d1(str, kotlin.ranges.d.f(str.length() - i7, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + i7 + " is less than zero.").toString());
    }

    public static char c1(CharSequence charSequence) {
        Intrinsics.j(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(StringsKt__StringsKt.U(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static String d1(String str, int i7) {
        Intrinsics.j(str, "<this>");
        if (i7 >= 0) {
            String strSubstring = str.substring(0, kotlin.ranges.d.j(i7, str.length()));
            Intrinsics.i(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i7 + " is less than zero.").toString());
    }
}
