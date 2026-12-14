package com.carbit.carboxcore.core.system.pm;

import com.carbit.carbox.CBCore.l.IL;
import com.carbit.carbox.CBCore.l.iILLL1;
import com.carbit.carbox.CBCore.l.lLi1LL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.entity.pm.InstallOption;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii extends IBPackageInstallerService.Stub implements com.carbit.carbox.CBCore.f.ILil {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final IL1Iii f1100O8oO888 = new IL1Iii();

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static IL1Iii m1094Ooo() {
        return f1100O8oO888;
    }

    @Override // com.carbit.carbox.CBCore.f.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo220O8oO888() {
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageInstallerService.Stub
    public int clearPackage(BPackageSettings bPackageSettings, int i7) {
        ArrayList<IL> arrayList = new ArrayList();
        arrayList.add(new iILLL1());
        arrayList.add(new com.carbit.carbox.CBCore.l.I1I());
        InstallOption installOption = bPackageSettings.f1064O8;
        for (IL il : arrayList) {
            int iMo319O8oO888 = il.mo319O8oO888(bPackageSettings, installOption, i7);
            LlLLL.m693O8oO888("BPackageInstallerService", "uninstallPackageAsUser: " + il.getClass().getSimpleName() + " exec: " + iMo319O8oO888);
            if (iMo319O8oO888 != 0) {
                return iMo319O8oO888;
            }
        }
        return 0;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageInstallerService.Stub
    public int installPackageAsUser(BPackageSettings bPackageSettings, int i7) {
        ArrayList<IL> arrayList = new ArrayList();
        arrayList.add(new com.carbit.carbox.CBCore.l.I1I());
        arrayList.add(new com.carbit.carbox.CBCore.l.ILil());
        arrayList.add(new com.carbit.carbox.CBCore.l.IL1Iii());
        InstallOption installOption = bPackageSettings.f1064O8;
        for (IL il : arrayList) {
            int iMo319O8oO888 = il.mo319O8oO888(bPackageSettings, installOption, i7);
            LlLLL.m693O8oO888("BPackageInstallerService", "installPackageAsUser: " + il.getClass().getSimpleName() + " exec: " + iMo319O8oO888);
            if (iMo319O8oO888 != 0) {
                return iMo319O8oO888;
            }
        }
        return 0;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageInstallerService.Stub
    public int uninstallPackageAsUser(BPackageSettings bPackageSettings, boolean z6, int i7) {
        ArrayList<IL> arrayList = new ArrayList();
        if (z6) {
            arrayList.add(new lLi1LL());
        }
        arrayList.add(new iILLL1());
        InstallOption installOption = bPackageSettings.f1064O8;
        for (IL il : arrayList) {
            int iMo319O8oO888 = il.mo319O8oO888(bPackageSettings, installOption, i7);
            LlLLL.m693O8oO888("BPackageInstallerService", "uninstallPackageAsUser: " + il.getClass().getSimpleName() + " exec: " + iMo319O8oO888);
            if (iMo319O8oO888 != 0) {
                return iMo319O8oO888;
            }
        }
        return 0;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageInstallerService.Stub
    public int updatePackage(BPackageSettings bPackageSettings) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.carbit.carbox.CBCore.l.ILil());
        arrayList.add(new com.carbit.carbox.CBCore.l.IL1Iii());
        InstallOption installOption = bPackageSettings.f1064O8;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int iMo319O8oO888 = ((IL) it.next()).mo319O8oO888(bPackageSettings, installOption, -1);
            if (iMo319O8oO888 != 0) {
                return iMo319O8oO888;
            }
        }
        return 0;
    }
}
