package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaEnumValueAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nJavaAnnotationMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaAnnotationMapper.kt\norg/jetbrains/kotlin/load/java/components/JavaTargetAnnotationDescriptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n"})
public final class JavaTargetAnnotationDescriptor extends JavaAnnotationDescriptor {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f50298h = {Reflection.j(new PropertyReference1Impl(Reflection.b(JavaTargetAnnotationDescriptor.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final NotNullLazyValue f50299g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaTargetAnnotationDescriptor(JavaAnnotation annotation, LazyJavaResolverContext c7) {
        super(c7, annotation, StandardNames.FqNames.H);
        Intrinsics.j(annotation, "annotation");
        Intrinsics.j(c7, "c");
        this.f50299g = c7.e().e(new e(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map i(JavaTargetAnnotationDescriptor this$0) {
        ConstantValue constantValueD;
        Intrinsics.j(this$0, "this$0");
        JavaAnnotationArgument javaAnnotationArgumentE = this$0.e();
        if (javaAnnotationArgumentE instanceof JavaArrayAnnotationArgument) {
            constantValueD = JavaAnnotationTargetMapper.f50289a.d(((JavaArrayAnnotationArgument) this$0.e()).b());
        } else {
            constantValueD = javaAnnotationArgumentE instanceof JavaEnumValueAnnotationArgument ? JavaAnnotationTargetMapper.f50289a.d(kotlin.collections.e.e(this$0.e())) : null;
        }
        Map mapF = constantValueD != null ? s.f(TuplesKt.a(JavaAnnotationMapper.f50284a.d(), constantValueD)) : null;
        return mapF == null ? t.i() : mapF;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    public Map a() {
        return (Map) StorageKt.a(this.f50299g, this, f50298h[0]);
    }
}
