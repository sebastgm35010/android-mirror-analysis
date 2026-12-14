package kotlin.reflect.jvm.internal.impl.builtins;

import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.f;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionTypeKind;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes7.dex */
public final class StandardNames {
    public static final FqName A;
    public static final FqName B;
    public static final FqName C;
    public static final FqName D;
    public static final FqName E;
    public static final FqName F;
    private static final FqName G;
    public static final Set H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final StandardNames f49520a = new StandardNames();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Name f49521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Name f49522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Name f49523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Name f49524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Name f49525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Name f49526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f49527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Name f49528i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Name f49529j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Name f49530k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Name f49531l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Name f49532m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Name f49533n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Name f49534o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Name f49535p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Name f49536q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final FqName f49537r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final FqName f49538s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final FqName f49539t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final FqName f49540u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final FqName f49541v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final FqName f49542w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final FqName f49543x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final List f49544y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Name f49545z;

    @SourceDebugExtension({"SMAP\nStandardNames.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StandardNames.kt\norg/jetbrains/kotlin/builtins/StandardNames$FqNames\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,307:1\n11437#2,3:308\n11437#2,3:311\n*S KotlinDebug\n*F\n+ 1 StandardNames.kt\norg/jetbrains/kotlin/builtins/StandardNames$FqNames\n*L\n203#1:308,3\n207#1:311,3\n*E\n"})
    public static final class FqNames {
        public static final FqName A;
        public static final FqName A0;
        public static final FqName B;
        public static final FqName B0;
        public static final FqName C;
        public static final FqName C0;
        public static final FqName D;
        public static final ClassId D0;
        public static final FqName E;
        public static final ClassId E0;
        public static final ClassId F;
        public static final ClassId F0;
        public static final FqName G;
        public static final ClassId G0;
        public static final FqName H;
        public static final FqName H0;
        public static final ClassId I;
        public static final FqName I0;
        public static final FqName J;
        public static final FqName J0;
        public static final FqName K;
        public static final FqName K0;
        public static final FqName L;
        public static final Set L0;
        public static final ClassId M;
        public static final Set M0;
        public static final FqName N;
        public static final Map N0;
        public static final ClassId O;
        public static final Map O0;
        public static final FqName P;
        public static final FqName Q;
        public static final FqName R;
        public static final FqName S;
        public static final FqName T;
        public static final ClassId U;
        public static final FqName V;
        public static final FqName W;
        public static final FqName X;
        public static final FqName Y;
        public static final FqName Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final FqNames f49546a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public static final FqName f49547a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final FqNameUnsafe f49548b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public static final FqName f49549b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final FqNameUnsafe f49550c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public static final FqName f49551c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final FqNameUnsafe f49552d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public static final FqName f49553d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final FqName f49554e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public static final FqName f49555e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final FqNameUnsafe f49556f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public static final FqName f49557f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final FqNameUnsafe f49558g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public static final FqName f49559g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final FqNameUnsafe f49560h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public static final FqName f49561h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final FqNameUnsafe f49562i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public static final FqName f49563i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final FqNameUnsafe f49564j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public static final FqName f49565j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final FqNameUnsafe f49566k;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public static final FqName f49567k0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final FqNameUnsafe f49568l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public static final FqNameUnsafe f49569l0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final FqNameUnsafe f49570m;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public static final FqNameUnsafe f49571m0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final FqNameUnsafe f49572n;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public static final FqNameUnsafe f49573n0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final FqNameUnsafe f49574o;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public static final FqNameUnsafe f49575o0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final FqNameUnsafe f49576p;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public static final FqNameUnsafe f49577p0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final FqNameUnsafe f49578q;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public static final FqNameUnsafe f49579q0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final FqNameUnsafe f49580r;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        public static final FqNameUnsafe f49581r0;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final FqNameUnsafe f49582s;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        public static final FqNameUnsafe f49583s0;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final FqNameUnsafe f49584t;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        public static final FqNameUnsafe f49585t0;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final FqName f49586u;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        public static final FqNameUnsafe f49587u0;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final FqName f49588v;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        public static final FqNameUnsafe f49589v0;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final FqNameUnsafe f49590w;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public static final ClassId f49591w0;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final FqNameUnsafe f49592x;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        public static final FqNameUnsafe f49593x0;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final FqName f49594y;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        public static final FqNameUnsafe f49595y0;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final FqName f49596z;

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        public static final FqName f49597z0;

