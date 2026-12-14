package com.carbit.carboxcore.core.system.am;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.carbit.carbox.CBCore.f.I1I;
import com.carbit.carbox.CBCore.h.IL;
import com.carbit.carbox.CBCore.h.IiL;
import com.carbit.carbox.CBCore.h.lLi1LL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.core.IBActivityThread;
import com.carbit.carboxcore.entity.AppConfig;
import com.carbit.carboxcore.entity.UnbindRecord;
import com.carbit.carboxcore.entity.am.PendingResultData;
import com.carbit.carboxcore.entity.am.ReceiverData;
import com.carbit.carboxcore.entity.am.RunningAppProcessInfo;
import com.carbit.carboxcore.entity.am.RunningServiceInfo;
import com.carbit.carboxcore.entity.am.RunningTaskInfo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii extends IBActivityManagerService.Stub implements com.carbit.carbox.CBCore.f.ILil {

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static final IL1Iii f1010o0o0 = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Map<Integer, IiL> f1011O8oO888 = new HashMap();

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public String f1012O8 = "";

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final IL f1013Ooo = IL.m294O8oO888(com.carbit.carboxcore.core.system.pm.ILil.m1100Ooo());

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static IL1Iii m915Ooo() {
        return f1010o0o0;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final IiL m916O8oO888(int i7) {
        synchronized (this.f1011O8oO888) {
            try {
                IiL iiL = this.f1011O8oO888.get(Integer.valueOf(i7));
                if (iiL != null) {
                    int i8 = iiL.f430o0o0;
                    if (i8 >= 0) {
                        iiL.f430o0o0 = i8 + 1;
                    }
                    return iiL;
                }
                IiL iiL2 = new IiL();
                iiL2.f430o0o0++;
                this.f1011O8oO888.put(Integer.valueOf(i7), iiL2);
                return iiL2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public IBinder acquireContentProviderClient(ProviderInfo providerInfo) {
        I1I i1iM218O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m218O8oO888(providerInfo.packageName, providerInfo.processName, com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m225Ooo(Binder.getCallingPid()), -1, Binder.getCallingPid());
        if (i1iM218O8oO888 != null) {
            try {
                return i1iM218O8oO888.f304O8.acquireContentProviderClient(providerInfo);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
        throw new RuntimeException("Unable to create process " + providerInfo.name);
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public Intent bindService(Intent intent, IBinder iBinder, String str, int i7) {
        Intent intentM268O8oO888;
        IiL iiLM916O8oO888 = m916O8oO888(i7);
        synchronized (iiLM916O8oO888.f427O8oO888) {
            intentM268O8oO888 = iiLM916O8oO888.f427O8oO888.m268O8oO888(intent, iBinder, str, i7);
        }
        return intentM268O8oO888;
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public void finishBroadcast(PendingResultData pendingResultData) {
        this.f1013Ooo.m297O8oO888(pendingResultData);
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public ComponentName getCallingActivity(IBinder iBinder, int i7) {
        ComponentName componentNameM245O8oO888;
        IiL iiLM916O8oO888 = m916O8oO888(i7);
        synchronized (iiLM916O8oO888.f429Ooo) {
            componentNameM245O8oO888 = iiLM916O8oO888.f429Ooo.m245O8oO888(iBinder, i7);
        }
        return componentNameM245O8oO888;
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public String getCallingPackage(IBinder iBinder, int i7) {
        String strM261Ooo;
        IiL iiLM916O8oO888 = m916O8oO888(i7);
        synchronized (iiLM916O8oO888.f429Ooo) {
            strM261Ooo = iiLM916O8oO888.f429Ooo.m261Ooo(iBinder, i7);
        }
        return strM261Ooo;
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public void getIntentSender(IBinder iBinder, String str, int i7, int i8) {
        IiL iiLM916O8oO888 = m916O8oO888(i8);
        synchronized (iiLM916O8oO888.f428O8) {
            lLi1LL lli1ll = new lLi1LL();
            lli1ll.f436O8oO888 = i7;
            lli1ll.f437Ooo = str;
            iiLM916O8oO888.f428O8.put(iBinder, lli1ll);
        }
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public String getPackageForIntentSender(IBinder iBinder, int i7) {
        IiL iiLM916O8oO888 = m916O8oO888(i7);
        synchronized (iiLM916O8oO888.f428O8) {
            try {
                lLi1LL lli1ll = iiLM916O8oO888.f428O8.get(iBinder);
                if (lli1ll == null) {
                    return null;
                }
                return lli1ll.f437Ooo;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public AppConfig getProcessWithPid(int i7) {
        I1I i1iM216O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m216O8oO888(i7);
        if (i1iM216O8oO888 != null) {
            return i1iM216O8oO888.m207O8oO888();
        }
        return null;
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub
    public RunningAppProcessInfo getRunningAppProcesses(String str, int i7) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) com.carbit.carboxcore.IL1Iii.m79800oOOo().getSystemService(EasyDriveProp.ACTIVITY)).getRunningAppProcesses();
        HashMap map = new HashMap();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            map.put(Integer.valueOf(runningAppProcessInfo.pid), runningAppProcessInfo);
        }
        List<I1I> listM219O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m219O8oO888(str, i7);
        RunningAppProcessInfo runningAppProcessInfo2 = new RunningAppProcessInfo();
        for (I1I i1i : listM219O8oO888) {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo3 = (ActivityManager.RunningAppProcessInfo) map.get(Integer.valueOf(i1i.Oo0));
            if (runningAppProcessInfo3 != null) {
                runningAppProcessInfo3.processName = i1i.f305Ooo;
                runningAppProcessInfo2.f1189O8oO888.add(runningAppProcessInfo3);
            }
        }
        return runningAppProcessInfo2;
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public RunningServiceInfo getRunningServices(String str, int i7) {
        return m916O8oO888(i7).f427O8oO888.m272O8oO888(str, i7);
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public int getSpaceLockerReferencedCount(int i7) throws RemoteException {
        int i8;
        synchronized (this.f1011O8oO888) {
            try {
                IiL iiL = this.f1011O8oO888.get(Integer.valueOf(i7));
                i8 = iiL != null ? iiL.f430o0o0 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i8;
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public String getStartingAppPkg() {
        return this.f1012O8;
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public RunningTaskInfo getTaskInfo(int i7, int i8) {
        RunningTaskInfo runningTaskInfoM260Ooo;
        IiL iiLM916O8oO888 = m916O8oO888(i8);
        synchronized (iiLM916O8oO888.f429Ooo) {
            runningTaskInfoM260Ooo = iiLM916O8oO888.f429Ooo.m260Ooo(i7);
        }
        return runningTaskInfoM260Ooo;
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public int getUidForIntentSender(IBinder iBinder, int i7) {
        IiL iiLM916O8oO888 = m916O8oO888(i7);
        synchronized (iiLM916O8oO888.f428O8) {
            try {
                lLi1LL lli1ll = iiLM916O8oO888.f428O8.get(iBinder);
                if (lli1ll == null) {
                    return -1;
                }
                return lli1ll.f436O8oO888;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public AppConfig initProcess(String str, String str2, int i7) {
        I1I i1iM218O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m218O8oO888(str, str2, i7, -1, Binder.getCallingPid());
        if (i1iM218O8oO888 == null) {
            return null;
        }
        return i1iM218O8oO888.m207O8oO888();
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public void killProcessByPackageName(String str) {
        com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m222O8oO888(str);
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public void onActivityCreated(int i7, IBinder iBinder, String str) {
        LlLLL.m693O8oO888("BActivityManagerService", "onActivityCreated: taskId=" + i7 + ", token=" + iBinder + ", activityToken=" + str);
        I1I i1iM216O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m216O8oO888(Binder.getCallingPid());
        if (i1iM216O8oO888 == null) {
            return;
        }
        IiL iiLM916O8oO888 = m916O8oO888(i1iM216O8oO888.f299OO8);
        synchronized (iiLM916O8oO888.f429Ooo) {
            iiLM916O8oO888.f429Ooo.m255O8oO888(i1iM216O8oO888, i7, iBinder, str);
        }
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public void onActivityDestroyed(IBinder iBinder) throws RemoteException {
        I1I i1iM216O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m216O8oO888(Binder.getCallingPid());
        if (i1iM216O8oO888 == null) {
            return;
        }
        IiL iiLM916O8oO888 = m916O8oO888(i1iM216O8oO888.f299OO8);
        synchronized (iiLM916O8oO888.f429Ooo) {
            iiLM916O8oO888.f429Ooo.m262Ooo(i1iM216O8oO888.f299OO8, iBinder);
        }
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public void onActivityNewIntent(IBinder iBinder, Intent intent) throws RemoteException {
        I1I i1iM216O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m216O8oO888(Binder.getCallingPid());
        if (i1iM216O8oO888 == null) {
            return;
        }
        IiL iiLM916O8oO888 = m916O8oO888(i1iM216O8oO888.f299OO8);
        synchronized (iiLM916O8oO888.f429Ooo) {
            iiLM916O8oO888.f429Ooo.m254O8oO888(i1iM216O8oO888.f299OO8, iBinder, intent);
        }
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public void onActivityResumed(IBinder iBinder) throws RemoteException {
        I1I i1iM216O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m216O8oO888(Binder.getCallingPid());
        if (i1iM216O8oO888 == null) {
            return;
        }
        IiL iiLM916O8oO888 = m916O8oO888(i1iM216O8oO888.f299OO8);
        synchronized (iiLM916O8oO888.f429Ooo) {
            iiLM916O8oO888.f429Ooo.m259O8(i1iM216O8oO888.f299OO8, iBinder);
        }
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public void onFinishActivity(IBinder iBinder) {
        I1I i1iM216O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m216O8oO888(Binder.getCallingPid());
        if (i1iM216O8oO888 == null) {
            return;
        }
        IiL iiLM916O8oO888 = m916O8oO888(i1iM216O8oO888.f299OO8);
        synchronized (iiLM916O8oO888.f429Ooo) {
            iiLM916O8oO888.f429Ooo.m264o0o0(i1iM216O8oO888.f299OO8, iBinder);
        }
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public void onServiceDestroy(Intent intent, int i7) {
        IiL iiLM916O8oO888 = m916O8oO888(i7);
        synchronized (iiLM916O8oO888.f427O8oO888) {
            iiLM916O8oO888.f427O8oO888.m276O8(intent);
        }
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public UnbindRecord onServiceUnbind(Intent intent, int i7) {
        UnbindRecord unbindRecordM280o0o0;
        IiL iiLM916O8oO888 = m916O8oO888(i7);
        synchronized (iiLM916O8oO888.f427O8oO888) {
            unbindRecordM280o0o0 = iiLM916O8oO888.f427O8oO888.m280o0o0(intent);
        }
        return unbindRecordM280o0o0;
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public IBinder peekService(Intent intent, String str, int i7) throws RemoteException {
        IBinder iBinderM269O8oO888;
        IiL iiLM916O8oO888 = m916O8oO888(i7);
        synchronized (iiLM916O8oO888.f427O8oO888) {
            iBinderM269O8oO888 = iiLM916O8oO888.f427O8oO888.m269O8oO888(intent, str, i7);
        }
        return iBinderM269O8oO888;
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public void restartProcess(String str, String str2, int i7) {
        com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m230Ooo(str, str2, i7);
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public void scheduleBroadcastReceiver(Intent intent, PendingResultData pendingResultData, int i7) throws RemoteException {
        List<ResolveInfo> listQueryBroadcastReceivers = com.carbit.carboxcore.core.system.pm.ILil.m1100Ooo().queryBroadcastReceivers(intent, 128, null, i7);
        if (listQueryBroadcastReceivers.isEmpty()) {
            pendingResultData.m1214O8oO888().finish();
            LlLLL.m693O8oO888("BActivityManagerService", "scheduleBroadcastReceiver empty");
            return;
        }
        this.f1013Ooo.m301Ooo(pendingResultData);
        for (ResolveInfo resolveInfo : listQueryBroadcastReceivers) {
            com.carbit.carbox.CBCore.f.IL1Iii iL1IiiM213Ooo = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo();
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            I1I i1iM217O8oO888 = iL1IiiM213Ooo.m217O8oO888(activityInfo.packageName, activityInfo.processName, i7);
            if (i1iM217O8oO888 != null) {
                ReceiverData receiverData = new ReceiverData();
                receiverData.f1186O8oO888 = intent;
                receiverData.f1188Ooo = resolveInfo.activityInfo;
                receiverData.f1187O8 = pendingResultData;
                IBActivityThread iBActivityThread = i1iM217O8oO888.f304O8;
                if (iBActivityThread != null) {
                    iBActivityThread.scheduleReceiver(receiverData);
                }
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public Intent sendBroadcast(Intent intent, String str, int i7) {
        for (ResolveInfo resolveInfo : com.carbit.carboxcore.core.system.pm.ILil.m1100Ooo().queryBroadcastReceivers(intent, 128, str, i7)) {
            com.carbit.carbox.CBCore.f.IL1Iii iL1IiiM213Ooo = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo();
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            I1I i1iM217O8oO888 = iL1IiiM213Ooo.m217O8oO888(activityInfo.packageName, activityInfo.processName, i7);
            if (i1iM217O8oO888 != null) {
                try {
                    i1iM217O8oO888.f304O8.bindApplication();
                } catch (RemoteException e7) {
                    e7.printStackTrace();
                }
            }
        }
        Intent intent2 = new Intent();
        intent2.setPackage(com.carbit.carboxcore.IL1Iii.Oo());
        intent2.setComponent(null);
        intent2.setAction(intent.getAction());
        return intent2;
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub
    public int setSpaceLockerReferencedCount(int i7, int i8) throws RemoteException {
        int i9;
        synchronized (this.f1011O8oO888) {
            try {
                IiL iiL = this.f1011O8oO888.get(Integer.valueOf(i7));
                if (iiL != null) {
                    iiL.f430o0o0 = i8;
                    i9 = 0;
                } else {
                    i9 = -1;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i9;
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public int startActivities(int i7, Intent[] intentArr, String[] strArr, IBinder iBinder, Bundle bundle) {
        int iM242O8oO888;
        IiL iiLM916O8oO888 = m916O8oO888(i7);
        synchronized (iiLM916O8oO888.f429Ooo) {
            iM242O8oO888 = iiLM916O8oO888.f429Ooo.m242O8oO888(i7, intentArr, strArr, iBinder, bundle);
        }
        return iM242O8oO888;
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public void startActivity(Intent intent, int i7, int i8) {
        if (intent != null && intent.getComponent() != null) {
            this.f1012O8 = intent.getComponent().getPackageName();
            LlLLL.Oo0("BActivityManagerService", "startActivity: mStartingAppPkg=" + this.f1012O8);
        }
        IiL iiLM916O8oO888 = m916O8oO888(i7);
        synchronized (iiLM916O8oO888.f429Ooo) {
            LlLLL.m695O8("BActivityManagerService", "FAN:VS:[createVirtualDisplay:startActivity_sev][intent=" + intent + "][001]");
            Bundle bundle = ActivityOptions.makeBasic().setLaunchDisplayId(i8).toBundle();
            iiLM916O8oO888.f429Ooo.m263o0o0(i8);
            iiLM916O8oO888.f429Ooo.m241O8oO888(i7, intent, (String) null, (IBinder) null, (String) null, -1, -1, bundle);
        }
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public int startActivityAms(int i7, Intent intent, String str, IBinder iBinder, String str2, int i8, int i9, Bundle bundle) {
        int iM241O8oO888;
        IiL iiLM916O8oO888 = m916O8oO888(i7);
        synchronized (iiLM916O8oO888.f429Ooo) {
            LlLLL.m695O8("BActivityManagerService", "FAN:VS:[createVirtualDisplay:startActivityAms_sev][intent=" + intent + "][001]");
            iM241O8oO888 = iiLM916O8oO888.f429Ooo.m241O8oO888(i7, intent, str, iBinder, str2, i8, i9, bundle);
        }
        return iM241O8oO888;
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public ComponentName startService(Intent intent, String str, boolean z6, int i7) {
        IiL iiLM916O8oO888 = m916O8oO888(i7);
        synchronized (iiLM916O8oO888.f427O8oO888) {
            iiLM916O8oO888.f427O8oO888.m273O8oO888(intent, str, i7, z6);
        }
        return null;
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public int stopService(Intent intent, String str, int i7) {
        int iM275O8;
        IiL iiLM916O8oO888 = m916O8oO888(i7);
        synchronized (iiLM916O8oO888.f427O8oO888) {
            iM275O8 = iiLM916O8oO888.f427O8oO888.m275O8(intent, str, i7);
        }
        return iM275O8;
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public void stopServiceToken(ComponentName componentName, IBinder iBinder, int i7) {
        IiL iiLM916O8oO888 = m916O8oO888(i7);
        synchronized (iiLM916O8oO888.f427O8oO888) {
            iiLM916O8oO888.f427O8oO888.m274O8oO888(iBinder, i7);
        }
    }

    @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService.Stub, com.carbit.carboxcore.core.system.am.IBActivityManagerService
    public void unbindService(IBinder iBinder, int i7) {
        IiL iiLM916O8oO888 = m916O8oO888(i7);
        synchronized (iiLM916O8oO888.f427O8oO888) {
            iiLM916O8oO888.f427O8oO888.m279Ooo(iBinder);
        }
    }

    @Override // com.carbit.carbox.CBCore.f.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo220O8oO888() {
        this.f1013Ooo.m295O8oO888();
    }
}
