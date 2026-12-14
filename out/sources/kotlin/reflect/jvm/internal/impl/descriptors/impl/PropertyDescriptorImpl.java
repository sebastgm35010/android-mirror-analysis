package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ContextReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ExtensionReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ImplicitContextReceiver;
import kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

/* JADX INFO: loaded from: classes7.dex */
public class PropertyDescriptorImpl extends VariableDescriptorWithInitializerImpl implements PropertyDescriptor {
    private List A0;
    private PropertyGetterDescriptorImpl B0;
    private PropertySetterDescriptor C0;
    private boolean D0;
    private FieldDescriptor E0;
    private FieldDescriptor F0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final Modality f49985m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private DescriptorVisibility f49986n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private Collection f49987o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final PropertyDescriptor f49988p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final CallableMemberDescriptor.Kind f49989q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final boolean f49990r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final boolean f49991s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final boolean f49992t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final boolean f49993u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private final boolean f49994v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private final boolean f49995w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private List f49996x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private ReceiverParameterDescriptor f49997y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private ReceiverParameterDescriptor f49998z0;

    public class CopyConfiguration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private DeclarationDescriptor f49999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Modality f50000b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private DescriptorVisibility f50001c;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CallableMemberDescriptor.Kind f50004f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ReceiverParameterDescriptor f50007i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Name f50009k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private KotlinType f50010l;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private PropertyDescriptor f50002d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f50003e = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private TypeSubstitution f50005g = TypeSubstitution.f52287b;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f50006h = true;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private List f50008j = null;

        public CopyConfiguration() {
            this.f49999a = PropertyDescriptorImpl.this.b();
            this.f50000b = PropertyDescriptorImpl.this.f();
            this.f50001c = PropertyDescriptorImpl.this.getVisibility();
            this.f50004f = PropertyDescriptorImpl.this.getKind();
            this.f50007i = PropertyDescriptorImpl.this.f49997y0;
            this.f50009k = PropertyDescriptorImpl.this.getName();
            this.f50010l = PropertyDescriptorImpl.this.getType();
        }

