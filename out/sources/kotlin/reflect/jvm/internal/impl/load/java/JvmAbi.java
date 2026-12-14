package kotlin.reflect.jvm.internal.impl.load.java;

import com.umeng.analytics.pro.bc;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import kotlin.text.m;

/* JADX INFO: loaded from: classes7.dex */
public final class JvmAbi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JvmAbi f50199a = new JvmAbi();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final FqName f50200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ClassId f50201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ClassId f50202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ClassId f50203e;

    static {
        FqName fqName = new FqName("kotlin.jvm.JvmField");
        f50200b = fqName;
        ClassId.Companion companion = ClassId.f51393d;
        f50201c = companion.c(fqName);
        f50202d = companion.c(new FqName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        f50203e = ClassId.Companion.b(companion, "kotlin/jvm/internal/RepeatableContainer", false, 2, null);
    }

    private JvmAbi() {
    }

    public static final String b(String propertyName) {
        Intrinsics.j(propertyName, "propertyName");
        if (f(propertyName)) {
            return propertyName;
        }
        return "get" + CapitalizeDecapitalizeKt.a(propertyName);
    }

    public static final boolean c(String name) {
        Intrinsics.j(name, "name");
        return m.I(name, "get", false, 2, null) || m.I(name, bc.ae, false, 2, null);
    }

    public static final boolean d(String name) {
        Intrinsics.j(name, "name");
        return m.I(name, "set", false, 2, null);
    }

    public static final String e(String propertyName) {
        String strA;
        Intrinsics.j(propertyName, "propertyName");
        StringBuilder sb = new StringBuilder();
        sb.append("set");
        if (f(propertyName)) {
            strA = propertyName.substring(2);
            Intrinsics.i(strA, "substring(...)");
        } else {
            strA = CapitalizeDecapitalizeKt.a(propertyName);
        }
        sb.append(strA);
        return sb.toString();
    }

    public static final boolean f(String name) {
        Intrinsics.j(name, "name");
        if (!m.I(name, bc.ae, false, 2, null) || name.length() == 2) {
            return false;
        }
        char cCharAt = name.charAt(2);
        return Intrinsics.l(97, cCharAt) > 0 || Intrinsics.l(cCharAt, 122) > 0;
    }

    public final ClassId a() {
        return f50203e;
    }
}
