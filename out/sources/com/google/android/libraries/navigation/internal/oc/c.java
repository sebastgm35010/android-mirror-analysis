package com.google.android.libraries.navigation.internal.oc;

import com.google.android.libraries.navigation.internal.acj.am;
import com.google.android.libraries.navigation.internal.ya.as;

/* JADX INFO: loaded from: classes4.dex */
final class c extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final as f29712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final am f29713b;

    public c(as asVar, am amVar) {
        this.f29712a = asVar;
        this.f29713b = amVar;
    }

    @Override // com.google.android.libraries.navigation.internal.oc.j
    public final as a() {
        return this.f29712a;
    }

    @Override // com.google.android.libraries.navigation.internal.oc.j
    public final am b() {
        return this.f29713b;
    }

    public final boolean equals(Object obj) {
        am amVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f29712a.equals(jVar.a()) && ((amVar = this.f29713b) != null ? amVar.equals(jVar.b()) : jVar.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iN;
        int iHashCode = this.f29712a.hashCode() ^ 1000003;
        am amVar = this.f29713b;
        if (amVar == null) {
            iN = 0;
        } else if (amVar.G()) {
            iN = amVar.n();
        } else {
            int iN2 = amVar.ak;
            if (iN2 == 0) {
                iN2 = amVar.n();
                amVar.ak = iN2;
            }
            iN = iN2;
        }
        return (iHashCode * 1000003) ^ iN;
    }

    public final String toString() {
        am amVar = this.f29713b;
        return "LabelRestriction{shouldRestrictPredicate=" + this.f29712a.toString() + ", restrictionProto=" + String.valueOf(amVar) + "}";
    }
}