        private static /* synthetic */ void a(int i7) {
            String str = (i7 == 1 || i7 == 2 || i7 == 3 || i7 == 5 || i7 == 7 || i7 == 9 || i7 == 11 || i7 == 19 || i7 == 13 || i7 == 14 || i7 == 16 || i7 == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i7 == 1 || i7 == 2 || i7 == 3 || i7 == 5 || i7 == 7 || i7 == 9 || i7 == 11 || i7 == 19 || i7 == 13 || i7 == 14 || i7 == 16 || i7 == 17) ? 2 : 3];
            switch (i7) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                    break;
                case 4:
                    objArr[0] = "type";
                    break;
                case 6:
                    objArr[0] = "modality";
                    break;
                case 8:
                    objArr[0] = "visibility";
                    break;
                case 10:
                    objArr[0] = "kind";
                    break;
                case 12:
                    objArr[0] = "typeParameters";
                    break;
                case 15:
                    objArr[0] = "substitution";
                    break;
                case 18:
                    objArr[0] = "name";
                    break;
                default:
                    objArr[0] = "owner";
                    break;
            }
            if (i7 == 1) {
                objArr[1] = "setOwner";
            } else if (i7 == 2) {
                objArr[1] = "setOriginal";
            } else if (i7 == 3) {
                objArr[1] = "setPreserveSourceElement";
            } else if (i7 == 5) {
                objArr[1] = "setReturnType";
            } else if (i7 == 7) {
                objArr[1] = "setModality";
            } else if (i7 == 9) {
                objArr[1] = "setVisibility";
            } else if (i7 == 11) {
                objArr[1] = "setKind";
            } else if (i7 == 19) {
                objArr[1] = "setName";
            } else if (i7 == 13) {
                objArr[1] = "setTypeParameters";
            } else if (i7 == 14) {
                objArr[1] = "setDispatchReceiverParameter";
            } else if (i7 == 16) {
                objArr[1] = "setSubstitution";
            } else if (i7 != 17) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
            } else {
                objArr[1] = "setCopyOverrides";
            }
            switch (i7) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    break;
                case 4:
                    objArr[2] = "setReturnType";
                    break;
                case 6:
                    objArr[2] = "setModality";
                    break;
                case 8:
                    objArr[2] = "setVisibility";
                    break;
                case 10:
                    objArr[2] = "setKind";
                    break;
                case 12:
                    objArr[2] = "setTypeParameters";
                    break;
                case 15:
                    objArr[2] = "setSubstitution";
                    break;
                case 18:
                    objArr[2] = "setName";
                    break;
                default:
                    objArr[2] = "setOwner";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i7 != 1 && i7 != 2 && i7 != 3 && i7 != 5 && i7 != 7 && i7 != 9 && i7 != 11 && i7 != 19 && i7 != 13 && i7 != 14 && i7 != 16 && i7 != 17) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        public PropertyDescriptor n() {
            return PropertyDescriptorImpl.this.M0(this);
        }

        PropertyGetterDescriptor o() {
            PropertyDescriptor propertyDescriptor = this.f50002d;
            if (propertyDescriptor == null) {
                return null;
            }
            return propertyDescriptor.getGetter();
        }

        PropertySetterDescriptor p() {
            PropertyDescriptor propertyDescriptor = this.f50002d;
            if (propertyDescriptor == null) {
                return null;
            }
            return propertyDescriptor.getSetter();
        }

        public CopyConfiguration q(boolean z6) {
            this.f50006h = z6;
            return this;
        }

        public CopyConfiguration r(CallableMemberDescriptor.Kind kind) {
            if (kind == null) {
                a(10);
            }
            this.f50004f = kind;
            return this;
        }

        public CopyConfiguration s(Modality modality) {
            if (modality == null) {
                a(6);
            }
            this.f50000b = modality;
            return this;
        }

        public CopyConfiguration t(CallableMemberDescriptor callableMemberDescriptor) {
            this.f50002d = (PropertyDescriptor) callableMemberDescriptor;
            return this;
        }

        public CopyConfiguration u(DeclarationDescriptor declarationDescriptor) {
            if (declarationDescriptor == null) {
                a(0);
            }
            this.f49999a = declarationDescriptor;
            return this;
        }

        public CopyConfiguration v(TypeSubstitution typeSubstitution) {
            if (typeSubstitution == null) {
                a(15);
            }
            this.f50005g = typeSubstitution;
            return this;
        }

        public CopyConfiguration w(DescriptorVisibility descriptorVisibility) {
            if (descriptorVisibility == null) {
                a(8);
            }
            this.f50001c = descriptorVisibility;
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected PropertyDescriptorImpl(DeclarationDescriptor declarationDescriptor, PropertyDescriptor propertyDescriptor, Annotations annotations, Modality modality, DescriptorVisibility descriptorVisibility, boolean z6, Name name, CallableMemberDescriptor.Kind kind, SourceElement sourceElement, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12) {
        super(declarationDescriptor, annotations, name, null, z6, sourceElement);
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
        if (kind == null) {
            m0(5);
        }
        if (sourceElement == null) {
            m0(6);
        }
        this.f49987o0 = null;
        this.f49996x0 = Collections.emptyList();
        this.f49985m0 = modality;
        this.f49986n0 = descriptorVisibility;
        this.f49988p0 = propertyDescriptor == null ? this : propertyDescriptor;
        this.f49989q0 = kind;
        this.f49990r0 = z7;
        this.f49991s0 = z8;
        this.f49992t0 = z9;
        this.f49993u0 = z10;
        this.f49994v0 = z11;
        this.f49995w0 = z12;
    }

    public static PropertyDescriptorImpl K0(DeclarationDescriptor declarationDescriptor, Annotations annotations, Modality modality, DescriptorVisibility descriptorVisibility, boolean z6, Name name, CallableMemberDescriptor.Kind kind, SourceElement sourceElement, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12) {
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
        if (kind == null) {
            m0(12);
        }
        if (sourceElement == null) {
            m0(13);
        }
        return new PropertyDescriptorImpl(declarationDescriptor, null, annotations, modality, descriptorVisibility, z6, name, kind, sourceElement, z7, z8, z9, z10, z11, z12);
    }

    private SourceElement O0(boolean z6, PropertyDescriptor propertyDescriptor) {
        SourceElement source;
        if (z6) {
            if (propertyDescriptor == null) {
                propertyDescriptor = F0();
            }
            source = propertyDescriptor.getSource();
        } else {
            source = SourceElement.f49767a;
        }
        if (source == null) {
            m0(28);
        }
        return source;
    }

    private static FunctionDescriptor P0(TypeSubstitutor typeSubstitutor, PropertyAccessorDescriptor propertyAccessorDescriptor) {
        if (typeSubstitutor == null) {
            m0(30);
        }
        if (propertyAccessorDescriptor == null) {
            m0(31);
        }
        if (propertyAccessorDescriptor.v0() != null) {
            return propertyAccessorDescriptor.v0().c(typeSubstitutor);
        }
        return null;
    }

    private static DescriptorVisibility U0(DescriptorVisibility descriptorVisibility, CallableMemberDescriptor.Kind kind) {
        return (kind == CallableMemberDescriptor.Kind.FAKE_OVERRIDE && DescriptorVisibilities.g(descriptorVisibility.f())) ? DescriptorVisibilities.f49730h : descriptorVisibility;
    }

    private static ReceiverParameterDescriptor Z0(TypeSubstitutor typeSubstitutor, PropertyDescriptor propertyDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor) {
        KotlinType kotlinTypeP = typeSubstitutor.p(receiverParameterDescriptor.getType(), Variance.IN_VARIANCE);
        if (kotlinTypeP == null) {
            return null;
        }
        return new ReceiverParameterDescriptorImpl(propertyDescriptor, new ContextReceiver(propertyDescriptor, kotlinTypeP, ((ImplicitContextReceiver) receiverParameterDescriptor.getValue()).a(), receiverParameterDescriptor.getValue()), receiverParameterDescriptor.getAnnotations());
    }

    private static ReceiverParameterDescriptor a1(TypeSubstitutor typeSubstitutor, PropertyDescriptor propertyDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor) {
        KotlinType kotlinTypeP = typeSubstitutor.p(receiverParameterDescriptor.getType(), Variance.IN_VARIANCE);
        if (kotlinTypeP == null) {
            return null;
        }
        return new ReceiverParameterDescriptorImpl(propertyDescriptor, new ExtensionReceiver(propertyDescriptor, kotlinTypeP, receiverParameterDescriptor.getValue()), receiverParameterDescriptor.getAnnotations());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    private static /* synthetic */ void m0(int i7) {
        String str;
        int i8;
        if (i7 != 28 && i7 != 38 && i7 != 39 && i7 != 41 && i7 != 42) {
            switch (i7) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i7 != 28 && i7 != 38 && i7 != 39 && i7 != 41 && i7 != 42) {
            switch (i7) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    i8 = 2;
                    break;
                default:
                    i8 = 3;
                    break;
            }
        } else {
            i8 = 2;
        }
        Object[] objArr = new Object[i8];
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
            case 20:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 35:
                objArr[0] = "kind";
                break;
            case 6:
            case 13:
            case 37:
                objArr[0] = "source";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 14:
                objArr[0] = "inType";
                break;
            case 15:
            case 17:
                objArr[0] = "outType";
                break;
            case 16:
            case 18:
                objArr[0] = "typeParameters";
                break;
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                break;
            case 27:
                objArr[0] = "originalSubstitutor";
                break;
            case 29:
                objArr[0] = "copyConfiguration";
                break;
            case 30:
                objArr[0] = "substitutor";
                break;
            case 31:
                objArr[0] = "accessorDescriptor";
                break;
            case 32:
                objArr[0] = "newOwner";
                break;
            case 33:
                objArr[0] = "newModality";
                break;
            case 34:
                objArr[0] = "newVisibility";
                break;
            case 36:
                objArr[0] = "newName";
                break;
            case 40:
                objArr[0] = "overriddenDescriptors";
                break;
        }
        if (i7 == 28) {
            objArr[1] = "getSourceToUseForCopy";
        } else if (i7 == 38) {
            objArr[1] = "getOriginal";
        } else if (i7 == 39) {
            objArr[1] = "getKind";
        } else if (i7 == 41) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i7 != 42) {
            switch (i7) {
                case 21:
                    objArr[1] = "getTypeParameters";
                    break;
                case 22:
                    objArr[1] = "getContextReceiverParameters";
                    break;
                case 23:
                    objArr[1] = "getReturnType";
                    break;
                case 24:
                    objArr[1] = "getModality";
                    break;
                case 25:
                    objArr[1] = "getVisibility";
                    break;
                case 26:
                    objArr[1] = "getAccessors";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i7) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[2] = "create";
                break;
            case 14:
                objArr[2] = "setInType";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "setType";
                break;
            case 20:
                objArr[2] = "setVisibility";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                break;
            case 27:
                objArr[2] = "substitute";
                break;
            case 29:
                objArr[2] = "doSubstitute";
                break;
            case 30:
            case 31:
                objArr[2] = "getSubstitutedInitialSignatureDescriptor";
                break;
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 40:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 != 28 && i7 != 38 && i7 != 39 && i7 != 41 && i7 != 42) {
            switch (i7) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
    public FieldDescriptor A() {
        return this.F0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public PropertyDescriptor b0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility descriptorVisibility, CallableMemberDescriptor.Kind kind, boolean z6) {
        PropertyDescriptor propertyDescriptorN = T0().u(declarationDescriptor).t(null).s(modality).w(descriptorVisibility).r(kind).q(z6).n();
        if (propertyDescriptorN == null) {
            m0(42);
        }
        return propertyDescriptorN;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public Object K(CallableDescriptor.UserDataKey userDataKey) {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
    public FieldDescriptor L() {
        return this.E0;
    }

    protected PropertyDescriptorImpl L0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility descriptorVisibility, PropertyDescriptor propertyDescriptor, CallableMemberDescriptor.Kind kind, Name name, SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m0(32);
        }
        if (modality == null) {
            m0(33);
        }
        if (descriptorVisibility == null) {
            m0(34);
        }
        if (kind == null) {
            m0(35);
        }
        if (name == null) {
            m0(36);
        }
        if (sourceElement == null) {
            m0(37);
        }
        return new PropertyDescriptorImpl(declarationDescriptor, propertyDescriptor, getAnnotations(), modality, descriptorVisibility, z(), name, kind, sourceElement, z0(), isConst(), o0(), f0(), isExternal(), U());
    }

    protected PropertyDescriptor M0(CopyConfiguration copyConfiguration) {
        ReceiverParameterDescriptor receiverParameterDescriptor;
        Function0 function0;
        if (copyConfiguration == null) {
            m0(29);
        }
        PropertyDescriptorImpl propertyDescriptorImplL0 = L0(copyConfiguration.f49999a, copyConfiguration.f50000b, copyConfiguration.f50001c, copyConfiguration.f50002d, copyConfiguration.f50004f, copyConfiguration.f50009k, O0(copyConfiguration.f50003e, copyConfiguration.f50002d));
        List typeParameters = copyConfiguration.f50008j == null ? getTypeParameters() : copyConfiguration.f50008j;
        ArrayList arrayList = new ArrayList(typeParameters.size());
        TypeSubstitutor typeSubstitutorB = DescriptorSubstitutor.b(typeParameters, copyConfiguration.f50005g, propertyDescriptorImplL0, arrayList);
        KotlinType kotlinType = copyConfiguration.f50010l;
        KotlinType kotlinTypeP = typeSubstitutorB.p(kotlinType, Variance.OUT_VARIANCE);
        if (kotlinTypeP == null) {
            return null;
        }
        KotlinType kotlinTypeP2 = typeSubstitutorB.p(kotlinType, Variance.IN_VARIANCE);
        if (kotlinTypeP2 != null) {
            propertyDescriptorImplL0.V0(kotlinTypeP2);
        }
        ReceiverParameterDescriptor receiverParameterDescriptor2 = copyConfiguration.f50007i;
        if (receiverParameterDescriptor2 != null) {
            ReceiverParameterDescriptor receiverParameterDescriptorC = receiverParameterDescriptor2.c(typeSubstitutorB);
            if (receiverParameterDescriptorC == null) {
                return null;
            }
            receiverParameterDescriptor = receiverParameterDescriptorC;
        } else {
            receiverParameterDescriptor = null;
        }
        ReceiverParameterDescriptor receiverParameterDescriptor3 = this.f49998z0;
        ReceiverParameterDescriptor receiverParameterDescriptorA1 = receiverParameterDescriptor3 != null ? a1(typeSubstitutorB, propertyDescriptorImplL0, receiverParameterDescriptor3) : null;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = this.f49996x0.iterator();
        while (it.hasNext()) {
            ReceiverParameterDescriptor receiverParameterDescriptorZ0 = Z0(typeSubstitutorB, propertyDescriptorImplL0, (ReceiverParameterDescriptor) it.next());
            if (receiverParameterDescriptorZ0 != null) {
                arrayList2.add(receiverParameterDescriptorZ0);
            }
        }
        propertyDescriptorImplL0.X0(kotlinTypeP, arrayList, receiverParameterDescriptor, receiverParameterDescriptorA1, arrayList2);
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl = this.B0 == null ? null : new PropertyGetterDescriptorImpl(propertyDescriptorImplL0, this.B0.getAnnotations(), copyConfiguration.f50000b, U0(this.B0.getVisibility(), copyConfiguration.f50004f), this.B0.V(), this.B0.isExternal(), this.B0.isInline(), copyConfiguration.f50004f, copyConfiguration.o(), SourceElement.f49767a);
        if (propertyGetterDescriptorImpl != null) {
            KotlinType returnType = this.B0.getReturnType();
            propertyGetterDescriptorImpl.I0(P0(typeSubstitutorB, this.B0));
            propertyGetterDescriptorImpl.L0(returnType != null ? typeSubstitutorB.p(returnType, Variance.OUT_VARIANCE) : null);
        }
        PropertySetterDescriptorImpl propertySetterDescriptorImpl = this.C0 == null ? null : new PropertySetterDescriptorImpl(propertyDescriptorImplL0, this.C0.getAnnotations(), copyConfiguration.f50000b, U0(this.C0.getVisibility(), copyConfiguration.f50004f), this.C0.V(), this.C0.isExternal(), this.C0.isInline(), copyConfiguration.f50004f, copyConfiguration.p(), SourceElement.f49767a);
        if (propertySetterDescriptorImpl != null) {
            List listK0 = FunctionDescriptorImpl.K0(propertySetterDescriptorImpl, this.C0.g(), typeSubstitutorB, false, false, null);
            if (listK0 == null) {
                propertyDescriptorImplL0.W0(true);
                listK0 = Collections.singletonList(PropertySetterDescriptorImpl.K0(propertySetterDescriptorImpl, DescriptorUtilsKt.m(copyConfiguration.f49999a).H(), ((ValueParameterDescriptor) this.C0.g().get(0)).getAnnotations()));
            }
            if (listK0.size() != 1) {
                throw new IllegalStateException();
            }
            propertySetterDescriptorImpl.I0(P0(typeSubstitutorB, this.C0));
            propertySetterDescriptorImpl.M0((ValueParameterDescriptor) listK0.get(0));
        }
        FieldDescriptor fieldDescriptor = this.E0;
        FieldDescriptorImpl fieldDescriptorImpl = fieldDescriptor == null ? null : new FieldDescriptorImpl(fieldDescriptor.getAnnotations(), propertyDescriptorImplL0);
        FieldDescriptor fieldDescriptor2 = this.F0;
        propertyDescriptorImplL0.R0(propertyGetterDescriptorImpl, propertySetterDescriptorImpl, fieldDescriptorImpl, fieldDescriptor2 != null ? new FieldDescriptorImpl(fieldDescriptor2.getAnnotations(), propertyDescriptorImplL0) : null);
        if (copyConfiguration.f50006h) {
            SmartSet smartSetN = SmartSet.n();
            Iterator it2 = e().iterator();
            while (it2.hasNext()) {
                smartSetN.add(((PropertyDescriptor) it2.next()).c(typeSubstitutorB));
            }
            propertyDescriptorImplL0.O(smartSetN);
        }
        if (isConst() && (function0 = this.f50034l0) != null) {
            propertyDescriptorImplL0.G0(this.f50033k0, function0);
        }
        return propertyDescriptorImplL0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public PropertyGetterDescriptorImpl getGetter() {
        return this.B0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    public void O(Collection collection) {
        if (collection == null) {
            m0(40);
        }
        this.f49987o0 = collection;
    }

    public void Q0(PropertyGetterDescriptorImpl propertyGetterDescriptorImpl, PropertySetterDescriptor propertySetterDescriptor) {
        R0(propertyGetterDescriptorImpl, propertySetterDescriptor, null, null);
    }

    public void R0(PropertyGetterDescriptorImpl propertyGetterDescriptorImpl, PropertySetterDescriptor propertySetterDescriptor, FieldDescriptor fieldDescriptor, FieldDescriptor fieldDescriptor2) {
        this.B0 = propertyGetterDescriptorImpl;
        this.C0 = propertySetterDescriptor;
        this.E0 = fieldDescriptor;
        this.F0 = fieldDescriptor2;
    }

    public boolean S0() {
        return this.D0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    public Object T(DeclarationDescriptorVisitor declarationDescriptorVisitor, Object obj) {
        return declarationDescriptorVisitor.c(this, obj);
    }

    public CopyConfiguration T0() {
        return new CopyConfiguration();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptorWithAccessors
    public boolean U() {
        return this.f49995w0;
    }

    public void V0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m0(14);
        }
    }

    public void W0(boolean z6) {
        this.D0 = z6;
    }

    public void X0(KotlinType kotlinType, List list, ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, List list2) {
        if (kotlinType == null) {
            m0(17);
        }
        if (list == null) {
            m0(18);
        }
        if (list2 == null) {
            m0(19);
        }
        F0(kotlinType);
        this.A0 = new ArrayList(list);
        this.f49998z0 = receiverParameterDescriptor2;
        this.f49997y0 = receiverParameterDescriptor;
        this.f49996x0 = list2;
    }

    public void Y0(DescriptorVisibility descriptorVisibility) {
        if (descriptorVisibility == null) {
            m0(20);
        }
        this.f49986n0 = descriptorVisibility;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public ReceiverParameterDescriptor Z() {
        return this.f49997y0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public ReceiverParameterDescriptor c0() {
        return this.f49998z0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public Collection e() {
        Collection collectionEmptyList = this.f49987o0;
        if (collectionEmptyList == null) {
            collectionEmptyList = Collections.emptyList();
        }
        if (collectionEmptyList == null) {
            m0(41);
        }
        return collectionEmptyList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public Modality f() {
        Modality modality = this.f49985m0;
        if (modality == null) {
            m0(24);
        }
        return modality;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean f0() {
        return this.f49993u0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    public CallableMemberDescriptor.Kind getKind() {
        CallableMemberDescriptor.Kind kind = this.f49989q0;
        if (kind == null) {
            m0(39);
        }
        return kind;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public KotlinType getReturnType() {
        KotlinType type = getType();
        if (type == null) {
            m0(23);
        }
        return type;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
    public PropertySetterDescriptor getSetter() {
        return this.C0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public List getTypeParameters() {
        List list = this.A0;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility
    public DescriptorVisibility getVisibility() {
        DescriptorVisibility descriptorVisibility = this.f49986n0;
        if (descriptorVisibility == null) {
            m0(25);
        }
        return descriptorVisibility;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor
    public boolean isConst() {
        return this.f49991s0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean isExternal() {
        return this.f49994v0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean o0() {
        return this.f49992t0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
    public List s() {
        ArrayList arrayList = new ArrayList(2);
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl = this.B0;
        if (propertyGetterDescriptorImpl != null) {
            arrayList.add(propertyGetterDescriptorImpl);
        }
        PropertySetterDescriptor propertySetterDescriptor = this.C0;
        if (propertySetterDescriptor != null) {
            arrayList.add(propertySetterDescriptor);
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public List y0() {
        List list = this.f49996x0;
        if (list == null) {
            m0(22);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor
    public boolean z0() {
        return this.f49990r0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    public PropertyDescriptor c(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m0(27);
        }
        return typeSubstitutor.k() ? this : T0().v(typeSubstitutor.j()).t(F0()).n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyDescriptor F0() {
        PropertyDescriptor propertyDescriptor = this.f49988p0;
        PropertyDescriptor propertyDescriptorF0 = propertyDescriptor == this ? this : propertyDescriptor.F0();
        if (propertyDescriptorF0 == null) {
            m0(38);
        }
        return propertyDescriptorF0;
    }
}
