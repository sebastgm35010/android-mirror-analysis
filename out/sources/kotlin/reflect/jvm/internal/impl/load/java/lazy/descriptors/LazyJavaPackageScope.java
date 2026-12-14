package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinderKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.utils.DeserializationHelpersKt;
import kotlin.reflect.jvm.internal.impl.utils.FunctionsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nLazyJavaPackageScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaPackageScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaPackageScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n1628#2,3:190\n1619#2:193\n1863#2:194\n1864#2:196\n1620#2:197\n774#2:198\n865#2,2:199\n1#3:195\n1#3:201\n*S KotlinDebug\n*F\n+ 1 LazyJavaPackageScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaPackageScope\n*L\n160#1:190,3\n162#1:193\n162#1:194\n162#1:196\n162#1:197\n185#1:198\n185#1:199,2\n162#1:195\n*E\n"})
public final class LazyJavaPackageScope extends LazyJavaStaticScope {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final JavaPackage f50427n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final LazyJavaPackageFragment f50428o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final NullableLazyValue f50429p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final MemoizedFunctionToNullable f50430q;

    private static abstract class KotlinClassLookupResult {

        public static final class Found extends KotlinClassLookupResult {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ClassDescriptor f50431a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Found(ClassDescriptor descriptor) {
                super(null);
                Intrinsics.j(descriptor, "descriptor");
                this.f50431a = descriptor;
            }

            public final ClassDescriptor a() {
                return this.f50431a;
            }
        }

        public static final class NotFound extends KotlinClassLookupResult {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final NotFound f50432a = new NotFound();

            private NotFound() {
                super(null);
            }
        }

        public static final class SyntheticClass extends KotlinClassLookupResult {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final SyntheticClass f50433a = new SyntheticClass();

            private SyntheticClass() {
                super(null);
            }
        }

        public /* synthetic */ KotlinClassLookupResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private KotlinClassLookupResult() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Name f50434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final JavaClass f50435b;

        public a(Name name, JavaClass javaClass) {
            Intrinsics.j(name, "name");
            this.f50434a = name;
            this.f50435b = javaClass;
        }

        public final JavaClass a() {
            return this.f50435b;
        }

        public final Name b() {
            return this.f50434a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && Intrinsics.e(this.f50434a, ((a) obj).f50434a);
        }

