package com.google.android.libraries.navigation.internal.ul;

import com.google.android.libraries.geo.mapcore.api.model.z;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f37599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.un.b f37600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f37601c;

    public b(z zVar, com.google.android.libraries.navigation.internal.un.b bVar, String str) {
        this.f37599a = zVar;
        this.f37600b = bVar;
        this.f37601c = str;
    }

    @Override // com.google.android.libraries.navigation.internal.ul.a
    public final z c() {
        return this.f37599a;
    }

    @Override // com.google.android.libraries.navigation.internal.ul.a
    public final com.google.android.libraries.navigation.internal.un.b d() {
        return this.f37600b;
    }

    @Override // com.google.android.libraries.navigation.internal.ul.a
    public final String e() {
        return this.f37601c;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f37599a.equals(aVar.c()) && this.f37600b.equals(aVar.d()) && ((str = this.f37601c) != null ? str.equals(aVar.e()) : aVar.e() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((this.f37599a.hashCode() ^ 1000003) * 1000003) ^ this.f37600b.hashCode();
        String str = this.f37601c;
        return (iHashCode * 1000003) ^ (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.un.b bVar = this.f37600b;
        return "AddIncidentReportCalloutEvent{location=" + this.f37599a.toString() + ", iconUrl=" + bVar.toString() + ", title=" + this.f37601c + "}";
    }
}
