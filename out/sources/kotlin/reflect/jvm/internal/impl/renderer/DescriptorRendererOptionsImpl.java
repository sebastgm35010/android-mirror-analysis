package kotlin.reflect.jvm.internal.impl.renderer;

import com.umeng.analytics.pro.bc;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nDescriptorRendererOptionsImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DescriptorRendererOptionsImpl.kt\norg/jetbrains/kotlin/renderer/DescriptorRendererOptionsImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Delegates.kt\nkotlin/properties/Delegates\n*L\n1#1,136:1\n1#2:137\n51#3,3:138\n*S KotlinDebug\n*F\n+ 1 DescriptorRendererOptionsImpl.kt\norg/jetbrains/kotlin/renderer/DescriptorRendererOptionsImpl\n*L\n61#1:138,3\n*E\n"})
public final class DescriptorRendererOptionsImpl implements DescriptorRendererOptions {
    static final /* synthetic */ KProperty[] Y = {Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "withDefinedIn", "getWithDefinedIn()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "modifiers", "getModifiers()Ljava/util/Set;")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "startFromName", "getStartFromName()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "debugMode", "getDebugMode()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "verbose", "getVerbose()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "unitReturnType", "getUnitReturnType()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "withoutReturnType", "getWithoutReturnType()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "enhancedTypes", "getEnhancedTypes()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "normalizedVisibilities", "getNormalizedVisibilities()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "renderDefaultVisibility", "getRenderDefaultVisibility()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "renderDefaultModality", "getRenderDefaultModality()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "renderConstructorDelegation", "getRenderConstructorDelegation()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "includePropertyConstant", "getIncludePropertyConstant()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "propertyConstantRenderer", "getPropertyConstantRenderer()Lkotlin/jvm/functions/Function1;")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "withoutTypeParameters", "getWithoutTypeParameters()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "withoutSuperTypes", "getWithoutSuperTypes()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "receiverAfterName", "getReceiverAfterName()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "renderCompanionObjectName", "getRenderCompanionObjectName()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "renderConstructorKeyword", "getRenderConstructorKeyword()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "renderTypeExpansions", "getRenderTypeExpansions()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "renderFunctionContracts", "getRenderFunctionContracts()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z")), Reflection.f(new MutablePropertyReference1Impl(Reflection.b(DescriptorRendererOptionsImpl.class), "informativeErrorType", "getInformativeErrorType()Z"))};
    private final ReadWriteProperty A;
    private final ReadWriteProperty B;
    private final ReadWriteProperty C;
    private final ReadWriteProperty D;
    private final ReadWriteProperty E;
    private final ReadWriteProperty F;
    private final ReadWriteProperty G;
    private final ReadWriteProperty H;
    private final ReadWriteProperty I;
    private final ReadWriteProperty J;
    private final ReadWriteProperty K;
    private final ReadWriteProperty L;
    private final ReadWriteProperty M;
    private final ReadWriteProperty N;
    private final ReadWriteProperty O;
    private final ReadWriteProperty P;
    private final ReadWriteProperty Q;
    private final ReadWriteProperty R;
    private final ReadWriteProperty S;
    private final ReadWriteProperty T;
    private final ReadWriteProperty U;
    private final ReadWriteProperty V;
    private final ReadWriteProperty W;
    private final ReadWriteProperty X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f51636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReadWriteProperty f51637b = q0(ClassifierNamePolicy.SOURCE_CODE_QUALIFIED.f51615a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ReadWriteProperty f51638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReadWriteProperty f51639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ReadWriteProperty f51640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ReadWriteProperty f51641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ReadWriteProperty f51642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ReadWriteProperty f51643h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ReadWriteProperty f51644i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ReadWriteProperty f51645j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ReadWriteProperty f51646k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ReadWriteProperty f51647l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ReadWriteProperty f51648m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ReadWriteProperty f51649n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ReadWriteProperty f51650o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ReadWriteProperty f51651p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ReadWriteProperty f51652q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ReadWriteProperty f51653r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final ReadWriteProperty f51654s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ReadWriteProperty f51655t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ReadWriteProperty f51656u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ReadWriteProperty f51657v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final ReadWriteProperty f51658w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ReadWriteProperty f51659x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ReadWriteProperty f51660y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ReadWriteProperty f51661z;

    public DescriptorRendererOptionsImpl() {
        Boolean bool = Boolean.TRUE;
        this.f51638c = q0(bool);
        this.f51639d = q0(bool);
        this.f51640e = q0(DescriptorRendererModifier.ALL_EXCEPT_ANNOTATIONS);
        Boolean bool2 = Boolean.FALSE;
        this.f51641f = q0(bool2);
        this.f51642g = q0(bool2);
        this.f51643h = q0(bool2);
        this.f51644i = q0(bool2);
        this.f51645j = q0(bool2);
        this.f51646k = q0(bool);
        this.f51647l = q0(bool2);
        this.f51648m = q0(bool2);
        this.f51649n = q0(bool2);
        this.f51650o = q0(bool);
        this.f51651p = q0(bool);
        this.f51652q = q0(bool2);
        this.f51653r = q0(bool2);
        this.f51654s = q0(bool2);
        this.f51655t = q0(bool2);
        this.f51656u = q0(bool2);
        this.f51657v = q0(null);
        this.f51658w = q0(bool2);
        this.f51659x = q0(bool2);
        this.f51660y = q0(r.f51683b);
        this.f51661z = q0(s.f51684b);
        this.A = q0(bool);
        this.B = q0(OverrideRenderingPolicy.RENDER_OPEN);
        this.C = q0(DescriptorRenderer.ValueParametersHandler.DEFAULT.f51629a);
        this.D = q0(RenderingFormat.PLAIN);
        this.E = q0(ParameterNameRenderingPolicy.ALL);
        this.F = q0(bool2);
        this.G = q0(bool2);
        this.H = q0(PropertyAccessorRenderingPolicy.DEBUG);
        this.I = q0(bool2);
        this.J = q0(bool2);
        this.K = q0(x.e());
        this.L = q0(ExcludedTypeAnnotations.f51663a.a());
        this.M = q0(null);
        this.N = q0(AnnotationArgumentsRenderingPolicy.NO_ARGUMENTS);
        this.O = q0(bool2);
        this.P = q0(bool);
        this.Q = q0(bool);
        this.R = q0(bool2);
        this.S = q0(bool);
        this.T = q0(bool);
        this.U = q0(bool2);
        this.V = q0(bool2);
        this.W = q0(bool2);
        this.X = q0(bool);
    }

    private final ReadWriteProperty q0(final Object obj) {
        Delegates delegates = Delegates.f49167a;
        return new ObservableProperty<Object>(obj) { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptionsImpl$property$$inlined$vetoable$1
            @Override // kotlin.properties.ObservableProperty
            protected boolean beforeChange(KProperty property, Object obj2, Object obj3) {
                Intrinsics.j(property, "property");
                if (this.o0()) {
                    throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
                }
                return true;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KotlinType r0(KotlinType it) {
        Intrinsics.j(it, "it");
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String v(ValueParameterDescriptor it) {
        Intrinsics.j(it, "it");
        return "...";
    }

    public boolean A() {
        return ((Boolean) this.f51644i.getValue(this, Y[7])).booleanValue();
    }

    public ClassifierNamePolicy B() {
        return (ClassifierNamePolicy) this.f51637b.getValue(this, Y[0]);
    }

    public Function1 C() {
        return (Function1) this.f51661z.getValue(this, Y[24]);
    }

    public boolean D() {
        return ((Boolean) this.J.getValue(this, Y[34])).booleanValue();
    }

    public Set E() {
        return (Set) this.K.getValue(this, Y[35]);
    }

    public boolean F() {
        return ((Boolean) this.S.getValue(this, Y[43])).booleanValue();
    }

    public boolean G() {
        return ((Boolean) this.f51656u.getValue(this, Y[19])).booleanValue();
    }

    public boolean H() {
        return ((Boolean) this.X.getValue(this, Y[48])).booleanValue();
    }

    public Set I() {
        return (Set) this.f51640e.getValue(this, Y[3]);
    }

    public boolean J() {
        return ((Boolean) this.f51649n.getValue(this, Y[12])).booleanValue();
    }

    public OverrideRenderingPolicy K() {
        return (OverrideRenderingPolicy) this.B.getValue(this, Y[26]);
    }

    public ParameterNameRenderingPolicy L() {
        return (ParameterNameRenderingPolicy) this.E.getValue(this, Y[29]);
    }

    public boolean M() {
        return ((Boolean) this.T.getValue(this, Y[44])).booleanValue();
    }

    public boolean N() {
        return ((Boolean) this.V.getValue(this, Y[46])).booleanValue();
    }

    public PropertyAccessorRenderingPolicy O() {
        return (PropertyAccessorRenderingPolicy) this.H.getValue(this, Y[32]);
    }

    public Function1 P() {
        return (Function1) this.f51657v.getValue(this, Y[20]);
    }

    public boolean Q() {
        return ((Boolean) this.F.getValue(this, Y[30])).booleanValue();
    }

    public boolean R() {
        return ((Boolean) this.G.getValue(this, Y[31])).booleanValue();
    }

    public boolean S() {
        return ((Boolean) this.f51652q.getValue(this, Y[15])).booleanValue();
    }

    public boolean T() {
        return ((Boolean) this.P.getValue(this, Y[40])).booleanValue();
    }

    public boolean U() {
        return ((Boolean) this.I.getValue(this, Y[33])).booleanValue();
    }

    public boolean V() {
        return ((Boolean) this.f51651p.getValue(this, Y[14])).booleanValue();
    }

    public boolean W() {
        return ((Boolean) this.f51650o.getValue(this, Y[13])).booleanValue();
    }

    public boolean X() {
        return ((Boolean) this.f51653r.getValue(this, Y[16])).booleanValue();
    }

    public boolean Y() {
        return ((Boolean) this.R.getValue(this, Y[42])).booleanValue();
    }

    public boolean Z() {
        return ((Boolean) this.Q.getValue(this, Y[41])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void a(ParameterNameRenderingPolicy parameterNameRenderingPolicy) {
        Intrinsics.j(parameterNameRenderingPolicy, "<set-?>");
        this.E.setValue(this, Y[29], parameterNameRenderingPolicy);
    }

    public boolean a0() {
        return ((Boolean) this.A.getValue(this, Y[25])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public boolean b() {
        return ((Boolean) this.f51648m.getValue(this, Y[11])).booleanValue();
    }

    public boolean b0() {
        return ((Boolean) this.f51642g.getValue(this, Y[5])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public Set c() {
        return (Set) this.L.getValue(this, Y[36]);
    }

    public boolean c0() {
        return ((Boolean) this.f51641f.getValue(this, Y[4])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public AnnotationArgumentsRenderingPolicy d() {
        return (AnnotationArgumentsRenderingPolicy) this.N.getValue(this, Y[38]);
    }

    public RenderingFormat d0() {
        return (RenderingFormat) this.D.getValue(this, Y[28]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void e(Set set) {
        Intrinsics.j(set, "<set-?>");
        this.L.setValue(this, Y[36], set);
    }

    public Function1 e0() {
        return (Function1) this.f51660y.getValue(this, Y[23]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void f(Set set) {
        Intrinsics.j(set, "<set-?>");
        this.f51640e.setValue(this, Y[3], set);
    }

    public boolean f0() {
        return ((Boolean) this.f51655t.getValue(this, Y[18])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void g(boolean z6) {
        this.f51645j.setValue(this, Y[8], Boolean.valueOf(z6));
    }

    public boolean g0() {
        return ((Boolean) this.f51646k.getValue(this, Y[9])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public boolean getDebugMode() {
        return ((Boolean) this.f51643h.getValue(this, Y[6])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public boolean h() {
        return DescriptorRendererOptions.DefaultImpls.a(this);
    }

    public DescriptorRenderer.ValueParametersHandler h0() {
        return (DescriptorRenderer.ValueParametersHandler) this.C.getValue(this, Y[27]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void i(boolean z6) {
        this.f51658w.setValue(this, Y[21], Boolean.valueOf(z6));
    }

    public boolean i0() {
        return ((Boolean) this.f51645j.getValue(this, Y[8])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public boolean j() {
        return DescriptorRendererOptions.DefaultImpls.b(this);
    }

    public boolean j0() {
        return ((Boolean) this.f51638c.getValue(this, Y[1])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void k(boolean z6) {
        this.f51641f.setValue(this, Y[4], Boolean.valueOf(z6));
    }

    public boolean k0() {
        return ((Boolean) this.f51639d.getValue(this, Y[2])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void l(boolean z6) {
        this.f51638c.setValue(this, Y[1], Boolean.valueOf(z6));
    }

    public boolean l0() {
        return ((Boolean) this.f51647l.getValue(this, Y[10])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void m(boolean z6) {
        this.f51659x.setValue(this, Y[22], Boolean.valueOf(z6));
    }

    public boolean m0() {
        return ((Boolean) this.f51659x.getValue(this, Y[22])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void n(boolean z6) {
        this.F.setValue(this, Y[30], Boolean.valueOf(z6));
    }

    public boolean n0() {
        return ((Boolean) this.f51658w.getValue(this, Y[21])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void o(RenderingFormat renderingFormat) {
        Intrinsics.j(renderingFormat, "<set-?>");
        this.D.setValue(this, Y[28], renderingFormat);
    }

    public final boolean o0() {
        return this.f51636a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void p(AnnotationArgumentsRenderingPolicy annotationArgumentsRenderingPolicy) {
        Intrinsics.j(annotationArgumentsRenderingPolicy, "<set-?>");
        this.N.setValue(this, Y[38], annotationArgumentsRenderingPolicy);
    }

    public final void p0() {
        this.f51636a = true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void q(ClassifierNamePolicy classifierNamePolicy) {
        Intrinsics.j(classifierNamePolicy, "<set-?>");
        this.f51637b.setValue(this, Y[0], classifierNamePolicy);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void r(boolean z6) {
        this.G.setValue(this, Y[31], Boolean.valueOf(z6));
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    public void setDebugMode(boolean z6) {
        this.f51643h.setValue(this, Y[6], Boolean.valueOf(z6));
    }

    public final DescriptorRendererOptionsImpl u() {
        DescriptorRendererOptionsImpl descriptorRendererOptionsImpl = new DescriptorRendererOptionsImpl();
        Iterator itA = ArrayIteratorKt.a(DescriptorRendererOptionsImpl.class.getDeclaredFields());
        while (itA.hasNext()) {
            Field field = (Field) itA.next();
            if ((field.getModifiers() & 8) == 0) {
                field.setAccessible(true);
                Object obj = field.get(this);
                ObservableProperty observableProperty = obj instanceof ObservableProperty ? (ObservableProperty) obj : null;
                if (observableProperty != null) {
                    String name = field.getName();
                    Intrinsics.i(name, "getName(...)");
                    kotlin.text.m.I(name, bc.ae, false, 2, null);
                    KClass kClassB = Reflection.b(DescriptorRendererOptionsImpl.class);
                    String name2 = field.getName();
                    StringBuilder sb = new StringBuilder();
                    sb.append("get");
                    String name3 = field.getName();
                    Intrinsics.i(name3, "getName(...)");
                    if (name3.length() > 0) {
                        char upperCase = Character.toUpperCase(name3.charAt(0));
                        String strSubstring = name3.substring(1);
                        Intrinsics.i(strSubstring, "substring(...)");
                        name3 = upperCase + strSubstring;
                    }
                    sb.append(name3);
                    field.set(descriptorRendererOptionsImpl, descriptorRendererOptionsImpl.q0(observableProperty.getValue(this, new PropertyReference1Impl(kClassB, name2, sb.toString()))));
                }
            }
        }
        return descriptorRendererOptionsImpl;
    }

    public boolean w() {
        return ((Boolean) this.f51654s.getValue(this, Y[17])).booleanValue();
    }

    public boolean x() {
        return ((Boolean) this.O.getValue(this, Y[39])).booleanValue();
    }

    public Function1 y() {
        return (Function1) this.M.getValue(this, Y[37]);
    }

    public boolean z() {
        return ((Boolean) this.W.getValue(this, Y[47])).booleanValue();
    }
}
