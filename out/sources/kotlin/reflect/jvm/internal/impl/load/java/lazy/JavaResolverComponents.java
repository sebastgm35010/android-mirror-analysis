package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassesTracker;
import kotlin.reflect.jvm.internal.impl.load.java.JavaModuleAnnotationsProvider;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeEnhancementState;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaPropertyInitializerEvaluator;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElementFactory;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import kotlin.reflect.jvm.internal.impl.load.kotlin.PackagePartProvider;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolver;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker;

/* JADX INFO: loaded from: classes7.dex */
public final class JavaResolverComponents {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StorageManager f50321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JavaClassFinder f50322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final KotlinClassFinder f50323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final DeserializedDescriptorResolver f50324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SignaturePropagator f50325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ErrorReporter f50326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final JavaResolverCache f50327g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final JavaPropertyInitializerEvaluator f50328h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final SamConversionResolver f50329i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final JavaSourceElementFactory f50330j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ModuleClassResolver f50331k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PackagePartProvider f50332l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final SupertypeLoopChecker f50333m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final LookupTracker f50334n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ModuleDescriptor f50335o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ReflectionTypes f50336p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AnnotationTypeQualifierResolver f50337q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final SignatureEnhancement f50338r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final JavaClassesTracker f50339s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final JavaResolverSettings f50340t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final NewKotlinTypeChecker f50341u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final JavaTypeEnhancementState f50342v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final JavaModuleAnnotationsProvider f50343w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final SyntheticJavaPartsProvider f50344x;

