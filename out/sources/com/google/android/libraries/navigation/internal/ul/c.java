package com.google.android.libraries.navigation.internal.ul;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f37602a;

    public c(boolean z6) {
        this.f37602a = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.ul.d
    public final boolean c() {
        return this.f37602a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof d) && this.f37602a == ((d) obj).c();
    }

    public final int hashCode() {
        return (true != this.f37602a ? 1237 : 1231) ^ 1000003;
    }

    public final String toString() {
        return "ReportIncidentCooloffStateChangedEvent{cooloffActive=" + this.f37602a + "}";
    }
}
