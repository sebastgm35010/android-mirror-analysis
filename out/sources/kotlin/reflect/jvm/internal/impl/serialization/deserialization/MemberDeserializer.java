package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FieldDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedSimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedTypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.NonEmptyDeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nMemberDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemberDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/MemberDeserializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,371:1\n1#2:372\n1#2:391\n1567#3:373\n1598#3,4:374\n1577#3,11:378\n1872#3,2:389\n1874#3:392\n1588#3:393\n1557#3:394\n1628#3,3:395\n1567#3:398\n1598#3,4:399\n*S KotlinDebug\n*F\n+ 1 MemberDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/MemberDeserializer\n*L\n215#1:391\n63#1:373\n63#1:374,4\n215#1:378,11\n215#1:389,2\n215#1:392\n215#1:393\n243#1:394\n243#1:395,3\n327#1:398\n327#1:399,4\n*E\n"})
public final class MemberDeserializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DeserializationContext f51950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AnnotationDeserializer f51951b;

    public MemberDeserializer(DeserializationContext c7) {
        Intrinsics.j(c7, "c");
        this.f51950a = c7;
        this.f51951b = new AnnotationDeserializer(c7.c().q(), c7.c().r());
    }

    private final ReceiverParameterDescriptor A(ProtoBuf.Type type, DeserializationContext deserializationContext, CallableDescriptor callableDescriptor, int i7) {
        return DescriptorFactory.b(callableDescriptor, deserializationContext.i().u(type), null, Annotations.f49796c0.b(), i7);
    }

    private final List B(List list, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind) {
        DeclarationDescriptor declarationDescriptorE = this.f51950a.e();
        Intrinsics.h(declarationDescriptorE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        CallableDescriptor callableDescriptor = (CallableDescriptor) declarationDescriptorE;
        DeclarationDescriptor declarationDescriptorB = callableDescriptor.b();
        Intrinsics.i(declarationDescriptorB, "getContainingDeclaration(...)");
        ProtoContainer protoContainerI = i(declarationDescriptorB);
        List list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list2, 10));
        int i7 = 0;
        for (Object obj : list2) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                kotlin.collections.f.u();
            }
            ProtoBuf.ValueParameter valueParameter = (ProtoBuf.ValueParameter) obj;
            int I = valueParameter.O() ? valueParameter.I() : 0;
            Annotations annotationsB = (protoContainerI == null || !Flags.f51238c.d(I).booleanValue()) ? Annotations.f49796c0.b() : new NonEmptyDeserializedAnnotations(this.f51950a.h(), new j(this, protoContainerI, messageLite, annotatedCallableKind, i7, valueParameter));
            Name nameB = NameResolverUtilKt.b(this.f51950a.g(), valueParameter.J());
            KotlinType kotlinTypeU = this.f51950a.i().u(ProtoTypeTableUtilKt.q(valueParameter, this.f51950a.j()));
            Boolean boolD = Flags.H.d(I);
            Intrinsics.i(boolD, "get(...)");
            boolean zBooleanValue = boolD.booleanValue();
            Boolean boolD2 = Flags.I.d(I);
            Intrinsics.i(boolD2, "get(...)");
            boolean zBooleanValue2 = boolD2.booleanValue();
            Boolean boolD3 = Flags.J.d(I);
            Intrinsics.i(boolD3, "get(...)");
            boolean zBooleanValue3 = boolD3.booleanValue();
            ProtoBuf.Type typeT = ProtoTypeTableUtilKt.t(valueParameter, this.f51950a.j());
            KotlinType kotlinTypeU2 = typeT != null ? this.f51950a.i().u(typeT) : null;
            SourceElement NO_SOURCE = SourceElement.f49767a;
            Intrinsics.i(NO_SOURCE, "NO_SOURCE");
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new ValueParameterDescriptorImpl(callableDescriptor, null, i7, annotationsB, nameB, kotlinTypeU, zBooleanValue, zBooleanValue2, zBooleanValue3, kotlinTypeU2, NO_SOURCE));
            arrayList = arrayList2;
            i7 = i8;
        }
        return CollectionsKt___CollectionsKt.S0(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List C(MemberDeserializer this$0, ProtoContainer protoContainer, MessageLite callable, AnnotatedCallableKind kind, int i7, ProtoBuf.ValueParameter proto) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(callable, "$callable");
        Intrinsics.j(kind, "$kind");
        Intrinsics.j(proto, "$proto");
        return CollectionsKt___CollectionsKt.S0(this$0.f51950a.c().d().a(protoContainer, callable, kind, i7, proto));
    }

    private final ProtoContainer i(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor instanceof PackageFragmentDescriptor) {
            return new ProtoContainer.Package(((PackageFragmentDescriptor) declarationDescriptor).d(), this.f51950a.g(), this.f51950a.j(), this.f51950a.d());
        }
        if (declarationDescriptor instanceof DeserializedClassDescriptor) {
            return ((DeserializedClassDescriptor) declarationDescriptor).d1();
        }
        return null;
    }

    private final Annotations j(MessageLite messageLite, int i7, AnnotatedCallableKind annotatedCallableKind) {
        return !Flags.f51238c.d(i7).booleanValue() ? Annotations.f49796c0.b() : new NonEmptyDeserializedAnnotations(this.f51950a.h(), new g(this, messageLite, annotatedCallableKind));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List k(MemberDeserializer this$0, MessageLite proto, AnnotatedCallableKind kind) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(proto, "$proto");
        Intrinsics.j(kind, "$kind");
        ProtoContainer protoContainerI = this$0.i(this$0.f51950a.e());
        List listS0 = protoContainerI != null ? CollectionsKt___CollectionsKt.S0(this$0.f51950a.c().d().i(protoContainerI, proto, kind)) : null;
        return listS0 == null ? kotlin.collections.f.k() : listS0;
    }

    private final ReceiverParameterDescriptor l() {
        DeclarationDescriptor declarationDescriptorE = this.f51950a.e();
        ClassDescriptor classDescriptor = declarationDescriptorE instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorE : null;
        if (classDescriptor != null) {
            return classDescriptor.R();
        }
        return null;
    }

    private final Annotations m(ProtoBuf.Property property, boolean z6) {
        return !Flags.f51238c.d(property.Y()).booleanValue() ? Annotations.f49796c0.b() : new NonEmptyDeserializedAnnotations(this.f51950a.h(), new h(this, z6, property));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List n(MemberDeserializer this$0, boolean z6, ProtoBuf.Property proto) {
        List listS0;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(proto, "$proto");
        ProtoContainer protoContainerI = this$0.i(this$0.f51950a.e());
        if (protoContainerI != null) {
            listS0 = z6 ? CollectionsKt___CollectionsKt.S0(this$0.f51950a.c().d().l(protoContainerI, proto)) : CollectionsKt___CollectionsKt.S0(this$0.f51950a.c().d().f(protoContainerI, proto));
        } else {
            listS0 = null;
        }
        return listS0 == null ? kotlin.collections.f.k() : listS0;
    }

    private final Annotations o(MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind) {
        return new DeserializedAnnotations(this.f51950a.h(), new i(this, messageLite, annotatedCallableKind));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List p(MemberDeserializer this$0, MessageLite proto, AnnotatedCallableKind kind) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(proto, "$proto");
        Intrinsics.j(kind, "$kind");
        ProtoContainer protoContainerI = this$0.i(this$0.f51950a.e());
        List listG = protoContainerI != null ? this$0.f51950a.c().d().g(protoContainerI, proto, kind) : null;
        return listG == null ? kotlin.collections.f.k() : listG;
    }

    private final void q(DeserializedSimpleFunctionDescriptor deserializedSimpleFunctionDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, List list, List list2, List list3, KotlinType kotlinType, Modality modality, DescriptorVisibility descriptorVisibility, Map map) {
        deserializedSimpleFunctionDescriptor.j1(receiverParameterDescriptor, receiverParameterDescriptor2, list, list2, list3, kotlinType, modality, descriptorVisibility, map);
    }

    private final int t(int i7) {
        return (i7 & 63) + ((i7 >> 8) << 6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NullableLazyValue v(MemberDeserializer this$0, ProtoBuf.Property proto, DeserializedPropertyDescriptor property) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(proto, "$proto");
        Intrinsics.j(property, "$property");
        return this$0.f51950a.h().g(new k(this$0, proto, property));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConstantValue w(MemberDeserializer this$0, ProtoBuf.Property proto, DeserializedPropertyDescriptor property) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(proto, "$proto");
        Intrinsics.j(property, "$property");
        ProtoContainer protoContainerI = this$0.i(this$0.f51950a.e());
        Intrinsics.g(protoContainerI);
        AnnotationAndConstantLoader annotationAndConstantLoaderD = this$0.f51950a.c().d();
        KotlinType returnType = property.getReturnType();
        Intrinsics.i(returnType, "getReturnType(...)");
        return (ConstantValue) annotationAndConstantLoaderD.e(protoContainerI, proto, returnType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NullableLazyValue x(MemberDeserializer this$0, ProtoBuf.Property proto, DeserializedPropertyDescriptor property) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(proto, "$proto");
        Intrinsics.j(property, "$property");
        return this$0.f51950a.h().g(new l(this$0, proto, property));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConstantValue y(MemberDeserializer this$0, ProtoBuf.Property proto, DeserializedPropertyDescriptor property) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(proto, "$proto");
        Intrinsics.j(property, "$property");
        ProtoContainer protoContainerI = this$0.i(this$0.f51950a.e());
        Intrinsics.g(protoContainerI);
        AnnotationAndConstantLoader annotationAndConstantLoaderD = this$0.f51950a.c().d();
        KotlinType returnType = property.getReturnType();
        Intrinsics.i(returnType, "getReturnType(...)");
        return (ConstantValue) annotationAndConstantLoaderD.j(protoContainerI, proto, returnType);
    }

    public final ClassConstructorDescriptor r(ProtoBuf.Constructor proto, boolean z6) {
        Intrinsics.j(proto, "proto");
        DeclarationDescriptor declarationDescriptorE = this.f51950a.e();
        Intrinsics.h(declarationDescriptorE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        ClassDescriptor classDescriptor = (ClassDescriptor) declarationDescriptorE;
        int iH = proto.H();
        AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.FUNCTION;
        DeserializedClassConstructorDescriptor deserializedClassConstructorDescriptor = new DeserializedClassConstructorDescriptor(classDescriptor, null, j(proto, iH, annotatedCallableKind), z6, CallableMemberDescriptor.Kind.DECLARATION, proto, this.f51950a.g(), this.f51950a.j(), this.f51950a.k(), this.f51950a.d(), null, 1024, null);
        MemberDeserializer memberDeserializerF = DeserializationContext.b(this.f51950a, deserializedClassConstructorDescriptor, kotlin.collections.f.k(), null, null, null, null, 60, null).f();
        List listK = proto.K();
        Intrinsics.i(listK, "getValueParameterList(...)");
        deserializedClassConstructorDescriptor.l1(memberDeserializerF.B(listK, proto, annotatedCallableKind), ProtoEnumFlagsUtilsKt.a(ProtoEnumFlags.f51966a, (ProtoBuf.Visibility) Flags.f51239d.d(proto.H())));
        deserializedClassConstructorDescriptor.b1(classDescriptor.p());
        deserializedClassConstructorDescriptor.R0(classDescriptor.o0());
        deserializedClassConstructorDescriptor.T0(!Flags.f51250o.d(proto.H()).booleanValue());
        return deserializedClassConstructorDescriptor;
    }

    public final SimpleFunctionDescriptor s(ProtoBuf.Function proto) {
        KotlinType kotlinTypeU;
        Intrinsics.j(proto, "proto");
        int iA0 = proto.q0() ? proto.a0() : t(proto.c0());
        AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.FUNCTION;
        Annotations annotationsJ = j(proto, iA0, annotatedCallableKind);
        Annotations annotationsO = ProtoTypeTableUtilKt.g(proto) ? o(proto, annotatedCallableKind) : Annotations.f49796c0.b();
        DeserializedSimpleFunctionDescriptor deserializedSimpleFunctionDescriptor = new DeserializedSimpleFunctionDescriptor(this.f51950a.e(), null, annotationsJ, NameResolverUtilKt.b(this.f51950a.g(), proto.b0()), ProtoEnumFlagsUtilsKt.b(ProtoEnumFlags.f51966a, (ProtoBuf.MemberKind) Flags.f51251p.d(iA0)), proto, this.f51950a.g(), this.f51950a.j(), Intrinsics.e(DescriptorUtilsKt.o(this.f51950a.e()).c(NameResolverUtilKt.b(this.f51950a.g(), proto.b0())), SuspendFunctionTypeUtilKt.f51978a) ? VersionRequirementTable.f51269b.b() : this.f51950a.k(), this.f51950a.d(), null, 1024, null);
        DeserializationContext deserializationContext = this.f51950a;
        List listJ0 = proto.j0();
        Intrinsics.i(listJ0, "getTypeParameterList(...)");
        DeserializationContext deserializationContextB = DeserializationContext.b(deserializationContext, deserializedSimpleFunctionDescriptor, listJ0, null, null, null, null, 60, null);
        ProtoBuf.Type typeK = ProtoTypeTableUtilKt.k(proto, this.f51950a.j());
        ReceiverParameterDescriptor receiverParameterDescriptorI = (typeK == null || (kotlinTypeU = deserializationContextB.i().u(typeK)) == null) ? null : DescriptorFactory.i(deserializedSimpleFunctionDescriptor, kotlinTypeU, annotationsO);
        ReceiverParameterDescriptor receiverParameterDescriptorL = l();
        List listC = ProtoTypeTableUtilKt.c(proto, this.f51950a.j());
        List arrayList = new ArrayList();
        int i7 = 0;
        for (Object obj : listC) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                kotlin.collections.f.u();
            }
            ReceiverParameterDescriptor receiverParameterDescriptorA = A((ProtoBuf.Type) obj, deserializationContextB, deserializedSimpleFunctionDescriptor, i7);
            if (receiverParameterDescriptorA != null) {
                arrayList.add(receiverParameterDescriptorA);
            }
            i7 = i8;
        }
        List listM = deserializationContextB.i().m();
        MemberDeserializer memberDeserializerF = deserializationContextB.f();
        List listN0 = proto.n0();
        Intrinsics.i(listN0, "getValueParameterList(...)");
        List listB = memberDeserializerF.B(listN0, proto, AnnotatedCallableKind.FUNCTION);
        KotlinType kotlinTypeU2 = deserializationContextB.i().u(ProtoTypeTableUtilKt.m(proto, this.f51950a.j()));
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f51966a;
        q(deserializedSimpleFunctionDescriptor, receiverParameterDescriptorI, receiverParameterDescriptorL, arrayList, listM, listB, kotlinTypeU2, protoEnumFlags.b((ProtoBuf.Modality) Flags.f51240e.d(iA0)), ProtoEnumFlagsUtilsKt.a(protoEnumFlags, (ProtoBuf.Visibility) Flags.f51239d.d(iA0)), t.i());
        deserializedSimpleFunctionDescriptor.a1(Flags.f51252q.d(iA0).booleanValue());
        deserializedSimpleFunctionDescriptor.X0(Flags.f51253r.d(iA0).booleanValue());
        deserializedSimpleFunctionDescriptor.S0(Flags.f51256u.d(iA0).booleanValue());
        deserializedSimpleFunctionDescriptor.Z0(Flags.f51254s.d(iA0).booleanValue());
        deserializedSimpleFunctionDescriptor.d1(Flags.f51255t.d(iA0).booleanValue());
        deserializedSimpleFunctionDescriptor.c1(Flags.f51257v.d(iA0).booleanValue());
        deserializedSimpleFunctionDescriptor.R0(Flags.f51258w.d(iA0).booleanValue());
        deserializedSimpleFunctionDescriptor.T0(!Flags.f51259x.d(iA0).booleanValue());
        Pair pairA = this.f51950a.c().h().a(proto, deserializedSimpleFunctionDescriptor, this.f51950a.j(), deserializationContextB.i());
        if (pairA != null) {
            deserializedSimpleFunctionDescriptor.P0((CallableDescriptor.UserDataKey) pairA.h(), pairA.i());
        }
        return deserializedSimpleFunctionDescriptor;
    }

    public final PropertyDescriptor u(ProtoBuf.Property proto) {
        ProtoBuf.Property property;
        Annotations annotationsB;
        DeserializedPropertyDescriptor deserializedPropertyDescriptor;
        ReceiverParameterDescriptor receiverParameterDescriptorI;
        Flags.FlagField flagField;
        Flags.FlagField flagField2;
        DeserializedPropertyDescriptor deserializedPropertyDescriptor2;
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl;
        PropertySetterDescriptorImpl propertySetterDescriptorImplE;
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl2;
        KotlinType kotlinTypeU;
        Intrinsics.j(proto, "proto");
        int iY = proto.m0() ? proto.Y() : t(proto.b0());
        DeclarationDescriptor declarationDescriptorE = this.f51950a.e();
        Annotations annotationsJ = j(proto, iY, AnnotatedCallableKind.PROPERTY);
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f51966a;
        Modality modalityB = protoEnumFlags.b((ProtoBuf.Modality) Flags.f51240e.d(iY));
        DescriptorVisibility descriptorVisibilityA = ProtoEnumFlagsUtilsKt.a(protoEnumFlags, (ProtoBuf.Visibility) Flags.f51239d.d(iY));
        Boolean boolD = Flags.f51260y.d(iY);
        Intrinsics.i(boolD, "get(...)");
        boolean zBooleanValue = boolD.booleanValue();
        Name nameB = NameResolverUtilKt.b(this.f51950a.g(), proto.a0());
        CallableMemberDescriptor.Kind kindB = ProtoEnumFlagsUtilsKt.b(protoEnumFlags, (ProtoBuf.MemberKind) Flags.f51251p.d(iY));
        Boolean boolD2 = Flags.C.d(iY);
        Intrinsics.i(boolD2, "get(...)");
        boolean zBooleanValue2 = boolD2.booleanValue();
        Boolean boolD3 = Flags.B.d(iY);
        Intrinsics.i(boolD3, "get(...)");
        boolean zBooleanValue3 = boolD3.booleanValue();
        Boolean boolD4 = Flags.E.d(iY);
        Intrinsics.i(boolD4, "get(...)");
        boolean zBooleanValue4 = boolD4.booleanValue();
        Boolean boolD5 = Flags.F.d(iY);
        Intrinsics.i(boolD5, "get(...)");
        boolean zBooleanValue5 = boolD5.booleanValue();
        Boolean boolD6 = Flags.G.d(iY);
        Intrinsics.i(boolD6, "get(...)");
        DeserializedPropertyDescriptor deserializedPropertyDescriptor3 = new DeserializedPropertyDescriptor(declarationDescriptorE, null, annotationsJ, modalityB, descriptorVisibilityA, zBooleanValue, nameB, kindB, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, boolD6.booleanValue(), proto, this.f51950a.g(), this.f51950a.j(), this.f51950a.k(), this.f51950a.d());
        DeserializationContext deserializationContext = this.f51950a;
        List listK0 = proto.k0();
        Intrinsics.i(listK0, "getTypeParameterList(...)");
        DeserializationContext deserializationContextB = DeserializationContext.b(deserializationContext, deserializedPropertyDescriptor3, listK0, null, null, null, null, 60, null);
        Boolean boolD7 = Flags.f51261z.d(iY);
        Intrinsics.i(boolD7, "get(...)");
        boolean zBooleanValue6 = boolD7.booleanValue();
        if (zBooleanValue6 && ProtoTypeTableUtilKt.h(proto)) {
            property = proto;
            annotationsB = o(property, AnnotatedCallableKind.PROPERTY_GETTER);
        } else {
            property = proto;
            annotationsB = Annotations.f49796c0.b();
        }
        KotlinType kotlinTypeU2 = deserializationContextB.i().u(ProtoTypeTableUtilKt.n(property, this.f51950a.j()));
        List listM = deserializationContextB.i().m();
        ReceiverParameterDescriptor receiverParameterDescriptorL = l();
        ProtoBuf.Type typeL = ProtoTypeTableUtilKt.l(property, this.f51950a.j());
        if (typeL == null || (kotlinTypeU = deserializationContextB.i().u(typeL)) == null) {
            deserializedPropertyDescriptor = deserializedPropertyDescriptor3;
            receiverParameterDescriptorI = null;
        } else {
            deserializedPropertyDescriptor = deserializedPropertyDescriptor3;
            receiverParameterDescriptorI = DescriptorFactory.i(deserializedPropertyDescriptor, kotlinTypeU, annotationsB);
        }
        List listD = ProtoTypeTableUtilKt.d(property, this.f51950a.j());
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(listD, 10));
        int i7 = 0;
        for (Object obj : listD) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                kotlin.collections.f.u();
            }
            arrayList.add(A((ProtoBuf.Type) obj, deserializationContextB, deserializedPropertyDescriptor, i7));
            i7 = i8;
        }
        deserializedPropertyDescriptor.X0(kotlinTypeU2, listM, receiverParameterDescriptorL, receiverParameterDescriptorI, arrayList);
        Boolean boolD8 = Flags.f51238c.d(iY);
        Intrinsics.i(boolD8, "get(...)");
        boolean zBooleanValue7 = boolD8.booleanValue();
        Flags.FlagField flagField3 = Flags.f51239d;
        ProtoBuf.Visibility visibility = (ProtoBuf.Visibility) flagField3.d(iY);
        Flags.FlagField flagField4 = Flags.f51240e;
        int iB = Flags.b(zBooleanValue7, visibility, (ProtoBuf.Modality) flagField4.d(iY), false, false, false);
        if (zBooleanValue6) {
            int iZ = proto.n0() ? proto.Z() : iB;
            Boolean boolD9 = Flags.K.d(iZ);
            Intrinsics.i(boolD9, "get(...)");
            boolean zBooleanValue8 = boolD9.booleanValue();
            Boolean boolD10 = Flags.L.d(iZ);
            Intrinsics.i(boolD10, "get(...)");
            boolean zBooleanValue9 = boolD10.booleanValue();
            Boolean boolD11 = Flags.M.d(iZ);
            Intrinsics.i(boolD11, "get(...)");
            boolean zBooleanValue10 = boolD11.booleanValue();
            Annotations annotationsJ2 = j(property, iZ, AnnotatedCallableKind.PROPERTY_GETTER);
            if (zBooleanValue8) {
                ProtoEnumFlags protoEnumFlags2 = ProtoEnumFlags.f51966a;
                flagField = flagField4;
                deserializedPropertyDescriptor2 = deserializedPropertyDescriptor;
                flagField2 = flagField3;
                propertyGetterDescriptorImpl2 = new PropertyGetterDescriptorImpl(deserializedPropertyDescriptor, annotationsJ2, protoEnumFlags2.b((ProtoBuf.Modality) flagField4.d(iZ)), ProtoEnumFlagsUtilsKt.a(protoEnumFlags2, (ProtoBuf.Visibility) flagField3.d(iZ)), !zBooleanValue8, zBooleanValue9, zBooleanValue10, deserializedPropertyDescriptor.getKind(), null, SourceElement.f49767a);
            } else {
                flagField = flagField4;
                flagField2 = flagField3;
                deserializedPropertyDescriptor2 = deserializedPropertyDescriptor;
                PropertyGetterDescriptorImpl propertyGetterDescriptorImplD = DescriptorFactory.d(deserializedPropertyDescriptor2, annotationsJ2);
                Intrinsics.g(propertyGetterDescriptorImplD);
                propertyGetterDescriptorImpl2 = propertyGetterDescriptorImplD;
            }
            propertyGetterDescriptorImpl2.L0(deserializedPropertyDescriptor2.getReturnType());
            propertyGetterDescriptorImpl = propertyGetterDescriptorImpl2;
        } else {
            deserializationContextB = deserializationContextB;
            flagField = flagField4;
            flagField2 = flagField3;
            deserializedPropertyDescriptor2 = deserializedPropertyDescriptor;
            property = property;
            propertyGetterDescriptorImpl = null;
        }
        if (Flags.A.d(iY).booleanValue()) {
            if (proto.u0()) {
                iB = proto.g0();
            }
            int i9 = iB;
            Boolean boolD12 = Flags.K.d(i9);
            Intrinsics.i(boolD12, "get(...)");
            boolean zBooleanValue11 = boolD12.booleanValue();
            Boolean boolD13 = Flags.L.d(i9);
            Intrinsics.i(boolD13, "get(...)");
            boolean zBooleanValue12 = boolD13.booleanValue();
            Boolean boolD14 = Flags.M.d(i9);
            Intrinsics.i(boolD14, "get(...)");
            boolean zBooleanValue13 = boolD14.booleanValue();
            AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.PROPERTY_SETTER;
            Annotations annotationsJ3 = j(property, i9, annotatedCallableKind);
            if (zBooleanValue11) {
                ProtoEnumFlags protoEnumFlags3 = ProtoEnumFlags.f51966a;
                PropertySetterDescriptorImpl propertySetterDescriptorImpl = new PropertySetterDescriptorImpl(deserializedPropertyDescriptor2, annotationsJ3, protoEnumFlags3.b((ProtoBuf.Modality) flagField.d(i9)), ProtoEnumFlagsUtilsKt.a(protoEnumFlags3, (ProtoBuf.Visibility) flagField2.d(i9)), !zBooleanValue11, zBooleanValue12, zBooleanValue13, deserializedPropertyDescriptor2.getKind(), null, SourceElement.f49767a);
                propertySetterDescriptorImpl.M0((ValueParameterDescriptor) CollectionsKt___CollectionsKt.E0(DeserializationContext.b(deserializationContextB, propertySetterDescriptorImpl, kotlin.collections.f.k(), null, null, null, null, 60, null).f().B(kotlin.collections.e.e(proto.h0()), property, annotatedCallableKind)));
                propertySetterDescriptorImplE = propertySetterDescriptorImpl;
            } else {
                propertySetterDescriptorImplE = DescriptorFactory.e(deserializedPropertyDescriptor2, annotationsJ3, Annotations.f49796c0.b());
                Intrinsics.g(propertySetterDescriptorImplE);
            }
        } else {
            propertySetterDescriptorImplE = null;
        }
        if (Flags.D.d(iY).booleanValue()) {
            deserializedPropertyDescriptor2.H0(new e(this, property, deserializedPropertyDescriptor2));
        }
        DeclarationDescriptor declarationDescriptorE2 = this.f51950a.e();
        ClassDescriptor classDescriptor = declarationDescriptorE2 instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorE2 : null;
        if ((classDescriptor != null ? classDescriptor.getKind() : null) == ClassKind.ANNOTATION_CLASS) {
            deserializedPropertyDescriptor2.H0(new f(this, property, deserializedPropertyDescriptor2));
        }
        deserializedPropertyDescriptor2.R0(propertyGetterDescriptorImpl, propertySetterDescriptorImplE, new FieldDescriptorImpl(m(property, false), deserializedPropertyDescriptor2), new FieldDescriptorImpl(m(property, true), deserializedPropertyDescriptor2));
        return deserializedPropertyDescriptor2;
    }

    public final TypeAliasDescriptor z(ProtoBuf.TypeAlias proto) {
        Intrinsics.j(proto, "proto");
        Annotations.Companion companion = Annotations.f49796c0;
        List listO = proto.O();
        Intrinsics.i(listO, "getAnnotationList(...)");
        List<ProtoBuf.Annotation> list = listO;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
        for (ProtoBuf.Annotation annotation : list) {
            AnnotationDeserializer annotationDeserializer = this.f51951b;
            Intrinsics.g(annotation);
            arrayList.add(annotationDeserializer.a(annotation, this.f51950a.g()));
        }
        DeserializedTypeAliasDescriptor deserializedTypeAliasDescriptor = new DeserializedTypeAliasDescriptor(this.f51950a.h(), this.f51950a.e(), companion.a(arrayList), NameResolverUtilKt.b(this.f51950a.g(), proto.U()), ProtoEnumFlagsUtilsKt.a(ProtoEnumFlags.f51966a, (ProtoBuf.Visibility) Flags.f51239d.d(proto.T())), proto, this.f51950a.g(), this.f51950a.j(), this.f51950a.k(), this.f51950a.d());
        DeserializationContext deserializationContext = this.f51950a;
        List listX = proto.X();
        Intrinsics.i(listX, "getTypeParameterList(...)");
        DeserializationContext deserializationContextB = DeserializationContext.b(deserializationContext, deserializedTypeAliasDescriptor, listX, null, null, null, null, 60, null);
        deserializedTypeAliasDescriptor.R0(deserializationContextB.i().m(), deserializationContextB.i().o(ProtoTypeTableUtilKt.r(proto, this.f51950a.j()), false), deserializationContextB.i().o(ProtoTypeTableUtilKt.e(proto, this.f51950a.j()), false));
        return deserializedTypeAliasDescriptor;
    }
}
