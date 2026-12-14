package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.KotlinMetadataFinder;

/* JADX INFO: loaded from: classes7.dex */
public interface KotlinClassFinder extends KotlinMetadataFinder {

    public static abstract class Result {

        public static final class ClassFileContent extends Result {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final byte[] f50710a;

            public final byte[] b() {
                return this.f50710a;
            }
        }

        public static final class KotlinClass extends Result {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final KotlinJvmBinaryClass f50711a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final byte[] f50712b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public KotlinClass(KotlinJvmBinaryClass kotlinJvmBinaryClass, byte[] bArr) {
                super(null);
                Intrinsics.j(kotlinJvmBinaryClass, "kotlinJvmBinaryClass");
                this.f50711a = kotlinJvmBinaryClass;
                this.f50712b = bArr;
            }

            public final KotlinJvmBinaryClass b() {
                return this.f50711a;
            }

            public /* synthetic */ KotlinClass(KotlinJvmBinaryClass kotlinJvmBinaryClass, byte[] bArr, int i7, DefaultConstructorMarker defaultConstructorMarker) {
                this(kotlinJvmBinaryClass, (i7 & 2) != 0 ? null : bArr);
            }
        }

        public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KotlinJvmBinaryClass a() {
            KotlinClass kotlinClass = this instanceof KotlinClass ? (KotlinClass) this : null;
            if (kotlinClass != null) {
                return kotlinClass.b();
            }
            return null;
        }

        private Result() {
        }
    }

    Result a(ClassId classId, JvmMetadataVersion jvmMetadataVersion);

    Result b(JavaClass javaClass, JvmMetadataVersion jvmMetadataVersion);
}
