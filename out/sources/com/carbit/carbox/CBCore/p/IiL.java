package com.carbit.carbox.CBCore.p;

import android.net.Uri;
import android.os.RemoteException;
import com.carbit.carboxcore.core.system.os.IBStorageManagerService;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.p.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class IiL extends ILL<IBStorageManagerService> {

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final IiL f542Ooo = new IiL();

    public static IiL Oo0() {
        return f542Ooo;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Uri m441O8oO888(String str) {
        try {
            return m396O8oO888().getUriForFile(str);
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    @Override // com.carbit.carbox.CBCore.p.ILL
    /* JADX INFO: renamed from: 〇O8 */
    public String mo360O8() {
        return "storage_manager";
    }
}
