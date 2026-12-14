package com.google.android.libraries.navigation.internal.ow;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ce extends gp implements com.google.android.libraries.navigation.internal.nu.aq {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.z f30499d;

    public ce(com.google.android.libraries.navigation.internal.nu.z zVar, int i7, com.google.android.libraries.navigation.internal.pz.h hVar, com.google.android.libraries.geo.mapcore.api.model.z zVar2) {
        super(zVar, i7, hVar);
        this.f30499d = new com.google.android.libraries.geo.mapcore.api.model.z(zVar2);
    }

    @Override // com.google.android.libraries.navigation.internal.ow.gp, com.google.android.libraries.navigation.internal.nu.aq
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final com.google.android.libraries.navigation.internal.nu.z b() {
        return (com.google.android.libraries.navigation.internal.nu.z) this.f30817a;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.gp
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == ce.class) {
            ce ceVar = (ce) obj;
            if (b().equals(ceVar.b()) && this.f30818b == ceVar.f30818b && this.f30819c.equals(ceVar.f30819c) && this.f30499d.equals(ceVar.f30499d)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.gp
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(super.hashCode()), this.f30499d});
    }
}
