package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinderKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryPackageSourceElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.PackagePartProvider;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.utils.DeserializationHelpersKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nLazyJavaPackageFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaPackageFragment.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaPackageFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1611#2,9:98\n1863#2:107\n1864#2:110\n1620#2:111\n1557#2:112\n1628#2,3:113\n1#3:108\n1#3:109\n*S KotlinDebug\n*F\n+ 1 LazyJavaPackageFragment.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaPackageFragment\n*L\n47#1:98,9\n47#1:107\n47#1:110\n47#1:111\n56#1:112\n56#1:113,3\n47#1:109\n*E\n"})
public final class LazyJavaPackageFragment extends PackageFragmentDescriptorImpl {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f50417s0 = {Reflection.j(new PropertyReference1Impl(Reflection.b(LazyJavaPackageFragment.class), "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;")), Reflection.j(new PropertyReference1Impl(Reflection.b(LazyJavaPackageFragment.class), "partToFacade", "getPartToFacade()Ljava/util/HashMap;"))};

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final JavaPackage f50418k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final LazyJavaResolverContext f50419l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final JvmMetadataVersion f50420m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final NotNullLazyValue f50421n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final JvmPackageScope f50422o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final NotNullLazyValue f50423p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final Annotations f50424q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final NotNullLazyValue f50425r0;

    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50426a;

        static {
            int[] iArr = new int[KotlinClassHeader.Kind.values().length];
            try {
                iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS_PART.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KotlinClassHeader.Kind.FILE_FACADE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f50426a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaPackageFragment(LazyJavaResolverContext outerContext, JavaPackage jPackage) {
        super(outerContext.d(), jPackage.d());
        Intrinsics.j(outerContext, "outerContext");
        Intrinsics.j(jPackage, "jPackage");
        this.f50418k0 = jPackage;
        LazyJavaResolverContext lazyJavaResolverContextF = ContextKt.f(outerContext, this, null, 0, 6, null);
        this.f50419l0 = lazyJavaResolverContextF;
        this.f50420m0 = DeserializationHelpersKt.a(outerContext.a().b().f().g());
        this.f50421n0 = lazyJavaResolverContextF.e().e(new t(this));
        this.f50422o0 = new JvmPackageScope(lazyJavaResolverContextF, jPackage, this);
        this.f50423p0 = lazyJavaResolverContextF.e().a(new u(this), kotlin.collections.f.k());
        this.f50424q0 = lazyJavaResolverContextF.a().i().b() ? Annotations.f49796c0.b() : LazyJavaAnnotationsKt.a(lazyJavaResolverContextF, jPackage);
        this.f50425r0 = lazyJavaResolverContextF.e().e(new v(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map H0(LazyJavaPackageFragment this$0) {
        Intrinsics.j(this$0, "this$0");
        PackagePartProvider packagePartProviderO = this$0.f50419l0.a().o();
        String strB = this$0.d().b();
        Intrinsics.i(strB, "asString(...)");
        List<String> listA = packagePartProviderO.a(strB);
        ArrayList arrayList = new ArrayList();
        for (String str : listA) {
            ClassId.Companion companion = ClassId.f51393d;
            FqName fqNameE = JvmClassName.d(str).e();
            Intrinsics.i(fqNameE, "getFqNameForTopLevelClassMaybeWithDollars(...)");
            KotlinJvmBinaryClass kotlinJvmBinaryClassB = KotlinClassFinderKt.b(this$0.f50419l0.a().j(), companion.c(fqNameE), this$0.f50420m0);
            Pair pairA = kotlinJvmBinaryClassB != null ? TuplesKt.a(str, kotlinJvmBinaryClassB) : null;
            if (pairA != null) {
                arrayList.add(pairA);
            }
        }
        return kotlin.collections.t.s(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashMap M0(LazyJavaPackageFragment this$0) {
        Intrinsics.j(this$0, "this$0");
        HashMap map = new HashMap();
        for (Map.Entry entry : this$0.J0().entrySet()) {
            String str = (String) entry.getKey();
            KotlinJvmBinaryClass kotlinJvmBinaryClass = (KotlinJvmBinaryClass) entry.getValue();
            JvmClassName jvmClassNameD = JvmClassName.d(str);
            Intrinsics.i(jvmClassNameD, "byInternalName(...)");
            KotlinClassHeader kotlinClassHeaderC = kotlinJvmBinaryClass.c();
            int i7 = WhenMappings.f50426a[kotlinClassHeaderC.c().ordinal()];
            if (i7 == 1) {
                String strE = kotlinClassHeaderC.e();
                if (strE != null) {
                    map.put(jvmClassNameD, JvmClassName.d(strE));
                }
            } else if (i7 == 2) {
                map.put(jvmClassNameD, jvmClassNameD);
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List N0(LazyJavaPackageFragment this$0) {
        Intrinsics.j(this$0, "this$0");
        Collection collectionN = this$0.f50418k0.n();
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(collectionN, 10));
        Iterator it = collectionN.iterator();
        while (it.hasNext()) {
            arrayList.add(((JavaPackage) it.next()).d());
        }
        return arrayList;
    }

    public final ClassDescriptor I0(JavaClass jClass) {
        Intrinsics.j(jClass, "jClass");
        return this.f50422o0.i().k0(jClass);
    }

    public final Map J0() {
        return (Map) StorageKt.a(this.f50421n0, this, f50417s0[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public JvmPackageScope o() {
        return this.f50422o0;
    }

    public final List L0() {
        return (List) this.f50423p0.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotatedImpl, kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    public Annotations getAnnotations() {
        return this.f50424q0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        return new KotlinJvmBinaryPackageSourceElement(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl
    public String toString() {
        return "Lazy Java package fragment: " + d() + " of module " + this.f50419l0.a().m();
    }
}
