package com.google.android.libraries.navigation.internal.qm;

import com.google.android.libraries.navigation.internal.ace.fy;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final fy f33771a;

    public c(fy fyVar) {
        if (fyVar == null) {
            throw new NullPointerException("Null multiZoomStyle");
        }
        this.f33771a = fyVar;
    }

    @Override // com.google.android.libraries.navigation.internal.qm.f
    public final fy a() {
        return this.f33771a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            return this.f33771a.equals(((f) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        int iN;
        fy fyVar = this.f33771a;
        if (fyVar.G()) {
            iN = fyVar.n();
        } else {
            int iN2 = fyVar.ak;
            if (iN2 == 0) {
                iN2 = fyVar.n();
                fyVar.ak = iN2;
            }
            iN = iN2;
        }
        return iN ^ 1000003;
    }

    public final String toString() {
        return "MultiZoom{multiZoomStyle=" + this.f33771a.toString() + "}";
    }
}
