package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMapping;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionTypeKind;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.FqNamesUtilKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.name.StandardClassIds;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nJavaToKotlinClassMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaToKotlinClassMap.kt\norg/jetbrains/kotlin/builtins/jvm/JavaToKotlinClassMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,218:1\n49#1,2:220\n49#1,2:222\n49#1,2:224\n49#1,2:226\n49#1,2:228\n49#1,2:230\n49#1,2:232\n49#1,2:234\n1#2:219\n*S KotlinDebug\n*F\n+ 1 JavaToKotlinClassMap.kt\norg/jetbrains/kotlin/builtins/jvm/JavaToKotlinClassMap\n*L\n54#1:220,2\n55#1:222,2\n56#1:224,2\n57#1:226,2\n58#1:228,2\n59#1:230,2\n60#1:232,2\n61#1:234,2\n*E\n"})
public final class JavaToKotlinClassMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JavaToKotlinClassMap f49643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f49644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f49645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f49646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f49647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ClassId f49648f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final FqName f49649g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ClassId f49650h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ClassId f49651i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ClassId f49652j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final HashMap f49653k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final HashMap f49654l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final HashMap f49655m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final HashMap f49656n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final HashMap f49657o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final HashMap f49658p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final List f49659q;

    public static final class PlatformMutabilityMapping {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ClassId f49660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ClassId f49661b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ClassId f49662c;

        public PlatformMutabilityMapping(ClassId javaClass, ClassId kotlinReadOnly, ClassId kotlinMutable) {
            Intrinsics.j(javaClass, "javaClass");
            Intrinsics.j(kotlinReadOnly, "kotlinReadOnly");
            Intrinsics.j(kotlinMutable, "kotlinMutable");
            this.f49660a = javaClass;
            this.f49661b = kotlinReadOnly;
            this.f49662c = kotlinMutable;
        }

        public final ClassId a() {
            return this.f49660a;
        }

        public final ClassId b() {
            return this.f49661b;
        }

        public final ClassId c() {
            return this.f49662c;
        }

        public final ClassId d() {
            return this.f49660a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PlatformMutabilityMapping)) {
                return false;
            }
            PlatformMutabilityMapping platformMutabilityMapping = (PlatformMutabilityMapping) obj;
            return Intrinsics.e(this.f49660a, platformMutabilityMapping.f49660a) && Intrinsics.e(this.f49661b, platformMutabilityMapping.f49661b) && Intrinsics.e(this.f49662c, platformMutabilityMapping.f49662c);
        }

        public int hashCode() {
            return (((this.f49660a.hashCode() * 31) + this.f49661b.hashCode()) * 31) + this.f49662c.hashCode();
        }

        public String toString() {
            return "PlatformMutabilityMapping(javaClass=" + this.f49660a + ", kotlinReadOnly=" + this.f49661b + ", kotlinMutable=" + this.f49662c + ')';
        }
    }

    static {
        JavaToKotlinClassMap javaToKotlinClassMap = new JavaToKotlinClassMap();
        f49643a = javaToKotlinClassMap;
        StringBuilder sb = new StringBuilder();
        FunctionTypeKind.Function function = FunctionTypeKind.Function.f49629e;
        sb.append(function.b());
        sb.append('.');
        sb.append(function.a());
        f49644b = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        FunctionTypeKind.KFunction kFunction = FunctionTypeKind.KFunction.f49630e;
        sb2.append(kFunction.b());
        sb2.append('.');
        sb2.append(kFunction.a());
        f49645c = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        FunctionTypeKind.SuspendFunction suspendFunction = FunctionTypeKind.SuspendFunction.f49632e;
        sb3.append(suspendFunction.b());
        sb3.append('.');
        sb3.append(suspendFunction.a());
        f49646d = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        FunctionTypeKind.KSuspendFunction kSuspendFunction = FunctionTypeKind.KSuspendFunction.f49631e;
        sb4.append(kSuspendFunction.b());
        sb4.append('.');
        sb4.append(kSuspendFunction.a());
        f49647e = sb4.toString();
        ClassId.Companion companion = ClassId.f51393d;
        ClassId classIdC = companion.c(new FqName("kotlin.jvm.functions.FunctionN"));
        f49648f = classIdC;
        f49649g = classIdC.a();
        StandardClassIds standardClassIds = StandardClassIds.f51431a;
        f49650h = standardClassIds.k();
        f49651i = standardClassIds.j();
        f49652j = javaToKotlinClassMap.g(Class.class);
        f49653k = new HashMap();
        f49654l = new HashMap();
        f49655m = new HashMap();
        f49656n = new HashMap();
        f49657o = new HashMap();
        f49658p = new HashMap();
        ClassId classIdC2 = companion.c(StandardNames.FqNames.W);
        PlatformMutabilityMapping platformMutabilityMapping = new PlatformMutabilityMapping(javaToKotlinClassMap.g(Iterable.class), classIdC2, new ClassId(classIdC2.f(), FqNamesUtilKt.g(StandardNames.FqNames.f49555e0, classIdC2.f()), false));
        ClassId classIdC3 = companion.c(StandardNames.FqNames.V);
        PlatformMutabilityMapping platformMutabilityMapping2 = new PlatformMutabilityMapping(javaToKotlinClassMap.g(Iterator.class), classIdC3, new ClassId(classIdC3.f(), FqNamesUtilKt.g(StandardNames.FqNames.f49553d0, classIdC3.f()), false));
        ClassId classIdC4 = companion.c(StandardNames.FqNames.X);
        PlatformMutabilityMapping platformMutabilityMapping3 = new PlatformMutabilityMapping(javaToKotlinClassMap.g(Collection.class), classIdC4, new ClassId(classIdC4.f(), FqNamesUtilKt.g(StandardNames.FqNames.f49557f0, classIdC4.f()), false));
        ClassId classIdC5 = companion.c(StandardNames.FqNames.Y);
        PlatformMutabilityMapping platformMutabilityMapping4 = new PlatformMutabilityMapping(javaToKotlinClassMap.g(List.class), classIdC5, new ClassId(classIdC5.f(), FqNamesUtilKt.g(StandardNames.FqNames.f49559g0, classIdC5.f()), false));
        ClassId classIdC6 = companion.c(StandardNames.FqNames.f49547a0);
        PlatformMutabilityMapping platformMutabilityMapping5 = new PlatformMutabilityMapping(javaToKotlinClassMap.g(Set.class), classIdC6, new ClassId(classIdC6.f(), FqNamesUtilKt.g(StandardNames.FqNames.f49563i0, classIdC6.f()), false));
        ClassId classIdC7 = companion.c(StandardNames.FqNames.Z);
        PlatformMutabilityMapping platformMutabilityMapping6 = new PlatformMutabilityMapping(javaToKotlinClassMap.g(ListIterator.class), classIdC7, new ClassId(classIdC7.f(), FqNamesUtilKt.g(StandardNames.FqNames.f49561h0, classIdC7.f()), false));
        FqName fqName = StandardNames.FqNames.f49549b0;
        ClassId classIdC8 = companion.c(fqName);
        PlatformMutabilityMapping platformMutabilityMapping7 = new PlatformMutabilityMapping(javaToKotlinClassMap.g(Map.class), classIdC8, new ClassId(classIdC8.f(), FqNamesUtilKt.g(StandardNames.FqNames.f49565j0, classIdC8.f()), false));
        ClassId classIdC9 = companion.c(fqName);
        Name nameG = StandardNames.FqNames.f49551c0.g();
        Intrinsics.i(nameG, "shortName(...)");
        ClassId classIdD = classIdC9.d(nameG);
        List listN = kotlin.collections.f.n(platformMutabilityMapping, platformMutabilityMapping2, platformMutabilityMapping3, platformMutabilityMapping4, platformMutabilityMapping5, platformMutabilityMapping6, platformMutabilityMapping7, new PlatformMutabilityMapping(javaToKotlinClassMap.g(Map.Entry.class), classIdD, new ClassId(classIdD.f(), FqNamesUtilKt.g(StandardNames.FqNames.f49567k0, classIdD.f()), false)));
        f49659q = listN;
        javaToKotlinClassMap.f(Object.class, StandardNames.FqNames.f49548b);
        javaToKotlinClassMap.f(String.class, StandardNames.FqNames.f49560h);
        javaToKotlinClassMap.f(CharSequence.class, StandardNames.FqNames.f49558g);
        javaToKotlinClassMap.e(Throwable.class, StandardNames.FqNames.f49586u);
        javaToKotlinClassMap.f(Cloneable.class, StandardNames.FqNames.f49552d);
        javaToKotlinClassMap.f(Number.class, StandardNames.FqNames.f49580r);
        javaToKotlinClassMap.e(Comparable.class, StandardNames.FqNames.f49588v);
        javaToKotlinClassMap.f(Enum.class, StandardNames.FqNames.f49582s);
        javaToKotlinClassMap.e(Annotation.class, StandardNames.FqNames.G);
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            f49643a.d((PlatformMutabilityMapping) it.next());
        }
        for (JvmPrimitiveType jvmPrimitiveType : JvmPrimitiveType.values()) {
            JavaToKotlinClassMap javaToKotlinClassMap2 = f49643a;
            ClassId.Companion companion2 = ClassId.f51393d;
            FqName fqNameL = jvmPrimitiveType.l();
            Intrinsics.i(fqNameL, "getWrapperFqName(...)");
            ClassId classIdC10 = companion2.c(fqNameL);
            PrimitiveType primitiveTypeK = jvmPrimitiveType.k();
            Intrinsics.i(primitiveTypeK, "getPrimitiveType(...)");
            javaToKotlinClassMap2.a(classIdC10, companion2.c(StandardNames.c(primitiveTypeK)));
        }
        for (ClassId classId : CompanionObjectMapping.f49488a.a()) {
            f49643a.a(ClassId.f51393d.c(new FqName("kotlin.jvm.internal." + classId.h().f() + "CompanionObject")), classId.d(SpecialNames.f51416d));
        }
        for (int i7 = 0; i7 < 23; i7++) {
            JavaToKotlinClassMap javaToKotlinClassMap3 = f49643a;
            javaToKotlinClassMap3.a(ClassId.f51393d.c(new FqName("kotlin.jvm.functions.Function" + i7)), StandardNames.a(i7));
            javaToKotlinClassMap3.c(new FqName(f49645c + i7), f49650h);
        }
        for (int i8 = 0; i8 < 22; i8++) {
            FunctionTypeKind.KSuspendFunction kSuspendFunction2 = FunctionTypeKind.KSuspendFunction.f49631e;
            f49643a.c(new FqName((kSuspendFunction2.b() + '.' + kSuspendFunction2.a()) + i8), f49650h);
        }
        JavaToKotlinClassMap javaToKotlinClassMap4 = f49643a;
        FqName fqNameL2 = StandardNames.FqNames.f49550c.l();
        Intrinsics.i(fqNameL2, "toSafe(...)");
        javaToKotlinClassMap4.c(fqNameL2, javaToKotlinClassMap4.g(Void.class));
    }

    private JavaToKotlinClassMap() {
    }

    private final void a(ClassId classId, ClassId classId2) {
        b(classId, classId2);
        c(classId2.a(), classId);
    }

    private final void b(ClassId classId, ClassId classId2) {
        f49653k.put(classId.a().j(), classId2);
    }

    private final void c(FqName fqName, ClassId classId) {
        f49654l.put(fqName.j(), classId);
    }

    private final void d(PlatformMutabilityMapping platformMutabilityMapping) {
        ClassId classIdA = platformMutabilityMapping.a();
        ClassId classIdB = platformMutabilityMapping.b();
        ClassId classIdC = platformMutabilityMapping.c();
        a(classIdA, classIdB);
        c(classIdC.a(), classIdA);
        f49657o.put(classIdC, classIdB);
        f49658p.put(classIdB, classIdC);
        FqName fqNameA = classIdB.a();
        FqName fqNameA2 = classIdC.a();
        f49655m.put(classIdC.a().j(), fqNameA);
        f49656n.put(fqNameA.j(), fqNameA2);
    }

    private final void e(Class cls, FqName fqName) {
        a(g(cls), ClassId.f51393d.c(fqName));
    }

    private final void f(Class cls, FqNameUnsafe fqNameUnsafe) {
        FqName fqNameL = fqNameUnsafe.l();
        Intrinsics.i(fqNameL, "toSafe(...)");
        e(cls, fqNameL);
    }

    private final ClassId g(Class cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            return ClassId.f51393d.c(new FqName(cls.getCanonicalName()));
        }
        ClassId classIdG = g(declaringClass);
        Name nameM = Name.m(cls.getSimpleName());
        Intrinsics.i(nameM, "identifier(...)");
        return classIdG.d(nameM);
    }

    private final boolean j(FqNameUnsafe fqNameUnsafe, String str) {
        Integer numK;
        String strB = fqNameUnsafe.b();
        Intrinsics.i(strB, "asString(...)");
        if (!kotlin.text.m.I(strB, str, false, 2, null)) {
            return false;
        }
        String strSubstring = strB.substring(str.length());
        Intrinsics.i(strSubstring, "substring(...)");
        return (StringsKt__StringsKt.I0(strSubstring, '0', false, 2, null) || (numK = kotlin.text.l.k(strSubstring)) == null || numK.intValue() < 23) ? false : true;
    }

    public final FqName h() {
        return f49649g;
    }

    public final List i() {
        return f49659q;
    }

    public final boolean k(FqNameUnsafe fqNameUnsafe) {
        return f49655m.containsKey(fqNameUnsafe);
    }

    public final boolean l(FqNameUnsafe fqNameUnsafe) {
        return f49656n.containsKey(fqNameUnsafe);
    }

    public final ClassId m(FqName fqName) {
        Intrinsics.j(fqName, "fqName");
        return (ClassId) f49653k.get(fqName.j());
    }

    public final ClassId n(FqNameUnsafe kotlinFqName) {
        Intrinsics.j(kotlinFqName, "kotlinFqName");
        if (j(kotlinFqName, f49644b)) {
            return f49648f;
        }
        if (j(kotlinFqName, f49646d)) {
            return f49648f;
        }
        if (j(kotlinFqName, f49645c)) {
            return f49650h;
        }
        return j(kotlinFqName, f49647e) ? f49650h : (ClassId) f49654l.get(kotlinFqName);
    }

    public final FqName o(FqNameUnsafe fqNameUnsafe) {
        return (FqName) f49655m.get(fqNameUnsafe);
    }

    public final FqName p(FqNameUnsafe fqNameUnsafe) {
        return (FqName) f49656n.get(fqNameUnsafe);
    }
}