        static {
            FqNames fqNames = new FqNames();
            f49546a = fqNames;
            f49548b = fqNames.d("Any");
            f49550c = fqNames.d("Nothing");
            f49552d = fqNames.d("Cloneable");
            f49554e = fqNames.c("Suppress");
            f49556f = fqNames.d("Unit");
            f49558g = fqNames.d("CharSequence");
            f49560h = fqNames.d("String");
            f49562i = fqNames.d("Array");
            f49564j = fqNames.d("Boolean");
            f49566k = fqNames.d("Char");
            f49568l = fqNames.d("Byte");
            f49570m = fqNames.d("Short");
            f49572n = fqNames.d("Int");
            f49574o = fqNames.d("Long");
            f49576p = fqNames.d("Float");
            f49578q = fqNames.d("Double");
            f49580r = fqNames.d("Number");
            f49582s = fqNames.d("Enum");
            f49584t = fqNames.d("Function");
            f49586u = fqNames.c("Throwable");
            f49588v = fqNames.c("Comparable");
            f49590w = fqNames.f("IntRange");
            f49592x = fqNames.f("LongRange");
            f49594y = fqNames.c("Deprecated");
            f49596z = fqNames.c("DeprecatedSinceKotlin");
            A = fqNames.c("DeprecationLevel");
            B = fqNames.c("ReplaceWith");
            C = fqNames.c("ExtensionFunctionType");
            D = fqNames.c("ContextFunctionTypeParams");
            FqName fqNameC = fqNames.c("ParameterName");
            E = fqNameC;
            ClassId.Companion companion = ClassId.f51393d;
            F = companion.c(fqNameC);
            G = fqNames.c("Annotation");
            FqName fqNameA = fqNames.a("Target");
            H = fqNameA;
            I = companion.c(fqNameA);
            J = fqNames.a("AnnotationTarget");
            K = fqNames.a("AnnotationRetention");
            FqName fqNameA2 = fqNames.a("Retention");
            L = fqNameA2;
            M = companion.c(fqNameA2);
            FqName fqNameA3 = fqNames.a("Repeatable");
            N = fqNameA3;
            O = companion.c(fqNameA3);
            P = fqNames.a("MustBeDocumented");
            Q = fqNames.c("UnsafeVariance");
            R = fqNames.c("PublishedApi");
            S = fqNames.e("AccessibleLateinitPropertyLiteral");
            FqName fqName = new FqName("kotlin.internal.PlatformDependent");
            T = fqName;
            U = companion.c(fqName);
            V = fqNames.b("Iterator");
            W = fqNames.b("Iterable");
            X = fqNames.b("Collection");
            Y = fqNames.b("List");
            Z = fqNames.b("ListIterator");
            f49547a0 = fqNames.b("Set");
            FqName fqNameB = fqNames.b("Map");
            f49549b0 = fqNameB;
            FqName fqNameC2 = fqNameB.c(Name.m("Entry"));
            Intrinsics.i(fqNameC2, "child(...)");
            f49551c0 = fqNameC2;
            f49553d0 = fqNames.b("MutableIterator");
            f49555e0 = fqNames.b("MutableIterable");
            f49557f0 = fqNames.b("MutableCollection");
            f49559g0 = fqNames.b("MutableList");
            f49561h0 = fqNames.b("MutableListIterator");
            f49563i0 = fqNames.b("MutableSet");
            FqName fqNameB2 = fqNames.b("MutableMap");
            f49565j0 = fqNameB2;
            FqName fqNameC3 = fqNameB2.c(Name.m("MutableEntry"));
            Intrinsics.i(fqNameC3, "child(...)");
            f49567k0 = fqNameC3;
            f49569l0 = g("KClass");
            f49571m0 = g("KType");
            f49573n0 = g("KCallable");
            f49575o0 = g("KProperty0");
            f49577p0 = g("KProperty1");
            f49579q0 = g("KProperty2");
            f49581r0 = g("KMutableProperty0");
            f49583s0 = g("KMutableProperty1");
            f49585t0 = g("KMutableProperty2");
            FqNameUnsafe fqNameUnsafeG = g("KProperty");
            f49587u0 = fqNameUnsafeG;
            f49589v0 = g("KMutableProperty");
            FqName fqNameL = fqNameUnsafeG.l();
            Intrinsics.i(fqNameL, "toSafe(...)");
            f49591w0 = companion.c(fqNameL);
            f49593x0 = g("KDeclarationContainer");
            f49595y0 = g("findAssociatedObject");
            FqName fqNameC4 = fqNames.c("UByte");
            f49597z0 = fqNameC4;
            FqName fqNameC5 = fqNames.c("UShort");
            A0 = fqNameC5;
            FqName fqNameC6 = fqNames.c("UInt");
            B0 = fqNameC6;
            FqName fqNameC7 = fqNames.c("ULong");
            C0 = fqNameC7;
            D0 = companion.c(fqNameC4);
            E0 = companion.c(fqNameC5);
            F0 = companion.c(fqNameC6);
            G0 = companion.c(fqNameC7);
            H0 = fqNames.c("UByteArray");
            I0 = fqNames.c("UShortArray");
            J0 = fqNames.c("UIntArray");
            K0 = fqNames.c("ULongArray");
            HashSet hashSetF = CollectionsKt.f(PrimitiveType.values().length);
            for (PrimitiveType primitiveType : PrimitiveType.values()) {
                hashSetF.add(primitiveType.o());
            }
            L0 = hashSetF;
            HashSet hashSetF2 = CollectionsKt.f(PrimitiveType.values().length);
            for (PrimitiveType primitiveType2 : PrimitiveType.values()) {
                hashSetF2.add(primitiveType2.l());
            }
            M0 = hashSetF2;
            HashMap mapE = CollectionsKt.e(PrimitiveType.values().length);
            for (PrimitiveType primitiveType3 : PrimitiveType.values()) {
                FqNames fqNames2 = f49546a;
                String strF = primitiveType3.o().f();
                Intrinsics.i(strF, "asString(...)");
                mapE.put(fqNames2.d(strF), primitiveType3);
            }
            N0 = mapE;
            HashMap mapE2 = CollectionsKt.e(PrimitiveType.values().length);
            for (PrimitiveType primitiveType4 : PrimitiveType.values()) {
                FqNames fqNames3 = f49546a;
                String strF2 = primitiveType4.l().f();
                Intrinsics.i(strF2, "asString(...)");
                mapE2.put(fqNames3.d(strF2), primitiveType4);
            }
            O0 = mapE2;
        }

