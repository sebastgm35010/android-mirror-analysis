package kotlin.text;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class f extends e {

    static final class a extends Lambda implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f52780b = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String line) {
            Intrinsics.j(line, "line");
            return line;
        }
    }

    static final class b extends Lambda implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f52781b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.f52781b = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String line) {
            Intrinsics.j(line, "line");
            return this.f52781b + line;
        }
    }

    private static final Function1 b(String str) {
        return str.length() == 0 ? a.f52780b : new b(str);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    private static final int c(String str) {
        int length = str.length();
        int i7 = 0;
        while (i7 < length) {
            if (!kotlin.text.a.c(str.charAt(i7))) {
                if (i7 == -1) {
                    return str.length();
                }
                return i7;
            }
            i7++;
        }
        i7 = -1;
        if (i7 == -1) {
            return str.length();
        }
        return i7;
    }

    public static final String d(String str, String newIndent) {
        String str2;
        Intrinsics.j(str, "<this>");
        Intrinsics.j(newIndent, "newIndent");
        List listK0 = StringsKt__StringsKt.k0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listK0) {
            if (!StringsKt__StringsKt.c0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(c((String) it.next())));
        }
        Integer num = (Integer) CollectionsKt___CollectionsKt.w0(arrayList2);
        int i7 = 0;
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (newIndent.length() * listK0.size());
        Function1 function1B = b(newIndent);
        int iM = kotlin.collections.f.m(listK0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listK0) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                kotlin.collections.f.u();
            }
            String str3 = (String) obj2;
            if ((i7 == 0 || i7 == iM) && StringsKt__StringsKt.c0(str3)) {
                str3 = null;
            } else {
                String strA1 = o.a1(str3, iIntValue);
                if (strA1 != null && (str2 = (String) function1B.invoke(strA1)) != null) {
                    str3 = str2;
                }
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            i7 = i8;
        }
        String string = ((StringBuilder) CollectionsKt___CollectionsKt.n0(arrayList3, new StringBuilder(length), "\n", null, null, 0, null, null, 124, null)).toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public static final String e(String str, String newIndent, String marginPrefix) {
        int i7;
        String str2;
        Intrinsics.j(str, "<this>");
        Intrinsics.j(newIndent, "newIndent");
        Intrinsics.j(marginPrefix, "marginPrefix");
        if (!(!StringsKt__StringsKt.c0(marginPrefix))) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
        List listK0 = StringsKt__StringsKt.k0(str);
        int length = str.length() + (newIndent.length() * listK0.size());
        Function1 function1B = b(newIndent);
        int iM = kotlin.collections.f.m(listK0);
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        for (Object obj : listK0) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                kotlin.collections.f.u();
            }
            String str3 = (String) obj;
            String strSubstring = null;
            if ((i8 == 0 || i8 == iM) && StringsKt__StringsKt.c0(str3)) {
                str3 = null;
            } else {
                int length2 = str3.length();
                int i10 = 0;
                while (true) {
                    if (i10 >= length2) {
                        i7 = -1;
                        break;
                    }
                    if (!kotlin.text.a.c(str3.charAt(i10))) {
                        i7 = i10;
                        break;
                    }
                    i10++;
                }
                if (i7 != -1) {
                    int i11 = i7;
                    if (m.H(str3, marginPrefix, i7, false, 4, null)) {
                        int length3 = i11 + marginPrefix.length();
                        Intrinsics.h(str3, "null cannot be cast to non-null type java.lang.String");
                        strSubstring = str3.substring(length3);
                        Intrinsics.i(strSubstring, "substring(...)");
                    }
                }
                if (strSubstring != null && (str2 = (String) function1B.invoke(strSubstring)) != null) {
                    str3 = str2;
                }
            }
            if (str3 != null) {
                arrayList.add(str3);
            }
            i8 = i9;
        }
        String string = ((StringBuilder) CollectionsKt___CollectionsKt.n0(arrayList, new StringBuilder(length), "\n", null, null, 0, null, null, 124, null)).toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public static String f(String str) {
        Intrinsics.j(str, "<this>");
        return d(str, "");
    }

    public static final String g(String str, String marginPrefix) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(marginPrefix, "marginPrefix");
        return e(str, "", marginPrefix);
    }

    public static /* synthetic */ String h(String str, String str2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str2 = "|";
        }
        return g(str, str2);
    }
}
