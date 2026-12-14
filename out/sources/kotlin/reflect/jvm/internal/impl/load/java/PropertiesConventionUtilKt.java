package kotlin.reflect.jvm.internal.impl.load.java;

import com.umeng.analytics.pro.bc;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.m;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\npropertiesConventionUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 propertiesConventionUtil.kt\norg/jetbrains/kotlin/load/java/PropertiesConventionUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,102:1\n774#2:103\n865#2,2:104\n*S KotlinDebug\n*F\n+ 1 propertiesConventionUtil.kt\norg/jetbrains/kotlin/load/java/PropertiesConventionUtilKt\n*L\n90#1:103\n90#1:104,2\n*E\n"})
public final class PropertiesConventionUtilKt {
    public static final List a(Name name) {
        Intrinsics.j(name, "name");
        String strF = name.f();
        Intrinsics.i(strF, "asString(...)");
        if (JvmAbi.c(strF)) {
            return kotlin.collections.f.o(b(name));
        }
        return JvmAbi.d(strF) ? f(name) : BuiltinSpecialProperties.f50150a.b(name);
    }

    public static final Name b(Name methodName) {
        Intrinsics.j(methodName, "methodName");
        Name nameE = e(methodName, "get", false, null, 12, null);
        return nameE == null ? e(methodName, bc.ae, false, null, 8, null) : nameE;
    }

    public static final Name c(Name methodName, boolean z6) {
        Intrinsics.j(methodName, "methodName");
        return e(methodName, "set", false, z6 ? bc.ae : null, 4, null);
    }

    private static final Name d(Name name, String str, boolean z6, String str2) {
        if (name.n()) {
            return null;
        }
        String strK = name.k();
        Intrinsics.i(strK, "getIdentifier(...)");
        if (!m.I(strK, str, false, 2, null) || strK.length() == str.length()) {
            return null;
        }
        char cCharAt = strK.charAt(str.length());
        if ('a' <= cCharAt && cCharAt < '{') {
            return null;
        }
        if (str2 != null) {
            return Name.m(str2 + StringsKt__StringsKt.u0(strK, str));
        }
        if (!z6) {
            return name;
        }
        String strC = CapitalizeDecapitalizeKt.c(StringsKt__StringsKt.u0(strK, str), true);
        if (Name.o(strC)) {
            return Name.m(strC);
        }
        return null;
    }

    static /* synthetic */ Name e(Name name, String str, boolean z6, String str2, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            z6 = true;
        }
        if ((i7 & 8) != 0) {
            str2 = null;
        }
        return d(name, str, z6, str2);
    }

    public static final List f(Name methodName) {
        Intrinsics.j(methodName, "methodName");
        return kotlin.collections.f.p(c(methodName, false), c(methodName, true));
    }
}
