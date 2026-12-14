package com.carbit.carbox.CBCore.f;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Process;
import android.os.RemoteException;
import com.carbit.carbox.CBCore.p.L11I;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.x.iILLL1;
import com.carbit.carbox.CBCore.y.lLi1LL;
import com.carbit.carboxcore.core.IBActivityThread;
import com.carbit.carboxcore.core.system.user.BUserHandle;
import com.carbit.carboxcore.entity.AppConfig;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii implements ILil {

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static final IL1Iii f310o0o0 = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Map<Integer, Map<String, I1I>> f311O8oO888 = new HashMap();

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final List<I1I> f313Ooo = new ArrayList();

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final Object f312O8 = new Object();

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.f.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C0032IL1Iii implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ I1I f314O8oO888;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public final /* synthetic */ IBinder f316Ooo;

        public C0032IL1Iii(I1I i1i, IBinder iBinder) {
            this.f314O8oO888 = i1i;
            this.f316Ooo = iBinder;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            LlLLL.m697Ooo("BProcessManagerService", "App Died: " + this.f314O8oO888.f305Ooo);
            this.f316Ooo.unlinkToDeath(this, 0);
            IL1Iii.this.m232o0o0(this.f314O8oO888);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m221O8oO888(I1I i1i, IBinder iBinder) {
        IBActivityThread iBActivityThreadAsInterface = IBActivityThread.Stub.asInterface(iBinder);
        if (iBActivityThreadAsInterface == null) {
            m224O8(i1i);
            return;
        }
        try {
            iBinder.linkToDeath(new C0032IL1Iii(i1i, iBinder), 0);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
        i1i.f304O8 = iBActivityThreadAsInterface;
        try {
            i1i.f306o0o0 = com.carbit.carbox.CBCore.y.I1I.m745O8oO888(iBActivityThreadAsInterface.getActivityThread());
        } catch (RemoteException e8) {
            e8.printStackTrace();
        }
        i1i.f300O80Oo0O.open();
    }

    public String Oo0() {
        String key;
        synchronized (this.f311O8oO888) {
            try {
                Iterator<Map.Entry<Integer, Map<String, I1I>>> it = this.f311O8oO888.entrySet().iterator();
                key = null;
                while (it.hasNext()) {
                    Iterator<Map.Entry<String, I1I>> it2 = it.next().getValue().entrySet().iterator();
                    while (it2.hasNext()) {
                        key = it2.next().getKey();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return key;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final Set<Integer> m223O8() {
        HashSet hashSet = new HashSet();
        for (int i7 = 0; i7 < this.f313Ooo.size(); i7++) {
            I1I i1i = this.f313Ooo.get(i7);
            if (i1i != null) {
                hashSet.add(Integer.valueOf(i1i.f308o0O0O));
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public int m227Ooo(I1I i1i, IBinder iBinder) {
        if (i1i != null && iBinder != null) {
            try {
                if (L11I.m457oo0OOO8().m490O8oO888(m210O8oO888(com.carbit.carboxcore.IL1Iii.m79800oOOo(), com.carbit.carbox.CBCore.v.IL1Iii.m646Ooo(i1i.f308o0O0O)), i1i.m209Ooo(), i1i.f305Ooo)) {
                    LlLLL.m695O8("BProcessManagerService", "FAN:VS:[checkSysEnv][001]");
                    try {
                        IBActivityThread.Stub.asInterface(iBinder).releaseSystemHook();
                        String str = i1i.f305Ooo;
                        if (str == null || !str.equals(i1i.m209Ooo())) {
                            m224O8(i1i);
                        } else {
                            LlLLL.m697Ooo("BProcessManagerService", "FAN:VS:[onBind][ERR][checkSysEnv][pkgName=" + i1i.f305Ooo + "][002]");
                            L11I.m457oo0OOO8().m516Ooo(Binder.getCallingPid(), Binder.getCallingPid());
                        }
                        return 0;
                    } catch (RemoteException e7) {
                        throw new RuntimeException(e7);
                    }
                }
            } catch (RemoteException e8) {
                throw new RuntimeException(e8);
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final int m231o0o0() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) com.carbit.carboxcore.IL1Iii.m79800oOOo().getSystemService(EasyDriveProp.ACTIVITY)).getRunningAppProcesses();
        HashSet hashSet = new HashSet();
        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
        while (it.hasNext()) {
            hashSet.add(Integer.valueOf(m228Ooo(it.next().processName)));
        }
        Set<Integer> setM223O8 = m223O8();
        for (int i7 = 0; i7 < 50; i7++) {
            if (!hashSet.contains(Integer.valueOf(i7)) && (setM223O8 == null || !setM223O8.contains(Integer.valueOf(i7)))) {
                return i7;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public void m233oO() {
        synchronized (this.f312O8) {
            synchronized (this.f313Ooo) {
                try {
                    LlLLL.m695O8("BProcessManagerService", "FAN:VS:[killAllProcess:destoryCurrentVDIPProcess][mPidsSelfLocked.size()=" + this.f313Ooo.size() + "][000]");
                    new ArrayList(this.f313Ooo);
                    for (I1I i1i : this.f313Ooo) {
                        LlLLL.m695O8("BProcessManagerService", "FAN:VS:[killAllProcess:destoryCurrentVDIPProcess][processRecord=" + i1i + "][001]");
                        m224O8(i1i);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        LlLLL.m695O8("BProcessManagerService", "FAN:VS:[killAllProcess:destoryCurrentVDIPProcess][mPidsSelfLocked.size()=" + this.f313Ooo.size() + "][004e]");
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m212O8oO888(I1I i1i) {
        try {
            iILLL1.m716O8oO888(i1i.f305Ooo.getBytes(), new File(com.carbit.carbox.CBCore.e.ILil.m180Ooo(i1i.f308o0O0O), "cmdline"));
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static IL1Iii m213Ooo() {
        return f310o0o0;
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static void m214oO(I1I i1i) {
        iILLL1.m711O8oO888(com.carbit.carbox.CBCore.e.ILil.m180Ooo(i1i.f308o0O0O));
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public void m224O8(I1I i1i) {
        LlLLL.m699o0o0("BProcessManagerService", "killProcess: " + i1i);
        if (i1i.Oo0 > 0) {
            LlLLL.m693O8oO888("BProcessManagerService", "Process.killProcess: " + i1i.f305Ooo + ", pid: " + i1i.Oo0);
            Process.killProcess(i1i.Oo0);
            return;
        }
        try {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) com.carbit.carboxcore.IL1Iii.m79800oOOo().getSystemService(EasyDriveProp.ACTIVITY)).getRunningAppProcesses()) {
                int iM228Ooo = m228Ooo(runningAppProcessInfo.processName);
                if (iM228Ooo != -1 && i1i.f308o0O0O == iM228Ooo) {
                    LlLLL.m693O8oO888("BProcessManagerService", "Process.killProcess: " + i1i.f305Ooo + ", pid: " + runningAppProcessInfo.pid + ", bPID: " + iM228Ooo);
                    Process.killProcess(runningAppProcessInfo.pid);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public void m232o0o0(I1I i1i) {
        LlLLL.m697Ooo("BProcessManagerService", "onProcessDie: " + i1i);
        synchronized (this.f312O8) {
            try {
                m224O8(i1i);
                Map<String, I1I> map = this.f311O8oO888.get(Integer.valueOf(i1i.f303O));
                if (map != null) {
                    map.remove(i1i.f305Ooo);
                    if (map.isEmpty()) {
                        this.f311O8oO888.remove(Integer.valueOf(i1i.f303O));
                    }
                }
                this.f313Ooo.remove(i1i);
                m214oO(i1i);
                com.carbit.carboxcore.core.system.notification.IL1Iii.m946Ooo().m953O8oO888(i1i.m209Ooo(), i1i.f299OO8);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public I1I m216O8oO888(int i7) {
        synchronized (this.f313Ooo) {
            try {
                for (I1I i1i : this.f313Ooo) {
                    if (i1i.Oo0 == i7) {
                        return i1i;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public int m225Ooo(int i7) {
        I1I i1iM216O8oO888 = m216O8oO888(i7);
        if (i1iM216O8oO888 == null) {
            return 0;
        }
        return i1iM216O8oO888.f299OO8;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public I1I m217O8oO888(String str, String str2, int i7) {
        synchronized (this.f311O8oO888) {
            try {
                Map<String, I1I> map = this.f311O8oO888.get(Integer.valueOf(BUserHandle.m1187O8oO888(i7, com.carbit.carboxcore.core.system.pm.ILil.m1100Ooo().m1102O8oO888(str))));
                if (map == null) {
                    return null;
                }
                return map.get(str2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final int m226Ooo(I1I i1i) {
        LlLLL.m693O8oO888("BProcessManagerService", "initAppProcessL: " + i1i.f305Ooo + " with: " + i1i.m208O8());
        try {
            if (L11I.m457oo0OOO8().m502o0o8()) {
                return -1;
            }
        } catch (RemoteException unused) {
        }
        AppConfig appConfigM207O8oO888 = i1i.m207O8oO888();
        Bundle bundle = new Bundle();
        bundle.putParcelable("CarBox_client_config", appConfigM207O8oO888);
        Bundle bundleM792O8oO888 = com.carbit.carbox.CBCore.z.IL1Iii.m792O8oO888(i1i.m208O8(), "_cAr_b_oX_|_init_process_", null, bundle);
        if (bundleM792O8oO888 == null) {
            LlLLL.m697Ooo("BProcessManagerService", "initAppProcessL: null init");
            return -1;
        }
        IBinder iBinderM786O8oO888 = lLi1LL.m786O8oO888(bundleM792O8oO888, "_cAr_b_oX_|_client_");
        LlLLL.m695O8("BProcessManagerService", "FAN:VS:[createVirtualDisplay:initAppProcessL][appThread=" + iBinderM786O8oO888 + "][002]");
        if (iBinderM786O8oO888 == null || !iBinderM786O8oO888.isBinderAlive()) {
            return -1;
        }
        m221O8oO888(i1i, iBinderM786O8oO888);
        m212O8oO888(i1i);
        return m227Ooo(i1i, iBinderM786O8oO888) == 0 ? 1 : 0;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m215O8oO888(int i7, String str) {
        I1I i1iM216O8oO888 = m216O8oO888(i7);
        return i1iM216O8oO888 == null ? com.carbit.carboxcore.core.system.pm.ILil.m1100Ooo().m1102O8oO888(str) : BUserHandle.m1186O8oO888(i1iM216O8oO888.f303O);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m229Ooo(String str, int i7) {
        synchronized (this.f312O8) {
            try {
                int iM1187O8oO888 = BUserHandle.m1187O8oO888(i7, com.carbit.carboxcore.core.system.pm.ILil.m1100Ooo().m1102O8oO888(str));
                Map<String, I1I> map = this.f311O8oO888.get(Integer.valueOf(iM1187O8oO888));
                LlLLL.m695O8("BProcessManagerService", "FAN:VS:[destoryCurrentVDIPProcess:killPackageAsUser][mProcessMap.size()=" + this.f311O8oO888.size() + "][000]");
                if (map == null) {
                    return;
                }
                LlLLL.m695O8("BProcessManagerService", "FAN:VS:[destoryCurrentVDIPProcess:killPackageAsUser][packageName=" + str + ",process.size=" + map.size() + "][001]");
                for (I1I i1i : map.values()) {
                    m224O8(i1i);
                    this.f313Ooo.remove(i1i);
                }
                this.f311O8oO888.remove(Integer.valueOf(iM1187O8oO888));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public List<I1I> m219O8oO888(String str, int i7) {
        synchronized (this.f311O8oO888) {
            try {
                Map<String, I1I> map = this.f311O8oO888.get(Integer.valueOf(BUserHandle.m1187O8oO888(i7, com.carbit.carboxcore.core.system.pm.ILil.m1100Ooo().m1102O8oO888(str))));
                if (map == null) {
                    return new ArrayList();
                }
                return new ArrayList(map.values());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final int m228Ooo(String str) {
        if (str == null) {
            return -1;
        }
        String str2 = com.carbit.carboxcore.IL1Iii.Oo() + ":p";
        if (str.startsWith(str2)) {
            try {
                return Integer.parseInt(str.substring(str2.length()));
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static int m210O8oO888(Context context, String str) {
        try {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService(EasyDriveProp.ACTIVITY)).getRunningAppProcesses()) {
                if (runningAppProcessInfo.processName.equals(str)) {
                    return runningAppProcessInfo.pid;
                }
            }
            return -1;
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m230Ooo(String str, String str2, int i7) {
        synchronized (this.f312O8) {
            try {
                int callingPid = Binder.getCallingPid();
                I1I i1iM216O8oO888 = m216O8oO888(callingPid);
                if (i1iM216O8oO888 != null) {
                    m224O8(i1iM216O8oO888);
                }
                m218O8oO888(str, str2, i7, m228Ooo(m211O8oO888(com.carbit.carboxcore.IL1Iii.m79800oOOo(), callingPid)), callingPid);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static String m211O8oO888(Context context, int i7) {
        String str;
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService(EasyDriveProp.ACTIVITY)).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == i7) {
                str = runningAppProcessInfo.processName;
                if (str != null) {
                    return str;
                }
                throw new RuntimeException("processName = null");
            }
        }
        str = null;
        if (str != null) {
            return str;
        }
        throw new RuntimeException("processName = null");
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m222O8oO888(String str) {
        LlLLL.m693O8oO888("BProcessManagerService", "killAllByPackageName: " + str);
        synchronized (this.f312O8) {
            synchronized (this.f313Ooo) {
                try {
                    ArrayList arrayList = new ArrayList(this.f313Ooo);
                    int iM1102O8oO888 = com.carbit.carboxcore.core.system.pm.ILil.m1100Ooo().m1102O8oO888(str);
                    for (I1I i1i : this.f313Ooo) {
                        if (iM1102O8oO888 == BUserHandle.m1186O8oO888(i1i.f303O)) {
                            this.f311O8oO888.remove(Integer.valueOf(i1i.f303O));
                            m224O8(i1i);
                            arrayList.remove(i1i);
                        }
                    }
                    this.f313Ooo.clear();
                    this.f313Ooo.addAll(arrayList);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public I1I m218O8oO888(String str, String str2, int i7, int i8, int i9) {
        LlLLL.m693O8oO888("BProcessManagerService", "startProcessLocked: packageName=" + str + ", processName=" + str2 + " ,bPID=" + i8 + " ,callingPid=" + i9);
        try {
            I1I i1i = null;
            if (L11I.m457oo0OOO8().m502o0o8()) {
                LlLLL.m695O8("BProcessManagerService", "FAN:VS:[startProcessLocked][processName=" + str2 + "][001]");
                return null;
            }
            ApplicationInfo applicationInfo = com.carbit.carboxcore.core.system.pm.ILil.m1100Ooo().getApplicationInfo(0, str, 0, i7);
            if (applicationInfo == null) {
                return null;
            }
            int iM1187O8oO888 = BUserHandle.m1187O8oO888(i7, com.carbit.carboxcore.core.system.pm.ILil.m1100Ooo().m1102O8oO888(str));
            synchronized (this.f312O8) {
                try {
                    Map<String, I1I> map = this.f311O8oO888.get(Integer.valueOf(iM1187O8oO888));
                    if (map == null) {
                        map = new HashMap<>();
                    }
                    if (i8 == -1) {
                        I1I i1i2 = map.get(str2);
                        if (i1i2 != null) {
                            LlLLL.m695O8("BProcessManagerService", "FAN:VS:[startProcessLocked][processName=" + str2 + "][002]");
                            i1i2.f300O80Oo0O.block();
                            LlLLL.m695O8("BProcessManagerService", "FAN:VS:[startProcessLocked][app=" + i1i2 + "][002-001]");
                            if (m227Ooo(i1i2, i1i2.f304O8.asBinder()) == 0) {
                                LlLLL.m695O8("BProcessManagerService", "FAN:VS:[startProcessLocked][app=" + i1i2 + "][002-002]");
                                return null;
                            }
                            IBActivityThread iBActivityThread = i1i2.f304O8;
                            if (iBActivityThread != null && iBActivityThread.asBinder().pingBinder() && i1i2.f304O8.asBinder().isBinderAlive()) {
                                return i1i2;
                            }
                        }
                        i8 = m231o0o0();
                        LlLLL.m693O8oO888("BProcessManagerService", "startProcessLocked() bUid = " + iM1187O8oO888 + ", bPid = " + i8 + ", processName = " + str2);
                    }
                    if (i8 == -1) {
                        throw new RuntimeException("No processes available");
                    }
                    I1I i1i3 = new I1I(applicationInfo, str2);
                    i1i3.f307oO = Process.myUid();
                    i1i3.f308o0O0O = i8;
                    i1i3.f303O = com.carbit.carboxcore.core.system.pm.ILil.m1100Ooo().m1102O8oO888(str);
                    i1i3.f309 = m215O8oO888(i9, str);
                    i1i3.f30200oOOo = i9;
                    i1i3.f299OO8 = i7;
                    map.put(str2, i1i3);
                    this.f313Ooo.add(i1i3);
                    synchronized (this.f311O8oO888) {
                        this.f311O8oO888.put(Integer.valueOf(iM1187O8oO888), map);
                    }
                    int iM226Ooo = m226Ooo(i1i3);
                    if (iM226Ooo == 0) {
                        i1i3.Oo0 = m210O8oO888(com.carbit.carboxcore.IL1Iii.m79800oOOo(), com.carbit.carbox.CBCore.v.IL1Iii.m646Ooo(i1i3.f308o0O0O));
                        LlLLL.m697Ooo("BProcessManagerService", "startProcessLocked() success " + i1i3);
                        i1i = i1i3;
                    } else {
                        LlLLL.m697Ooo("BProcessManagerService", "startProcessLocked() fail " + i1i3);
                        if (iM226Ooo < 0) {
                            map.remove(str2);
                            this.f313Ooo.remove(i1i3);
                        }
                    }
                    LlLLL.m697Ooo("BProcessManagerService", "startProcessLocked() app " + i1i + "[004e]");
                    return i1i;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (RemoteException e7) {
            throw new RuntimeException(e7);
        }
    }

    @Override // com.carbit.carbox.CBCore.f.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void mo220O8oO888() {
        iILLL1.m711O8oO888(com.carbit.carbox.CBCore.e.ILil.m183o0o0());
    }
}
