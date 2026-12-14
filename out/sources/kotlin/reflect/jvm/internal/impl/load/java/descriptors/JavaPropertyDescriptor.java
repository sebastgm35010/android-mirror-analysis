package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.f;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstUtil;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeEnhancementKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
public class JavaPropertyDescriptor extends PropertyDescriptorImpl implements JavaCallableMemberDescriptor {
    private final boolean G0;
    private final Pair H0;
    private KotlinType I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected JavaPropertyDescriptor(DeclarationDescriptor declarationDescriptor, Annotations annotations, Modality modality, DescriptorVisibility descriptorVisibility, boolean z6, Name name, SourceElement sourceElement, PropertyDescriptor propertyDescriptor, CallableMemberDescriptor.Kind kind, boolean z7, Pair pair) {
        super(declarationDescriptor, propertyDescriptor, annotations, modality, descriptorVisibility, z6, name, kind, sourceElement, false, false, false, false, false, false);
        if (declarationDescriptor == null) {
            m0(0);
        }
        if (annotations == null) {
            m0(1);
        }
        if (modality == null) {
            m0(2);
        }
        if (descriptorVisibility == null) {
            m0(3);
        }
        if (name == null) {
            m0(4);
        }
        if (sourceElement == null) {
            m0(5);
        }
        if (kind == null) {
            m0(6);
        }
        this.I0 = null;
        this.G0 = z7;
        this.H0 = pair;
    }

    public static JavaPropertyDescriptor b1(DeclarationDescriptor declarationDescriptor, Annotations annotations, Modality modality, DescriptorVisibility descriptorVisibility, boolean z6, Name name, SourceElement sourceElement, boolean z7) {
        if (declarationDescriptor == null) {
            m0(7);
        }
        if (annotations == null) {
            m0(8);
        }
        if (modality == null) {
            m0(9);
        }
        if (descriptorVisibility == null) {
            m0(10);
        }
        if (name == null) {
            m0(11);
        }
        if (sourceElement == null) {
            m0(12);
        }
        return new JavaPropertyDescriptor(declarationDescriptor, annotations, modality, descriptorVisibility, z6, name, sourceElement, null, CallableMemberDescriptor.Kind.DECLARATION, z7, null);
    }

    private static /* synthetic */ void m0(int i7) {
        String str = i7 != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i7 != 21 ? 3 : 2];
        switch (i7) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 18:
                objArr[0] = "source";
                break;
            case 6:
            case 16:
                objArr[0] = "kind";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i7 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i7) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 == 21) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public Object K(CallableDescriptor.UserDataKey userDataKey) {
        Pair pair = this.H0;
        if (pair == null || !((CallableDescriptor.UserDataKey) pair.h()).equals(userDataKey)) {
            return null;
        }
        return this.H0.i();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl
    protected PropertyDescriptorImpl L0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility descriptorVisibility, PropertyDescriptor propertyDescriptor, CallableMemberDescriptor.Kind kind, Name name, SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m0(13);
        }
        if (modality == null) {
            m0(14);
        }
        if (descriptorVisibility == null) {
            m0(15);
        }
        if (kind == null) {
            m0(16);
        }
        if (name == null) {
            m0(17);
        }
        if (sourceElement == null) {
            m0(18);
        }
        return new JavaPropertyDescriptor(declarationDescriptor, getAnnotations(), modality, descriptorVisibility, z(), name, sourceElement, propertyDescriptor, kind, this.G0, this.H0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl
    public void V0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m0(22);
        }
        this.I0 = kotlinType;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor
    public JavaCallableMemberDescriptor h0(KotlinType kotlinType, List list, KotlinType kotlinType2, Pair pair) {
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl;
        PropertySetterDescriptorImpl propertySetterDescriptorImpl;
        if (list == null) {
            m0(19);
        }
        if (kotlinType2 == null) {
            m0(20);
        }
        PropertyDescriptor propertyDescriptorF0 = a() == this ? null : a();
        JavaPropertyDescriptor javaPropertyDescriptor = new JavaPropertyDescriptor(b(), getAnnotations(), f(), getVisibility(), z(), getName(), getSource(), propertyDescriptorF0, getKind(), this.G0, pair);
        PropertyGetterDescriptorImpl getter = getGetter();
        if (getter != null) {
            propertyGetterDescriptorImpl = propertyGetterDescriptorImpl;
            PropertyGetterDescriptorImpl propertyGetterDescriptorImpl2 = new PropertyGetterDescriptorImpl(javaPropertyDescriptor, getter.getAnnotations(), getter.f(), getter.getVisibility(), getter.V(), getter.isExternal(), getter.isInline(), getKind(), propertyDescriptorF0 == null ? null : propertyDescriptorF0.getGetter(), getter.getSource());
            propertyGetterDescriptorImpl.I0(getter.v0());
            propertyGetterDescriptorImpl.L0(kotlinType2);
        } else {
            propertyGetterDescriptorImpl = null;
        }
        PropertySetterDescriptor setter = getSetter();
        if (setter != null) {
            PropertySetterDescriptorImpl propertySetterDescriptorImpl2 = new PropertySetterDescriptorImpl(javaPropertyDescriptor, setter.getAnnotations(), setter.f(), setter.getVisibility(), setter.V(), setter.isExternal(), setter.isInline(), getKind(), propertyDescriptorF0 == null ? null : propertyDescriptorF0.getSetter(), setter.getSource());
            propertySetterDescriptorImpl2.I0(propertySetterDescriptorImpl2.v0());
            propertySetterDescriptorImpl2.M0((ValueParameterDescriptor) setter.g().get(0));
            propertySetterDescriptorImpl = propertySetterDescriptorImpl2;
        } else {
            propertySetterDescriptorImpl = null;
        }
        javaPropertyDescriptor.R0(propertyGetterDescriptorImpl, propertySetterDescriptorImpl, L(), A());
        javaPropertyDescriptor.W0(S0());
        Function0 function0 = this.f50034l0;
        if (function0 != null) {
            javaPropertyDescriptor.G0(this.f50033k0, function0);
        }
        javaPropertyDescriptor.O(e());
        javaPropertyDescriptor.X0(kotlinType2, getTypeParameters(), Z(), kotlinType == null ? null : DescriptorFactory.i(this, kotlinType, Annotations.f49796c0.b()), f.k());
        return javaPropertyDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor
    public boolean isConst() {
        KotlinType type = getType();
        return this.G0 && ConstUtil.a(type) && (!TypeEnhancementKt.i(type) || KotlinBuiltIns.v0(type));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public boolean l0() {
        return false;
    }
}
