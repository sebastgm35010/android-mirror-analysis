package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.e;
import kotlin.collections.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.ErasureProjectionComputer;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nRawSubstitution.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RawSubstitution.kt\norg/jetbrains/kotlin/load/java/lazy/types/RawSubstitution\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,95:1\n1557#2:96\n1628#2,3:97\n*S KotlinDebug\n*F\n+ 1 RawSubstitution.kt\norg/jetbrains/kotlin/load/java/lazy/types/RawSubstitution\n*L\n73#1:96\n73#1:97,3\n*E\n"})
public final class RawSubstitution extends TypeSubstitution {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f50527e = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final JavaTypeAttributes f50528f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final JavaTypeAttributes f50529g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RawProjectionComputer f50530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TypeParameterUpperBoundEraser f50531d;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        TypeUsage typeUsage = TypeUsage.COMMON;
        f50528f = JavaTypeAttributesKt.b(typeUsage, false, true, null, 5, null).l(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND);
        f50529g = JavaTypeAttributesKt.b(typeUsage, false, true, null, 5, null).l(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RawSubstitution() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final Pair j(SimpleType simpleType, ClassDescriptor classDescriptor, JavaTypeAttributes javaTypeAttributes) {
        if (simpleType.H0().getParameters().isEmpty()) {
            return TuplesKt.a(simpleType, Boolean.FALSE);
        }
        if (KotlinBuiltIns.c0(simpleType)) {
            TypeProjection typeProjection = (TypeProjection) simpleType.F0().get(0);
            Variance varianceC = typeProjection.c();
            KotlinType type = typeProjection.getType();
            Intrinsics.i(type, "getType(...)");
            return TuplesKt.a(KotlinTypeFactory.k(simpleType.G0(), simpleType.H0(), e.e(new TypeProjectionImpl(varianceC, l(type, javaTypeAttributes))), simpleType.I0(), null, 16, null), Boolean.FALSE);
        }
        if (KotlinTypeKt.a(simpleType)) {
            return TuplesKt.a(ErrorUtils.d(ErrorTypeKind.ERROR_RAW_TYPE, simpleType.H0().toString()), Boolean.FALSE);
        }
        MemberScope memberScopeT0 = classDescriptor.t0(this);
        Intrinsics.i(memberScopeT0, "getMemberScope(...)");
        TypeAttributes typeAttributesG0 = simpleType.G0();
        TypeConstructor typeConstructorK = classDescriptor.k();
        Intrinsics.i(typeConstructorK, "getTypeConstructor(...)");
        List parameters = classDescriptor.k().getParameters();
        Intrinsics.i(parameters, "getParameters(...)");
        List<TypeParameterDescriptor> list = parameters;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        for (TypeParameterDescriptor typeParameterDescriptor : list) {
            RawProjectionComputer rawProjectionComputer = this.f50530c;
            Intrinsics.g(typeParameterDescriptor);
            arrayList.add(ErasureProjectionComputer.b(rawProjectionComputer, typeParameterDescriptor, javaTypeAttributes, this.f50531d, null, 8, null));
        }
        return TuplesKt.a(KotlinTypeFactory.n(typeAttributesG0, typeConstructorK, arrayList, simpleType.I0(), memberScopeT0, new b(classDescriptor, this, simpleType, javaTypeAttributes)), Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SimpleType k(ClassDescriptor declaration, RawSubstitution this$0, SimpleType type, JavaTypeAttributes attr, KotlinTypeRefiner kotlinTypeRefiner) {
        ClassDescriptor classDescriptorB;
        Intrinsics.j(declaration, "$declaration");
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(type, "$type");
        Intrinsics.j(attr, "$attr");
        Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
        ClassId classIdN = DescriptorUtilsKt.n(declaration);
        if (classIdN == null || (classDescriptorB = kotlinTypeRefiner.b(classIdN)) == null || Intrinsics.e(classDescriptorB, declaration)) {
            return null;
        }
        return (SimpleType) this$0.j(type, classDescriptorB, attr).h();
    }

    private final KotlinType l(KotlinType kotlinType, JavaTypeAttributes javaTypeAttributes) {
        ClassifierDescriptor classifierDescriptorC = kotlinType.H0().c();
        if (classifierDescriptorC instanceof TypeParameterDescriptor) {
            return l(this.f50531d.e((TypeParameterDescriptor) classifierDescriptorC, javaTypeAttributes.j(true)), javaTypeAttributes);
        }
        if (!(classifierDescriptorC instanceof ClassDescriptor)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + classifierDescriptorC).toString());
        }
        ClassifierDescriptor classifierDescriptorC2 = FlexibleTypesKt.d(kotlinType).H0().c();
        if (classifierDescriptorC2 instanceof ClassDescriptor) {
            Pair pairJ = j(FlexibleTypesKt.c(kotlinType), (ClassDescriptor) classifierDescriptorC, f50528f);
            SimpleType simpleType = (SimpleType) pairJ.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
            boolean zBooleanValue = ((Boolean) pairJ.getSecond()).booleanValue();
            Pair pairJ2 = j(FlexibleTypesKt.d(kotlinType), (ClassDescriptor) classifierDescriptorC2, f50529g);
            SimpleType simpleType2 = (SimpleType) pairJ2.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
            return (zBooleanValue || ((Boolean) pairJ2.getSecond()).booleanValue()) ? new RawTypeImpl(simpleType, simpleType2) : KotlinTypeFactory.e(simpleType, simpleType2);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + classifierDescriptorC2 + "\" while for lower it's \"" + classifierDescriptorC + '\"').toString());
    }

    static /* synthetic */ KotlinType m(RawSubstitution rawSubstitution, KotlinType kotlinType, JavaTypeAttributes javaTypeAttributes, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            javaTypeAttributes = new JavaTypeAttributes(TypeUsage.COMMON, null, false, false, null, null, 62, null);
        }
        return rawSubstitution.l(kotlinType, javaTypeAttributes);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    public boolean f() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public TypeProjectionImpl e(KotlinType key) {
        Intrinsics.j(key, "key");
        return new TypeProjectionImpl(m(this, key, null, 2, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RawSubstitution(TypeParameterUpperBoundEraser typeParameterUpperBoundEraser) {
        RawProjectionComputer rawProjectionComputer = new RawProjectionComputer();
        this.f50530c = rawProjectionComputer;
        if (typeParameterUpperBoundEraser == null) {
            typeParameterUpperBoundEraser = new TypeParameterUpperBoundEraser(rawProjectionComputer, null, 2, 0 == true ? 1 : 0);
        }
        this.f50531d = typeParameterUpperBoundEraser;
    }

    public /* synthetic */ RawSubstitution(TypeParameterUpperBoundEraser typeParameterUpperBoundEraser, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : typeParameterUpperBoundEraser);
    }
}
