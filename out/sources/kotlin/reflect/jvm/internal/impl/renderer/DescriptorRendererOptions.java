package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public interface DescriptorRendererOptions {

    public static final class DefaultImpls {
        public static boolean a(DescriptorRendererOptions descriptorRendererOptions) {
            return descriptorRendererOptions.d().g();
        }

        public static boolean b(DescriptorRendererOptions descriptorRendererOptions) {
            return descriptorRendererOptions.d().k();
        }
    }

    void a(ParameterNameRenderingPolicy parameterNameRenderingPolicy);

    boolean b();

    Set c();

    AnnotationArgumentsRenderingPolicy d();

    void e(Set set);

    void f(Set set);

    void g(boolean z6);

    boolean getDebugMode();

    boolean h();

    void i(boolean z6);

    boolean j();

    void k(boolean z6);

    void l(boolean z6);

    void m(boolean z6);

    void n(boolean z6);

    void o(RenderingFormat renderingFormat);

    void p(AnnotationArgumentsRenderingPolicy annotationArgumentsRenderingPolicy);

    void q(ClassifierNamePolicy classifierNamePolicy);

    void r(boolean z6);

    void setDebugMode(boolean z6);
}
