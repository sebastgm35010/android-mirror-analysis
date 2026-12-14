package com.carbit.carboxcore.core.system.os;

import android.net.Uri;
import android.os.Process;
import android.os.storage.StorageVolume;
import com.carbit.carbox.CBCore.f.ILil;
import com.carbit.carbox.CBCore.y.IL;
import com.carbit.carboxcore.core.system.user.BUserHandle;
import com.carbit.carboxcore.fake.provider.FileProvider;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii extends IBStorageManagerService.Stub implements ILil {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final IL1Iii f1026O8oO888 = new IL1Iii();

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static IL1Iii m961Ooo() {
        return f1026O8oO888;
    }

    @Override // com.carbit.carbox.CBCore.f.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo220O8oO888() {
    }

    @Override // com.carbit.carboxcore.core.system.os.IBStorageManagerService.Stub, com.carbit.carboxcore.core.system.os.IBStorageManagerService
    public Uri getUriForFile(String str) {
        return FileProvider.m1251O8oO888(com.carbit.carboxcore.IL1Iii.m79800oOOo(), com.carbit.carbox.CBCore.v.IL1Iii.m645Ooo(), new File(str));
    }

    @Override // com.carbit.carboxcore.core.system.os.IBStorageManagerService.Stub
    public StorageVolume[] getVolumeList(int i7, String str, int i8, int i9) {
        com.carbit.carbox.CBCore.a0.ILil.C0433il<StorageVolume[]> c0433il = com.carbit.carbox.CBCore.p0.IL1Iii.f653Ooo;
        if (c0433il == null) {
            return null;
        }
        try {
            StorageVolume[] storageVolumeArrM131O8oO888 = c0433il.m131O8oO888(Integer.valueOf(BUserHandle.m1188Ooo(Process.myUid())), 0);
            if (storageVolumeArrM131O8oO888 == null) {
                return null;
            }
            for (StorageVolume storageVolume : storageVolumeArrM131O8oO888) {
                com.carbit.carbox.CBCore.p0.ILil.f655O8.m130Ooo(storageVolume, com.carbit.carbox.CBCore.e.ILil.m170O8oO888(i9));
                if (IL.m764()) {
                    com.carbit.carbox.CBCore.p0.ILil.f656Ooo.m130Ooo(storageVolume, com.carbit.carbox.CBCore.e.ILil.m170O8oO888(i9));
                }
            }
            return storageVolumeArrM131O8oO888;
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }
}
