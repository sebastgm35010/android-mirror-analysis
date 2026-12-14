package com.carbit.carbox.CBCore.o;

import android.content.IIntentReceiver;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.carbit.carbox.CBCore.e0.L11I;
import com.carbit.carbox.CBCore.x.LlLLL;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.o.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class IL extends IIntentReceiver.Stub {

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final Map<IBinder, IL> f491Ooo = new HashMap();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final WeakReference<IIntentReceiver> f492O8oO888;

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.o.I丨L$IL1Iii */
    public class IL1Iii implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ IBinder f493O8oO888;

        public IL1Iii(IBinder iBinder) {
            this.f493O8oO888 = iBinder;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            IL.f491Ooo.remove(this.f493O8oO888);
            this.f493O8oO888.unlinkToDeath(this, 0);
        }
    }

    private IL(IIntentReceiver iIntentReceiver) {
        this.f492O8oO888 = new WeakReference<>(iIntentReceiver);
    }

    @Override // android.content.IIntentReceiver
    public void performReceive(Intent intent, int i7, String str, Bundle bundle, boolean z6, boolean z7, int i8) {
        intent.setExtrasClassLoader(com.carbit.carbox.CBCore.a.IL1Iii.m47o0O0O().getClassLoader());
        com.carbit.carbox.CBCore.w.ILil iLilM654O8oO888 = com.carbit.carbox.CBCore.w.ILil.m654O8oO888(intent);
        Intent intent2 = iLilM654O8oO888.f829O8oO888;
        if (intent2 != null) {
            intent2.setExtrasClassLoader(com.carbit.carbox.CBCore.a.IL1Iii.m47o0O0O().getClassLoader());
            intent = iLilM654O8oO888.f829O8oO888;
        }
        Intent intent3 = intent;
        LlLLL.m693O8oO888("InnerReceiverDelegate", "performReceive: ordered=" + z6 + ", sticky=" + z7 + ", sendingUser=" + i8 + ", resultCode=" + i7 + ", data=" + str + ", extras=" + bundle);
        LlLLL.m692O8oO888("InnerReceiverDelegate", intent3);
        IIntentReceiver iIntentReceiver = this.f492O8oO888.get();
        if (iIntentReceiver == null) {
            LlLLL.m697Ooo("InnerReceiverDelegate", "iIntentReceiver is null");
            return;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            LlLLL.m693O8oO888("InnerReceiverDelegate", "performReceive: change ordered=true");
            z6 = true;
        }
        L11I.f289Ooo.m121O8oO888(iIntentReceiver, intent3, Integer.valueOf(i7), str, bundle, Boolean.valueOf(z6), Boolean.valueOf(z7), Integer.valueOf(i8));
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static IIntentReceiver m353O8oO888(IIntentReceiver iIntentReceiver, int i7) {
        if (iIntentReceiver instanceof IL) {
            return iIntentReceiver;
        }
        IBinder iBinderAsBinder = iIntentReceiver.asBinder();
        IL il = f491Ooo.get(iBinderAsBinder);
        if (il != null) {
            return il;
        }
        try {
            iBinderAsBinder.linkToDeath(new IL1Iii(iBinderAsBinder), i7);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
        IL il2 = new IL(iIntentReceiver);
        f491Ooo.put(iBinderAsBinder, il2);
        return il2;
    }
}
