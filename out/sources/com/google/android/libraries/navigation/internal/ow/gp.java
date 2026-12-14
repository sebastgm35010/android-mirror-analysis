package com.google.android.libraries.navigation.internal.ow;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class gp implements com.google.android.libraries.navigation.internal.nu.aq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.ar f30817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f30818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.pz.h f30819c;

    public gp(com.google.android.libraries.navigation.internal.nu.ar arVar, int i7, com.google.android.libraries.navigation.internal.pz.h hVar) {
        this.f30817a = arVar;
        this.f30818b = i7;
        this.f30819c = hVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.aq
    public final int a() {
        return this.f30818b;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.aq
    public com.google.android.libraries.navigation.internal.nu.ar b() {
        return this.f30817a;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.aq
    public final boolean c() {
        com.google.android.libraries.navigation.internal.nu.ar arVar = this.f30817a;
        return !(arVar instanceof b) || ((b) arVar).v();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (obj.getClass() == getClass()) {
                gp gpVar = (gp) obj;
                if (b().equals(gpVar.b()) && this.f30818b == gpVar.f30818b && this.f30819c.equals(gpVar.f30819c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f30817a, Integer.valueOf(this.f30818b), this.f30819c});
    }
}
