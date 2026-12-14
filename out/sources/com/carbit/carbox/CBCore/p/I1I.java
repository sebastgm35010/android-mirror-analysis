package com.carbit.carbox.CBCore.p;

import android.os.RemoteException;
import com.carbit.carboxcore.core.system.am.IBJobManagerService;
import com.carbit.carboxcore.entity.JobRecord;

/* JADX INFO: loaded from: classes.dex */
public class I1I extends ILL<IBJobManagerService> {

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final I1I f534Ooo = new I1I();

    public static I1I Oo0() {
        return f534Ooo;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public JobRecord m359O8oO888(String str, int i7) {
        try {
            return m396O8oO888().queryJobRecord(str, i7, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    @Override // com.carbit.carbox.CBCore.p.ILL
    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public String mo360O8() {
        return "job_manager";
    }
}
