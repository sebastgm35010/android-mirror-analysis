package com.google.android.libraries.navigation.internal.ps;

/* JADX INFO: loaded from: classes4.dex */
public final class cb {
    public static com.google.android.libraries.navigation.internal.dv.o a(com.google.android.libraries.geo.mapcore.api.model.aw awVar, ca caVar, bx bxVar, String str, String str2) {
        com.google.android.libraries.navigation.internal.dv.n nVar = (com.google.android.libraries.navigation.internal.dv.n) com.google.android.libraries.navigation.internal.dv.o.f23203a.q();
        if (!nVar.f15117b.G()) {
            nVar.x();
        }
        String str3 = awVar.f3669a;
        com.google.android.libraries.navigation.internal.dv.o oVar = (com.google.android.libraries.navigation.internal.dv.o) nVar.f15117b;
        str3.getClass();
        oVar.f23205b |= 1;
        oVar.f23206c = str3;
        com.google.android.libraries.navigation.internal.adc.c cVar = (com.google.android.libraries.navigation.internal.adc.c) com.google.android.libraries.navigation.internal.adc.d.f14936a.q();
        int i7 = bxVar.f32586b;
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = cVar.f15117b;
        com.google.android.libraries.navigation.internal.adc.d dVar = (com.google.android.libraries.navigation.internal.adc.d) biVar;
        dVar.f14938b |= 2;
        dVar.f14940d = i7;
        int i8 = bxVar.f32587c;
        if (!biVar.G()) {
            cVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar2 = cVar.f15117b;
        com.google.android.libraries.navigation.internal.adc.d dVar2 = (com.google.android.libraries.navigation.internal.adc.d) biVar2;
        dVar2.f14938b |= 4;
        dVar2.f14941e = i8;
        int i9 = bxVar.f32585a;
        if (!biVar2.G()) {
            cVar.x();
        }
        com.google.android.libraries.navigation.internal.adc.d dVar3 = (com.google.android.libraries.navigation.internal.adc.d) cVar.f15117b;
        dVar3.f14938b |= 1;
        dVar3.f14939c = i9;
        com.google.android.libraries.navigation.internal.adc.d dVar4 = (com.google.android.libraries.navigation.internal.adc.d) cVar.v();
        if (!nVar.f15117b.G()) {
            nVar.x();
        }
        com.google.android.libraries.navigation.internal.dv.o oVar2 = (com.google.android.libraries.navigation.internal.dv.o) nVar.f15117b;
        dVar4.getClass();
        oVar2.f23209f = dVar4;
        oVar2.f23205b |= 16;
        if (!awVar.f3672d) {
            String str4 = awVar.f3670b;
            if (!nVar.f15117b.G()) {
                nVar.x();
            }
            com.google.android.libraries.navigation.internal.dv.o oVar3 = (com.google.android.libraries.navigation.internal.dv.o) nVar.f15117b;
            str4.getClass();
            oVar3.f23205b |= 512;
            oVar3.f23213j = str4;
        }
        com.google.android.libraries.navigation.internal.pb.d dVar5 = bxVar.f32588d;
        if (dVar5 != null) {
            String strF = dVar5.f31051b.f();
            if (!nVar.f15117b.G()) {
                nVar.x();
            }
            com.google.android.libraries.navigation.internal.dv.o oVar4 = (com.google.android.libraries.navigation.internal.dv.o) nVar.f15117b;
            oVar4.f23205b |= 32;
            oVar4.f23210g = strF;
        }
        b bVar = (b) caVar;
        String str5 = bVar.f32488c;
        if (str5 != null) {
            if (!nVar.f15117b.G()) {
                nVar.x();
            }
            com.google.android.libraries.navigation.internal.dv.o oVar5 = (com.google.android.libraries.navigation.internal.dv.o) nVar.f15117b;
            oVar5.f23205b |= 8;
            oVar5.f23208e = str5;
        }
        String str6 = bVar.f32489d;
        if (str6 != null) {
            if (!nVar.f15117b.G()) {
                nVar.x();
            }
            com.google.android.libraries.navigation.internal.dv.o oVar6 = (com.google.android.libraries.navigation.internal.dv.o) nVar.f15117b;
            oVar6.f23205b |= 1024;
            oVar6.f23214k = str6;
        }
        String str7 = bVar.f32490e;
        if (str7 != null) {
            if (!nVar.f15117b.G()) {
                nVar.x();
            }
            com.google.android.libraries.navigation.internal.dv.o oVar7 = (com.google.android.libraries.navigation.internal.dv.o) nVar.f15117b;
            oVar7.f23205b |= 2048;
            oVar7.f23215l = str7;
        }
        String str8 = bVar.f32487b;
        if (!nVar.f15117b.G()) {
            nVar.x();
        }
        com.google.android.libraries.navigation.internal.dv.o oVar8 = (com.google.android.libraries.navigation.internal.dv.o) nVar.f15117b;
        str2.getClass();
        oVar8.f23205b |= 2;
        oVar8.f23207d = str2;
        if (!nVar.f15117b.G()) {
            nVar.x();
        }
        com.google.android.libraries.navigation.internal.dv.o oVar9 = (com.google.android.libraries.navigation.internal.dv.o) nVar.f15117b;
        str.getClass();
        oVar9.f23205b |= 64;
        oVar9.f23211h = str;
        return (com.google.android.libraries.navigation.internal.dv.o) nVar.v();
    }

    public static boolean b(com.google.android.libraries.navigation.internal.dv.s sVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        return (sVar.f23225b & 32) != 0 && bVar.c() > sVar.f23231h;
    }

    public static boolean c(int i7) {
        return (i7 & 2) != 0;
    }

    public static boolean d(com.google.android.libraries.navigation.internal.dv.s sVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        return (sVar.f23225b & 64) != 0 && bVar.c() > sVar.f23232i;
    }

    public static boolean e(int i7, boolean z6) {
        if (z6) {
            return ((i7 & 1) == 0 && c(i7)) ? false : true;
        }
        return !c(i7);
    }
}
