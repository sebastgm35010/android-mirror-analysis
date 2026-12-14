package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class JvmMemberSignature {

    public static final class Field extends JvmMemberSignature {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f51365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f51366b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Field(String name, String desc) {
            super(null);
            Intrinsics.j(name, "name");
            Intrinsics.j(desc, "desc");
            this.f51365a = name;
            this.f51366b = desc;
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature
        public String a() {
            return e() + ':' + d();
        }

        public final String b() {
            return this.f51365a;
        }

        public final String c() {
            return this.f51366b;
        }

        public String d() {
            return this.f51366b;
        }

        public String e() {
            return this.f51365a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Field)) {
                return false;
            }
            Field field = (Field) obj;
            return Intrinsics.e(this.f51365a, field.f51365a) && Intrinsics.e(this.f51366b, field.f51366b);
        }

        public int hashCode() {
            return (this.f51365a.hashCode() * 31) + this.f51366b.hashCode();
        }
    }

    public static final class Method extends JvmMemberSignature {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f51367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f51368b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Method(String name, String desc) {
            super(null);
            Intrinsics.j(name, "name");
            Intrinsics.j(desc, "desc");
            this.f51367a = name;
            this.f51368b = desc;
        }

        public static /* synthetic */ Method c(Method method, String str, String str2, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = method.f51367a;
            }
            if ((i7 & 2) != 0) {
                str2 = method.f51368b;
            }
            return method.b(str, str2);
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature
        public String a() {
            return e() + d();
        }

        public final Method b(String name, String desc) {
            Intrinsics.j(name, "name");
            Intrinsics.j(desc, "desc");
            return new Method(name, desc);
        }

        public String d() {
            return this.f51368b;
        }

        public String e() {
            return this.f51367a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Method)) {
                return false;
            }
            Method method = (Method) obj;
            return Intrinsics.e(this.f51367a, method.f51367a) && Intrinsics.e(this.f51368b, method.f51368b);
        }

        public int hashCode() {
            return (this.f51367a.hashCode() * 31) + this.f51368b.hashCode();
        }
    }

    public /* synthetic */ JvmMemberSignature(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String a();

    public final String toString() {
        return a();
    }

    private JvmMemberSignature() {
    }
}
