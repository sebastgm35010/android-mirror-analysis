package com.carbit.carbox.CBCore.l;

import com.carbit.carbox.CBCore.x.I11li1;
import com.carbit.carbox.CBCore.x.iILLL1;
import com.carbit.carboxcore.core.system.pm.BPackageSettings;
import com.carbit.carboxcore.entity.pm.InstallOption;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii implements IL {
    @Override // com.carbit.carbox.CBCore.l.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public int mo319O8oO888(BPackageSettings bPackageSettings, InstallOption installOption, int i7) throws Throwable {
        try {
            if (!installOption.m1235O8oO888(1)) {
                I11li1.m659O8oO888(new File(bPackageSettings.f1063O8oO888.o8o0), com.carbit.carbox.CBCore.e.ILil.m181Ooo(bPackageSettings.f1063O8oO888.f1030O80Oo0O));
            }
            if (!installOption.m1235O8oO888(2)) {
                return 0;
            }
            File file = new File(bPackageSettings.f1063O8oO888.o8o0);
            File fileM177O8 = com.carbit.carbox.CBCore.e.ILil.m177O8(bPackageSettings.f1063O8oO888.f1030O80Oo0O);
            try {
                if (!installOption.m1235O8oO888(8) || !iILLL1.m720Ooo(file, fileM177O8)) {
                    iILLL1.m714O8oO888(file, fileM177O8);
                }
                bPackageSettings.f1063O8oO888.o8o0 = fileM177O8.getAbsolutePath();
                fileM177O8.setReadOnly();
                return 0;
            } catch (IOException e7) {
                e7.printStackTrace();
                return -1;
            }
        } catch (Exception e8) {
            e8.printStackTrace();
            return -1;
        }
    }
}
