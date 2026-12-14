package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Collection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;

/* JADX INFO: loaded from: classes7.dex */
public final class JavaDefaultQualifiers {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NullabilityQualifierWithMigrationStatus f50166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Collection f50167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f50168c;

    public JavaDefaultQualifiers(NullabilityQualifierWithMigrationStatus nullabilityQualifier, Collection qualifierApplicabilityTypes, boolean z6) {
        Intrinsics.j(nullabilityQualifier, "nullabilityQualifier");
        Intrinsics.j(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        this.f50166a = nullabilityQualifier;
        this.f50167b = qualifierApplicabilityTypes;
        this.f50168c = z6;
    }

    public static /* synthetic */ JavaDefaultQualifiers b(JavaDefaultQualifiers javaDefaultQualifiers, NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, Collection collection, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            nullabilityQualifierWithMigrationStatus = javaDefaultQualifiers.f50166a;
        }
        if ((i7 & 2) != 0) {
            collection = javaDefaultQualifiers.f50167b;
        }
        if ((i7 & 4) != 0) {
            z6 = javaDefaultQualifiers.f50168c;
        }
        return javaDefaultQualifiers.a(nullabilityQualifierWithMigrationStatus, collection, z6);
    }

    public final JavaDefaultQualifiers a(NullabilityQualifierWithMigrationStatus nullabilityQualifier, Collection qualifierApplicabilityTypes, boolean z6) {
        Intrinsics.j(nullabilityQualifier, "nullabilityQualifier");
        Intrinsics.j(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        return new JavaDefaultQualifiers(nullabilityQualifier, qualifierApplicabilityTypes, z6);
    }

    public final boolean c() {
        return this.f50168c;
    }

    public final NullabilityQualifierWithMigrationStatus d() {
        return this.f50166a;
    }

    public final Collection e() {
        return this.f50167b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JavaDefaultQualifiers)) {
            return false;
        }
        JavaDefaultQualifiers javaDefaultQualifiers = (JavaDefaultQualifiers) obj;
        return Intrinsics.e(this.f50166a, javaDefaultQualifiers.f50166a) && Intrinsics.e(this.f50167b, javaDefaultQualifiers.f50167b) && this.f50168c == javaDefaultQualifiers.f50168c;
    }

    public int hashCode() {
        return (((this.f50166a.hashCode() * 31) + this.f50167b.hashCode()) * 31) + Boolean.hashCode(this.f50168c);
    }

    public String toString() {
        return "JavaDefaultQualifiers(nullabilityQualifier=" + this.f50166a + ", qualifierApplicabilityTypes=" + this.f50167b + ", definitelyNotNull=" + this.f50168c + ')';
    }

    public /* synthetic */ JavaDefaultQualifiers(NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, Collection collection, boolean z6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(nullabilityQualifierWithMigrationStatus, collection, (i7 & 4) != 0 ? nullabilityQualifierWithMigrationStatus.c() == NullabilityQualifier.NOT_NULL : z6);
    }
}
