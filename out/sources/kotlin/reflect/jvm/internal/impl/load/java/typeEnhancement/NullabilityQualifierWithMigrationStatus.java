package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class NullabilityQualifierWithMigrationStatus {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NullabilityQualifier f50558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f50559b;

    public NullabilityQualifierWithMigrationStatus(NullabilityQualifier qualifier, boolean z6) {
        Intrinsics.j(qualifier, "qualifier");
        this.f50558a = qualifier;
        this.f50559b = z6;
    }

    public static /* synthetic */ NullabilityQualifierWithMigrationStatus b(NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, NullabilityQualifier nullabilityQualifier, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            nullabilityQualifier = nullabilityQualifierWithMigrationStatus.f50558a;
        }
        if ((i7 & 2) != 0) {
            z6 = nullabilityQualifierWithMigrationStatus.f50559b;
        }
        return nullabilityQualifierWithMigrationStatus.a(nullabilityQualifier, z6);
    }

    public final NullabilityQualifierWithMigrationStatus a(NullabilityQualifier qualifier, boolean z6) {
        Intrinsics.j(qualifier, "qualifier");
        return new NullabilityQualifierWithMigrationStatus(qualifier, z6);
    }

    public final NullabilityQualifier c() {
        return this.f50558a;
    }

    public final boolean d() {
        return this.f50559b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NullabilityQualifierWithMigrationStatus)) {
            return false;
        }
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus = (NullabilityQualifierWithMigrationStatus) obj;
        return this.f50558a == nullabilityQualifierWithMigrationStatus.f50558a && this.f50559b == nullabilityQualifierWithMigrationStatus.f50559b;
    }

    public int hashCode() {
        return (this.f50558a.hashCode() * 31) + Boolean.hashCode(this.f50559b);
    }

    public String toString() {
        return "NullabilityQualifierWithMigrationStatus(qualifier=" + this.f50558a + ", isForWarningOnly=" + this.f50559b + ')';
    }

    public /* synthetic */ NullabilityQualifierWithMigrationStatus(NullabilityQualifier nullabilityQualifier, boolean z6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(nullabilityQualifier, (i7 & 2) != 0 ? false : z6);
    }
}
