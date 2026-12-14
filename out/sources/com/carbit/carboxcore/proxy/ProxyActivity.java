package com.carbit.carboxcore.proxy;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.carbit.carbox.CBCore.p.L11I;
import com.carbit.carbox.CBCore.q.I1I;
import com.carbit.carbox.CBCore.s.IL;
import com.carbit.carbox.CBCore.x.LlLLL;

/* JADX INFO: loaded from: classes.dex */
public class ProxyActivity extends Activity {

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static Object f1292O8 = null;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static Object f1293o0o0 = new Object();

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static boolean f1294oO = true;

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Message f1295O8oO888 = null;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final Handler f1296Ooo = new IL1Iii(Looper.getMainLooper());

    public class IL1Iii extends Handler {
        public IL1Iii(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 101 || message.obj == null) {
                return;
            }
            LlLLL.m695O8("ProxyActivity", "FAN:VS:[createVirtualDisplay:handleMessage][DEF_STARTACTIVITY_CONTINUE][001]");
            ProxyActivity.this.m1344O8oO888((com.carbit.carbox.CBCore.w.IL1Iii) message.obj);
        }
    }

    public static class P0 extends ProxyActivity {
    }

    public static class P1 extends ProxyActivity {
    }

    public static class P10 extends ProxyActivity {
    }

    public static class P11 extends ProxyActivity {
    }

    public static class P12 extends ProxyActivity {
    }

    public static class P13 extends ProxyActivity {
    }

    public static class P14 extends ProxyActivity {
    }

    public static class P15 extends ProxyActivity {
    }

    public static class P16 extends ProxyActivity {
    }

    public static class P17 extends ProxyActivity {
    }

    public static class P18 extends ProxyActivity {
    }

    public static class P19 extends ProxyActivity {
    }

    public static class P2 extends ProxyActivity {
    }

    public static class P20 extends ProxyActivity {
    }

    public static class P21 extends ProxyActivity {
    }

    public static class P22 extends ProxyActivity {
    }

    public static class P23 extends ProxyActivity {
    }

    public static class P24 extends ProxyActivity {
    }

    public static class P25 extends ProxyActivity {
    }

    public static class P26 extends ProxyActivity {
    }

    public static class P27 extends ProxyActivity {
    }

    public static class P28 extends ProxyActivity {
    }

    public static class P29 extends ProxyActivity {
    }

    public static class P3 extends ProxyActivity {
    }

    public static class P30 extends ProxyActivity {
    }

    public static class P31 extends ProxyActivity {
    }

    public static class P32 extends ProxyActivity {
    }

    public static class P33 extends ProxyActivity {
    }

    public static class P34 extends ProxyActivity {
    }

    public static class P35 extends ProxyActivity {
    }

    public static class P36 extends ProxyActivity {
    }

    public static class P37 extends ProxyActivity {
    }

    public static class P38 extends ProxyActivity {
    }

    public static class P39 extends ProxyActivity {
    }

    public static class P4 extends ProxyActivity {
    }

    public static class P40 extends ProxyActivity {
    }

    public static class P41 extends ProxyActivity {
    }

    public static class P42 extends ProxyActivity {
    }

    public static class P43 extends ProxyActivity {
    }

    public static class P44 extends ProxyActivity {
    }

    public static class P45 extends ProxyActivity {
    }

    public static class P46 extends ProxyActivity {
    }

    public static class P47 extends ProxyActivity {
    }

    public static class P48 extends ProxyActivity {
    }

    public static class P49 extends ProxyActivity {
    }

    public static class P5 extends ProxyActivity {
    }

    public static class P6 extends ProxyActivity {
    }

    public static class P7 extends ProxyActivity {
    }

    public static class P8 extends ProxyActivity {
    }

    public static class P9 extends ProxyActivity {
    }

    public ProxyActivity() {
        LlLLL.m693O8oO888("ProxyActivity", "ProxyActivity");
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        LlLLL.m693O8oO888("ProxyActivity", "onConfigurationChanged() newConfig=" + configuration);
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        LlLLL.m699o0o0("ProxyActivity", "onCreate:");
        super.onCreate(bundle);
        LlLLL.m695O8("ProxyActivity", "FAN:VS:[createVirtualDisplay:runTargetActivity][pkg=1][000-001]");
        finish();
        I1I.m586O8oO888().m588O8oO888(IL.class);
        com.carbit.carbox.CBCore.w.IL1Iii iL1IiiM652O8oO888 = com.carbit.carbox.CBCore.w.IL1Iii.m652O8oO888(getIntent());
        if (iL1IiiM652O8oO888.f826O8 == null) {
            LlLLL.m693O8oO888("ProxyActivity", "FAN:VS:startActivity: null");
            LlLLL.m697Ooo("ProxyActivity", "onCreate: Process.killProcess: " + Process.myPid());
            Process.killProcess(Process.myPid());
            return;
        }
        com.carbit.carbox.CBCore.a.IL1Iii.m43O8().m70Ooo(true);
        iL1IiiM652O8oO888.f826O8.setExtrasClassLoader(com.carbit.carbox.CBCore.a.IL1Iii.m47o0O0O().getClassLoader());
        LlLLL.m693O8oO888("ProxyActivity", "FAN:VS:startActivity: " + iL1IiiM652O8oO888.f826O8);
        String str = iL1IiiM652O8oO888.f828o0o0;
        if (f1294oO && str != null && !str.isEmpty()) {
            iL1IiiM652O8oO888.f826O8.putExtra("_cAr_b_oX_|_activity_token_v_", str);
            LlLLL.m693O8oO888("ProxyActivity", "FAN:VS:startActivity: originalActivityToken = " + str);
            f1294oO = false;
        }
        if (!com.carbit.carboxcore.IL1Iii.m801O8().OoO08o()) {
            iL1IiiM652O8oO888.f826O8.setExtrasClassLoader(com.carbit.carbox.CBCore.a.IL1Iii.m47o0O0O().getClassLoader());
            LlLLL.m693O8oO888("ProxyActivity", "startActivity: " + iL1IiiM652O8oO888.f826O8);
            if (m1343O8oO888() > 0) {
                startActivity(iL1IiiM652O8oO888.f826O8);
                return;
            }
            return;
        }
        try {
            if (L11I.m457oo0OOO8().OoO08o() > 0) {
                LlLLL.m695O8("ProxyActivity", "FAN:VS:[createVirtualDisplay:runTargetActivity][pkg=1][002]");
                startActivity(iL1IiiM652O8oO888.f826O8);
            } else {
                moveTaskToBack(true);
                this.f1295O8oO888 = Message.obtain(this.f1296Ooo, 101, iL1IiiM652O8oO888);
                LlLLL.m695O8("ProxyActivity", "FAN:VS:[createVirtualDisplay:runTargetActivity][pkg=1][000]");
                L11I.m457oo0OOO8().m472O8oO888(this.f1296Ooo, this.f1295O8oO888);
            }
        } catch (RemoteException e7) {
            throw new RuntimeException(e7);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        LlLLL.m693O8oO888("ProxyActivity", "onDestroy:");
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        LlLLL.m693O8oO888("ProxyActivity", "onNewIntent:");
        super.onNewIntent(intent);
    }

    @Override // android.app.Activity
    public void onPause() {
        LlLLL.m693O8oO888("ProxyActivity", "onPause:");
        super.onPause();
    }

    @Override // android.app.Activity
    public void onResume() {
        LlLLL.m693O8oO888("ProxyActivity", "onResume:");
        super.onResume();
    }

    @Override // android.app.Activity
    public void onStart() {
        LlLLL.m693O8oO888("ProxyActivity", "onStart:");
        super.onStart();
    }

    @Override // android.app.Activity
    public void onStop() {
        LlLLL.m693O8oO888("ProxyActivity", "onStop:");
        super.onStop();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int m1343O8oO888() {
        int iM807O8oO888 = com.carbit.carboxcore.IL1Iii.m801O8().m807O8oO888();
        if (iM807O8oO888 == 0) {
            LlLLL.m697Ooo("ProxyActivity", "checkSysEnv: Process.killProcess: " + Process.myPid());
            Process.killProcess(Process.myPid());
        }
        return iM807O8oO888;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int m1344O8oO888(com.carbit.carbox.CBCore.w.IL1Iii iL1Iii) {
        if (iL1Iii != null && iL1Iii.f826O8 != null) {
            try {
                if (L11I.m457oo0OOO8().OoO08o() < 0) {
                    L11I.m457oo0OOO8().m532oO(1);
                    LlLLL.m695O8("ProxyActivity", "FAN:VS:[createVirtualDisplay:runTargetActivity][pkg=" + iL1Iii.f826O8.getPackage() + "][001]");
                    if (L11I.m457oo0OOO8().m502o0o8()) {
                        LlLLL.m695O8("ProxyActivity", "FAN:VS:[createVirtualDisplay:runTargetActivity][getIsProcessDestory=" + iL1Iii.f826O8.getPackage() + "][001]");
                        L11I.m457oo0OOO8().m476O8oO888((String) null);
                    } else {
                        startActivity(iL1Iii.f826O8);
                    }
                    return 0;
                }
            } catch (RemoteException e7) {
                throw new RuntimeException(e7);
            }
        }
        return -1;
    }
}
