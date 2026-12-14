package com.google.android.libraries.navigation.internal.ro;

/* JADX INFO: loaded from: classes4.dex */
final class by {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f34379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f34380b;

    public by(String str, String str2) {
        this.f34380b = str2;
        this.f34379a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof by)) {
            return false;
        }
        by byVar = (by) obj;
        if (this.f34380b.equals(byVar.f34380b)) {
            return this.f34379a.equals(byVar.f34379a);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f34379a.hashCode() + 32;
        return iHashCode + (iHashCode * 31) + this.f34380b.hashCode();
    }
}
