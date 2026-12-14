package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.MappingUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorBase;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.FakePureImplementationsProvider;
import kotlin.reflect.jvm.internal.impl.load.java.JavaDescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNamesUtilKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.InnerClassesScopeWrapper;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nLazyJavaClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaClassDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,322:1\n1755#2,3:323\n1755#2,3:326\n1053#2:334\n1557#2:336\n1628#2,3:337\n1148#3:329\n1317#3:330\n1318#3:332\n1149#3:333\n1#4:331\n1#4:335\n*S KotlinDebug\n*F\n+ 1 LazyJavaClassDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassDescriptor\n*L\n185#1:323,3\n188#1:326,3\n202#1:334\n151#1:336\n151#1:337,3\n200#1:329\n200#1:330\n200#1:332\n200#1:333\n200#1:331\n*E\n"})
public final class LazyJavaClassDescriptor extends ClassDescriptorBase implements JavaClassDescriptor {
    public static final Companion C0 = new Companion(null);
    private static final Set D0 = kotlin.collections.x.h("equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString");
    private final Annotations A0;
    private final NotNullLazyValue B0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final LazyJavaResolverContext f50393m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final JavaClass f50394n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final ClassDescriptor f50395o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final LazyJavaResolverContext f50396p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final Lazy f50397q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final ClassKind f50398r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final Modality f50399s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final Visibility f50400t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final boolean f50401u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private final a f50402v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private final LazyJavaClassMemberScope f50403w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private final ScopesHolderForClass f50404x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private final InnerClassesScopeWrapper f50405y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private final LazyJavaStaticClassScope f50406z0;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class a extends AbstractClassTypeConstructor {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final NotNullLazyValue f50407d;

        public a() {
            super(LazyJavaClassDescriptor.this.f50396p0.e());
            this.f50407d = LazyJavaClassDescriptor.this.f50396p0.e().e(new i(LazyJavaClassDescriptor.this));
        }

        private final KotlinType K() {
            FqName fqNameB;
            ArrayList arrayList;
            FqName fqNameL = L();
            if (fqNameL == null || fqNameL.d() || !fqNameL.i(StandardNames.f49545z)) {
                fqNameL = null;
            }
            if (fqNameL == null) {
                fqNameB = FakePureImplementationsProvider.f50159a.b(DescriptorUtilsKt.o(LazyJavaClassDescriptor.this));
                if (fqNameB == null) {
                    return null;
                }
            } else {
                fqNameB = fqNameL;
            }
            ClassDescriptor classDescriptorB = DescriptorUtilsKt.B(LazyJavaClassDescriptor.this.f50396p0.d(), fqNameB, NoLookupLocation.FROM_JAVA_LOADER);
            if (classDescriptorB == null) {
                return null;
            }
            int size = classDescriptorB.k().getParameters().size();
            List parameters = LazyJavaClassDescriptor.this.k().getParameters();
            Intrinsics.i(parameters, "getParameters(...)");
            int size2 = parameters.size();
            if (size2 == size) {
                List list = parameters;
                arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new TypeProjectionImpl(Variance.INVARIANT, ((TypeParameterDescriptor) it.next()).p()));
                }
            } else {
                if (size2 != 1 || size <= 1 || fqNameL != null) {
                    return null;
                }
                TypeProjectionImpl typeProjectionImpl = new TypeProjectionImpl(Variance.INVARIANT, ((TypeParameterDescriptor) CollectionsKt___CollectionsKt.E0(parameters)).p());
                IntRange intRange = new IntRange(1, size);
                ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(intRange, 10));
                Iterator<Integer> it2 = intRange.iterator();
                while (it2.hasNext()) {
                    ((IntIterator) it2).nextInt();
                    arrayList2.add(typeProjectionImpl);
                }
                arrayList = arrayList2;
            }
            return KotlinTypeFactory.h(TypeAttributes.f52255f0.j(), classDescriptorB, arrayList);
        }

        private final FqName L() {
            String str;
            Annotations annotations = LazyJavaClassDescriptor.this.getAnnotations();
            FqName PURELY_IMPLEMENTS_ANNOTATION = JvmAnnotationNames.f50221r;
            Intrinsics.i(PURELY_IMPLEMENTS_ANNOTATION, "PURELY_IMPLEMENTS_ANNOTATION");
            AnnotationDescriptor annotationDescriptorA = annotations.a(PURELY_IMPLEMENTS_ANNOTATION);
            if (annotationDescriptorA == null) {
                return null;
            }
            Object objF0 = CollectionsKt___CollectionsKt.F0(annotationDescriptorA.a().values());
            StringValue stringValue = objF0 instanceof StringValue ? (StringValue) objF0 : null;
            if (stringValue == null || (str = (String) stringValue.b()) == null || !FqNamesUtilKt.e(str)) {
                return null;
            }
            return new FqName(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List M(LazyJavaClassDescriptor this$0) {
            Intrinsics.j(this$0, "this$0");
            return TypeParameterUtilsKt.g(this$0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor, kotlin.reflect.jvm.internal.impl.types.ClassifierBasedTypeConstructor, kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        /* JADX INFO: renamed from: I */
        public ClassDescriptor c() {
            return LazyJavaClassDescriptor.this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        public boolean d() {
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        public List getParameters() {
            return (List) this.f50407d.invoke();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        protected Collection r() {
            Collection collectionE = LazyJavaClassDescriptor.this.N0().e();
            ArrayList arrayList = new ArrayList(collectionE.size());
            ArrayList<JavaType> arrayList2 = new ArrayList(0);
            KotlinType kotlinTypeK = K();
            Iterator it = collectionE.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JavaClassifierType javaClassifierType = (JavaClassifierType) it.next();
                KotlinType kotlinTypeQ = LazyJavaClassDescriptor.this.f50396p0.a().r().q(LazyJavaClassDescriptor.this.f50396p0.g().p(javaClassifierType, JavaTypeAttributesKt.b(TypeUsage.SUPERTYPE, false, false, null, 7, null)), LazyJavaClassDescriptor.this.f50396p0);
                if (kotlinTypeQ.H0().c() instanceof NotFoundClasses.MockClassDescriptor) {
                    arrayList2.add(javaClassifierType);
                }
                if (!Intrinsics.e(kotlinTypeQ.H0(), kotlinTypeK != null ? kotlinTypeK.H0() : null) && !KotlinBuiltIns.b0(kotlinTypeQ)) {
                    arrayList.add(kotlinTypeQ);
                }
            }
            ClassDescriptor classDescriptor = LazyJavaClassDescriptor.this.f50395o0;
            CollectionsKt.a(arrayList, classDescriptor != null ? MappingUtilKt.a(classDescriptor, LazyJavaClassDescriptor.this).c().p(classDescriptor.p(), Variance.INVARIANT) : null);
            CollectionsKt.a(arrayList, kotlinTypeK);
            if (!arrayList2.isEmpty()) {
                ErrorReporter errorReporterC = LazyJavaClassDescriptor.this.f50396p0.a().c();
                ClassDescriptor classDescriptorC = c();
                ArrayList arrayList3 = new ArrayList(kotlin.collections.g.v(arrayList2, 10));
                for (JavaType javaType : arrayList2) {
                    Intrinsics.h(javaType, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType");
                    arrayList3.add(((JavaClassifierType) javaType).u());
                }
                errorReporterC.b(classDescriptorC, arrayList3);
            }
            return arrayList.isEmpty() ^ true ? CollectionsKt___CollectionsKt.S0(arrayList) : kotlin.collections.e.e(LazyJavaClassDescriptor.this.f50396p0.d().m().i());
        }

        public String toString() {
            String strF = LazyJavaClassDescriptor.this.getName().f();
            Intrinsics.i(strF, "asString(...)");
            return strF;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        protected SupertypeLoopChecker v() {
            return LazyJavaClassDescriptor.this.f50396p0.a().v();
        }
    }

    public /* synthetic */ LazyJavaClassDescriptor(LazyJavaResolverContext lazyJavaResolverContext, DeclarationDescriptor declarationDescriptor, JavaClass javaClass, ClassDescriptor classDescriptor, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(lazyJavaResolverContext, declarationDescriptor, javaClass, (i7 & 8) != 0 ? null : classDescriptor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List L0(LazyJavaClassDescriptor this$0) {
        Intrinsics.j(this$0, "this$0");
        List<JavaTypeParameter> typeParameters = this$0.f50394n0.getTypeParameters();
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(typeParameters, 10));
        for (JavaTypeParameter javaTypeParameter : typeParameters) {
            TypeParameterDescriptor typeParameterDescriptorA = this$0.f50396p0.f().a(javaTypeParameter);
            if (typeParameterDescriptorA == null) {
                throw new AssertionError("Parameter " + javaTypeParameter + " surely belongs to class " + this$0.f50394n0 + ", so it must be resolved");
            }
            arrayList.add(typeParameterDescriptorA);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List R0(LazyJavaClassDescriptor this$0) {
        Intrinsics.j(this$0, "this$0");
        ClassId classIdN = DescriptorUtilsKt.n(this$0);
        if (classIdN != null) {
            return this$0.f50393m0.a().f().a(classIdN);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LazyJavaClassMemberScope S0(LazyJavaClassDescriptor this$0, KotlinTypeRefiner it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        return new LazyJavaClassMemberScope(this$0.f50396p0, this$0, this$0.f50394n0, this$0.f50395o0 != null, this$0.f50403w0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public MemberScope D() {
        return this.f50405y0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean D0() {
        return false;
    }

    public final LazyJavaClassDescriptor K0(JavaResolverCache javaResolverCache, ClassDescriptor classDescriptor) {
        Intrinsics.j(javaResolverCache, "javaResolverCache");
        LazyJavaResolverContext lazyJavaResolverContext = this.f50396p0;
        LazyJavaResolverContext lazyJavaResolverContextM = ContextKt.m(lazyJavaResolverContext, lazyJavaResolverContext.a().x(javaResolverCache));
        DeclarationDescriptor declarationDescriptorB = b();
        Intrinsics.i(declarationDescriptorB, "getContainingDeclaration(...)");
        return new LazyJavaClassDescriptor(lazyJavaResolverContextM, declarationDescriptorB, this.f50394n0, classDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public List l() {
        return (List) this.f50403w0.a1().invoke();
    }

    public final JavaClass N0() {
        return this.f50394n0;
    }

    public final List O0() {
        return (List) this.f50397q0.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public LazyJavaClassMemberScope E() {
        MemberScope memberScopeE = super.E();
        Intrinsics.h(memberScopeE, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.lazy.descriptors.LazyJavaClassMemberScope");
        return (LazyJavaClassMemberScope) memberScopeE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public LazyJavaClassMemberScope n0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return (LazyJavaClassMemberScope) this.f50404x0.c(kotlinTypeRefiner);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public Collection S() {
        if (this.f50399s0 != Modality.SEALED) {
            return kotlin.collections.f.k();
        }
        JavaTypeAttributes javaTypeAttributesB = JavaTypeAttributesKt.b(TypeUsage.COMMON, false, false, null, 7, null);
        Sequence sequenceS = this.f50394n0.s();
        ArrayList arrayList = new ArrayList();
        Iterator f52632a = sequenceS.getF52632a();
        while (f52632a.hasNext()) {
            ClassifierDescriptor classifierDescriptorC = this.f50396p0.g().p((JavaClassifierType) f52632a.next(), javaTypeAttributesB).H0().c();
            ClassDescriptor classDescriptor = classifierDescriptorC instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorC : null;
            if (classDescriptor != null) {
                arrayList.add(classDescriptor);
            }
        }
        return CollectionsKt___CollectionsKt.J0(arrayList, new Comparator() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor$getSealedSubclasses$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return kotlin.comparisons.b.d(DescriptorUtilsKt.o((ClassDescriptor) obj).b(), DescriptorUtilsKt.o((ClassDescriptor) obj2).b());
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public ValueClassRepresentation d0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public Modality f() {
        return this.f50399s0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean f0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    public Annotations getAnnotations() {
        return this.A0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public ClassKind getKind() {
        return this.f50398r0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility
    public DescriptorVisibility getVisibility() {
        if (!Intrinsics.e(this.f50400t0, DescriptorVisibilities.f49723a) || this.f50394n0.h() != null) {
            return UtilsKt.d(this.f50400t0);
        }
        DescriptorVisibility descriptorVisibility = JavaDescriptorVisibilities.f50169a;
        Intrinsics.g(descriptorVisibility);
        return descriptorVisibility;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean i0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean isInline() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    public TypeConstructor k() {
        return this.f50402v0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean k0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean o0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public MemberScope p0() {
        return this.f50406z0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    public List q() {
        return (List) this.B0.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public ClassDescriptor q0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean r() {
        return false;
    }

    public String toString() {
        return "Lazy Java class " + DescriptorUtilsKt.p(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    public boolean u() {
        return this.f50401u0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public ClassConstructorDescriptor w() {
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaClassDescriptor(LazyJavaResolverContext outerContext, DeclarationDescriptor containingDeclaration, JavaClass jClass, ClassDescriptor classDescriptor) {
        Modality modalityA;
        super(outerContext.e(), containingDeclaration, jClass.getName(), outerContext.a().t().a(jClass), false);
        Intrinsics.j(outerContext, "outerContext");
        Intrinsics.j(containingDeclaration, "containingDeclaration");
        Intrinsics.j(jClass, "jClass");
        this.f50393m0 = outerContext;
        this.f50394n0 = jClass;
        this.f50395o0 = classDescriptor;
        LazyJavaResolverContext lazyJavaResolverContextF = ContextKt.f(outerContext, this, jClass, 0, 4, null);
        this.f50396p0 = lazyJavaResolverContextF;
        lazyJavaResolverContextF.a().h().c(jClass, this);
        jClass.x();
        this.f50397q0 = LazyKt__LazyJVMKt.b(new f(this));
        this.f50398r0 = jClass.k() ? ClassKind.ANNOTATION_CLASS : jClass.J() ? ClassKind.INTERFACE : jClass.F() ? ClassKind.ENUM_CLASS : ClassKind.CLASS;
        if (jClass.k() || jClass.F()) {
            modalityA = Modality.FINAL;
        } else {
            modalityA = Modality.Companion.a(jClass.G(), jClass.G() || jClass.isAbstract() || jClass.J(), !jClass.isFinal());
        }
        this.f50399s0 = modalityA;
        this.f50400t0 = jClass.getVisibility();
        this.f50401u0 = (jClass.h() == null || jClass.isStatic()) ? false : true;
        this.f50402v0 = new a();
        LazyJavaClassMemberScope lazyJavaClassMemberScope = new LazyJavaClassMemberScope(lazyJavaResolverContextF, this, jClass, classDescriptor != null, null, 16, null);
        this.f50403w0 = lazyJavaClassMemberScope;
        this.f50404x0 = ScopesHolderForClass.f49761e.a(this, lazyJavaResolverContextF.e(), lazyJavaResolverContextF.a().k().c(), new g(this));
        this.f50405y0 = new InnerClassesScopeWrapper(lazyJavaClassMemberScope);
        this.f50406z0 = new LazyJavaStaticClassScope(lazyJavaResolverContextF, jClass, this);
        this.A0 = LazyJavaAnnotationsKt.a(lazyJavaResolverContextF, jClass);
        this.B0 = lazyJavaResolverContextF.e().e(new h(this));
    }
}
