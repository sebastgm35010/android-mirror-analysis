package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.t;
import kotlin.collections.x;
import kotlin.collections.y;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
public final class JvmAnnotationNamesKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final FqName f50227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final FqName f50228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final FqName f50229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final FqName f50230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final FqName f50231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final FqName f50232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final FqName f50233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final List f50234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final FqName f50235i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final FqName f50236j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final List f50237k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final FqName f50238l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final FqName f50239m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final FqName f50240n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final FqName f50241o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Set f50242p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Set f50243q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Set f50244r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Map f50245s;

    static {
        FqName fqName = new FqName("org.jspecify.nullness.Nullable");
        f50227a = fqName;
        f50228b = new FqName("org.jspecify.nullness.NullnessUnspecified");
        FqName fqName2 = new FqName("org.jspecify.nullness.NullMarked");
        f50229c = fqName2;
        FqName fqName3 = new FqName("org.jspecify.annotations.Nullable");
        f50230d = fqName3;
        f50231e = new FqName("org.jspecify.annotations.NullnessUnspecified");
        FqName fqName4 = new FqName("org.jspecify.annotations.NullMarked");
        f50232f = fqName4;
        f50233g = new FqName("org.jspecify.annotations.NonNull");
        List listN = kotlin.collections.f.n(JvmAnnotationNames.f50216m, new FqName("androidx.annotation.Nullable"), new FqName("androidx.annotation.Nullable"), new FqName("android.annotation.Nullable"), new FqName("com.android.annotations.Nullable"), new FqName("org.eclipse.jdt.annotation.Nullable"), new FqName("org.checkerframework.checker.nullness.qual.Nullable"), new FqName("javax.annotation.Nullable"), new FqName("javax.annotation.CheckForNull"), new FqName("edu.umd.cs.findbugs.annotations.CheckForNull"), new FqName("edu.umd.cs.findbugs.annotations.Nullable"), new FqName("edu.umd.cs.findbugs.annotations.PossiblyNull"), new FqName("io.reactivex.annotations.Nullable"), new FqName("io.reactivex.rxjava3.annotations.Nullable"));
        f50234h = listN;
        FqName fqName5 = new FqName("javax.annotation.Nonnull");
        f50235i = fqName5;
        f50236j = new FqName("javax.annotation.CheckForNull");
        List listN2 = kotlin.collections.f.n(JvmAnnotationNames.f50215l, new FqName("edu.umd.cs.findbugs.annotations.NonNull"), new FqName("androidx.annotation.NonNull"), new FqName("androidx.annotation.NonNull"), new FqName("android.annotation.NonNull"), new FqName("com.android.annotations.NonNull"), new FqName("org.eclipse.jdt.annotation.NonNull"), new FqName("org.checkerframework.checker.nullness.qual.NonNull"), new FqName("lombok.NonNull"), new FqName("io.reactivex.annotations.NonNull"), new FqName("io.reactivex.rxjava3.annotations.NonNull"));
        f50237k = listN2;
        FqName fqName6 = new FqName("org.checkerframework.checker.nullness.compatqual.NullableDecl");
        f50238l = fqName6;
        FqName fqName7 = new FqName("org.checkerframework.checker.nullness.compatqual.NonNullDecl");
        f50239m = fqName7;
        FqName fqName8 = new FqName("androidx.annotation.RecentlyNullable");
        f50240n = fqName8;
        FqName fqName9 = new FqName("androidx.annotation.RecentlyNonNull");
        f50241o = fqName9;
        f50242p = y.l(y.l(y.l(y.l(y.l(y.l(y.l(y.l(y.k(y.l(y.k(new LinkedHashSet(), listN), fqName5), listN2), fqName6), fqName7), fqName8), fqName9), fqName), fqName2), fqName3), fqName4);
        f50243q = x.h(JvmAnnotationNames.f50218o, JvmAnnotationNames.f50219p);
        f50244r = x.h(JvmAnnotationNames.f50217n, JvmAnnotationNames.f50220q);
        f50245s = t.l(TuplesKt.a(JvmAnnotationNames.f50207d, StandardNames.FqNames.H), TuplesKt.a(JvmAnnotationNames.f50209f, StandardNames.FqNames.L), TuplesKt.a(JvmAnnotationNames.f50211h, StandardNames.FqNames.f49594y), TuplesKt.a(JvmAnnotationNames.f50212i, StandardNames.FqNames.P));
    }

    public static final FqName a() {
        return f50241o;
    }

    public static final FqName b() {
        return f50240n;
    }

    public static final FqName c() {
        return f50239m;
    }

    public static final FqName d() {
        return f50238l;
    }

    public static final FqName e() {
        return f50236j;
    }

    public static final FqName f() {
        return f50235i;
    }

    public static final FqName g() {
        return f50233g;
    }

    public static final FqName h() {
        return f50230d;
    }

    public static final FqName i() {
        return f50231e;
    }

    public static final FqName j() {
        return f50232f;
    }

    public static final FqName k() {
        return f50227a;
    }

    public static final FqName l() {
        return f50228b;
    }

    public static final FqName m() {
        return f50229c;
    }

    public static final Set n() {
        return f50244r;
    }

    public static final List o() {
        return f50237k;
    }

    public static final List p() {
        return f50234h;
    }

    public static final Set q() {
        return f50243q;
    }
}
