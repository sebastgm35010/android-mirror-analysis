package com.carbit.carboxcore.core.system.user;

import android.os.Parcel;
import android.os.RemoteException;
import androidx.core.util.AtomicFile;
import com.carbit.carbox.CBCore.f.ILil;
import com.carbit.carbox.CBCore.x.I1I;
import com.carbit.carbox.CBCore.x.iILLL1;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii extends IBUserManagerService.Stub implements ILil {

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static final IL1Iii f1159O8 = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final HashMap<Integer, BUserInfo> f1160O8oO888 = new HashMap<>();

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final Object f1161Ooo = new Object();

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static IL1Iii m1199Ooo() {
        return f1159O8;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final BUserInfo m1200O8oO888(int i7) {
        BUserInfo bUserInfo = new BUserInfo();
        bUserInfo.f1155O8oO888 = i7;
        bUserInfo.f1157Ooo = com.carbit.carbox.CBCore.m.IL1Iii.ENABLE;
        this.f1160O8oO888.put(Integer.valueOf(i7), bUserInfo);
        synchronized (this.f1160O8oO888) {
            m1202o0o0();
        }
        return bUserInfo;
    }

    @Override // com.carbit.carboxcore.core.system.user.IBUserManagerService.Stub
    public BUserInfo createUser(int i7) {
        synchronized (this.f1161Ooo) {
            try {
                if (exists(i7)) {
                    return getUserInfo(i7);
                }
                return m1200O8oO888(i7);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.user.IBUserManagerService.Stub
    public void deleteUser(int i7) throws RemoteException {
        synchronized (this.f1161Ooo) {
            synchronized (this.f1160O8oO888) {
                com.carbit.carboxcore.core.system.pm.ILil.m1100Ooo().deleteUser(i7);
                this.f1160O8oO888.remove(Integer.valueOf(i7));
                m1202o0o0();
                iILLL1.m711O8oO888(com.carbit.carbox.CBCore.e.ILil.m176O8(i7));
                iILLL1.m711O8oO888(com.carbit.carbox.CBCore.e.ILil.m170O8oO888(i7));
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.user.IBUserManagerService.Stub
    public boolean exists(int i7) {
        boolean z6;
        synchronized (this.f1160O8oO888) {
            z6 = this.f1160O8oO888.get(Integer.valueOf(i7)) != null;
        }
        return z6;
    }

    @Override // com.carbit.carboxcore.core.system.user.IBUserManagerService.Stub
    public BUserInfo getUserInfo(int i7) {
        BUserInfo bUserInfo;
        synchronized (this.f1161Ooo) {
            bUserInfo = this.f1160O8oO888.get(Integer.valueOf(i7));
        }
        return bUserInfo;
    }

    @Override // com.carbit.carboxcore.core.system.user.IBUserManagerService.Stub
    public List<BUserInfo> getUsers() {
        ArrayList arrayList;
        synchronized (this.f1160O8oO888) {
            try {
                arrayList = new ArrayList();
                for (BUserInfo bUserInfo : this.f1160O8oO888.values()) {
                    if (bUserInfo.f1155O8oO888 >= 0) {
                        arrayList.add(bUserInfo);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public List<BUserInfo> m1201O8() {
        ArrayList arrayList;
        synchronized (this.f1160O8oO888) {
            arrayList = new ArrayList(this.f1160O8oO888.values());
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final void m1202o0o0() {
        int i7 = 1;
        Parcel parcelObtain = Parcel.obtain();
        AtomicFile atomicFile = new AtomicFile(com.carbit.carbox.CBCore.e.ILil.m187o0O0O());
        try {
            parcelObtain.writeTypedList(new ArrayList(this.f1160O8oO888.values()));
            FileOutputStream fileOutputStreamStartWrite = null;
            try {
                try {
                    fileOutputStreamStartWrite = atomicFile.startWrite();
                    iILLL1.m712O8oO888(parcelObtain, fileOutputStreamStartWrite);
                    atomicFile.finishWrite(fileOutputStreamStartWrite);
                    Closeable[] closeableArr = {fileOutputStreamStartWrite};
                    I1I.m662O8oO888(closeableArr);
                    i7 = closeableArr;
                } catch (Throwable th) {
                    Closeable[] closeableArr2 = new Closeable[i7];
                    closeableArr2[0] = fileOutputStreamStartWrite;
                    I1I.m662O8oO888(closeableArr2);
                    throw th;
                }
            } catch (IOException e7) {
                e7.printStackTrace();
                atomicFile.failWrite(fileOutputStreamStartWrite);
                Closeable[] closeableArr3 = {fileOutputStreamStartWrite};
                I1I.m662O8oO888(closeableArr3);
                i7 = closeableArr3;
            }
            parcelObtain.recycle();
        } catch (Throwable th2) {
            parcelObtain.recycle();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public final void m1203oO() {
        FileInputStream fileInputStream;
        Throwable th;
        Exception e7;
        synchronized (this.f1161Ooo) {
            Parcel parcelObtain = Parcel.obtain();
            try {
                if (!com.carbit.carbox.CBCore.e.ILil.m187o0O0O().exists()) {
                    parcelObtain.recycle();
                    I1I.m662O8oO888(null);
                    return;
                }
                fileInputStream = new FileInputStream(com.carbit.carbox.CBCore.e.ILil.m187o0O0O());
                try {
                    try {
                        byte[] bArrM721Ooo = iILLL1.m721Ooo(fileInputStream);
                        parcelObtain.unmarshall(bArrM721Ooo, 0, bArrM721Ooo.length);
                        parcelObtain.setDataPosition(0);
                        ArrayList<BUserInfo> arrayListCreateTypedArrayList = parcelObtain.createTypedArrayList(BUserInfo.CREATOR);
                        if (arrayListCreateTypedArrayList == null) {
                            parcelObtain.recycle();
                            I1I.m662O8oO888(fileInputStream);
                            return;
                        }
                        synchronized (this.f1160O8oO888) {
                            try {
                                this.f1160O8oO888.clear();
                                for (BUserInfo bUserInfo : arrayListCreateTypedArrayList) {
                                    this.f1160O8oO888.put(Integer.valueOf(bUserInfo.f1155O8oO888), bUserInfo);
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        parcelObtain.recycle();
                        I1I.m662O8oO888(fileInputStream);
                    } catch (Exception e8) {
                        e7 = e8;
                        e7.printStackTrace();
                        parcelObtain.recycle();
                        I1I.m662O8oO888(fileInputStream);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    parcelObtain.recycle();
                    I1I.m662O8oO888(fileInputStream);
                    throw th;
                }
            } catch (Exception e9) {
                fileInputStream = null;
                e7 = e9;
            } catch (Throwable th4) {
                fileInputStream = null;
                th = th4;
                parcelObtain.recycle();
                I1I.m662O8oO888(fileInputStream);
                throw th;
            }
            e7.printStackTrace();
            parcelObtain.recycle();
            I1I.m662O8oO888(fileInputStream);
        }
    }

    @Override // com.carbit.carbox.CBCore.f.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo220O8oO888() {
        m1203oO();
    }
}
