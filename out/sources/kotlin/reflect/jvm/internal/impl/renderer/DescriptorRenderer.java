package kotlin.reflect.jvm.internal.impl.renderer;

import com.mapbox.search.result.SearchAddress;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DescriptorRenderer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f51616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DescriptorRenderer f51617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final DescriptorRenderer f51618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final DescriptorRenderer f51619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DescriptorRenderer f51620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final DescriptorRenderer f51621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final DescriptorRenderer f51622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final DescriptorRenderer f51623h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final DescriptorRenderer f51624i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final DescriptorRenderer f51625j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final DescriptorRenderer f51626k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final DescriptorRenderer f51627l;

    public static final class Companion {

        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f51628a;

            static {
                int[] iArr = new int[ClassKind.values().length];
                try {
                    iArr[ClassKind.CLASS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ClassKind.INTERFACE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ClassKind.ENUM_CLASS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ClassKind.OBJECT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ClassKind.ANNOTATION_CLASS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ClassKind.ENUM_ENTRY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f51628a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(ClassifierDescriptorWithTypeParameters classifier) {
            Intrinsics.j(classifier, "classifier");
            if (classifier instanceof TypeAliasDescriptor) {
                return "typealias";
            }
            if (!(classifier instanceof ClassDescriptor)) {
                throw new AssertionError("Unexpected classifier: " + classifier);
            }
            ClassDescriptor classDescriptor = (ClassDescriptor) classifier;
            if (classDescriptor.i0()) {
                return "companion object";
            }
            switch (WhenMappings.f51628a[classDescriptor.getKind().ordinal()]) {
                case 1:
                    return "class";
                case 2:
                    return "interface";
                case 3:
                    return "enum class";
                case 4:
                    return "object";
                case 5:
                    return "annotation class";
                case 6:
                    return "enum entry";
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public final DescriptorRenderer b(Function1 changeOptions) {
            Intrinsics.j(changeOptions, "changeOptions");
            DescriptorRendererOptionsImpl descriptorRendererOptionsImpl = new DescriptorRendererOptionsImpl();
            changeOptions.invoke(descriptorRendererOptionsImpl);
            descriptorRendererOptionsImpl.p0();
            return new DescriptorRendererImpl(descriptorRendererOptionsImpl);
        }

        private Companion() {
        }
    }

    public interface ValueParametersHandler {

        public static final class DEFAULT implements ValueParametersHandler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final DEFAULT f51629a = new DEFAULT();

            private DEFAULT() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.ValueParametersHandler
            public void a(int i7, StringBuilder builder) {
                Intrinsics.j(builder, "builder");
                builder.append("(");
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.ValueParametersHandler
            public void b(int i7, StringBuilder builder) {
                Intrinsics.j(builder, "builder");
                builder.append(")");
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.ValueParametersHandler
            public void c(ValueParameterDescriptor parameter, int i7, int i8, StringBuilder builder) {
                Intrinsics.j(parameter, "parameter");
                Intrinsics.j(builder, "builder");
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.ValueParametersHandler
            public void d(ValueParameterDescriptor parameter, int i7, int i8, StringBuilder builder) {
                Intrinsics.j(parameter, "parameter");
                Intrinsics.j(builder, "builder");
                if (i7 != i8 - 1) {
                    builder.append(SearchAddress.SEPARATOR);
                }
            }
        }

        void a(int i7, StringBuilder sb);

        void b(int i7, StringBuilder sb);

        void c(ValueParameterDescriptor valueParameterDescriptor, int i7, int i8, StringBuilder sb);

        void d(ValueParameterDescriptor valueParameterDescriptor, int i7, int i8, StringBuilder sb);
    }

    static {
        Companion companion = new Companion(null);
        f51616a = companion;
        f51617b = companion.b(a.f51666b);
        f51618c = companion.b(c.f51668b);
        f51619d = companion.b(d.f51669b);
        f51620e = companion.b(e.f51670b);
        f51621f = companion.b(f.f51671b);
        f51622g = companion.b(g.f51672b);
        f51623h = companion.b(h.f51673b);
        f51624i = companion.b(i.f51674b);
        f51625j = companion.b(j.f51675b);
        f51626k = companion.b(k.f51676b);
        f51627l = companion.b(b.f51667b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(DescriptorRendererOptions withOptions) {
        Intrinsics.j(withOptions, "$this$withOptions");
        withOptions.l(false);
        withOptions.f(x.e());
        withOptions.q(ClassifierNamePolicy.SHORT.f51614a);
        withOptions.i(true);
        withOptions.a(ParameterNameRenderingPolicy.NONE);
        withOptions.n(true);
        withOptions.r(true);
        withOptions.m(true);
        withOptions.k(true);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(DescriptorRendererOptions withOptions) {
        Intrinsics.j(withOptions, "$this$withOptions");
        withOptions.q(ClassifierNamePolicy.SHORT.f51614a);
        withOptions.a(ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(DescriptorRendererOptions withOptions) {
        Intrinsics.j(withOptions, "$this$withOptions");
        withOptions.f(x.e());
        return Unit.f48771a;
    }

    public static /* synthetic */ String Q(DescriptorRenderer descriptorRenderer, AnnotationDescriptor annotationDescriptor, AnnotationUseSiteTarget annotationUseSiteTarget, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderAnnotation");
        }
        if ((i7 & 2) != 0) {
            annotationUseSiteTarget = null;
        }
        return descriptorRenderer.P(annotationDescriptor, annotationUseSiteTarget);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(DescriptorRendererOptions withOptions) {
        Intrinsics.j(withOptions, "$this$withOptions");
        withOptions.l(false);
        withOptions.f(x.e());
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(DescriptorRendererOptions withOptions) {
        Intrinsics.j(withOptions, "$this$withOptions");
        withOptions.l(false);
        withOptions.f(x.e());
        withOptions.m(true);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(DescriptorRendererOptions withOptions) {
        Intrinsics.j(withOptions, "$this$withOptions");
        withOptions.l(false);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(DescriptorRendererOptions withOptions) {
        Intrinsics.j(withOptions, "$this$withOptions");
        withOptions.f(x.e());
        withOptions.q(ClassifierNamePolicy.SHORT.f51614a);
        withOptions.a(ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(DescriptorRendererOptions withOptions) {
        Intrinsics.j(withOptions, "$this$withOptions");
        withOptions.setDebugMode(true);
        withOptions.q(ClassifierNamePolicy.FULLY_QUALIFIED.f51613a);
        withOptions.f(DescriptorRendererModifier.ALL);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(DescriptorRendererOptions withOptions) {
        Intrinsics.j(withOptions, "$this$withOptions");
        withOptions.f(DescriptorRendererModifier.ALL_EXCEPT_ANNOTATIONS);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(DescriptorRendererOptions withOptions) {
        Intrinsics.j(withOptions, "$this$withOptions");
        withOptions.f(DescriptorRendererModifier.ALL);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(DescriptorRendererOptions withOptions) {
        Intrinsics.j(withOptions, "$this$withOptions");
        withOptions.o(RenderingFormat.HTML);
        withOptions.f(DescriptorRendererModifier.ALL);
        return Unit.f48771a;
    }

    public abstract String O(DeclarationDescriptor declarationDescriptor);

    public abstract String P(AnnotationDescriptor annotationDescriptor, AnnotationUseSiteTarget annotationUseSiteTarget);

    public abstract String R(String str, String str2, KotlinBuiltIns kotlinBuiltIns);

    public abstract String S(FqNameUnsafe fqNameUnsafe);

    public abstract String T(Name name, boolean z6);

    public abstract String U(KotlinType kotlinType);

    public abstract String V(TypeProjection typeProjection);

    public final DescriptorRenderer W(Function1 changeOptions) {
        Intrinsics.j(changeOptions, "changeOptions");
        Intrinsics.h(this, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
        DescriptorRendererOptionsImpl descriptorRendererOptionsImplU = ((DescriptorRendererImpl) this).K0().u();
        changeOptions.invoke(descriptorRendererOptionsImplU);
        descriptorRendererOptionsImplU.p0();
        return new DescriptorRendererImpl(descriptorRendererOptionsImplU);
    }
}
