package kotlin.reflect.jvm.internal.impl.renderer;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.mapbox.search.result.SearchAddress;
import com.umeng.analytics.pro.bc;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.y;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PossiblyInnerType;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbbreviatedType;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.StubTypeForBuilderInference;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.WrappedType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import kotlin.text.StringsKt__StringsKt;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nDescriptorRendererImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DescriptorRendererImpl.kt\norg/jetbrains/kotlin/renderer/DescriptorRendererImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1207:1\n2632#2,3:1208\n774#2:1211\n865#2,2:1212\n1557#2:1214\n1628#2,3:1215\n774#2:1218\n865#2,2:1219\n1557#2:1221\n1628#2,3:1222\n1557#2:1225\n1628#2,3:1226\n1611#2,9:1230\n1863#2:1239\n1864#2:1241\n1620#2:1242\n2632#2,3:1243\n2632#2,3:1246\n774#2:1249\n865#2,2:1250\n1628#2,3:1252\n1#3:1229\n1#3:1240\n*S KotlinDebug\n*F\n+ 1 DescriptorRendererImpl.kt\norg/jetbrains/kotlin/renderer/DescriptorRendererImpl\n*L\n183#1:1208,3\n483#1:1211\n483#1:1212,2\n484#1:1214\n484#1:1215,3\n486#1:1218\n486#1:1219,2\n486#1:1221\n486#1:1222,3\n488#1:1225\n488#1:1226,3\n497#1:1230,9\n497#1:1239\n497#1:1241\n497#1:1242\n588#1:1243,3\n590#1:1246,3\n806#1:1249\n806#1:1250,2\n829#1:1252,3\n497#1:1240\n*E\n"})
public final class DescriptorRendererImpl extends DescriptorRenderer implements DescriptorRendererOptions {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final DescriptorRendererOptionsImpl f51630m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Lazy f51631n;

    private final class RenderDeclarationDescriptorVisitor implements DeclarationDescriptorVisitor {

        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f51633a;

