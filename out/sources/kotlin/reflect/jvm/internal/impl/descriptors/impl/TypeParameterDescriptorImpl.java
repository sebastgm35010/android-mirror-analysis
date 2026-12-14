package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes7.dex */
public class TypeParameterDescriptorImpl extends AbstractTypeParameterDescriptor {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final Function1 f50020o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final List f50021p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f50022q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TypeParameterDescriptorImpl(DeclarationDescriptor declarationDescriptor, Annotations annotations, boolean z6, Variance variance, Name name, int i7, SourceElement sourceElement, Function1 function1, SupertypeLoopChecker supertypeLoopChecker, StorageManager storageManager) {
        super(storageManager, declarationDescriptor, annotations, name, variance, z6, i7, sourceElement, supertypeLoopChecker);
        if (declarationDescriptor == null) {
            m0(19);
        }
        if (annotations == null) {
            m0(20);
        }
        if (variance == null) {
            m0(21);
        }
        if (name == null) {
            m0(22);
        }
        if (sourceElement == null) {
            m0(23);
        }
        if (supertypeLoopChecker == null) {
            m0(24);
        }
        if (storageManager == null) {
            m0(25);
        }
        this.f50021p0 = new ArrayList(1);
        this.f50022q0 = false;
        this.f50020o0 = function1;
    }

    private void I0() {
        if (this.f50022q0) {
            return;
        }
        throw new IllegalStateException("Type parameter descriptor is not initialized: " + P0());
    }

    private void J0() {
        if (this.f50022q0) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + P0());
        }
    }

    public static TypeParameterDescriptorImpl K0(DeclarationDescriptor declarationDescriptor, Annotations annotations, boolean z6, Variance variance, Name name, int i7, SourceElement sourceElement, Function1 function1, SupertypeLoopChecker supertypeLoopChecker, StorageManager storageManager) {
        if (declarationDescriptor == null) {
            m0(12);
        }
        if (annotations == null) {
            m0(13);
        }
        if (variance == null) {
            m0(14);
        }
        if (name == null) {
            m0(15);
        }
        if (sourceElement == null) {
            m0(16);
        }
        if (supertypeLoopChecker == null) {
            m0(17);
        }
        if (storageManager == null) {
            m0(18);
        }
        return new TypeParameterDescriptorImpl(declarationDescriptor, annotations, z6, variance, name, i7, sourceElement, function1, supertypeLoopChecker, storageManager);
    }

    public static TypeParameterDescriptorImpl L0(DeclarationDescriptor declarationDescriptor, Annotations annotations, boolean z6, Variance variance, Name name, int i7, SourceElement sourceElement, StorageManager storageManager) {
        if (declarationDescriptor == null) {
            m0(6);
        }
        if (annotations == null) {
            m0(7);
        }
        if (variance == null) {
            m0(8);
        }
        if (name == null) {
            m0(9);
        }
        if (sourceElement == null) {
            m0(10);
        }
        if (storageManager == null) {
            m0(11);
        }
        return K0(declarationDescriptor, annotations, z6, variance, name, i7, sourceElement, null, SupertypeLoopChecker.EMPTY.f49769a, storageManager);
    }

    public static TypeParameterDescriptor M0(DeclarationDescriptor declarationDescriptor, Annotations annotations, boolean z6, Variance variance, Name name, int i7, StorageManager storageManager) {
        if (declarationDescriptor == null) {
            m0(0);
        }
        if (annotations == null) {
            m0(1);
        }
        if (variance == null) {
            m0(2);
        }
        if (name == null) {
            m0(3);
        }
        if (storageManager == null) {
            m0(4);
        }
        TypeParameterDescriptorImpl typeParameterDescriptorImplL0 = L0(declarationDescriptor, annotations, z6, variance, name, i7, SourceElement.f49767a, storageManager);
        typeParameterDescriptorImplL0.H0(DescriptorUtilsKt.m(declarationDescriptor).y());
        typeParameterDescriptorImplL0.Q0();
        return typeParameterDescriptorImplL0;
    }

    private void N0(KotlinType kotlinType) {
        if (KotlinTypeKt.a(kotlinType)) {
            return;
        }
        this.f50021p0.add(kotlinType);
    }

    private String P0() {
        return getName() + " declared in " + DescriptorUtils.m(b());
    }

    private static /* synthetic */ void m0(int i7) {
        String str = (i7 == 5 || i7 == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 5 || i7 == 28) ? 2 : 3];
        switch (i7) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case 22:
                objArr[0] = "name";
                break;
            case 4:
            case 11:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 16:
            case 23:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i7 == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i7 != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i7) {
            case 5:
            case 28:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 != 5 && i7 != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor
    protected void F0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m0(27);
        }
        Function1 function1 = this.f50020o0;
        if (function1 == null) {
            return;
        }
        function1.invoke(kotlinType);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor
    protected List G0() {
        I0();
        List list = this.f50021p0;
        if (list == null) {
            m0(28);
        }
        return list;
    }

    public void H0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m0(26);
        }
        J0();
        N0(kotlinType);
    }

    public boolean O0() {
        return this.f50022q0;
    }

    public void Q0() {
        J0();
        this.f50022q0 = true;
    }
}
