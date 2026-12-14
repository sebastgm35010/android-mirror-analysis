package com.google.android.libraries.navigation.internal.bs;

import com.google.android.libraries.navigation.internal.aco.ft;

/* JADX INFO: loaded from: classes4.dex */
public final class v {
    public static u a(cb cbVar) {
        com.google.android.libraries.navigation.internal.acv.al alVarB = com.google.android.libraries.navigation.internal.acv.al.b(cbVar.f().f14138c);
        if (alVarB == null) {
            alVarB = com.google.android.libraries.navigation.internal.acv.al.DRIVE;
        }
        if (alVarB != com.google.android.libraries.navigation.internal.acv.al.BIKESHARING) {
            return u.NONE;
        }
        com.google.android.libraries.navigation.internal.aco.p pVar = cbVar.f().f14146k;
        if (pVar == null) {
            pVar = com.google.android.libraries.navigation.internal.aco.p.f14517a;
        }
        com.google.android.libraries.navigation.internal.aco.bs bsVar = pVar.f14520c;
        if (bsVar == null) {
            bsVar = com.google.android.libraries.navigation.internal.aco.bs.f13489a;
        }
        if (c(bsVar)) {
            return u.DOCKLESS_BIKESHARING;
        }
        com.google.android.libraries.navigation.internal.aco.p pVar2 = cbVar.f().f14146k;
        if (pVar2 == null) {
            pVar2 = com.google.android.libraries.navigation.internal.aco.p.f14517a;
        }
        com.google.android.libraries.navigation.internal.aco.bq bqVar = pVar2.f14521d;
        if (bqVar == null) {
            bqVar = com.google.android.libraries.navigation.internal.aco.bq.f13482a;
        }
        if (b(bqVar)) {
            return u.DOCKED_BIKESHARING;
        }
        for (as asVar : cbVar.f21097b) {
            for (bp bpVar : asVar.g()) {
                if (c(bpVar.d())) {
                    return u.DOCKLESS_BIKESHARING;
                }
                if (b(bpVar.c())) {
                    return u.DOCKED_BIKESHARING;
                }
            }
        }
        return u.NONE;
    }

    public static boolean b(com.google.android.libraries.navigation.internal.aco.bq bqVar) {
        if ((bqVar.f13484b & 1) == 0) {
            return false;
        }
        ft ftVar = bqVar.f13485c;
        if (ftVar == null) {
            ftVar = ft.f13896a;
        }
        if (!bj.a(ftVar)) {
            return false;
        }
        com.google.android.libraries.navigation.internal.aco.bo boVar = bqVar.f13486d;
        if (boVar == null) {
            boVar = com.google.android.libraries.navigation.internal.aco.bo.f13476a;
        }
        if (!d(boVar)) {
            return false;
        }
        com.google.android.libraries.navigation.internal.aco.bo boVar2 = bqVar.f13487e;
        if (boVar2 == null) {
            boVar2 = com.google.android.libraries.navigation.internal.aco.bo.f13476a;
        }
        return d(boVar2);
    }

    public static boolean c(com.google.android.libraries.navigation.internal.aco.bs bsVar) {
        int i7 = bsVar.f13491b;
        if ((i7 & 1) == 0 || (i7 & 2) == 0) {
            return false;
        }
        com.google.android.libraries.navigation.internal.aco.r rVar = bsVar.f13492c;
        if (rVar == null) {
            rVar = com.google.android.libraries.navigation.internal.aco.r.f14523a;
        }
        int i8 = rVar.f14525b;
        if ((i8 & 4) == 0 || (i8 & 16) == 0 || (i7 & 8) == 0) {
            return false;
        }
        ft ftVar = bsVar.f13493d;
        if (ftVar == null) {
            ftVar = ft.f13896a;
        }
        return bj.a(ftVar);
    }

    public static boolean d(com.google.android.libraries.navigation.internal.aco.bo boVar) {
        int i7 = boVar.f13478b;
        return ((i7 & 2) == 0 || (i7 & 8) == 0) ? false : true;
    }
}
