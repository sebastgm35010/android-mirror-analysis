package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Collection;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nJavaAnnotationMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaAnnotationMapper.kt\norg/jetbrains/kotlin/load/java/components/JavaAnnotationDescriptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n"})
public class JavaAnnotationDescriptor implements PossiblyExternalAnnotationDescriptor {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f50278f = {Reflection.j(new PropertyReference1Impl(Reflection.b(JavaAnnotationDescriptor.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;"))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FqName f50279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SourceElement f50280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final NotNullLazyValue f50281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final JavaAnnotationArgument f50282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f50283e;

    public JavaAnnotationDescriptor(LazyJavaResolverContext c7, JavaAnnotation javaAnnotation, FqName fqName) {
        SourceElement NO_SOURCE;
        Collection arguments;
        Intrinsics.j(c7, "c");
        Intrinsics.j(fqName, "fqName");
        this.f50279a = fqName;
        if (javaAnnotation == null || (NO_SOURCE = c7.a().t().a(javaAnnotation)) == null) {
            NO_SOURCE = SourceElement.f49767a;
            Intrinsics.i(NO_SOURCE, "NO_SOURCE");
        }
        this.f50280b = NO_SOURCE;
        this.f50281c = c7.e().e(new a(c7, this));
        this.f50282d = (javaAnnotation == null || (arguments = javaAnnotation.getArguments()) == null) ? null : (JavaAnnotationArgument) CollectionsKt___CollectionsKt.h0(arguments);
        boolean z6 = false;
        if (javaAnnotation != null && javaAnnotation.c()) {
            z6 = true;
        }
        this.f50283e = z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SimpleType g(LazyJavaResolverContext c7, JavaAnnotationDescriptor this$0) {
        Intrinsics.j(c7, "$c");
        Intrinsics.j(this$0, "this$0");
        return c7.d().m().o(this$0.d()).p();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    public Map a() {
        return t.i();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor
    public boolean c() {
        return this.f50283e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    public FqName d() {
        return this.f50279a;
    }

    protected final JavaAnnotationArgument e() {
        return this.f50282d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public SimpleType getType() {
        Object objA = StorageKt.a(this.f50281c, this, f50278f[0]);
        Intrinsics.i(objA, "getValue(...)");
        return (SimpleType) objA;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    public SourceElement getSource() {
        return this.f50280b;
    }
}
