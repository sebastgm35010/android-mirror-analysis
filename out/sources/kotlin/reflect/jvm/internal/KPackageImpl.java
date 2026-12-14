package kotlin.reflect.jvm.internal;

import com.umeng.analytics.pro.bc;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001bB\u0013\u0012\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u0018¢\u0006\u0004\b-\u0010.J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0007J\u0019\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001e\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\"\u001a\f\u0012\b\u0012\u00060\u001fR\u00020\u00000\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010$\u001a\u0006\u0012\u0002\b\u00030\u00188TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u001cR\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020%0\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lkotlin/reflect/jvm/internal/KPackageImpl;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "name", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "G", "(Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection;", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "C", "", "index", "D", "(I)Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Class;", "h0", "Ljava/lang/Class;", bc.aB, "()Ljava/lang/Class;", "jClass", "Lkotlin/Lazy;", "Lkotlin/reflect/jvm/internal/KPackageImpl$a;", "i0", "Lkotlin/Lazy;", "data", "F", "methodOwner", "Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;", "B", "()Ljava/util/Collection;", "constructorDescriptors", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "getScope", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "scope", "<init>", "(Ljava/lang/Class;)V", "kotlin-reflection"}, k = 1, mv = {2, 0, 0})
@SourceDebugExtension({"SMAP\nKPackageImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KPackageImpl.kt\nkotlin/reflect/jvm/internal/KPackageImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n1#2:118\n*E\n"})
public final class KPackageImpl extends KDeclarationContainerImpl {

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    private final Class jClass;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    private final Lazy data;

    /* JADX INFO: Access modifiers changed from: private */
    final class a extends KDeclarationContainerImpl.Data {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final /* synthetic */ KProperty[] f49334j = {Reflection.j(new PropertyReference1Impl(Reflection.b(a.class), "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;")), Reflection.j(new PropertyReference1Impl(Reflection.b(a.class), "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;")), Reflection.j(new PropertyReference1Impl(Reflection.b(a.class), "members", "getMembers()Ljava/util/Collection;"))};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ReflectProperties.LazySoftVal f49335d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ReflectProperties.LazySoftVal f49336e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Lazy f49337f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Lazy f49338g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final ReflectProperties.LazySoftVal f49339h;

        public a() {
            super();
            this.f49335d = ReflectProperties.c(new z0(KPackageImpl.this));
            this.f49336e = ReflectProperties.c(new a1(this));
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
            this.f49337f = LazyKt__LazyJVMKt.a(lazyThreadSafetyMode, new b1(this, KPackageImpl.this));
            this.f49338g = LazyKt__LazyJVMKt.a(lazyThreadSafetyMode, new c1(this));
            this.f49339h = ReflectProperties.c(new d1(KPackageImpl.this, this));
        }

        private final ReflectKotlinClass i() {
            return (ReflectKotlinClass) this.f49335d.b(this, f49334j[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ReflectKotlinClass m(KPackageImpl this$0) {
            Intrinsics.j(this$0, "this$0");
            return ReflectKotlinClass.f50057c.a(this$0.getJClass());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection n(KPackageImpl this$0, a this$1) {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(this$1, "this$1");
            return this$0.E(this$1.l(), KDeclarationContainerImpl.MemberBelonginess.DECLARED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Triple o(a this$0) {
            KotlinClassHeader kotlinClassHeaderC;
            Intrinsics.j(this$0, "this$0");
            ReflectKotlinClass reflectKotlinClassI = this$0.i();
            if (reflectKotlinClassI == null || (kotlinClassHeaderC = reflectKotlinClassI.c()) == null) {
                return null;
            }
            String[] strArrA = kotlinClassHeaderC.a();
            String[] strArrG = kotlinClassHeaderC.g();
            if (strArrA == null || strArrG == null) {
                return null;
            }
            Pair pairM = JvmProtoBufUtil.m(strArrA, strArrG);
            return new Triple((JvmNameResolver) pairM.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String(), (ProtoBuf.Package) pairM.getSecond(), kotlinClassHeaderC.d());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Class p(a this$0, KPackageImpl this$1) {
            KotlinClassHeader kotlinClassHeaderC;
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(this$1, "this$1");
            ReflectKotlinClass reflectKotlinClassI = this$0.i();
            String strE = (reflectKotlinClassI == null || (kotlinClassHeaderC = reflectKotlinClassI.c()) == null) ? null : kotlinClassHeaderC.e();
            if (strE == null || strE.length() <= 0) {
                return null;
            }
            return this$1.getJClass().getClassLoader().loadClass(kotlin.text.m.D(strE, '/', '.', false, 4, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MemberScope q(a this$0) {
            Intrinsics.j(this$0, "this$0");
            ReflectKotlinClass reflectKotlinClassI = this$0.i();
            return reflectKotlinClassI != null ? this$0.b().c().a(reflectKotlinClassI) : MemberScope.Empty.f51825b;
        }

        public final Triple j() {
            return (Triple) this.f49338g.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
        }

        public final Class k() {
            return (Class) this.f49337f.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
        }

        public final MemberScope l() {
            Object objB = this.f49336e.b(this, f49334j[1]);
            Intrinsics.i(objB, "getValue(...)");
            return (MemberScope) objB;
        }
    }

    /* synthetic */ class b extends FunctionReference implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f49341b = new b();

        b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PropertyDescriptor invoke(MemberDeserializer p6, ProtoBuf.Property p7) {
            Intrinsics.j(p6, "p0");
            Intrinsics.j(p7, "p1");
            return p6.u(p7);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "loadProperty";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.b(MemberDeserializer.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;";
        }
    }

    public KPackageImpl(Class jClass) {
        Intrinsics.j(jClass, "jClass");
        this.jClass = jClass;
        this.data = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.PUBLICATION, new y0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a N(KPackageImpl this$0) {
        Intrinsics.j(this$0, "this$0");
        return this$0.new a();
    }

    private final MemberScope O() {
        return ((a) this.data.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String()).l();
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public Collection B() {
        return kotlin.collections.f.k();
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public Collection C(Name name) {
        Intrinsics.j(name, "name");
        return O().b(name, NoLookupLocation.FROM_REFLECTION);
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public PropertyDescriptor D(int index) {
        Triple tripleJ = ((a) this.data.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String()).j();
        if (tripleJ == null) {
            return null;
        }
        JvmNameResolver jvmNameResolver = (JvmNameResolver) tripleJ.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
        ProtoBuf.Package r6 = (ProtoBuf.Package) tripleJ.getSecond();
        JvmMetadataVersion jvmMetadataVersion = (JvmMetadataVersion) tripleJ.getThird();
        GeneratedMessageLite.GeneratedExtension packageLocalVariable = JvmProtoBuf.f51285n;
        Intrinsics.i(packageLocalVariable, "packageLocalVariable");
        ProtoBuf.Property property = (ProtoBuf.Property) ProtoBufUtilKt.b(r6, packageLocalVariable, index);
        if (property == null) {
            return null;
        }
        Class jClass = getJClass();
        ProtoBuf.TypeTable typeTableT = r6.T();
        Intrinsics.i(typeTableT, "getTypeTable(...)");
        return (PropertyDescriptor) UtilKt.h(jClass, property, jvmNameResolver, new TypeTable(typeTableT), jvmMetadataVersion, b.f49341b);
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    protected Class F() {
        Class clsK = ((a) this.data.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String()).k();
        return clsK == null ? getJClass() : clsK;
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public Collection G(Name name) {
        Intrinsics.j(name, "name");
        return O().c(name, NoLookupLocation.FROM_REFLECTION);
    }

    @Override // kotlin.jvm.internal.ClassBasedDeclarationContainer
    /* JADX INFO: renamed from: a, reason: from getter */
    public Class getJClass() {
        return this.jClass;
    }

    public boolean equals(Object other) {
        return (other instanceof KPackageImpl) && Intrinsics.e(getJClass(), ((KPackageImpl) other).getJClass());
    }

    public int hashCode() {
        return getJClass().hashCode();
    }

    public String toString() {
        return "file class " + ReflectClassUtilKt.e(getJClass()).a();
    }
}
