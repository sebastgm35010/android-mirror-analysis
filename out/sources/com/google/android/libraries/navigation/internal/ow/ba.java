package com.google.android.libraries.navigation.internal.ow;

import com.google.android.libraries.navigation.internal.ace.Cdo;

/* JADX INFO: loaded from: classes4.dex */
final class ba extends dr implements com.google.android.libraries.navigation.internal.nu.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final he f30389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f30390b;

    public ba(he heVar, gt gtVar, com.google.android.libraries.navigation.internal.ace.fy fyVar, int i7) {
        super(gtVar, com.google.android.libraries.navigation.internal.ps.bp.j(fyVar, new com.google.android.libraries.navigation.internal.ps.bo(false)), i7);
        this.f30390b = false;
        this.f30389a = heVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dr, com.google.android.libraries.navigation.internal.nu.an
    public final int a() {
        synchronized (this) {
            try {
                if (this.f30390b) {
                    return -1;
                }
                return this.f30632e;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dr, com.google.android.libraries.navigation.internal.nu.an
    public final Cdo b() {
        Cdo cdo = (Cdo) com.google.android.libraries.navigation.internal.ace.dp.f11800a.q();
        int iA = a();
        if (!cdo.f15117b.G()) {
            cdo.x();
        }
        com.google.android.libraries.navigation.internal.ace.dp dpVar = (com.google.android.libraries.navigation.internal.ace.dp) cdo.f15117b;
        dpVar.f11802b |= 2;
        dpVar.f11804d = iA;
        return cdo;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dr, com.google.android.libraries.navigation.internal.nu.an
    public final com.google.android.libraries.navigation.internal.ace.dq c() {
        com.google.android.libraries.navigation.internal.ace.dq dqVar = (com.google.android.libraries.navigation.internal.ace.dq) com.google.android.libraries.navigation.internal.ace.dt.f11815a.q();
        int iA = a();
        if (!dqVar.f15117b.G()) {
            dqVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.dt dtVar = (com.google.android.libraries.navigation.internal.ace.dt) dqVar.f15117b;
        dtVar.f11817b |= 1;
        dtVar.f11819d = iA;
        return dqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dr, com.google.android.libraries.navigation.internal.nu.an
    public final com.google.android.libraries.navigation.internal.ace.dw d() {
        com.google.android.libraries.navigation.internal.ace.dw dwVar = (com.google.android.libraries.navigation.internal.ace.dw) com.google.android.libraries.navigation.internal.ace.ed.f11866a.q();
        int iA = a();
        if (!dwVar.f15117b.G()) {
            dwVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.ed edVar = (com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b;
        edVar.f11868b |= 8192;
        edVar.f11878l = iA;
        return dwVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dr
    public final com.google.android.libraries.navigation.internal.ps.bn g() {
        synchronized (this) {
            try {
                if (!this.f30390b) {
                    return super.g();
                }
                return com.google.android.libraries.navigation.internal.ps.bn.f32553a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dr
    public final void h() {
        synchronized (this) {
            this.f30390b = true;
        }
    }
}
