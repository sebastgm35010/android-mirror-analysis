package kotlin.text;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CharIterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.apache.mina.proxy.handlers.http.HttpProxyConstants;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class StringsKt__StringsKt extends m {

    static final class a extends Lambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ char[] f52768b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ boolean f52769f0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(char[] cArr, boolean z6) {
            super(2);
            this.f52768b = cArr;
            this.f52769f0 = z6;
        }

        public final Pair a(CharSequence $receiver, int i7) {
            Intrinsics.j($receiver, "$this$$receiver");
            int iB0 = StringsKt__StringsKt.b0($receiver, this.f52768b, i7, this.f52769f0);
            if (iB0 < 0) {
                return null;
            }
            return TuplesKt.a(Integer.valueOf(iB0), 1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((CharSequence) obj, ((Number) obj2).intValue());
        }
    }

    static final class b extends Lambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f52770b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ boolean f52771f0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List list, boolean z6) {
            super(2);
            this.f52770b = list;
            this.f52771f0 = z6;
        }

        public final Pair a(CharSequence $receiver, int i7) {
            Intrinsics.j($receiver, "$this$$receiver");
            Pair pairS = StringsKt__StringsKt.S($receiver, this.f52770b, i7, this.f52771f0, false);
            if (pairS != null) {
                return TuplesKt.a(pairS.h(), Integer.valueOf(((String) pairS.i()).length()));
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((CharSequence) obj, ((Number) obj2).intValue());
        }
    }

    static final class c extends Lambda implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CharSequence f52772b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(CharSequence charSequence) {
            super(1);
            this.f52772b = charSequence;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(IntRange it) {
            Intrinsics.j(it, "it");
            return StringsKt__StringsKt.K0(this.f52772b, it);
        }
    }

    public static final List A0(CharSequence charSequence, String[] delimiters, boolean z6, int i7) {
        Intrinsics.j(charSequence, "<this>");
        Intrinsics.j(delimiters, "delimiters");
        if (delimiters.length == 1) {
            String str = delimiters[0];
            if (str.length() != 0) {
                return B0(charSequence, str, z6, i7);
            }
        }
        Iterable iterableK = SequencesKt___SequencesKt.k(s0(charSequence, delimiters, 0, z6, i7, 2, null));
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(iterableK, 10));
        Iterator it = iterableK.iterator();
        while (it.hasNext()) {
            arrayList.add(K0(charSequence, (IntRange) it.next()));
        }
        return arrayList;
    }

    private static final List B0(CharSequence charSequence, String str, boolean z6, int i7) {
        y0(i7);
        int length = 0;
        int iW = W(charSequence, str, 0, z6);
        if (iW == -1 || i7 == 1) {
            return kotlin.collections.e.e(charSequence.toString());
        }
        boolean z7 = i7 > 0;
        ArrayList arrayList = new ArrayList(z7 ? kotlin.ranges.d.j(i7, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iW).toString());
            length = str.length() + iW;
            if (z7 && arrayList.size() == i7 - 1) {
                break;
            }
            iW = W(charSequence, str, length, z6);
        } while (iW != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List C0(CharSequence charSequence, char[] cArr, boolean z6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z6 = false;
        }
        if ((i8 & 4) != 0) {
            i7 = 0;
        }
        return z0(charSequence, cArr, z6, i7);
    }

    public static /* synthetic */ List D0(CharSequence charSequence, String[] strArr, boolean z6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z6 = false;
        }
        if ((i8 & 4) != 0) {
            i7 = 0;
        }
        return A0(charSequence, strArr, z6, i7);
    }

    public static final Sequence E0(CharSequence charSequence, String[] delimiters, boolean z6, int i7) {
        Intrinsics.j(charSequence, "<this>");
        Intrinsics.j(delimiters, "delimiters");
        return SequencesKt___SequencesKt.z(s0(charSequence, delimiters, 0, z6, i7, 2, null), new c(charSequence));
    }

    public static /* synthetic */ Sequence F0(CharSequence charSequence, String[] strArr, boolean z6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z6 = false;
        }
        if ((i8 & 4) != 0) {
            i7 = 0;
        }
        return E0(charSequence, strArr, z6, i7);
    }

    public static final boolean G0(CharSequence charSequence, char c7, boolean z6) {
        Intrinsics.j(charSequence, "<this>");
        return charSequence.length() > 0 && kotlin.text.b.f(charSequence.charAt(0), c7, z6);
    }

    public static final boolean H0(CharSequence charSequence, CharSequence prefix, boolean z6) {
        Intrinsics.j(charSequence, "<this>");
        Intrinsics.j(prefix, "prefix");
        return (!z6 && (charSequence instanceof String) && (prefix instanceof String)) ? m.I((String) charSequence, (String) prefix, false, 2, null) : t0(charSequence, 0, prefix, 0, prefix.length(), z6);
    }

    public static /* synthetic */ boolean I0(CharSequence charSequence, char c7, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        return G0(charSequence, c7, z6);
    }

    public static /* synthetic */ boolean J0(CharSequence charSequence, CharSequence charSequence2, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        return H0(charSequence, charSequence2, z6);
    }

    public static final boolean K(CharSequence charSequence, char c7, boolean z6) {
        Intrinsics.j(charSequence, "<this>");
        return Z(charSequence, c7, 0, z6, 2, null) >= 0;
    }

    public static final String K0(CharSequence charSequence, IntRange range) {
        Intrinsics.j(charSequence, "<this>");
        Intrinsics.j(range, "range");
        return charSequence.subSequence(range.getStart().intValue(), range.getEndInclusive().intValue() + 1).toString();
    }

    public static boolean L(CharSequence charSequence, CharSequence other, boolean z6) {
        Intrinsics.j(charSequence, "<this>");
        Intrinsics.j(other, "other");
        if (other instanceof String) {
            if (a0(charSequence, (String) other, 0, z6, 2, null) < 0) {
                return false;
            }
        } else if (Y(charSequence, other, 0, charSequence.length(), z6, false, 16, null) < 0) {
            return false;
        }
        return true;
    }

    public static final String L0(String str, char c7, String missingDelimiterValue) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(missingDelimiterValue, "missingDelimiterValue");
        int iZ = Z(str, c7, 0, false, 6, null);
        if (iZ == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iZ + 1, str.length());
        Intrinsics.i(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ boolean M(CharSequence charSequence, char c7, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        return K(charSequence, c7, z6);
    }

    public static final String M0(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(delimiter, "delimiter");
        Intrinsics.j(missingDelimiterValue, "missingDelimiterValue");
        int iA0 = a0(str, delimiter, 0, false, 6, null);
        if (iA0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iA0 + delimiter.length(), str.length());
        Intrinsics.i(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ boolean N(CharSequence charSequence, CharSequence charSequence2, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        return L(charSequence, charSequence2, z6);
    }

    public static /* synthetic */ String N0(String str, char c7, String str2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = str;
        }
        return L0(str, c7, str2);
    }

    public static final boolean O(CharSequence charSequence, char c7, boolean z6) {
        Intrinsics.j(charSequence, "<this>");
        return charSequence.length() > 0 && kotlin.text.b.f(charSequence.charAt(U(charSequence)), c7, z6);
    }

    public static /* synthetic */ String O0(String str, String str2, String str3, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str3 = str;
        }
        return M0(str, str2, str3);
    }

    public static final boolean P(CharSequence charSequence, CharSequence suffix, boolean z6) {
        Intrinsics.j(charSequence, "<this>");
        Intrinsics.j(suffix, "suffix");
        return (!z6 && (charSequence instanceof String) && (suffix instanceof String)) ? m.u((String) charSequence, (String) suffix, false, 2, null) : t0(charSequence, charSequence.length() - suffix.length(), suffix, 0, suffix.length(), z6);
    }

    public static String P0(String str, char c7, String missingDelimiterValue) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(missingDelimiterValue, "missingDelimiterValue");
        int iG0 = g0(str, c7, 0, false, 6, null);
        if (iG0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iG0 + 1, str.length());
        Intrinsics.i(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ boolean Q(CharSequence charSequence, char c7, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        return O(charSequence, c7, z6);
    }

    public static final String Q0(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(delimiter, "delimiter");
        Intrinsics.j(missingDelimiterValue, "missingDelimiterValue");
        int iH0 = h0(str, delimiter, 0, false, 6, null);
        if (iH0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iH0 + delimiter.length(), str.length());
        Intrinsics.i(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ boolean R(CharSequence charSequence, CharSequence charSequence2, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        return P(charSequence, charSequence2, z6);
    }

    public static /* synthetic */ String R0(String str, char c7, String str2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = str;
        }
        return P0(str, c7, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair S(CharSequence charSequence, Collection collection, int i7, boolean z6, boolean z7) {
        Object next;
        String str;
        Object next2;
        String str2;
        if (!z6 && collection.size() == 1) {
            String str3 = (String) CollectionsKt___CollectionsKt.D0(collection);
            int iA0 = !z7 ? a0(charSequence, str3, i7, false, 4, null) : h0(charSequence, str3, i7, false, 4, null);
            if (iA0 < 0) {
                return null;
            }
            return TuplesKt.a(Integer.valueOf(iA0), str3);
        }
        IntProgression intRange = !z7 ? new IntRange(kotlin.ranges.d.f(i7, 0), charSequence.length()) : kotlin.ranges.d.p(kotlin.ranges.d.j(i7, U(charSequence)), 0);
        if (charSequence instanceof String) {
            int iE = intRange.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
            int iG = intRange.getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String();
            int iN = intRange.getStep();
            if ((iN > 0 && iE <= iG) || (iN < 0 && iG <= iE)) {
                while (true) {
                    Iterator it = collection.iterator();
                    do {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        str2 = (String) next2;
                    } while (!m.y(str2, 0, (String) charSequence, iE, str2.length(), z6));
                    String str4 = (String) next2;
                    if (str4 != null) {
                        return TuplesKt.a(Integer.valueOf(iE), str4);
                    }
                    if (iE != iG) {
                        iE += iN;
                    }
                }
            }
        } else {
            int iE2 = intRange.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
            int iG2 = intRange.getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String();
            int iN2 = intRange.getStep();
            if ((iN2 > 0 && iE2 <= iG2) || (iN2 < 0 && iG2 <= iE2)) {
                while (true) {
                    Iterator it2 = collection.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        str = (String) next;
                    } while (!t0(str, 0, charSequence, iE2, str.length(), z6));
                    String str5 = (String) next;
                    if (str5 != null) {
                        return TuplesKt.a(Integer.valueOf(iE2), str5);
                    }
                    if (iE2 != iG2) {
                        iE2 += iN2;
                    }
                }
            }
        }
        return null;
    }

    public static /* synthetic */ String S0(String str, String str2, String str3, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str3 = str;
        }
        return Q0(str, str2, str3);
    }

    public static IntRange T(CharSequence charSequence) {
        Intrinsics.j(charSequence, "<this>");
        return new IntRange(0, charSequence.length() - 1);
    }

    public static final String T0(String str, char c7, String missingDelimiterValue) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(missingDelimiterValue, "missingDelimiterValue");
        int iZ = Z(str, c7, 0, false, 6, null);
        if (iZ == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iZ);
        Intrinsics.i(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static int U(CharSequence charSequence) {
        Intrinsics.j(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static String U0(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(delimiter, "delimiter");
        Intrinsics.j(missingDelimiterValue, "missingDelimiterValue");
        int iA0 = a0(str, delimiter, 0, false, 6, null);
        if (iA0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iA0);
        Intrinsics.i(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final int V(CharSequence charSequence, char c7, int i7, boolean z6) {
        Intrinsics.j(charSequence, "<this>");
        return (z6 || !(charSequence instanceof String)) ? b0(charSequence, new char[]{c7}, i7, z6) : ((String) charSequence).indexOf(c7, i7);
    }

    public static /* synthetic */ String V0(String str, char c7, String str2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = str;
        }
        return T0(str, c7, str2);
    }

    public static final int W(CharSequence charSequence, String string, int i7, boolean z6) {
        Intrinsics.j(charSequence, "<this>");
        Intrinsics.j(string, "string");
        return (z6 || !(charSequence instanceof String)) ? Y(charSequence, string, i7, charSequence.length(), z6, false, 16, null) : ((String) charSequence).indexOf(string, i7);
    }

    public static /* synthetic */ String W0(String str, String str2, String str3, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str3 = str;
        }
        return U0(str, str2, str3);
    }

    private static final int X(CharSequence charSequence, CharSequence charSequence2, int i7, int i8, boolean z6, boolean z7) {
        IntProgression intRange = !z7 ? new IntRange(kotlin.ranges.d.f(i7, 0), kotlin.ranges.d.j(i8, charSequence.length())) : kotlin.ranges.d.p(kotlin.ranges.d.j(i7, U(charSequence)), kotlin.ranges.d.f(i8, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iE = intRange.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
            int iG = intRange.getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String();
            int iN = intRange.getStep();
            if ((iN <= 0 || iE > iG) && (iN >= 0 || iG > iE)) {
                return -1;
            }
            while (!m.y((String) charSequence2, 0, (String) charSequence, iE, charSequence2.length(), z6)) {
                if (iE == iG) {
                    return -1;
                }
                iE += iN;
            }
            return iE;
        }
        int iE2 = intRange.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
        int iG2 = intRange.getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String();
        int iN2 = intRange.getStep();
        if ((iN2 <= 0 || iE2 > iG2) && (iN2 >= 0 || iG2 > iE2)) {
            return -1;
        }
        while (!t0(charSequence2, 0, charSequence, iE2, charSequence2.length(), z6)) {
            if (iE2 == iG2) {
                return -1;
            }
            iE2 += iN2;
        }
        return iE2;
    }

    public static String X0(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(delimiter, "delimiter");
        Intrinsics.j(missingDelimiterValue, "missingDelimiterValue");
        int iH0 = h0(str, delimiter, 0, false, 6, null);
        if (iH0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iH0);
        Intrinsics.i(strSubstring, "substring(...)");
        return strSubstring;
    }

    static /* synthetic */ int Y(CharSequence charSequence, CharSequence charSequence2, int i7, int i8, boolean z6, boolean z7, int i9, Object obj) {
        if ((i9 & 16) != 0) {
            z7 = false;
        }
        return X(charSequence, charSequence2, i7, i8, z6, z7);
    }

    public static CharSequence Y0(CharSequence charSequence) {
        Intrinsics.j(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i7 = 0;
        boolean z6 = false;
        while (i7 <= length) {
            boolean zC = kotlin.text.a.c(charSequence.charAt(!z6 ? i7 : length));
            if (z6) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i7++;
            } else {
                z6 = true;
            }
        }
        return charSequence.subSequence(i7, length + 1);
    }

    public static /* synthetic */ int Z(CharSequence charSequence, char c7, int i7, boolean z6, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i7 = 0;
        }
        if ((i8 & 4) != 0) {
            z6 = false;
        }
        return V(charSequence, c7, i7, z6);
    }

    public static String Z0(String str, char... chars) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(chars, "chars");
        int length = str.length() - 1;
        int i7 = 0;
        boolean z6 = false;
        while (i7 <= length) {
            boolean zA = ArraysKt___ArraysKt.A(chars, str.charAt(!z6 ? i7 : length));
            if (z6) {
                if (!zA) {
                    break;
                }
                length--;
            } else if (zA) {
                i7++;
            } else {
                z6 = true;
            }
        }
        return str.subSequence(i7, length + 1).toString();
    }

    public static /* synthetic */ int a0(CharSequence charSequence, String str, int i7, boolean z6, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i7 = 0;
        }
        if ((i8 & 4) != 0) {
            z6 = false;
        }
        return W(charSequence, str, i7, z6);
    }

    public static final int b0(CharSequence charSequence, char[] chars, int i7, boolean z6) {
        Intrinsics.j(charSequence, "<this>");
        Intrinsics.j(chars, "chars");
        if (!z6 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(ArraysKt___ArraysKt.l0(chars), i7);
        }
        int iF = kotlin.ranges.d.f(i7, 0);
        int iU = U(charSequence);
        if (iF > iU) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iF);
            for (char c7 : chars) {
                if (kotlin.text.b.f(c7, cCharAt, z6)) {
                    return iF;
                }
            }
            if (iF == iU) {
                return -1;
            }
            iF++;
        }
    }

    public static boolean c0(CharSequence charSequence) {
        Intrinsics.j(charSequence, "<this>");
        for (int i7 = 0; i7 < charSequence.length(); i7++) {
            if (!kotlin.text.a.c(charSequence.charAt(i7))) {
                return false;
            }
        }
        return true;
    }

    public static final CharIterator d0(final CharSequence charSequence) {
        Intrinsics.j(charSequence, "<this>");
        return new CharIterator() { // from class: kotlin.text.StringsKt__StringsKt$iterator$1

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            private int index;

            @Override // kotlin.collections.CharIterator
            public char f() {
                CharSequence charSequence2 = charSequence;
                int i7 = this.index;
                this.index = i7 + 1;
                return charSequence2.charAt(i7);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < charSequence.length();
            }
        };
    }

    public static final int e0(CharSequence charSequence, char c7, int i7, boolean z6) {
        Intrinsics.j(charSequence, "<this>");
        return (z6 || !(charSequence instanceof String)) ? i0(charSequence, new char[]{c7}, i7, z6) : ((String) charSequence).lastIndexOf(c7, i7);
    }

    public static final int f0(CharSequence charSequence, String string, int i7, boolean z6) {
        Intrinsics.j(charSequence, "<this>");
        Intrinsics.j(string, "string");
        return (z6 || !(charSequence instanceof String)) ? X(charSequence, string, i7, 0, z6, true) : ((String) charSequence).lastIndexOf(string, i7);
    }

    public static /* synthetic */ int g0(CharSequence charSequence, char c7, int i7, boolean z6, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i7 = U(charSequence);
        }
        if ((i8 & 4) != 0) {
            z6 = false;
        }
        return e0(charSequence, c7, i7, z6);
    }

    public static /* synthetic */ int h0(CharSequence charSequence, String str, int i7, boolean z6, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i7 = U(charSequence);
        }
        if ((i8 & 4) != 0) {
            z6 = false;
        }
        return f0(charSequence, str, i7, z6);
    }

    public static final int i0(CharSequence charSequence, char[] chars, int i7, boolean z6) {
        Intrinsics.j(charSequence, "<this>");
        Intrinsics.j(chars, "chars");
        if (!z6 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(ArraysKt___ArraysKt.l0(chars), i7);
        }
        for (int iJ = kotlin.ranges.d.j(i7, U(charSequence)); -1 < iJ; iJ--) {
            char cCharAt = charSequence.charAt(iJ);
            for (char c7 : chars) {
                if (kotlin.text.b.f(c7, cCharAt, z6)) {
                    return iJ;
                }
            }
        }
        return -1;
    }

    public static final Sequence j0(CharSequence charSequence) {
        Intrinsics.j(charSequence, "<this>");
        return F0(charSequence, new String[]{HttpProxyConstants.CRLF, "\n", "\r"}, false, 0, 6, null);
    }

    public static final List k0(CharSequence charSequence) {
        Intrinsics.j(charSequence, "<this>");
        return SequencesKt___SequencesKt.H(j0(charSequence));
    }

    public static final CharSequence l0(CharSequence charSequence, int i7, char c7) {
        Intrinsics.j(charSequence, "<this>");
        if (i7 < 0) {
            throw new IllegalArgumentException("Desired length " + i7 + " is less than zero.");
        }
        if (i7 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(i7);
        sb.append(charSequence);
        int length = i7 - charSequence.length();
        int i8 = 1;
        if (1 <= length) {
            while (true) {
                sb.append(c7);
                if (i8 == length) {
                    break;
                }
                i8++;
            }
        }
        return sb;
    }

    public static String m0(String str, int i7, char c7) {
        Intrinsics.j(str, "<this>");
        return l0(str, i7, c7).toString();
    }

    public static final CharSequence n0(CharSequence charSequence, int i7, char c7) {
        Intrinsics.j(charSequence, "<this>");
        if (i7 < 0) {
            throw new IllegalArgumentException("Desired length " + i7 + " is less than zero.");
        }
        if (i7 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(i7);
        int length = i7 - charSequence.length();
        int i8 = 1;
        if (1 <= length) {
            while (true) {
                sb.append(c7);
                if (i8 == length) {
                    break;
                }
                i8++;
            }
        }
        sb.append(charSequence);
        return sb;
    }

    public static String o0(String str, int i7, char c7) {
        Intrinsics.j(str, "<this>");
        return n0(str, i7, c7).toString();
    }

    private static final Sequence p0(CharSequence charSequence, char[] cArr, int i7, boolean z6, int i8) {
        y0(i8);
        return new DelimitedRangesSequence(charSequence, i7, i8, new a(cArr, z6));
    }

    private static final Sequence q0(CharSequence charSequence, String[] strArr, int i7, boolean z6, int i8) {
        y0(i8);
        return new DelimitedRangesSequence(charSequence, i7, i8, new b(ArraysKt___ArraysJvmKt.f(strArr), z6));
    }

    static /* synthetic */ Sequence r0(CharSequence charSequence, char[] cArr, int i7, boolean z6, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i7 = 0;
        }
        if ((i9 & 4) != 0) {
            z6 = false;
        }
        if ((i9 & 8) != 0) {
            i8 = 0;
        }
        return p0(charSequence, cArr, i7, z6, i8);
    }

    static /* synthetic */ Sequence s0(CharSequence charSequence, String[] strArr, int i7, boolean z6, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i7 = 0;
        }
        if ((i9 & 4) != 0) {
            z6 = false;
        }
        if ((i9 & 8) != 0) {
            i8 = 0;
        }
        return q0(charSequence, strArr, i7, z6, i8);
    }

    public static final boolean t0(CharSequence charSequence, int i7, CharSequence other, int i8, int i9, boolean z6) {
        Intrinsics.j(charSequence, "<this>");
        Intrinsics.j(other, "other");
        if (i8 < 0 || i7 < 0 || i7 > charSequence.length() - i9 || i8 > other.length() - i9) {
            return false;
        }
        for (int i10 = 0; i10 < i9; i10++) {
            if (!kotlin.text.b.f(charSequence.charAt(i7 + i10), other.charAt(i8 + i10), z6)) {
                return false;
            }
        }
        return true;
    }

    public static String u0(String str, CharSequence prefix) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(prefix, "prefix");
        if (!J0(str, prefix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        Intrinsics.i(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String v0(String str, CharSequence suffix) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(suffix, "suffix");
        if (!R(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - suffix.length());
        Intrinsics.i(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String w0(String str, CharSequence delimiter) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(delimiter, "delimiter");
        return x0(str, delimiter, delimiter);
    }

    public static final String x0(String str, CharSequence prefix, CharSequence suffix) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(prefix, "prefix");
        Intrinsics.j(suffix, "suffix");
        if (str.length() < prefix.length() + suffix.length() || !J0(str, prefix, false, 2, null) || !R(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length(), str.length() - suffix.length());
        Intrinsics.i(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final void y0(int i7) {
        if (i7 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i7).toString());
    }

    public static final List z0(CharSequence charSequence, char[] delimiters, boolean z6, int i7) {
        Intrinsics.j(charSequence, "<this>");
        Intrinsics.j(delimiters, "delimiters");
        if (delimiters.length == 1) {
            return B0(charSequence, String.valueOf(delimiters[0]), z6, i7);
        }
        Iterable iterableK = SequencesKt___SequencesKt.k(r0(charSequence, delimiters, 0, z6, i7, 2, null));
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(iterableK, 10));
        Iterator it = iterableK.iterator();
        while (it.hasNext()) {
            arrayList.add(K0(charSequence, (IntRange) it.next()));
        }
        return arrayList;
    }
}
