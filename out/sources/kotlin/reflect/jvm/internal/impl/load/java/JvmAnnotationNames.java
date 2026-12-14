package kotlin.reflect.jvm.internal.impl.load.java;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes7.dex */
public final class JvmAnnotationNames {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FqName f50204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f50205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Name f50206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final FqName f50207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final FqName f50208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final FqName f50209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final FqName f50210g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final FqName f50211h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final FqName f50212i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final FqName f50213j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final FqName f50214k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final FqName f50215l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final FqName f50216m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final FqName f50217n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final FqName f50218o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final FqName f50219p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final FqName f50220q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final FqName f50221r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final FqName f50222s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final FqName f50223t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f50224u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final FqName f50225v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final FqName f50226w;

    static {
        FqName fqName = new FqName("kotlin.Metadata");
        f50204a = fqName;
        f50205b = "L" + JvmClassName.c(fqName).f() + ";";
        f50206c = Name.m(EasyDriveProp.VALUE);
        f50207d = new FqName(Target.class.getName());
        f50208e = new FqName(ElementType.class.getName());
        f50209f = new FqName(Retention.class.getName());
        f50210g = new FqName(RetentionPolicy.class.getName());
        f50211h = new FqName(Deprecated.class.getName());
        f50212i = new FqName(Documented.class.getName());
        f50213j = new FqName("java.lang.annotation.Repeatable");
        f50214k = new FqName(Override.class.getName());
        f50215l = new FqName("org.jetbrains.annotations.NotNull");
        f50216m = new FqName("org.jetbrains.annotations.Nullable");
        f50217n = new FqName("org.jetbrains.annotations.Mutable");
        f50218o = new FqName("org.jetbrains.annotations.ReadOnly");
        f50219p = new FqName("kotlin.annotations.jvm.ReadOnly");
        f50220q = new FqName("kotlin.annotations.jvm.Mutable");
        f50221r = new FqName("kotlin.jvm.PurelyImplements");
        f50222s = new FqName("kotlin.jvm.internal");
        FqName fqName2 = new FqName("kotlin.jvm.internal.SerializedIr");
        f50223t = fqName2;
        f50224u = "L" + JvmClassName.c(fqName2).f() + ";";
        f50225v = new FqName("kotlin.jvm.internal.EnhancedNullability");
        f50226w = new FqName("kotlin.jvm.internal.EnhancedMutability");
    }
}
