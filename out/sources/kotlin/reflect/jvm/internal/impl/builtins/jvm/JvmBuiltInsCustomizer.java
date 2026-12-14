package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import com.mapbox.api.directions.v5.DirectionsCriteria;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.x;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModalityUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilterKt;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureBuildingUtilsKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.CacheWithNotNullValues;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.utils.DFS;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nJvmBuiltInsCustomizer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmBuiltInsCustomizer.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,376:1\n1755#2,3:377\n1611#2,9:380\n1863#2:389\n1864#2:391\n1620#2:392\n1557#2:393\n1628#2,3:394\n774#2:397\n865#2:398\n1755#2,3:399\n866#2:402\n774#2:403\n865#2:404\n2632#2,3:405\n866#2:408\n1557#2:409\n1628#2,3:410\n1755#2,3:413\n1611#2,9:416\n1863#2:425\n1864#2:427\n1620#2:428\n1#3:390\n1#3:426\n*S KotlinDebug\n*F\n+ 1 JvmBuiltInsCustomizer.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer\n*L\n120#1:377,3\n136#1:380,9\n136#1:389\n136#1:391\n136#1:392\n195#1:393\n195#1:394,3\n209#1:397\n209#1:398\n214#1:399,3\n209#1:402\n317#1:403\n317#1:404\n319#1:405,3\n317#1:408\n326#1:409\n326#1:410,3\n353#1:413,3\n257#1:416,9\n257#1:425\n257#1:427\n257#1:428\n136#1:390\n257#1:426\n*E\n"})
public final class JvmBuiltInsCustomizer implements AdditionalClassPartsProvider, PlatformDependentDeclarationFilter {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f49679i = {Reflection.j(new PropertyReference1Impl(Reflection.b(JvmBuiltInsCustomizer.class), "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;")), Reflection.j(new PropertyReference1Impl(Reflection.b(JvmBuiltInsCustomizer.class), "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;")), Reflection.j(new PropertyReference1Impl(Reflection.b(JvmBuiltInsCustomizer.class), "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;"))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ModuleDescriptor f49680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JavaToKotlinClassMapper f49681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final NotNullLazyValue f49682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final KotlinType f49683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final NotNullLazyValue f49684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CacheWithNotNullValues f49685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final NotNullLazyValue f49686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final MemoizedFunctionToNotNull f49687h;

    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49688a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.DEPRECATED_LIST_METHODS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.NOT_CONSIDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.DROP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[a.VISIBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f49688a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    enum a {
        HIDDEN,
        VISIBLE,
        DEPRECATED_LIST_METHODS,
        NOT_CONSIDERED,
        DROP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.a(f());
    }

    public JvmBuiltInsCustomizer(ModuleDescriptor moduleDescriptor, StorageManager storageManager, Function0 settingsComputation) {
        Intrinsics.j(moduleDescriptor, "moduleDescriptor");
        Intrinsics.j(storageManager, "storageManager");
        Intrinsics.j(settingsComputation, "settingsComputation");
        this.f49680a = moduleDescriptor;
        this.f49681b = JavaToKotlinClassMapper.f49663a;
        this.f49682c = storageManager.e(settingsComputation);
        this.f49683d = q(storageManager);
        this.f49684e = storageManager.e(new f(this, storageManager));
        this.f49685f = storageManager.d();
        this.f49686g = storageManager.e(new g(this));
        this.f49687h = storageManager.i(new h(this));
    }

    private final a A(FunctionDescriptor functionDescriptor) {
        DeclarationDescriptor declarationDescriptorB = functionDescriptor.b();
        Intrinsics.h(declarationDescriptorB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        final String strC = MethodSignatureMappingKt.c(functionDescriptor, false, false, 3, null);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Object objB = DFS.b(kotlin.collections.e.e((ClassDescriptor) declarationDescriptorB), new n(this), new DFS.AbstractNodeHandler<ClassDescriptor, a>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$getJdkMethodStatus$2
            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.AbstractNodeHandler, kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public boolean a(ClassDescriptor javaClassDescriptor) {
                Intrinsics.j(javaClassDescriptor, "javaClassDescriptor");
                String strA = MethodSignatureBuildingUtilsKt.a(SignatureBuildingComponents.f50721a, javaClassDescriptor, strC);
                JvmBuiltInsSignatures jvmBuiltInsSignatures = JvmBuiltInsSignatures.f49694a;
                if (jvmBuiltInsSignatures.f().contains(strA)) {
                    objectRef.f49119b = JvmBuiltInsCustomizer.a.HIDDEN;
                } else if (jvmBuiltInsSignatures.i().contains(strA)) {
                    objectRef.f49119b = JvmBuiltInsCustomizer.a.VISIBLE;
                } else if (jvmBuiltInsSignatures.c().contains(strA)) {
                    objectRef.f49119b = JvmBuiltInsCustomizer.a.DEPRECATED_LIST_METHODS;
                } else if (jvmBuiltInsSignatures.d().contains(strA)) {
                    objectRef.f49119b = JvmBuiltInsCustomizer.a.DROP;
                }
                return objectRef.f49119b == null;
            }

            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public JvmBuiltInsCustomizer.a result() {
                JvmBuiltInsCustomizer.a aVar = (JvmBuiltInsCustomizer.a) objectRef.f49119b;
                return aVar == null ? JvmBuiltInsCustomizer.a.NOT_CONSIDERED : aVar;
            }
        });
        Intrinsics.i(objB, "dfs(...)");
        return (a) objB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable B(JvmBuiltInsCustomizer this$0, ClassDescriptor classDescriptor) {
        Intrinsics.j(this$0, "this$0");
        Collection collectionE = classDescriptor.k().e();
        Intrinsics.i(collectionE, "getSupertypes(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionE.iterator();
        while (it.hasNext()) {
            ClassifierDescriptor classifierDescriptorC = ((KotlinType) it.next()).H0().c();
            ClassDescriptor classDescriptorZ = null;
            ClassifierDescriptor classifierDescriptorA = classifierDescriptorC != null ? classifierDescriptorC.a() : null;
            ClassDescriptor classDescriptor2 = classifierDescriptorA instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorA : null;
            if (classDescriptor2 != null && (classDescriptorZ = this$0.z(classDescriptor2)) == null) {
                classDescriptorZ = classDescriptor2;
            }
            if (classDescriptorZ != null) {
                arrayList.add(classDescriptorZ);
            }
        }
        return arrayList;
    }

    private final Annotations C() {
        return (Annotations) StorageKt.a(this.f49686g, this, f49679i[2]);
    }

    private final JvmBuiltIns.Settings D() {
        return (JvmBuiltIns.Settings) StorageKt.a(this.f49682c, this, f49679i[0]);
    }

    private final boolean E(SimpleFunctionDescriptor simpleFunctionDescriptor, boolean z6) {
        DeclarationDescriptor declarationDescriptorB = simpleFunctionDescriptor.b();
        Intrinsics.h(declarationDescriptorB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        String strC = MethodSignatureMappingKt.c(simpleFunctionDescriptor, false, false, 3, null);
        if (z6 ^ JvmBuiltInsSignatures.f49694a.g().contains(MethodSignatureBuildingUtilsKt.a(SignatureBuildingComponents.f50721a, (ClassDescriptor) declarationDescriptorB, strC))) {
            return true;
        }
        Boolean boolE = DFS.e(kotlin.collections.e.e(simpleFunctionDescriptor), l.f49718a, new m(this));
        Intrinsics.i(boolE, "ifAny(...)");
        return boolE.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable F(CallableMemberDescriptor callableMemberDescriptor) {
        return callableMemberDescriptor.a().e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    public static final Boolean G(JvmBuiltInsCustomizer this$0, CallableMemberDescriptor callableMemberDescriptor) {
        boolean z6;
        Intrinsics.j(this$0, "this$0");
        if (callableMemberDescriptor.getKind() == CallableMemberDescriptor.Kind.DECLARATION) {
            JavaToKotlinClassMapper javaToKotlinClassMapper = this$0.f49681b;
            DeclarationDescriptor declarationDescriptorB = callableMemberDescriptor.b();
            Intrinsics.h(declarationDescriptorB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            if (javaToKotlinClassMapper.c((ClassDescriptor) declarationDescriptorB)) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else {
            z6 = false;
        }
        return Boolean.valueOf(z6);
    }

    private final boolean H(ConstructorDescriptor constructorDescriptor, ClassDescriptor classDescriptor) {
        if (constructorDescriptor.g().size() == 1) {
            List listG = constructorDescriptor.g();
            Intrinsics.i(listG, "getValueParameters(...)");
            ClassifierDescriptor classifierDescriptorC = ((ValueParameterDescriptor) CollectionsKt___CollectionsKt.E0(listG)).getType().H0().c();
            if (Intrinsics.e(classifierDescriptorC != null ? DescriptorUtilsKt.p(classifierDescriptorC) : null, DescriptorUtilsKt.p(classDescriptor))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Annotations I(JvmBuiltInsCustomizer this$0) {
        Intrinsics.j(this$0, "this$0");
        return Annotations.f49796c0.a(kotlin.collections.e.e(AnnotationUtilKt.c(this$0.f49680a.m(), "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", null, null, true, 6, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SimpleType o(JvmBuiltInsCustomizer this$0, StorageManager storageManager) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(storageManager, "$storageManager");
        return FindClassInModuleKt.d(this$0.D().a(), JvmBuiltInClassDescriptorFactory.f49664d.a(), new NotFoundClasses(storageManager, this$0.D().a())).p();
    }

    private final SimpleFunctionDescriptor p(DeserializedClassDescriptor deserializedClassDescriptor, SimpleFunctionDescriptor simpleFunctionDescriptor) {
        FunctionDescriptor.CopyBuilder copyBuilderJ = simpleFunctionDescriptor.j();
        copyBuilderJ.r(deserializedClassDescriptor);
        copyBuilderJ.p(DescriptorVisibilities.f49727e);
        copyBuilderJ.h(deserializedClassDescriptor.p());
        copyBuilderJ.a(deserializedClassDescriptor.R());
        FunctionDescriptor functionDescriptorBuild = copyBuilderJ.build();
        Intrinsics.g(functionDescriptorBuild);
        return (SimpleFunctionDescriptor) functionDescriptorBuild;
    }

    private final KotlinType q(StorageManager storageManager) {
        final ModuleDescriptor moduleDescriptor = this.f49680a;
        final FqName fqName = new FqName("java.io");
        ClassDescriptorImpl classDescriptorImpl = new ClassDescriptorImpl(new PackageFragmentDescriptorImpl(moduleDescriptor, fqName) { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$createMockJavaIoSerializableType$mockJavaIoPackageFragment$1
            @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor
            /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
            public MemberScope.Empty o() {
                return MemberScope.Empty.f51825b;
            }
        }, Name.m("Serializable"), Modality.ABSTRACT, ClassKind.INTERFACE, kotlin.collections.e.e(new LazyWrappedType(storageManager, new i(this))), SourceElement.f49767a, false, storageManager);
        classDescriptorImpl.F0(MemberScope.Empty.f51825b, x.e(), null);
        SimpleType simpleTypeP = classDescriptorImpl.p();
        Intrinsics.i(simpleTypeP, "getDefaultType(...)");
        return simpleTypeP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KotlinType r(JvmBuiltInsCustomizer this$0) {
        Intrinsics.j(this$0, "this$0");
        SimpleType simpleTypeI = this$0.f49680a.m().i();
        Intrinsics.i(simpleTypeI, "getAnyType(...)");
        return simpleTypeI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Annotations s(JvmBuiltInsCustomizer this$0, Pair pair) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(pair, "<destruct>");
        String str = (String) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
        String str2 = (String) pair.getSecond();
        return Annotations.f49796c0.a(kotlin.collections.e.e(AnnotationUtilKt.b(this$0.f49680a.m(), '\'' + str + "()' member of List is redundant in Kotlin and might be removed soon. Please use '" + str2 + "()' stdlib extension instead", str2 + "()", "HIDDEN", false)));
    }

    private final Collection t(ClassDescriptor classDescriptor, Function1 function1) {
        LazyJavaClassDescriptor lazyJavaClassDescriptorZ = z(classDescriptor);
        if (lazyJavaClassDescriptorZ == null) {
            return kotlin.collections.f.k();
        }
        Collection collectionG = this.f49681b.g(DescriptorUtilsKt.o(lazyJavaClassDescriptorZ), FallbackBuiltIns.f49641h.a());
        ClassDescriptor classDescriptor2 = (ClassDescriptor) CollectionsKt___CollectionsKt.s0(collectionG);
        if (classDescriptor2 == null) {
            return kotlin.collections.f.k();
        }
        SmartSet.Companion companion = SmartSet.f52514g0;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(collectionG, 10));
        Iterator it = collectionG.iterator();
        while (it.hasNext()) {
            arrayList.add(DescriptorUtilsKt.o((ClassDescriptor) it.next()));
        }
        SmartSet smartSetB = companion.b(arrayList);
        boolean zC = this.f49681b.c(classDescriptor);
        MemberScope memberScopeE = ((ClassDescriptor) this.f49685f.a(DescriptorUtilsKt.o(lazyJavaClassDescriptorZ), new k(lazyJavaClassDescriptorZ, classDescriptor2))).E();
        Intrinsics.i(memberScopeE, "getUnsubstitutedMemberScope(...)");
        Iterable iterable = (Iterable) function1.invoke(memberScopeE);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : iterable) {
            SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) obj;
            if (simpleFunctionDescriptor.getKind() == CallableMemberDescriptor.Kind.DECLARATION && simpleFunctionDescriptor.getVisibility().d() && !KotlinBuiltIns.k0(simpleFunctionDescriptor)) {
                Collection collectionE = simpleFunctionDescriptor.e();
                Intrinsics.i(collectionE, "getOverriddenDescriptors(...)");
                Collection collection = collectionE;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    Iterator it2 = collection.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            DeclarationDescriptor declarationDescriptorB = ((FunctionDescriptor) it2.next()).b();
                            Intrinsics.i(declarationDescriptorB, "getContainingDeclaration(...)");
                            if (smartSetB.contains(DescriptorUtilsKt.o(declarationDescriptorB))) {
                            }
                        }
                    }
                }
                if (!E(simpleFunctionDescriptor, zC)) {
                    arrayList2.add(obj);
                }
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClassDescriptor u(LazyJavaClassDescriptor javaAnalogueDescriptor, ClassDescriptor kotlinMutableClassIfContainer) {
        Intrinsics.j(javaAnalogueDescriptor, "$javaAnalogueDescriptor");
        Intrinsics.j(kotlinMutableClassIfContainer, "$kotlinMutableClassIfContainer");
        JavaResolverCache EMPTY = JavaResolverCache.f50295a;
        Intrinsics.i(EMPTY, "EMPTY");
        return javaAnalogueDescriptor.K0(EMPTY, kotlinMutableClassIfContainer);
    }

    private final SimpleType v() {
        return (SimpleType) StorageKt.a(this.f49684e, this, f49679i[1]);
    }

    private static final boolean w(ConstructorDescriptor constructorDescriptor, TypeSubstitutor typeSubstitutor, ConstructorDescriptor constructorDescriptor2) {
        return OverridingUtil.x(constructorDescriptor, constructorDescriptor2.c(typeSubstitutor)) == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection x(Name name, MemberScope it) {
        Intrinsics.j(name, "$name");
        Intrinsics.j(it, "it");
        return it.b(name, NoLookupLocation.FROM_BUILTINS);
    }

    private final LazyJavaClassDescriptor z(ClassDescriptor classDescriptor) {
        ClassId classIdN;
        FqName fqNameA;
        if (KotlinBuiltIns.a0(classDescriptor) || !KotlinBuiltIns.B0(classDescriptor)) {
            return null;
        }
        FqNameUnsafe fqNameUnsafeP = DescriptorUtilsKt.p(classDescriptor);
        if (!fqNameUnsafeP.f() || (classIdN = JavaToKotlinClassMap.f49643a.n(fqNameUnsafeP)) == null || (fqNameA = classIdN.a()) == null) {
            return null;
        }
        ClassDescriptor classDescriptorD = DescriptorUtilKt.d(D().a(), fqNameA, NoLookupLocation.FROM_BUILTINS);
        if (classDescriptorD instanceof LazyJavaClassDescriptor) {
            return (LazyJavaClassDescriptor) classDescriptorD;
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter
    public boolean a(ClassDescriptor classDescriptor, SimpleFunctionDescriptor functionDescriptor) {
        Intrinsics.j(classDescriptor, "classDescriptor");
        Intrinsics.j(functionDescriptor, "functionDescriptor");
        LazyJavaClassDescriptor lazyJavaClassDescriptorZ = z(classDescriptor);
        if (lazyJavaClassDescriptorZ == null || !functionDescriptor.getAnnotations().j(PlatformDependentDeclarationFilterKt.a())) {
            return true;
        }
        if (!D().b()) {
            return false;
        }
        String strC = MethodSignatureMappingKt.c(functionDescriptor, false, false, 3, null);
        LazyJavaClassMemberScope lazyJavaClassMemberScopeP0 = lazyJavaClassDescriptorZ.E();
        Name name = functionDescriptor.getName();
        Intrinsics.i(name, "getName(...)");
        Collection collectionB = lazyJavaClassMemberScopeP0.b(name, NoLookupLocation.FROM_BUILTINS);
        if (!(collectionB instanceof Collection) || !collectionB.isEmpty()) {
            Iterator it = collectionB.iterator();
            while (it.hasNext()) {
                if (Intrinsics.e(MethodSignatureMappingKt.c((SimpleFunctionDescriptor) it.next(), false, false, 3, null), strC)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
    public Collection b(ClassDescriptor classDescriptor) {
        ClassDescriptor classDescriptorF;
        Intrinsics.j(classDescriptor, "classDescriptor");
        if (classDescriptor.getKind() != ClassKind.CLASS || !D().b()) {
            return kotlin.collections.f.k();
        }
        LazyJavaClassDescriptor lazyJavaClassDescriptorZ = z(classDescriptor);
        if (lazyJavaClassDescriptorZ != null && (classDescriptorF = JavaToKotlinClassMapper.f(this.f49681b, DescriptorUtilsKt.o(lazyJavaClassDescriptorZ), FallbackBuiltIns.f49641h.a(), null, 4, null)) != null) {
            TypeSubstitutor typeSubstitutorC = MappingUtilKt.a(classDescriptorF, lazyJavaClassDescriptorZ).c();
            List listM0 = lazyJavaClassDescriptorZ.l();
            ArrayList<ClassConstructorDescriptor> arrayList = new ArrayList();
            for (Object obj : listM0) {
                ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor) obj;
                if (classConstructorDescriptor.getVisibility().d()) {
                    Collection collectionL = classDescriptorF.l();
                    Intrinsics.i(collectionL, "getConstructors(...)");
                    Collection collection = collectionL;
                    if (!(collection instanceof Collection) || !collection.isEmpty()) {
                        Iterator it = collection.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ClassConstructorDescriptor classConstructorDescriptor2 = (ClassConstructorDescriptor) it.next();
                                Intrinsics.g(classConstructorDescriptor2);
                                if (w(classConstructorDescriptor2, typeSubstitutorC, classConstructorDescriptor)) {
                                }
                            }
                        }
                    }
                    if (!H(classConstructorDescriptor, classDescriptor) && !KotlinBuiltIns.k0(classConstructorDescriptor) && !JvmBuiltInsSignatures.f49694a.e().contains(MethodSignatureBuildingUtilsKt.a(SignatureBuildingComponents.f50721a, lazyJavaClassDescriptorZ, MethodSignatureMappingKt.c(classConstructorDescriptor, false, false, 3, null)))) {
                        arrayList.add(obj);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(arrayList, 10));
            for (ClassConstructorDescriptor classConstructorDescriptor3 : arrayList) {
                FunctionDescriptor.CopyBuilder copyBuilderJ = classConstructorDescriptor3.j();
                copyBuilderJ.r(classDescriptor);
                copyBuilderJ.h(classDescriptor.p());
                copyBuilderJ.g();
                copyBuilderJ.c(typeSubstitutorC.j());
                if (!JvmBuiltInsSignatures.f49694a.h().contains(MethodSignatureBuildingUtilsKt.a(SignatureBuildingComponents.f50721a, lazyJavaClassDescriptorZ, MethodSignatureMappingKt.c(classConstructorDescriptor3, false, false, 3, null)))) {
                    copyBuilderJ.l(C());
                }
                FunctionDescriptor functionDescriptorBuild = copyBuilderJ.build();
                Intrinsics.h(functionDescriptorBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
                arrayList2.add((ClassConstructorDescriptor) functionDescriptorBuild);
            }
            return arrayList2;
        }
        return kotlin.collections.f.k();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
    public Collection c(ClassDescriptor classDescriptor) {
        Intrinsics.j(classDescriptor, "classDescriptor");
        FqNameUnsafe fqNameUnsafeP = DescriptorUtilsKt.p(classDescriptor);
        JvmBuiltInsSignatures jvmBuiltInsSignatures = JvmBuiltInsSignatures.f49694a;
        if (jvmBuiltInsSignatures.j(fqNameUnsafeP)) {
            return kotlin.collections.f.n(v(), this.f49683d);
        }
        return jvmBuiltInsSignatures.k(fqNameUnsafeP) ? kotlin.collections.e.e(this.f49683d) : kotlin.collections.f.k();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
    public Collection d(Name name, ClassDescriptor classDescriptor) {
        Annotations annotations;
        Intrinsics.j(name, "name");
        Intrinsics.j(classDescriptor, "classDescriptor");
        if (Intrinsics.e(name, CloneableClassScope.f49639e.a()) && (classDescriptor instanceof DeserializedClassDescriptor) && KotlinBuiltIns.d0(classDescriptor)) {
            DeserializedClassDescriptor deserializedClassDescriptor = (DeserializedClassDescriptor) classDescriptor;
            List listF0 = deserializedClassDescriptor.Z0().F0();
            Intrinsics.i(listF0, "getFunctionList(...)");
            List list = listF0;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.e(NameResolverUtilKt.b(deserializedClassDescriptor.Y0().g(), ((ProtoBuf.Function) it.next()).b0()), CloneableClassScope.f49639e.a())) {
                        return kotlin.collections.f.k();
                    }
                }
            }
            return kotlin.collections.e.e(p(deserializedClassDescriptor, (SimpleFunctionDescriptor) CollectionsKt___CollectionsKt.D0(v().o().b(name, NoLookupLocation.FROM_BUILTINS))));
        }
        if (!D().b()) {
            return kotlin.collections.f.k();
        }
        Collection<SimpleFunctionDescriptor> collectionT = t(classDescriptor, new j(name));
        ArrayList arrayList = new ArrayList();
        for (SimpleFunctionDescriptor simpleFunctionDescriptor : collectionT) {
            DeclarationDescriptor declarationDescriptorB = simpleFunctionDescriptor.b();
            Intrinsics.h(declarationDescriptorB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            FunctionDescriptor functionDescriptorC = simpleFunctionDescriptor.c(MappingUtilKt.a((ClassDescriptor) declarationDescriptorB, classDescriptor).c());
            Intrinsics.h(functionDescriptorC, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
            FunctionDescriptor.CopyBuilder copyBuilderJ = ((SimpleFunctionDescriptor) functionDescriptorC).j();
            copyBuilderJ.r(classDescriptor);
            copyBuilderJ.a(classDescriptor.R());
            copyBuilderJ.g();
            int i7 = WhenMappings.f49688a[A(simpleFunctionDescriptor).ordinal()];
            SimpleFunctionDescriptor simpleFunctionDescriptor2 = null;
            if (i7 != 1) {
                if (i7 == 2) {
                    Name name2 = simpleFunctionDescriptor.getName();
                    if (Intrinsics.e(name2, JvmBuiltInsCustomizerKt.f49691a)) {
                        annotations = (Annotations) this.f49687h.invoke(TuplesKt.a(simpleFunctionDescriptor.getName().f(), DirectionsCriteria.SOURCE_FIRST));
                    } else {
                        if (!Intrinsics.e(name2, JvmBuiltInsCustomizerKt.f49692b)) {
                            throw new IllegalStateException(("Unexpected name: " + simpleFunctionDescriptor.getName()).toString());
                        }
                        annotations = (Annotations) this.f49687h.invoke(TuplesKt.a(simpleFunctionDescriptor.getName().f(), DirectionsCriteria.DESTINATION_LAST));
                    }
                    copyBuilderJ.l(annotations);
                } else if (i7 == 3) {
                    copyBuilderJ.l(C());
                } else if (i7 != 4) {
                    if (i7 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Unit unit = Unit.f48771a;
                }
                FunctionDescriptor functionDescriptorBuild = copyBuilderJ.build();
                Intrinsics.g(functionDescriptorBuild);
                simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) functionDescriptorBuild;
            } else if (!ModalityUtilsKt.a(classDescriptor)) {
                copyBuilderJ.o();
                FunctionDescriptor functionDescriptorBuild2 = copyBuilderJ.build();
                Intrinsics.g(functionDescriptorBuild2);
                simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) functionDescriptorBuild2;
            }
            if (simpleFunctionDescriptor2 != null) {
                arrayList.add(simpleFunctionDescriptor2);
            }
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Set e(ClassDescriptor classDescriptor) {
        LazyJavaClassMemberScope lazyJavaClassMemberScopeP0;
        Set setA;
        Intrinsics.j(classDescriptor, "classDescriptor");
        if (!D().b()) {
            return x.e();
        }
        LazyJavaClassDescriptor lazyJavaClassDescriptorZ = z(classDescriptor);
        return (lazyJavaClassDescriptorZ == null || (lazyJavaClassMemberScopeP0 = lazyJavaClassDescriptorZ.E()) == null || (setA = lazyJavaClassMemberScopeP0.a()) == null) ? x.e() : setA;
    }
}
