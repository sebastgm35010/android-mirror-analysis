package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.types.DefaultTypeAttributeTranslator;
import kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes7.dex */
public class LazySubstitutingClassDescriptor extends ModuleAwareClassDescriptor {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final ModuleAwareClassDescriptor f49939f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final TypeSubstitutor f49940g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private TypeSubstitutor f49941h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private List f49942i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private List f49943j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private TypeConstructor f49944k0;

    class a implements Function1 {
        a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(TypeParameterDescriptor typeParameterDescriptor) {
            return Boolean.valueOf(!typeParameterDescriptor.B());
        }
    }

    class b implements Function1 {
        b() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleType invoke(SimpleType simpleType) {
            return LazySubstitutingClassDescriptor.this.H0(simpleType);
        }
    }

    public LazySubstitutingClassDescriptor(ModuleAwareClassDescriptor moduleAwareClassDescriptor, TypeSubstitutor typeSubstitutor) {
        this.f49939f0 = moduleAwareClassDescriptor;
        this.f49940g0 = typeSubstitutor;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b  */
    private static /* synthetic */ void C0(int i7) {
        String str = (i7 == 2 || i7 == 3 || i7 == 5 || i7 == 6 || i7 == 8 || i7 == 10 || i7 == 13 || i7 == 23) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i7 == 2 || i7 == 3 || i7 == 5 || i7 == 6 || i7 == 8 || i7 == 10 || i7 == 13 || i7 == 23) ? 3 : 2];
        if (i7 == 2) {
            objArr[0] = "typeArguments";
        } else if (i7 == 3) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i7 == 5) {
            objArr[0] = "typeSubstitution";
        } else if (i7 == 6) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i7 == 8) {
            objArr[0] = "typeArguments";
        } else if (i7 == 10) {
            objArr[0] = "typeSubstitution";
        } else if (i7 == 13) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i7 != 23) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
        } else {
            objArr[0] = "substitutor";
        }
        switch (i7) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 10:
            case 13:
            case 23:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 11:
                objArr[1] = "getMemberScope";
                break;
            case 12:
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getDefaultType";
                break;
            case 17:
                objArr[1] = "getContextReceivers";
                break;
            case 18:
                objArr[1] = "getConstructors";
                break;
            case 19:
                objArr[1] = "getAnnotations";
                break;
            case 20:
                objArr[1] = "getName";
                break;
            case 21:
                objArr[1] = "getOriginal";
                break;
            case 22:
                objArr[1] = "getContainingDeclaration";
                break;
            case 24:
                objArr[1] = "substitute";
                break;
            case 25:
                objArr[1] = "getKind";
                break;
            case 26:
                objArr[1] = "getModality";
                break;
            case 27:
                objArr[1] = "getVisibility";
                break;
            case 28:
                objArr[1] = "getUnsubstitutedInnerClassesScope";
                break;
            case 29:
                objArr[1] = "getSource";
                break;
            case 30:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 31:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "getTypeConstructor";
                break;
        }
        if (i7 == 2 || i7 == 3 || i7 == 5 || i7 == 6 || i7 == 8 || i7 == 10) {
            objArr[2] = "getMemberScope";
        } else if (i7 == 13) {
            objArr[2] = "getUnsubstitutedMemberScope";
        } else if (i7 == 23) {
            objArr[2] = "substitute";
        }
        String str2 = String.format(str, objArr);
        if (i7 != 2 && i7 != 3 && i7 != 5 && i7 != 6 && i7 != 8 && i7 != 10 && i7 != 13 && i7 != 23) {
            throw new IllegalStateException(str2);
        }
        throw new IllegalArgumentException(str2);
    }

    private TypeSubstitutor F0() {
        if (this.f49941h0 == null) {
            if (this.f49940g0.k()) {
                this.f49941h0 = this.f49940g0;
            } else {
                List parameters = this.f49939f0.k().getParameters();
                this.f49942i0 = new ArrayList(parameters.size());
                this.f49941h0 = DescriptorSubstitutor.b(parameters, this.f49940g0.j(), this, this.f49942i0);
                this.f49943j0 = CollectionsKt___CollectionsKt.c0(this.f49942i0, new a());
            }
        }
        return this.f49941h0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SimpleType H0(SimpleType simpleType) {
        return (simpleType == null || this.f49940g0.k()) ? simpleType : (SimpleType) F0().p(simpleType, Variance.INVARIANT);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public MemberScope D() {
        MemberScope memberScopeD = this.f49939f0.D();
        if (memberScopeD == null) {
            C0(28);
        }
        return memberScopeD;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean D0() {
        return this.f49939f0.D0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public MemberScope E() {
        MemberScope memberScopeN0 = n0(DescriptorUtilsKt.r(DescriptorUtils.g(this.f49939f0)));
        if (memberScopeN0 == null) {
            C0(12);
        }
        return memberScopeN0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor c(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            C0(23);
        }
        return typeSubstitutor.k() ? this : new LazySubstitutingClassDescriptor(this, TypeSubstitutor.h(typeSubstitutor.j(), F0().j()));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public ReceiverParameterDescriptor R() {
        throw new UnsupportedOperationException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public Collection S() {
        Collection collectionS = this.f49939f0.S();
        if (collectionS == null) {
            C0(31);
        }
        return collectionS;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    public Object T(DeclarationDescriptorVisitor declarationDescriptorVisitor, Object obj) {
        return declarationDescriptorVisitor.a(this, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    public DeclarationDescriptor b() {
        DeclarationDescriptor declarationDescriptorB = this.f49939f0.b();
        if (declarationDescriptorB == null) {
            C0(22);
        }
        return declarationDescriptorB;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public ValueClassRepresentation d0() {
        ValueClassRepresentation valueClassRepresentationD0 = this.f49939f0.d0();
        if (valueClassRepresentationD0 == null) {
            return null;
        }
        return valueClassRepresentationD0.b(new b());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public Modality f() {
        Modality modalityF = this.f49939f0.f();
        if (modalityF == null) {
            C0(26);
        }
        return modalityF;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean f0() {
        return this.f49939f0.f0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public List g0() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            C0(17);
        }
        return listEmptyList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    public Annotations getAnnotations() {
        Annotations annotations = this.f49939f0.getAnnotations();
        if (annotations == null) {
            C0(19);
        }
        return annotations;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public ClassKind getKind() {
        ClassKind kind = this.f49939f0.getKind();
        if (kind == null) {
            C0(25);
        }
        return kind;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Named
    public Name getName() {
        Name name = this.f49939f0.getName();
        if (name == null) {
            C0(20);
        }
        return name;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        SourceElement sourceElement = SourceElement.f49767a;
        if (sourceElement == null) {
            C0(29);
        }
        return sourceElement;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility
    public DescriptorVisibility getVisibility() {
        DescriptorVisibility visibility = this.f49939f0.getVisibility();
        if (visibility == null) {
            C0(27);
        }
        return visibility;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean i0() {
        return this.f49939f0.i0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean isExternal() {
        return this.f49939f0.isExternal();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean isInline() {
        return this.f49939f0.isInline();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    public TypeConstructor k() {
        TypeConstructor typeConstructorK = this.f49939f0.k();
        if (this.f49940g0.k()) {
            if (typeConstructorK == null) {
                C0(0);
            }
            return typeConstructorK;
        }
        if (this.f49944k0 == null) {
            TypeSubstitutor typeSubstitutorF0 = F0();
            Collection collectionE = typeConstructorK.e();
            ArrayList arrayList = new ArrayList(collectionE.size());
            Iterator it = collectionE.iterator();
            while (it.hasNext()) {
                arrayList.add(typeSubstitutorF0.p((KotlinType) it.next(), Variance.INVARIANT));
            }
            this.f49944k0 = new ClassTypeConstructorImpl(this, this.f49942i0, arrayList, LockBasedStorageManager.f52150e);
        }
        TypeConstructor typeConstructor = this.f49944k0;
        if (typeConstructor == null) {
            C0(1);
        }
        return typeConstructor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean k0() {
        return this.f49939f0.k0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public Collection l() {
        Collection<ClassConstructorDescriptor> collectionL = this.f49939f0.l();
        ArrayList arrayList = new ArrayList(collectionL.size());
        for (ClassConstructorDescriptor classConstructorDescriptor : collectionL) {
            arrayList.add(((ClassConstructorDescriptor) classConstructorDescriptor.j().i(classConstructorDescriptor.F0()).q(classConstructorDescriptor.f()).p(classConstructorDescriptor.getVisibility()).s(classConstructorDescriptor.getKind()).j(false).build()).c(F0()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
    public MemberScope m0(TypeSubstitution typeSubstitution, KotlinTypeRefiner kotlinTypeRefiner) {
        if (typeSubstitution == null) {
            C0(5);
        }
        if (kotlinTypeRefiner == null) {
            C0(6);
        }
        MemberScope memberScopeM0 = this.f49939f0.m0(typeSubstitution, kotlinTypeRefiner);
        if (!this.f49940g0.k()) {
            return new SubstitutingScope(memberScopeM0, F0());
        }
        if (memberScopeM0 == null) {
            C0(7);
        }
        return memberScopeM0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
    public MemberScope n0(KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            C0(13);
        }
        MemberScope memberScopeN0 = this.f49939f0.n0(kotlinTypeRefiner);
        if (!this.f49940g0.k()) {
            return new SubstitutingScope(memberScopeN0, F0());
        }
        if (memberScopeN0 == null) {
            C0(14);
        }
        return memberScopeN0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean o0() {
        return this.f49939f0.o0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    public SimpleType p() {
        SimpleType simpleTypeM = KotlinTypeFactory.m(DefaultTypeAttributeTranslator.f52201a.a(getAnnotations(), null, null), k(), TypeUtils.g(k().getParameters()), false, E());
        if (simpleTypeM == null) {
            C0(16);
        }
        return simpleTypeM;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public MemberScope p0() {
        MemberScope memberScopeP0 = this.f49939f0.p0();
        if (memberScopeP0 == null) {
            C0(15);
        }
        return memberScopeP0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    public List q() {
        F0();
        List list = this.f49943j0;
        if (list == null) {
            C0(30);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public ClassDescriptor q0() {
        return this.f49939f0.q0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean r() {
        return this.f49939f0.r();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public MemberScope t0(TypeSubstitution typeSubstitution) {
        if (typeSubstitution == null) {
            C0(10);
        }
        MemberScope memberScopeM0 = m0(typeSubstitution, DescriptorUtilsKt.r(DescriptorUtils.g(this)));
        if (memberScopeM0 == null) {
            C0(11);
        }
        return memberScopeM0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    public boolean u() {
        return this.f49939f0.u();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public ClassConstructorDescriptor w() {
        return this.f49939f0.w();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public ClassDescriptor F0() {
        ClassDescriptor classDescriptorA = this.f49939f0.F0();
        if (classDescriptorA == null) {
            C0(21);
        }
        return classDescriptorA;
    }
}
