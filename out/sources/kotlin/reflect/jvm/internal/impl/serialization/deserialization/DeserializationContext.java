package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionSpecificBehaviorKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes7.dex */
public final class DeserializationContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DeserializationComponents f51922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NameResolver f51923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DeclarationDescriptor f51924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TypeTable f51925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final VersionRequirementTable f51926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final BinaryVersion f51927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final DeserializedContainerSource f51928g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TypeDeserializer f51929h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MemberDeserializer f51930i;

    public DeserializationContext(DeserializationComponents components, NameResolver nameResolver, DeclarationDescriptor containingDeclaration, TypeTable typeTable, VersionRequirementTable versionRequirementTable, BinaryVersion metadataVersion, DeserializedContainerSource deserializedContainerSource, TypeDeserializer typeDeserializer, List typeParameters) {
        String strA;
        Intrinsics.j(components, "components");
        Intrinsics.j(nameResolver, "nameResolver");
        Intrinsics.j(containingDeclaration, "containingDeclaration");
        Intrinsics.j(typeTable, "typeTable");
        Intrinsics.j(versionRequirementTable, "versionRequirementTable");
        Intrinsics.j(metadataVersion, "metadataVersion");
        Intrinsics.j(typeParameters, "typeParameters");
        this.f51922a = components;
        this.f51923b = nameResolver;
        this.f51924c = containingDeclaration;
        this.f51925d = typeTable;
        this.f51926e = versionRequirementTable;
        this.f51927f = metadataVersion;
        this.f51928g = deserializedContainerSource;
        this.f51929h = new TypeDeserializer(this, typeDeserializer, typeParameters, "Deserializer for \"" + containingDeclaration.getName() + '\"', (deserializedContainerSource == null || (strA = deserializedContainerSource.a()) == null) ? "[container not found]" : strA);
        this.f51930i = new MemberDeserializer(this);
    }

    public static /* synthetic */ DeserializationContext b(DeserializationContext deserializationContext, DeclarationDescriptor declarationDescriptor, List list, NameResolver nameResolver, TypeTable typeTable, VersionRequirementTable versionRequirementTable, BinaryVersion binaryVersion, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            nameResolver = deserializationContext.f51923b;
        }
        NameResolver nameResolver2 = nameResolver;
        if ((i7 & 8) != 0) {
            typeTable = deserializationContext.f51925d;
        }
        TypeTable typeTable2 = typeTable;
        if ((i7 & 16) != 0) {
            versionRequirementTable = deserializationContext.f51926e;
        }
        VersionRequirementTable versionRequirementTable2 = versionRequirementTable;
        if ((i7 & 32) != 0) {
            binaryVersion = deserializationContext.f51927f;
        }
        return deserializationContext.a(declarationDescriptor, list, nameResolver2, typeTable2, versionRequirementTable2, binaryVersion);
    }

    public final DeserializationContext a(DeclarationDescriptor descriptor, List typeParameterProtos, NameResolver nameResolver, TypeTable typeTable, VersionRequirementTable versionRequirementTable, BinaryVersion metadataVersion) {
        Intrinsics.j(descriptor, "descriptor");
        Intrinsics.j(typeParameterProtos, "typeParameterProtos");
        Intrinsics.j(nameResolver, "nameResolver");
        Intrinsics.j(typeTable, "typeTable");
        VersionRequirementTable versionRequirementTable2 = versionRequirementTable;
        Intrinsics.j(versionRequirementTable2, "versionRequirementTable");
        Intrinsics.j(metadataVersion, "metadataVersion");
        DeserializationComponents deserializationComponents = this.f51922a;
        if (!VersionSpecificBehaviorKt.b(metadataVersion)) {
            versionRequirementTable2 = this.f51926e;
        }
        return new DeserializationContext(deserializationComponents, nameResolver, descriptor, typeTable, versionRequirementTable2, metadataVersion, this.f51928g, this.f51929h, typeParameterProtos);
    }

    public final DeserializationComponents c() {
        return this.f51922a;
    }

    public final DeserializedContainerSource d() {
        return this.f51928g;
    }

    public final DeclarationDescriptor e() {
        return this.f51924c;
    }

    public final MemberDeserializer f() {
        return this.f51930i;
    }

    public final NameResolver g() {
        return this.f51923b;
    }

    public final StorageManager h() {
        return this.f51922a.u();
    }

    public final TypeDeserializer i() {
        return this.f51929h;
    }

    public final TypeTable j() {
        return this.f51925d;
    }

    public final VersionRequirementTable k() {
        return this.f51926e;
    }
}
