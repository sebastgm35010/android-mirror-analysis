package com.google.android.libraries.navigation.internal.ti;

import com.google.android.libraries.navigation.internal.aef.db;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final db f36604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f36605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f36606c;

    public b(db dbVar, boolean z6, boolean z7) {
        this.f36604a = dbVar;
        this.f36605b = z6;
        this.f36606c = z7;
    }

    @Override // com.google.android.libraries.navigation.internal.ti.i
    public final db a() {
        return this.f36604a;
    }

    @Override // com.google.android.libraries.navigation.internal.ti.i
    public final boolean b() {
        return this.f36605b;
    }

    @Override // com.google.android.libraries.navigation.internal.ti.i
    public final boolean c() {
        return this.f36606c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f36604a.equals(iVar.a()) && this.f36605b == iVar.b() && this.f36606c == iVar.c()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f36604a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f36605b ? 1237 : 1231)) * 1000003) ^ (true != this.f36606c ? 1237 : 1231);
    }

    public final String toString() {
        return "CameraOptions{cameraType=" + String.valueOf(this.f36604a) + ", isSatellite=" + this.f36605b + ", isWalking=" + this.f36606c + "}";
    }
}
