package com.carbit.carbox.CBCore.o;

import android.app.IServiceConnection;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.carbit.carbox.CBCore.b0.lIlii;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.o.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class lLi1LL extends IServiceConnection.Stub implements ServiceConnection {

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static final Map<IBinder, lLi1LL> f494O8 = new HashMap();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final IServiceConnection f495O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final ComponentName f496Ooo;

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.o.l丨Li1LL$IL1Iii */
    public class IL1Iii implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ IBinder f497O8oO888;

        public IL1Iii(IBinder iBinder) {
            this.f497O8oO888 = iBinder;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            lLi1LL.f494O8.remove(this.f497O8oO888);
            this.f497O8oO888.unlinkToDeath(this, 0);
        }
    }

    private lLi1LL(IServiceConnection iServiceConnection, ComponentName componentName) {
        this.f495O8oO888 = iServiceConnection;
        this.f496Ooo = componentName;
    }

    @Override // android.app.IServiceConnection
    public void connected(ComponentName componentName, IBinder iBinder, boolean z6) throws RemoteException {
        LlLLL.m693O8oO888("IActivityManagerProxy", "connected1: " + componentName);
        lIlii.f165Ooo.m121O8oO888(this.f495O8oO888, this.f496Ooo, iBinder, Boolean.valueOf(z6));
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            LlLLL.m693O8oO888("IActivityManagerProxy", "onServiceConnected mConn " + this.f495O8oO888 + " service " + iBinder);
            connected(componentName, iBinder, false);
        } catch (RemoteException e7) {
            throw new RuntimeException(e7);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static IServiceConnection m355O8oO888(IServiceConnection iServiceConnection, Intent intent) {
        IBinder iBinderAsBinder = iServiceConnection.asBinder();
        lLi1LL lli1ll = f494O8.get(iBinderAsBinder);
        if (lli1ll != null) {
            return lli1ll;
        }
        try {
            iBinderAsBinder.linkToDeath(new IL1Iii(iBinderAsBinder), 0);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
        lLi1LL lli1ll2 = new lLi1LL(iServiceConnection, intent.getComponent());
        f494O8.put(iBinderAsBinder, lli1ll2);
        LlLLL.m693O8oO888("IActivityManagerProxy", "sServiceConnectBinder put " + intent.getComponent() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + iServiceConnection);
        return lli1ll2;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static lLi1LL m356O8oO888(IBinder iBinder) {
        return f494O8.get(iBinder);
    }
}
