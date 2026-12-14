package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptorKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nKotlinTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinTypeFactory.kt\norg/jetbrains/kotlin/types/KotlinTypeFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,276:1\n1#2:277\n*E\n"})
public final class KotlinTypeFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final KotlinTypeFactory f52229a = new KotlinTypeFactory();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Function1 f52230b = a.f52231b;

    static final class a implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f52231b = new a();

        a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.j(kotlinTypeRefiner, "<unused var>");
            return null;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SimpleType f52232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TypeConstructor f52233b;

        public b(SimpleType simpleType, TypeConstructor typeConstructor) {
            this.f52232a = simpleType;
            this.f52233b = typeConstructor;
        }

        public final SimpleType a() {
            return this.f52232a;
        }

        public final TypeConstructor b() {
            return this.f52233b;
        }
    }

    private KotlinTypeFactory() {
    }

    public static final SimpleType c(TypeAliasDescriptor typeAliasDescriptor, List arguments) {
        Intrinsics.j(typeAliasDescriptor, "<this>");
        Intrinsics.j(arguments, "arguments");
        return new TypeAliasExpander(TypeAliasExpansionReportStrategy.DO_NOTHING.f52254a, false).i(TypeAliasExpansion.f52249e.a(null, typeAliasDescriptor, arguments), TypeAttributes.f52255f0.j());
    }

    private final MemberScope d(TypeConstructor typeConstructor, List list, KotlinTypeRefiner kotlinTypeRefiner) {
        ClassifierDescriptor classifierDescriptorC = typeConstructor.c();
        if (classifierDescriptorC instanceof TypeParameterDescriptor) {
            return ((TypeParameterDescriptor) classifierDescriptorC).p().o();
        }
        if (classifierDescriptorC instanceof ClassDescriptor) {
            if (kotlinTypeRefiner == null) {
                kotlinTypeRefiner = DescriptorUtilsKt.r(DescriptorUtilsKt.s(classifierDescriptorC));
            }
            return list.isEmpty() ? ModuleAwareClassDescriptorKt.b((ClassDescriptor) classifierDescriptorC, kotlinTypeRefiner) : ModuleAwareClassDescriptorKt.a((ClassDescriptor) classifierDescriptorC, TypeConstructorSubstitution.f52271c.b(typeConstructor, list), kotlinTypeRefiner);
        }
        if (classifierDescriptorC instanceof TypeAliasDescriptor) {
            return ErrorUtils.a(ErrorScopeKind.SCOPE_FOR_ABBREVIATION_TYPE, true, ((TypeAliasDescriptor) classifierDescriptorC).getName().toString());
        }
        if (typeConstructor instanceof IntersectionTypeConstructor) {
            return ((IntersectionTypeConstructor) typeConstructor).i();
        }
        throw new IllegalStateException("Unsupported classifier: " + classifierDescriptorC + " for constructor: " + typeConstructor);
    }

    public static final UnwrappedType e(SimpleType lowerBound, SimpleType upperBound) {
        Intrinsics.j(lowerBound, "lowerBound");
        Intrinsics.j(upperBound, "upperBound");
        return Intrinsics.e(lowerBound, upperBound) ? lowerBound : new FlexibleTypeImpl(lowerBound, upperBound);
    }

    public static final SimpleType f(TypeAttributes attributes, IntegerLiteralTypeConstructor constructor, boolean z6) {
        Intrinsics.j(attributes, "attributes");
        Intrinsics.j(constructor, "constructor");
        return m(attributes, constructor, kotlin.collections.f.k(), z6, ErrorUtils.a(ErrorScopeKind.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"));
    }

    private final b g(TypeConstructor typeConstructor, KotlinTypeRefiner kotlinTypeRefiner, List list) {
        ClassifierDescriptor classifierDescriptorF;
        ClassifierDescriptor classifierDescriptorC = typeConstructor.c();
        if (classifierDescriptorC == null || (classifierDescriptorF = kotlinTypeRefiner.f(classifierDescriptorC)) == null) {
            return null;
        }
        if (classifierDescriptorF instanceof TypeAliasDescriptor) {
            return new b(c((TypeAliasDescriptor) classifierDescriptorF, list), null);
        }
        TypeConstructor typeConstructorA = classifierDescriptorF.k().a(kotlinTypeRefiner);
        Intrinsics.i(typeConstructorA, "refine(...)");
        return new b(null, typeConstructorA);
    }

    public static final SimpleType h(TypeAttributes attributes, ClassDescriptor descriptor, List arguments) {
        Intrinsics.j(attributes, "attributes");
        Intrinsics.j(descriptor, "descriptor");
        Intrinsics.j(arguments, "arguments");
        TypeConstructor typeConstructorK = descriptor.k();
        Intrinsics.i(typeConstructorK, "getTypeConstructor(...)");
        return k(attributes, typeConstructorK, arguments, false, null, 16, null);
    }

    public static final SimpleType i(TypeAttributes attributes, TypeConstructor constructor, List arguments, boolean z6) {
        Intrinsics.j(attributes, "attributes");
        Intrinsics.j(constructor, "constructor");
        Intrinsics.j(arguments, "arguments");
        return k(attributes, constructor, arguments, z6, null, 16, null);
    }

    public static final SimpleType j(TypeAttributes attributes, TypeConstructor constructor, List arguments, boolean z6, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(attributes, "attributes");
        Intrinsics.j(constructor, "constructor");
        Intrinsics.j(arguments, "arguments");
        if (!attributes.isEmpty() || !arguments.isEmpty() || z6 || constructor.c() == null) {
            return n(attributes, constructor, arguments, z6, f52229a.d(constructor, arguments, kotlinTypeRefiner), new n(constructor, arguments, attributes, z6));
        }
        ClassifierDescriptor classifierDescriptorC = constructor.c();
        Intrinsics.g(classifierDescriptorC);
        SimpleType simpleTypeP = classifierDescriptorC.p();
        Intrinsics.i(simpleTypeP, "getDefaultType(...)");
        return simpleTypeP;
    }

    public static /* synthetic */ SimpleType k(TypeAttributes typeAttributes, TypeConstructor typeConstructor, List list, boolean z6, KotlinTypeRefiner kotlinTypeRefiner, int i7, Object obj) {
        if ((i7 & 16) != 0) {
            kotlinTypeRefiner = null;
        }
        return j(typeAttributes, typeConstructor, list, z6, kotlinTypeRefiner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SimpleType l(TypeConstructor constructor, List arguments, TypeAttributes attributes, boolean z6, KotlinTypeRefiner refiner) {
        Intrinsics.j(constructor, "$constructor");
        Intrinsics.j(arguments, "$arguments");
        Intrinsics.j(attributes, "$attributes");
        Intrinsics.j(refiner, "refiner");
        b bVarG = f52229a.g(constructor, refiner, arguments);
        if (bVarG == null) {
            return null;
        }
        SimpleType simpleTypeA = bVarG.a();
        if (simpleTypeA != null) {
            return simpleTypeA;
        }
        TypeConstructor typeConstructorB = bVarG.b();
        Intrinsics.g(typeConstructorB);
        return j(attributes, typeConstructorB, arguments, z6, refiner);
    }

    public static final SimpleType m(TypeAttributes attributes, TypeConstructor constructor, List arguments, boolean z6, MemberScope memberScope) {
        Intrinsics.j(attributes, "attributes");
        Intrinsics.j(constructor, "constructor");
        Intrinsics.j(arguments, "arguments");
        Intrinsics.j(memberScope, "memberScope");
        s sVar = new s(constructor, arguments, z6, memberScope, new o(constructor, arguments, attributes, z6, memberScope));
        return attributes.isEmpty() ? sVar : new t(sVar, attributes);
    }

    public static final SimpleType n(TypeAttributes attributes, TypeConstructor constructor, List arguments, boolean z6, MemberScope memberScope, Function1 refinedTypeFactory) {
        Intrinsics.j(attributes, "attributes");
        Intrinsics.j(constructor, "constructor");
        Intrinsics.j(arguments, "arguments");
        Intrinsics.j(memberScope, "memberScope");
        Intrinsics.j(refinedTypeFactory, "refinedTypeFactory");
        s sVar = new s(constructor, arguments, z6, memberScope, refinedTypeFactory);
        return attributes.isEmpty() ? sVar : new t(sVar, attributes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SimpleType o(TypeConstructor constructor, List arguments, TypeAttributes attributes, boolean z6, MemberScope memberScope, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(constructor, "$constructor");
        Intrinsics.j(arguments, "$arguments");
        Intrinsics.j(attributes, "$attributes");
        Intrinsics.j(memberScope, "$memberScope");
        Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
        b bVarG = f52229a.g(constructor, kotlinTypeRefiner, arguments);
        if (bVarG == null) {
            return null;
        }
        SimpleType simpleTypeA = bVarG.a();
        if (simpleTypeA != null) {
            return simpleTypeA;
        }
        TypeConstructor typeConstructorB = bVarG.b();
        Intrinsics.g(typeConstructorB);
        return m(attributes, typeConstructorB, arguments, z6, memberScope);
    }
}
