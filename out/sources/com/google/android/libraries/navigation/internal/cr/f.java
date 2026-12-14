package com.google.android.libraries.navigation.internal.cr;

import com.google.android.libraries.navigation.internal.ace.ev;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
final class f extends bg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.an f21810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ev f21811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ev f21812c;

    public f(com.google.android.libraries.navigation.internal.ya.an anVar, ev evVar, ev evVar2) {
        this.f21810a = anVar;
        this.f21811b = evVar;
        this.f21812c = evVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bg
    public final com.google.android.libraries.navigation.internal.ya.an a() {
        return this.f21810a;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bg
    public final ev b() {
        return this.f21812c;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bg
    public final ev c() {
        return this.f21811b;
    }

    public final boolean equals(Object obj) {
        ev evVar;
        ev evVar2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bg) {
            bg bgVar = (bg) obj;
            if (this.f21810a.equals(bgVar.a()) && ((evVar = this.f21811b) != null ? evVar.equals(bgVar.c()) : bgVar.c() == null) && ((evVar2 = this.f21812c) != null ? evVar2.equals(bgVar.b()) : bgVar.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f21810a.hashCode() ^ 1000003;
        ev evVar = this.f21811b;
        int iHashCode2 = ((iHashCode * 1000003) ^ (evVar == null ? 0 : evVar.hashCode())) * 1000003;
        ev evVar2 = this.f21812c;
        return iHashCode2 ^ (evVar2 != null ? evVar2.hashCode() : 0);
    }

    public final String toString() {
        ev evVar = this.f21812c;
        ev evVar2 = this.f21811b;
        return "{" + String.valueOf(this.f21810a) + SearchAddress.SEPARATOR + String.valueOf(evVar2) + SearchAddress.SEPARATOR + String.valueOf(evVar) + "}";
    }
}
