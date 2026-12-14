package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nDeserializedPackageMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedPackageMemberScope.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedPackageMemberScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,81:1\n1368#2:82\n1454#2,5:83\n1755#2,3:88\n*S KotlinDebug\n*F\n+ 1 DeserializedPackageMemberScope.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedPackageMemberScope\n*L\n55#1:82\n55#1:83,5\n58#1:88,3\n*E\n"})
public class DeserializedPackageMemberScope extends DeserializedMemberScope {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final PackageFragmentDescriptor f52060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f52061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final FqName f52062i;

    public DeserializedPackageMemberScope(PackageFragmentDescriptor packageDescriptor, ProtoBuf.Package proto, NameResolver nameResolver, BinaryVersion metadataVersion, DeserializedContainerSource deserializedContainerSource, DeserializationComponents components, String debugName, Function0 classNames) {
        Intrinsics.j(packageDescriptor, "packageDescriptor");
        Intrinsics.j(proto, "proto");
        Intrinsics.j(nameResolver, "nameResolver");
        Intrinsics.j(metadataVersion, "metadataVersion");
        Intrinsics.j(components, "components");
        Intrinsics.j(debugName, "debugName");
        Intrinsics.j(classNames, "classNames");
        ProtoBuf.TypeTable typeTableT = proto.T();
        Intrinsics.i(typeTableT, "getTypeTable(...)");
        TypeTable typeTable = new TypeTable(typeTableT);
        VersionRequirementTable.Companion companion = VersionRequirementTable.f51269b;
        ProtoBuf.VersionRequirementTable versionRequirementTableU = proto.U();
        Intrinsics.i(versionRequirementTableU, "getVersionRequirementTable(...)");
        DeserializationContext deserializationContextA = components.a(packageDescriptor, nameResolver, typeTable, companion.a(versionRequirementTableU), metadataVersion, deserializedContainerSource);
        List listM = proto.M();
        Intrinsics.i(listM, "getFunctionList(...)");
        List listP = proto.P();
        Intrinsics.i(listP, "getPropertyList(...)");
        List listS = proto.S();
        Intrinsics.i(listS, "getTypeAliasList(...)");
        super(deserializationContextA, listM, listP, listS, classNames);
        this.f52060g = packageDescriptor;
        this.f52061h = debugName;
        this.f52062i = packageDescriptor.d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public List g(DescriptorKindFilter kindFilter, Function1 nameFilter) {
        Intrinsics.j(kindFilter, "kindFilter");
        Intrinsics.j(nameFilter, "nameFilter");
        Collection collectionM = m(kindFilter, nameFilter, NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
        Iterable iterableL = s().c().l();
        ArrayList arrayList = new ArrayList();
        Iterator it = iterableL.iterator();
        while (it.hasNext()) {
            kotlin.collections.k.A(arrayList, ((ClassDescriptorFactory) it.next()).c(this.f52062i));
        }
        return CollectionsKt___CollectionsKt.A0(collectionM, arrayList);
    }

    public void C(Name name, LookupLocation location) {
        Intrinsics.j(name, "name");
        Intrinsics.j(location, "location");
        UtilsKt.b(s().c().p(), location, this.f52060g, name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public ClassifierDescriptor f(Name name, LookupLocation location) {
        Intrinsics.j(name, "name");
        Intrinsics.j(location, "location");
        C(name, location);
        return super.f(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    protected void j(Collection result, Function1 nameFilter) {
        Intrinsics.j(result, "result");
        Intrinsics.j(nameFilter, "nameFilter");
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    protected ClassId p(Name name) {
        Intrinsics.j(name, "name");
        return new ClassId(this.f52062i, name);
    }

    public String toString() {
        return this.f52061h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    protected Set v() {
        return kotlin.collections.x.e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    protected Set w() {
        return kotlin.collections.x.e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    protected Set x() {
        return kotlin.collections.x.e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    protected boolean z(Name name) {
        Intrinsics.j(name, "name");
        if (!super.z(name)) {
            Iterable iterableL = s().c().l();
            if (!(iterableL instanceof Collection) || !((Collection) iterableL).isEmpty()) {
                Iterator it = iterableL.iterator();
                while (it.hasNext()) {
                    if (((ClassDescriptorFactory) it.next()).a(this.f52062i, name)) {
                    }
                }
            }
            return false;
        }
        return true;
    }
}
