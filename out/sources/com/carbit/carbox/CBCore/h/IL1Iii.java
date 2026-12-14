package com.carbit.carbox.CBCore.h;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import com.carbit.carbox.CBCore.h.IL1Iii;
import com.carbit.carbox.CBCore.w.IL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.core.IEmpty;
import com.carbit.carboxcore.entity.UnbindRecord;
import com.carbit.carboxcore.entity.am.RunningServiceInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi"})
public class IL1Iii {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Map<Intent.FilterComparison, I1I> f400O8oO888 = new HashMap();

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final Map<IBinder, I1I> f402Ooo = new HashMap();

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final Map<IBinder, ILil> f401O8 = new HashMap();

    public static class I1I extends IEmpty.Stub {

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public boolean f404O8;

        /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
        public ServiceInfo f406o0o0;

        /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
        public Intent f407oO;

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final AtomicInteger f403O8oO888 = new AtomicInteger(1);

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public final AtomicInteger f405Ooo = new AtomicInteger(0);

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public void m290Ooo() {
            this.f405Ooo.incrementAndGet();
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public void m289O8oO888() {
            this.f403O8oO888.getAndIncrement();
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.h.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C0033IL1Iii implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ IBinder f408O8oO888;

        public C0033IL1Iii(IBinder iBinder) {
            this.f408O8oO888 = iBinder;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            this.f408O8oO888.unlinkToDeath(this, 0);
            IL1Iii.this.f401O8.remove(this.f408O8oO888);
        }
    }

    public static class ILil {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public Intent f410O8oO888;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public void m276O8(Intent intent) {
        if (intent == null) {
            return;
        }
        Intent intent2 = IL.m656O8oO888(intent).f831O8oO888;
        if (intent2 != null) {
            intent = intent2;
        }
        I1I i1iRemove = this.f400O8oO888.remove(new Intent.FilterComparison(intent));
        if (i1iRemove != null) {
            this.f402Ooo.remove(i1iRemove);
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final I1I m278Ooo(Intent intent) {
        I1I i1iM270O8oO888 = m270O8oO888(intent);
        if (i1iM270O8oO888 != null) {
            return i1iM270O8oO888;
        }
        I1I i1i = new I1I();
        i1i.f407oO = intent;
        this.f400O8oO888.put(new Intent.FilterComparison(intent), i1i);
        this.f402Ooo.put(i1i, i1i);
        return i1i;
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public UnbindRecord m280o0o0(Intent intent) {
        if (intent == null) {
            return null;
        }
        IL ilM656O8oO888 = IL.m656O8oO888(intent);
        ComponentName component = ilM656O8oO888.f831O8oO888.getComponent();
        I1I i1iM270O8oO888 = m270O8oO888(ilM656O8oO888.f831O8oO888);
        if (i1iM270O8oO888 == null) {
            return null;
        }
        UnbindRecord unbindRecord = new UnbindRecord();
        unbindRecord.m1210O8oO888(component);
        unbindRecord.m1209O8oO888(i1iM270O8oO888.f405Ooo.get());
        unbindRecord.m1211Ooo(i1iM270O8oO888.f403O8oO888.get());
        return unbindRecord;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Intent m268O8oO888(Intent intent, IBinder iBinder, String str, int i7) {
        I1I i1iM278Ooo;
        ResolveInfo resolveInfoM277Ooo = m277Ooo(intent, str, i7);
        if (resolveInfoM277Ooo == null) {
            return intent;
        }
        ServiceInfo serviceInfo = resolveInfoM277Ooo.serviceInfo;
        com.carbit.carbox.CBCore.f.I1I i1iM218O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m218O8oO888(serviceInfo.packageName, serviceInfo.processName, i7, -1, Binder.getCallingPid());
        if (i1iM218O8oO888 == null) {
            throw new RuntimeException("Unable to create " + serviceInfo.name);
        }
        synchronized (this.f400O8oO888) {
            i1iM278Ooo = m278Ooo(intent);
            i1iM278Ooo.f406o0o0 = serviceInfo;
            if (iBinder != null && this.f401O8.get(iBinder) == null) {
                ILil iLil = new ILil();
                try {
                    iBinder.linkToDeath(new C0033IL1Iii(iBinder), 0);
                } catch (RemoteException e7) {
                    e7.printStackTrace();
                }
                iLil.f410O8oO888 = intent;
                this.f401O8.put(iBinder, iLil);
                i1iM278Ooo.m290Ooo();
            }
        }
        return m267O8oO888(intent, serviceInfo, i1iM218O8oO888, i1iM278Ooo);
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public int m275O8(Intent intent, String str, int i7) {
        synchronized (this.f400O8oO888) {
            try {
                I1I i1iM270O8oO888 = m270O8oO888(intent);
                if (i1iM270O8oO888 == null) {
                    return 0;
                }
                if (i1iM270O8oO888.f405Ooo.get() > 0) {
                    return 0;
                }
                i1iM270O8oO888.f403O8oO888.set(0);
                ResolveInfo resolveInfoM277Ooo = m277Ooo(intent, str, i7);
                if (resolveInfoM277Ooo == null) {
                    return 0;
                }
                ServiceInfo serviceInfo = resolveInfoM277Ooo.serviceInfo;
                com.carbit.carbox.CBCore.f.I1I i1iM217O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m217O8oO888(serviceInfo.packageName, serviceInfo.processName, i7);
                if (i1iM217O8oO888 == null) {
                    return 0;
                }
                try {
                    i1iM217O8oO888.f304O8.stopService(intent);
                } catch (RemoteException unused) {
                }
                return 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final ResolveInfo m277Ooo(Intent intent, String str, int i7) {
        return com.carbit.carboxcore.core.system.pm.ILil.m1100Ooo().resolveService(intent, 0, str, i7);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Intent m267O8oO888(Intent intent, ServiceInfo serviceInfo, com.carbit.carbox.CBCore.f.I1I i1i, I1I i1i2) {
        Intent intent2 = new Intent();
        intent2.setComponent(new ComponentName(com.carbit.carboxcore.IL1Iii.Oo(), com.carbit.carbox.CBCore.v.IL1Iii.m643O(i1i.f308o0O0O)));
        intent2.setAction(UUID.randomUUID().toString());
        IL.m657O8oO888(intent2, intent, serviceInfo, i1i2, i1i.f299OO8, i1i2.f403O8oO888.get(), i1i2.f404O8);
        return intent2;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m279Ooo(IBinder iBinder) {
        ILil iLil = this.f401O8.get(iBinder);
        if (iLil == null) {
            return;
        }
        m278Ooo(iLil.f410O8oO888).f405Ooo.decrementAndGet();
        this.f401O8.remove(iBinder);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final I1I m271O8oO888(IBinder iBinder) {
        return this.f402Ooo.get(iBinder);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final I1I m270O8oO888(Intent intent) {
        return this.f400O8oO888.get(new Intent.FilterComparison(intent));
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public RunningServiceInfo m272O8oO888(String str, int i7) {
        ActivityManager.RunningServiceInfo runningServiceInfo;
        List<ActivityManager.RunningServiceInfo> runningServices = ((ActivityManager) com.carbit.carboxcore.IL1Iii.m79800oOOo().getSystemService(EasyDriveProp.ACTIVITY)).getRunningServices(Integer.MAX_VALUE);
        HashMap map = new HashMap();
        for (ActivityManager.RunningServiceInfo runningServiceInfo2 : runningServices) {
            map.put(Integer.valueOf(runningServiceInfo2.pid), runningServiceInfo2);
        }
        RunningServiceInfo runningServiceInfo3 = new RunningServiceInfo();
        Iterator<I1I> it = this.f400O8oO888.values().iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = it.next().f406o0o0;
            com.carbit.carbox.CBCore.f.I1I i1iM217O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m217O8oO888(str, serviceInfo.processName, i7);
            if (i1iM217O8oO888 != null && (runningServiceInfo = (ActivityManager.RunningServiceInfo) map.get(Integer.valueOf(i1iM217O8oO888.Oo0))) != null) {
                runningServiceInfo.process = i1iM217O8oO888.f305Ooo;
                runningServiceInfo.service = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                runningServiceInfo3.f1190O8oO888.add(runningServiceInfo);
            }
        }
        return runningServiceInfo3;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static /* synthetic */ void m266O8oO888(boolean z6, Intent intent) {
        try {
            LlLLL.m693O8oO888("ActiveServices", "startService: requireForeground=" + z6 + " , " + intent);
            if (com.carbit.carboxcore.IL1Iii.m801O8().m815O8O08OOo() && z6) {
                com.carbit.carboxcore.IL1Iii.m79800oOOo().startForegroundService(intent);
            } else {
                com.carbit.carboxcore.IL1Iii.m79800oOOo().startService(intent);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public IBinder m269O8oO888(Intent intent, String str, int i7) {
        ResolveInfo resolveInfoM277Ooo = m277Ooo(intent, str, i7);
        if (resolveInfoM277Ooo == null) {
            return null;
        }
        com.carbit.carbox.CBCore.f.IL1Iii iL1IiiM213Ooo = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo();
        ServiceInfo serviceInfo = resolveInfoM277Ooo.serviceInfo;
        com.carbit.carbox.CBCore.f.I1I i1iM217O8oO888 = iL1IiiM213Ooo.m217O8oO888(serviceInfo.packageName, serviceInfo.processName, i7);
        if (i1iM217O8oO888 == null) {
            return null;
        }
        try {
            return i1iM217O8oO888.f304O8.peekService(intent);
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m273O8oO888(Intent intent, String str, int i7, final boolean z6) {
        ResolveInfo resolveInfoM277Ooo = m277Ooo(intent, str, i7);
        LlLLL.Oo0("ActiveServices", "startService: resolveInfo = " + resolveInfoM277Ooo);
        if (resolveInfoM277Ooo == null) {
            return;
        }
        ServiceInfo serviceInfo = resolveInfoM277Ooo.serviceInfo;
        com.carbit.carbox.CBCore.f.I1I i1iM218O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m218O8oO888(serviceInfo.packageName, serviceInfo.processName, i7, -1, Binder.getCallingPid());
        if (i1iM218O8oO888 == null) {
            throw new RuntimeException("Unable to create " + serviceInfo.name);
        }
        I1I i1iM278Ooo = m278Ooo(intent);
        i1iM278Ooo.f406o0o0 = serviceInfo;
        i1iM278Ooo.f404O8 = z6;
        i1iM278Ooo.m289O8oO888();
        final Intent intentM267O8oO888 = m267O8oO888(intent, serviceInfo, i1iM218O8oO888, i1iM278Ooo);
        new Thread(new Runnable() { // from class: f.b
            @Override // java.lang.Runnable
            public final void run() {
                IL1Iii.m266O8oO888(z6, intentM267O8oO888);
            }
        }).start();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m274O8oO888(IBinder iBinder, int i7) {
        I1I i1iM271O8oO888 = m271O8oO888(iBinder);
        if (i1iM271O8oO888 != null) {
            m275O8(i1iM271O8oO888.f407oO, null, i7);
        }
    }
}
