package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMapper;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationAsAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassObjectAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaEnumValueAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaLiteralAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.NullValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nLazyJavaAnnotationDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaAnnotationDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaAnnotationDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n1557#2:125\n1628#2,3:126\n1611#2,9:130\n1863#2:139\n1864#2:141\n1620#2:142\n1#3:129\n1#3:140\n*S KotlinDebug\n*F\n+ 1 LazyJavaAnnotationDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaAnnotationDescriptor\n*L\n94#1:125\n94#1:126,3\n62#1:130,9\n62#1:139\n62#1:141\n62#1:142\n62#1:140\n*E\n"})
public final class LazyJavaAnnotationDescriptor implements PossiblyExternalAnnotationDescriptor {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f50384i = {Reflection.j(new PropertyReference1Impl(Reflection.b(LazyJavaAnnotationDescriptor.class), "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;")), Reflection.j(new PropertyReference1Impl(Reflection.b(LazyJavaAnnotationDescriptor.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;")), Reflection.j(new PropertyReference1Impl(Reflection.b(LazyJavaAnnotationDescriptor.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LazyJavaResolverContext f50385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JavaAnnotation f50386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final NullableLazyValue f50387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final NotNullLazyValue f50388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final JavaSourceElement f50389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final NotNullLazyValue f50390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f50391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f50392h;

    public LazyJavaAnnotationDescriptor(LazyJavaResolverContext c7, JavaAnnotation javaAnnotation, boolean z6) {
        Intrinsics.j(c7, "c");
        Intrinsics.j(javaAnnotation, "javaAnnotation");
        this.f50385a = c7;
        this.f50386b = javaAnnotation;
        this.f50387c = c7.e().g(new c(this));
        this.f50388d = c7.e().e(new d(this));
        this.f50389e = c7.a().t().a(javaAnnotation);
        this.f50390f = c7.e().e(new e(this));
        this.f50391g = javaAnnotation.c();
        this.f50392h = javaAnnotation.v() || z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map g(LazyJavaAnnotationDescriptor this$0) {
        Intrinsics.j(this$0, "this$0");
        Collection<JavaAnnotationArgument> arguments = this$0.f50386b.getArguments();
        ArrayList arrayList = new ArrayList();
        for (JavaAnnotationArgument javaAnnotationArgument : arguments) {
            Name name = javaAnnotationArgument.getName();
            if (name == null) {
                name = JvmAnnotationNames.f50206c;
            }
            ConstantValue constantValueM = this$0.m(javaAnnotationArgument);
            Pair pairA = constantValueM != null ? TuplesKt.a(name, constantValueM) : null;
            if (pairA != null) {
                arrayList.add(pairA);
            }
        }
        return kotlin.collections.t.s(arrayList);
    }

    private final ClassDescriptor h(FqName fqName) {
        return FindClassInModuleKt.d(this.f50385a.d(), ClassId.f51393d.c(fqName), this.f50385a.a().b().f().r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FqName i(LazyJavaAnnotationDescriptor this$0) {
        Intrinsics.j(this$0, "this$0");
        ClassId classIdB = this$0.f50386b.b();
        if (classIdB != null) {
            return classIdB.a();
        }
        return null;
    }

    private final ConstantValue m(JavaAnnotationArgument javaAnnotationArgument) {
        if (javaAnnotationArgument instanceof JavaLiteralAnnotationArgument) {
            return ConstantValueFactory.f(ConstantValueFactory.f51733a, ((JavaLiteralAnnotationArgument) javaAnnotationArgument).getValue(), null, 2, null);
        }
        if (javaAnnotationArgument instanceof JavaEnumValueAnnotationArgument) {
            JavaEnumValueAnnotationArgument javaEnumValueAnnotationArgument = (JavaEnumValueAnnotationArgument) javaAnnotationArgument;
            return p(javaEnumValueAnnotationArgument.d(), javaEnumValueAnnotationArgument.e());
        }
        if (!(javaAnnotationArgument instanceof JavaArrayAnnotationArgument)) {
            if (javaAnnotationArgument instanceof JavaAnnotationAsAnnotationArgument) {
                return n(((JavaAnnotationAsAnnotationArgument) javaAnnotationArgument).a());
            }
            if (javaAnnotationArgument instanceof JavaClassObjectAnnotationArgument) {
                return q(((JavaClassObjectAnnotationArgument) javaAnnotationArgument).c());
            }
            return null;
        }
        JavaArrayAnnotationArgument javaArrayAnnotationArgument = (JavaArrayAnnotationArgument) javaAnnotationArgument;
        Name name = javaArrayAnnotationArgument.getName();
        if (name == null) {
            name = JvmAnnotationNames.f50206c;
        }
        Intrinsics.g(name);
        return o(name, javaArrayAnnotationArgument.b());
    }

    private final ConstantValue n(JavaAnnotation javaAnnotation) {
        return new AnnotationValue(new LazyJavaAnnotationDescriptor(this.f50385a, javaAnnotation, false, 4, null));
    }

    private final ConstantValue o(Name name, List list) {
        KotlinType kotlinTypeL;
        if (KotlinTypeKt.a(getType())) {
            return null;
        }
        ClassDescriptor classDescriptorL = DescriptorUtilsKt.l(this);
        Intrinsics.g(classDescriptorL);
        ValueParameterDescriptor valueParameterDescriptorB = DescriptorResolverUtils.b(name, classDescriptorL);
        if (valueParameterDescriptorB == null || (kotlinTypeL = valueParameterDescriptorB.getType()) == null) {
            kotlinTypeL = this.f50385a.a().m().m().l(Variance.INVARIANT, ErrorUtils.d(ErrorTypeKind.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT, new String[0]));
            Intrinsics.i(kotlinTypeL, "getArrayType(...)");
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ConstantValue constantValueM = m((JavaAnnotationArgument) it.next());
            if (constantValueM == null) {
                constantValueM = new NullValue();
            }
            arrayList.add(constantValueM);
        }
        return ConstantValueFactory.f51733a.c(arrayList, kotlinTypeL);
    }

    private final ConstantValue p(ClassId classId, Name name) {
        if (classId == null || name == null) {
            return null;
        }
        return new EnumValue(classId, name);
    }

    private final ConstantValue q(JavaType javaType) {
        return KClassValue.f51748b.a(this.f50385a.g().p(javaType, JavaTypeAttributesKt.b(TypeUsage.COMMON, false, false, null, 7, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SimpleType r(LazyJavaAnnotationDescriptor this$0) {
        Intrinsics.j(this$0, "this$0");
        FqName fqNameD = this$0.d();
        if (fqNameD == null) {
            return ErrorUtils.d(ErrorTypeKind.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION, this$0.f50386b.toString());
        }
        ClassDescriptor classDescriptorF = JavaToKotlinClassMapper.f(JavaToKotlinClassMapper.f49663a, fqNameD, this$0.f50385a.d().m(), null, 4, null);
        if (classDescriptorF == null) {
            JavaClass javaClassE = this$0.f50386b.E();
            classDescriptorF = javaClassE != null ? this$0.f50385a.a().n().a(javaClassE) : null;
            if (classDescriptorF == null) {
                classDescriptorF = this$0.h(fqNameD);
            }
        }
        return classDescriptorF.p();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    public Map a() {
        return (Map) StorageKt.a(this.f50390f, this, f50384i[2]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor
    public boolean c() {
        return this.f50391g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    public FqName d() {
        return (FqName) StorageKt.b(this.f50387c, this, f50384i[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public JavaSourceElement getSource() {
        return this.f50389e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public SimpleType getType() {
        return (SimpleType) StorageKt.a(this.f50388d, this, f50384i[1]);
    }

    public final boolean l() {
        return this.f50392h;
    }

    public String toString() {
        return DescriptorRenderer.Q(DescriptorRenderer.f51623h, this, null, 2, null);
    }

    public /* synthetic */ LazyJavaAnnotationDescriptor(LazyJavaResolverContext lazyJavaResolverContext, JavaAnnotation javaAnnotation, boolean z6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(lazyJavaResolverContext, javaAnnotation, (i7 & 4) != 0 ? false : z6);
    }
}