        public int hashCode() {
            return this.f50434a.hashCode();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaPackageScope(LazyJavaResolverContext c7, JavaPackage jPackage, LazyJavaPackageFragment ownerDescriptor) {
        super(c7);
        Intrinsics.j(c7, "c");
        Intrinsics.j(jPackage, "jPackage");
        Intrinsics.j(ownerDescriptor, "ownerDescriptor");
        this.f50427n = jPackage;
        this.f50428o = ownerDescriptor;
        this.f50429p = c7.e().g(new w(c7, this));
        this.f50430q = c7.e().c(new x(this, c7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClassDescriptor i0(LazyJavaPackageScope this$0, LazyJavaResolverContext c7, a request) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(c7, "$c");
        Intrinsics.j(request, "request");
        ClassId classId = new ClassId(this$0.R().d(), request.b());
        KotlinClassFinder.Result resultB = request.a() != null ? c7.a().j().b(request.a(), this$0.m0()) : c7.a().j().a(classId, this$0.m0());
        KotlinJvmBinaryClass kotlinJvmBinaryClassA = resultB != null ? resultB.a() : null;
        ClassId classIdB = kotlinJvmBinaryClassA != null ? kotlinJvmBinaryClassA.b() : null;
        if (classIdB != null && (classIdB.j() || classIdB.i())) {
            return null;
        }
        KotlinClassLookupResult kotlinClassLookupResultP0 = this$0.p0(kotlinJvmBinaryClassA);
        if (kotlinClassLookupResultP0 instanceof KotlinClassLookupResult.Found) {
            return ((KotlinClassLookupResult.Found) kotlinClassLookupResultP0).a();
        }
        if (kotlinClassLookupResultP0 instanceof KotlinClassLookupResult.SyntheticClass) {
            return null;
        }
        if (!(kotlinClassLookupResultP0 instanceof KotlinClassLookupResult.NotFound)) {
            throw new NoWhenBranchMatchedException();
        }
        JavaClass javaClassA = request.a();
        if (javaClassA == null) {
            JavaClassFinder javaClassFinderD = c7.a().d();
            KotlinClassFinder.Result.ClassFileContent classFileContent = resultB instanceof KotlinClassFinder.Result.ClassFileContent ? (KotlinClassFinder.Result.ClassFileContent) resultB : null;
            javaClassA = javaClassFinderD.b(new JavaClassFinder.Request(classId, classFileContent != null ? classFileContent.b() : null, null, 4, null));
        }
        JavaClass javaClass = javaClassA;
        if ((javaClass != null ? javaClass.x() : null) != LightClassOriginKind.BINARY) {
            FqName fqNameD = javaClass != null ? javaClass.d() : null;
            if (fqNameD == null || fqNameD.d() || !Intrinsics.e(fqNameD.e(), this$0.R().d())) {
                return null;
            }
            LazyJavaClassDescriptor lazyJavaClassDescriptor = new LazyJavaClassDescriptor(c7, this$0.R(), javaClass, null, 8, null);
            c7.a().e().a(lazyJavaClassDescriptor);
            return lazyJavaClassDescriptor;
        }
        throw new IllegalStateException("Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: " + javaClass + "\nClassId: " + classId + "\nfindKotlinClass(JavaClass) = " + KotlinClassFinderKt.a(c7.a().j(), javaClass, this$0.m0()) + "\nfindKotlinClass(ClassId) = " + KotlinClassFinderKt.b(c7.a().j(), classId, this$0.m0()) + '\n');
    }

    private final ClassDescriptor j0(Name name, JavaClass javaClass) {
        if (!SpecialNames.f51413a.a(name)) {
            return null;
        }
        Set set = (Set) this.f50429p.invoke();
        if (javaClass != null || set == null || set.contains(name.f())) {
            return (ClassDescriptor) this.f50430q.invoke(new a(name, javaClass));
        }
        return null;
    }

    private final JvmMetadataVersion m0() {
        return DeserializationHelpersKt.a(L().a().b().f().g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set o0(LazyJavaResolverContext c7, LazyJavaPackageScope this$0) {
        Intrinsics.j(c7, "$c");
        Intrinsics.j(this$0, "this$0");
        return c7.a().d().a(this$0.R().d());
    }

    private final KotlinClassLookupResult p0(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        if (kotlinJvmBinaryClass == null) {
            return KotlinClassLookupResult.NotFound.f50432a;
        }
        if (kotlinJvmBinaryClass.c().c() != KotlinClassHeader.Kind.CLASS) {
            return KotlinClassLookupResult.SyntheticClass.f50433a;
        }
        ClassDescriptor classDescriptorN = L().a().b().n(kotlinJvmBinaryClass);
        return classDescriptorN != null ? new KotlinClassLookupResult.Found(classDescriptorN) : KotlinClassLookupResult.NotFound.f50432a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    protected void B(Collection result, Name name) {
        Intrinsics.j(result, "result");
        Intrinsics.j(name, "name");
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    protected Set D(DescriptorKindFilter kindFilter, Function1 function1) {
        Intrinsics.j(kindFilter, "kindFilter");
        return kotlin.collections.x.e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Collection c(Name name, LookupLocation location) {
        Intrinsics.j(name, "name");
        Intrinsics.j(location, "location");
        return kotlin.collections.f.k();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public Collection g(DescriptorKindFilter kindFilter, Function1 nameFilter) {
        Intrinsics.j(kindFilter, "kindFilter");
        Intrinsics.j(nameFilter, "nameFilter");
        DescriptorKindFilter.Companion companion = DescriptorKindFilter.f51787c;
        if (!kindFilter.a(companion.e() | companion.c())) {
            return kotlin.collections.f.k();
        }
        Iterable iterable = (Iterable) K().invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            DeclarationDescriptor declarationDescriptor = (DeclarationDescriptor) obj;
            if (declarationDescriptor instanceof ClassDescriptor) {
                Name name = ((ClassDescriptor) declarationDescriptor).getName();
                Intrinsics.i(name, "getName(...)");
                if (((Boolean) nameFilter.invoke(name)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public final ClassDescriptor k0(JavaClass javaClass) {
        Intrinsics.j(javaClass, "javaClass");
        return j0(javaClass.getName(), javaClass);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor f(Name name, LookupLocation location) {
        Intrinsics.j(name, "name");
        Intrinsics.j(location, "location");
        return j0(name, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public LazyJavaPackageFragment R() {
        return this.f50428o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    protected Set v(DescriptorKindFilter kindFilter, Function1 function1) {
        Intrinsics.j(kindFilter, "kindFilter");
        if (!kindFilter.a(DescriptorKindFilter.f51787c.e())) {
            return kotlin.collections.x.e();
        }
        Set set = (Set) this.f50429p.invoke();
        if (set != null) {
            HashSet hashSet = new HashSet();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                hashSet.add(Name.m((String) it.next()));
            }
            return hashSet;
        }
        JavaPackage javaPackage = this.f50427n;
        if (function1 == null) {
            function1 = FunctionsKt.k();
        }
        Collection<JavaClass> collectionH = javaPackage.H(function1);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (JavaClass javaClass : collectionH) {
            Name name = javaClass.x() == LightClassOriginKind.SOURCE ? null : javaClass.getName();
            if (name != null) {
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    protected Set x(DescriptorKindFilter kindFilter, Function1 function1) {
        Intrinsics.j(kindFilter, "kindFilter");
        return kotlin.collections.x.e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    protected DeclaredMemberIndex z() {
        return DeclaredMemberIndex.Empty.f50378a;
    }
}
