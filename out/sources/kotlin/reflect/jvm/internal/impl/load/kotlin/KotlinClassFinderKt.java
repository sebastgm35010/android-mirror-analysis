package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

/* JADX INFO: loaded from: classes7.dex */
public final class KotlinClassFinderKt {
    public static final KotlinJvmBinaryClass a(KotlinClassFinder kotlinClassFinder, JavaClass javaClass, JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics.j(kotlinClassFinder, "<this>");
        Intrinsics.j(javaClass, "javaClass");
        Intrinsics.j(jvmMetadataVersion, "jvmMetadataVersion");
        KotlinClassFinder.Result resultB = kotlinClassFinder.b(javaClass, jvmMetadataVersion);
        if (resultB != null) {
            return resultB.a();
        }
        return null;
    }

    public static final KotlinJvmBinaryClass b(KotlinClassFinder kotlinClassFinder, ClassId classId, JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics.j(kotlinClassFinder, "<this>");
        Intrinsics.j(classId, "classId");
        Intrinsics.j(jvmMetadataVersion, "jvmMetadataVersion");
        KotlinClassFinder.Result resultA = kotlinClassFinder.a(classId, jvmMetadataVersion);
        if (resultA != null) {
            return resultA.a();
        }
        return null;
    }
}
