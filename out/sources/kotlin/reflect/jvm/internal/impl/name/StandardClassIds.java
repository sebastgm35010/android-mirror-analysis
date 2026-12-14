package kotlin.reflect.jvm.internal.impl.name;

import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.g;
import kotlin.collections.s;
import kotlin.collections.x;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.d;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nStandardClassIds.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StandardClassIds.kt\norg/jetbrains/kotlin/name/StandardClassIds\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,279:1\n1279#2,2:280\n1293#2,4:282\n1279#2,2:286\n1293#2,4:288\n*S KotlinDebug\n*F\n+ 1 StandardClassIds.kt\norg/jetbrains/kotlin/name/StandardClassIds\n*L\n94#1:280,2\n94#1:282,4\n98#1:286,2\n98#1:288,4\n*E\n"})
public final class StandardClassIds {
    private static final ClassId A;
    private static final ClassId A0;
    private static final ClassId B;
    private static final ClassId B0;
    private static final ClassId C;
    private static final ClassId C0;
    private static final ClassId D;
    private static final ClassId D0;
    private static final ClassId E;
    private static final ClassId E0;
    private static final ClassId F;
    private static final ClassId F0;
    private static final ClassId G;
    private static final ClassId G0;
    private static final ClassId H;
    private static final ClassId H0;
    private static final ClassId I;
    private static final ClassId I0;
    private static final ClassId J;
    private static final ClassId J0;
    private static final ClassId K;
    private static final Set K0;
    private static final ClassId L;
    private static final ClassId M;
    private static final ClassId N;
    private static final ClassId O;
    private static final ClassId P;
    private static final ClassId Q;
    private static final ClassId R;
    private static final ClassId S;
    private static final ClassId T;
    private static final ClassId U;
    private static final ClassId V;
    private static final ClassId W;
    private static final ClassId X;
    private static final ClassId Y;
    private static final ClassId Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final StandardClassIds f51431a = new StandardClassIds();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final ClassId f51432a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final FqName f51433b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final ClassId f51434b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final FqName f51435c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final ClassId f51436c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final FqName f51437d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final Set f51438d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final FqName f51439e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final Map f51440e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final FqName f51441f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final Map f51442f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final FqName f51443g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final Set f51444g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final FqName f51445h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final Map f51446h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final FqName f51447i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final Map f51448i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final FqName f51449j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final Set f51450j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final FqName f51451k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final ClassId f51452k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final FqName f51453l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final ClassId f51454l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final FqName f51455m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final ClassId f51456m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final FqName f51457n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final ClassId f51458n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final FqName f51459o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final ClassId f51460o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final FqName f51461p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final ClassId f51462p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Set f51463q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final ClassId f51464q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Set f51465r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final ClassId f51466r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final ClassId f51467s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final ClassId f51468s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final ClassId f51469t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final ClassId f51470t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final ClassId f51471u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final ClassId f51472u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final ClassId f51473v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final ClassId f51474v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final ClassId f51475w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private static final ClassId f51476w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final ClassId f51477x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private static final ClassId f51478x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final ClassId f51479y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private static final ClassId f51480y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final ClassId f51481z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static final ClassId f51482z0;

