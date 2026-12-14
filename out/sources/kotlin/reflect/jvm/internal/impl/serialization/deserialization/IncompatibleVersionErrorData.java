package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

/* JADX INFO: loaded from: classes7.dex */
public final class IncompatibleVersionErrorData<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f51942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f51943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f51944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f51945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f51946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ClassId f51947f;

    public IncompatibleVersionErrorData(Object obj, Object obj2, Object obj3, Object obj4, String filePath, ClassId classId) {
        Intrinsics.j(filePath, "filePath");
        Intrinsics.j(classId, "classId");
        this.f51942a = obj;
        this.f51943b = obj2;
        this.f51944c = obj3;
        this.f51945d = obj4;
        this.f51946e = filePath;
        this.f51947f = classId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IncompatibleVersionErrorData)) {
            return false;
        }
        IncompatibleVersionErrorData incompatibleVersionErrorData = (IncompatibleVersionErrorData) obj;
        return Intrinsics.e(this.f51942a, incompatibleVersionErrorData.f51942a) && Intrinsics.e(this.f51943b, incompatibleVersionErrorData.f51943b) && Intrinsics.e(this.f51944c, incompatibleVersionErrorData.f51944c) && Intrinsics.e(this.f51945d, incompatibleVersionErrorData.f51945d) && Intrinsics.e(this.f51946e, incompatibleVersionErrorData.f51946e) && Intrinsics.e(this.f51947f, incompatibleVersionErrorData.f51947f);
    }

    public int hashCode() {
        Object obj = this.f51942a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f51943b;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f51944c;
        int iHashCode3 = (iHashCode2 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        Object obj4 = this.f51945d;
        return ((((iHashCode3 + (obj4 != null ? obj4.hashCode() : 0)) * 31) + this.f51946e.hashCode()) * 31) + this.f51947f.hashCode();
    }

    public String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.f51942a + ", compilerVersion=" + this.f51943b + ", languageVersion=" + this.f51944c + ", expectedVersion=" + this.f51945d + ", filePath=" + this.f51946e + ", classId=" + this.f51947f + ')';
    }
}
