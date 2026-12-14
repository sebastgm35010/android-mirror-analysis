package com.carbit.carboxcore.proxy;

import android.app.Service;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.IBinder;
import android.os.Process;
import androidx.annotation.Nullable;
import com.carbit.carbox.CBCore.c.ILil;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.IL1Iii;

/* JADX INFO: loaded from: classes.dex */
public class ProxyService extends Service {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Intent f1300O8oO888 = null;

    public static class P0 extends ProxyService {
    }

    public static class P1 extends ProxyService {
    }

    public static class P10 extends ProxyService {
    }

    public static class P11 extends ProxyService {
    }

    public static class P12 extends ProxyService {
    }

    public static class P13 extends ProxyService {
    }

    public static class P14 extends ProxyService {
    }

    public static class P15 extends ProxyService {
    }

    public static class P16 extends ProxyService {
    }

    public static class P17 extends ProxyService {
    }

    public static class P18 extends ProxyService {
    }

    public static class P19 extends ProxyService {
    }

    public static class P2 extends ProxyService {
    }

    public static class P20 extends ProxyService {
    }

    public static class P21 extends ProxyService {
    }

    public static class P22 extends ProxyService {
    }

    public static class P23 extends ProxyService {
    }

    public static class P24 extends ProxyService {
    }

    public static class P25 extends ProxyService {
    }

    public static class P26 extends ProxyService {
    }

    public static class P27 extends ProxyService {
    }

    public static class P28 extends ProxyService {
    }

    public static class P29 extends ProxyService {
    }

    public static class P3 extends ProxyService {
    }

    public static class P30 extends ProxyService {
    }

    public static class P31 extends ProxyService {
    }

    public static class P32 extends ProxyService {
    }

    public static class P33 extends ProxyService {
    }

    public static class P34 extends ProxyService {
    }

    public static class P35 extends ProxyService {
    }

    public static class P36 extends ProxyService {
    }

    public static class P37 extends ProxyService {
    }

    public static class P38 extends ProxyService {
    }

    public static class P39 extends ProxyService {
    }

    public static class P4 extends ProxyService {
    }

    public static class P40 extends ProxyService {
    }

    public static class P41 extends ProxyService {
    }

    public static class P42 extends ProxyService {
    }

    public static class P43 extends ProxyService {
    }

    public static class P44 extends ProxyService {
    }

    public static class P45 extends ProxyService {
    }

    public static class P46 extends ProxyService {
    }

    public static class P47 extends ProxyService {
    }

    public static class P48 extends ProxyService {
    }

    public static class P49 extends ProxyService {
    }

    public static class P5 extends ProxyService {
    }

    public static class P6 extends ProxyService {
    }

    public static class P7 extends ProxyService {
    }

    public static class P8 extends ProxyService {
    }

    public static class P9 extends ProxyService {
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int m1346O8oO888() {
        int iM807O8oO888 = IL1Iii.m801O8().m807O8oO888();
        if (iM807O8oO888 == 0) {
            LlLLL.m697Ooo("StubService", "checkSysEnv: Process.killProcess: " + Process.myPid());
            Process.killProcess(Process.myPid());
        }
        return iM807O8oO888;
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        LlLLL.m693O8oO888("StubService", "tofrontPLWindow:onBind: " + this + " ,intent=" + intent + " ,mIntent=" + this.f1300O8oO888);
        if (m1346O8oO888() == 0) {
            return null;
        }
        this.f1300O8oO888 = intent;
        return ILil.m144O8oO888().m154Ooo(intent);
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ILil.m144O8oO888().m151O8oO888(configuration);
    }

    @Override // android.app.Service
    public void onCreate() {
        LlLLL.m693O8oO888("StubService", "onCreate: " + this);
        this.f1300O8oO888 = null;
        if (m1346O8oO888() == 0) {
            return;
        }
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        LlLLL.m693O8oO888("StubService", "onDestroy: " + this);
        ILil.m144O8oO888().m155Ooo();
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        LlLLL.m693O8oO888("StubService", "onLowMemory: " + this);
        ILil.m144O8oO888().m152O8();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i7, int i8) {
        LlLLL.m693O8oO888("StubService", "onStartCommand: " + this + " ,intent=" + intent + " ,mIntent=" + this.f1300O8oO888);
        if (intent == null) {
            intent = this.f1300O8oO888;
        }
        ILil.m144O8oO888().m146O8oO888(intent, i7, i8, this);
        return 2;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks2
    public void onTrimMemory(int i7) {
        super.onTrimMemory(i7);
        LlLLL.m693O8oO888("StubService", "onTrimMemory: " + i7 + " ," + this);
        ILil.m144O8oO888().m150O8oO888(i7);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        LlLLL.m693O8oO888("StubService", "tofrontPLWindow:onUnbind: " + this);
        ILil.m144O8oO888().m153O8(intent);
        return false;
    }
}
