package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationsKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ExtensionReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ImplicitContextReceiver;
import kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

/* JADX INFO: loaded from: classes7.dex */
public abstract class FunctionDescriptorImpl extends DeclarationDescriptorNonRootImpl implements FunctionDescriptor {
    private boolean A0;
    private boolean B0;
    private Collection C0;
    private volatile Function0 D0;
    private final FunctionDescriptor E0;
    private final CallableMemberDescriptor.Kind F0;
    private FunctionDescriptor G0;
    protected Map H0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private List f49886i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private List f49887j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private KotlinType f49888k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private List f49889l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private ReceiverParameterDescriptor f49890m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private ReceiverParameterDescriptor f49891n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private Modality f49892o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private DescriptorVisibility f49893p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f49894q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f49895r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f49896s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f49897t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private boolean f49898u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f49899v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private boolean f49900w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private boolean f49901x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private boolean f49902y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private boolean f49903z0;

    public class CopyConfiguration implements FunctionDescriptor.CopyBuilder<FunctionDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected TypeSubstitution f49904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected DeclarationDescriptor f49905b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected Modality f49906c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected DescriptorVisibility f49907d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected FunctionDescriptor f49908e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected CallableMemberDescriptor.Kind f49909f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected List f49910g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected List f49911h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected ReceiverParameterDescriptor f49912i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        protected ReceiverParameterDescriptor f49913j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        protected KotlinType f49914k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        protected Name f49915l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        protected boolean f49916m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        protected boolean f49917n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        protected boolean f49918o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        protected boolean f49919p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f49920q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private List f49921r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private Annotations f49922s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f49923t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private Map f49924u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private Boolean f49925v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        protected boolean f49926w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ FunctionDescriptorImpl f49927x;

        public CopyConfiguration(FunctionDescriptorImpl functionDescriptorImpl, TypeSubstitution typeSubstitution, DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility descriptorVisibility, CallableMemberDescriptor.Kind kind, List list, List list2, ReceiverParameterDescriptor receiverParameterDescriptor, KotlinType kotlinType, Name name) {
            if (typeSubstitution == null) {
                u(0);
            }
            if (declarationDescriptor == null) {
                u(1);
            }
            if (modality == null) {
                u(2);
            }
            if (descriptorVisibility == null) {
                u(3);
            }
            if (kind == null) {
                u(4);
            }
            if (list == null) {
                u(5);
            }
            if (list2 == null) {
                u(6);
            }
            if (kotlinType == null) {
                u(7);
            }
            this.f49927x = functionDescriptorImpl;
            this.f49908e = null;
            this.f49913j = functionDescriptorImpl.f49891n0;
            this.f49916m = true;
            this.f49917n = false;
            this.f49918o = false;
            this.f49919p = false;
            this.f49920q = functionDescriptorImpl.B0();
            this.f49921r = null;
            this.f49922s = null;
            this.f49923t = functionDescriptorImpl.P();
            this.f49924u = new LinkedHashMap();
            this.f49925v = null;
            this.f49926w = false;
            this.f49904a = typeSubstitution;
            this.f49905b = declarationDescriptor;
            this.f49906c = modality;
            this.f49907d = descriptorVisibility;
            this.f49909f = kind;
            this.f49910g = list;
            this.f49911h = list2;
            this.f49912i = receiverParameterDescriptor;
            this.f49914k = kotlinType;
            this.f49915l = name;
        }

