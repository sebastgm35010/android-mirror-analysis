package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
final class er implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.joda.time.b f31786a = new org.joda.time.b(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.z f31787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.j f31788c;

    public er(com.google.android.libraries.geo.mapcore.api.model.j jVar, com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        this.f31788c = jVar;
        this.f31787b = zVar;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f31786a.compareTo(((er) obj).f31786a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof er)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return this.f31788c.equals(((er) obj).f31788c);
    }

    public final int hashCode() {
        return this.f31788c.hashCode();
    }
}
