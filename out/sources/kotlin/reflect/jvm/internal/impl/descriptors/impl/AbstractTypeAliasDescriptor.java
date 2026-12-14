package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nAbstractTypeAliasDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeAliasDescriptor.kt\norg/jetbrains/kotlin/descriptors/impl/AbstractTypeAliasDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n1611#2,9:130\n1863#2:139\n1864#2:141\n1620#2:142\n1#3:140\n*S KotlinDebug\n*F\n+ 1 AbstractTypeAliasDescriptor.kt\norg/jetbrains/kotlin/descriptors/impl/AbstractTypeAliasDescriptor\n*L\n69#1:130,9\n69#1:139\n69#1:141\n69#1:142\n69#1:140\n*E\n"})
public abstract class AbstractTypeAliasDescriptor extends DeclarationDescriptorNonRootImpl implements TypeAliasDescriptor {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f49834n0 = {Reflection.j(new PropertyReference1Impl(Reflection.b(AbstractTypeAliasDescriptor.class), "constructors", "getConstructors()Ljava/util/Collection;"))};

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final StorageManager f49835i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final DescriptorVisibility f49836j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final NotNullLazyValue f49837k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private List f49838l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final AbstractTypeAliasDescriptor$typeConstructor$1 f49839m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor$typeConstructor$1] */
    public AbstractTypeAliasDescriptor(StorageManager storageManager, DeclarationDescriptor containingDeclaration, Annotations annotations, Name name, SourceElement sourceElement, DescriptorVisibility visibilityImpl) {
        super(containingDeclaration, annotations, name, sourceElement);
        Intrinsics.j(storageManager, "storageManager");
        Intrinsics.j(containingDeclaration, "containingDeclaration");
        Intrinsics.j(annotations, "annotations");
        Intrinsics.j(name, "name");
        Intrinsics.j(sourceElement, "sourceElement");
        Intrinsics.j(visibilityImpl, "visibilityImpl");
        this.f49835i0 = storageManager;
        this.f49836j0 = visibilityImpl;
        this.f49837k0 = storageManager.e(new a(this));
        this.f49839m0 = new TypeConstructor() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor$typeConstructor$1
            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
            public TypeConstructor a(KotlinTypeRefiner kotlinTypeRefiner) {
                Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
            public boolean d() {
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
            public Collection e() {
                Collection collectionE = c().w0().H0().e();
                Intrinsics.i(collectionE, "getSupertypes(...)");
                return collectionE;
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public TypeAliasDescriptor c() {
                return this.f49840a;
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
            public List getParameters() {
                return this.f49840a.M0();
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
            public KotlinBuiltIns m() {
                return DescriptorUtilsKt.m(c());
            }

            public String toString() {
                return "[typealias " + c().getName().f() + ']';
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SimpleType I0(AbstractTypeAliasDescriptor this$0, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(this$0, "this$0");
        ClassifierDescriptor classifierDescriptorF = kotlinTypeRefiner.f(this$0);
        if (classifierDescriptorF != null) {
            return classifierDescriptorF.p();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection J0(AbstractTypeAliasDescriptor this$0) {
        Intrinsics.j(this$0, "this$0");
        return this$0.L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    public static final Boolean O0(AbstractTypeAliasDescriptor this$0, UnwrappedType unwrappedType) {
        boolean z6;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.g(unwrappedType);
        if (KotlinTypeKt.a(unwrappedType)) {
            z6 = false;
        } else {
            ClassifierDescriptor classifierDescriptorC = unwrappedType.H0().c();
            if (!(classifierDescriptorC instanceof TypeParameterDescriptor) || Intrinsics.e(((TypeParameterDescriptor) classifierDescriptorC).b(), this$0)) {
                z6 = false;
            } else {
                z6 = true;
            }
        }
        return Boolean.valueOf(z6);
    }

    protected final SimpleType H0() {
        MemberScope memberScopeE;
        ClassDescriptor classDescriptorI = i();
        if (classDescriptorI == null || (memberScopeE = classDescriptorI.E()) == null) {
            memberScopeE = MemberScope.Empty.f51825b;
        }
        SimpleType simpleTypeU = TypeUtils.u(this, memberScopeE, new c(this));
        Intrinsics.i(simpleTypeU, "makeUnsubstitutedType(...)");
        return simpleTypeU;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public TypeAliasDescriptor a() {
        DeclarationDescriptorWithSource declarationDescriptorWithSourceA = super.a();
        Intrinsics.h(declarationDescriptorWithSourceA, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeAliasDescriptor");
        return (TypeAliasDescriptor) declarationDescriptorWithSourceA;
    }

    public final Collection L0() {
        ClassDescriptor classDescriptorI = i();
        if (classDescriptorI == null) {
            return kotlin.collections.f.k();
        }
        Collection<ClassConstructorDescriptor> collectionL = classDescriptorI.l();
        Intrinsics.i(collectionL, "getConstructors(...)");
        ArrayList arrayList = new ArrayList();
        for (ClassConstructorDescriptor classConstructorDescriptor : collectionL) {
            TypeAliasConstructorDescriptorImpl.Companion companion = TypeAliasConstructorDescriptorImpl.M0;
            StorageManager storageManager = this.f49835i0;
            Intrinsics.g(classConstructorDescriptor);
            TypeAliasConstructorDescriptor typeAliasConstructorDescriptorB = companion.b(storageManager, this, classConstructorDescriptor);
            if (typeAliasConstructorDescriptorB != null) {
                arrayList.add(typeAliasConstructorDescriptorB);
            }
        }
        return arrayList;
    }

    protected abstract List M0();

    public final void N0(List declaredTypeParameters) {
        Intrinsics.j(declaredTypeParameters, "declaredTypeParameters");
        this.f49838l0 = declaredTypeParameters;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    public Object T(DeclarationDescriptorVisitor visitor, Object obj) {
        Intrinsics.j(visitor, "visitor");
        return visitor.i(this, obj);
    }

    protected final StorageManager a0() {
        return this.f49835i0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean f0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility
    public DescriptorVisibility getVisibility() {
        return this.f49836j0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean isExternal() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    public TypeConstructor k() {
        return this.f49839m0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean o0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    public List q() {
        List list = this.f49838l0;
        if (list != null) {
            return list;
        }
        Intrinsics.B("declaredTypeParametersImpl");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl
    public String toString() {
        return "typealias " + getName().f();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    public boolean u() {
        return TypeUtils.c(w0(), new b(this));
    }
}
