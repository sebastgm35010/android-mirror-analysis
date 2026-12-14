package com.carbit.carboxcore.core.system.pm;

import android.os.IBinder;
import android.os.RemoteException;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.carbit.carbox.CBCore.x.LlLLL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.carbit.carboxcore.core.system.pm.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class IL extends IFCentralManagerService.Stub implements com.carbit.carbox.CBCore.f.ILil {

    /* JADX INFO: renamed from: O〇〇〇o, reason: contains not printable characters */
    public static CopyOnWriteArrayList<I1I> f1110Oo = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: 〇8〇0, reason: contains not printable characters */
    public static IL f111180 = new IL();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public FVDIPInfo f1112O8oO888 = null;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public FSurfaceInfo f1121Ooo = null;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public int f1120O8 = -1;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public int f1123oO = -1;
    public FBootData Oo0 = null;

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public ConcurrentHashMap<String, Map<Integer, FProcessInfo>> f1119O = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public Object f1124o0O0O = new Object();

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public boolean f1125 = false;

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public Object f111800oOOo = new Object();

    /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
    public Object f1113OO8 = new Object();

    /* JADX INFO: renamed from: oo0〇OO〇O8, reason: contains not printable characters */
    public int f1117oo0OOO8 = 0;

    /* JADX INFO: renamed from: O〇80Oo0O, reason: contains not printable characters */
    public int f1114O80Oo0O = -1;
    public final ReentrantLock Oo = new ReentrantLock();

    /* JADX INFO: renamed from: o0o8〇, reason: contains not printable characters */
    public Thread f1116o0o8 = null;

    /* JADX INFO: renamed from: O〇o8ooOo〇, reason: contains not printable characters */
    public Object f1115Oo8ooOo = new Object();

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public int f1122o0o0 = 1000;

    /* JADX INFO: renamed from: com.carbit.carboxcore.core.system.pm.I丨L$I1I */
    public class I1I {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public int f1126O8oO888;

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public IFStationManagerService f1127O8;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public int f1128Ooo = -100;

        /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
        public C0048IL f1129o0o0;

        public I1I(int i7, IFStationManagerService iFStationManagerService, C0048IL c0048il) {
            this.f1129o0o0 = null;
            this.f1126O8oO888 = i7;
            this.f1127O8 = iFStationManagerService;
            if (c0048il != null) {
                c0048il.m1157Ooo(i7);
                this.f1129o0o0 = c0048il;
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.core.system.pm.I丨L$IL1Iii */
    public class IL1Iii implements Runnable {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ FProcessInfo f1131O8oO888;

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public final /* synthetic */ String f1132O8;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public final /* synthetic */ int f1133Ooo;

        public IL1Iii(FProcessInfo fProcessInfo, int i7, String str) {
            this.f1131O8oO888 = fProcessInfo;
            this.f1133Ooo = i7;
            this.f1132O8 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (IL.this.f1115Oo8ooOo) {
                LlLLL.m695O8("FCentralManagerService", "FAN:VS:[test_03015][processInfo=" + this.f1131O8oO888 + "][002]");
                IL.this.m1125O8oO888(this.f1133Ooo, this.f1132O8, this.f1131O8oO888);
                LlLLL.m695O8("FCentralManagerService", "FAN:VS:[test_03015][processInfo=" + this.f1131O8oO888 + "][003]");
                IL.this.f1116o0o8 = null;
                LlLLL.m695O8("FCentralManagerService", "FAN:VS:[test_03015][processInfo=" + this.f1131O8oO888 + "][003-e]");
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.core.system.pm.I丨L$ILil */
    public class ILil implements Runnable {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ boolean f1135O8oO888;

        public ILil(boolean z6) {
            this.f1135O8oO888 = z6;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (IL.this.f1115Oo8ooOo) {
                IL.this.m1136O8(this.f1135O8oO888);
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.core.system.pm.I丨L$I丨L, reason: invalid class name and collision with other inner class name */
    public class C0048IL implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public int f1137O8oO888;

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public boolean f1138O8;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public int f1139Ooo;

        private C0048IL() {
            this.f1137O8oO888 = -1;
            this.f1139Ooo = -1;
            this.f1138O8 = true;
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public boolean m1154O8oO888() {
            return this.f1138O8;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            LlLLL.m695O8("FCentralManagerService", "FAN:VS:[OLStation:binderDied][id=" + m1156Ooo() + ",pid=" + m1155O8() + ",getDied=" + m1154O8oO888() + "][001]");
            if (!m1154O8oO888()) {
                try {
                    if (m1156Ooo() == 1 || IL.this.m1135O() <= 1) {
                        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[OLStation:binderDied][getOLStationCount()=" + IL.this.m1135O() + "][002]");
                        IL il = IL.this;
                        il.m1131O8oO888(true, il.m1137O8(m1155O8()));
                    } else {
                        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[OLStation:binderDied][id=" + m1156Ooo() + "][003]");
                        IL.this.unregStation(m1155O8());
                    }
                } catch (RemoteException e7) {
                    throw new RuntimeException(e7);
                }
            }
            m1153O8oO888(true);
        }

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public int m1155O8() {
            return this.f1139Ooo;
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public int m1156Ooo() {
            return this.f1137O8oO888;
        }

        public /* synthetic */ C0048IL(IL il, IL1Iii iL1Iii) {
            this();
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public void m1153O8oO888(boolean z6) {
            this.f1138O8 = z6;
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public void m1157Ooo(int i7) {
            this.f1139Ooo = i7;
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public void m1152O8oO888(int i7) {
            this.f1137O8oO888 = i7;
        }
    }

    public IL() {
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[testLiteIME:setVDIPInfo][mToken=" + this.f1122o0o0 + "][001]");
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static IL m1121O8() {
        return f111180;
    }

    @Override // com.carbit.carbox.CBCore.f.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo220O8oO888() {
    }

    public final I1I Oo0() {
        I1I i1iM1142Ooo = m1142Ooo(-1);
        if (i1iM1142Ooo == null || i1iM1142Ooo.f1126O8oO888 != 0) {
            return i1iM1142Ooo;
        }
        return null;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public int checkCurrentVDIPProcess(String str, int i7) throws RemoteException {
        LlLLL.m693O8oO888("FCentralManagerService", "checkCurrentVDIPProcess: _packagename=" + str);
        FProcessInfo fProcessInfoM1137O8 = m1137O8(i7);
        if (fProcessInfoM1137O8 == null && str != null) {
            fProcessInfoM1137O8 = m1138O8(str);
        }
        if (fProcessInfoM1137O8 == null) {
            fProcessInfoM1137O8 = m1151();
        }
        return fProcessInfoM1137O8 != null ? m1123O8oO888(1, 1, str, fProcessInfoM1137O8) : m1123O8oO888(2, 1, str, fProcessInfoM1137O8);
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub
    public int clearVDIPSystem() {
        m1130O8oO888(true, 1);
        return 0;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public int destoryCurrentVDIPProcess(int i7, String str) throws RemoteException {
        int iM1123O8oO888;
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[destoryCurrentVDIPProcess][getVDIPProcessCount=" + m1150o0O0O() + "][000]");
        FProcessInfo fProcessInfoM1137O8 = m1137O8(i7);
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[destoryCurrentVDIPProcess][fProcessInfo=" + fProcessInfoM1137O8 + "][000-001]");
        if (fProcessInfoM1137O8 == null && str != null) {
            LlLLL.m695O8("FCentralManagerService", "FAN:VS:[destoryCurrentVDIPProcess][_pkgname=" + str + "][000-002]");
            fProcessInfoM1137O8 = m1138O8(str);
            LlLLL.m695O8("FCentralManagerService", "FAN:VS:[destoryCurrentVDIPProcess][fProcessInfo=" + fProcessInfoM1137O8 + "][000-003]");
        }
        if (fProcessInfoM1137O8 == null) {
            fProcessInfoM1137O8 = m1151();
        }
        if (m1150o0O0O() > 0) {
            LlLLL.m695O8("FCentralManagerService", "FAN:VS:[destoryCurrentVDIPProcess][processInfo=" + fProcessInfoM1137O8 + "][001]");
            iM1123O8oO888 = m1123O8oO888(1, 2, str, fProcessInfoM1137O8);
        } else {
            iM1123O8oO888 = -1;
        }
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[destoryCurrentVDIPProcess][processInfo=" + fProcessInfoM1137O8 + "][004e]");
        return iM1123O8oO888;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public FBootData getBootData() throws RemoteException {
        if (this.Oo0 != null) {
            LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:getBootData][boottoken=" + this.Oo0.m985O8() + ",bootitem=" + this.Oo0.m986Ooo() + ",bootintent=" + this.Oo0.m984O8oO888() + "][001]");
        }
        return this.Oo0;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public FProcessInfo getCurrentVDIPProcessInfo(int i7, int i8, String str, String str2) throws RemoteException {
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getCurrentVDIPProcessInfo][_pid=" + i7 + "][000]");
        FProcessInfo fProcessInfoM1137O8 = m1137O8(i7);
        if (fProcessInfoM1137O8 != null) {
            if (fProcessInfoM1137O8.m992O8oO888().contains(str) && fProcessInfoM1137O8.m995O8().contains(str2)) {
                return fProcessInfoM1137O8;
            }
        } else if (str == null && str2 == null) {
            return m1151();
        }
        return null;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public int getCurrentVDIPProcessInitStatus(String str, String str2, int i7, int i8) throws RemoteException {
        ReentrantLock reentrantLock = this.Oo;
        return (reentrantLock == null || reentrantLock.isLocked()) ? 1000 : 1001;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public boolean getIsProcessDestory(int i7, String str, String str2) throws RemoteException {
        LlLLL.m693O8oO888("FCentralManagerService", "getIsProcessDestory: _pid=" + i7 + " _packgename=" + str + " _processname=" + str2);
        boolean z6 = this.f1125;
        FProcessInfo fProcessInfoM1137O8 = m1137O8(i7);
        if (!z6 && i7 > 0 && i7 != this.f1120O8) {
            if (fProcessInfoM1137O8 == null || fProcessInfoM1137O8.m992O8oO888() == null || str == null || !fProcessInfoM1137O8.m992O8oO888().contains(str) || str2 == null || fProcessInfoM1137O8.m995O8() == null || !fProcessInfoM1137O8.m995O8().contains(str2) || i7 != fProcessInfoM1137O8.m997Ooo()) {
                z6 = true;
            } else {
                LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getIsProcessDestory][getProcessName=" + fProcessInfoM1137O8.m995O8() + ",pid=" + fProcessInfoM1137O8.m997Ooo() + "][001]");
                z6 = false;
            }
        }
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getIsProcessDestory][ret=" + z6 + "][004e]");
        return z6;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub
    public int getPId() throws RemoteException {
        FVDIPInfo fVDIPInfo = this.f1112O8oO888;
        if (fVDIPInfo != null) {
            return fVDIPInfo.m1016O8oO888();
        }
        return -9;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public int getStationWinStatus(int i7) {
        if (f1110Oo != null) {
            LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getStationWinStatus][mStations.size=" + f1110Oo.size() + "][001]");
            for (int i8 = 0; i8 < f1110Oo.size(); i8++) {
                if (f1110Oo.get(i8).f1126O8oO888 == i7) {
                    LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getStationWinStatus][index=" + i8 + ",mPid=" + f1110Oo.get(i8).f1126O8oO888 + "][002]");
                    return f1110Oo.get(i8).f1128Ooo;
                }
            }
        }
        return -1;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public FSurfaceInfo getSurfaceInfo() throws RemoteException {
        LlLLL.m693O8oO888("FCentralManagerService", "getSurfaceInfo: mFSurfaceInfo=" + this.f1121Ooo);
        return this.f1121Ooo;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public int getVDIPId() throws RemoteException {
        FVDIPInfo fVDIPInfo = this.f1112O8oO888;
        if (fVDIPInfo != null) {
            return fVDIPInfo.m1020Ooo();
        }
        return -13;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public int getVDIPMainPid(String str, String str2, int i7) {
        return this.f1120O8;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public int getVDIPRegState() throws RemoteException {
        return this.f1117oo0OOO8;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub
    public int getVDIPState() throws RemoteException {
        return this.f1123oO;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public IBinder getVDipWinToken() throws RemoteException {
        FVDIPInfo fVDIPInfo = this.f1112O8oO888;
        if (fVDIPInfo != null) {
            return fVDIPInfo.m1019O8().token;
        }
        return null;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public int getVDipWinType() throws RemoteException {
        FVDIPInfo fVDIPInfo = this.f1112O8oO888;
        if (fVDIPInfo != null) {
            return fVDIPInfo.m1019O8().type;
        }
        return -1;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public void onIMEEvent(String str, int i7, int i8, int i9) throws RemoteException {
        IFStationManagerService iFStationManagerService;
        LlLLL.m693O8oO888("FCentralManagerService", "onIMEEvent: _str=" + str + " ,_pid=" + i7 + " ,_param1=" + i8 + " ,_param2=" + i9);
        synchronized (f1110Oo) {
            try {
                I1I i1iM1148oO = m1148oO();
                if (i1iM1148oO == null) {
                    LlLLL.m693O8oO888("FCentralManagerService", "onIMEEvent: stationInfo is null");
                } else if (!i1iM1148oO.f1129o0o0.m1154O8oO888() && i1iM1148oO.f1127O8 != null) {
                    LlLLL.m695O8("FCentralManagerService", "FAN:VS:[testLiteIME:IFStationManagerService:onIMEEvent][_pid=" + i7 + "][002]");
                    this.f1114O80Oo0O = i7;
                    if (i8 != -1) {
                        iFStationManagerService = i1iM1148oO.f1127O8;
                        str = String.format(str, new Object[0]);
                    } else {
                        this.f1114O80Oo0O = -1;
                        iFStationManagerService = i1iM1148oO.f1127O8;
                    }
                    iFStationManagerService.onIMEEvent(str, i8, i9);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public void onIMEEventACK(String str, int i7, int i8) throws RemoteException {
        I1I i1iM1146o0o0;
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[testLiteIME:IFStationManagerService:onIMEEventACK][_str=" + str + "][001]");
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[testLiteIME:IFStationManagerService:onIMEEventACK][mIMEClientID=" + this.f1114O80Oo0O + "][001]");
        synchronized (f1110Oo) {
            try {
                if (this.f1114O80Oo0O >= 0) {
                    i1iM1146o0o0 = m1146o0o0();
                    if (i7 == 1000 || i1iM1146o0o0 == null) {
                        this.f1114O80Oo0O = -1;
                    }
                } else {
                    i1iM1146o0o0 = null;
                }
                if (i1iM1146o0o0 != null && !i1iM1146o0o0.f1129o0o0.m1154O8oO888() && i1iM1146o0o0.f1127O8 != null) {
                    LlLLL.m695O8("FCentralManagerService", "FAN:VS:[testLiteIME:IFStationManagerService:onIMEEventACK][_str=" + str + "][002]");
                    LlLLL.m695O8("FCentralManagerService", "FAN:VS:[testLiteIME:IFStationManagerService:onIMEEventACK][id=" + i1iM1146o0o0.f1126O8oO888 + "][002-001]");
                    i1iM1146o0o0.f1127O8.onIMEEventACK(String.format(str, new Object[0]), i7, i8);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public void onKeyEvent(KeyEvent keyEvent, int i7, int i8) throws RemoteException {
        IFStationManagerService iFStationManagerService;
        LlLLL.m693O8oO888("FCentralManagerService", "onKeyEvent: " + keyEvent);
        synchronized (f1110Oo) {
            try {
                I1I i1iOo0 = Oo0();
                if (i1iOo0 != null && !i1iOo0.f1129o0o0.m1154O8oO888() && (iFStationManagerService = i1iOo0.f1127O8) != null) {
                    iFStationManagerService.onKeyEvent(keyEvent, i7, i8);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public void onTouchEvent(MotionEvent motionEvent, int i7, int i8) throws RemoteException {
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[dispatchTouchEvent::hook:IFStationManagerService::test_movtion][mStations.size()=" + f1110Oo.size() + "][001]");
        synchronized (f1110Oo) {
            try {
                I1I i1iOo0 = Oo0();
                if (i1iOo0 != null && !i1iOo0.f1129o0o0.m1154O8oO888() && i1iOo0.f1127O8 != null) {
                    LlLLL.m695O8("FCentralManagerService", "FAN:VS:[dispatchTouchEvent::hook:IFStationManagerService::test_movtion][x=" + motionEvent.getX() + ",y=" + motionEvent.getY() + "][T001], mPid=" + i1iOo0.f1126O8oO888);
                    i1iOo0.f1127O8.onTouchEvent(motionEvent, i7, i8);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub
    public int pauseStation(int i7) throws RemoteException {
        if (f1110Oo == null) {
            return -1;
        }
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:pauseStation][mStations.size=" + f1110Oo.size() + "][001]");
        for (int i8 = 0; i8 < f1110Oo.size(); i8++) {
            try {
                if (f1110Oo.get(i8).f1126O8oO888 == i7) {
                    LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:pauseStation][mStations.size=" + f1110Oo.size() + ",index=" + i8 + "][002]");
                    if (f1110Oo.get(i8).f1129o0o0 != null && !f1110Oo.get(i8).f1129o0o0.m1154O8oO888()) {
                        f1110Oo.get(i8).f1127O8.onStationEvent(11001, 10002, i8 + 1000);
                        f1110Oo.get(i8).f1129o0o0.m1153O8oO888(true);
                    }
                }
            } catch (RemoteException e7) {
                throw new RuntimeException(e7);
            }
        }
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:pauseStation][mStations.size=" + f1110Oo.size() + "][003]");
        return 0;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public int regStation(int i7, IFStationManagerService iFStationManagerService) throws RemoteException {
        C0048IL c0048il = new C0048IL(this, null);
        if (iFStationManagerService == null || i7 < 0) {
            return -1;
        }
        try {
            iFStationManagerService.asBinder().linkToDeath(c0048il, 0);
            I1I i1i = new I1I(i7, iFStationManagerService, c0048il);
            LlLLL.m695O8("FCentralManagerService", "FAN:VS:[dispatchTouchEvent::hook:IFStationManagerService::regStation][_pid=" + i7 + "][001]");
            synchronized (f1110Oo) {
                try {
                    i1i.f1129o0o0.m1152O8oO888(f1110Oo.size());
                    i1i.f1129o0o0.m1153O8oO888(false);
                    LlLLL.m693O8oO888("FCentralManagerService", "regStation: mStations.add: " + i1i.f1126O8oO888);
                    f1110Oo.add(i1i);
                    if (!i1i.f1129o0o0.m1154O8oO888()) {
                        int i8 = this.f1122o0o0;
                        this.f1122o0o0 = i8 + 1;
                        iFStationManagerService.onStationEvent(11001, 10001, i8);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            LlLLL.m695O8("FCentralManagerService", "FAN:VS:[dispatchTouchEvent::hook:IFStationManagerService::regStation][size=" + f1110Oo.size() + "][002]");
            return 0;
        } catch (RemoteException e7) {
            LlLLL.m694O8oO888("FCentralManagerService", "XXXStation already died.", e7);
            return -1;
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub
    public int resetVDIPSystem() throws RemoteException {
        return m1130O8oO888(false, 1);
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public int resumeStation(int i7) throws RemoteException {
        if (f1110Oo == null) {
            return -1;
        }
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:resumeStation][mStations.size=" + f1110Oo.size() + "][001]");
        for (int i8 = 0; i8 < f1110Oo.size(); i8++) {
            try {
                if (f1110Oo.get(i8).f1126O8oO888 == i7) {
                    LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:resumeStation][mStations.size=" + f1110Oo.size() + ",index=" + i8 + "][002]");
                    if (f1110Oo.get(i8).f1129o0o0 != null && f1110Oo.get(i8).f1129o0o0.m1154O8oO888()) {
                        f1110Oo.get(i8).f1127O8.onStationEvent(11001, 10003, i8 + 1000);
                        f1110Oo.get(i8).f1129o0o0.m1153O8oO888(false);
                    }
                }
            } catch (RemoteException e7) {
                throw new RuntimeException(e7);
            }
        }
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:resumeStation][mStations.size=" + f1110Oo.size() + "][003]");
        return 0;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public int retsetVDIPProcess(int i7, int i8) throws RemoteException {
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[onBind][retsetVDIPProcess][_pid=" + i7 + "][001]");
        if (m1137O8(i7) == null) {
            return -1;
        }
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[onBind][retsetVDIPProcess][_pid=" + i7 + "][002]");
        return m1144o0o0(i7);
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public void setBootData(FBootData fBootData) throws RemoteException {
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:setBootData][mBootData=" + this.Oo0 + "][001]");
        if (this.Oo0 == null) {
            this.Oo0 = fBootData;
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public void setCurrentVDIPProcessInfo(FProcessInfo fProcessInfo) throws RemoteException {
        LlLLL.m693O8oO888("FCentralManagerService", "setCurrentVDIPProcessInfo: " + fProcessInfo);
        if (fProcessInfo != null) {
            m1126O8oO888(fProcessInfo, this.f1120O8);
            return;
        }
        synchronized (this.f1115Oo8ooOo) {
            try {
                if (this.Oo.tryLock()) {
                    try {
                        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[setCurrentVDIPProcessInfo][getVDIPProcessCount=" + m1150o0O0O() + "][001]");
                        m1143Ooo(true);
                        m1139Ooo();
                        this.Oo.unlock();
                    } catch (Throwable th) {
                        this.Oo.unlock();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public int setCurrentVDIPProcessPkgName(String str) throws RemoteException {
        return m1128O8oO888(str);
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public void setStationWinStatus(int i7, int i8) {
        LlLLL.m693O8oO888("FCentralManagerService", "setStationWinStatus: _pid=" + i7 + " _type=" + i8);
        if (f1110Oo != null) {
            LlLLL.m695O8("FCentralManagerService", "FAN:VS:[setStationWinStatus][mStations.size=" + f1110Oo.size() + "][001]");
            for (int i9 = 0; i9 < f1110Oo.size(); i9++) {
                if (f1110Oo.get(i9).f1126O8oO888 == i7) {
                    LlLLL.m695O8("FCentralManagerService", "FAN:VS:[setStationWinStatus][index=" + i9 + ",mPid=" + f1110Oo.get(i9).f1126O8oO888 + "][002]");
                    f1110Oo.get(i9).f1128Ooo = i8;
                    return;
                }
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public void setSurfaceInfo(FSurfaceInfo fSurfaceInfo, int i7) throws RemoteException {
        LlLLL.m693O8oO888("FCentralManagerService", "setSurfaceInfo: pid=" + i7 + " ,_surfaceinfo=" + fSurfaceInfo);
        if (this.f1121Ooo == null) {
            this.f1121Ooo = fSurfaceInfo;
            if (fSurfaceInfo != null) {
                this.f1120O8 = i7;
                m1132O8oO888(false);
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public void setVDIPInfo(FVDIPInfo fVDIPInfo) throws RemoteException {
        LlLLL.m693O8oO888("FCentralManagerService", "setVDIPInfo: mVDIPInfo=" + this.f1112O8oO888 + ", _dipinfo=" + fVDIPInfo);
        if (this.f1112O8oO888 == null) {
            this.f1112O8oO888 = fVDIPInfo;
            LlLLL.m693O8oO888("FCentralManagerService", "setVDIPInfo: token=" + fVDIPInfo.m1019O8().token + ", type=" + fVDIPInfo.m1019O8().type);
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub
    public void setVDIPRegState(int i7) throws RemoteException {
        if (i7 >= 0) {
            this.f1117oo0OOO8 = i7;
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub
    public void setVDIPState(int i7) throws RemoteException {
        this.f1123oO = i7;
        com.carbit.carboxcore.IL1Iii.m795OO8().m479O8oO888(999.0f, 111.0f);
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public void showOrCancelToast(int i7, boolean z6, String str, int i8) throws RemoteException {
        IFStationManagerService iFStationManagerService;
        LlLLL.m693O8oO888("FCentralManagerService", "showOrCancelToast: _pid=" + i7 + ", show=" + z6 + " ,text=" + str + " ,duration=" + i8);
        synchronized (f1110Oo) {
            try {
                I1I i1iM1148oO = m1148oO();
                if (i1iM1148oO == null) {
                    LlLLL.m693O8oO888("FCentralManagerService", "showOrCancelToast: stationInfo is null");
                } else if (!i1iM1148oO.f1129o0o0.m1154O8oO888() && (iFStationManagerService = i1iM1148oO.f1127O8) != null) {
                    iFStationManagerService.showOrCancelToast(z6, str, i8);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public void test(float f7, float f8) throws RemoteException {
        I1I i1i;
        IFStationManagerService iFStationManagerService;
        synchronized (f1110Oo) {
            int i7 = 0;
            while (true) {
                try {
                    if (i7 >= f1110Oo.size()) {
                        i1i = null;
                        break;
                    } else {
                        if (f1110Oo.get(i7).f1126O8oO888 == 0) {
                            i1i = f1110Oo.get(i7);
                            break;
                        }
                        i7++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (i1i != null && (iFStationManagerService = i1i.f1127O8) != null) {
                iFStationManagerService.test(f7, f8);
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFCentralManagerService
    public int unregStation(int i7) throws RemoteException {
        if (f1110Oo == null) {
            return -1;
        }
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:unregStation_pid][_pid=" + i7 + "][001]");
        for (I1I i1i : f1110Oo) {
            if (i1i != null && i1i.f1126O8oO888 == i7) {
                LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:unregStation_pid][mStations.size=" + f1110Oo.size() + ",mpid=" + i7 + "][002]");
                if (f1110Oo.size() <= 2 && i7 != 0) {
                    LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:unregStation_pid][mVDIPProcessMap.size()=" + this.f1119O.size() + "][003]");
                    m1144o0o0(i7);
                    break;
                }
                if (!i1i.f1129o0o0.m1154O8oO888()) {
                    i1i.f1127O8.onStationEvent(11001, 10004, i1i.f1129o0o0.m1156Ooo() + 1000);
                }
                i1i.f1129o0o0.m1153O8oO888(true);
                i1i.f1127O8 = null;
                i1i.f1129o0o0 = null;
                i1i.f1126O8oO888 = 0;
                f1110Oo.remove(i1i);
                break;
            }
        }
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:unregStation_pid][mStations.size=" + f1110Oo.size() + "][004e]");
        return 0;
    }

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public final int m113400oOOo() {
        m1147oO(-1);
        return -1;
    }

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public int m1135O() {
        if (f1110Oo == null) {
            return 0;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < f1110Oo.size(); i8++) {
            if (f1110Oo.get(i8).f1126O8oO888 != 0) {
                LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getOLStationCount:unregStation][mStations.size=" + f1110Oo.size() + ",index=" + i8 + "][002]");
                if (!f1110Oo.get(i8).f1129o0o0.m1154O8oO888()) {
                    i7++;
                }
            }
        }
        return i7;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final int m1139Ooo() {
        LlLLL.m693O8oO888("FCentralManagerService", "clearFProcessInfoMap");
        ConcurrentHashMap<String, Map<Integer, FProcessInfo>> concurrentHashMap = this.f1119O;
        int i7 = -1;
        if (concurrentHashMap != null) {
            synchronized (concurrentHashMap) {
                try {
                    if (this.f1119O.size() > 0) {
                        for (Map.Entry<String, Map<Integer, FProcessInfo>> entry : this.f1119O.entrySet()) {
                            int iM1129O8oO888 = m1129O8oO888(entry.getValue());
                            LlLLL.Oo0("FCentralManagerService", "clearFProcessInfoMap: mVDIPProcessMap.remove: " + entry.getKey());
                            this.f1119O.remove(entry.getKey());
                            i7 = iM1129O8oO888;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return i7;
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final I1I m1146o0o0() {
        int i7 = this.f1114O80Oo0O;
        if (i7 > 0) {
            return m1142Ooo(i7);
        }
        return null;
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public final I1I m1148oO() {
        return m1142Ooo(0);
    }

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public final int m1150o0O0O() {
        ConcurrentHashMap<String, Map<Integer, FProcessInfo>> concurrentHashMap = this.f1119O;
        if (concurrentHashMap != null) {
            return concurrentHashMap.size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public final FProcessInfo m1151() {
        FProcessInfo value;
        ConcurrentHashMap<String, Map<Integer, FProcessInfo>> concurrentHashMap = this.f1119O;
        if (concurrentHashMap != null) {
            for (Map.Entry<String, Map<Integer, FProcessInfo>> entry : concurrentHashMap.entrySet()) {
                entry.getKey();
                LlLLL.m695O8("FCentralManagerService", "FAN:VS:[destoryCurrentVDIPProcess:getVDIPProcessInfo][entry.getKey()=" + entry.getKey() + "][001]");
                if (entry.getKey() != null && entry.getValue() != null && entry.getValue().size() > 0) {
                    for (Map.Entry<Integer, FProcessInfo> entry2 : entry.getValue().entrySet()) {
                        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[destoryCurrentVDIPProcess:getVDIPProcessInfo][deepentry.getKey()=" + entry2.getKey() + "][001]");
                        if (entry2.getKey() != null && entry2.getValue() != null) {
                            value = entry2.getValue();
                        }
                    }
                    break;
                }
            }
            value = null;
        } else {
            value = null;
        }
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[destoryCurrentVDIPProcess:getVDIPProcessInfo][ret=" + value + "][004e]");
        return value;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final FProcessInfo m1137O8(int i7) {
        FProcessInfo fProcessInfo = null;
        if (this.f1119O != null) {
            synchronized (this.f1124o0O0O) {
                try {
                    for (Map.Entry<String, Map<Integer, FProcessInfo>> entry : this.f1119O.entrySet()) {
                        entry.getKey();
                        if (entry.getValue() != null && entry.getValue().get(Integer.valueOf(i7)) != null) {
                            fProcessInfo = entry.getValue().get(Integer.valueOf(i7));
                            break;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[test_03015][getVDIPProcessInfoByPid][ret=" + fProcessInfo + "][004e]");
        return fProcessInfo;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final int m1141Ooo(String str) {
        LlLLL.m693O8oO888("FCentralManagerService", "delVDIPProcessInfoByPkgName: _pkgname=" + str);
        ConcurrentHashMap<String, Map<Integer, FProcessInfo>> concurrentHashMap = this.f1119O;
        if (concurrentHashMap == null) {
            return -1;
        }
        synchronized (concurrentHashMap) {
            try {
                for (Map.Entry<String, Map<Integer, FProcessInfo>> entry : this.f1119O.entrySet()) {
                    entry.getKey();
                    if (entry.getKey() != null && entry.getKey().contains(str)) {
                        if (entry.getValue() != null) {
                            m1129O8oO888(entry.getValue());
                        }
                        LlLLL.Oo0("FCentralManagerService", "delVDIPProcessInfoByPkgName: mVDIPProcessMap.remove: " + entry.getKey());
                        this.f1119O.remove(entry.getKey());
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final FProcessInfo m1145o0o0(String str) {
        ConcurrentHashMap<String, Map<Integer, FProcessInfo>> concurrentHashMap = this.f1119O;
        FProcessInfo value = null;
        if (concurrentHashMap != null) {
            for (Map.Entry<String, Map<Integer, FProcessInfo>> entry : concurrentHashMap.entrySet()) {
                entry.getKey();
                if (entry.getValue() != null) {
                    for (Map.Entry<Integer, FProcessInfo> entry2 : entry.getValue().entrySet()) {
                        if (entry2.getValue() != null && entry2.getValue().m995O8() != null && entry2.getValue().m995O8().contains(str)) {
                            value = entry2.getValue();
                        }
                    }
                    break;
                }
            }
        }
        return value;
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public final Map<Integer, FProcessInfo> m1149oO(String str) {
        ConcurrentHashMap<String, Map<Integer, FProcessInfo>> concurrentHashMap = this.f1119O;
        Map<Integer, FProcessInfo> map = null;
        if (concurrentHashMap != null && str != null) {
            for (Map.Entry<String, Map<Integer, FProcessInfo>> entry : concurrentHashMap.entrySet()) {
                entry.getKey();
                if (entry.getKey() != null && entry.getKey().contains(str)) {
                    map = this.f1119O.get(entry.getKey());
                    LlLLL.m695O8("FCentralManagerService", "FAN:VS:[addVDIPProcessInfo][getVDIPProcessInfoMapByPkgName][ret=" + map + "][002]");
                }
            }
        }
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[addVDIPProcessInfo][getVDIPProcessInfoMapByPkgName][ret=" + map + "][004e]");
        return map;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final FProcessInfo m1138O8(String str) {
        Map<Integer, FProcessInfo> value;
        ConcurrentHashMap<String, Map<Integer, FProcessInfo>> concurrentHashMap = this.f1119O;
        FProcessInfo value2 = null;
        if (concurrentHashMap != null && str != null) {
            Iterator<Map.Entry<String, Map<Integer, FProcessInfo>>> it = concurrentHashMap.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    value = null;
                    break;
                }
                Map.Entry<String, Map<Integer, FProcessInfo>> next = it.next();
                next.getKey();
                if (next.getKey() != null && next.getKey().contains(str)) {
                    value = next.getValue();
                    break;
                }
            }
            if (value != null && value.size() > 0) {
                Iterator<Map.Entry<Integer, FProcessInfo>> it2 = value.entrySet().iterator();
                while (it2.hasNext()) {
                    value2 = it2.next().getValue();
                }
            }
        }
        return value2;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final I1I m1142Ooo(int i7) {
        I1I i1i = null;
        if (i7 >= 0) {
            for (int i8 = 0; i8 < f1110Oo.size(); i8++) {
                if (f1110Oo.get(i8).f1126O8oO888 == i7) {
                    i1i = f1110Oo.get(i8);
                }
            }
            return i1i;
        }
        for (int size = f1110Oo.size() - 1; size >= 0; size--) {
            if (!f1110Oo.get(size).f1129o0o0.m1154O8oO888()) {
                return f1110Oo.get(size);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final int m1144o0o0(int i7) {
        if (f1110Oo.get(0) == null) {
            return -1;
        }
        try {
            LlLLL.m695O8("FCentralManagerService", "FAN:VS:[onBind][resetCurrentVDIPProcess][_pid=0][001]");
            f1110Oo.get(0).f1127O8.onStationEvent(11002, i7, 0);
            return 0;
        } catch (RemoteException e7) {
            throw new RuntimeException(e7);
        }
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public final int m1147oO(int i7) {
        int i8;
        CopyOnWriteArrayList<I1I> copyOnWriteArrayList = f1110Oo;
        if (copyOnWriteArrayList == null) {
            return -1;
        }
        synchronized (copyOnWriteArrayList) {
            try {
                LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:unregStation][mStations.size=" + f1110Oo.size() + "][001]");
                for (I1I i1i : f1110Oo) {
                    if (i1i != null && (i8 = i1i.f1126O8oO888) != 0 && (i8 == i7 || i7 < 0)) {
                        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:unregStation][mStations.size=" + f1110Oo.size() + ",mpid==" + i1i.f1126O8oO888 + "][002]");
                        m1127O8oO888(i1i);
                        f1110Oo.remove(i1i);
                    }
                }
                LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:unregStation][mStations.size=" + f1110Oo.size() + "][003]");
            } catch (Throwable th) {
                throw th;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public int m1136O8(boolean z6) {
        int iM1123O8oO888;
        synchronized (this.f1113OO8) {
            try {
                String strOo0 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().Oo0();
                iM1123O8oO888 = -1;
                if (z6) {
                    LlLLL.m695O8("FCentralManagerService", "FAN:VS:[killAllProcess:destoryCurrentVDIPProcess][packagename=" + strOo0 + "][000]");
                    synchronized (this.f111800oOOo) {
                        if (strOo0 != null) {
                            try {
                                if (strOo0.length() > 0) {
                                    com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m233oO();
                                    iM1123O8oO888 = 0;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (m1150o0O0O() > 0) {
                            LlLLL.m695O8("FCentralManagerService", "FAN:VS:[killAllProcess:destoryCurrentVDIPProcess][getVDIPProcessCount=" + m1150o0O0O() + "][001]");
                            for (Map.Entry<String, Map<Integer, FProcessInfo>> entry : this.f1119O.entrySet()) {
                                entry.getKey();
                                if (entry.getValue() != null && entry.getKey() != null) {
                                    com.carbit.carbox.CBCore.p.ILil.Oo0().m420O8oO888(entry.getKey());
                                }
                            }
                        }
                        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[killAllProcess:destoryCurrentVDIPProcess][getVDIPProcessCount=" + m1150o0O0O() + "][002]");
                    }
                } else {
                    while (strOo0 != null && strOo0.length() > 0) {
                        FProcessInfo fProcessInfoM1138O8 = m1138O8(strOo0);
                        if (com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m219O8oO888(strOo0, com.carbit.carbox.CBCore.a.IL1Iii.Oo()) != null && com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m219O8oO888(strOo0, com.carbit.carbox.CBCore.a.IL1Iii.Oo()).size() > 0) {
                            iM1123O8oO888 = m1123O8oO888(1, 1, strOo0, fProcessInfoM1138O8);
                        }
                        strOo0 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().Oo0();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iM1123O8oO888;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m1143Ooo(boolean z6) {
        LlLLL.m693O8oO888("FCentralManagerService", "initVDIPInfo: _isdeepclean=" + z6);
        m113400oOOo();
        this.f1123oO = -1;
        this.f1112O8oO888 = null;
        this.Oo0 = null;
        this.f1117oo0OOO8 = 0;
        if (z6) {
            this.f1121Ooo = null;
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final int m1140Ooo(FProcessInfo fProcessInfo) {
        LlLLL.m693O8oO888("FCentralManagerService", "releaseFProcessInfo: " + fProcessInfo);
        return -1;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int m1126O8oO888(FProcessInfo fProcessInfo, int i7) {
        int i8;
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[addVDIPProcessInfo][mPackageName=" + fProcessInfo.m992O8oO888() + ",processname=" + fProcessInfo.m995O8() + ",pid=" + fProcessInfo.m997Ooo() + "][000]");
        if (this.f1119O == null || !m1133O8oO888(fProcessInfo)) {
            i8 = -1;
        } else {
            Map<Integer, FProcessInfo> mapM1149oO = m1149oO(fProcessInfo.m992O8oO888());
            if (mapM1149oO == null) {
                LlLLL.m695O8("FCentralManagerService", "FAN:VS:[addVDIPProcessInfo][mPackageName=" + fProcessInfo.m992O8oO888() + "][001]");
            } else {
                FProcessInfo fProcessInfoM1145o0o0 = m1145o0o0(fProcessInfo.m995O8());
                if (mapM1149oO.size() == 0) {
                    fProcessInfo.m993O8oO888(i7);
                }
                if (fProcessInfoM1145o0o0 == null) {
                    mapM1149oO.put(Integer.valueOf(fProcessInfo.m997Ooo()), fProcessInfo);
                    LlLLL.m695O8("FCentralManagerService", "FAN:VS:[addVDIPProcessInfo][fProcessInfoMap.size=" + mapM1149oO.size() + "][002]");
                    i8 = 0;
                } else if (m1133O8oO888(fProcessInfoM1145o0o0) && fProcessInfoM1145o0o0.m997Ooo() < fProcessInfo.m997Ooo()) {
                    LlLLL.m695O8("FCentralManagerService", "FAN:VS:[addVDIPProcessInfo][fProcessInfo.getPid()=" + fProcessInfoM1145o0o0.m997Ooo() + "][003]");
                    m1122O8oO888(fProcessInfoM1145o0o0.m997Ooo());
                    mapM1149oO.put(Integer.valueOf(fProcessInfo.m997Ooo()), fProcessInfo);
                }
            }
            i8 = -1;
        }
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[addVDIPProcessInfo][ret=" + i8 + "][004e]");
        return i8;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int m1128O8oO888(String str) {
        int i7;
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[addVDIPProcessPKgName][_pkgname=" + str + "][001]");
        if (str != null) {
            Map<Integer, FProcessInfo> map = this.f1119O.get(str);
            if (map != null) {
                m1129O8oO888(map);
                LlLLL.m695O8("FCentralManagerService", "FAN:VS:[addVDIPProcessPKgName][_pkgname=" + str + "][002]");
            }
            this.f1119O.put(str, new HashMap());
            i7 = 0;
        } else {
            i7 = -1;
        }
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[addVDIPProcessPKgName][getVDIPProcessCount=" + m1150o0O0O() + "][004e]");
        return i7;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m1132O8oO888(boolean z6) {
        LlLLL.m693O8oO888("FCentralManagerService", "changeIsProcessDestory: mIsDestory=" + this.f1125 + " ,isDestory=" + z6);
        this.f1125 = z6;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int m1125O8oO888(int i7, String str, FProcessInfo fProcessInfo) {
        String str2 = null;
        if (!this.Oo.tryLock()) {
            LlLLL.m695O8("FCentralManagerService", "FAN:VS:[checkCurrentVDIPProcessInner:destoryCurrentVDIPProcess][strPackageName=" + ((String) null) + ",mProcessInfo=" + fProcessInfo + "][003]");
            return -1;
        }
        try {
            if (m1150o0O0O() > 0) {
                if (fProcessInfo == null && str == null) {
                    LlLLL.m695O8("FCentralManagerService", "FAN:VS:[checkCurrentVDIPProcessInner:destoryCurrentVDIPProcess][001]");
                    m1143Ooo(true);
                } else {
                    LlLLL.m695O8("FCentralManagerService", "FAN:VS:[checkCurrentVDIPProcessInner:destoryCurrentVDIPProcess][001-001]");
                    if (fProcessInfo != null) {
                        str = fProcessInfo.m992O8oO888();
                    }
                    m1143Ooo(false);
                    str2 = str;
                }
                LlLLL.m695O8("FCentralManagerService", "FAN:VS:[checkCurrentVDIPProcessInner:destoryCurrentVDIPProcess][strPackageName=" + str2 + ",mProcessInfo=" + fProcessInfo + "][002]");
                if (str2 != null) {
                    if (m1138O8(str2) != null) {
                        m1141Ooo(str2);
                    }
                    m1124O8oO888(i7, str2);
                } else if (m1150o0O0O() > 0) {
                    synchronized (this.f1119O) {
                        try {
                            for (Map.Entry<String, Map<Integer, FProcessInfo>> entry : this.f1119O.entrySet()) {
                                entry.getKey();
                                m1124O8oO888(i7, entry.getKey());
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    m1139Ooo();
                }
            } else {
                com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m233oO();
            }
            this.Oo.unlock();
            return -1;
        } catch (Throwable th2) {
            this.Oo.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final boolean m1133O8oO888(FProcessInfo fProcessInfo) {
        return (fProcessInfo == null || fProcessInfo.m995O8() == null || fProcessInfo.m992O8oO888() == null || fProcessInfo.m997Ooo() <= 0) ? false : true;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int m1122O8oO888(int i7) {
        LlLLL.m693O8oO888("FCentralManagerService", "delVDIPProcessInfoByPid: _pid=" + i7);
        ConcurrentHashMap<String, Map<Integer, FProcessInfo>> concurrentHashMap = this.f1119O;
        if (concurrentHashMap == null) {
            return -1;
        }
        for (Map.Entry<String, Map<Integer, FProcessInfo>> entry : concurrentHashMap.entrySet()) {
            entry.getKey();
            if (entry.getValue() != null) {
                for (Map.Entry<Integer, FProcessInfo> entry2 : entry.getValue().entrySet()) {
                    if (entry2.getKey().intValue() == i7) {
                        m1140Ooo(entry2.getValue());
                        entry.getValue().remove(entry2.getKey());
                        entry.getValue().size();
                        break;
                    }
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int m1124O8oO888(int i7, String str) {
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:destoryCurrentVDIPProcess][000]");
        synchronized (this.f111800oOOo) {
            if (str != null) {
                LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:destoryCurrentVDIPProcess][getPackageNameByPid=" + com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m219O8oO888(str, com.carbit.carbox.CBCore.a.IL1Iii.Oo()).size() + "][002-001]");
                m1132O8oO888(true);
                int i8 = 0;
                while (i8 < i7 && com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m219O8oO888(str, com.carbit.carbox.CBCore.a.IL1Iii.Oo()).size() > 0) {
                    LlLLL.m695O8("FCentralManagerService", "FAN:VS:[destoryCurrentVDIPProcess][Count=" + com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m219O8oO888(str, com.carbit.carbox.CBCore.a.IL1Iii.Oo()).size() + "][002-002]");
                    com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m222O8oO888(str);
                    i8++;
                    try {
                        Thread.sleep(500L);
                    } catch (InterruptedException e7) {
                        throw new RuntimeException(e7);
                    }
                }
            } else {
                m1132O8oO888(true);
                com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m233oO();
            }
        }
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:destoryCurrentVDIPProcessInner][getPackageNameByPid=" + com.carbit.carboxcore.IL1Iii.Oo0().m422O8(com.carbit.carbox.CBCore.a.IL1Iii.Oo()) + "][004e]");
        return -1;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int m1123O8oO888(int i7, int i8, String str, FProcessInfo fProcessInfo) {
        LlLLL.m693O8oO888("FCentralManagerService", "destoryCurrentVDIPProcessInnerWarp: _packagename=" + str);
        if (i8 == 1) {
            synchronized (this.f1115Oo8ooOo) {
                m1125O8oO888(i7, str, fProcessInfo);
            }
            return 0;
        }
        if (i8 != 2 || this.f1116o0o8 != null) {
            return -1;
        }
        Thread thread = new Thread(new IL1Iii(fProcessInfo, i7, str));
        this.f1116o0o8 = thread;
        thread.setDaemon(true);
        this.f1116o0o8.start();
        return 0;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int m1129O8oO888(Map<Integer, FProcessInfo> map) {
        LlLLL.m693O8oO888("FCentralManagerService", "releaseFProcessInfoMap: " + map);
        if (map == null) {
            return -1;
        }
        if (map.size() > 0) {
            Iterator<Map.Entry<Integer, FProcessInfo>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                m1140Ooo(it.next().getValue());
            }
        }
        map.clear();
        return 0;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int m1127O8oO888(I1I i1i) {
        if (i1i == null) {
            return -1;
        }
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[releaseStationInfo][mStations.size=" + f1110Oo.size() + ",mpid==" + i1i.f1126O8oO888 + "][001]");
        i1i.f1129o0o0.m1153O8oO888(true);
        i1i.f1127O8 = null;
        i1i.f1129o0o0 = null;
        i1i.f1126O8oO888 = 0;
        return 0;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m1131O8oO888(boolean z6, FProcessInfo fProcessInfo) throws RemoteException {
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:resetCurrentVDIPProcess][000]");
        synchronized (this.f111800oOOo) {
            try {
                LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:resetCurrentVDIPProcess][001]");
                if (!this.f1125 && fProcessInfo != null && fProcessInfo.m992O8oO888() != null) {
                    String strM992O8oO888 = fProcessInfo.m992O8oO888();
                    LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:resetCurrentVDIPProcess][002]");
                    m1136O8(true);
                    m1143Ooo(false);
                    m1139Ooo();
                    if (z6) {
                        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:resetCurrentVDIPProcess][mPackageName=" + strM992O8oO888 + "][003-001]");
                        com.carbit.carboxcore.IL1Iii.m801O8().m825Ooo(strM992O8oO888, 0, 0);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        LlLLL.m695O8("FCentralManagerService", "FAN:VS:[getLaunchActivityItem:resetCurrentVDIPProcess][mIsDestory=" + this.f1125 + "][004e]");
        return -1;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m1130O8oO888(boolean z6, int i7) {
        LlLLL.Oo0("FCentralManagerService", "resetVDIPSystemWarp: _isforce=" + z6 + " ,_actiontype=" + i7);
        m1132O8oO888(true);
        if (i7 == 1) {
            LlLLL.m695O8("FCentralManagerService", "FAN:VS:[killAllProcess:destoryCurrentVDIPProcess][packagename=0][000-000]");
            return m1136O8(z6);
        }
        if (i7 != 2) {
            return -1;
        }
        Thread thread = new Thread(new ILil(z6));
        thread.setDaemon(true);
        thread.start();
        return 0;
    }
}
