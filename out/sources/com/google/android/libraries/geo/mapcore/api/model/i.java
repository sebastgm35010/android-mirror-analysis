package com.google.android.libraries.geo.mapcore.api.model;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends j {
    public i(long j7, long j8) {
        super(j7, j8);
    }

    public static i a(String str) {
        j jVarE = j.e(str);
        if (jVarE != null) {
            return new i(jVarE.f3755b, jVarE.f3756c);
        }
        return null;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.j
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.f3756c == ((i) obj).f3756c;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.j
    public final int hashCode() {
        long j7 = this.f3756c;
        return (int) (j7 ^ (j7 >>> 32));
    }
}