            static {
                int[] iArr = new int[PropertyAccessorRenderingPolicy.values().length];
                try {
                    iArr[PropertyAccessorRenderingPolicy.PRETTY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PropertyAccessorRenderingPolicy.DEBUG.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PropertyAccessorRenderingPolicy.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f51633a = iArr;
            }
        }

        public RenderDeclarationDescriptorVisitor() {
        }

        private final void t(PropertyAccessorDescriptor propertyAccessorDescriptor, StringBuilder sb, String str) {
            int i7 = WhenMappings.f51633a[DescriptorRendererImpl.this.P0().ordinal()];
            if (i7 != 1) {
                if (i7 == 2) {
                    p(propertyAccessorDescriptor, sb);
                    return;
                } else {
                    if (i7 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return;
                }
            }
            DescriptorRendererImpl.this.v1(propertyAccessorDescriptor, sb);
            sb.append(str + " for ");
            DescriptorRendererImpl descriptorRendererImpl = DescriptorRendererImpl.this;
            PropertyDescriptor propertyDescriptorE0 = propertyAccessorDescriptor.e0();
            Intrinsics.i(propertyDescriptorE0, "getCorrespondingProperty(...)");
            descriptorRendererImpl.f2(propertyDescriptorE0, sb);
        }

        public void A(ValueParameterDescriptor descriptor, StringBuilder builder) {
            Intrinsics.j(descriptor, "descriptor");
            Intrinsics.j(builder, "builder");
            DescriptorRendererImpl.this.z2(descriptor, true, builder, true);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        public /* bridge */ /* synthetic */ Object a(ClassDescriptor classDescriptor, Object obj) {
            n(classDescriptor, (StringBuilder) obj);
            return Unit.f48771a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        public /* bridge */ /* synthetic */ Object b(PackageViewDescriptor packageViewDescriptor, Object obj) {
            s(packageViewDescriptor, (StringBuilder) obj);
            return Unit.f48771a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        public /* bridge */ /* synthetic */ Object c(PropertyDescriptor propertyDescriptor, Object obj) {
            u(propertyDescriptor, (StringBuilder) obj);
            return Unit.f48771a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        public /* bridge */ /* synthetic */ Object d(PropertySetterDescriptor propertySetterDescriptor, Object obj) {
            w(propertySetterDescriptor, (StringBuilder) obj);
            return Unit.f48771a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        public /* bridge */ /* synthetic */ Object e(ValueParameterDescriptor valueParameterDescriptor, Object obj) {
            A(valueParameterDescriptor, (StringBuilder) obj);
            return Unit.f48771a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        public /* bridge */ /* synthetic */ Object f(ConstructorDescriptor constructorDescriptor, Object obj) {
            o(constructorDescriptor, (StringBuilder) obj);
            return Unit.f48771a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        public /* bridge */ /* synthetic */ Object g(ReceiverParameterDescriptor receiverParameterDescriptor, Object obj) {
            x(receiverParameterDescriptor, (StringBuilder) obj);
            return Unit.f48771a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        public /* bridge */ /* synthetic */ Object h(TypeParameterDescriptor typeParameterDescriptor, Object obj) {
            z(typeParameterDescriptor, (StringBuilder) obj);
            return Unit.f48771a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        public /* bridge */ /* synthetic */ Object i(TypeAliasDescriptor typeAliasDescriptor, Object obj) {
            y(typeAliasDescriptor, (StringBuilder) obj);
            return Unit.f48771a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        public /* bridge */ /* synthetic */ Object j(PropertyGetterDescriptor propertyGetterDescriptor, Object obj) {
            v(propertyGetterDescriptor, (StringBuilder) obj);
            return Unit.f48771a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        public /* bridge */ /* synthetic */ Object k(PackageFragmentDescriptor packageFragmentDescriptor, Object obj) {
            r(packageFragmentDescriptor, (StringBuilder) obj);
            return Unit.f48771a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        public /* bridge */ /* synthetic */ Object l(FunctionDescriptor functionDescriptor, Object obj) {
            p(functionDescriptor, (StringBuilder) obj);
            return Unit.f48771a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        public /* bridge */ /* synthetic */ Object m(ModuleDescriptor moduleDescriptor, Object obj) {
            q(moduleDescriptor, (StringBuilder) obj);
            return Unit.f48771a;
        }

        public void n(ClassDescriptor descriptor, StringBuilder builder) {
            Intrinsics.j(descriptor, "descriptor");
            Intrinsics.j(builder, "builder");
            DescriptorRendererImpl.this.B1(descriptor, builder);
        }

        public void o(ConstructorDescriptor constructorDescriptor, StringBuilder builder) {
            Intrinsics.j(constructorDescriptor, "constructorDescriptor");
            Intrinsics.j(builder, "builder");
            DescriptorRendererImpl.this.G1(constructorDescriptor, builder);
        }

        public void p(FunctionDescriptor descriptor, StringBuilder builder) {
            Intrinsics.j(descriptor, "descriptor");
            Intrinsics.j(builder, "builder");
            DescriptorRendererImpl.this.N1(descriptor, builder);
        }

        public void q(ModuleDescriptor descriptor, StringBuilder builder) {
            Intrinsics.j(descriptor, "descriptor");
            Intrinsics.j(builder, "builder");
            DescriptorRendererImpl.this.X1(descriptor, builder, true);
        }

        public void r(PackageFragmentDescriptor descriptor, StringBuilder builder) {
            Intrinsics.j(descriptor, "descriptor");
            Intrinsics.j(builder, "builder");
            DescriptorRendererImpl.this.b2(descriptor, builder);
        }

        public void s(PackageViewDescriptor descriptor, StringBuilder builder) {
            Intrinsics.j(descriptor, "descriptor");
            Intrinsics.j(builder, "builder");
            DescriptorRendererImpl.this.d2(descriptor, builder);
        }

        public void u(PropertyDescriptor descriptor, StringBuilder builder) {
            Intrinsics.j(descriptor, "descriptor");
            Intrinsics.j(builder, "builder");
            DescriptorRendererImpl.this.f2(descriptor, builder);
        }

        public void v(PropertyGetterDescriptor descriptor, StringBuilder builder) {
            Intrinsics.j(descriptor, "descriptor");
            Intrinsics.j(builder, "builder");
            t(descriptor, builder, "getter");
        }

        public void w(PropertySetterDescriptor descriptor, StringBuilder builder) {
            Intrinsics.j(descriptor, "descriptor");
            Intrinsics.j(builder, "builder");
            t(descriptor, builder, "setter");
        }

        public void x(ReceiverParameterDescriptor descriptor, StringBuilder builder) {
            Intrinsics.j(descriptor, "descriptor");
            Intrinsics.j(builder, "builder");
            builder.append(descriptor.getName());
        }

        public void y(TypeAliasDescriptor descriptor, StringBuilder builder) {
            Intrinsics.j(descriptor, "descriptor");
            Intrinsics.j(builder, "builder");
            DescriptorRendererImpl.this.o2(descriptor, builder);
        }

        public void z(TypeParameterDescriptor descriptor, StringBuilder builder) {
            Intrinsics.j(descriptor, "descriptor");
            Intrinsics.j(builder, "builder");
            DescriptorRendererImpl.this.u2(descriptor, builder, true);
        }
    }

    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f51635b;

        static {
            int[] iArr = new int[RenderingFormat.values().length];
            try {
                iArr[RenderingFormat.PLAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RenderingFormat.HTML.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f51634a = iArr;
            int[] iArr2 = new int[ParameterNameRenderingPolicy.values().length];
            try {
                iArr2[ParameterNameRenderingPolicy.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ParameterNameRenderingPolicy.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f51635b = iArr2;
        }
    }

    public DescriptorRendererImpl(DescriptorRendererOptionsImpl options) {
        Intrinsics.j(options, "options");
        this.f51630m = options;
        options.o0();
        this.f51631n = LazyKt__LazyJVMKt.b(new l(this));
    }

    private final void A1(ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters, StringBuilder sb) {
        List listQ = classifierDescriptorWithTypeParameters.q();
        Intrinsics.i(listQ, "getDeclaredTypeParameters(...)");
        List parameters = classifierDescriptorWithTypeParameters.k().getParameters();
        Intrinsics.i(parameters, "getParameters(...)");
        if (i1() && classifierDescriptorWithTypeParameters.u() && parameters.size() > listQ.size()) {
            sb.append(" /*captured type parameters: ");
            v2(sb, parameters.subList(listQ.size(), parameters.size()));
            sb.append("*/");
        }
    }

    private final void A2(Collection collection, boolean z6, StringBuilder sb) {
        boolean zF2 = F2(z6);
        int size = collection.size();
        h1().a(size, sb);
        Iterator it = collection.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) it.next();
            h1().c(valueParameterDescriptor, i7, size, sb);
            z2(valueParameterDescriptor, zF2, sb, false);
            h1().d(valueParameterDescriptor, i7, size, sb);
            i7++;
        }
        h1().b(size, sb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B1(ClassDescriptor classDescriptor, StringBuilder sb) {
        ClassConstructorDescriptor classConstructorDescriptorW;
        boolean z6 = classDescriptor.getKind() == ClassKind.ENUM_ENTRY;
        if (!c1()) {
            z1(this, sb, classDescriptor, null, 2, null);
            List listG0 = classDescriptor.g0();
            Intrinsics.i(listG0, "getContextReceivers(...)");
            I1(listG0, sb);
            if (!z6) {
                DescriptorVisibility visibility = classDescriptor.getVisibility();
                Intrinsics.i(visibility, "getVisibility(...)");
                C2(visibility, sb);
            }
            if ((classDescriptor.getKind() != ClassKind.INTERFACE || classDescriptor.f() != Modality.ABSTRACT) && (!classDescriptor.getKind().g() || classDescriptor.f() != Modality.FINAL)) {
                Modality modalityF = classDescriptor.f();
                Intrinsics.i(modalityF, "getModality(...)");
                U1(modalityF, sb, q1(classDescriptor));
            }
            S1(classDescriptor, sb);
            W1(sb, I0().contains(DescriptorRendererModifier.INNER) && classDescriptor.u(), bc.aA);
            W1(sb, I0().contains(DescriptorRendererModifier.DATA) && classDescriptor.D0(), "data");
            W1(sb, I0().contains(DescriptorRendererModifier.INLINE) && classDescriptor.isInline(), "inline");
            W1(sb, I0().contains(DescriptorRendererModifier.VALUE) && classDescriptor.r(), EasyDriveProp.VALUE);
            W1(sb, I0().contains(DescriptorRendererModifier.FUN) && classDescriptor.k0(), "fun");
            C1(classDescriptor, sb);
        }
        if (DescriptorUtils.x(classDescriptor)) {
            E1(classDescriptor, sb);
        } else {
            if (!c1()) {
                k2(sb);
            }
            X1(classDescriptor, sb, true);
        }
        if (z6) {
            return;
        }
        List listQ = classDescriptor.q();
        Intrinsics.i(listQ, "getDeclaredTypeParameters(...)");
        w2(listQ, sb, false);
        A1(classDescriptor, sb);
        if (!classDescriptor.getKind().g() && z0() && (classConstructorDescriptorW = classDescriptor.w()) != null) {
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            z1(this, sb, classConstructorDescriptorW, null, 2, null);
            DescriptorVisibility visibility2 = classConstructorDescriptorW.getVisibility();
            Intrinsics.i(visibility2, "getVisibility(...)");
            C2(visibility2, sb);
            sb.append(Q1("constructor"));
            List listG = classConstructorDescriptorW.g();
            Intrinsics.i(listG, "getValueParameters(...)");
            A2(listG, classConstructorDescriptorW.l0(), sb);
        }
        l2(classDescriptor, sb);
        D2(listQ, sb);
    }

    private final void B2(VariableDescriptor variableDescriptor, boolean z6, StringBuilder sb, boolean z7, boolean z8) {
        KotlinType type = variableDescriptor.getType();
        Intrinsics.i(type, "getType(...)");
        ValueParameterDescriptor valueParameterDescriptor = variableDescriptor instanceof ValueParameterDescriptor ? (ValueParameterDescriptor) variableDescriptor : null;
        KotlinType kotlinTypeX0 = valueParameterDescriptor != null ? valueParameterDescriptor.x0() : null;
        KotlinType kotlinType = kotlinTypeX0 == null ? type : kotlinTypeX0;
        W1(sb, kotlinTypeX0 != null, "vararg");
        if (z8 || (z7 && !c1())) {
            x2(variableDescriptor, sb, z8);
        }
        if (z6) {
            X1(variableDescriptor, sb, z7);
            sb.append(": ");
        }
        sb.append(U(kotlinType));
        P1(variableDescriptor, sb);
        if (!i1() || kotlinTypeX0 == null) {
            return;
        }
        sb.append(" /*");
        sb.append(U(type));
        sb.append("*/");
    }

    private final void C1(ClassDescriptor classDescriptor, StringBuilder sb) {
        sb.append(Q1(DescriptorRenderer.f51616a.a(classDescriptor)));
    }

    private final boolean C2(DescriptorVisibility descriptorVisibility, StringBuilder sb) {
        if (!I0().contains(DescriptorRendererModifier.VISIBILITY)) {
            return false;
        }
        if (J0()) {
            descriptorVisibility = descriptorVisibility.f();
        }
        if (!W0() && Intrinsics.e(descriptorVisibility, DescriptorVisibilities.f49734l)) {
            return false;
        }
        sb.append(Q1(descriptorVisibility.c()));
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        return true;
    }

    private final void D2(List list, StringBuilder sb) {
        if (n1()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) it.next();
            List upperBounds = typeParameterDescriptor.getUpperBounds();
            Intrinsics.i(upperBounds, "getUpperBounds(...)");
            for (KotlinType kotlinType : CollectionsKt___CollectionsKt.a0(upperBounds, 1)) {
                StringBuilder sb2 = new StringBuilder();
                Name name = typeParameterDescriptor.getName();
                Intrinsics.i(name, "getName(...)");
                sb2.append(T(name, false));
                sb2.append(" : ");
                Intrinsics.g(kotlinType);
                sb2.append(U(kotlinType));
                arrayList.add(sb2.toString());
            }
        }
        if (!arrayList.isEmpty()) {
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb.append(Q1("where"));
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            CollectionsKt___CollectionsKt.n0(arrayList, sb, SearchAddress.SEPARATOR, null, null, 0, null, null, 124, null);
        }
    }

    private final DescriptorRendererImpl E0() {
        return (DescriptorRendererImpl) this.f51631n.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    private final void E1(DeclarationDescriptor declarationDescriptor, StringBuilder sb) {
        if (R0()) {
            if (c1()) {
                sb.append("companion object");
            }
            k2(sb);
            DeclarationDescriptor declarationDescriptorB = declarationDescriptor.b();
            if (declarationDescriptorB != null) {
                sb.append("of ");
                Name name = declarationDescriptorB.getName();
                Intrinsics.i(name, "getName(...)");
                sb.append(T(name, false));
            }
        }
        if (i1() || !Intrinsics.e(declarationDescriptor.getName(), SpecialNames.f51416d)) {
            if (!c1()) {
                k2(sb);
            }
            Name name2 = declarationDescriptor.getName();
            Intrinsics.i(name2, "getName(...)");
            sb.append(T(name2, true));
        }
    }

    private final boolean E2(KotlinType kotlinType) {
        if (FunctionTypesKt.p(kotlinType)) {
            List listF0 = kotlinType.F0();
            if (!(listF0 instanceof Collection) || !listF0.isEmpty()) {
                Iterator it = listF0.iterator();
                while (it.hasNext()) {
                    if (((TypeProjection) it.next()).b()) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    private final String F1(ConstantValue constantValue) {
        Function1 function1P = this.f51630m.P();
        if (function1P != null) {
            return (String) function1P.invoke(constantValue);
        }
        if (constantValue instanceof ArrayValue) {
            Iterable iterable = (Iterable) ((ArrayValue) constantValue).b();
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String strF1 = F1((ConstantValue) it.next());
                if (strF1 != null) {
                    arrayList.add(strF1);
                }
            }
            return CollectionsKt___CollectionsKt.p0(arrayList, SearchAddress.SEPARATOR, "{", "}", 0, null, null, 56, null);
        }
        if (constantValue instanceof AnnotationValue) {
            return StringsKt__StringsKt.u0(DescriptorRenderer.Q(this, (AnnotationDescriptor) ((AnnotationValue) constantValue).b(), null, 2, null), "@");
        }
        if (!(constantValue instanceof KClassValue)) {
            return constantValue.toString();
        }
        KClassValue.Value value = (KClassValue.Value) ((KClassValue) constantValue).b();
        if (value instanceof KClassValue.Value.LocalClass) {
            return ((KClassValue.Value.LocalClass) value).a() + "::class";
        }
        if (!(value instanceof KClassValue.Value.NormalClass)) {
            throw new NoWhenBranchMatchedException();
        }
        KClassValue.Value.NormalClass normalClass = (KClassValue.Value.NormalClass) value;
        String strB = normalClass.b().a().b();
        Intrinsics.i(strB, "asString(...)");
        for (int i7 = 0; i7 < normalClass.a(); i7++) {
            strB = "kotlin.Array<" + strB + '>';
        }
        return strB + "::class";
    }

    private final boolean F2(boolean z6) {
        int i7 = WhenMappings.f51635b[M0().ordinal()];
        if (i7 == 1) {
            return true;
        }
        if (i7 != 2) {
            if (i7 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        } else if (!z6) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:9:0x0037  */
    public final void G1(ConstructorDescriptor constructorDescriptor, StringBuilder sb) {
        boolean z6;
        ClassConstructorDescriptor classConstructorDescriptorW;
        z1(this, sb, constructorDescriptor, null, 2, null);
        if (this.f51630m.W() || constructorDescriptor.G().f() != Modality.SEALED) {
            DescriptorVisibility visibility = constructorDescriptor.getVisibility();
            Intrinsics.i(visibility, "getVisibility(...)");
            if (C2(visibility, sb)) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else {
            z6 = false;
        }
        R1(constructorDescriptor, sb);
        boolean z7 = T0() || !constructorDescriptor.j0() || z6;
        if (z7) {
            sb.append(Q1("constructor"));
        }
        ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParametersB = constructorDescriptor.b();
        Intrinsics.i(classifierDescriptorWithTypeParametersB, "getContainingDeclaration(...)");
        if (a1()) {
            if (z7) {
                sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            }
            X1(classifierDescriptorWithTypeParametersB, sb, true);
            List typeParameters = constructorDescriptor.getTypeParameters();
            Intrinsics.i(typeParameters, "getTypeParameters(...)");
            w2(typeParameters, sb, false);
        }
        List listG = constructorDescriptor.g();
        Intrinsics.i(listG, "getValueParameters(...)");
        A2(listG, constructorDescriptor.l0(), sb);
        if (S0() && !constructorDescriptor.j0() && (classifierDescriptorWithTypeParametersB instanceof ClassDescriptor) && (classConstructorDescriptorW = ((ClassDescriptor) classifierDescriptorWithTypeParametersB).w()) != null) {
            List listG2 = classConstructorDescriptorW.g();
            Intrinsics.i(listG2, "getValueParameters(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : listG2) {
                ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) obj;
                if (!valueParameterDescriptor.N() && valueParameterDescriptor.x0() == null) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                sb.append(" : ");
                sb.append(Q1("this"));
                sb.append(CollectionsKt___CollectionsKt.p0(arrayList, SearchAddress.SEPARATOR, "(", ")", 0, null, o.f51680b, 24, null));
            }
        }
        if (a1()) {
            List typeParameters2 = constructorDescriptor.getTypeParameters();
            Intrinsics.i(typeParameters2, "getTypeParameters(...)");
            D2(typeParameters2, sb);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence H1(ValueParameterDescriptor valueParameterDescriptor) {
        return "";
    }

    private final void I1(List list, StringBuilder sb) {
        if (!list.isEmpty()) {
            sb.append("context(");
            Iterator it = list.iterator();
            int i7 = 0;
            while (it.hasNext()) {
                int i8 = i7 + 1;
                ReceiverParameterDescriptor receiverParameterDescriptor = (ReceiverParameterDescriptor) it.next();
                y1(sb, receiverParameterDescriptor, AnnotationUseSiteTarget.RECEIVER);
                KotlinType type = receiverParameterDescriptor.getType();
                Intrinsics.i(type, "getType(...)");
                sb.append(L1(type));
                if (i7 == kotlin.collections.f.m(list)) {
                    sb.append(") ");
                } else {
                    sb.append(SearchAddress.SEPARATOR);
                }
                i7 = i8;
            }
        }
    }

    private final void J1(StringBuilder sb, KotlinType kotlinType) {
        z1(this, sb, kotlinType, null, 2, null);
        DefinitelyNotNullType definitelyNotNullType = kotlinType instanceof DefinitelyNotNullType ? (DefinitelyNotNullType) kotlinType : null;
        SimpleType simpleTypeT0 = definitelyNotNullType != null ? definitelyNotNullType.T0() : null;
        if (KotlinTypeKt.a(kotlinType)) {
            if (TypeUtilsKt.z(kotlinType) && O0()) {
                sb.append(K1(ErrorUtils.f52366a.p(kotlinType)));
            } else {
                if (!(kotlinType instanceof ErrorType) || H0()) {
                    sb.append(kotlinType.H0().toString());
                } else {
                    sb.append(((ErrorType) kotlinType).Q0());
                }
                sb.append(p2(kotlinType.F0()));
            }
        } else if (kotlinType instanceof StubTypeForBuilderInference) {
            sb.append(((StubTypeForBuilderInference) kotlinType).Q0().toString());
        } else if (simpleTypeT0 instanceof StubTypeForBuilderInference) {
            sb.append(((StubTypeForBuilderInference) simpleTypeT0).Q0().toString());
        } else {
            t2(this, sb, kotlinType, null, 2, null);
            Unit unit = Unit.f48771a;
        }
        if (kotlinType.I0()) {
            sb.append("?");
        }
        if (SpecialTypesKt.c(kotlinType)) {
            sb.append(" & Any");
        }
    }

    private final String K1(String str) {
        int i7 = WhenMappings.f51634a[d1().ordinal()];
        if (i7 == 1) {
            return str;
        }
        if (i7 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "<font color=red><b>" + str + "</b></font>";
    }

    private final String L1(KotlinType kotlinType) {
        String strU = U(kotlinType);
        if ((!E2(kotlinType) || TypeUtils.l(kotlinType)) && !(kotlinType instanceof DefinitelyNotNullType)) {
            return strU;
        }
        return '(' + strU + ')';
    }

    private final String M1(List list) {
        return s0(RenderingUtilsKt.c(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N1(FunctionDescriptor functionDescriptor, StringBuilder sb) {
        if (!c1()) {
            if (!b1()) {
                z1(this, sb, functionDescriptor, null, 2, null);
                List listY0 = functionDescriptor.y0();
                Intrinsics.i(listY0, "getContextReceiverParameters(...)");
                I1(listY0, sb);
                DescriptorVisibility visibility = functionDescriptor.getVisibility();
                Intrinsics.i(visibility, "getVisibility(...)");
                C2(visibility, sb);
                V1(functionDescriptor, sb);
                if (F0()) {
                    S1(functionDescriptor, sb);
                }
                a2(functionDescriptor, sb);
                if (F0()) {
                    w1(functionDescriptor, sb);
                } else {
                    n2(functionDescriptor, sb);
                }
                R1(functionDescriptor, sb);
                if (i1()) {
                    if (functionDescriptor.B0()) {
                        sb.append("/*isHiddenToOvercomeSignatureClash*/ ");
                    }
                    if (functionDescriptor.P()) {
                        sb.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                    }
                }
            }
            sb.append(Q1("fun"));
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            List typeParameters = functionDescriptor.getTypeParameters();
            Intrinsics.i(typeParameters, "getTypeParameters(...)");
            w2(typeParameters, sb, true);
            h2(functionDescriptor, sb);
        }
        X1(functionDescriptor, sb, true);
        List listG = functionDescriptor.g();
        Intrinsics.i(listG, "getValueParameters(...)");
        A2(listG, functionDescriptor.l0(), sb);
        i2(functionDescriptor, sb);
        KotlinType returnType = functionDescriptor.getReturnType();
        if (!l1() && (g1() || returnType == null || !KotlinBuiltIns.C0(returnType))) {
            sb.append(": ");
            sb.append(returnType == null ? "[NULL]" : U(returnType));
        }
        List typeParameters2 = functionDescriptor.getTypeParameters();
        Intrinsics.i(typeParameters2, "getTypeParameters(...)");
        D2(typeParameters2, sb);
    }

    private final void O1(StringBuilder sb, KotlinType kotlinType) {
        Name nameD;
        int length = sb.length();
        z1(E0(), sb, kotlinType, null, 2, null);
        boolean z6 = sb.length() != length;
        KotlinType kotlinTypeK = FunctionTypesKt.k(kotlinType);
        List listE = FunctionTypesKt.e(kotlinType);
        if (!listE.isEmpty()) {
            sb.append("context(");
            Iterator it = listE.subList(0, kotlin.collections.f.m(listE)).iterator();
            while (it.hasNext()) {
                Y1(sb, (KotlinType) it.next());
                sb.append(SearchAddress.SEPARATOR);
            }
            Y1(sb, (KotlinType) CollectionsKt___CollectionsKt.r0(listE));
            sb.append(") ");
        }
        boolean zR = FunctionTypesKt.r(kotlinType);
        boolean zI0 = kotlinType.I0();
        boolean z7 = zI0 || (z6 && kotlinTypeK != null);
        if (z7) {
            if (zR) {
                sb.insert(length, '(');
            } else {
                if (z6) {
                    kotlin.text.a.c(kotlin.text.o.c1(sb));
                    if (sb.charAt(StringsKt__StringsKt.U(sb) - 1) != ')') {
                        sb.insert(StringsKt__StringsKt.U(sb), "()");
                    }
                }
                sb.append("(");
            }
        }
        W1(sb, zR, "suspend");
        if (kotlinTypeK != null) {
            boolean z8 = (E2(kotlinTypeK) && !kotlinTypeK.I0()) || p1(kotlinTypeK) || (kotlinTypeK instanceof DefinitelyNotNullType);
            if (z8) {
                sb.append("(");
            }
            Y1(sb, kotlinTypeK);
            if (z8) {
                sb.append(")");
            }
            sb.append(FileUtils.FILE_EXTENSION_SEPARATOR);
        }
        sb.append("(");
        if (!FunctionTypesKt.n(kotlinType) || kotlinType.F0().size() > 1) {
            int i7 = 0;
            for (TypeProjection typeProjection : FunctionTypesKt.m(kotlinType)) {
                int i8 = i7 + 1;
                if (i7 > 0) {
                    sb.append(SearchAddress.SEPARATOR);
                }
                if (N0()) {
                    KotlinType type = typeProjection.getType();
                    Intrinsics.i(type, "getType(...)");
                    nameD = FunctionTypesKt.d(type);
                } else {
                    nameD = null;
                }
                if (nameD != null) {
                    sb.append(T(nameD, false));
                    sb.append(": ");
                }
                sb.append(V(typeProjection));
                i7 = i8;
            }
        } else {
            sb.append("???");
        }
        sb.append(") ");
        sb.append(r0());
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        Y1(sb, FunctionTypesKt.l(kotlinType));
        if (z7) {
            sb.append(")");
        }
        if (zI0) {
            sb.append("?");
        }
    }

    private final void P1(VariableDescriptor variableDescriptor, StringBuilder sb) {
        ConstantValue constantValueR0;
        String strF1;
        if (!G0() || (constantValueR0 = variableDescriptor.r0()) == null || (strF1 = F1(constantValueR0)) == null) {
            return;
        }
        sb.append(" = ");
        sb.append(s0(strF1));
    }

    private final String Q1(String str) {
        int i7 = WhenMappings.f51634a[d1().ordinal()];
        if (i7 == 1) {
            return str;
        }
        if (i7 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        if (y0()) {
            return str;
        }
        return "<b>" + str + "</b>";
    }

    private final void R1(CallableMemberDescriptor callableMemberDescriptor, StringBuilder sb) {
        if (I0().contains(DescriptorRendererModifier.MEMBER_KIND) && i1() && callableMemberDescriptor.getKind() != CallableMemberDescriptor.Kind.DECLARATION) {
            sb.append("/*");
            sb.append(CapitalizeDecapitalizeKt.f(callableMemberDescriptor.getKind().name()));
            sb.append("*/ ");
        }
    }

    private final void S1(MemberDescriptor memberDescriptor, StringBuilder sb) {
        W1(sb, memberDescriptor.isExternal(), "external");
        boolean z6 = false;
        W1(sb, I0().contains(DescriptorRendererModifier.EXPECT) && memberDescriptor.o0(), "expect");
        if (I0().contains(DescriptorRendererModifier.ACTUAL) && memberDescriptor.f0()) {
            z6 = true;
        }
        W1(sb, z6, "actual");
    }

    private final void U1(Modality modality, StringBuilder sb, Modality modality2) {
        if (V0() || modality != modality2) {
            W1(sb, I0().contains(DescriptorRendererModifier.MODALITY), CapitalizeDecapitalizeKt.f(modality.name()));
        }
    }

    private final void V1(CallableMemberDescriptor callableMemberDescriptor, StringBuilder sb) {
        if (DescriptorUtils.J(callableMemberDescriptor) && callableMemberDescriptor.f() == Modality.FINAL) {
            return;
        }
        if (L0() == OverrideRenderingPolicy.RENDER_OVERRIDE && callableMemberDescriptor.f() == Modality.OPEN && t1(callableMemberDescriptor)) {
            return;
        }
        Modality modalityF = callableMemberDescriptor.f();
        Intrinsics.i(modalityF, "getModality(...)");
        U1(modalityF, sb, q1(callableMemberDescriptor));
    }

    private final void W1(StringBuilder sb, boolean z6, String str) {
        if (z6) {
            sb.append(Q1(str));
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X1(DeclarationDescriptor declarationDescriptor, StringBuilder sb, boolean z6) {
        Name name = declarationDescriptor.getName();
        Intrinsics.i(name, "getName(...)");
        sb.append(T(name, z6));
    }

    private final void Y1(StringBuilder sb, KotlinType kotlinType) {
        UnwrappedType unwrappedTypeK0 = kotlinType.K0();
        AbbreviatedType abbreviatedType = unwrappedTypeK0 instanceof AbbreviatedType ? (AbbreviatedType) unwrappedTypeK0 : null;
        if (abbreviatedType == null) {
            Z1(sb, kotlinType);
            return;
        }
        if (Y0()) {
            Z1(sb, abbreviatedType.W());
            return;
        }
        Z1(sb, abbreviatedType.T0());
        if (Z0()) {
            u1(sb, abbreviatedType);
        }
    }

    private final void Z1(StringBuilder sb, KotlinType kotlinType) {
        if ((kotlinType instanceof WrappedType) && getDebugMode() && !((WrappedType) kotlinType).M0()) {
            sb.append("<Not computed yet>");
            return;
        }
        UnwrappedType unwrappedTypeK0 = kotlinType.K0();
        if (unwrappedTypeK0 instanceof FlexibleType) {
            sb.append(((FlexibleType) unwrappedTypeK0).R0(this, this));
        } else {
            if (!(unwrappedTypeK0 instanceof SimpleType)) {
                throw new NoWhenBranchMatchedException();
            }
            j2(sb, (SimpleType) unwrappedTypeK0);
        }
    }

    private final void a2(CallableMemberDescriptor callableMemberDescriptor, StringBuilder sb) {
        if (I0().contains(DescriptorRendererModifier.OVERRIDE) && t1(callableMemberDescriptor) && L0() != OverrideRenderingPolicy.RENDER_OPEN) {
            W1(sb, true, "override");
            if (i1()) {
                sb.append("/*");
                sb.append(callableMemberDescriptor.e().size());
                sb.append("*/ ");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b2(PackageFragmentDescriptor packageFragmentDescriptor, StringBuilder sb) {
        c2(packageFragmentDescriptor.d(), "package-fragment", sb);
        if (getDebugMode()) {
            sb.append(" in ");
            X1(packageFragmentDescriptor.b(), sb, false);
        }
    }

    private final void c2(FqName fqName, String str, StringBuilder sb) {
        sb.append(Q1(str));
        FqNameUnsafe fqNameUnsafeJ = fqName.j();
        Intrinsics.i(fqNameUnsafeJ, "toUnsafe(...)");
        String strS = S(fqNameUnsafeJ);
        if (strS.length() > 0) {
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb.append(strS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d2(PackageViewDescriptor packageViewDescriptor, StringBuilder sb) {
        c2(packageViewDescriptor.d(), WiseOpenHianalyticsData.UNION_PACKAGE, sb);
        if (getDebugMode()) {
            sb.append(" in context of ");
            X1(packageViewDescriptor.A0(), sb, false);
        }
    }

    private final void e2(StringBuilder sb, PossiblyInnerType possiblyInnerType) {
        PossiblyInnerType possiblyInnerTypeC = possiblyInnerType.c();
        if (possiblyInnerTypeC != null) {
            e2(sb, possiblyInnerTypeC);
            sb.append('.');
            Name name = possiblyInnerType.b().getName();
            Intrinsics.i(name, "getName(...)");
            sb.append(T(name, false));
        } else {
            TypeConstructor typeConstructorK = possiblyInnerType.b().k();
            Intrinsics.i(typeConstructorK, "getTypeConstructor(...)");
            sb.append(q2(typeConstructorK));
        }
        sb.append(p2(possiblyInnerType.a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f2(PropertyDescriptor propertyDescriptor, StringBuilder sb) {
        if (!c1()) {
            if (!b1()) {
                g2(propertyDescriptor, sb);
                List listY0 = propertyDescriptor.y0();
                Intrinsics.i(listY0, "getContextReceiverParameters(...)");
                I1(listY0, sb);
                DescriptorVisibility visibility = propertyDescriptor.getVisibility();
                Intrinsics.i(visibility, "getVisibility(...)");
                C2(visibility, sb);
                boolean z6 = false;
                W1(sb, I0().contains(DescriptorRendererModifier.CONST) && propertyDescriptor.isConst(), "const");
                S1(propertyDescriptor, sb);
                V1(propertyDescriptor, sb);
                a2(propertyDescriptor, sb);
                if (I0().contains(DescriptorRendererModifier.LATEINIT) && propertyDescriptor.z0()) {
                    z6 = true;
                }
                W1(sb, z6, "lateinit");
                R1(propertyDescriptor, sb);
            }
            y2(this, propertyDescriptor, sb, false, 4, null);
            List typeParameters = propertyDescriptor.getTypeParameters();
            Intrinsics.i(typeParameters, "getTypeParameters(...)");
            w2(typeParameters, sb, true);
            h2(propertyDescriptor, sb);
        }
        X1(propertyDescriptor, sb, true);
        sb.append(": ");
        KotlinType type = propertyDescriptor.getType();
        Intrinsics.i(type, "getType(...)");
        sb.append(U(type));
        i2(propertyDescriptor, sb);
        P1(propertyDescriptor, sb);
        List typeParameters2 = propertyDescriptor.getTypeParameters();
        Intrinsics.i(typeParameters2, "getTypeParameters(...)");
        D2(typeParameters2, sb);
    }

    private final void g2(PropertyDescriptor propertyDescriptor, StringBuilder sb) {
        if (I0().contains(DescriptorRendererModifier.ANNOTATIONS)) {
            z1(this, sb, propertyDescriptor, null, 2, null);
            FieldDescriptor fieldDescriptorL = propertyDescriptor.L();
            if (fieldDescriptorL != null) {
                y1(sb, fieldDescriptorL, AnnotationUseSiteTarget.FIELD);
            }
            FieldDescriptor fieldDescriptorA = propertyDescriptor.A();
            if (fieldDescriptorA != null) {
                y1(sb, fieldDescriptorA, AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD);
            }
            if (P0() == PropertyAccessorRenderingPolicy.NONE) {
                PropertyGetterDescriptor getter = propertyDescriptor.getGetter();
                if (getter != null) {
                    y1(sb, getter, AnnotationUseSiteTarget.PROPERTY_GETTER);
                }
                PropertySetterDescriptor setter = propertyDescriptor.getSetter();
                if (setter != null) {
                    y1(sb, setter, AnnotationUseSiteTarget.PROPERTY_SETTER);
                    List listG = setter.g();
                    Intrinsics.i(listG, "getValueParameters(...)");
                    ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) CollectionsKt___CollectionsKt.E0(listG);
                    Intrinsics.g(valueParameterDescriptor);
                    y1(sb, valueParameterDescriptor, AnnotationUseSiteTarget.SETTER_PARAMETER);
                }
            }
        }
    }

    private final void h2(CallableDescriptor callableDescriptor, StringBuilder sb) {
        ReceiverParameterDescriptor receiverParameterDescriptorC0 = callableDescriptor.c0();
        if (receiverParameterDescriptorC0 != null) {
            y1(sb, receiverParameterDescriptorC0, AnnotationUseSiteTarget.RECEIVER);
            KotlinType type = receiverParameterDescriptorC0.getType();
            Intrinsics.i(type, "getType(...)");
            sb.append(L1(type));
            sb.append(FileUtils.FILE_EXTENSION_SEPARATOR);
        }
    }

    private final void i2(CallableDescriptor callableDescriptor, StringBuilder sb) {
        ReceiverParameterDescriptor receiverParameterDescriptorC0;
        if (Q0() && (receiverParameterDescriptorC0 = callableDescriptor.c0()) != null) {
            sb.append(" on ");
            KotlinType type = receiverParameterDescriptorC0.getType();
            Intrinsics.i(type, "getType(...)");
            sb.append(U(type));
        }
    }

    private final void j2(StringBuilder sb, SimpleType simpleType) {
        if (Intrinsics.e(simpleType, TypeUtils.f52293b) || TypeUtils.k(simpleType)) {
            sb.append("???");
            return;
        }
        if (ErrorUtils.o(simpleType)) {
            if (!f1()) {
                sb.append("???");
                return;
            }
            TypeConstructor typeConstructorH0 = simpleType.H0();
            Intrinsics.h(typeConstructorH0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
            sb.append(K1(((ErrorTypeConstructor) typeConstructorH0).g(0)));
            return;
        }
        if (KotlinTypeKt.a(simpleType)) {
            J1(sb, simpleType);
        } else if (E2(simpleType)) {
            O1(sb, simpleType);
        } else {
            J1(sb, simpleType);
        }
    }

    private final void k2(StringBuilder sb) {
        int length = sb.length();
        if (length == 0 || sb.charAt(length - 1) != ' ') {
            sb.append(' ');
        }
    }

    private final void l2(ClassDescriptor classDescriptor, StringBuilder sb) {
        if (m1() || KotlinBuiltIns.n0(classDescriptor.p())) {
            return;
        }
        Collection collectionE = classDescriptor.k().e();
        Intrinsics.i(collectionE, "getSupertypes(...)");
        if (collectionE.isEmpty()) {
            return;
        }
        if (collectionE.size() == 1 && KotlinBuiltIns.b0((KotlinType) collectionE.iterator().next())) {
            return;
        }
        k2(sb);
        sb.append(": ");
        CollectionsKt___CollectionsKt.n0(collectionE, sb, SearchAddress.SEPARATOR, null, null, 0, null, new p(this), 60, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence m2(DescriptorRendererImpl this$0, KotlinType kotlinType) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.g(kotlinType);
        return this$0.U(kotlinType);
    }

    private final void n2(FunctionDescriptor functionDescriptor, StringBuilder sb) {
        W1(sb, functionDescriptor.isSuspend(), "suspend");
    }

    private final void o0(StringBuilder sb, DeclarationDescriptor declarationDescriptor) {
        DeclarationDescriptor declarationDescriptorB;
        String name;
        if ((declarationDescriptor instanceof PackageFragmentDescriptor) || (declarationDescriptor instanceof PackageViewDescriptor) || (declarationDescriptorB = declarationDescriptor.b()) == null || (declarationDescriptorB instanceof ModuleDescriptor)) {
            return;
        }
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        sb.append(T1("defined in"));
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        FqNameUnsafe fqNameUnsafeM = DescriptorUtils.m(declarationDescriptorB);
        Intrinsics.i(fqNameUnsafeM, "getFqName(...)");
        sb.append(fqNameUnsafeM.e() ? "root package" : S(fqNameUnsafeM));
        if (k1() && (declarationDescriptorB instanceof PackageFragmentDescriptor) && (declarationDescriptor instanceof DeclarationDescriptorWithSource) && (name = ((DeclarationDescriptorWithSource) declarationDescriptor).getSource().b().getName()) != null) {
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb.append(T1("in file"));
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb.append(name);
        }
    }

    private final String o1() {
        return s0(">");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o2(TypeAliasDescriptor typeAliasDescriptor, StringBuilder sb) {
        z1(this, sb, typeAliasDescriptor, null, 2, null);
        DescriptorVisibility visibility = typeAliasDescriptor.getVisibility();
        Intrinsics.i(visibility, "getVisibility(...)");
        C2(visibility, sb);
        S1(typeAliasDescriptor, sb);
        sb.append(Q1("typealias"));
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        X1(typeAliasDescriptor, sb, true);
        List listQ = typeAliasDescriptor.q();
        Intrinsics.i(listQ, "getDeclaredTypeParameters(...)");
        w2(listQ, sb, false);
        A1(typeAliasDescriptor, sb);
        sb.append(" = ");
        sb.append(U(typeAliasDescriptor.w0()));
    }

    private final void p0(StringBuilder sb, List list) {
        CollectionsKt___CollectionsKt.n0(list, sb, SearchAddress.SEPARATOR, null, null, 0, null, new n(this), 60, null);
    }

    private final boolean p1(KotlinType kotlinType) {
        return FunctionTypesKt.r(kotlinType) || !kotlinType.getAnnotations().isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence q0(DescriptorRendererImpl this$0, TypeProjection it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        if (it.b()) {
            return "*";
        }
        KotlinType type = it.getType();
        Intrinsics.i(type, "getType(...)");
        String strU = this$0.U(type);
        if (it.c() == Variance.INVARIANT) {
            return strU;
        }
        return it.c() + ' ' + strU;
    }

    private final Modality q1(MemberDescriptor memberDescriptor) {
        if (memberDescriptor instanceof ClassDescriptor) {
            return ((ClassDescriptor) memberDescriptor).getKind() == ClassKind.INTERFACE ? Modality.ABSTRACT : Modality.FINAL;
        }
        DeclarationDescriptor declarationDescriptorB = memberDescriptor.b();
        ClassDescriptor classDescriptor = declarationDescriptorB instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorB : null;
        if (classDescriptor == null) {
            return Modality.FINAL;
        }
        if (!(memberDescriptor instanceof CallableMemberDescriptor)) {
            return Modality.FINAL;
        }
        CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) memberDescriptor;
        Collection collectionE = callableMemberDescriptor.e();
        Intrinsics.i(collectionE, "getOverriddenDescriptors(...)");
        if ((!collectionE.isEmpty()) && classDescriptor.f() != Modality.FINAL) {
            return Modality.OPEN;
        }
        if (classDescriptor.getKind() != ClassKind.INTERFACE || Intrinsics.e(callableMemberDescriptor.getVisibility(), DescriptorVisibilities.f49723a)) {
            return Modality.FINAL;
        }
        Modality modalityF = callableMemberDescriptor.f();
        Modality modality = Modality.ABSTRACT;
        return modalityF == modality ? modality : Modality.OPEN;
    }

    private final String r0() {
        int i7 = WhenMappings.f51634a[d1().ordinal()];
        if (i7 == 1) {
            return s0("->");
        }
        if (i7 == 2) {
            return "&rarr;";
        }
        throw new NoWhenBranchMatchedException();
    }

    private final boolean r1(AnnotationDescriptor annotationDescriptor) {
        return Intrinsics.e(annotationDescriptor.d(), StandardNames.FqNames.E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object r2(KotlinType it) {
        Intrinsics.j(it, "it");
        return it instanceof StubTypeForBuilderInference ? ((StubTypeForBuilderInference) it).Q0() : it;
    }

    private final String s0(String str) {
        return d1().g(str);
    }

    private final String s1() {
        return s0("<");
    }

    private final void s2(StringBuilder sb, KotlinType kotlinType, TypeConstructor typeConstructor) {
        PossiblyInnerType possiblyInnerTypeD = TypeParameterUtilsKt.d(kotlinType);
        if (possiblyInnerTypeD != null) {
            e2(sb, possiblyInnerTypeD);
        } else {
            sb.append(q2(typeConstructor));
            sb.append(p2(kotlinType.F0()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DescriptorRendererImpl t0(DescriptorRendererImpl this$0) {
        Intrinsics.j(this$0, "this$0");
        DescriptorRenderer descriptorRendererW = this$0.W(q.f51682b);
        Intrinsics.h(descriptorRendererW, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
        return (DescriptorRendererImpl) descriptorRendererW;
    }

    private final boolean t1(CallableMemberDescriptor callableMemberDescriptor) {
        return !callableMemberDescriptor.e().isEmpty();
    }

    static /* synthetic */ void t2(DescriptorRendererImpl descriptorRendererImpl, StringBuilder sb, KotlinType kotlinType, TypeConstructor typeConstructor, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            typeConstructor = kotlinType.H0();
        }
        descriptorRendererImpl.s2(sb, kotlinType, typeConstructor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u0(DescriptorRendererOptions withOptions) {
        Intrinsics.j(withOptions, "$this$withOptions");
        withOptions.e(y.k(withOptions.c(), kotlin.collections.f.n(StandardNames.FqNames.C, StandardNames.FqNames.D)));
        return Unit.f48771a;
    }

    private final void u1(StringBuilder sb, AbbreviatedType abbreviatedType) {
        RenderingFormat renderingFormatD1 = d1();
        RenderingFormat renderingFormat = RenderingFormat.HTML;
        if (renderingFormatD1 == renderingFormat) {
            sb.append("<font color=\"808080\"><i>");
        }
        sb.append(" /* = ");
        Z1(sb, abbreviatedType.W());
        sb.append(" */");
        if (d1() == renderingFormat) {
            sb.append("</i></font>");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u2(TypeParameterDescriptor typeParameterDescriptor, StringBuilder sb, boolean z6) {
        if (z6) {
            sb.append(s1());
        }
        if (i1()) {
            sb.append("/*");
            sb.append(typeParameterDescriptor.getIndex());
            sb.append("*/ ");
        }
        W1(sb, typeParameterDescriptor.t(), "reified");
        String strK = typeParameterDescriptor.h().k();
        boolean z7 = true;
        W1(sb, strK.length() > 0, strK);
        z1(this, sb, typeParameterDescriptor, null, 2, null);
        X1(typeParameterDescriptor, sb, z6);
        int size = typeParameterDescriptor.getUpperBounds().size();
        if ((size > 1 && !z6) || size == 1) {
            KotlinType kotlinType = (KotlinType) typeParameterDescriptor.getUpperBounds().iterator().next();
            if (!KotlinBuiltIns.j0(kotlinType)) {
                sb.append(" : ");
                Intrinsics.g(kotlinType);
                sb.append(U(kotlinType));
            }
        } else if (z6) {
            for (KotlinType kotlinType2 : typeParameterDescriptor.getUpperBounds()) {
                if (!KotlinBuiltIns.j0(kotlinType2)) {
                    if (z7) {
                        sb.append(" : ");
                    } else {
                        sb.append(" & ");
                    }
                    Intrinsics.g(kotlinType2);
                    sb.append(U(kotlinType2));
                    z7 = false;
                }
            }
        }
        if (z6) {
            sb.append(o1());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v1(PropertyAccessorDescriptor propertyAccessorDescriptor, StringBuilder sb) {
        S1(propertyAccessorDescriptor, sb);
    }

    private final void v2(StringBuilder sb, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u2((TypeParameterDescriptor) it.next(), sb, false);
            if (it.hasNext()) {
                sb.append(SearchAddress.SEPARATOR);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    private final void w1(FunctionDescriptor functionDescriptor, StringBuilder sb) {
        boolean z6;
        boolean z7 = false;
        if (functionDescriptor.isOperator()) {
            Collection collectionE = functionDescriptor.e();
            Intrinsics.i(collectionE, "getOverriddenDescriptors(...)");
            Collection collection = collectionE;
            if (!collection.isEmpty()) {
                Iterator it = collection.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((FunctionDescriptor) it.next()).isOperator()) {
                            if (!w0()) {
                                z6 = false;
                            }
                        }
                    }
                }
            }
            z6 = true;
        } else {
            z6 = false;
        }
        if (functionDescriptor.isInfix()) {
            Collection collectionE2 = functionDescriptor.e();
            Intrinsics.i(collectionE2, "getOverriddenDescriptors(...)");
            Collection collection2 = collectionE2;
            if (collection2.isEmpty()) {
                z7 = true;
            } else {
                Iterator it2 = collection2.iterator();
                while (it2.hasNext()) {
                    if (((FunctionDescriptor) it2.next()).isInfix()) {
                        if (w0()) {
                            break;
                        }
                    }
                }
                z7 = true;
            }
        }
        W1(sb, functionDescriptor.v(), "tailrec");
        n2(functionDescriptor, sb);
        W1(sb, functionDescriptor.isInline(), "inline");
        W1(sb, z7, "infix");
        W1(sb, z6, "operator");
    }

    private final void w2(List list, StringBuilder sb, boolean z6) {
        if (!n1() && (!list.isEmpty())) {
            sb.append(s1());
            v2(sb, list);
            sb.append(o1());
            if (z6) {
                sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            }
        }
    }

    private final List x1(AnnotationDescriptor annotationDescriptor) {
        ClassConstructorDescriptor classConstructorDescriptorW;
        List listG;
        Map mapA = annotationDescriptor.a();
        List listK = null;
        ClassDescriptor classDescriptorL = U0() ? DescriptorUtilsKt.l(annotationDescriptor) : null;
        if (classDescriptorL != null && (classConstructorDescriptorW = classDescriptorL.w()) != null && (listG = classConstructorDescriptorW.g()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listG) {
                if (((ValueParameterDescriptor) obj).N()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ValueParameterDescriptor) it.next()).getName());
            }
            listK = arrayList2;
        }
        if (listK == null) {
            listK = kotlin.collections.f.k();
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listK) {
            if (!mapA.containsKey((Name) obj2)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(kotlin.collections.g.v(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((Name) it2.next()).f() + " = ...");
        }
        Set<Map.Entry> setEntrySet = mapA.entrySet();
        ArrayList arrayList5 = new ArrayList(kotlin.collections.g.v(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            Name name = (Name) entry.getKey();
            ConstantValue constantValue = (ConstantValue) entry.getValue();
            StringBuilder sb = new StringBuilder();
            sb.append(name.f());
            sb.append(" = ");
            sb.append(!listK.contains(name) ? F1(constantValue) : "...");
            arrayList5.add(sb.toString());
        }
        return CollectionsKt___CollectionsKt.I0(CollectionsKt___CollectionsKt.A0(arrayList4, arrayList5));
    }

    private final void x2(VariableDescriptor variableDescriptor, StringBuilder sb, boolean z6) {
        if (z6 || !(variableDescriptor instanceof ValueParameterDescriptor)) {
            sb.append(Q1(variableDescriptor.z() ? "var" : "val"));
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        }
    }

    private final void y1(StringBuilder sb, Annotated annotated, AnnotationUseSiteTarget annotationUseSiteTarget) {
        if (I0().contains(DescriptorRendererModifier.ANNOTATIONS)) {
            Set setC = annotated instanceof KotlinType ? c() : D0();
            Function1 function1X0 = x0();
            for (AnnotationDescriptor annotationDescriptor : annotated.getAnnotations()) {
                if (!CollectionsKt___CollectionsKt.Y(setC, annotationDescriptor.d()) && !r1(annotationDescriptor) && (function1X0 == null || ((Boolean) function1X0.invoke(annotationDescriptor)).booleanValue())) {
                    sb.append(P(annotationDescriptor, annotationUseSiteTarget));
                    if (C0()) {
                        sb.append('\n');
                        Intrinsics.i(sb, "append(...)");
                    } else {
                        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                    }
                }
            }
        }
    }

    static /* synthetic */ void y2(DescriptorRendererImpl descriptorRendererImpl, VariableDescriptor variableDescriptor, StringBuilder sb, boolean z6, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            z6 = false;
        }
        descriptorRendererImpl.x2(variableDescriptor, sb, z6);
    }

    static /* synthetic */ void z1(DescriptorRendererImpl descriptorRendererImpl, StringBuilder sb, Annotated annotated, AnnotationUseSiteTarget annotationUseSiteTarget, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            annotationUseSiteTarget = null;
        }
        descriptorRendererImpl.y1(sb, annotated, annotationUseSiteTarget);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x005f  */
    public final void z2(ValueParameterDescriptor valueParameterDescriptor, boolean z6, StringBuilder sb, boolean z7) {
        boolean z8;
        if (z7) {
            sb.append(Q1("value-parameter"));
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        }
        if (i1()) {
            sb.append("/*");
            sb.append(valueParameterDescriptor.getIndex());
            sb.append("*/ ");
        }
        z1(this, sb, valueParameterDescriptor, null, 2, null);
        W1(sb, valueParameterDescriptor.u0(), "crossinline");
        W1(sb, valueParameterDescriptor.s0(), "noinline");
        if (X0()) {
            CallableDescriptor callableDescriptorB = valueParameterDescriptor.b();
            ClassConstructorDescriptor classConstructorDescriptor = callableDescriptorB instanceof ClassConstructorDescriptor ? (ClassConstructorDescriptor) callableDescriptorB : null;
            if (classConstructorDescriptor != null) {
                z8 = classConstructorDescriptor.j0();
            }
        }
        boolean z9 = z8;
        if (z9) {
            W1(sb, v0(), "actual");
        }
        B2(valueParameterDescriptor, z6, sb, z7, z9);
        if (B0() != null) {
            if (getDebugMode() ? valueParameterDescriptor.N() : DescriptorUtilsKt.f(valueParameterDescriptor)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(" = ");
                Function1 function1B0 = B0();
                Intrinsics.g(function1B0);
                sb2.append((String) function1B0.invoke(valueParameterDescriptor));
                sb.append(sb2.toString());
            }
        }
    }

    public ClassifierNamePolicy A0() {
        return this.f51630m.B();
    }

    public Function1 B0() {
        return this.f51630m.C();
    }

    public boolean C0() {
        return this.f51630m.D();
    }

    public Set D0() {
        return this.f51630m.E();
    }

    public String D1(ClassifierDescriptor klass) {
        Intrinsics.j(klass, "klass");
        return ErrorUtils.m(klass) ? klass.k().toString() : A0().a(klass, this);
    }

    public boolean F0() {
        return this.f51630m.F();
    }

    public boolean G0() {
        return this.f51630m.G();
    }

    public boolean H0() {
        return this.f51630m.H();
    }

    public Set I0() {
        return this.f51630m.I();
    }

    public boolean J0() {
        return this.f51630m.J();
    }

    public final DescriptorRendererOptionsImpl K0() {
        return this.f51630m;
    }

    public OverrideRenderingPolicy L0() {
        return this.f51630m.K();
    }

    public ParameterNameRenderingPolicy M0() {
        return this.f51630m.L();
    }

    public boolean N0() {
        return this.f51630m.M();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    public String O(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.j(declarationDescriptor, "declarationDescriptor");
        StringBuilder sb = new StringBuilder();
        declarationDescriptor.T(new RenderDeclarationDescriptorVisitor(), sb);
        if (j1()) {
            o0(sb, declarationDescriptor);
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public boolean O0() {
        return this.f51630m.N();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    public String P(AnnotationDescriptor annotation, AnnotationUseSiteTarget annotationUseSiteTarget) {
        Intrinsics.j(annotation, "annotation");
        StringBuilder sb = new StringBuilder();
        sb.append('@');
        if (annotationUseSiteTarget != null) {
            sb.append(annotationUseSiteTarget.g() + ':');
        }
        KotlinType type = annotation.getType();
        sb.append(U(type));
        if (h()) {
            List listX1 = x1(annotation);
            if (j() || (!listX1.isEmpty())) {
                CollectionsKt___CollectionsKt.n0(listX1, sb, SearchAddress.SEPARATOR, "(", ")", 0, null, null, 112, null);
            }
        }
        if (i1() && (KotlinTypeKt.a(type) || (type.H0().c() instanceof NotFoundClasses.MockClassDescriptor))) {
            sb.append(" /* annotation class not found */");
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public PropertyAccessorRenderingPolicy P0() {
        return this.f51630m.O();
    }

    public boolean Q0() {
        return this.f51630m.Q();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    public String R(String lowerRendered, String upperRendered, KotlinBuiltIns builtIns) {
        Intrinsics.j(lowerRendered, "lowerRendered");
        Intrinsics.j(upperRendered, "upperRendered");
        Intrinsics.j(builtIns, "builtIns");
        if (RenderingUtilsKt.f(lowerRendered, upperRendered)) {
            if (!kotlin.text.m.I(upperRendered, "(", false, 2, null)) {
                return lowerRendered + '!';
            }
            return '(' + lowerRendered + ")!";
        }
        ClassifierNamePolicy classifierNamePolicyA0 = A0();
        ClassDescriptor classDescriptorW = builtIns.w();
        Intrinsics.i(classDescriptorW, "getCollection(...)");
        String strW0 = StringsKt__StringsKt.W0(classifierNamePolicyA0.a(classDescriptorW, this), "Collection", null, 2, null);
        String strD = RenderingUtilsKt.d(lowerRendered, strW0 + "Mutable", upperRendered, strW0, strW0 + "(Mutable)");
        if (strD != null) {
            return strD;
        }
        String strD2 = RenderingUtilsKt.d(lowerRendered, strW0 + "MutableMap.MutableEntry", upperRendered, strW0 + "Map.Entry", strW0 + "(Mutable)Map.(Mutable)Entry");
        if (strD2 != null) {
            return strD2;
        }
        ClassifierNamePolicy classifierNamePolicyA1 = A0();
        ClassDescriptor classDescriptorJ = builtIns.j();
        Intrinsics.i(classDescriptorJ, "getArray(...)");
        String strW1 = StringsKt__StringsKt.W0(classifierNamePolicyA1.a(classDescriptorJ, this), "Array", null, 2, null);
        String strD3 = RenderingUtilsKt.d(lowerRendered, strW1 + s0("Array<"), upperRendered, strW1 + s0("Array<out "), strW1 + s0("Array<(out) "));
        if (strD3 != null) {
            return strD3;
        }
        return '(' + lowerRendered + ".." + upperRendered + ')';
    }

    public boolean R0() {
        return this.f51630m.R();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    public String S(FqNameUnsafe fqName) {
        Intrinsics.j(fqName, "fqName");
        List listH = fqName.h();
        Intrinsics.i(listH, "pathSegments(...)");
        return M1(listH);
    }

    public boolean S0() {
        return this.f51630m.S();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    public String T(Name name, boolean z6) {
        Intrinsics.j(name, "name");
        String strS0 = s0(RenderingUtilsKt.b(name));
        if (!y0() || d1() != RenderingFormat.HTML || !z6) {
            return strS0;
        }
        return "<b>" + strS0 + "</b>";
    }

    public boolean T0() {
        return this.f51630m.T();
    }

    public String T1(String message) {
        Intrinsics.j(message, "message");
        int i7 = WhenMappings.f51634a[d1().ordinal()];
        if (i7 == 1) {
            return message;
        }
        if (i7 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "<i>" + message + "</i>";
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    public String U(KotlinType type) {
        Intrinsics.j(type, "type");
        StringBuilder sb = new StringBuilder();
        Y1(sb, (KotlinType) e1().invoke(type));
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public boolean U0() {
        return this.f51630m.U();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    public String V(TypeProjection typeProjection) {
        Intrinsics.j(typeProjection, "typeProjection");
        StringBuilder sb = new StringBuilder();
        p0(sb, kotlin.collections.e.e(typeProjection));
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public boolean V0() {
        return this.f51630m.V();
    }

    public boolean W0() {
        return this.f51630m.W();
    }

    public boolean X0() {
        return this.f51630m.X();
    }

    public boolean Y0() {
        return this.f51630m.Y();
    }

    public boolean Z0() {
        return this.f51630m.Z();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void a(ParameterNameRenderingPolicy parameterNameRenderingPolicy) {
        Intrinsics.j(parameterNameRenderingPolicy, "<set-?>");
        this.f51630m.a(parameterNameRenderingPolicy);
    }

    public boolean a1() {
        return this.f51630m.a0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public boolean b() {
        return this.f51630m.b();
    }

    public boolean b1() {
        return this.f51630m.b0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public Set c() {
        return this.f51630m.c();
    }

    public boolean c1() {
        return this.f51630m.c0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public AnnotationArgumentsRenderingPolicy d() {
        return this.f51630m.d();
    }

    public RenderingFormat d1() {
        return this.f51630m.d0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void e(Set set) {
        Intrinsics.j(set, "<set-?>");
        this.f51630m.e(set);
    }

    public Function1 e1() {
        return this.f51630m.e0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void f(Set set) {
        Intrinsics.j(set, "<set-?>");
        this.f51630m.f(set);
    }

    public boolean f1() {
        return this.f51630m.f0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void g(boolean z6) {
        this.f51630m.g(z6);
    }

    public boolean g1() {
        return this.f51630m.g0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public boolean getDebugMode() {
        return this.f51630m.getDebugMode();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public boolean h() {
        return this.f51630m.h();
    }

    public DescriptorRenderer.ValueParametersHandler h1() {
        return this.f51630m.h0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void i(boolean z6) {
        this.f51630m.i(z6);
    }

    public boolean i1() {
        return this.f51630m.i0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public boolean j() {
        return this.f51630m.j();
    }

    public boolean j1() {
        return this.f51630m.j0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void k(boolean z6) {
        this.f51630m.k(z6);
    }

    public boolean k1() {
        return this.f51630m.k0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void l(boolean z6) {
        this.f51630m.l(z6);
    }

    public boolean l1() {
        return this.f51630m.l0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void m(boolean z6) {
        this.f51630m.m(z6);
    }

    public boolean m1() {
        return this.f51630m.m0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void n(boolean z6) {
        this.f51630m.n(z6);
    }

    public boolean n1() {
        return this.f51630m.n0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void o(RenderingFormat renderingFormat) {
        Intrinsics.j(renderingFormat, "<set-?>");
        this.f51630m.o(renderingFormat);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void p(AnnotationArgumentsRenderingPolicy annotationArgumentsRenderingPolicy) {
        Intrinsics.j(annotationArgumentsRenderingPolicy, "<set-?>");
        this.f51630m.p(annotationArgumentsRenderingPolicy);
    }

    public String p2(List typeArguments) {
        Intrinsics.j(typeArguments, "typeArguments");
        if (typeArguments.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(s1());
        p0(sb, typeArguments);
        sb.append(o1());
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void q(ClassifierNamePolicy classifierNamePolicy) {
        Intrinsics.j(classifierNamePolicy, "<set-?>");
        this.f51630m.q(classifierNamePolicy);
    }

    public String q2(TypeConstructor typeConstructor) {
        Intrinsics.j(typeConstructor, "typeConstructor");
        ClassifierDescriptor classifierDescriptorC = typeConstructor.c();
        if ((classifierDescriptorC instanceof TypeParameterDescriptor) || (classifierDescriptorC instanceof ClassDescriptor) || (classifierDescriptorC instanceof TypeAliasDescriptor)) {
            return D1(classifierDescriptorC);
        }
        if (classifierDescriptorC == null) {
            return typeConstructor instanceof IntersectionTypeConstructor ? ((IntersectionTypeConstructor) typeConstructor).n(m.f51678b) : typeConstructor.toString();
        }
        throw new IllegalStateException(("Unexpected classifier: " + classifierDescriptorC.getClass()).toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void r(boolean z6) {
        this.f51630m.r(z6);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void setDebugMode(boolean z6) {
        this.f51630m.setDebugMode(z6);
    }

    public boolean v0() {
        return this.f51630m.w();
    }

    public boolean w0() {
        return this.f51630m.x();
    }

    public Function1 x0() {
        return this.f51630m.y();
    }

    public boolean y0() {
        return this.f51630m.z();
    }

    public boolean z0() {
        return this.f51630m.A();
    }
}
