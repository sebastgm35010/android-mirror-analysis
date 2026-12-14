package com.carbit.carbox.CBCore.h;

import android.content.BroadcastReceiver;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.carbit.carbox.CBCore.e0.C0436il;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.core.system.pm.BPackage;
import com.carbit.carboxcore.core.system.pm.BPackageSettings;
import com.carbit.carboxcore.entity.am.PendingResultData;
import com.carbit.carboxcore.proxy.ProxyBroadcastReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.h.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class IL implements com.carbit.carbox.CBCore.k.ILil {

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static volatile IL f421oO;

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final com.carbit.carboxcore.core.system.pm.ILil f422O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final Map<String, List<BroadcastReceiver>> f424Ooo = new HashMap();

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final Map<String, PendingResultData> f423O8 = new HashMap();

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final Handler f425o0o0 = new IL1Iii(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.h.I丨L$IL1Iii */
    public class IL1Iii extends Handler {
        public IL1Iii(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            if (message.what == 1) {
                try {
                    PendingResultData pendingResultData = (PendingResultData) message.obj;
                    pendingResultData.m1214O8oO888().finish();
                    LlLLL.m693O8oO888("BroadcastManager", "Timeout Receiver: " + pendingResultData);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public IL(com.carbit.carboxcore.core.system.pm.ILil iLil) {
        this.f422O8oO888 = iLil;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m299O8oO888(String str, BroadcastReceiver broadcastReceiver) {
        List<BroadcastReceiver> arrayList = this.f424Ooo.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f424Ooo.put(str, arrayList);
        }
        arrayList.add(broadcastReceiver);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m301Ooo(PendingResultData pendingResultData) {
        synchronized (this.f423O8) {
            this.f423O8.put(pendingResultData.f1177oo0OOO8, pendingResultData);
            this.f425o0o0.sendMessageDelayed(Message.obtain(this.f425o0o0, 1, pendingResultData), 9000L);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m297O8oO888(PendingResultData pendingResultData) {
        synchronized (this.f423O8) {
            this.f425o0o0.removeMessages(1, this.f423O8.get(pendingResultData.f1177oo0OOO8));
        }
    }

    @Override // com.carbit.carbox.CBCore.k.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void mo298O8oO888(String str, int i7) {
        synchronized (this.f424Ooo) {
            try {
                this.f424Ooo.remove(str);
                BPackageSettings bPackageSettingsM1114Ooo = this.f422O8oO888.m1114Ooo(str);
                if (bPackageSettingsM1114Ooo != null) {
                    m296O8oO888(bPackageSettingsM1114Ooo.f1063O8oO888);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carbox.CBCore.k.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void mo300O8oO888(String str, boolean z6, int i7) {
        if (z6) {
            synchronized (this.f424Ooo) {
                List<BroadcastReceiver> list = this.f424Ooo.get(str);
                if (list != null) {
                    LlLLL.m693O8oO888("BroadcastManager", "unregisterReceiver Package: " + str + ", size: " + list.size());
                    Iterator<BroadcastReceiver> it = list.iterator();
                    while (it.hasNext()) {
                        com.carbit.carboxcore.IL1Iii.m79800oOOo().unregisterReceiver(it.next());
                    }
                }
                this.f424Ooo.remove(str);
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m296O8oO888(BPackage bPackage) {
        synchronized (this.f424Ooo) {
            try {
                for (BPackage.ILil iLil : bPackage.f1042Ooo) {
                    for (BPackage.ActivityIntentInfo activityIntentInfo : iLil.f1051Ooo) {
                        for (String str : C0436il.f297Ooo.m125O8oO888(activityIntentInfo.f1054O8oO888)) {
                        }
                        ProxyBroadcastReceiver proxyBroadcastReceiver = new ProxyBroadcastReceiver(iLil, activityIntentInfo);
                        if (Build.VERSION.SDK_INT >= 26) {
                            com.carbit.carboxcore.IL1Iii.m79800oOOo().registerReceiver(proxyBroadcastReceiver, activityIntentInfo.f1054O8oO888, 2);
                        } else {
                            com.carbit.carboxcore.IL1Iii.m79800oOOo().registerReceiver(proxyBroadcastReceiver, activityIntentInfo.f1054O8oO888);
                        }
                        m299O8oO888(bPackage.f1030O80Oo0O, proxyBroadcastReceiver);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static IL m294O8oO888(com.carbit.carboxcore.core.system.pm.ILil iLil) {
        if (f421oO == null) {
            synchronized (IL.class) {
                try {
                    if (f421oO == null) {
                        f421oO = new IL(iLil);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f421oO;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m295O8oO888() {
        this.f422O8oO888.m1108O8oO888(this);
        Iterator<BPackageSettings> it = this.f422O8oO888.m1112O8().iterator();
        while (it.hasNext()) {
            m296O8oO888(it.next().f1063O8oO888);
        }
    }
}
