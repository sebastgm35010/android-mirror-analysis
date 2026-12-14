package kotlin.reflect.jvm.internal.impl.name;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.m;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nFqNamesUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FqNamesUtil.kt\norg/jetbrains/kotlin/name/FqNamesUtilKt\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,86:1\n535#2:87\n520#2,6:88\n1#3:94\n*S KotlinDebug\n*F\n+ 1 FqNamesUtil.kt\norg/jetbrains/kotlin/name/FqNamesUtilKt\n*L\n73#1:87\n73#1:88,6\n*E\n"})
public final class FqNamesUtilKt {

    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51407a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.BEGINNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.AFTER_DOT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.MIDDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f51407a = iArr;
        }
    }

    public static final Object a(FqName fqName, Map values) {
        Object next;
        Intrinsics.j(fqName, "<this>");
        Intrinsics.j(values, "values");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : values.entrySet()) {
            FqName fqName2 = (FqName) entry.getKey();
            if (Intrinsics.e(fqName, fqName2) || b(fqName, fqName2)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (!(!linkedHashMap.isEmpty())) {
            linkedHashMap = null;
        }
        if (linkedHashMap == null) {
            return null;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int length = g((FqName) ((Map.Entry) next).getKey(), fqName).b().length();
                do {
                    Object next2 = it.next();
                    int length2 = g((FqName) ((Map.Entry) next2).getKey(), fqName).b().length();
                    if (length > length2) {
                        next = next2;
                        length = length2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 != null) {
            return entry2.getValue();
        }
        return null;
    }

    public static final boolean b(FqName fqName, FqName packageName) {
        Intrinsics.j(fqName, "<this>");
        Intrinsics.j(packageName, "packageName");
        return Intrinsics.e(f(fqName), packageName);
    }

    private static final boolean c(String str, String str2) {
        return m.I(str, str2, false, 2, null) && str.charAt(str2.length()) == '.';
    }

    public static final boolean d(FqName fqName, FqName packageName) {
        Intrinsics.j(fqName, "<this>");
        Intrinsics.j(packageName, "packageName");
        if (Intrinsics.e(fqName, packageName) || packageName.d()) {
            return true;
        }
        String strB = fqName.b();
        Intrinsics.i(strB, "asString(...)");
        String strB2 = packageName.b();
        Intrinsics.i(strB2, "asString(...)");
        return c(strB, strB2);
    }

    public static final boolean e(String str) {
        if (str == null) {
            return false;
        }
        a aVar = a.BEGINNING;
        for (int i7 = 0; i7 < str.length(); i7++) {
            char cCharAt = str.charAt(i7);
            int i8 = WhenMappings.f51407a[aVar.ordinal()];
            if (i8 == 1 || i8 == 2) {
                if (!Character.isJavaIdentifierStart(cCharAt)) {
                    return false;
                }
                aVar = a.MIDDLE;
            } else {
                if (i8 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (cCharAt == '.') {
                    aVar = a.AFTER_DOT;
                } else if (!Character.isJavaIdentifierPart(cCharAt)) {
                    return false;
                }
            }
        }
        return aVar != a.AFTER_DOT;
    }

    public static final FqName f(FqName fqName) {
        Intrinsics.j(fqName, "<this>");
        if (fqName.d()) {
            return null;
        }
        return fqName.e();
    }

    public static final FqName g(FqName fqName, FqName prefix) {
        Intrinsics.j(fqName, "<this>");
        Intrinsics.j(prefix, "prefix");
        if (!d(fqName, prefix) || prefix.d()) {
            return fqName;
        }
        if (Intrinsics.e(fqName, prefix)) {
            FqName ROOT = FqName.f51397c;
            Intrinsics.i(ROOT, "ROOT");
            return ROOT;
        }
        String strB = fqName.b();
        Intrinsics.i(strB, "asString(...)");
        String strSubstring = strB.substring(prefix.b().length() + 1);
        Intrinsics.i(strSubstring, "substring(...)");
        return new FqName(strSubstring);
    }
}
