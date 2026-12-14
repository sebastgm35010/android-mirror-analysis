package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.f;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
public class JavaClassConstructorDescriptor extends ClassConstructorDescriptorImpl implements JavaCallableMemberDescriptor {
    private Boolean J0;
    private Boolean K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected JavaClassConstructorDescriptor(ClassDescriptor classDescriptor, JavaClassConstructorDescriptor javaClassConstructorDescriptor, Annotations annotations, boolean z6, CallableMemberDescriptor.Kind kind, SourceElement sourceElement) {
        super(classDescriptor, javaClassConstructorDescriptor, annotations, z6, kind, sourceElement);
        if (classDescriptor == null) {
            m0(0);
        }
        if (annotations == null) {
            m0(1);
        }
        if (kind == null) {
            m0(2);
        }
        if (sourceElement == null) {
            m0(3);
        }
        this.J0 = null;
        this.K0 = null;
    }

    private static /* synthetic */ void m0(int i7) {
        String str = (i7 == 11 || i7 == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 11 || i7 == 18) ? 2 : 3];
        switch (i7) {
            case 1:
            case 5:
            case 9:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 10:
                objArr[0] = "source";
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 7:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i7 == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i7 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i7) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "createJavaConstructor";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 != 11 && i7 != 18) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static JavaClassConstructorDescriptor o1(ClassDescriptor classDescriptor, Annotations annotations, boolean z6, SourceElement sourceElement) {
        if (classDescriptor == null) {
            m0(4);
        }
        if (annotations == null) {
            m0(5);
        }
        if (sourceElement == null) {
            m0(6);
        }
        return new JavaClassConstructorDescriptor(classDescriptor, null, annotations, z6, CallableMemberDescriptor.Kind.DECLARATION, sourceElement);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl
    public boolean L0() {
        return this.J0.booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl
    public void T0(boolean z6) {
        this.J0 = Boolean.valueOf(z6);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl
    public void U0(boolean z6) {
        this.K0 = Boolean.valueOf(z6);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public boolean l0() {
        return this.K0.booleanValue();
    }

    protected JavaClassConstructorDescriptor n1(ClassDescriptor classDescriptor, JavaClassConstructorDescriptor javaClassConstructorDescriptor, CallableMemberDescriptor.Kind kind, SourceElement sourceElement, Annotations annotations) {
        if (classDescriptor == null) {
            m0(12);
        }
        if (kind == null) {
            m0(13);
        }
        if (sourceElement == null) {
            m0(14);
        }
        if (annotations == null) {
            m0(15);
        }
        return new JavaClassConstructorDescriptor(classDescriptor, javaClassConstructorDescriptor, annotations, this.I0, kind, sourceElement);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl
    /* JADX INFO: renamed from: p1, reason: merged with bridge method [inline-methods] */
    public JavaClassConstructorDescriptor G0(DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.Kind kind, Name name, Annotations annotations, SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m0(7);
        }
        if (kind == null) {
            m0(8);
        }
        if (annotations == null) {
            m0(9);
        }
        if (sourceElement == null) {
            m0(10);
        }
        if (kind == CallableMemberDescriptor.Kind.DECLARATION || kind == CallableMemberDescriptor.Kind.SYNTHESIZED) {
            JavaClassConstructorDescriptor javaClassConstructorDescriptorN1 = n1((ClassDescriptor) declarationDescriptor, (JavaClassConstructorDescriptor) functionDescriptor, kind, sourceElement, annotations);
            javaClassConstructorDescriptorN1.T0(L0());
            javaClassConstructorDescriptorN1.U0(l0());
            return javaClassConstructorDescriptorN1;
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + declarationDescriptor + "\nkind: " + kind);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor
    /* JADX INFO: renamed from: q1, reason: merged with bridge method [inline-methods] */
    public JavaClassConstructorDescriptor h0(KotlinType kotlinType, List list, KotlinType kotlinType2, Pair pair) {
        if (list == null) {
            m0(16);
        }
        if (kotlinType2 == null) {
            m0(17);
        }
        JavaClassConstructorDescriptor javaClassConstructorDescriptorG0 = G0(b(), null, getKind(), null, getAnnotations(), getSource());
        javaClassConstructorDescriptorG0.M0(kotlinType == null ? null : DescriptorFactory.i(javaClassConstructorDescriptorG0, kotlinType, Annotations.f49796c0.b()), Z(), f.k(), getTypeParameters(), UtilKt.a(list, g(), javaClassConstructorDescriptorG0), kotlinType2, f(), getVisibility());
        if (pair != null) {
            javaClassConstructorDescriptorG0.P0((CallableDescriptor.UserDataKey) pair.h(), pair.i());
        }
        return javaClassConstructorDescriptorG0;
    }
}