        private FqNames() {
        }

        private final FqName a(String str) {
            FqName fqNameC = StandardNames.B.c(Name.m(str));
            Intrinsics.i(fqNameC, "child(...)");
            return fqNameC;
        }

        private final FqName b(String str) {
            FqName fqNameC = StandardNames.C.c(Name.m(str));
            Intrinsics.i(fqNameC, "child(...)");
            return fqNameC;
        }

        private final FqName c(String str) {
            FqName fqNameC = StandardNames.A.c(Name.m(str));
            Intrinsics.i(fqNameC, "child(...)");
            return fqNameC;
        }

        private final FqNameUnsafe d(String str) {
            FqNameUnsafe fqNameUnsafeJ = c(str).j();
            Intrinsics.i(fqNameUnsafeJ, "toUnsafe(...)");
            return fqNameUnsafeJ;
        }

        private final FqName e(String str) {
            FqName fqNameC = StandardNames.F.c(Name.m(str));
            Intrinsics.i(fqNameC, "child(...)");
            return fqNameC;
        }

        private final FqNameUnsafe f(String str) {
            FqNameUnsafe fqNameUnsafeJ = StandardNames.D.c(Name.m(str)).j();
            Intrinsics.i(fqNameUnsafeJ, "toUnsafe(...)");
            return fqNameUnsafeJ;
        }

        public static final FqNameUnsafe g(String simpleName) {
            Intrinsics.j(simpleName, "simpleName");
            FqNameUnsafe fqNameUnsafeJ = StandardNames.f49543x.c(Name.m(simpleName)).j();
            Intrinsics.i(fqNameUnsafeJ, "toUnsafe(...)");
            return fqNameUnsafeJ;
        }
    }

