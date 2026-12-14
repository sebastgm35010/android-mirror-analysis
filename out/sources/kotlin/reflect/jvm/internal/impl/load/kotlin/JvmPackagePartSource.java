package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.IncompatibleVersionErrorData;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nJvmPackagePartSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmPackagePartSource.kt\norg/jetbrains/kotlin/load/kotlin/JvmPackagePartSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n1#2:68\n*E\n"})
public final class JvmPackagePartSource implements DeserializedContainerSource {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JvmClassName f50689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JvmClassName f50690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final IncompatibleVersionErrorData f50691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f50692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final DeserializedContainerAbiStability f50693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final KotlinJvmBinaryClass f50694g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f50695h;

    public JvmPackagePartSource(JvmClassName className, JvmClassName jvmClassName, ProtoBuf.Package packageProto, NameResolver nameResolver, IncompatibleVersionErrorData incompatibleVersionErrorData, boolean z6, DeserializedContainerAbiStability abiStability, KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        String string;
        Intrinsics.j(className, "className");
        Intrinsics.j(packageProto, "packageProto");
        Intrinsics.j(nameResolver, "nameResolver");
        Intrinsics.j(abiStability, "abiStability");
        this.f50689b = className;
        this.f50690c = jvmClassName;
        this.f50691d = incompatibleVersionErrorData;
        this.f50692e = z6;
        this.f50693f = abiStability;
        this.f50694g = kotlinJvmBinaryClass;
        GeneratedMessageLite.GeneratedExtension packageModuleName = JvmProtoBuf.f51284m;
        Intrinsics.i(packageModuleName, "packageModuleName");
        Integer num = (Integer) ProtoBufUtilKt.a(packageProto, packageModuleName);
        this.f50695h = (num == null || (string = nameResolver.getString(num.intValue())) == null) ? "main" : string;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource
    public String a() {
        return "Class '" + d().a().b() + '\'';
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.SourceElement
    public SourceFile b() {
        SourceFile NO_SOURCE_FILE = SourceFile.f49768a;
        Intrinsics.i(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    public final ClassId d() {
        FqName fqNameG = e().g();
        Intrinsics.i(fqNameG, "getPackageFqName(...)");
        return new ClassId(fqNameG, h());
    }

    public JvmClassName e() {
        return this.f50689b;
    }

    public JvmClassName f() {
        return this.f50690c;
    }

    public final KotlinJvmBinaryClass g() {
        return this.f50694g;
    }

    public final Name h() {
        String strF = e().f();
        Intrinsics.i(strF, "getInternalName(...)");
        Name nameM = Name.m(StringsKt__StringsKt.R0(strF, '/', null, 2, null));
        Intrinsics.i(nameM, "identifier(...)");
        return nameM;
    }

    public String toString() {
        return JvmPackagePartSource.class.getSimpleName() + ": " + e();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public JvmPackagePartSource(KotlinJvmBinaryClass kotlinClass, ProtoBuf.Package packageProto, NameResolver nameResolver, IncompatibleVersionErrorData incompatibleVersionErrorData, boolean z6, DeserializedContainerAbiStability abiStability) {
        Intrinsics.j(kotlinClass, "kotlinClass");
        Intrinsics.j(packageProto, "packageProto");
        Intrinsics.j(nameResolver, "nameResolver");
        Intrinsics.j(abiStability, "abiStability");
        JvmClassName jvmClassNameB = JvmClassName.b(kotlinClass.b());
        Intrinsics.i(jvmClassNameB, "byClassId(...)");
        String strE = kotlinClass.c().e();
        JvmClassName jvmClassNameD = null;
        if (strE != null && strE.length() > 0) {
            jvmClassNameD = JvmClassName.d(strE);
        }
        this(jvmClassNameB, jvmClassNameD, packageProto, nameResolver, incompatibleVersionErrorData, z6, abiStability, kotlinClass);
    }
}
