package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.f;
import kotlin.collections.w;
import kotlin.collections.x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassData;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.IncompatibleVersionErrorData;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPackageMemberScope;
import kotlin.reflect.jvm.internal.impl.utils.DeserializationHelpersKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nDeserializedDescriptorResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedDescriptorResolver.kt\norg/jetbrains/kotlin/load/kotlin/DeserializedDescriptorResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n125#1,14:154\n125#1,14:168\n1#2:182\n*S KotlinDebug\n*F\n+ 1 DeserializedDescriptorResolver.kt\norg/jetbrains/kotlin/load/kotlin/DeserializedDescriptorResolver\n*L\n56#1:154,14\n68#1:168,14\n*E\n"})
public final class DeserializedDescriptorResolver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f50676b = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f50677c = w.d(KotlinClassHeader.Kind.CLASS);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f50678d = x.h(KotlinClassHeader.Kind.FILE_FACADE, KotlinClassHeader.Kind.MULTIFILE_CLASS_PART);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final JvmMetadataVersion f50679e = new JvmMetadataVersion(1, 1, 2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final JvmMetadataVersion f50680f = new JvmMetadataVersion(1, 1, 11);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final JvmMetadataVersion f50681g = new JvmMetadataVersion(1, 1, 13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DeserializationComponents f50682a;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JvmMetadataVersion a() {
            return DeserializedDescriptorResolver.f50681g;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection d() {
        return f.k();
    }

    private final DeserializedContainerAbiStability e(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        if (f().g().b()) {
            return DeserializedContainerAbiStability.STABLE;
        }
        return kotlinJvmBinaryClass.c().j() ? DeserializedContainerAbiStability.UNSTABLE : DeserializedContainerAbiStability.STABLE;
    }

    private final IncompatibleVersionErrorData g(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        if (i() || kotlinJvmBinaryClass.c().d().h(h())) {
            return null;
        }
        return new IncompatibleVersionErrorData(kotlinJvmBinaryClass.c().d(), JvmMetadataVersion.f51370i, h(), h().k(kotlinJvmBinaryClass.c().d().j()), kotlinJvmBinaryClass.getLocation(), kotlinJvmBinaryClass.b());
    }

    private final JvmMetadataVersion h() {
        return DeserializationHelpersKt.a(f().g());
    }

    private final boolean i() {
        return f().g().g();
    }

    private final boolean j(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        return !f().g().e() && kotlinJvmBinaryClass.c().i() && Intrinsics.e(kotlinJvmBinaryClass.c().d(), f50680f);
    }

    private final boolean k(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        return (f().g().c() && (kotlinJvmBinaryClass.c().i() || Intrinsics.e(kotlinJvmBinaryClass.c().d(), f50679e))) || j(kotlinJvmBinaryClass);
    }

    private final String[] m(KotlinJvmBinaryClass kotlinJvmBinaryClass, Set set) {
        KotlinClassHeader kotlinClassHeaderC = kotlinJvmBinaryClass.c();
        String[] strArrA = kotlinClassHeaderC.a();
        if (strArrA == null) {
            strArrA = kotlinClassHeaderC.b();
        }
        if (strArrA == null || !set.contains(kotlinClassHeaderC.c())) {
            return null;
        }
        return strArrA;
    }

    public final MemberScope c(PackageFragmentDescriptor descriptor, KotlinJvmBinaryClass kotlinClass) {
        String[] strArrG;
        Pair pairM;
        Intrinsics.j(descriptor, "descriptor");
        Intrinsics.j(kotlinClass, "kotlinClass");
        String[] strArrM = m(kotlinClass, f50678d);
        if (strArrM == null || (strArrG = kotlinClass.c().g()) == null) {
            return null;
        }
        try {
            try {
                pairM = JvmProtoBufUtil.m(strArrM, strArrG);
            } catch (InvalidProtocolBufferException e7) {
                throw new IllegalStateException("Could not read data from " + kotlinClass.getLocation(), e7);
            }
        } catch (Throwable th) {
            if (i() || kotlinClass.c().d().h(h())) {
                throw th;
            }
            pairM = null;
        }
        if (pairM == null) {
            return null;
        }
        JvmNameResolver jvmNameResolver = (JvmNameResolver) pairM.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
        ProtoBuf.Package r6 = (ProtoBuf.Package) pairM.getSecond();
        JvmPackagePartSource jvmPackagePartSource = new JvmPackagePartSource(kotlinClass, r6, jvmNameResolver, g(kotlinClass), k(kotlinClass), e(kotlinClass));
        return new DeserializedPackageMemberScope(descriptor, r6, jvmNameResolver, kotlinClass.c().d(), jvmPackagePartSource, f(), "scope for " + jvmPackagePartSource + " in " + descriptor, d.f50747b);
    }

    public final DeserializationComponents f() {
        DeserializationComponents deserializationComponents = this.f50682a;
        if (deserializationComponents != null) {
            return deserializationComponents;
        }
        Intrinsics.B("components");
        return null;
    }

    public final ClassData l(KotlinJvmBinaryClass kotlinClass) {
        String[] strArrG;
        Pair pairI;
        Intrinsics.j(kotlinClass, "kotlinClass");
        String[] strArrM = m(kotlinClass, f50677c);
        if (strArrM == null || (strArrG = kotlinClass.c().g()) == null) {
            return null;
        }
        try {
            try {
                pairI = JvmProtoBufUtil.i(strArrM, strArrG);
            } catch (InvalidProtocolBufferException e7) {
                throw new IllegalStateException("Could not read data from " + kotlinClass.getLocation(), e7);
            }
        } catch (Throwable th) {
            if (i() || kotlinClass.c().d().h(h())) {
                throw th;
            }
            pairI = null;
        }
        if (pairI == null) {
            return null;
        }
        return new ClassData((JvmNameResolver) pairI.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String(), (ProtoBuf.Class) pairI.getSecond(), kotlinClass.c().d(), new KotlinJvmBinarySourceElement(kotlinClass, g(kotlinClass), k(kotlinClass), e(kotlinClass)));
    }

    public final ClassDescriptor n(KotlinJvmBinaryClass kotlinClass) {
        Intrinsics.j(kotlinClass, "kotlinClass");
        ClassData classDataL = l(kotlinClass);
        if (classDataL == null) {
            return null;
        }
        return f().f().e(kotlinClass.b(), classDataL);
    }

    public final void o(DeserializationComponentsForJava components) {
        Intrinsics.j(components, "components");
        p(components.a());
    }

    public final void p(DeserializationComponents deserializationComponents) {
        Intrinsics.j(deserializationComponents, "<set-?>");
        this.f50682a = deserializationComponents;
    }
}
