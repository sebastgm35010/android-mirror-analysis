package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionForAbsentTypeParameter;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributeTranslator;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nTypeDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/TypeDeserializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,300:1\n1557#2:301\n1628#2,3:302\n1567#2:305\n1598#2,4:306\n1557#2:311\n1628#2,3:312\n1#3:310\n*S KotlinDebug\n*F\n+ 1 TypeDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/TypeDeserializer\n*L\n76#1:301\n76#1:302,3\n105#1:305\n105#1:306,4\n246#1:311\n246#1:312,3\n*E\n"})
public final class TypeDeserializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DeserializationContext f51980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeDeserializer f51981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f51982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f51983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Function1 f51984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Function1 f51985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f51986g;

    public TypeDeserializer(DeserializationContext c7, TypeDeserializer typeDeserializer, List typeParameterProtos, String debugName, String containerPresentableName) {
        Map linkedHashMap;
        Intrinsics.j(c7, "c");
        Intrinsics.j(typeParameterProtos, "typeParameterProtos");
        Intrinsics.j(debugName, "debugName");
        Intrinsics.j(containerPresentableName, "containerPresentableName");
        this.f51980a = c7;
        this.f51981b = typeDeserializer;
        this.f51982c = debugName;
        this.f51983d = containerPresentableName;
        this.f51984e = c7.h().c(new m(this));
        this.f51985f = c7.h().c(new n(this));
        if (typeParameterProtos.isEmpty()) {
            linkedHashMap = t.i();
        } else {
            linkedHashMap = new LinkedHashMap();
            Iterator it = typeParameterProtos.iterator();
            int i7 = 0;
            while (it.hasNext()) {
                ProtoBuf.TypeParameter typeParameter = (ProtoBuf.TypeParameter) it.next();
                linkedHashMap.put(Integer.valueOf(typeParameter.K()), new DeserializedTypeParameterDescriptor(this.f51980a, typeParameter, i7));
                i7++;
            }
        }
        this.f51986g = linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int A(ProtoBuf.Type it) {
        Intrinsics.j(it, "it");
        return it.S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClassifierDescriptor f(TypeDeserializer this$0, int i7) {
        Intrinsics.j(this$0, "this$0");
        return this$0.g(i7);
    }

    private final ClassifierDescriptor g(int i7) {
        ClassId classIdA = NameResolverUtilKt.a(this.f51980a.g(), i7);
        return classIdA.i() ? this.f51980a.c().b(classIdA) : FindClassInModuleKt.c(this.f51980a.c().q(), classIdA);
    }

    private final SimpleType h(int i7) {
        if (NameResolverUtilKt.a(this.f51980a.g(), i7).i()) {
            return this.f51980a.c().o().a();
        }
        return null;
    }

    private final ClassifierDescriptor i(int i7) {
        ClassId classIdA = NameResolverUtilKt.a(this.f51980a.g(), i7);
        if (classIdA.i()) {
            return null;
        }
        return FindClassInModuleKt.f(this.f51980a.c().q(), classIdA);
    }

    private final SimpleType j(KotlinType kotlinType, KotlinType kotlinType2) {
        KotlinBuiltIns kotlinBuiltInsN = TypeUtilsKt.n(kotlinType);
        Annotations annotations = kotlinType.getAnnotations();
        KotlinType kotlinTypeK = FunctionTypesKt.k(kotlinType);
        List listE = FunctionTypesKt.e(kotlinType);
        List listB0 = CollectionsKt___CollectionsKt.b0(FunctionTypesKt.m(kotlinType), 1);
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(listB0, 10));
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            arrayList.add(((TypeProjection) it.next()).getType());
        }
        return FunctionTypesKt.b(kotlinBuiltInsN, annotations, kotlinTypeK, listE, arrayList, null, kotlinType2, true).L0(kotlinType.I0());
    }

    private final SimpleType k(TypeAttributes typeAttributes, TypeConstructor typeConstructor, List list, boolean z6) {
        SimpleType simpleTypeL;
        int size;
        int size2 = typeConstructor.getParameters().size() - list.size();
        if (size2 != 0) {
            simpleTypeL = null;
            if (size2 == 1 && (size = list.size() - 1) >= 0) {
                TypeConstructor typeConstructorK = typeConstructor.m().X(size).k();
                Intrinsics.i(typeConstructorK, "getTypeConstructor(...)");
                simpleTypeL = KotlinTypeFactory.k(typeAttributes, typeConstructorK, list, z6, null, 16, null);
            }
        } else {
            simpleTypeL = l(typeAttributes, typeConstructor, list, z6);
        }
        return simpleTypeL == null ? ErrorUtils.f52366a.f(ErrorTypeKind.INCONSISTENT_SUSPEND_FUNCTION, list, typeConstructor, new String[0]) : simpleTypeL;
    }

    private final SimpleType l(TypeAttributes typeAttributes, TypeConstructor typeConstructor, List list, boolean z6) {
        SimpleType simpleTypeK = KotlinTypeFactory.k(typeAttributes, typeConstructor, list, z6, null, 16, null);
        if (FunctionTypesKt.q(simpleTypeK)) {
            return t(simpleTypeK);
        }
        return null;
    }

    private final TypeParameterDescriptor n(int i7) {
        TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) this.f51986g.get(Integer.valueOf(i7));
        if (typeParameterDescriptor != null) {
            return typeParameterDescriptor;
        }
        TypeDeserializer typeDeserializer = this.f51981b;
        if (typeDeserializer != null) {
            return typeDeserializer.n(i7);
        }
        return null;
    }

    private static final List p(ProtoBuf.Type type, TypeDeserializer typeDeserializer) {
        List listT = type.T();
        Intrinsics.i(listT, "getArgumentList(...)");
        List list = listT;
        ProtoBuf.Type typeJ = ProtoTypeTableUtilKt.j(type, typeDeserializer.f51980a.j());
        List listP = typeJ != null ? p(typeJ, typeDeserializer) : null;
        if (listP == null) {
            listP = kotlin.collections.f.k();
        }
        return CollectionsKt___CollectionsKt.A0(list, listP);
    }

    public static /* synthetic */ SimpleType q(TypeDeserializer typeDeserializer, ProtoBuf.Type type, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = true;
        }
        return typeDeserializer.o(type, z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List r(TypeDeserializer this$0, ProtoBuf.Type proto) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(proto, "$proto");
        return this$0.f51980a.c().d().h(proto, this$0.f51980a.g());
    }

    private final TypeAttributes s(List list, Annotations annotations, TypeConstructor typeConstructor, DeclarationDescriptor declarationDescriptor) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((TypeAttributeTranslator) it.next()).a(annotations, typeConstructor, declarationDescriptor));
        }
        return TypeAttributes.f52255f0.i(kotlin.collections.g.x(arrayList));
    }

    private final SimpleType t(KotlinType kotlinType) {
        KotlinType type;
        TypeProjection typeProjection = (TypeProjection) CollectionsKt___CollectionsKt.t0(FunctionTypesKt.m(kotlinType));
        if (typeProjection == null || (type = typeProjection.getType()) == null) {
            return null;
        }
        ClassifierDescriptor classifierDescriptorC = type.H0().c();
        FqName fqNameO = classifierDescriptorC != null ? DescriptorUtilsKt.o(classifierDescriptorC) : null;
        if (type.F0().size() != 1 || (!Intrinsics.e(fqNameO, StandardNames.f49541v) && !Intrinsics.e(fqNameO, TypeDeserializerKt.f51988a))) {
            return (SimpleType) kotlinType;
        }
        KotlinType type2 = ((TypeProjection) CollectionsKt___CollectionsKt.E0(type.F0())).getType();
        Intrinsics.i(type2, "getType(...)");
        DeclarationDescriptor declarationDescriptorE = this.f51980a.e();
        CallableDescriptor callableDescriptor = declarationDescriptorE instanceof CallableDescriptor ? (CallableDescriptor) declarationDescriptorE : null;
        return Intrinsics.e(callableDescriptor != null ? DescriptorUtilsKt.k(callableDescriptor) : null, SuspendFunctionTypeUtilKt.f51978a) ? j(kotlinType, type2) : j(kotlinType, type2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClassifierDescriptor v(TypeDeserializer this$0, int i7) {
        Intrinsics.j(this$0, "this$0");
        return this$0.i(i7);
    }

    private final TypeProjection w(TypeParameterDescriptor typeParameterDescriptor, ProtoBuf.Type.Argument argument) {
        if (argument.v() == ProtoBuf.Type.Argument.Projection.STAR) {
            return typeParameterDescriptor == null ? new StarProjectionForAbsentTypeParameter(this.f51980a.c().q().m()) : new StarProjectionImpl(typeParameterDescriptor);
        }
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f51966a;
        ProtoBuf.Type.Argument.Projection projectionV = argument.v();
        Intrinsics.i(projectionV, "getProjection(...)");
        Variance varianceC = protoEnumFlags.c(projectionV);
        ProtoBuf.Type typeP = ProtoTypeTableUtilKt.p(argument, this.f51980a.j());
        return typeP == null ? new TypeProjectionImpl(ErrorUtils.d(ErrorTypeKind.NO_RECORDED_TYPE, argument.toString())) : new TypeProjectionImpl(varianceC, u(typeP));
    }

    private final TypeConstructor x(ProtoBuf.Type type) {
        ClassifierDescriptor classifierDescriptorY;
        Object next;
        if (type.j0()) {
            classifierDescriptorY = (ClassifierDescriptor) this.f51984e.invoke(Integer.valueOf(type.U()));
            if (classifierDescriptorY == null) {
                classifierDescriptorY = y(this, type, type.U());
            }
        } else if (type.s0()) {
            classifierDescriptorY = n(type.f0());
            if (classifierDescriptorY == null) {
                return ErrorUtils.f52366a.e(ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER, String.valueOf(type.f0()), this.f51983d);
            }
        } else if (type.t0()) {
            String string = this.f51980a.g().getString(type.g0());
            Iterator it = m().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((TypeParameterDescriptor) next).getName().f(), string));
            classifierDescriptorY = (TypeParameterDescriptor) next;
            if (classifierDescriptorY == null) {
                return ErrorUtils.f52366a.e(ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME, string, this.f51980a.e().toString());
            }
        } else {
            if (!type.r0()) {
                return ErrorUtils.f52366a.e(ErrorTypeKind.UNKNOWN_TYPE, new String[0]);
            }
            classifierDescriptorY = (ClassifierDescriptor) this.f51985f.invoke(Integer.valueOf(type.e0()));
            if (classifierDescriptorY == null) {
                classifierDescriptorY = y(this, type, type.e0());
            }
        }
        TypeConstructor typeConstructorK = classifierDescriptorY.k();
        Intrinsics.i(typeConstructorK, "getTypeConstructor(...)");
        return typeConstructorK;
    }

    private static final ClassDescriptor y(TypeDeserializer typeDeserializer, ProtoBuf.Type type, int i7) {
        ClassId classIdA = NameResolverUtilKt.a(typeDeserializer.f51980a.g(), i7);
        List listI = SequencesKt___SequencesKt.I(SequencesKt___SequencesKt.z(SequencesKt__SequencesKt.h(type, new p(typeDeserializer)), q.f52144b));
        int iM = SequencesKt___SequencesKt.m(SequencesKt__SequencesKt.h(classIdA, new PropertyReference1() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer.a
            @Override // kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ClassId) obj).e();
            }

            @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
            public String getName() {
                return "outerClassId";
            }

            @Override // kotlin.jvm.internal.CallableReference
            public KDeclarationContainer getOwner() {
                return Reflection.b(ClassId.class);
            }

            @Override // kotlin.jvm.internal.CallableReference
            public String getSignature() {
                return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
            }
        }));
        while (listI.size() < iM) {
            listI.add(0);
        }
        return typeDeserializer.f51980a.c().r().d(classIdA, listI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProtoBuf.Type z(TypeDeserializer this$0, ProtoBuf.Type it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        return ProtoTypeTableUtilKt.j(it, this$0.f51980a.j());
    }

    public final List m() {
        return CollectionsKt___CollectionsKt.S0(this.f51986g.values());
    }

    public final SimpleType o(ProtoBuf.Type proto, boolean z6) {
        SimpleType simpleTypeK;
        SimpleType simpleTypeJ;
        Intrinsics.j(proto, "proto");
        SimpleType simpleTypeH = proto.j0() ? h(proto.U()) : proto.r0() ? h(proto.e0()) : null;
        if (simpleTypeH != null) {
            return simpleTypeH;
        }
        TypeConstructor typeConstructorX = x(proto);
        if (ErrorUtils.m(typeConstructorX.c())) {
            return ErrorUtils.f52366a.c(ErrorTypeKind.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR, typeConstructorX, typeConstructorX.toString());
        }
        DeserializedAnnotations deserializedAnnotations = new DeserializedAnnotations(this.f51980a.h(), new o(this, proto));
        TypeAttributes typeAttributesS = s(this.f51980a.c().v(), deserializedAnnotations, typeConstructorX, this.f51980a.e());
        List listP = p(proto, this);
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(listP, 10));
        int i7 = 0;
        for (Object obj : listP) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                kotlin.collections.f.u();
            }
            List parameters = typeConstructorX.getParameters();
            Intrinsics.i(parameters, "getParameters(...)");
            arrayList.add(w((TypeParameterDescriptor) CollectionsKt___CollectionsKt.j0(parameters, i7), (ProtoBuf.Type.Argument) obj));
            i7 = i8;
        }
        List listS0 = CollectionsKt___CollectionsKt.S0(arrayList);
        ClassifierDescriptor classifierDescriptorC = typeConstructorX.c();
        if (z6 && (classifierDescriptorC instanceof TypeAliasDescriptor)) {
            KotlinTypeFactory kotlinTypeFactory = KotlinTypeFactory.f52229a;
            SimpleType simpleTypeC = KotlinTypeFactory.c((TypeAliasDescriptor) classifierDescriptorC, listS0);
            simpleTypeK = simpleTypeC.L0(KotlinTypeKt.b(simpleTypeC) || proto.b0()).N0(s(this.f51980a.c().v(), Annotations.f49796c0.a(CollectionsKt___CollectionsKt.y0(deserializedAnnotations, simpleTypeC.getAnnotations())), typeConstructorX, this.f51980a.e()));
        } else if (Flags.f51236a.d(proto.X()).booleanValue()) {
            simpleTypeK = k(typeAttributesS, typeConstructorX, listS0, proto.b0());
        } else {
            simpleTypeK = KotlinTypeFactory.k(typeAttributesS, typeConstructorX, listS0, proto.b0(), null, 16, null);
            if (Flags.f51237b.d(proto.X()).booleanValue()) {
                DefinitelyNotNullType definitelyNotNullTypeC = DefinitelyNotNullType.Companion.c(DefinitelyNotNullType.f52202h0, simpleTypeK, true, false, 4, null);
                if (definitelyNotNullTypeC == null) {
                    throw new IllegalStateException(("null DefinitelyNotNullType for '" + simpleTypeK + '\'').toString());
                }
                simpleTypeK = definitelyNotNullTypeC;
            }
        }
        ProtoBuf.Type typeA = ProtoTypeTableUtilKt.a(proto, this.f51980a.j());
        return (typeA == null || (simpleTypeJ = SpecialTypesKt.j(simpleTypeK, o(typeA, false))) == null) ? simpleTypeK : simpleTypeJ;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f51982c);
        if (this.f51981b == null) {
            str = "";
        } else {
            str = ". Child of " + this.f51981b.f51982c;
        }
        sb.append(str);
        return sb.toString();
    }

    public final KotlinType u(ProtoBuf.Type proto) {
        Intrinsics.j(proto, "proto");
        if (!proto.l0()) {
            return o(proto, true);
        }
        String string = this.f51980a.g().getString(proto.Y());
        SimpleType simpleTypeQ = q(this, proto, false, 2, null);
        ProtoBuf.Type typeF = ProtoTypeTableUtilKt.f(proto, this.f51980a.j());
        Intrinsics.g(typeF);
        return this.f51980a.c().m().a(proto, string, simpleTypeQ, q(this, typeF, false, 2, null));
    }
}
