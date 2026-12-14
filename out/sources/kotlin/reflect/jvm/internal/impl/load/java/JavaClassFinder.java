package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Arrays;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
public interface JavaClassFinder {
    Set a(FqName fqName);

    JavaClass b(Request request);

    JavaPackage c(FqName fqName, boolean z6);

    public static final class Request {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ClassId f50162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f50163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final JavaClass f50164c;

        public Request(ClassId classId, byte[] bArr, JavaClass javaClass) {
            Intrinsics.j(classId, "classId");
            this.f50162a = classId;
            this.f50163b = bArr;
            this.f50164c = javaClass;
        }

        public final ClassId a() {
            return this.f50162a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Request)) {
                return false;
            }
            Request request = (Request) obj;
            return Intrinsics.e(this.f50162a, request.f50162a) && Intrinsics.e(this.f50163b, request.f50163b) && Intrinsics.e(this.f50164c, request.f50164c);
        }

        public int hashCode() {
            int iHashCode = this.f50162a.hashCode() * 31;
            byte[] bArr = this.f50163b;
            int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
            JavaClass javaClass = this.f50164c;
            return iHashCode2 + (javaClass != null ? javaClass.hashCode() : 0);
        }

        public String toString() {
            return "Request(classId=" + this.f50162a + ", previouslyFoundClassFileContent=" + Arrays.toString(this.f50163b) + ", outerClass=" + this.f50164c + ')';
        }

        public /* synthetic */ Request(ClassId classId, byte[] bArr, JavaClass javaClass, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this(classId, (i7 & 2) != 0 ? null : bArr, (i7 & 4) != 0 ? null : javaClass);
        }
    }
}
