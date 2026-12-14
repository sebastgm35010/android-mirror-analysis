package com.carbit.carbox.CBCore.c;

import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.IBinder;
import android.os.Process;
import com.carbit.carbox.CBCore.p.L11I;
import com.carbit.carbox.CBCore.w.IL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.entity.UnbindRecord;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class ILil {

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static final ILil f192o0o0 = new ILil();

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static final /* synthetic */ boolean f193oO = true;

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Map<Intent.FilterComparison, com.carbit.carbox.CBCore.n.IL1Iii> f194O8oO888 = new HashMap();

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final Map<ComponentName, List<Intent.FilterComparison>> f196Ooo = new HashMap();

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final Handler f195O8 = com.carbit.carboxcore.IL1Iii.m801O8().m817oo0OOO8();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final com.carbit.carbox.CBCore.n.IL1Iii m149O8oO888(Intent intent) {
        com.carbit.carbox.CBCore.n.IL1Iii iL1Iii = this.f194O8oO888.get(new Intent.FilterComparison(intent));
        LlLLL.m693O8oO888("AppServiceDispatcher", "findRecord: intent=" + intent + " ,serviceRecord=" + iL1Iii);
        return iL1Iii;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public void m152O8() {
        if (this.f194O8oO888.size() > 0) {
            Iterator<com.carbit.carbox.CBCore.n.IL1Iii> it = this.f194O8oO888.values().iterator();
            while (it.hasNext()) {
                try {
                    it.next().m329O8().onLowMemory();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public IBinder m154Ooo(Intent intent) {
        IL ilM656O8oO888 = IL.m656O8oO888(intent);
        Intent intent2 = ilM656O8oO888.f831O8oO888;
        ServiceInfo serviceInfo = ilM656O8oO888.f833Ooo;
        if (intent2 != null && intent2.getComponent() != null) {
            LlLLL.m695O8("AppServiceDispatcher", "FAN:VS:[onBind][getPackageName=" + intent2.getComponent().getPackageName() + ",getAppProcessName=" + com.carbit.carbox.CBCore.a.IL1Iii.m42O() + "][001]");
        }
        if (intent2 == null || serviceInfo == null) {
            LlLLL.m697Ooo("AppServiceDispatcher", "FAN:VS:[onBind]onBind intent or serviceInfo is null " + intent);
            return null;
        }
        if (intent2.getComponent() != null && intent2.getComponent().getPackageName() != null && !intent2.getComponent().getPackageName().contains(com.carbit.carbox.CBCore.a.IL1Iii.m46oO())) {
            LlLLL.m697Ooo("AppServiceDispatcher", "FAN:VS:[onBind][ERR][intent=" + intent2 + "][E]");
            L11I.m457oo0OOO8().m516Ooo(Process.myPid(), Process.myTid());
            return null;
        }
        Service serviceM148O8oO888 = m148O8oO888(ilM656O8oO888);
        if (serviceM148O8oO888 == null) {
            LlLLL.m697Ooo("AppServiceDispatcher", "onBind service is null " + intent2);
            return null;
        }
        LlLLL.m693O8oO888("AppServiceDispatcher", "service is " + intent2.getComponent() + " intent " + serviceM148O8oO888);
        intent2.setExtrasClassLoader(serviceM148O8oO888.getClassLoader());
        com.carbit.carbox.CBCore.n.IL1Iii iL1IiiM149O8oO888 = m149O8oO888(intent2);
        iL1IiiM149O8oO888.m336oO(intent2);
        if (iL1IiiM149O8oO888.m335o0o0(intent2)) {
            if (iL1IiiM149O8oO888.m337oO()) {
                serviceM148O8oO888.onRebind(intent2);
                iL1IiiM149O8oO888.m327O8oO888(false);
            }
            LlLLL.m693O8oO888("AppServiceDispatcher", "find binder from cache " + intent2);
            return iL1IiiM149O8oO888.m331Ooo(intent2);
        }
        try {
            IBinder iBinderOnBind = serviceM148O8oO888.onBind(intent2);
            if (iBinderOnBind != null) {
                iL1IiiM149O8oO888.m325O8oO888(intent2, iBinderOnBind);
            }
            LlLLL.m693O8oO888("AppServiceDispatcher", "try call real service onBind " + intent2 + " iBinder " + iBinderOnBind);
            return iBinderOnBind;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public IBinder m156o0o0(Intent intent) {
        com.carbit.carbox.CBCore.n.IL1Iii iL1IiiM149O8oO888 = m149O8oO888(intent);
        if (iL1IiiM149O8oO888 == null) {
            return null;
        }
        return iL1IiiM149O8oO888.m331Ooo(intent);
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public void m157oO(Intent intent) {
        final com.carbit.carbox.CBCore.n.IL1Iii iL1IiiM149O8oO888;
        if (intent == null || (iL1IiiM149O8oO888 = m149O8oO888(intent)) == null || iL1IiiM149O8oO888.m329O8() == null || iL1IiiM149O8oO888.m334o0o0() <= 0) {
            return;
        }
        try {
            this.f195O8.post(new Runnable() { // from class: e.a
                @Override // java.lang.Runnable
                public final void run() {
                    iL1IiiM149O8oO888.m329O8().onDestroy();
                }
            });
            com.carbit.carboxcore.IL1Iii.Oo0().m414O8oO888(intent, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            this.f194O8oO888.remove(new Intent.FilterComparison(intent));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static ILil m144O8oO888() {
        return f192o0o0;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public void m153O8(Intent intent) {
        Service serviceM148O8oO888;
        IL ilM656O8oO888 = IL.m656O8oO888(intent);
        Intent intent2 = ilM656O8oO888.f831O8oO888;
        if (intent2 == null || ilM656O8oO888.f833Ooo == null) {
            return;
        }
        try {
            UnbindRecord unbindRecordM429Ooo = com.carbit.carboxcore.IL1Iii.Oo0().m429Ooo(intent, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            if (unbindRecordM429Ooo == null || (serviceM148O8oO888 = m148O8oO888(ilM656O8oO888)) == null) {
                return;
            }
            ilM656O8oO888.f831O8oO888.setExtrasClassLoader(serviceM148O8oO888.getClassLoader());
            com.carbit.carbox.CBCore.n.IL1Iii iL1IiiM149O8oO888 = m149O8oO888(intent2);
            boolean z6 = unbindRecordM429Ooo.m1208O8oO888() == 0;
            if (!z6 && !iL1IiiM149O8oO888.m328O8oO888(intent2)) {
                return;
            }
            if (z6) {
                serviceM148O8oO888.onDestroy();
                com.carbit.carboxcore.IL1Iii.Oo0().m414O8oO888(intent, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
                this.f194O8oO888.remove(new Intent.FilterComparison(intent2));
            }
            iL1IiiM149O8oO888.m327O8oO888(true);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m155Ooo() {
        if (this.f194O8oO888.size() > 0) {
            Iterator<com.carbit.carbox.CBCore.n.IL1Iii> it = this.f194O8oO888.values().iterator();
            while (it.hasNext()) {
                try {
                    it.next().m329O8().onDestroy();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        this.f194O8oO888.clear();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Service m147O8oO888(ComponentName componentName) {
        Intent.FilterComparison filterComparison;
        com.carbit.carbox.CBCore.n.IL1Iii iL1Iii;
        List<Intent.FilterComparison> list = this.f196Ooo.get(componentName);
        Service serviceM322O8oO888 = null;
        if (list == null || list.size() <= 0) {
            LlLLL.Oo0("AppServiceDispatcher", "getForegroundService: filterComparisonList is empty");
        } else {
            for (Intent.FilterComparison filterComparison2 : list) {
                if (filterComparison2 != null) {
                    com.carbit.carbox.CBCore.n.IL1Iii iL1Iii2 = this.f194O8oO888.get(filterComparison2);
                    filterComparison2.toString();
                    Objects.toString(iL1Iii2);
                    if (iL1Iii2 != null && iL1Iii2.m332Ooo().Oo0) {
                        serviceM322O8oO888 = iL1Iii2.m322O8oO888();
                        break;
                    }
                }
            }
            if (serviceM322O8oO888 == null && (filterComparison = list.get(0)) != null && (iL1Iii = this.f194O8oO888.get(filterComparison)) != null) {
                serviceM322O8oO888 = iL1Iii.m322O8oO888();
            }
        }
        LlLLL.m693O8oO888("AppServiceDispatcher", "getForegroundService: componentName=" + componentName + " ," + serviceM322O8oO888);
        return serviceM322O8oO888;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Service m148O8oO888(IL il) {
        Service serviceM49O8oO888;
        com.carbit.carbox.CBCore.n.IL1Iii iL1Iii;
        Intent intent = il.f831O8oO888;
        ServiceInfo serviceInfo = il.f833Ooo;
        IBinder iBinder = il.f832O8;
        com.carbit.carbox.CBCore.n.IL1Iii iL1IiiM149O8oO888 = m149O8oO888(intent);
        LlLLL.m693O8oO888("AppServiceDispatcher", "getOrCreateService: proxyServiceRecord=" + il + " ,record=" + iL1IiiM149O8oO888);
        if (iL1IiiM149O8oO888 != null && iL1IiiM149O8oO888.m329O8() != null) {
            LlLLL.m693O8oO888("AppServiceDispatcher", "getOrCreateService: getService from cache");
            return iL1IiiM149O8oO888.m329O8();
        }
        List<Intent.FilterComparison> arrayList = this.f196Ooo.get(intent.getComponent());
        Intent.FilterComparison filterComparison = (arrayList == null || arrayList.isEmpty()) ? null : arrayList.get(0);
        if (filterComparison == null || !this.f194O8oO888.containsKey(filterComparison)) {
            serviceM49O8oO888 = com.carbit.carbox.CBCore.a.IL1Iii.m43O8().m49O8oO888(serviceInfo, iBinder);
            if (serviceM49O8oO888 == null) {
                LlLLL.m697Ooo("AppServiceDispatcher", "getOrCreateService: createService is null");
                return null;
            }
            iL1Iii = new com.carbit.carbox.CBCore.n.IL1Iii();
        } else {
            com.carbit.carbox.CBCore.n.IL1Iii iL1Iii2 = this.f194O8oO888.get(filterComparison);
            iL1Iii = new com.carbit.carbox.CBCore.n.IL1Iii();
            if (!f193oO && iL1Iii2 == null) {
                throw new AssertionError();
            }
            serviceM49O8oO888 = iL1Iii2.m329O8();
        }
        iL1Iii.m333Ooo(serviceM49O8oO888);
        iL1Iii.m326O8oO888(il);
        Intent.FilterComparison filterComparison2 = new Intent.FilterComparison(intent);
        this.f194O8oO888.put(filterComparison2, iL1Iii);
        if (intent.getComponent() != null) {
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(filterComparison2);
            this.f196Ooo.put(intent.getComponent(), arrayList);
        }
        LlLLL.m693O8oO888("AppServiceDispatcher", "getOrCreateService: mService.put: intent=" + intent + " ,record=" + iL1Iii);
        return iL1Iii.m329O8();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m151O8oO888(Configuration configuration) {
        if (this.f194O8oO888.size() > 0) {
            Iterator<com.carbit.carbox.CBCore.n.IL1Iii> it = this.f194O8oO888.values().iterator();
            while (it.hasNext()) {
                try {
                    it.next().m329O8().onConfigurationChanged(configuration);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m146O8oO888(Intent intent, int i7, int i8, Service service) {
        String str;
        IL ilM656O8oO888 = IL.m656O8oO888(intent);
        if (ilM656O8oO888.f831O8oO888 == null || ilM656O8oO888.f833Ooo == null) {
            str = "onStartCommand fail!";
        } else {
            Service serviceM148O8oO888 = m148O8oO888(ilM656O8oO888);
            if (serviceM148O8oO888 != null) {
                ilM656O8oO888.f831O8oO888.setExtrasClassLoader(serviceM148O8oO888.getClassLoader());
                com.carbit.carbox.CBCore.n.IL1Iii iL1IiiM149O8oO888 = m149O8oO888(ilM656O8oO888.f831O8oO888);
                iL1IiiM149O8oO888.m323O8oO888(ilM656O8oO888.f835oO);
                iL1IiiM149O8oO888.m324O8oO888(service);
                LlLLL.m693O8oO888("AppServiceDispatcher", "call real service onStartCommand " + ilM656O8oO888.f831O8oO888);
                return serviceM148O8oO888.onStartCommand(ilM656O8oO888.f831O8oO888, i7, i8);
            }
            str = "onStartCommand service is null!";
        }
        LlLLL.m697Ooo("AppServiceDispatcher", str);
        return 0;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m150O8oO888(int i7) {
        if (this.f194O8oO888.size() > 0) {
            Iterator<com.carbit.carbox.CBCore.n.IL1Iii> it = this.f194O8oO888.values().iterator();
            while (it.hasNext()) {
                try {
                    it.next().m329O8().onTrimMemory(i7);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }
}