    static {
        FqName fqName = new FqName("kotlin");
        f51433b = fqName;
        FqName fqNameC = fqName.c(Name.m("reflect"));
        Intrinsics.i(fqNameC, "child(...)");
        f51435c = fqNameC;
        FqName fqNameC2 = fqName.c(Name.m("collections"));
        Intrinsics.i(fqNameC2, "child(...)");
        f51437d = fqNameC2;
        FqName fqNameC3 = fqName.c(Name.m("ranges"));
        Intrinsics.i(fqNameC3, "child(...)");
        f51439e = fqNameC3;
        FqName fqNameC4 = fqName.c(Name.m("jvm"));
        Intrinsics.i(fqNameC4, "child(...)");
        f51441f = fqNameC4;
        FqName fqNameC5 = fqNameC4.c(Name.m(UMModuleRegister.INNER));
        Intrinsics.i(fqNameC5, "child(...)");
        f51443g = fqNameC5;
        FqName fqNameC6 = fqNameC4.c(Name.m("functions"));
        Intrinsics.i(fqNameC6, "child(...)");
        f51445h = fqNameC6;
        FqName fqNameC7 = fqName.c(Name.m("annotation"));
        Intrinsics.i(fqNameC7, "child(...)");
        f51447i = fqNameC7;
        FqName fqNameC8 = fqName.c(Name.m(UMModuleRegister.INNER));
        Intrinsics.i(fqNameC8, "child(...)");
        f51449j = fqNameC8;
        FqName fqNameC9 = fqNameC8.c(Name.m("ir"));
        Intrinsics.i(fqNameC9, "child(...)");
        f51451k = fqNameC9;
        FqName fqNameC10 = fqName.c(Name.m("coroutines"));
        Intrinsics.i(fqNameC10, "child(...)");
        f51453l = fqNameC10;
        FqName fqNameC11 = fqName.c(Name.m("enums"));
        Intrinsics.i(fqNameC11, "child(...)");
        f51455m = fqNameC11;
        FqName fqNameC12 = fqName.c(Name.m("contracts"));
        Intrinsics.i(fqNameC12, "child(...)");
        f51457n = fqNameC12;
        FqName fqNameC13 = fqName.c(Name.m("concurrent"));
        Intrinsics.i(fqNameC13, "child(...)");
        f51459o = fqNameC13;
        FqName fqNameC14 = fqName.c(Name.m("test"));
        Intrinsics.i(fqNameC14, "child(...)");
        f51461p = fqNameC14;
        f51463q = x.h(fqName, fqNameC2, fqNameC3, fqNameC7);
        f51465r = x.h(fqName, fqNameC2, fqNameC3, fqNameC7, fqNameC, fqNameC8, fqNameC10);
        f51467s = StandardClassIdsKt.l("Nothing");
        f51469t = StandardClassIdsKt.l("Unit");
        f51471u = StandardClassIdsKt.l("Any");
        f51473v = StandardClassIdsKt.l("Enum");
        f51475w = StandardClassIdsKt.l("Annotation");
        f51477x = StandardClassIdsKt.l("Array");
        ClassId classIdL = StandardClassIdsKt.l("Boolean");
        f51479y = classIdL;
        ClassId classIdL2 = StandardClassIdsKt.l("Char");
        f51481z = classIdL2;
        ClassId classIdL3 = StandardClassIdsKt.l("Byte");
        A = classIdL3;
        ClassId classIdL4 = StandardClassIdsKt.l("Short");
        B = classIdL4;
        ClassId classIdL5 = StandardClassIdsKt.l("Int");
        C = classIdL5;
        ClassId classIdL6 = StandardClassIdsKt.l("Long");
        D = classIdL6;
        ClassId classIdL7 = StandardClassIdsKt.l("Float");
        E = classIdL7;
        ClassId classIdL8 = StandardClassIdsKt.l("Double");
        F = classIdL8;
        G = StandardClassIdsKt.t(classIdL3);
        H = StandardClassIdsKt.t(classIdL4);
        I = StandardClassIdsKt.t(classIdL5);
        J = StandardClassIdsKt.t(classIdL6);
        K = StandardClassIdsKt.l("CharSequence");
        L = StandardClassIdsKt.l("String");
        M = StandardClassIdsKt.l("Throwable");
        N = StandardClassIdsKt.l("Cloneable");
        O = StandardClassIdsKt.s("KProperty");
        P = StandardClassIdsKt.s("KMutableProperty");
        Q = StandardClassIdsKt.s("KProperty0");
        R = StandardClassIdsKt.s("KMutableProperty0");
        S = StandardClassIdsKt.s("KProperty1");
        T = StandardClassIdsKt.s("KMutableProperty1");
        U = StandardClassIdsKt.s("KProperty2");
        V = StandardClassIdsKt.s("KMutableProperty2");
        W = StandardClassIdsKt.s("KFunction");
        X = StandardClassIdsKt.s("KClass");
        Y = StandardClassIdsKt.s("KCallable");
        Z = StandardClassIdsKt.s("KType");
        f51432a0 = StandardClassIdsKt.l("Comparable");
        f51434b0 = StandardClassIdsKt.l("Number");
        f51436c0 = StandardClassIdsKt.l("Function");
        Set setH = x.h(classIdL, classIdL2, classIdL3, classIdL4, classIdL5, classIdL6, classIdL7, classIdL8);
        f51438d0 = setH;
        LinkedHashMap linkedHashMap = new LinkedHashMap(d.f(s.e(g.v(setH, 10)), 16));
        for (Object obj : setH) {
            linkedHashMap.put(obj, StandardClassIdsKt.q(((ClassId) obj).h()));
        }
        f51440e0 = linkedHashMap;
        f51442f0 = StandardClassIdsKt.p(linkedHashMap);
        Set setH2 = x.h(G, H, I, J);
        f51444g0 = setH2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(d.f(s.e(g.v(setH2, 10)), 16));
        for (Object obj2 : setH2) {
            linkedHashMap2.put(obj2, StandardClassIdsKt.q(((ClassId) obj2).h()));
        }
        f51446h0 = linkedHashMap2;
        f51448i0 = StandardClassIdsKt.p(linkedHashMap2);
        Set set = f51438d0;
        Set set2 = f51444g0;
        Set setK = y.k(set, set2);
        ClassId classId = L;
        f51450j0 = y.l(setK, classId);
        f51452k0 = StandardClassIdsKt.n("Continuation");
        f51454l0 = StandardClassIdsKt.m("Iterator");
        f51456m0 = StandardClassIdsKt.m("Iterable");
        f51458n0 = StandardClassIdsKt.m("Collection");
        f51460o0 = StandardClassIdsKt.m("List");
        f51462p0 = StandardClassIdsKt.m("ListIterator");
        f51464q0 = StandardClassIdsKt.m("Set");
        ClassId classIdM = StandardClassIdsKt.m("Map");
        f51466r0 = classIdM;
        f51468s0 = StandardClassIdsKt.m("MutableIterator");
        f51470t0 = StandardClassIdsKt.m("CharIterator");
        f51472u0 = StandardClassIdsKt.m("MutableIterable");
        f51474v0 = StandardClassIdsKt.m("MutableCollection");
        f51476w0 = StandardClassIdsKt.m("MutableList");
        f51478x0 = StandardClassIdsKt.m("MutableListIterator");
        f51480y0 = StandardClassIdsKt.m("MutableSet");
        ClassId classIdM2 = StandardClassIdsKt.m("MutableMap");
        f51482z0 = classIdM2;
        Name nameM = Name.m("Entry");
        Intrinsics.i(nameM, "identifier(...)");
        A0 = classIdM.d(nameM);
        Name nameM2 = Name.m("MutableEntry");
        Intrinsics.i(nameM2, "identifier(...)");
        B0 = classIdM2.d(nameM2);
        C0 = StandardClassIdsKt.l("Result");
        D0 = StandardClassIdsKt.r("IntRange");
        E0 = StandardClassIdsKt.r("LongRange");
        F0 = StandardClassIdsKt.r("CharRange");
        G0 = StandardClassIdsKt.k("AnnotationRetention");
        H0 = StandardClassIdsKt.k("AnnotationTarget");
        I0 = StandardClassIdsKt.l("DeprecationLevel");
        J0 = StandardClassIdsKt.o("EnumEntries");
        K0 = y.l(y.l(y.l(y.l(y.k(set, set2), classId), f51469t), f51471u), f51473v);
    }

    private StandardClassIds() {
    }

    public final ClassId a() {
        return f51477x;
    }

    public final FqName b() {
        return f51447i;
    }

    public final FqName c() {
        return f51437d;
    }

    public final FqName d() {
        return f51453l;
    }

    public final FqName e() {
        return f51455m;
    }

    public final FqName f() {
        return f51433b;
    }

    public final FqName g() {
        return f51439e;
    }

    public final FqName h() {
        return f51435c;
    }

    public final ClassId i() {
        return J0;
    }

    public final ClassId j() {
        return X;
    }

    public final ClassId k() {
        return W;
    }

    public final ClassId l() {
        return f51476w0;
    }

    public final ClassId m() {
        return f51482z0;
    }

    public final ClassId n() {
        return f51480y0;
    }
}
