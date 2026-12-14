package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolver;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.DefaultTypeAttributeTranslator;
import kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker;

/* JADX INFO: loaded from: classes7.dex */
public final class DeserializationComponents {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StorageManager f51900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ModuleDescriptor f51901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DeserializationConfiguration f51902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ClassDataFinder f51903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AnnotationAndConstantLoader f51904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final PackageFragmentProvider f51905f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final LocalClassifierTypeSettings f51906g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ErrorReporter f51907h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final LookupTracker f51908i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final FlexibleTypeDeserializer f51909j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Iterable f51910k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final NotFoundClasses f51911l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ContractDeserializer f51912m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AdditionalClassPartsProvider f51913n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final PlatformDependentDeclarationFilter f51914o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ExtensionRegistryLite f51915p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final NewKotlinTypeChecker f51916q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final SamConversionResolver f51917r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List f51918s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final EnumEntriesDeserializationSupport f51919t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ClassDeserializer f51920u;

    public DeserializationComponents(StorageManager storageManager, ModuleDescriptor moduleDescriptor, DeserializationConfiguration configuration, ClassDataFinder classDataFinder, AnnotationAndConstantLoader annotationAndConstantLoader, PackageFragmentProvider packageFragmentProvider, LocalClassifierTypeSettings localClassifierTypeSettings, ErrorReporter errorReporter, LookupTracker lookupTracker, FlexibleTypeDeserializer flexibleTypeDeserializer, Iterable fictitiousClassDescriptorFactories, NotFoundClasses notFoundClasses, ContractDeserializer contractDeserializer, AdditionalClassPartsProvider additionalClassPartsProvider, PlatformDependentDeclarationFilter platformDependentDeclarationFilter, ExtensionRegistryLite extensionRegistryLite, NewKotlinTypeChecker kotlinTypeChecker, SamConversionResolver samConversionResolver, List typeAttributeTranslators, EnumEntriesDeserializationSupport enumEntriesDeserializationSupport) {
        Intrinsics.j(storageManager, "storageManager");
        Intrinsics.j(moduleDescriptor, "moduleDescriptor");
        Intrinsics.j(configuration, "configuration");
        Intrinsics.j(classDataFinder, "classDataFinder");
        Intrinsics.j(annotationAndConstantLoader, "annotationAndConstantLoader");
        Intrinsics.j(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.j(localClassifierTypeSettings, "localClassifierTypeSettings");
        Intrinsics.j(errorReporter, "errorReporter");
        Intrinsics.j(lookupTracker, "lookupTracker");
        Intrinsics.j(flexibleTypeDeserializer, "flexibleTypeDeserializer");
        Intrinsics.j(fictitiousClassDescriptorFactories, "fictitiousClassDescriptorFactories");
        Intrinsics.j(notFoundClasses, "notFoundClasses");
        Intrinsics.j(contractDeserializer, "contractDeserializer");
        Intrinsics.j(additionalClassPartsProvider, "additionalClassPartsProvider");
        Intrinsics.j(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.j(extensionRegistryLite, "extensionRegistryLite");
        Intrinsics.j(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics.j(samConversionResolver, "samConversionResolver");
        Intrinsics.j(typeAttributeTranslators, "typeAttributeTranslators");
        Intrinsics.j(enumEntriesDeserializationSupport, "enumEntriesDeserializationSupport");
        this.f51900a = storageManager;
        this.f51901b = moduleDescriptor;
        this.f51902c = configuration;
        this.f51903d = classDataFinder;
        this.f51904e = annotationAndConstantLoader;
        this.f51905f = packageFragmentProvider;
        this.f51906g = localClassifierTypeSettings;
        this.f51907h = errorReporter;
        this.f51908i = lookupTracker;
        this.f51909j = flexibleTypeDeserializer;
        this.f51910k = fictitiousClassDescriptorFactories;
        this.f51911l = notFoundClasses;
        this.f51912m = contractDeserializer;
        this.f51913n = additionalClassPartsProvider;
        this.f51914o = platformDependentDeclarationFilter;
        this.f51915p = extensionRegistryLite;
        this.f51916q = kotlinTypeChecker;
        this.f51917r = samConversionResolver;
        this.f51918s = typeAttributeTranslators;
        this.f51919t = enumEntriesDeserializationSupport;
        this.f51920u = new ClassDeserializer(this);
    }

    public final DeserializationContext a(PackageFragmentDescriptor descriptor, NameResolver nameResolver, TypeTable typeTable, VersionRequirementTable versionRequirementTable, BinaryVersion metadataVersion, DeserializedContainerSource deserializedContainerSource) {
        Intrinsics.j(descriptor, "descriptor");
        Intrinsics.j(nameResolver, "nameResolver");
        Intrinsics.j(typeTable, "typeTable");
        Intrinsics.j(versionRequirementTable, "versionRequirementTable");
        Intrinsics.j(metadataVersion, "metadataVersion");
        return new DeserializationContext(this, nameResolver, descriptor, typeTable, versionRequirementTable, metadataVersion, deserializedContainerSource, null, kotlin.collections.f.k());
    }

    public final ClassDescriptor b(ClassId classId) {
        Intrinsics.j(classId, "classId");
        return ClassDeserializer.f(this.f51920u, classId, null, 2, null);
    }

    public final AdditionalClassPartsProvider c() {
        return this.f51913n;
    }

    public final AnnotationAndConstantLoader d() {
        return this.f51904e;
    }

    public final ClassDataFinder e() {
        return this.f51903d;
    }

    public final ClassDeserializer f() {
        return this.f51920u;
    }

    public final DeserializationConfiguration g() {
        return this.f51902c;
    }

    public final ContractDeserializer h() {
        return this.f51912m;
    }

    public final EnumEntriesDeserializationSupport i() {
        return this.f51919t;
    }

    public final ErrorReporter j() {
        return this.f51907h;
    }

    public final ExtensionRegistryLite k() {
        return this.f51915p;
    }

    public final Iterable l() {
        return this.f51910k;
    }

    public final FlexibleTypeDeserializer m() {
        return this.f51909j;
    }

    public final NewKotlinTypeChecker n() {
        return this.f51916q;
    }

    public final LocalClassifierTypeSettings o() {
        return this.f51906g;
    }

    public final LookupTracker p() {
        return this.f51908i;
    }

    public final ModuleDescriptor q() {
        return this.f51901b;
    }

    public final NotFoundClasses r() {
        return this.f51911l;
    }

    public final PackageFragmentProvider s() {
        return this.f51905f;
    }

    public final PlatformDependentDeclarationFilter t() {
        return this.f51914o;
    }

    public final StorageManager u() {
        return this.f51900a;
    }

    public final List v() {
        return this.f51918s;
    }

    public /* synthetic */ DeserializationComponents(StorageManager storageManager, ModuleDescriptor moduleDescriptor, DeserializationConfiguration deserializationConfiguration, ClassDataFinder classDataFinder, AnnotationAndConstantLoader annotationAndConstantLoader, PackageFragmentProvider packageFragmentProvider, LocalClassifierTypeSettings localClassifierTypeSettings, ErrorReporter errorReporter, LookupTracker lookupTracker, FlexibleTypeDeserializer flexibleTypeDeserializer, Iterable iterable, NotFoundClasses notFoundClasses, ContractDeserializer contractDeserializer, AdditionalClassPartsProvider additionalClassPartsProvider, PlatformDependentDeclarationFilter platformDependentDeclarationFilter, ExtensionRegistryLite extensionRegistryLite, NewKotlinTypeChecker newKotlinTypeChecker, SamConversionResolver samConversionResolver, List list, EnumEntriesDeserializationSupport enumEntriesDeserializationSupport, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(storageManager, moduleDescriptor, deserializationConfiguration, classDataFinder, annotationAndConstantLoader, packageFragmentProvider, localClassifierTypeSettings, errorReporter, lookupTracker, flexibleTypeDeserializer, iterable, notFoundClasses, contractDeserializer, (i7 & 8192) != 0 ? AdditionalClassPartsProvider.None.f49816a : additionalClassPartsProvider, (i7 & 16384) != 0 ? PlatformDependentDeclarationFilter.All.f49817a : platformDependentDeclarationFilter, extensionRegistryLite, (65536 & i7) != 0 ? NewKotlinTypeChecker.f52323b.a() : newKotlinTypeChecker, samConversionResolver, (262144 & i7) != 0 ? kotlin.collections.e.e(DefaultTypeAttributeTranslator.f52201a) : list, (i7 & 524288) != 0 ? EnumEntriesDeserializationSupport.Default.f51939a : enumEntriesDeserializationSupport);
    }
}
