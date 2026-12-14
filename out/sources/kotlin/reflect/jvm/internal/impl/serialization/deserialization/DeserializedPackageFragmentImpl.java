package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolverImpl;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPackageMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nDeserializedPackageFragmentImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedPackageFragmentImpl.kt\norg/jetbrains/kotlin/serialization/deserialization/DeserializedPackageFragmentImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,63:1\n774#2:64\n865#2,2:65\n1557#2:67\n1628#2,3:68\n*S KotlinDebug\n*F\n+ 1 DeserializedPackageFragmentImpl.kt\norg/jetbrains/kotlin/serialization/deserialization/DeserializedPackageFragmentImpl\n*L\n54#1:64\n54#1:65,2\n56#1:67\n56#1:68,3\n*E\n"})
public abstract class DeserializedPackageFragmentImpl extends DeserializedPackageFragment {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final BinaryVersion f51933l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final DeserializedContainerSource f51934m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final NameResolverImpl f51935n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final ProtoBasedClassDataFinder f51936o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private ProtoBuf.PackageFragment f51937p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private MemberScope f51938q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedPackageFragmentImpl(FqName fqName, StorageManager storageManager, ModuleDescriptor module, ProtoBuf.PackageFragment proto, BinaryVersion metadataVersion, DeserializedContainerSource deserializedContainerSource) {
        super(fqName, storageManager, module);
        Intrinsics.j(fqName, "fqName");
        Intrinsics.j(storageManager, "storageManager");
        Intrinsics.j(module, "module");
        Intrinsics.j(proto, "proto");
        Intrinsics.j(metadataVersion, "metadataVersion");
        this.f51933l0 = metadataVersion;
        this.f51934m0 = deserializedContainerSource;
        ProtoBuf.StringTable stringTableM = proto.M();
        Intrinsics.i(stringTableM, "getStrings(...)");
        ProtoBuf.QualifiedNameTable qualifiedNameTableL = proto.L();
        Intrinsics.i(qualifiedNameTableL, "getQualifiedNames(...)");
        NameResolverImpl nameResolverImpl = new NameResolverImpl(stringTableM, qualifiedNameTableL);
        this.f51935n0 = nameResolverImpl;
        this.f51936o0 = new ProtoBasedClassDataFinder(proto, nameResolverImpl, metadataVersion, new c(this));
        this.f51937p0 = proto;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SourceElement J0(DeserializedPackageFragmentImpl this$0, ClassId it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        DeserializedContainerSource deserializedContainerSource = this$0.f51934m0;
        if (deserializedContainerSource != null) {
            return deserializedContainerSource;
        }
        SourceElement NO_SOURCE = SourceElement.f49767a;
        Intrinsics.i(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection L0(DeserializedPackageFragmentImpl this$0) {
        Intrinsics.j(this$0, "this$0");
        Collection collectionB = this$0.E0().b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionB) {
            ClassId classId = (ClassId) obj;
            if (!classId.j() && !ClassDeserializer.f51891c.a().contains(classId)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ClassId) it.next()).h());
        }
        return arrayList2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedPackageFragment
    public void G0(DeserializationComponents components) {
        Intrinsics.j(components, "components");
        ProtoBuf.PackageFragment packageFragment = this.f51937p0;
        if (packageFragment == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize".toString());
        }
        this.f51937p0 = null;
        ProtoBuf.Package packageK = packageFragment.K();
        Intrinsics.i(packageK, "getPackage(...)");
        this.f51938q0 = new DeserializedPackageMemberScope(this, packageK, this.f51935n0, this.f51933l0, this.f51934m0, components, "scope of " + this, new d(this));
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedPackageFragment
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public ProtoBasedClassDataFinder E0() {
        return this.f51936o0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor
    public MemberScope o() {
        MemberScope memberScope = this.f51938q0;
        if (memberScope != null) {
            return memberScope;
        }
        Intrinsics.B("_memberScope");
        return null;
    }
}
