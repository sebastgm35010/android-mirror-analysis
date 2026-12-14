package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.types.checker.IntersectionTypeKt;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nTypeParameterUpperBoundEraser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeParameterUpperBoundEraser.kt\norg/jetbrains/kotlin/types/TypeParameterUpperBoundEraser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,158:1\n1187#2,2:159\n1261#2,4:161\n1557#2:166\n1628#2,3:167\n1#3:165\n*S KotlinDebug\n*F\n+ 1 TypeParameterUpperBoundEraser.kt\norg/jetbrains/kotlin/types/TypeParameterUpperBoundEraser\n*L\n77#1:159,2\n77#1:161,4\n100#1:166\n100#1:167,3\n*E\n"})
public final class TypeParameterUpperBoundEraser {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Companion f52276f = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ErasureProjectionComputer f52277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeParameterErasureOptions f52278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LockBasedStorageManager f52279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f52280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MemoizedFunctionToNotNull f52281e;

    @SourceDebugExtension({"SMAP\nTypeParameterUpperBoundEraser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeParameterUpperBoundEraser.kt\norg/jetbrains/kotlin/types/TypeParameterUpperBoundEraser$Companion\n+ 2 TypeUtils.kt\norg/jetbrains/kotlin/types/typeUtil/TypeUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,158:1\n261#2,14:159\n276#2:177\n1557#3:173\n1628#3,3:174\n*S KotlinDebug\n*F\n+ 1 TypeParameterUpperBoundEraser.kt\norg/jetbrains/kotlin/types/TypeParameterUpperBoundEraser$Companion\n*L\n140#1:159,14\n140#1:177\n140#1:173\n140#1:174,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00a6  */
        /* JADX WARN: Code duplicated, block: B:57:0x013a  */
        /* JADX WARN: Code duplicated, block: B:88:0x01d5  */
        public final KotlinType a(KotlinType kotlinType, TypeSubstitutor substitutor, Set set, boolean z6) {
            UnwrappedType unwrappedTypeF;
            KotlinType type;
            KotlinType type2;
            KotlinType type3;
            Intrinsics.j(kotlinType, "<this>");
            Intrinsics.j(substitutor, "substitutor");
            UnwrappedType unwrappedTypeK0 = kotlinType.K0();
            if (unwrappedTypeK0 instanceof FlexibleType) {
                FlexibleType flexibleType = (FlexibleType) unwrappedTypeK0;
                SimpleType simpleTypeP0 = flexibleType.P0();
                if (!simpleTypeP0.H0().getParameters().isEmpty() && simpleTypeP0.H0().c() != null) {
                    List parameters = simpleTypeP0.H0().getParameters();
                    Intrinsics.i(parameters, "getParameters(...)");
                    List<TypeParameterDescriptor> list = parameters;
                    ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
                    for (TypeParameterDescriptor typeParameterDescriptor : list) {
                        TypeProjection starProjectionImpl = (TypeProjection) CollectionsKt___CollectionsKt.j0(kotlinType.F0(), typeParameterDescriptor.getIndex());
                        if (!z6 || starProjectionImpl == null || (type3 = starProjectionImpl.getType()) == null || TypeUtilsKt.i(type3)) {
                            boolean z7 = set != null && set.contains(typeParameterDescriptor);
                            if (starProjectionImpl == null || z7) {
                                starProjectionImpl = new StarProjectionImpl(typeParameterDescriptor);
                            } else {
                                TypeSubstitution typeSubstitutionJ = substitutor.j();
                                KotlinType type4 = starProjectionImpl.getType();
                                Intrinsics.i(type4, "getType(...)");
                                if (typeSubstitutionJ.e(type4) == null) {
                                    starProjectionImpl = new StarProjectionImpl(typeParameterDescriptor);
                                }
                            }
                        }
                        arrayList.add(starProjectionImpl);
                    }
                    simpleTypeP0 = TypeSubstitutionKt.f(simpleTypeP0, arrayList, null, 2, null);
                }
                SimpleType simpleTypeQ0 = flexibleType.Q0();
                if (!simpleTypeQ0.H0().getParameters().isEmpty() && simpleTypeQ0.H0().c() != null) {
                    List parameters2 = simpleTypeQ0.H0().getParameters();
                    Intrinsics.i(parameters2, "getParameters(...)");
                    List<TypeParameterDescriptor> list2 = parameters2;
                    ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(list2, 10));
                    for (TypeParameterDescriptor typeParameterDescriptor2 : list2) {
                        TypeProjection starProjectionImpl2 = (TypeProjection) CollectionsKt___CollectionsKt.j0(kotlinType.F0(), typeParameterDescriptor2.getIndex());
                        if (!z6 || starProjectionImpl2 == null || (type2 = starProjectionImpl2.getType()) == null || TypeUtilsKt.i(type2)) {
                            boolean z8 = set != null && set.contains(typeParameterDescriptor2);
                            if (starProjectionImpl2 == null || z8) {
                                starProjectionImpl2 = new StarProjectionImpl(typeParameterDescriptor2);
                            } else {
                                TypeSubstitution typeSubstitutionJ2 = substitutor.j();
                                KotlinType type5 = starProjectionImpl2.getType();
                                Intrinsics.i(type5, "getType(...)");
                                if (typeSubstitutionJ2.e(type5) == null) {
                                    starProjectionImpl2 = new StarProjectionImpl(typeParameterDescriptor2);
                                }
                            }
                        }
                        arrayList2.add(starProjectionImpl2);
                    }
                    simpleTypeQ0 = TypeSubstitutionKt.f(simpleTypeQ0, arrayList2, null, 2, null);
                }
                unwrappedTypeF = KotlinTypeFactory.e(simpleTypeP0, simpleTypeQ0);
            } else {
                if (!(unwrappedTypeK0 instanceof SimpleType)) {
                    throw new NoWhenBranchMatchedException();
                }
                SimpleType simpleType = (SimpleType) unwrappedTypeK0;
                if (simpleType.H0().getParameters().isEmpty() || simpleType.H0().c() == null) {
                    unwrappedTypeF = simpleType;
                } else {
                    List parameters3 = simpleType.H0().getParameters();
                    Intrinsics.i(parameters3, "getParameters(...)");
                    List<TypeParameterDescriptor> list3 = parameters3;
                    ArrayList arrayList3 = new ArrayList(kotlin.collections.g.v(list3, 10));
                    for (TypeParameterDescriptor typeParameterDescriptor3 : list3) {
                        TypeProjection starProjectionImpl3 = (TypeProjection) CollectionsKt___CollectionsKt.j0(kotlinType.F0(), typeParameterDescriptor3.getIndex());
                        if (!z6 || starProjectionImpl3 == null || (type = starProjectionImpl3.getType()) == null || TypeUtilsKt.i(type)) {
                            boolean z9 = set != null && set.contains(typeParameterDescriptor3);
                            if (starProjectionImpl3 == null || z9) {
                                starProjectionImpl3 = new StarProjectionImpl(typeParameterDescriptor3);
                            } else {
                                TypeSubstitution typeSubstitutionJ3 = substitutor.j();
                                KotlinType type6 = starProjectionImpl3.getType();
                                Intrinsics.i(type6, "getType(...)");
                                if (typeSubstitutionJ3.e(type6) == null) {
                                    starProjectionImpl3 = new StarProjectionImpl(typeParameterDescriptor3);
                                }
                            }
                        }
                        arrayList3.add(starProjectionImpl3);
                    }
                    unwrappedTypeF = TypeSubstitutionKt.f(simpleType, arrayList3, null, 2, null);
                }
            }
            KotlinType kotlinTypeN = substitutor.n(TypeWithEnhancementKt.b(unwrappedTypeF, unwrappedTypeK0), Variance.OUT_VARIANCE);
            Intrinsics.i(kotlinTypeN, "safeSubstitute(...)");
            return kotlinTypeN;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TypeParameterDescriptor f52282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ErasureTypeAttributes f52283b;

        public a(TypeParameterDescriptor typeParameter, ErasureTypeAttributes typeAttr) {
            Intrinsics.j(typeParameter, "typeParameter");
            Intrinsics.j(typeAttr, "typeAttr");
            this.f52282a = typeParameter;
            this.f52283b = typeAttr;
        }

        public final ErasureTypeAttributes a() {
            return this.f52283b;
        }

        public final TypeParameterDescriptor b() {
            return this.f52282a;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.e(aVar.f52282a, this.f52282a) && Intrinsics.e(aVar.f52283b, this.f52283b);
        }

        public int hashCode() {
            int iHashCode = this.f52282a.hashCode();
            return iHashCode + (iHashCode * 31) + this.f52283b.hashCode();
        }

        public String toString() {
            return "DataToEraseUpperBound(typeParameter=" + this.f52282a + ", typeAttr=" + this.f52283b + ')';
        }
    }

    public TypeParameterUpperBoundEraser(ErasureProjectionComputer projectionComputer, TypeParameterErasureOptions options) {
        Intrinsics.j(projectionComputer, "projectionComputer");
        Intrinsics.j(options, "options");
        this.f52277a = projectionComputer;
        this.f52278b = options;
        LockBasedStorageManager lockBasedStorageManager = new LockBasedStorageManager("Type parameter upper bound erasure results");
        this.f52279c = lockBasedStorageManager;
        this.f52280d = LazyKt__LazyJVMKt.b(new v(this));
        MemoizedFunctionToNotNull memoizedFunctionToNotNullI = lockBasedStorageManager.i(new w(this));
        Intrinsics.i(memoizedFunctionToNotNullI, "createMemoizedFunction(...)");
        this.f52281e = memoizedFunctionToNotNullI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ErrorType c(TypeParameterUpperBoundEraser this$0) {
        Intrinsics.j(this$0, "this$0");
        return ErrorUtils.d(ErrorTypeKind.CANNOT_COMPUTE_ERASED_BOUND, this$0.toString());
    }

    private final KotlinType d(ErasureTypeAttributes erasureTypeAttributes) {
        KotlinType kotlinTypeD;
        SimpleType simpleTypeA = erasureTypeAttributes.a();
        return (simpleTypeA == null || (kotlinTypeD = TypeUtilsKt.D(simpleTypeA)) == null) ? h() : kotlinTypeD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KotlinType f(TypeParameterUpperBoundEraser this$0, a aVar) {
        Intrinsics.j(this$0, "this$0");
        return this$0.g(aVar.b(), aVar.a());
    }

    private final KotlinType g(TypeParameterDescriptor typeParameterDescriptor, ErasureTypeAttributes erasureTypeAttributes) {
        TypeProjection typeProjectionA;
        Set setC = erasureTypeAttributes.c();
        if (setC != null && setC.contains(typeParameterDescriptor.a())) {
            return d(erasureTypeAttributes);
        }
        SimpleType simpleTypeP = typeParameterDescriptor.p();
        Intrinsics.i(simpleTypeP, "getDefaultType(...)");
        Set<TypeParameterDescriptor> setL = TypeUtilsKt.l(simpleTypeP, setC);
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.d.f(kotlin.collections.s.e(kotlin.collections.g.v(setL, 10)), 16));
        for (TypeParameterDescriptor typeParameterDescriptor2 : setL) {
            if (setC == null || !setC.contains(typeParameterDescriptor2)) {
                typeProjectionA = this.f52277a.a(typeParameterDescriptor2, erasureTypeAttributes, this, e(typeParameterDescriptor2, erasureTypeAttributes.d(typeParameterDescriptor)));
            } else {
                typeProjectionA = TypeUtils.t(typeParameterDescriptor2, erasureTypeAttributes);
                Intrinsics.i(typeProjectionA, "makeStarProjection(...)");
            }
            Pair pairA = TuplesKt.a(typeParameterDescriptor2.k(), typeProjectionA);
            linkedHashMap.put(pairA.h(), pairA.i());
        }
        TypeSubstitutor typeSubstitutorG = TypeSubstitutor.g(TypeConstructorSubstitution.Companion.e(TypeConstructorSubstitution.f52271c, linkedHashMap, false, 2, null));
        Intrinsics.i(typeSubstitutorG, "create(...)");
        List upperBounds = typeParameterDescriptor.getUpperBounds();
        Intrinsics.i(upperBounds, "getUpperBounds(...)");
        Set setI = i(typeSubstitutorG, upperBounds, erasureTypeAttributes);
        if (!(!setI.isEmpty())) {
            return d(erasureTypeAttributes);
        }
        if (!this.f52278b.a()) {
            if (setI.size() == 1) {
                return (KotlinType) CollectionsKt___CollectionsKt.D0(setI);
            }
            throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds".toString());
        }
        List listS0 = CollectionsKt___CollectionsKt.S0(setI);
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(listS0, 10));
        Iterator it = listS0.iterator();
        while (it.hasNext()) {
            arrayList.add(((KotlinType) it.next()).K0());
        }
        return IntersectionTypeKt.a(arrayList);
    }

    private final ErrorType h() {
        return (ErrorType) this.f52280d.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    private final Set i(TypeSubstitutor typeSubstitutor, List list, ErasureTypeAttributes erasureTypeAttributes) {
        Set setB = kotlin.collections.w.b();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            KotlinType kotlinType = (KotlinType) it.next();
            ClassifierDescriptor classifierDescriptorC = kotlinType.H0().c();
            if (classifierDescriptorC instanceof ClassDescriptor) {
                setB.add(f52276f.a(kotlinType, typeSubstitutor, erasureTypeAttributes.c(), this.f52278b.b()));
            } else if (classifierDescriptorC instanceof TypeParameterDescriptor) {
                Set setC = erasureTypeAttributes.c();
                if (setC == null || !setC.contains(classifierDescriptorC)) {
                    List upperBounds = ((TypeParameterDescriptor) classifierDescriptorC).getUpperBounds();
                    Intrinsics.i(upperBounds, "getUpperBounds(...)");
                    setB.addAll(i(typeSubstitutor, upperBounds, erasureTypeAttributes));
                } else {
                    setB.add(d(erasureTypeAttributes));
                }
            }
            if (!this.f52278b.a()) {
                break;
            }
        }
        return kotlin.collections.w.a(setB);
    }

    public final KotlinType e(TypeParameterDescriptor typeParameter, ErasureTypeAttributes typeAttr) {
        Intrinsics.j(typeParameter, "typeParameter");
        Intrinsics.j(typeAttr, "typeAttr");
        Object objInvoke = this.f52281e.invoke(new a(typeParameter, typeAttr));
        Intrinsics.i(objInvoke, "invoke(...)");
        return (KotlinType) objInvoke;
    }

    public /* synthetic */ TypeParameterUpperBoundEraser(ErasureProjectionComputer erasureProjectionComputer, TypeParameterErasureOptions typeParameterErasureOptions, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(erasureProjectionComputer, (i7 & 2) != 0 ? new TypeParameterErasureOptions(false, false) : typeParameterErasureOptions);
    }
}
