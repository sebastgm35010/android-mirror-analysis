package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.w;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorBase;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EmptyPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes7.dex */
public final class NotFoundClasses {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StorageManager f49748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ModuleDescriptor f49749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MemoizedFunctionToNotNull f49750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MemoizedFunctionToNotNull f49751d;

    @SourceDebugExtension({"SMAP\nNotFoundClasses.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotFoundClasses.kt\norg/jetbrains/kotlin/descriptors/NotFoundClasses$MockClassDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n1557#2:101\n1628#2,3:102\n*S KotlinDebug\n*F\n+ 1 NotFoundClasses.kt\norg/jetbrains/kotlin/descriptors/NotFoundClasses$MockClassDescriptor\n*L\n55#1:101\n55#1:102,3\n*E\n"})
    public static final class MockClassDescriptor extends ClassDescriptorBase {

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        private final boolean f49752m0;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        private final List f49753n0;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        private final ClassTypeConstructorImpl f49754o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MockClassDescriptor(StorageManager storageManager, DeclarationDescriptor container, Name name, boolean z6, int i7) {
            super(storageManager, container, name, SourceElement.f49767a, false);
            Intrinsics.j(storageManager, "storageManager");
            Intrinsics.j(container, "container");
            Intrinsics.j(name, "name");
            this.f49752m0 = z6;
            IntRange intRangeT = kotlin.ranges.d.t(0, i7);
            ArrayList arrayList = new ArrayList(kotlin.collections.g.v(intRangeT, 10));
            Iterator<Integer> it = intRangeT.iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                Annotations annotationsB = Annotations.f49796c0.b();
                Variance variance = Variance.INVARIANT;
                StringBuilder sb = new StringBuilder();
                sb.append('T');
                sb.append(iNextInt);
                arrayList.add(TypeParameterDescriptorImpl.M0(this, annotationsB, false, variance, Name.m(sb.toString()), iNextInt, storageManager));
            }
            this.f49753n0 = arrayList;
            this.f49754o0 = new ClassTypeConstructorImpl(this, TypeParameterUtilsKt.g(this), w.d(DescriptorUtilsKt.s(this).m().i()), storageManager);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        public boolean D0() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
        public MemberScope.Empty p0() {
            return MemberScope.Empty.f51825b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
        /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
        public ClassTypeConstructorImpl k() {
            return this.f49754o0;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
        /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
        public MemberScope.Empty n0(KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
            return MemberScope.Empty.f51825b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        public Collection S() {
            return kotlin.collections.f.k();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        public ValueClassRepresentation d0() {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
        public Modality f() {
            return Modality.FINAL;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
        public boolean f0() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
        public Annotations getAnnotations() {
            return Annotations.f49796c0.b();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        public ClassKind getKind() {
            return ClassKind.CLASS;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility
        public DescriptorVisibility getVisibility() {
            DescriptorVisibility PUBLIC = DescriptorVisibilities.f49727e;
            Intrinsics.i(PUBLIC, "PUBLIC");
            return PUBLIC;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        public boolean i0() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorBase, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
        public boolean isExternal() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        public boolean isInline() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        public boolean k0() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        public Collection l() {
            return x.e();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
        public boolean o0() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
        public List q() {
            return this.f49753n0;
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
            return "class " + getName() + " (not found)";
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
        public boolean u() {
            return this.f49752m0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        public ClassConstructorDescriptor w() {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ClassId f49755a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f49756b;

        public a(ClassId classId, List typeParametersCount) {
            Intrinsics.j(classId, "classId");
            Intrinsics.j(typeParametersCount, "typeParametersCount");
            this.f49755a = classId;
            this.f49756b = typeParametersCount;
        }

        public final ClassId a() {
            return this.f49755a;
        }

        public final List b() {
            return this.f49756b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.e(this.f49755a, aVar.f49755a) && Intrinsics.e(this.f49756b, aVar.f49756b);
        }

        public int hashCode() {
            return (this.f49755a.hashCode() * 31) + this.f49756b.hashCode();
        }

        public String toString() {
            return "ClassRequest(classId=" + this.f49755a + ", typeParametersCount=" + this.f49756b + ')';
        }
    }

    public NotFoundClasses(StorageManager storageManager, ModuleDescriptor module) {
        Intrinsics.j(storageManager, "storageManager");
        Intrinsics.j(module, "module");
        this.f49748a = storageManager;
        this.f49749b = module;
        this.f49750c = storageManager.i(new c(this));
        this.f49751d = storageManager.i(new d(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClassDescriptor c(NotFoundClasses this$0, a aVar) {
        DeclarationDescriptor declarationDescriptorD;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(aVar, "<destruct>");
        ClassId classIdA = aVar.a();
        List listB = aVar.b();
        if (classIdA.i()) {
            throw new UnsupportedOperationException("Unresolved local class: " + classIdA);
        }
        ClassId classIdE = classIdA.e();
        if (classIdE == null || (declarationDescriptorD = this$0.d(classIdE, CollectionsKt___CollectionsKt.a0(listB, 1))) == null) {
            declarationDescriptorD = (ClassOrPackageFragmentDescriptor) this$0.f49750c.invoke(classIdA.f());
        }
        DeclarationDescriptor declarationDescriptor = declarationDescriptorD;
        boolean zJ = classIdA.j();
        StorageManager storageManager = this$0.f49748a;
        Name nameH = classIdA.h();
        Integer num = (Integer) CollectionsKt___CollectionsKt.i0(listB);
        return new MockClassDescriptor(storageManager, declarationDescriptor, nameH, zJ, num != null ? num.intValue() : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageFragmentDescriptor e(NotFoundClasses this$0, FqName fqName) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(fqName, "fqName");
        return new EmptyPackageFragmentDescriptor(this$0.f49749b, fqName);
    }

    public final ClassDescriptor d(ClassId classId, List typeParametersCount) {
        Intrinsics.j(classId, "classId");
        Intrinsics.j(typeParametersCount, "typeParametersCount");
        return (ClassDescriptor) this.f49751d.invoke(new a(classId, typeParametersCount));
    }
}
