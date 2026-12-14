package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.BuiltInSerializerProtocol;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.BuiltInsResourceLoader;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nReflectKotlinClassFinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectKotlinClassFinder.kt\norg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClassFinder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
public final class ReflectKotlinClassFinder implements KotlinClassFinder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClassLoader f50060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BuiltInsResourceLoader f50061b;

    public ReflectKotlinClassFinder(ClassLoader classLoader) {
        Intrinsics.j(classLoader, "classLoader");
        this.f50060a = classLoader;
        this.f50061b = new BuiltInsResourceLoader();
    }

    private final KotlinClassFinder.Result d(String str) {
        ReflectKotlinClass reflectKotlinClassA;
        Class clsA = ReflectJavaClassFinderKt.a(this.f50060a, str);
        if (clsA == null || (reflectKotlinClassA = ReflectKotlinClass.f50057c.a(clsA)) == null) {
            return null;
        }
        return new KotlinClassFinder.Result.KotlinClass(reflectKotlinClassA, null, 2, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder
    public KotlinClassFinder.Result a(ClassId classId, JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics.j(classId, "classId");
        Intrinsics.j(jvmMetadataVersion, "jvmMetadataVersion");
        return d(ReflectKotlinClassFinderKt.b(classId));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder
    public KotlinClassFinder.Result b(JavaClass javaClass, JvmMetadataVersion jvmMetadataVersion) {
        String strB;
        Intrinsics.j(javaClass, "javaClass");
        Intrinsics.j(jvmMetadataVersion, "jvmMetadataVersion");
        FqName fqNameD = javaClass.d();
        if (fqNameD == null || (strB = fqNameD.b()) == null) {
            return null;
        }
        return d(strB);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.KotlinMetadataFinder
    public InputStream c(FqName packageFqName) {
        Intrinsics.j(packageFqName, "packageFqName");
        if (packageFqName.i(StandardNames.f49545z)) {
            return this.f50061b.a(BuiltInSerializerProtocol.f51991r.r(packageFqName));
        }
        return null;
    }
}
