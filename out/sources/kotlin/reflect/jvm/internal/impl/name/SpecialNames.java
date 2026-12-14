package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nSpecialNames.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialNames.kt\norg/jetbrains/kotlin/name/SpecialNames\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n1#2:118\n*E\n"})
public final class SpecialNames {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SpecialNames f51413a = new SpecialNames();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Name f51414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Name f51415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Name f51416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Name f51417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Name f51418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final FqName f51419g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Name f51420h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Name f51421i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Name f51422j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Name f51423k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Name f51424l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Name f51425m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Name f51426n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Name f51427o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Name f51428p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Name f51429q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Name f51430r;

    static {
        Name nameP = Name.p("<no name provided>");
        Intrinsics.i(nameP, "special(...)");
        f51414b = nameP;
        Name nameP2 = Name.p("<root package>");
        Intrinsics.i(nameP2, "special(...)");
        f51415c = nameP2;
        Name nameM = Name.m("Companion");
        Intrinsics.i(nameM, "identifier(...)");
        f51416d = nameM;
        Name nameM2 = Name.m("no_name_in_PSI_3d19d79d_1ba9_4cd0_b7f5_b46aa3cd5d40");
        Intrinsics.i(nameM2, "identifier(...)");
        f51417e = nameM2;
        Name nameP3 = Name.p("<anonymous>");
        Intrinsics.i(nameP3, "special(...)");
        f51418f = nameP3;
        FqName fqNameK = FqName.k(Name.p("<anonymous>"));
        Intrinsics.i(fqNameK, "topLevel(...)");
        f51419g = fqNameK;
        Name nameP4 = Name.p("<unary>");
        Intrinsics.i(nameP4, "special(...)");
        f51420h = nameP4;
        Name nameP5 = Name.p("<this>");
        Intrinsics.i(nameP5, "special(...)");
        f51421i = nameP5;
        Name nameP6 = Name.p("<init>");
        Intrinsics.i(nameP6, "special(...)");
        f51422j = nameP6;
        Name nameP7 = Name.p("<iterator>");
        Intrinsics.i(nameP7, "special(...)");
        f51423k = nameP7;
        Name nameP8 = Name.p("<destruct>");
        Intrinsics.i(nameP8, "special(...)");
        f51424l = nameP8;
        Name nameP9 = Name.p("<local>");
        Intrinsics.i(nameP9, "special(...)");
        f51425m = nameP9;
        Name nameP10 = Name.p("<unused var>");
        Intrinsics.i(nameP10, "special(...)");
        f51426n = nameP10;
        Name nameP11 = Name.p("<set-?>");
        Intrinsics.i(nameP11, "special(...)");
        f51427o = nameP11;
        Name nameP12 = Name.p("<array>");
        Intrinsics.i(nameP12, "special(...)");
        f51428p = nameP12;
        Name nameP13 = Name.p("<receiver>");
        Intrinsics.i(nameP13, "special(...)");
        f51429q = nameP13;
        Name nameP14 = Name.p("<get-entries>");
        Intrinsics.i(nameP14, "special(...)");
        f51430r = nameP14;
    }

    private SpecialNames() {
    }

    public static final Name b(Name name) {
        return (name == null || name.n()) ? f51417e : name;
    }

    public final boolean a(Name name) {
        Intrinsics.j(name, "name");
        String strF = name.f();
        Intrinsics.i(strF, "asString(...)");
        return strF.length() > 0 && !name.n();
    }
}