    public JavaResolverComponents(StorageManager storageManager, JavaClassFinder finder, KotlinClassFinder kotlinClassFinder, DeserializedDescriptorResolver deserializedDescriptorResolver, SignaturePropagator signaturePropagator, ErrorReporter errorReporter, JavaResolverCache javaResolverCache, JavaPropertyInitializerEvaluator javaPropertyInitializerEvaluator, SamConversionResolver samConversionResolver, JavaSourceElementFactory sourceElementFactory, ModuleClassResolver moduleClassResolver, PackagePartProvider packagePartProvider, SupertypeLoopChecker supertypeLoopChecker, LookupTracker lookupTracker, ModuleDescriptor module, ReflectionTypes reflectionTypes, AnnotationTypeQualifierResolver annotationTypeQualifierResolver, SignatureEnhancement signatureEnhancement, JavaClassesTracker javaClassesTracker, JavaResolverSettings settings, NewKotlinTypeChecker kotlinTypeChecker, JavaTypeEnhancementState javaTypeEnhancementState, JavaModuleAnnotationsProvider javaModuleResolver, SyntheticJavaPartsProvider syntheticPartsProvider) {
        Intrinsics.j(storageManager, "storageManager");
        Intrinsics.j(finder, "finder");
        Intrinsics.j(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics.j(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        Intrinsics.j(signaturePropagator, "signaturePropagator");
        Intrinsics.j(errorReporter, "errorReporter");
        Intrinsics.j(javaResolverCache, "javaResolverCache");
        Intrinsics.j(javaPropertyInitializerEvaluator, "javaPropertyInitializerEvaluator");
        Intrinsics.j(samConversionResolver, "samConversionResolver");
        Intrinsics.j(sourceElementFactory, "sourceElementFactory");
        Intrinsics.j(moduleClassResolver, "moduleClassResolver");
        Intrinsics.j(packagePartProvider, "packagePartProvider");
        Intrinsics.j(supertypeLoopChecker, "supertypeLoopChecker");
        Intrinsics.j(lookupTracker, "lookupTracker");
        Intrinsics.j(module, "module");
        Intrinsics.j(reflectionTypes, "reflectionTypes");
        Intrinsics.j(annotationTypeQualifierResolver, "annotationTypeQualifierResolver");
        Intrinsics.j(signatureEnhancement, "signatureEnhancement");
        Intrinsics.j(javaClassesTracker, "javaClassesTracker");
        Intrinsics.j(settings, "settings");
        Intrinsics.j(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics.j(javaTypeEnhancementState, "javaTypeEnhancementState");
        Intrinsics.j(javaModuleResolver, "javaModuleResolver");
        Intrinsics.j(syntheticPartsProvider, "syntheticPartsProvider");
        this.f50321a = storageManager;
        this.f50322b = finder;
        this.f50323c = kotlinClassFinder;
        this.f50324d = deserializedDescriptorResolver;
        this.f50325e = signaturePropagator;
        this.f50326f = errorReporter;
        this.f50327g = javaResolverCache;
        this.f50328h = javaPropertyInitializerEvaluator;
        this.f50329i = samConversionResolver;
        this.f50330j = sourceElementFactory;
        this.f50331k = moduleClassResolver;
        this.f50332l = packagePartProvider;
        this.f50333m = supertypeLoopChecker;
        this.f50334n = lookupTracker;
        this.f50335o = module;
        this.f50336p = reflectionTypes;
        this.f50337q = annotationTypeQualifierResolver;
        this.f50338r = signatureEnhancement;
        this.f50339s = javaClassesTracker;
        this.f50340t = settings;
        this.f50341u = kotlinTypeChecker;
        this.f50342v = javaTypeEnhancementState;
        this.f50343w = javaModuleResolver;
        this.f50344x = syntheticPartsProvider;
    }

    public final AnnotationTypeQualifierResolver a() {
        return this.f50337q;
    }

    public final DeserializedDescriptorResolver b() {
        return this.f50324d;
    }

    public final ErrorReporter c() {
        return this.f50326f;
    }

    public final JavaClassFinder d() {
        return this.f50322b;
    }

    public final JavaClassesTracker e() {
        return this.f50339s;
    }

    public final JavaModuleAnnotationsProvider f() {
        return this.f50343w;
    }

    public final JavaPropertyInitializerEvaluator g() {
        return this.f50328h;
    }

    public final JavaResolverCache h() {
        return this.f50327g;
    }

    public final JavaTypeEnhancementState i() {
        return this.f50342v;
    }

    public final KotlinClassFinder j() {
        return this.f50323c;
    }

    public final NewKotlinTypeChecker k() {
        return this.f50341u;
    }

    public final LookupTracker l() {
        return this.f50334n;
    }

    public final ModuleDescriptor m() {
        return this.f50335o;
    }

    public final ModuleClassResolver n() {
        return this.f50331k;
    }

    public final PackagePartProvider o() {
        return this.f50332l;
    }

    public final ReflectionTypes p() {
        return this.f50336p;
    }

    public final JavaResolverSettings q() {
        return this.f50340t;
    }

    public final SignatureEnhancement r() {
        return this.f50338r;
    }

    public final SignaturePropagator s() {
        return this.f50325e;
    }

    public final JavaSourceElementFactory t() {
        return this.f50330j;
    }

    public final StorageManager u() {
        return this.f50321a;
    }

    public final SupertypeLoopChecker v() {
        return this.f50333m;
    }

    public final SyntheticJavaPartsProvider w() {
        return this.f50344x;
    }

    public final JavaResolverComponents x(JavaResolverCache javaResolverCache) {
        Intrinsics.j(javaResolverCache, "javaResolverCache");
        return new JavaResolverComponents(this.f50321a, this.f50322b, this.f50323c, this.f50324d, this.f50325e, this.f50326f, javaResolverCache, this.f50328h, this.f50329i, this.f50330j, this.f50331k, this.f50332l, this.f50333m, this.f50334n, this.f50335o, this.f50336p, this.f50337q, this.f50338r, this.f50339s, this.f50340t, this.f50341u, this.f50342v, this.f50343w, null, 8388608, null);
    }

    public /* synthetic */ JavaResolverComponents(StorageManager storageManager, JavaClassFinder javaClassFinder, KotlinClassFinder kotlinClassFinder, DeserializedDescriptorResolver deserializedDescriptorResolver, SignaturePropagator signaturePropagator, ErrorReporter errorReporter, JavaResolverCache javaResolverCache, JavaPropertyInitializerEvaluator javaPropertyInitializerEvaluator, SamConversionResolver samConversionResolver, JavaSourceElementFactory javaSourceElementFactory, ModuleClassResolver moduleClassResolver, PackagePartProvider packagePartProvider, SupertypeLoopChecker supertypeLoopChecker, LookupTracker lookupTracker, ModuleDescriptor moduleDescriptor, ReflectionTypes reflectionTypes, AnnotationTypeQualifierResolver annotationTypeQualifierResolver, SignatureEnhancement signatureEnhancement, JavaClassesTracker javaClassesTracker, JavaResolverSettings javaResolverSettings, NewKotlinTypeChecker newKotlinTypeChecker, JavaTypeEnhancementState javaTypeEnhancementState, JavaModuleAnnotationsProvider javaModuleAnnotationsProvider, SyntheticJavaPartsProvider syntheticJavaPartsProvider, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(storageManager, javaClassFinder, kotlinClassFinder, deserializedDescriptorResolver, signaturePropagator, errorReporter, javaResolverCache, javaPropertyInitializerEvaluator, samConversionResolver, javaSourceElementFactory, moduleClassResolver, packagePartProvider, supertypeLoopChecker, lookupTracker, moduleDescriptor, reflectionTypes, annotationTypeQualifierResolver, signatureEnhancement, javaClassesTracker, javaResolverSettings, newKotlinTypeChecker, javaTypeEnhancementState, javaModuleAnnotationsProvider, (i7 & 8388608) != 0 ? SyntheticJavaPartsProvider.f51776a.a() : syntheticJavaPartsProvider);
    }
}
