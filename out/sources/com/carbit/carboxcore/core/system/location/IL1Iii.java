package com.carbit.carboxcore.core.system.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.AtomicFile;
import android.util.SparseArray;
import com.carbit.carbox.CBCore.f.ILil;
import com.carbit.carbox.CBCore.x.I1I;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.x.iILLL1;
import com.carbit.carboxcore.entity.location.BCell;
import com.carbit.carboxcore.entity.location.BLocation;
import com.carbit.carboxcore.entity.location.BLocationConfig;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import reflect.android.location.ILocationListener;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii extends IBLocationManagerService.Stub implements ILil {

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static final IL1Iii f1016oO = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final SparseArray<HashMap<String, BLocationConfig>> f1017O8oO888 = new SparseArray<>();

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final BLocationConfig f1019Ooo = new BLocationConfig();

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final Map<IBinder, com.carbit.carbox.CBCore.i.IL1Iii> f1018O8 = new HashMap();

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final Executor f1020o0o0 = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: com.carbit.carboxcore.core.system.location.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C0046IL1Iii implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ IBinder f1021O8oO888;

        public C0046IL1Iii(IBinder iBinder) {
            this.f1021O8oO888 = iBinder;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            this.f1021O8oO888.unlinkToDeath(this, 0);
            IL1Iii.this.f1018O8.remove(this.f1021O8oO888);
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static IL1Iii m928Ooo() {
        return f1016oO;
    }

    @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService.Stub, com.carbit.carboxcore.core.system.location.IBLocationManagerService
    public List<BCell> getAllCell(int i7, String str) {
        BLocationConfig bLocationConfigM929O8oO888 = m929O8oO888(i7, str);
        int i8 = bLocationConfigM929O8oO888.f1205O8oO888;
        if (i8 == 1) {
            return this.f1019Ooo.f1206O8;
        }
        if (i8 != 2) {
            return null;
        }
        return bLocationConfigM929O8oO888.f1206O8;
    }

    @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService.Stub, com.carbit.carboxcore.core.system.location.IBLocationManagerService
    public BCell getCell(int i7, String str) {
        BLocationConfig bLocationConfigM929O8oO888 = m929O8oO888(i7, str);
        int i8 = bLocationConfigM929O8oO888.f1205O8oO888;
        if (i8 == 1) {
            return this.f1019Ooo.f1207Ooo;
        }
        if (i8 != 2) {
            return null;
        }
        return bLocationConfigM929O8oO888.f1207Ooo;
    }

    @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService.Stub
    public BLocation getGlobalLocation() {
        BLocation bLocation;
        synchronized (this.f1019Ooo) {
            bLocation = this.f1019Ooo.f1209oO;
        }
        return bLocation;
    }

    @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService.Stub
    public List<BCell> getGlobalNeighboringCell() {
        List<BCell> list;
        synchronized (this.f1019Ooo) {
            list = this.f1019Ooo.f1208o0o0;
        }
        return list;
    }

    @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService.Stub, com.carbit.carboxcore.core.system.location.IBLocationManagerService
    public BLocation getLocation(int i7, String str) {
        BLocationConfig bLocationConfigM929O8oO888 = m929O8oO888(i7, str);
        int i8 = bLocationConfigM929O8oO888.f1205O8oO888;
        if (i8 == 1) {
            return this.f1019Ooo.f1209oO;
        }
        if (i8 != 2) {
            return null;
        }
        return bLocationConfigM929O8oO888.f1209oO;
    }

    @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService.Stub, com.carbit.carboxcore.core.system.location.IBLocationManagerService
    public List<BCell> getNeighboringCell(int i7, String str) {
        List<BCell> list;
        synchronized (this.f1017O8oO888) {
            list = m929O8oO888(i7, str).f1206O8;
        }
        return list;
    }

    @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService.Stub
    public int getPattern(int i7, String str) {
        int i8;
        synchronized (this.f1017O8oO888) {
            i8 = m929O8oO888(i7, str).f1205O8oO888;
        }
        return i8;
    }

    @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService.Stub, com.carbit.carboxcore.core.system.location.IBLocationManagerService
    public void removeUpdates(IBinder iBinder) throws RemoteException {
        if (iBinder == null || !iBinder.pingBinder()) {
            return;
        }
        this.f1018O8.remove(iBinder);
    }

    @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService.Stub, com.carbit.carboxcore.core.system.location.IBLocationManagerService
    public void requestLocationUpdates(IBinder iBinder, String str, int i7) throws RemoteException {
        if (iBinder == null || !iBinder.pingBinder() || this.f1018O8.containsKey(iBinder)) {
            return;
        }
        iBinder.linkToDeath(new C0046IL1Iii(iBinder), 0);
        this.f1018O8.put(iBinder, new com.carbit.carbox.CBCore.i.IL1Iii(str, i7));
        m930O8oO888(iBinder);
    }

    @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService.Stub
    public void setAllCell(int i7, String str, List<BCell> list) {
        synchronized (this.f1017O8oO888) {
            m929O8oO888(i7, str).f1206O8 = list;
            m933o0o0();
        }
    }

    @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService.Stub
    public void setCell(int i7, String str, BCell bCell) {
        synchronized (this.f1017O8oO888) {
            m929O8oO888(i7, str).f1207Ooo = bCell;
            m933o0o0();
        }
    }

    @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService.Stub
    public void setGlobalAllCell(List<BCell> list) {
        synchronized (this.f1019Ooo) {
            this.f1019Ooo.f1206O8 = list;
            m933o0o0();
        }
    }

    @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService.Stub
    public void setGlobalCell(BCell bCell) {
        synchronized (this.f1019Ooo) {
            this.f1019Ooo.f1207Ooo = bCell;
            m933o0o0();
        }
    }

    @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService.Stub
    public void setGlobalLocation(BLocation bLocation) {
        synchronized (this.f1019Ooo) {
            this.f1019Ooo.f1209oO = bLocation;
            m933o0o0();
        }
    }

    @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService.Stub
    public void setGlobalNeighboringCell(List<BCell> list) {
        synchronized (this.f1019Ooo) {
            this.f1019Ooo.f1208o0o0 = list;
            m933o0o0();
        }
    }

    @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService.Stub
    public void setLocation(int i7, String str, BLocation bLocation) {
        synchronized (this.f1017O8oO888) {
            m929O8oO888(i7, str).f1209oO = bLocation;
            m933o0o0();
        }
    }

    @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService.Stub
    public void setNeighboringCell(int i7, String str, List<BCell> list) {
        synchronized (this.f1017O8oO888) {
            m929O8oO888(i7, str).f1206O8 = list;
            m933o0o0();
        }
    }

    @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService.Stub
    public void setPattern(int i7, String str, int i8) {
        synchronized (this.f1017O8oO888) {
            m929O8oO888(i7, str).f1205O8oO888 = i8;
            m933o0o0();
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public void m931O8() throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        Exception e7;
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                if (!com.carbit.carbox.CBCore.e.ILil.m175O8().exists()) {
                    parcelObtain.recycle();
                    I1I.m662O8oO888(null);
                    return;
                }
                fileInputStream = new FileInputStream(com.carbit.carbox.CBCore.e.ILil.m175O8());
                try {
                    byte[] bArrM721Ooo = iILLL1.m721Ooo(fileInputStream);
                    parcelObtain.unmarshall(bArrM721Ooo, 0, bArrM721Ooo.length);
                    parcelObtain.setDataPosition(0);
                    synchronized (this.f1019Ooo) {
                        this.f1019Ooo.m1230O8oO888(parcelObtain);
                    }
                    synchronized (this.f1017O8oO888) {
                        try {
                            this.f1017O8oO888.clear();
                            int i7 = parcelObtain.readInt();
                            for (int i8 = 0; i8 < i7; i8++) {
                                int i9 = parcelObtain.readInt();
                                HashMap<String, BLocationConfig> hashMap = parcelObtain.readHashMap(BLocationConfig.class.getClassLoader());
                                this.f1017O8oO888.put(i9, hashMap);
                                LlLLL.m693O8oO888("BLocationManagerService", "load userId: " + i9 + ", config: " + hashMap);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    parcelObtain.recycle();
                    I1I.m662O8oO888(fileInputStream);
                    return;
                } catch (Exception e8) {
                    e7 = e8;
                }
            } catch (Throwable th3) {
                th = th3;
                parcelObtain.recycle();
                I1I.m662O8oO888(null);
                throw th;
            }
        } catch (Exception e9) {
            fileInputStream = null;
            e7 = e9;
        } catch (Throwable th4) {
            th = th4;
            parcelObtain.recycle();
            I1I.m662O8oO888(null);
            throw th;
        }
        e7.printStackTrace();
        LlLLL.m693O8oO888("BLocationManagerService", "bad config");
        iILLL1.m711O8oO888(com.carbit.carbox.CBCore.e.ILil.m175O8());
        parcelObtain.recycle();
        I1I.m662O8oO888(fileInputStream);
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public void m933o0o0() {
        synchronized (this.f1019Ooo) {
            synchronized (this.f1017O8oO888) {
                Parcel parcelObtain = Parcel.obtain();
                AtomicFile atomicFile = new AtomicFile(com.carbit.carbox.CBCore.e.ILil.m175O8());
                FileOutputStream fileOutputStreamStartWrite = null;
                try {
                    this.f1019Ooo.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeInt(this.f1017O8oO888.size());
                    for (int i7 = 0; i7 < this.f1017O8oO888.size(); i7++) {
                        int iKeyAt = this.f1017O8oO888.keyAt(i7);
                        HashMap<String, BLocationConfig> mapValueAt = this.f1017O8oO888.valueAt(i7);
                        parcelObtain.writeInt(iKeyAt);
                        parcelObtain.writeMap(mapValueAt);
                    }
                    parcelObtain.setDataPosition(0);
                    fileOutputStreamStartWrite = atomicFile.startWrite();
                    iILLL1.m712O8oO888(parcelObtain, fileOutputStreamStartWrite);
                    atomicFile.finishWrite(fileOutputStreamStartWrite);
                    parcelObtain.recycle();
                    I1I.m662O8oO888(fileOutputStreamStartWrite);
                } catch (Throwable th) {
                    try {
                        th.printStackTrace();
                        atomicFile.failWrite(fileOutputStreamStartWrite);
                        parcelObtain.recycle();
                        I1I.m662O8oO888(fileOutputStreamStartWrite);
                    } catch (Throwable th2) {
                        parcelObtain.recycle();
                        I1I.m662O8oO888(fileOutputStreamStartWrite);
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m930O8oO888(final IBinder iBinder) {
        this.f1020o0o0.execute(new Runnable() { // from class: com.carbit.carboxcore.core.system.location.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f1916b.m932Ooo(iBinder);
            }
        });
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final /* synthetic */ void m932Ooo(IBinder iBinder) {
        final BLocation location;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object obj = null;
        while (iBinder.pingBinder()) {
            final IInterface iInterfaceM131O8oO888 = ILocationListener.Stub.asInterface.m131O8oO888(iBinder);
            com.carbit.carbox.CBCore.i.IL1Iii iL1Iii = this.f1018O8.get(iBinder);
            if (iL1Iii != null && (location = getLocation(iL1Iii.f441Ooo, iL1Iii.f440O8oO888)) != null) {
                if (!location.equals(obj) || System.currentTimeMillis() - jCurrentTimeMillis >= 300) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                    com.carbit.carboxcore.IL1Iii.m801O8().m817oo0OOO8().post(new Runnable() { // from class: com.carbit.carboxcore.core.system.location.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            ILocationListener.f60095b.m121O8oO888(iInterfaceM131O8oO888, location.m1227O8oO888());
                        }
                    });
                    obj = location;
                } else {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final BLocationConfig m929O8oO888(int i7, String str) {
        BLocationConfig bLocationConfig;
        synchronized (this.f1017O8oO888) {
            try {
                HashMap<String, BLocationConfig> map = this.f1017O8oO888.get(i7);
                if (map == null) {
                    map = new HashMap<>();
                    this.f1017O8oO888.put(i7, map);
                }
                bLocationConfig = map.get(str);
                if (bLocationConfig == null) {
                    bLocationConfig = new BLocationConfig();
                    bLocationConfig.f1205O8oO888 = 0;
                    map.put(str, bLocationConfig);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bLocationConfig;
    }

    @Override // com.carbit.carbox.CBCore.f.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo220O8oO888() throws Throwable {
        m931O8();
        Iterator<IBinder> it = this.f1018O8.keySet().iterator();
        while (it.hasNext()) {
            m930O8oO888(it.next());
        }
    }
}
