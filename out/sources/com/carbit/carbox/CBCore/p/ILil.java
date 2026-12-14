package com.carbit.carbox.CBCore.p;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.carbit.carboxcore.core.system.am.IBActivityManagerService;
import com.carbit.carboxcore.entity.AppConfig;
import com.carbit.carboxcore.entity.UnbindRecord;
import com.carbit.carboxcore.entity.am.PendingResultData;
import com.carbit.carboxcore.entity.am.RunningServiceInfo;
import com.carbit.carboxcore.entity.am.RunningTaskInfo;

/* JADX INFO: loaded from: classes.dex */
public class ILil extends ILL<IBActivityManagerService> {

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final ILil f540Ooo = new ILil();

    public static ILil Oo0() {
        return f540Ooo;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public IBinder m406O8oO888(ProviderInfo providerInfo) {
        try {
            return m396O8oO888().acquireContentProviderClient(providerInfo);
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public String m421O() {
        try {
            return m396O8oO888().getStartingAppPkg();
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return "";
        }
    }

    @Override // com.carbit.carbox.CBCore.p.ILL
    /* JADX INFO: renamed from: 〇O8 */
    public String mo360O8() {
        return "activity_manager";
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public String m430Ooo(IBinder iBinder, int i7) {
        try {
            return m396O8oO888().getCallingPackage(iBinder, i7);
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public void m432o0o0(IBinder iBinder) {
        try {
            m396O8oO888().onActivityResumed(iBinder);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public void m433oO(IBinder iBinder) {
        try {
            m396O8oO888().onFinishActivity(iBinder);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Intent m404O8oO888(Intent intent, IBinder iBinder, String str, int i7) {
        try {
            return m396O8oO888().bindService(intent, iBinder, str, i7);
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public int m422O8(int i7) {
        try {
            return m396O8oO888().getSpaceLockerReferencedCount(com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public AppConfig m428Ooo(int i7) {
        try {
            return m396O8oO888().getProcessWithPid(i7);
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m419O8oO888(PendingResultData pendingResultData) {
        try {
            m396O8oO888().finishBroadcast(pendingResultData);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public void m424O8(IBinder iBinder) {
        try {
            m396O8oO888().onActivityDestroyed(iBinder);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public int m426Ooo(IBinder iBinder) {
        try {
            return m396O8oO888().getUidForIntentSender(iBinder, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return -1;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public ComponentName m403O8oO888(IBinder iBinder, int i7) {
        try {
            return m396O8oO888().getCallingActivity(iBinder, i7);
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public int m423O8(Intent intent, String str, int i7) {
        try {
            return m396O8oO888().stopService(intent, str, i7);
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return -1;
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public UnbindRecord m429Ooo(Intent intent, int i7) {
        try {
            return m396O8oO888().onServiceUnbind(intent, i7);
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m418O8oO888(IBinder iBinder, String str, int i7) {
        try {
            m396O8oO888().getIntentSender(iBinder, str, i7, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public void m425O8(IBinder iBinder, int i7) {
        try {
            m396O8oO888().unbindService(iBinder, i7);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m431Ooo(String str, String str2, int i7) {
        try {
            m396O8oO888().restartProcess(str, str2, i7);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public String m410O8oO888(IBinder iBinder) {
        try {
            return m396O8oO888().getPackageForIntentSender(iBinder, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public Intent m427Ooo(Intent intent, String str, int i7) {
        try {
            IBActivityManagerService iBActivityManagerServiceM396O8oO888 = m396O8oO888();
            if (iBActivityManagerServiceM396O8oO888 != null) {
                return iBActivityManagerServiceM396O8oO888.sendBroadcast(intent, str, i7);
            }
            return null;
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public RunningServiceInfo m408O8oO888(String str, int i7) {
        try {
            return m396O8oO888().getRunningServices(str, i7);
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public RunningTaskInfo m409O8oO888(int i7, int i8) {
        try {
            return m396O8oO888().getTaskInfo(i7, i8);
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public AppConfig m407O8oO888(String str, String str2, int i7) {
        try {
            return m396O8oO888().initProcess(str, str2, i7);
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m420O8oO888(String str) {
        try {
            m396O8oO888().killProcessByPackageName(str);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m412O8oO888(int i7, IBinder iBinder, String str) {
        try {
            m396O8oO888().onActivityCreated(i7, iBinder, str);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m417O8oO888(IBinder iBinder, Intent intent) {
        try {
            m396O8oO888().onActivityNewIntent(iBinder, intent);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m414O8oO888(Intent intent, int i7) {
        try {
            m396O8oO888().onServiceDestroy(intent, i7);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public IBinder m405O8oO888(Intent intent, String str, int i7) {
        try {
            return m396O8oO888().peekService(intent, str, i7);
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m416O8oO888(Intent intent, PendingResultData pendingResultData, int i7) throws RemoteException {
        m396O8oO888().scheduleBroadcastReceiver(intent, pendingResultData, i7);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m401O8oO888(int i7, Intent[] intentArr, String[] strArr, IBinder iBinder, Bundle bundle) {
        try {
            return m396O8oO888().startActivities(i7, intentArr, strArr, iBinder, bundle);
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return -1;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m415O8oO888(Intent intent, int i7, int i8) {
        try {
            m396O8oO888().startActivity(intent, i7, i8);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m411O8oO888(int i7, Intent intent, String str, IBinder iBinder, String str2, int i8, int i9, Bundle bundle) {
        try {
            m396O8oO888().startActivityAms(i7, intent, str, iBinder, str2, i8, i9, bundle);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public ComponentName m402O8oO888(Intent intent, String str, boolean z6, int i7) {
        try {
            return m396O8oO888().startService(intent, str, z6, i7);
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m413O8oO888(ComponentName componentName, IBinder iBinder, int i7) {
        try {
            m396O8oO888().stopServiceToken(componentName, iBinder, i7);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }
}
