package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nReflectionTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectionTypes.kt\norg/jetbrains/kotlin/builtins/ReflectionTypes\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,225:1\n1557#2:226\n1628#2,3:227\n*S KotlinDebug\n*F\n+ 1 ReflectionTypes.kt\norg/jetbrains/kotlin/builtins/ReflectionTypes\n*L\n94#1:226\n94#1:227,3\n*E\n"})
public final class ReflectionTypes {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NotFoundClasses f49509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f49510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f49511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f49512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f49513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f49514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f49515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f49516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f49517i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a f49518j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f49508l = {Reflection.j(new PropertyReference1Impl(Reflection.b(ReflectionTypes.class), "kClass", "getKClass()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.j(new PropertyReference1Impl(Reflection.b(ReflectionTypes.class), "kProperty", "getKProperty()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.j(new PropertyReference1Impl(Reflection.b(ReflectionTypes.class), "kProperty0", "getKProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.j(new PropertyReference1Impl(Reflection.b(ReflectionTypes.class), "kProperty1", "getKProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.j(new PropertyReference1Impl(Reflection.b(ReflectionTypes.class), "kProperty2", "getKProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.j(new PropertyReference1Impl(Reflection.b(ReflectionTypes.class), "kMutableProperty0", "getKMutableProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.j(new PropertyReference1Impl(Reflection.b(ReflectionTypes.class), "kMutableProperty1", "getKMutableProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.j(new PropertyReference1Impl(Reflection.b(ReflectionTypes.class), "kMutableProperty2", "getKMutableProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;"))};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Companion f49507k = new Companion(null);

    @SourceDebugExtension({"SMAP\nReflectionTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectionTypes.kt\norg/jetbrains/kotlin/builtins/ReflectionTypes$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,225:1\n1755#2,3:226\n*S KotlinDebug\n*F\n+ 1 ReflectionTypes.kt\norg/jetbrains/kotlin/builtins/ReflectionTypes$Companion\n*L\n122#1:226,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KotlinType a(ModuleDescriptor module) {
            Intrinsics.j(module, "module");
            ClassDescriptor classDescriptorB = FindClassInModuleKt.b(module, StandardNames.FqNames.f49591w0);
            if (classDescriptorB == null) {
                return null;
            }
            TypeAttributes typeAttributesJ = TypeAttributes.f52255f0.j();
            List parameters = classDescriptorB.k().getParameters();
            Intrinsics.i(parameters, "getParameters(...)");
            Object objE0 = CollectionsKt___CollectionsKt.E0(parameters);
            Intrinsics.i(objE0, "single(...)");
            return KotlinTypeFactory.h(typeAttributesJ, classDescriptorB, kotlin.collections.e.e(new StarProjectionImpl((TypeParameterDescriptor) objE0)));
        }

        private Companion() {
        }
    }

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f49519a;

        public a(int i7) {
            this.f49519a = i7;
        }

        public final ClassDescriptor a(ReflectionTypes types, KProperty property) {
            Intrinsics.j(types, "types");
            Intrinsics.j(property, "property");
            return types.c(CapitalizeDecapitalizeKt.a(property.getName()), this.f49519a);
        }
    }

    public ReflectionTypes(ModuleDescriptor module, NotFoundClasses notFoundClasses) {
        Intrinsics.j(module, "module");
        Intrinsics.j(notFoundClasses, "notFoundClasses");
        this.f49509a = notFoundClasses;
        this.f49510b = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.PUBLICATION, new e(module));
        this.f49511c = new a(1);
        this.f49512d = new a(1);
        this.f49513e = new a(1);
        this.f49514f = new a(2);
        this.f49515g = new a(3);
        this.f49516h = new a(1);
        this.f49517i = new a(2);
        this.f49518j = new a(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ClassDescriptor c(String str, int i7) {
        Name nameM = Name.m(str);
        Intrinsics.i(nameM, "identifier(...)");
        ClassifierDescriptor classifierDescriptorF = e().f(nameM, NoLookupLocation.FROM_REFLECTION);
        ClassDescriptor classDescriptor = classifierDescriptorF instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorF : null;
        return classDescriptor == null ? this.f49509a.d(new ClassId(StandardNames.f49543x, nameM), kotlin.collections.e.e(Integer.valueOf(i7))) : classDescriptor;
    }

    private final MemberScope e() {
        return (MemberScope) this.f49510b.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MemberScope f(ModuleDescriptor module) {
        Intrinsics.j(module, "$module");
        return module.J(StandardNames.f49543x).o();
    }

    public final ClassDescriptor d() {
        return this.f49511c.a(this, f49508l[0]);
    }
}