    static {
        Name nameM = Name.m("field");
        Intrinsics.i(nameM, "identifier(...)");
        f49521b = nameM;
        Name nameM2 = Name.m(EasyDriveProp.VALUE);
        Intrinsics.i(nameM2, "identifier(...)");
        f49522c = nameM2;
        Name nameM3 = Name.m("values");
        Intrinsics.i(nameM3, "identifier(...)");
        f49523d = nameM3;
        Name nameM4 = Name.m("entries");
        Intrinsics.i(nameM4, "identifier(...)");
        f49524e = nameM4;
        Name nameM5 = Name.m("valueOf");
        Intrinsics.i(nameM5, "identifier(...)");
        f49525f = nameM5;
        Name nameM6 = Name.m("copy");
        Intrinsics.i(nameM6, "identifier(...)");
        f49526g = nameM6;
        f49527h = "component";
        Name nameM7 = Name.m("hashCode");
        Intrinsics.i(nameM7, "identifier(...)");
        f49528i = nameM7;
        Name nameM8 = Name.m("toString");
        Intrinsics.i(nameM8, "identifier(...)");
        f49529j = nameM8;
        Name nameM9 = Name.m("equals");
        Intrinsics.i(nameM9, "identifier(...)");
        f49530k = nameM9;
        Name nameM10 = Name.m("code");
        Intrinsics.i(nameM10, "identifier(...)");
        f49531l = nameM10;
        Name nameM11 = Name.m("name");
        Intrinsics.i(nameM11, "identifier(...)");
        f49532m = nameM11;
        Name nameM12 = Name.m("main");
        Intrinsics.i(nameM12, "identifier(...)");
        f49533n = nameM12;
        Name nameM13 = Name.m("nextChar");
        Intrinsics.i(nameM13, "identifier(...)");
        f49534o = nameM13;
        Name nameM14 = Name.m("it");
        Intrinsics.i(nameM14, "identifier(...)");
        f49535p = nameM14;
        Name nameM15 = Name.m("count");
        Intrinsics.i(nameM15, "identifier(...)");
        f49536q = nameM15;
        f49537r = new FqName("<dynamic>");
        FqName fqName = new FqName("kotlin.coroutines");
        f49538s = fqName;
        f49539t = new FqName("kotlin.coroutines.jvm.internal");
        f49540u = new FqName("kotlin.coroutines.intrinsics");
        FqName fqNameC = fqName.c(Name.m("Continuation"));
        Intrinsics.i(fqNameC, "child(...)");
        f49541v = fqNameC;
        f49542w = new FqName("kotlin.Result");
        FqName fqName2 = new FqName("kotlin.reflect");
        f49543x = fqName2;
        f49544y = f.n("KProperty", "KMutableProperty", "KFunction", "KSuspendFunction");
        Name nameM16 = Name.m("kotlin");
        Intrinsics.i(nameM16, "identifier(...)");
        f49545z = nameM16;
        FqName fqNameK = FqName.k(nameM16);
        Intrinsics.i(fqNameK, "topLevel(...)");
        A = fqNameK;
        FqName fqNameC2 = fqNameK.c(Name.m("annotation"));
        Intrinsics.i(fqNameC2, "child(...)");
        B = fqNameC2;
        FqName fqNameC3 = fqNameK.c(Name.m("collections"));
        Intrinsics.i(fqNameC3, "child(...)");
        C = fqNameC3;
        FqName fqNameC4 = fqNameK.c(Name.m("ranges"));
        Intrinsics.i(fqNameC4, "child(...)");
        D = fqNameC4;
        FqName fqNameC5 = fqNameK.c(Name.m("text"));
        Intrinsics.i(fqNameC5, "child(...)");
        E = fqNameC5;
        FqName fqNameC6 = fqNameK.c(Name.m(UMModuleRegister.INNER));
        Intrinsics.i(fqNameC6, "child(...)");
        F = fqNameC6;
        G = new FqName("error.NonExistentClass");
        H = x.h(fqNameK, fqNameC3, fqNameC4, fqNameC2, fqName2, fqNameC6, fqName);
    }

    private StandardNames() {
    }

    public static final ClassId a(int i7) {
        FqName fqName = A;
        Name nameM = Name.m(b(i7));
        Intrinsics.i(nameM, "identifier(...)");
        return new ClassId(fqName, nameM);
    }

    public static final String b(int i7) {
        return "Function" + i7;
    }

    public static final FqName c(PrimitiveType primitiveType) {
        Intrinsics.j(primitiveType, "primitiveType");
        FqName fqNameC = A.c(primitiveType.o());
        Intrinsics.i(fqNameC, "child(...)");
        return fqNameC;
    }

    public static final String d(int i7) {
        return FunctionTypeKind.SuspendFunction.f49632e.a() + i7;
    }

    public static final boolean e(FqNameUnsafe arrayFqName) {
        Intrinsics.j(arrayFqName, "arrayFqName");
        return FqNames.O0.get(arrayFqName) != null;
    }
}