        private static /* synthetic */ void u(int i7) {
            String str;
            int i8;
            switch (i7) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
            switch (i7) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    i8 = 2;
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    i8 = 3;
                    break;
            }
            Object[] objArr = new Object[i8];
            switch (i7) {
                case 1:
                    objArr[0] = "newOwner";
                    break;
                case 2:
                    objArr[0] = "newModality";
                    break;
                case 3:
                    objArr[0] = "newVisibility";
                    break;
                case 4:
                case 14:
                    objArr[0] = "kind";
                    break;
                case 5:
                    objArr[0] = "newValueParameterDescriptors";
                    break;
                case 6:
                    objArr[0] = "newContextReceiverParameters";
                    break;
                case 7:
                    objArr[0] = "newReturnType";
                    break;
                case 8:
                    objArr[0] = "owner";
                    break;
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 10:
                    objArr[0] = "modality";
                    break;
                case 12:
                    objArr[0] = "visibility";
                    break;
                case 17:
                    objArr[0] = "name";
                    break;
                case 19:
                case 21:
                    objArr[0] = "parameters";
                    break;
                case 23:
                    objArr[0] = "type";
                    break;
                case 25:
                    objArr[0] = "contextReceiverParameters";
                    break;
                case 35:
                    objArr[0] = "additionalAnnotations";
                    break;
                case 37:
                default:
                    objArr[0] = "substitution";
                    break;
                case 39:
                    objArr[0] = "userDataKey";
                    break;
            }
            switch (i7) {
                case 9:
                    objArr[1] = "setOwner";
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 11:
                    objArr[1] = "setModality";
                    break;
                case 13:
                    objArr[1] = "setVisibility";
                    break;
                case 15:
                    objArr[1] = "setKind";
                    break;
                case 16:
                    objArr[1] = "setCopyOverrides";
                    break;
                case 18:
                    objArr[1] = "setName";
                    break;
                case 20:
                    objArr[1] = "setValueParameters";
                    break;
                case 22:
                    objArr[1] = "setTypeParameters";
                    break;
                case 24:
                    objArr[1] = "setReturnType";
                    break;
                case 26:
                    objArr[1] = "setContextReceiverParameters";
                    break;
                case 27:
                    objArr[1] = "setExtensionReceiverParameter";
                    break;
                case 28:
                    objArr[1] = "setDispatchReceiverParameter";
                    break;
                case 29:
                    objArr[1] = "setOriginal";
                    break;
                case 30:
                    objArr[1] = "setSignatureChange";
                    break;
                case 31:
                    objArr[1] = "setPreserveSourceElement";
                    break;
                case 32:
                    objArr[1] = "setDropOriginalInContainingParts";
                    break;
                case 33:
                    objArr[1] = "setHiddenToOvercomeSignatureClash";
                    break;
                case 34:
                    objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                    break;
                case 36:
                    objArr[1] = "setAdditionalAnnotations";
                    break;
                case 38:
                    objArr[1] = "setSubstitution";
                    break;
                case 40:
                    objArr[1] = "putUserData";
                    break;
                case 41:
                    objArr[1] = "getSubstitution";
                    break;
                case 42:
                    objArr[1] = "setJustForTypeSubstitution";
                    break;
            }
            switch (i7) {
                case 8:
                    objArr[2] = "setOwner";
                    break;
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    break;
                case 10:
                    objArr[2] = "setModality";
                    break;
                case 12:
                    objArr[2] = "setVisibility";
                    break;
                case 14:
                    objArr[2] = "setKind";
                    break;
                case 17:
                    objArr[2] = "setName";
                    break;
                case 19:
                    objArr[2] = "setValueParameters";
                    break;
                case 21:
                    objArr[2] = "setTypeParameters";
                    break;
                case 23:
                    objArr[2] = "setReturnType";
                    break;
                case 25:
                    objArr[2] = "setContextReceiverParameters";
                    break;
                case 35:
                    objArr[2] = "setAdditionalAnnotations";
                    break;
                case 37:
                    objArr[2] = "setSubstitution";
                    break;
                case 39:
                    objArr[2] = "putUserData";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            switch (i7) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    throw new IllegalStateException(str2);
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    throw new IllegalArgumentException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration l(Annotations annotations) {
            if (annotations == null) {
                u(35);
            }
            this.f49922s = annotations;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration j(boolean z6) {
            this.f49916m = z6;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration a(ReceiverParameterDescriptor receiverParameterDescriptor) {
            this.f49913j = receiverParameterDescriptor;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration m() {
            this.f49919p = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration b(ReceiverParameterDescriptor receiverParameterDescriptor) {
            this.f49912i = receiverParameterDescriptor;
            return this;
        }

        public CopyConfiguration G(boolean z6) {
            this.f49925v = Boolean.valueOf(z6);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration o() {
            this.f49923t = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration e() {
            this.f49920q = true;
            return this;
        }

        public CopyConfiguration J(boolean z6) {
            this.f49926w = z6;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration s(CallableMemberDescriptor.Kind kind) {
            if (kind == null) {
                u(14);
            }
            this.f49909f = kind;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration q(Modality modality) {
            if (modality == null) {
                u(10);
            }
            this.f49906c = modality;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration f(Name name) {
            if (name == null) {
                u(17);
            }
            this.f49915l = name;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration i(CallableMemberDescriptor callableMemberDescriptor) {
            this.f49908e = (FunctionDescriptor) callableMemberDescriptor;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration r(DeclarationDescriptor declarationDescriptor) {
            if (declarationDescriptor == null) {
                u(8);
            }
            this.f49905b = declarationDescriptor;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration g() {
            this.f49918o = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration h(KotlinType kotlinType) {
            if (kotlinType == null) {
                u(23);
            }
            this.f49914k = kotlinType;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration t() {
            this.f49917n = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration c(TypeSubstitution typeSubstitution) {
            if (typeSubstitution == null) {
                u(37);
            }
            this.f49904a = typeSubstitution;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration k(List list) {
            if (list == null) {
                u(21);
            }
            this.f49921r = list;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration n(List list) {
            if (list == null) {
                u(19);
            }
            this.f49910g = list;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration p(DescriptorVisibility descriptorVisibility) {
            if (descriptorVisibility == null) {
                u(12);
            }
            this.f49907d = descriptorVisibility;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        public FunctionDescriptor build() {
            return this.f49927x.H0(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        public FunctionDescriptor.CopyBuilder d(CallableDescriptor.UserDataKey userDataKey, Object obj) {
            if (userDataKey == null) {
                u(39);
            }
            this.f49924u.put(userDataKey, obj);
            return this;
        }
    }

    class a implements Function0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TypeSubstitutor f49928b;

        a(TypeSubstitutor typeSubstitutor) {
            this.f49928b = typeSubstitutor;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection invoke() {
            SmartList smartList = new SmartList();
            Iterator it = FunctionDescriptorImpl.this.e().iterator();
            while (it.hasNext()) {
                smartList.add(((FunctionDescriptor) it.next()).c(this.f49928b));
            }
            return smartList;
        }
    }

    static class b implements Function0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f49930b;

        b(List list) {
            this.f49930b = list;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List invoke() {
            return this.f49930b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected FunctionDescriptorImpl(DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, Annotations annotations, Name name, CallableMemberDescriptor.Kind kind, SourceElement sourceElement) {
        super(declarationDescriptor, annotations, name, sourceElement);
        if (declarationDescriptor == null) {
            m0(0);
        }
        if (annotations == null) {
            m0(1);
        }
        if (name == null) {
            m0(2);
        }
        if (kind == null) {
            m0(3);
        }
        if (sourceElement == null) {
            m0(4);
        }
        this.f49893p0 = DescriptorVisibilities.f49731i;
        this.f49894q0 = false;
        this.f49895r0 = false;
        this.f49896s0 = false;
        this.f49897t0 = false;
        this.f49898u0 = false;
        this.f49899v0 = false;
        this.f49900w0 = false;
        this.f49901x0 = false;
        this.f49902y0 = false;
        this.f49903z0 = false;
        this.A0 = true;
        this.B0 = false;
        this.C0 = null;
        this.D0 = null;
        this.G0 = null;
        this.H0 = null;
        this.E0 = functionDescriptor == null ? this : functionDescriptor;
        this.F0 = kind;
    }

    private SourceElement I0(boolean z6, FunctionDescriptor functionDescriptor) {
        SourceElement source;
        if (z6) {
            if (functionDescriptor == null) {
                functionDescriptor = a();
            }
            source = functionDescriptor.getSource();
        } else {
            source = SourceElement.f49767a;
        }
        if (source == null) {
            m0(27);
        }
        return source;
    }

    public static List J0(FunctionDescriptor functionDescriptor, List list, TypeSubstitutor typeSubstitutor) {
        if (list == null) {
            m0(28);
        }
        if (typeSubstitutor == null) {
            m0(29);
        }
        return K0(functionDescriptor, list, typeSubstitutor, false, false, null);
    }

    public static List K0(FunctionDescriptor functionDescriptor, List list, TypeSubstitutor typeSubstitutor, boolean z6, boolean z7, boolean[] zArr) {
        if (list == null) {
            m0(30);
        }
        if (typeSubstitutor == null) {
            m0(31);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) it.next();
            KotlinType type = valueParameterDescriptor.getType();
            Variance variance = Variance.IN_VARIANCE;
            KotlinType kotlinTypeP = typeSubstitutor.p(type, variance);
            KotlinType kotlinTypeX0 = valueParameterDescriptor.x0();
            KotlinType kotlinTypeP2 = kotlinTypeX0 == null ? null : typeSubstitutor.p(kotlinTypeX0, variance);
            if (kotlinTypeP == null) {
                return null;
            }
            if ((kotlinTypeP != valueParameterDescriptor.getType() || kotlinTypeX0 != kotlinTypeP2) && zArr != null) {
                zArr[0] = true;
            }
            arrayList.add(ValueParameterDescriptorImpl.G0(functionDescriptor, z6 ? null : valueParameterDescriptor, valueParameterDescriptor.getIndex(), valueParameterDescriptor.getAnnotations(), valueParameterDescriptor.getName(), kotlinTypeP, valueParameterDescriptor.N(), valueParameterDescriptor.u0(), valueParameterDescriptor.s0(), kotlinTypeP2, z7 ? valueParameterDescriptor.getSource() : SourceElement.f49767a, valueParameterDescriptor instanceof ValueParameterDescriptorImpl.WithDestructuringDeclaration ? new b(((ValueParameterDescriptorImpl.WithDestructuringDeclaration) valueParameterDescriptor).L0()) : null));
        }
        return arrayList;
    }

    private void O0() {
        Function0 function0 = this.D0;
        if (function0 != null) {
            this.C0 = (Collection) function0.invoke();
            this.D0 = null;
        }
    }

    private void V0(boolean z6) {
        this.f49902y0 = z6;
    }

    private void W0(boolean z6) {
        this.f49901x0 = z6;
    }

    private void Y0(FunctionDescriptor functionDescriptor) {
        this.G0 = functionDescriptor;
    }

    private static /* synthetic */ void m0(int i7) {
        String str;
        int i8;
        switch (i7) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i7) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                i8 = 2;
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                i8 = 3;
                break;
        }
        Object[] objArr = new Object[i8];
        switch (i7) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "source";
                break;
            case 5:
                objArr[0] = "contextReceiverParameters";
                break;
            case 6:
                objArr[0] = "typeParameters";
                break;
            case 7:
            case 28:
            case 30:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 8:
            case 10:
                objArr[0] = "visibility";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 11:
                objArr[0] = "unsubstitutedReturnType";
                break;
            case 12:
                objArr[0] = "extensionReceiverParameter";
                break;
            case 17:
                objArr[0] = "overriddenDescriptors";
                break;
            case 22:
                objArr[0] = "originalSubstitutor";
                break;
            case 24:
            case 29:
            case 31:
                objArr[0] = "substitutor";
                break;
            case 25:
                objArr[0] = "configuration";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i7) {
            case 9:
                objArr[1] = "initialize";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 14:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 15:
                objArr[1] = "getModality";
                break;
            case 16:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getTypeParameters";
                break;
            case 19:
                objArr[1] = "getValueParameters";
                break;
            case 20:
                objArr[1] = "getOriginal";
                break;
            case 21:
                objArr[1] = "getKind";
                break;
            case 23:
                objArr[1] = "newCopyBuilder";
                break;
            case 26:
                objArr[1] = "copy";
                break;
            case 27:
                objArr[1] = "getSourceToUseForCopy";
                break;
        }
        switch (i7) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                break;
            case 10:
                objArr[2] = "setVisibility";
                break;
            case 11:
                objArr[2] = "setReturnType";
                break;
            case 12:
                objArr[2] = "setExtensionReceiverParameter";
                break;
            case 17:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 22:
                objArr[2] = "substitute";
                break;
            case 24:
                objArr[2] = "newCopyBuilder";
                break;
            case 25:
                objArr[2] = "doSubstitute";
                break;
            case 28:
            case 29:
            case 30:
            case 31:
                objArr[2] = "getSubstitutedValueParameters";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i7) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                throw new IllegalStateException(str2);
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    public boolean B0() {
        return this.f49901x0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    /* JADX INFO: renamed from: F0 */
    public FunctionDescriptor b0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility descriptorVisibility, CallableMemberDescriptor.Kind kind, boolean z6) {
        FunctionDescriptor functionDescriptorBuild = j().r(declarationDescriptor).q(modality).p(descriptorVisibility).s(kind).j(z6).build();
        if (functionDescriptorBuild == null) {
            m0(26);
        }
        return functionDescriptorBuild;
    }

    protected abstract FunctionDescriptorImpl G0(DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.Kind kind, Name name, Annotations annotations, SourceElement sourceElement);

    protected FunctionDescriptor H0(CopyConfiguration copyConfiguration) {
        ReceiverParameterDescriptorImpl receiverParameterDescriptorImpl;
        ReceiverParameterDescriptor receiverParameterDescriptor;
        KotlinType kotlinTypeP;
        if (copyConfiguration == null) {
            m0(25);
        }
        boolean[] zArr = new boolean[1];
        Annotations annotationsA = copyConfiguration.f49922s != null ? AnnotationsKt.a(getAnnotations(), copyConfiguration.f49922s) : getAnnotations();
        DeclarationDescriptor declarationDescriptor = copyConfiguration.f49905b;
        FunctionDescriptor functionDescriptor = copyConfiguration.f49908e;
        FunctionDescriptorImpl functionDescriptorImplG0 = G0(declarationDescriptor, functionDescriptor, copyConfiguration.f49909f, copyConfiguration.f49915l, annotationsA, I0(copyConfiguration.f49918o, functionDescriptor));
        List typeParameters = copyConfiguration.f49921r == null ? getTypeParameters() : copyConfiguration.f49921r;
        zArr[0] = zArr[0] | (!typeParameters.isEmpty());
        ArrayList arrayList = new ArrayList(typeParameters.size());
        TypeSubstitutor typeSubstitutorC = DescriptorSubstitutor.c(typeParameters, copyConfiguration.f49904a, functionDescriptorImplG0, arrayList, zArr);
        if (typeSubstitutorC == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (!copyConfiguration.f49911h.isEmpty()) {
            int i7 = 0;
            for (ReceiverParameterDescriptor receiverParameterDescriptor2 : copyConfiguration.f49911h) {
                KotlinType kotlinTypeP2 = typeSubstitutorC.p(receiverParameterDescriptor2.getType(), Variance.IN_VARIANCE);
                if (kotlinTypeP2 == null) {
                    return null;
                }
                int i8 = i7 + 1;
                arrayList2.add(DescriptorFactory.b(functionDescriptorImplG0, kotlinTypeP2, ((ImplicitContextReceiver) receiverParameterDescriptor2.getValue()).a(), receiverParameterDescriptor2.getAnnotations(), i7));
                zArr[0] = zArr[0] | (kotlinTypeP2 != receiverParameterDescriptor2.getType());
                i7 = i8;
            }
        }
        ReceiverParameterDescriptor receiverParameterDescriptor3 = copyConfiguration.f49912i;
        if (receiverParameterDescriptor3 != null) {
            KotlinType kotlinTypeP3 = typeSubstitutorC.p(receiverParameterDescriptor3.getType(), Variance.IN_VARIANCE);
            if (kotlinTypeP3 == null) {
                return null;
            }
            ReceiverParameterDescriptorImpl receiverParameterDescriptorImpl2 = new ReceiverParameterDescriptorImpl(functionDescriptorImplG0, new ExtensionReceiver(functionDescriptorImplG0, kotlinTypeP3, copyConfiguration.f49912i.getValue()), copyConfiguration.f49912i.getAnnotations());
            zArr[0] = (kotlinTypeP3 != copyConfiguration.f49912i.getType()) | zArr[0];
            receiverParameterDescriptorImpl = receiverParameterDescriptorImpl2;
        } else {
            receiverParameterDescriptorImpl = null;
        }
        ReceiverParameterDescriptor receiverParameterDescriptor4 = copyConfiguration.f49913j;
        if (receiverParameterDescriptor4 != null) {
            ReceiverParameterDescriptor receiverParameterDescriptorC = receiverParameterDescriptor4.c(typeSubstitutorC);
            if (receiverParameterDescriptorC == null) {
                return null;
            }
            zArr[0] = zArr[0] | (receiverParameterDescriptorC != copyConfiguration.f49913j);
            receiverParameterDescriptor = receiverParameterDescriptorC;
        } else {
            receiverParameterDescriptor = null;
        }
        List listK0 = K0(functionDescriptorImplG0, copyConfiguration.f49910g, typeSubstitutorC, copyConfiguration.f49919p, copyConfiguration.f49918o, zArr);
        if (listK0 == null || (kotlinTypeP = typeSubstitutorC.p(copyConfiguration.f49914k, Variance.OUT_VARIANCE)) == null) {
            return null;
        }
        boolean z6 = zArr[0] | (kotlinTypeP != copyConfiguration.f49914k);
        zArr[0] = z6;
        if (!z6 && copyConfiguration.f49926w) {
            return this;
        }
        functionDescriptorImplG0.M0(receiverParameterDescriptorImpl, receiverParameterDescriptor, arrayList2, arrayList, listK0, kotlinTypeP, copyConfiguration.f49906c, copyConfiguration.f49907d);
        functionDescriptorImplG0.a1(this.f49894q0);
        functionDescriptorImplG0.X0(this.f49895r0);
        functionDescriptorImplG0.S0(this.f49896s0);
        functionDescriptorImplG0.Z0(this.f49897t0);
        functionDescriptorImplG0.d1(this.f49898u0);
        functionDescriptorImplG0.c1(this.f49903z0);
        functionDescriptorImplG0.R0(this.f49899v0);
        functionDescriptorImplG0.Q0(this.f49900w0);
        functionDescriptorImplG0.T0(this.A0);
        functionDescriptorImplG0.W0(copyConfiguration.f49920q);
        functionDescriptorImplG0.V0(copyConfiguration.f49923t);
        functionDescriptorImplG0.U0(copyConfiguration.f49925v != null ? copyConfiguration.f49925v.booleanValue() : this.B0);
        if (!copyConfiguration.f49924u.isEmpty() || this.H0 != null) {
            Map map = copyConfiguration.f49924u;
            Map map2 = this.H0;
            if (map2 != null) {
                for (Map.Entry entry : map2.entrySet()) {
                    if (!map.containsKey(entry.getKey())) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (map.size() == 1) {
                functionDescriptorImplG0.H0 = Collections.singletonMap(map.keySet().iterator().next(), map.values().iterator().next());
            } else {
                functionDescriptorImplG0.H0 = map;
            }
        }
        if (copyConfiguration.f49917n || v0() != null) {
            functionDescriptorImplG0.Y0((v0() != null ? v0() : this).c(typeSubstitutorC));
        }
        if (copyConfiguration.f49916m && !a().e().isEmpty()) {
            if (copyConfiguration.f49904a.f()) {
                Function0 function0 = this.D0;
                if (function0 != null) {
                    functionDescriptorImplG0.D0 = function0;
                } else {
                    functionDescriptorImplG0.O(e());
                }
            } else {
                functionDescriptorImplG0.D0 = new a(typeSubstitutorC);
            }
        }
        return functionDescriptorImplG0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public Object K(CallableDescriptor.UserDataKey userDataKey) {
        Map map = this.H0;
        if (map == null) {
            return null;
        }
        return map.get(userDataKey);
    }

    public boolean L0() {
        return this.A0;
    }

    public FunctionDescriptorImpl M0(ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, List list, List list2, List list3, KotlinType kotlinType, Modality modality, DescriptorVisibility descriptorVisibility) {
        if (list == null) {
            m0(5);
        }
        if (list2 == null) {
            m0(6);
        }
        if (list3 == null) {
            m0(7);
        }
        if (descriptorVisibility == null) {
            m0(8);
        }
        this.f49886i0 = CollectionsKt___CollectionsKt.S0(list2);
        this.f49887j0 = CollectionsKt___CollectionsKt.S0(list3);
        this.f49888k0 = kotlinType;
        this.f49892o0 = modality;
        this.f49893p0 = descriptorVisibility;
        this.f49890m0 = receiverParameterDescriptor;
        this.f49891n0 = receiverParameterDescriptor2;
        this.f49889l0 = list;
        for (int i7 = 0; i7 < list2.size(); i7++) {
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) list2.get(i7);
            if (typeParameterDescriptor.getIndex() != i7) {
                throw new IllegalStateException(typeParameterDescriptor + " index is " + typeParameterDescriptor.getIndex() + " but position is " + i7);
            }
        }
        for (int i8 = 0; i8 < list3.size(); i8++) {
            ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) list3.get(i8);
            if (valueParameterDescriptor.getIndex() != i8) {
                throw new IllegalStateException(valueParameterDescriptor + "index is " + valueParameterDescriptor.getIndex() + " but position is " + i8);
            }
        }
        return this;
    }

    protected CopyConfiguration N0(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m0(24);
        }
        return new CopyConfiguration(this, typeSubstitutor.j(), b(), f(), getVisibility(), getKind(), g(), y0(), c0(), getReturnType(), null);
    }

    public void O(Collection collection) {
        if (collection == null) {
            m0(17);
        }
        this.C0 = collection;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((FunctionDescriptor) it.next()).P()) {
                this.f49902y0 = true;
                return;
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    public boolean P() {
        return this.f49902y0;
    }

    public void P0(CallableDescriptor.UserDataKey userDataKey, Object obj) {
        if (this.H0 == null) {
            this.H0 = new LinkedHashMap();
        }
        this.H0.put(userDataKey, obj);
    }

    public void Q0(boolean z6) {
        this.f49900w0 = z6;
    }

    public void R0(boolean z6) {
        this.f49899v0 = z6;
    }

    public void S0(boolean z6) {
        this.f49896s0 = z6;
    }

    public Object T(DeclarationDescriptorVisitor declarationDescriptorVisitor, Object obj) {
        return declarationDescriptorVisitor.l(this, obj);
    }

    public void T0(boolean z6) {
        this.A0 = z6;
    }

    public void U0(boolean z6) {
        this.B0 = z6;
    }

    public void X0(boolean z6) {
        this.f49895r0 = z6;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public ReceiverParameterDescriptor Z() {
        return this.f49891n0;
    }

    public void Z0(boolean z6) {
        this.f49897t0 = z6;
    }

    public void a1(boolean z6) {
        this.f49894q0 = z6;
    }

    public void b1(KotlinType kotlinType) {
        if (kotlinType == null) {
            m0(11);
        }
        this.f49888k0 = kotlinType;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public ReceiverParameterDescriptor c0() {
        return this.f49890m0;
    }

    public void c1(boolean z6) {
        this.f49903z0 = z6;
    }

    public void d1(boolean z6) {
        this.f49898u0 = z6;
    }

    public Collection e() {
        O0();
        Collection collectionEmptyList = this.C0;
        if (collectionEmptyList == null) {
            collectionEmptyList = Collections.emptyList();
        }
        if (collectionEmptyList == null) {
            m0(14);
        }
        return collectionEmptyList;
    }

    public void e1(DescriptorVisibility descriptorVisibility) {
        if (descriptorVisibility == null) {
            m0(10);
        }
        this.f49893p0 = descriptorVisibility;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public Modality f() {
        Modality modality = this.f49892o0;
        if (modality == null) {
            m0(15);
        }
        return modality;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean f0() {
        return this.f49900w0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public List g() {
        List list = this.f49887j0;
        if (list == null) {
            m0(19);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    public CallableMemberDescriptor.Kind getKind() {
        CallableMemberDescriptor.Kind kind = this.F0;
        if (kind == null) {
            m0(21);
        }
        return kind;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public KotlinType getReturnType() {
        return this.f49888k0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public List getTypeParameters() {
        List list = this.f49886i0;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility
    public DescriptorVisibility getVisibility() {
        DescriptorVisibility descriptorVisibility = this.f49893p0;
        if (descriptorVisibility == null) {
            m0(16);
        }
        return descriptorVisibility;
    }

    public boolean isExternal() {
        return this.f49896s0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    public boolean isInfix() {
        if (this.f49895r0) {
            return true;
        }
        Iterator it = a().e().iterator();
        while (it.hasNext()) {
            if (((FunctionDescriptor) it.next()).isInfix()) {
                return true;
            }
        }
        return false;
    }

    public boolean isInline() {
        return this.f49897t0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    public boolean isOperator() {
        if (this.f49894q0) {
            return true;
        }
        Iterator it = a().e().iterator();
        while (it.hasNext()) {
            if (((FunctionDescriptor) it.next()).isOperator()) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    public boolean isSuspend() {
        return this.f49903z0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    public FunctionDescriptor.CopyBuilder j() {
        CopyConfiguration copyConfigurationN0 = N0(TypeSubstitutor.f52289b);
        if (copyConfigurationN0 == null) {
            m0(23);
        }
        return copyConfigurationN0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public boolean l0() {
        return this.B0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean o0() {
        return this.f49899v0;
    }

    public boolean v() {
        return this.f49898u0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    public FunctionDescriptor v0() {
        return this.G0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public List y0() {
        List list = this.f49889l0;
        if (list == null) {
            m0(13);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    public FunctionDescriptor c(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m0(22);
        }
        return typeSubstitutor.k() ? this : N0(typeSubstitutor).i(a()).g().J(true).build();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    public FunctionDescriptor a() {
        FunctionDescriptor functionDescriptor = this.E0;
        FunctionDescriptor functionDescriptorA = functionDescriptor == this ? this : functionDescriptor.a();
        if (functionDescriptorA == null) {
            m0(20);
        }
        return functionDescriptorA;
    }
}
