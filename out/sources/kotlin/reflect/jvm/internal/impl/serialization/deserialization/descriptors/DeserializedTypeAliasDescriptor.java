package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes7.dex */
public final class DeserializedTypeAliasDescriptor extends AbstractTypeAliasDescriptor implements DeserializedMemberDescriptor {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final ProtoBuf.TypeAlias f52063o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final NameResolver f52064p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final TypeTable f52065q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final VersionRequirementTable f52066r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final DeserializedContainerSource f52067s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private SimpleType f52068t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private SimpleType f52069u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private List f52070v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private SimpleType f52071w0;

    /* JADX WARN: Illegal instructions before constructor call */
    public DeserializedTypeAliasDescriptor(StorageManager storageManager, DeclarationDescriptor containingDeclaration, Annotations annotations, Name name, DescriptorVisibility visibility, ProtoBuf.TypeAlias proto, NameResolver nameResolver, TypeTable typeTable, VersionRequirementTable versionRequirementTable, DeserializedContainerSource deserializedContainerSource) {
        Intrinsics.j(storageManager, "storageManager");
        Intrinsics.j(containingDeclaration, "containingDeclaration");
        Intrinsics.j(annotations, "annotations");
        Intrinsics.j(name, "name");
        Intrinsics.j(visibility, "visibility");
        Intrinsics.j(proto, "proto");
        Intrinsics.j(nameResolver, "nameResolver");
        Intrinsics.j(typeTable, "typeTable");
        Intrinsics.j(versionRequirementTable, "versionRequirementTable");
        SourceElement NO_SOURCE = SourceElement.f49767a;
        Intrinsics.i(NO_SOURCE, "NO_SOURCE");
        super(storageManager, containingDeclaration, annotations, name, NO_SOURCE, visibility);
        this.f52063o0 = proto;
        this.f52064p0 = nameResolver;
        this.f52065q0 = typeTable;
        this.f52066r0 = versionRequirementTable;
        this.f52067s0 = deserializedContainerSource;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor
    protected List M0() {
        List list = this.f52070v0;
        if (list != null) {
            return list;
        }
        Intrinsics.B("typeConstructorParameters");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public ProtoBuf.TypeAlias H() {
        return this.f52063o0;
    }

    public VersionRequirementTable Q0() {
        return this.f52066r0;
    }

    public final void R0(List declaredTypeParameters, SimpleType underlyingType, SimpleType expandedType) {
        Intrinsics.j(declaredTypeParameters, "declaredTypeParameters");
        Intrinsics.j(underlyingType, "underlyingType");
        Intrinsics.j(expandedType, "expandedType");
        N0(declaredTypeParameters);
        this.f52068t0 = underlyingType;
        this.f52069u0 = expandedType;
        this.f52070v0 = TypeParameterUtilsKt.g(this);
        this.f52071w0 = H0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public TypeAliasDescriptor c(TypeSubstitutor substitutor) {
        Intrinsics.j(substitutor, "substitutor");
        if (substitutor.k()) {
            return this;
        }
        StorageManager storageManagerA0 = a0();
        DeclarationDescriptor declarationDescriptorB = b();
        Intrinsics.i(declarationDescriptorB, "getContainingDeclaration(...)");
        Annotations annotations = getAnnotations();
        Intrinsics.i(annotations, "<get-annotations>(...)");
        Name name = getName();
        Intrinsics.i(name, "getName(...)");
        DeserializedTypeAliasDescriptor deserializedTypeAliasDescriptor = new DeserializedTypeAliasDescriptor(storageManagerA0, declarationDescriptorB, annotations, name, getVisibility(), H(), X(), x(), Q0(), Y());
        List listQ = q();
        SimpleType simpleTypeW0 = w0();
        Variance variance = Variance.INVARIANT;
        KotlinType kotlinTypeN = substitutor.n(simpleTypeW0, variance);
        Intrinsics.i(kotlinTypeN, "safeSubstitute(...)");
        SimpleType simpleTypeA = TypeSubstitutionKt.a(kotlinTypeN);
        KotlinType kotlinTypeN2 = substitutor.n(W(), variance);
        Intrinsics.i(kotlinTypeN2, "safeSubstitute(...)");
        deserializedTypeAliasDescriptor.R0(listQ, simpleTypeA, TypeSubstitutionKt.a(kotlinTypeN2));
        return deserializedTypeAliasDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor
    public SimpleType W() {
        SimpleType simpleType = this.f52069u0;
        if (simpleType != null) {
            return simpleType;
        }
        Intrinsics.B("expandedType");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor
    public NameResolver X() {
        return this.f52064p0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor
    public DeserializedContainerSource Y() {
        return this.f52067s0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor
    public ClassDescriptor i() {
        if (KotlinTypeKt.a(W())) {
            return null;
        }
        ClassifierDescriptor classifierDescriptorC = W().H0().c();
        if (classifierDescriptorC instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorC;
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    public SimpleType p() {
        SimpleType simpleType = this.f52071w0;
        if (simpleType != null) {
            return simpleType;
        }
        Intrinsics.B("defaultTypeImpl");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor
    public SimpleType w0() {
        SimpleType simpleType = this.f52068t0;
        if (simpleType != null) {
            return simpleType;
        }
        Intrinsics.B("underlyingType");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor
    public TypeTable x() {
        return this.f52065q0;
    }
}
