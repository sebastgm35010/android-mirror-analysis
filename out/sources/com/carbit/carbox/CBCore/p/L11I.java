package com.carbit.carbox.CBCore.p;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Presentation;
import android.content.Context;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.ImageReader;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Choreographer;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.android.internal.policy.FRDecorView;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.R;
import com.carbit.carboxcore.core.system.pm.FBootData;
import com.carbit.carboxcore.core.system.pm.FEventData;
import com.carbit.carboxcore.core.system.pm.FProcessInfo;
import com.carbit.carboxcore.core.system.pm.FSurfaceInfo;
import com.carbit.carboxcore.core.system.pm.FVDIPInfo;
import com.carbit.carboxcore.core.system.pm.IFCentralManagerService;
import com.carbit.carboxcore.core.system.pm.IFStationManagerService;
import com.carbit.carboxcore.fake.service.FIDecorViewProxy;
import com.carbit.carboxcore.fake.service.IInputMethodManagerProxy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.p.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class L11I extends com.carbit.carbox.CBCore.p.ILL<IFCentralManagerService> {

    /* JADX INFO: renamed from: 〇8OOO, reason: contains not printable characters */
    public static VirtualDisplay f5598OOO;

    /* JADX INFO: renamed from: 〇8o00〇, reason: contains not printable characters */
    public static DisplayManager f5608o00;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public IiL f582o0o0;

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public Handler f584o0O0O;

    /* JADX INFO: renamed from: 〇oO00O, reason: contains not printable characters */
    public static final L11I f567oO00O = new L11I();
    public static boolean o8o0 = false;

    /* JADX INFO: renamed from: o〇0〇8o〇, reason: contains not printable characters */
    public static boolean f553o08o = false;
    public static ILL OoO08o = null;

    /* JADX INFO: renamed from: O〇0O8Oo, reason: contains not printable characters */
    public static ArrayList<ILL> f549O0O8Oo = new ArrayList<>(0);

    /* JADX INFO: renamed from: O〇8O08OOo, reason: contains not printable characters */
    public static int f551O8O08OOo = -1;

    /* JADX INFO: renamed from: 〇O〇, reason: contains not printable characters */
    public static int f563O = -1;

    /* JADX INFO: renamed from: 〇o08o, reason: contains not printable characters */
    public static boolean f565o08o = false;

    /* JADX INFO: renamed from: 〇o8OOoO0, reason: contains not printable characters */
    public static boolean f566o8OOoO0 = true;

    /* JADX INFO: renamed from: 〇80o, reason: contains not printable characters */
    public static View f55780o = null;

    /* JADX INFO: renamed from: O〇, reason: contains not printable characters */
    public static IBinder f548O = null;
    public static IBinder O8 = null;

    /* JADX INFO: renamed from: 〇8〇〇00, reason: contains not printable characters */
    public static WindowManager.LayoutParams f561800 = null;

    /* JADX INFO: renamed from: O〇oO, reason: contains not printable characters */
    public static boolean f552OoO = false;

    /* JADX INFO: renamed from: 〇OO〇〇〇0, reason: contains not printable characters */
    public static Object f562OO0 = null;

    /* JADX INFO: renamed from: 〇0oo0〇o, reason: contains not printable characters */
    public static int f5560oo0o = -1;

    /* JADX INFO: renamed from: Oo〇, reason: contains not printable characters */
    public static boolean f547Oo = false;
    public static Object oOO0808 = null;

    /* JADX INFO: renamed from: o〇0〇OoO, reason: contains not printable characters */
    public static Object f554o0OoO = new Object();
    public static DisplayMetrics Oo8 = new DisplayMetrics();

    /* JADX INFO: renamed from: 〇88O8008〇, reason: contains not printable characters */
    public static Surface f55888O8008 = null;

    /* JADX INFO: renamed from: o〇〇〇8O0〇8, reason: contains not printable characters */
    public static int f555o8O08 = 1;

    /* JADX INFO: renamed from: O8〇, reason: contains not printable characters */
    public static int f546O8 = 50;
    public static ImageReader o8 = null;

    /* JADX INFO: renamed from: 〇o0, reason: contains not printable characters */
    public static int f564o0 = 2;

    /* JADX INFO: renamed from: 〇〇O8〇0〇, reason: contains not printable characters */
    public static boolean f569O80 = true;

    /* JADX INFO: renamed from: O8o0OO〇, reason: contains not printable characters */
    public static int f545O8o0OO = 0;

    /* JADX INFO: renamed from: O0o〇〇, reason: contains not printable characters */
    public static boolean f543O0o = false;

    /* JADX INFO: renamed from: 〇o〇, reason: contains not printable characters */
    public static boolean f568o = false;

    /* JADX INFO: renamed from: O〇80808, reason: contains not printable characters */
    public static long f550O80808 = 1000;

    /* JADX INFO: renamed from: O8O〇, reason: contains not printable characters */
    public static boolean f544O8O = false;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public boolean f581Ooo = false;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public Object f579O8 = null;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public Message f583oO = null;
    public Handler Oo0 = null;

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public Message f578O = null;

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public int f585 = 1000;

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public int f57600oOOo = -1;

    /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
    public final ActivityManager f570OO8 = (ActivityManager) com.carbit.carboxcore.IL1Iii.m79800oOOo().getSystemService(EasyDriveProp.ACTIVITY);

    /* JADX INFO: renamed from: oo0〇OO〇O8, reason: contains not printable characters */
    public Context f575oo0OOO8 = null;

    /* JADX INFO: renamed from: O〇80Oo0O, reason: contains not printable characters */
    public Class<?> f571O80Oo0O = null;
    public InterfaceC0440il Oo = null;

    /* JADX INFO: renamed from: o0o8〇, reason: contains not printable characters */
    public int f574o0o8 = 10000;

    /* JADX INFO: renamed from: O〇o8ooOo〇, reason: contains not printable characters */
    public IFStationManagerService f572Oo8ooOo = new IL1Iii();

    /* JADX INFO: renamed from: O〇〇〇o, reason: contains not printable characters */
    public long f573Oo = 0;

    /* JADX INFO: renamed from: 〇8〇0, reason: contains not printable characters */
    public final DisplayManager.DisplayListener f57780 = new IL();

    /* JADX INFO: renamed from: 〇O8O00oo〇, reason: contains not printable characters */
    public Object f580O8O00oo = null;

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.p.L丨1丨1丨I$I1I */
    public class I1I implements Runnable {
        /* JADX INFO: Infinite loop detected, blocks: 37, insns: 0 */
        @Override // java.lang.Runnable
        @RequiresApi(api = 23)
        public void run() {
            Message messageObtain;
            while (true) {
                LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:runDaemon][mCurrentRootView=" + L11I.m457oo0OOO8().f579O8 + "][000]");
                LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:runDaemon][serachVDIPProcessInfoItemByView=" + L11I.m458O(L11I.m457oo0OOO8().f579O8) + "][000-001]");
                if (L11I.m457oo0OOO8().f579O8 != null && com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii.m639O8oO888().getInstance(L11I.m457oo0OOO8().f579O8) != null && com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii.m639O8oO888().getInstance(L11I.m457oo0OOO8().f579O8).f808O8oO888.m118Ooo().get()) != null && L11I.m458O(L11I.m457oo0OOO8().f579O8) != null) {
                    Activity activity = L11I.m458O(L11I.m457oo0OOO8().f579O8).f616Ooo;
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:runDaemon][act=" + activity + "][001]");
                    if (activity != null) {
                        LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:runDaemon][msg=" + L11I.m458O(L11I.m457oo0OOO8().f579O8).f618oO + "][001-001]");
                        if (L11I.m458O(L11I.m457oo0OOO8().f579O8).f618oO != null) {
                            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:runDaemon][act=" + activity + "][002]");
                            messageObtain = Message.obtain(L11I.m458O(L11I.m457oo0OOO8().f579O8).f618oO);
                            messageObtain.obj = L11I.m458O(L11I.m457oo0OOO8().f579O8).Oo0;
                            com.carbit.carbox.CBCore.s.IL.Oo0().m624O().sendMessageAtFrontOfQueue(messageObtain);
                        } else {
                            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:runDaemon][act=" + activity + "][003]");
                            int iM456Oo8ooOo = L11I.m456Oo8ooOo();
                            L11I.m457oo0OOO8().m480O8oO888(activity.getTaskId(), 2);
                            try {
                                Thread.sleep(1000L);
                            } catch (InterruptedException e7) {
                                L11I.o8o0 = false;
                                L11I.f553o08o = false;
                                e7.printStackTrace();
                            }
                            L11I.f553o08o = true;
                            if (iM456Oo8ooOo > 0) {
                                L11I.m457oo0OOO8().m480O8oO888(iM456Oo8ooOo, 2);
                            }
                            try {
                                Thread.sleep(1000L);
                            } catch (InterruptedException e8) {
                                L11I.o8o0 = false;
                                L11I.f553o08o = false;
                                e8.printStackTrace();
                            }
                            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:runDaemon][taskID=" + iM456Oo8ooOo + "][002]");
                            messageObtain = null;
                        }
                        LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:runDaemon][msg=" + messageObtain + "][001-002]");
                    }
                }
                try {
                    L11I.f553o08o = false;
                    Thread.sleep(5000L);
                } catch (Exception e9) {
                    L11I.o8o0 = false;
                    L11I.f553o08o = false;
                    e9.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.p.L丨1丨1丨I$IL1Iii */
    public class IL1Iii extends IFStationManagerService.Stub {

        /* JADX INFO: renamed from: com.carbit.carbox.CBCore.p.L丨1丨1丨I$IL1Iii$I1I */
        public class I1I implements Runnable {

            /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
            public final /* synthetic */ String f587O8oO888;

            /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
            public final /* synthetic */ int f588O8;

            /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
            public final /* synthetic */ int f589Ooo;

            public I1I(String str, int i7, int i8) {
                this.f587O8oO888 = str;
                this.f589Ooo = i7;
                this.f588O8 = i8;
            }

            @Override // java.lang.Runnable
            public void run() {
                L11I.this.m477O8oO888(this.f587O8oO888, this.f589Ooo, this.f588O8);
            }
        }

        /* JADX INFO: renamed from: com.carbit.carbox.CBCore.p.L丨1丨1丨I$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class RunnableC0037IL1Iii implements Runnable {

            /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
            public final /* synthetic */ MotionEvent f591O8oO888;

            /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
            public final /* synthetic */ int f592O8;

            /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
            public final /* synthetic */ int f593Ooo;

            public RunnableC0037IL1Iii(MotionEvent motionEvent, int i7, int i8) {
                this.f591O8oO888 = motionEvent;
                this.f593Ooo = i7;
                this.f592O8 = i8;
            }

            @Override // java.lang.Runnable
            public void run() {
                IL1Iii.this.m540O8oO888(this.f591O8oO888, this.f593Ooo, this.f592O8);
            }
        }

        /* JADX INFO: renamed from: com.carbit.carbox.CBCore.p.L丨1丨1丨I$IL1Iii$ILil */
        public class ILil implements Runnable {

            /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
            public final /* synthetic */ KeyEvent f595O8oO888;

            /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
            public final /* synthetic */ int f596O8;

            /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
            public final /* synthetic */ int f597Ooo;

            public ILil(KeyEvent keyEvent, int i7, int i8) {
                this.f595O8oO888 = keyEvent;
                this.f597Ooo = i7;
                this.f596O8 = i8;
            }

            @Override // java.lang.Runnable
            public void run() {
                L11I.this.m473O8oO888(this.f595O8oO888, this.f597Ooo, this.f596O8);
            }
        }

        /* JADX INFO: renamed from: com.carbit.carbox.CBCore.p.L丨1丨1丨I$IL1Iii$I丨L, reason: invalid class name */
        public class IL implements Runnable {

            /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
            public final /* synthetic */ String f599O8oO888;

            /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
            public final /* synthetic */ int f600O8;

            /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
            public final /* synthetic */ int f601Ooo;

            public IL(String str, int i7, int i8) {
                this.f599O8oO888 = str;
                this.f601Ooo = i7;
                this.f600O8 = i8;
            }

            @Override // java.lang.Runnable
            public void run() {
                L11I.this.m517Ooo(this.f599O8oO888, this.f601Ooo, this.f600O8);
            }
        }

        /* JADX INFO: renamed from: com.carbit.carbox.CBCore.p.L丨1丨1丨I$IL1Iii$l丨Li1LL, reason: invalid class name */
        public class lLi1LL implements Runnable {

            /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
            public final /* synthetic */ boolean f603O8oO888;

            /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
            public final /* synthetic */ int f604O8;

            /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
            public final /* synthetic */ String f605Ooo;

            public lLi1LL(boolean z6, String str, int i7) {
                this.f603O8oO888 = z6;
                this.f605Ooo = str;
                this.f604O8 = i7;
            }

            @Override // java.lang.Runnable
            public void run() {
                L11I.this.m524Ooo(this.f603O8oO888, this.f605Ooo, this.f604O8);
            }
        }

        public IL1Iii() {
        }

        @Override // com.carbit.carboxcore.core.system.pm.IFStationManagerService.Stub
        public void onEvent(int i7, int i8, FEventData fEventData) throws RemoteException {
        }

        @Override // com.carbit.carboxcore.core.system.pm.IFStationManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFStationManagerService
        public void onIMEEvent(String str, int i7, int i8) throws RemoteException {
            L11I.this.f584o0O0O.post(new I1I(str, i7, i8));
        }

        @Override // com.carbit.carboxcore.core.system.pm.IFStationManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFStationManagerService
        public void onIMEEventACK(String str, int i7, int i8) throws RemoteException {
            L11I.this.f584o0O0O.post(new IL(str, i7, i8));
        }

        @Override // com.carbit.carboxcore.core.system.pm.IFStationManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFStationManagerService
        public void onKeyEvent(KeyEvent keyEvent, int i7, int i8) throws RemoteException {
            LlLLL.m693O8oO888("FCentralManager", "onKeyEvent: ev=" + keyEvent);
            if (L11I.this.m492O8oO888(keyEvent)) {
                L11I.this.f584o0O0O.post(new ILil(keyEvent, i7, i8));
            }
        }

        @Override // com.carbit.carboxcore.core.system.pm.IFStationManagerService.Stub
        public void onRegSuccess(int i7) throws RemoteException {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[onRegSuccess][_token=" + i7 + "][000-001]");
        }

        @Override // com.carbit.carboxcore.core.system.pm.IFStationManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFStationManagerService
        public void onStationEvent(int i7, int i8, int i9) throws RemoteException {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[unregStation_pid:onStationEvent][_event=" + i7 + "][000]");
            if (i7 == 11001) {
                L11I.m457oo0OOO8().m515Ooo(i8);
                return;
            }
            if (i7 == 11002 && L11I.m457oo0OOO8().Oo != null) {
                LlLLL.m695O8("FCentralManager", "FAN:VS:[unregStation_pid:onStationEvent][_event=" + i7 + "][001]");
                L11I.m457oo0OOO8().Oo.onVDIPSysEvent(i7, i8, i9, null);
            }
        }

        @Override // com.carbit.carboxcore.core.system.pm.IFStationManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFStationManagerService
        public void onTouchEvent(MotionEvent motionEvent, int i7, int i8) {
            L11I.this.f584o0O0O.post(new RunnableC0037IL1Iii(motionEvent, i7, i8));
        }

        @Override // com.carbit.carboxcore.core.system.pm.IFStationManagerService.Stub
        public void onUnReg(int i7) throws RemoteException {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[onUnReg][_token=" + i7 + "][000-001]");
        }

        @Override // com.carbit.carboxcore.core.system.pm.IFStationManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFStationManagerService
        public void showOrCancelToast(boolean z6, String str, int i7) throws RemoteException {
            L11I.this.f584o0O0O.post(new lLi1LL(z6, str, i7));
        }

        @Override // com.carbit.carboxcore.core.system.pm.IFStationManagerService.Stub, com.carbit.carboxcore.core.system.pm.IFStationManagerService
        public void test(float f7, float f8) throws RemoteException {
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final void m540O8oO888(MotionEvent motionEvent, int i7, int i8) {
            LlLLL.m693O8oO888("FCentralManager", "onTouchEventInner: _param1=" + i7 + " ,_param2=" + i8 + " ,ev=" + motionEvent);
            L11I.this.m474O8oO888(motionEvent, i7, i8);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.p.L丨1丨1丨I$ILL */
    public static class ILL {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public String f607O8oO888 = null;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public Activity f616Ooo = null;

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public final ArrayList<Message> f615O8 = new ArrayList<>(0);

        /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
        public final ArrayList<Message> f617o0o0 = new ArrayList<>(0);

        /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
        public Message f618oO = null;
        public Object Oo0 = null;

        /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
        public final ArrayList<Ll1> f614O = new ArrayList<>(0);

        /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
        public boolean f619o0O0O = false;

        /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
        public boolean f620 = false;

        /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
        public final Ll1 f61300oOOo = new Ll1();

        /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
        public Ll1 f608OO8 = null;

        /* JADX INFO: renamed from: oo0〇OO〇O8, reason: contains not printable characters */
        public IBinder f612oo0OOO8 = null;

        /* JADX INFO: renamed from: O〇80Oo0O, reason: contains not printable characters */
        public boolean f609O80Oo0O = false;
        public final C0038L11I Oo = new C0038L11I();

        /* JADX INFO: renamed from: o0o8〇, reason: contains not printable characters */
        public final C0038L11I f611o0o8 = new C0038L11I();

        /* JADX INFO: renamed from: O〇o8ooOo〇, reason: contains not printable characters */
        public final HashMap<String, iILLL1> f610Oo8ooOo = new HashMap<>();

        public String toString() {
            return "VDIP_ProcessInfo{ProcessName='" + this.f607O8oO888 + "', ViewToken=" + this.f612oo0OOO8 + ", activity=" + this.f616Ooo + ", ViewObj=" + this.f61300oOOo + ", FrontSubViewRoot=" + this.f608OO8 + ", SubViewRootObjList=" + Arrays.toString(this.f614O.toArray()) + '}';
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.p.L丨1丨1丨I$ILil */
    public class ILil implements Runnable {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ int f621O8oO888;

        public ILil(int i7) {
            this.f621O8oO888 = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    if (L11I.f568o) {
                        LlLLL.m695O8("FCentralManager", "FAN:VS:[CreateVirtualDisplay:tofrontPLWindowASYN][id=" + L11I.m457oo0OOO8().o8o0() + "][001-003]");
                        return;
                    }
                    boolean unused = L11I.f568o = true;
                    if (L11I.this.f573Oo != 0 || System.currentTimeMillis() - L11I.this.f573Oo < L11I.f550O80808) {
                        LlLLL.m695O8("FCentralManager", "FAN:VS:[CreateVirtualDisplay:tofrontPLWindowASYN][id=" + L11I.m457oo0OOO8().o8o0() + "][001-001]");
                        Thread.sleep(L11I.f550O80808);
                    }
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[CreateVirtualDisplay:tofrontPLWindowASYN][id=" + L11I.m457oo0OOO8().o8o0() + "][001-002]");
                    L11I.m457oo0OOO8().m495Oo();
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[CreateVirtualDisplay:tofrontPLWindowASYN][id=" + L11I.m457oo0OOO8().o8o0() + "][002]");
                    Thread.sleep((long) this.f621O8oO888);
                    try {
                        LlLLL.m695O8("FCentralManager", "FAN:VS:[CreateVirtualDisplay:tofrontPLWindowASYN][id=" + L11I.m457oo0OOO8().o8o0() + "][002l]");
                        L11I.m457oo0OOO8().m495Oo();
                        boolean unused2 = L11I.f568o = false;
                        L11I.this.f573Oo = System.currentTimeMillis();
                    } catch (RemoteException e7) {
                        throw new RuntimeException(e7);
                    }
                } catch (RemoteException e8) {
                    throw new RuntimeException(e8);
                }
            } catch (InterruptedException e9) {
                throw new RuntimeException(e9);
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.p.L丨1丨1丨I$I丨L, reason: invalid class name */
    public class IL implements DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public boolean f623O8oO888 = false;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public int f625Ooo = -1;

        public IL() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i7) {
            if (this.f623O8oO888 || this.f625Ooo != -1) {
                return;
            }
            this.f623O8oO888 = true;
            this.f625Ooo = i7;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        @RequiresApi(api = 23)
        public void onDisplayChanged(int i7) {
            L11I.f545O8o0OO = i7;
            L11I l11i = L11I.f567oO00O;
            if (this.f625Ooo == i7 && this.f623O8oO888) {
                this.f623O8oO888 = false;
                Display display = L11I.f5608o00.getDisplay(i7);
                L11I.this.f582o0o0 = new IiL(com.carbit.carboxcore.IL1Iii.m79800oOOo(), display);
                L11I.this.f582o0o0.f626O8oO888 = 1;
                Objects.toString(L11I.this.f582o0o0);
                L11I.this.f582o0o0.show();
                L11I.this.m530o8OOoO0();
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i7) {
            if (this.f625Ooo == i7) {
                this.f623O8oO888 = false;
                this.f625Ooo = -1;
                if (L11I.this.f582o0o0 != null) {
                    L11I.this.f582o0o0.dismiss();
                    L11I.this.f582o0o0 = null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.p.L丨1丨1丨I$I丨iL, reason: invalid class name */
    public static final class IiL extends Presentation {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public int f626O8oO888;

        public IiL(Context context, Display display) {
            super(context, display);
            this.f626O8oO888 = 0;
        }

        @Override // android.app.Dialog
        public void onCreate(Bundle bundle) {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[createVirtualDisplay]MyPresentation onCreate:[type=" + this.f626O8oO888 + "][001]");
            super.onCreate(bundle);
            setContentView(R.layout.projectionpresention_layout_crosswise);
            ImageView imageView = (ImageView) findViewById(R.id.cp_spinner);
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setDuration(1000L);
            rotateAnimation.setRepeatCount(15);
            rotateAnimation.setInterpolator(new LinearInterpolator());
            imageView.startAnimation(rotateAnimation);
        }

        @Override // android.app.Presentation, android.app.Dialog
        public void onStart() {
            super.onStart();
            LlLLL.m693O8oO888("FCentralManager", "FAN:VS:[createVirtualDisplay][MyPresentation_onStart][001]");
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            try {
                attributes.width = L11I.m457oo0OOO8().m497O0O8Oo().m1013oO();
                attributes.height = L11I.m457oo0OOO8().m497O0O8Oo().m1009Ooo();
                LlLLL.m693O8oO888("FCentralManager", "FAN:VS:[createVirtualDisplay]MyPresentation_onStart:[width=" + attributes.width + "][002]");
                getWindow().setAttributes(attributes);
            } catch (RemoteException e7) {
                throw new RuntimeException(e7);
            }
        }

        @Override // android.app.Presentation, android.app.Dialog
        public void onStop() {
            super.onStop();
            LlLLL.m693O8oO888("FCentralManager", "FAN:VS:[createVirtualDisplay]MyPresentation_onStop");
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.p.L丨1丨1丨I$Ll丨1, reason: invalid class name */
    public static class Ll1 {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public Object f627O8oO888 = null;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public int f631Ooo = -1;

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public int f630O8 = -1;

        /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
        public int f632o0o0 = -1;

        /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
        public boolean f633oO = false;
        public Rect Oo0 = new Rect(-1, -1, -1, -1);

        /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
        public int f629O = -1;

        /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
        public int f634o0O0O = 0;

        /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
        public com.carbit.carboxcore.fake.service.IL1Iii f635 = null;

        /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
        public int f62800oOOo = -11;

        public String toString() {
            return "VDIP_SubViewRoot{WinType=" + this.f629O + ", SubViewObj=" + this.f627O8oO888 + '}';
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.p.L丨1丨1丨I$L丨1丨1丨I, reason: invalid class name and collision with other inner class name */
    public static class C0038L11I {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public int f636O8oO888;

        public C0038L11I() {
            m542O8oO888(1001);
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public int m541O8oO888() {
            return this.f636O8oO888;
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public int m542O8oO888(int i7) {
            int i8;
            if (i7 < 1000 || i7 > 1008 || i7 == 1005) {
                i8 = -1;
            } else {
                this.f636O8oO888 = i7;
                i8 = 0;
            }
            LlLLL.m693O8oO888("FCentralManager", "setState: mCurrState=" + this.f636O8oO888);
            return i8;
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.p.L丨1丨1丨I$iI丨LLL1, reason: invalid class name */
    public class iILLL1 {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public lLi1LL f637O8oO888;

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public Object f638O8;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public final C0439il f639Ooo;

        /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
        public boolean f640o0o0;

        public iILLL1() {
            this.f639Ooo = L11I.this.new C0439il();
            this.f640o0o0 = false;
            this.f637O8oO888 = lLi1LL.SYSDATATYPE_NONE;
            this.f638O8 = null;
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public C0439il m543O8oO888() {
            return this.f639Ooo;
        }

        public String toString() {
            return "FSysData{mType=" + this.f637O8oO888 + ", mIsLocked=" + this.f640o0o0 + ", mInfo=" + this.f639Ooo + '}';
        }

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public boolean m544O8() {
            return this.f640o0o0;
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public lLi1LL m545Ooo() {
            return this.f637O8oO888;
        }

        /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
        public void m546o0o0() {
            this.f640o0o0 = true;
        }

        /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
        public void m547oO() {
            this.f640o0o0 = false;
        }

        public iILLL1(lLi1LL lli1ll, Object obj) {
            this.f639Ooo = L11I.this.new C0439il();
            this.f640o0o0 = false;
            this.f637O8oO888 = lli1ll;
            this.f638O8 = obj;
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.p.L丨1丨1丨I$l丨Li1LL, reason: invalid class name */
    public enum lLi1LL {
        SYSDATATYPE_NONE,
        SYSDATATYPE_KEY,
        SYSDATATYPE_END
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.p.L丨1丨1丨I$丨il, reason: invalid class name and case insensitive filesystem */
    public class C0439il {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public int f646O8oO888 = 0;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public int f648Ooo = 0;

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public long f647O8 = 0;

        public C0439il() {
        }

        public String toString() {
            return "VDIPSysDataNormalInfo{Code=" + this.f646O8oO888 + ", Action=" + this.f648Ooo + ", ActTimeUs=" + this.f647O8 + '}';
        }
    }

    private L11I() {
        m523Ooo(false);
        this.f584o0O0O = new Handler(Looper.getMainLooper());
    }

    @RequiresApi(api = 23)
    /* JADX INFO: renamed from: O〇o8ooOo〇, reason: contains not printable characters */
    public static int m456Oo8ooOo() {
        List<ActivityManager.RunningTaskInfo> runningTasks = m457oo0OOO8().f570OO8.getRunningTasks(5);
        if (runningTasks.isEmpty()) {
            return -1;
        }
        for (int i7 = 0; i7 < runningTasks.size(); i7++) {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:runDaemon][tasks[" + i7 + "]=" + runningTasks.get(i7).topActivity + "+[002]");
        }
        return runningTasks.get(0).id;
    }

    /* JADX INFO: renamed from: oo0〇OO〇O8, reason: contains not printable characters */
    public static L11I m457oo0OOO8() {
        return f567oO00O;
    }

    public int O8() throws RemoteException {
        try {
            if (m457oo0OOO8().Oo() != null) {
                return m396O8oO888().resumeStation(Process.myPid());
            }
        } catch (RemoteException e7) {
            m451O8oO888((Throwable) e7);
        }
        return -1;
    }

    /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
    public final int m494OO8() {
        LlLLL.m693O8oO888("FCentralManager", "destoryVirtualDisplay");
        f569O80 = true;
        return 0;
    }

    public FProcessInfo Oo() throws RemoteException {
        try {
            return com.carbit.carbox.CBCore.a.IL1Iii.m36O8oO888(false) != null ? m396O8oO888().getCurrentVDIPProcessInfo(Process.myPid(), Process.myPid(), com.carbit.carbox.CBCore.a.IL1Iii.m46oO(), com.carbit.carbox.CBCore.a.IL1Iii.m42O()) : m396O8oO888().getCurrentVDIPProcessInfo(Process.myPid(), Process.myPid(), null, null);
        } catch (RemoteException e7) {
            m451O8oO888((Throwable) e7);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0026, code lost:
    
        r0 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int OoO08o() throws android.os.RemoteException {
        /*
            r1 = this;
            com.carbit.carbox.CBCore.p.L丨1丨1丨I r0 = m457oo0OOO8()     // Catch: android.os.RemoteException -> L17
            com.carbit.carboxcore.core.system.pm.FProcessInfo r0 = r0.Oo()     // Catch: android.os.RemoteException -> L17
            if (r0 == 0) goto L19
            com.carbit.carbox.CBCore.p.L丨1丨1丨I r0 = m457oo0OOO8()     // Catch: android.os.RemoteException -> L17
            com.carbit.carboxcore.core.system.pm.FProcessInfo r0 = r0.Oo()     // Catch: android.os.RemoteException -> L17
            int r0 = r0.m1000o0o0()     // Catch: android.os.RemoteException -> L17
            goto L26
        L17:
            r0 = move-exception
            goto L22
        L19:
            com.carbit.carboxcore.core.system.pm.FSurfaceInfo r0 = r1.m497O0O8Oo()     // Catch: android.os.RemoteException -> L17
            if (r0 != 0) goto L25
            r0 = 1000(0x3e8, float:1.401E-42)
            goto L26
        L22:
            r1.m451O8oO888(r0)
        L25:
            r0 = -1
        L26:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.carbit.carbox.CBCore.p.L11I.OoO08o():int");
    }

    /* JADX INFO: renamed from: Oo〇, reason: contains not printable characters */
    public int m495Oo() {
        try {
            if (m457oo0OOO8().o8o0() <= 0) {
                return -1;
            }
            LlLLL.m693O8oO888("FCentralManager", "tofrontPLWindow: moveTaskToFront to MainApp");
            m480O8oO888(m457oo0OOO8().o8o0(), 1);
            return -1;
        } catch (RemoteException e7) {
            throw new RuntimeException(e7);
        }
    }

    /* JADX INFO: renamed from: O〇, reason: contains not printable characters */
    public void m496O() throws RemoteException {
        LlLLL.m693O8oO888("FCentralManager", "regStation() mIsRegStation=" + this.f581Ooo + ", mVDIPIMEistener=" + this.Oo);
        if (this.f581Ooo) {
            return;
        }
        try {
            LlLLL.m694O8oO888("FCentralManager", "regStation()", new Throwable("getStackTrace"));
            if (m396O8oO888().regStation(Process.myPid(), this.f572Oo8ooOo) == 0) {
                m523Ooo(true);
            }
        } catch (RemoteException e7) {
            m523Ooo(false);
            m451O8oO888((Throwable) e7);
        }
    }

    /* JADX INFO: renamed from: O〇0O8Oo, reason: contains not printable characters */
    public FSurfaceInfo m497O0O8Oo() throws RemoteException {
        try {
            return m396O8oO888().getSurfaceInfo();
        } catch (RemoteException e7) {
            m451O8oO888((Throwable) e7);
            return null;
        }
    }

    /* JADX INFO: renamed from: O〇80Oo0O, reason: contains not printable characters */
    public FBootData m498O80Oo0O() throws RemoteException {
        try {
            return m396O8oO888().getBootData();
        } catch (RemoteException e7) {
            m451O8oO888((Throwable) e7);
            return null;
        }
    }

    /* JADX INFO: renamed from: O〇8O08OOo, reason: contains not printable characters */
    public IBinder m499O8O08OOo() throws RemoteException {
        try {
            return m396O8oO888().getVDipWinToken();
        } catch (RemoteException e7) {
            m451O8oO888((Throwable) e7);
            return null;
        }
    }

    /* JADX INFO: renamed from: O〇oO, reason: contains not printable characters */
    public int m500OoO() throws RemoteException {
        LlLLL.m693O8oO888("FCentralManager", "setStationWinHome: VDIPProcessList.size()=" + f549O0O8Oo.size());
        if (f549O0O8Oo.size() == 1) {
            iILLL1 iilll1 = f549O0O8Oo.get(0).f610Oo8ooOo.get("SYSDATA_KEY_BACK");
            LlLLL.m693O8oO888("FCentralManager", "setStationWinHome: fSysData=" + iilll1 + ", uptimeMillis=" + SystemClock.uptimeMillis());
            if (iilll1 != null && (iilll1.m544O8() || (!iilll1.m544O8() && SystemClock.uptimeMillis() - iilll1.m543O8oO888().f647O8 < 800))) {
                LlLLL.m693O8oO888("FCentralManager", "setStationWinHome: setStationWinStatus DEF_STATION_WINSTATUS_HOME");
                return m510O8(100);
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: O〇〇〇o, reason: contains not printable characters */
    public int m501Oo() {
        if (m457oo0OOO8().f574o0o8 <= 10000 || m457oo0OOO8().f574o0o8 >= 10999) {
            return -1;
        }
        return m457oo0OOO8().f574o0o8;
    }

    /* JADX INFO: renamed from: o0o8〇, reason: contains not printable characters */
    public boolean m502o0o8() throws RemoteException {
        boolean isProcessDestory = false;
        if (m457oo0OOO8().m497O0O8Oo() == null) {
            return false;
        }
        try {
            if (m396O8oO888() == null) {
                return false;
            }
            isProcessDestory = m396O8oO888().getIsProcessDestory(0, null, null);
            LlLLL.m695O8("FCentralManager", "FAN:VS:[core_checkSysEnv][ret=" + isProcessDestory + "][005-003]");
            return isProcessDestory;
        } catch (RemoteException e7) {
            m451O8oO888((Throwable) e7);
            return isProcessDestory;
        }
    }

    public int o8o0() throws RemoteException {
        try {
            if (m396O8oO888().getSurfaceInfo() != null) {
                return m396O8oO888().getSurfaceInfo().m1007O8();
            }
        } catch (RemoteException e7) {
            m451O8oO888((Throwable) e7);
        }
        return -1;
    }

    public int oOO0808() throws RemoteException {
        try {
            if (m457oo0OOO8().Oo() != null) {
                return m396O8oO888().unregStation(Process.myPid());
            }
        } catch (RemoteException e7) {
            m451O8oO888((Throwable) e7);
        }
        return -1;
    }

    /* JADX INFO: renamed from: o〇0〇8o〇, reason: contains not printable characters */
    public int m503o08o() {
        try {
            return m396O8oO888().getCurrentVDIPProcessInitStatus(null, null, Process.myPid(), Process.myTid());
        } catch (RemoteException e7) {
            throw new RuntimeException(e7);
        }
    }

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public int m50400oOOo() throws RemoteException {
        int i7;
        LlLLL.m695O8("FCentralManager", "FAN:VS:[destoryCurrentVDIPProcess][Process.myPid()=" + Process.myPid() + "][001]");
        try {
            m494OO8();
            if (m400oO()) {
                m396O8oO888().destoryCurrentVDIPProcess(Process.myPid(), null);
            } else {
                LlLLL.Oo0("FCentralManager", "destoryCurrentVDIPProcess: Service disConnected, return!");
            }
            i7 = 0;
        } catch (RemoteException e7) {
            m451O8oO888((Throwable) e7);
            i7 = -1;
        }
        f543O0o = true;
        m477O8oO888("", -1, 0);
        LlLLL.m695O8("FCentralManager", "FAN:VS:[destoryCurrentVDIPProcess][Process.myPid()=" + Process.myPid() + "][004e]");
        return i7;
    }

    /* JADX INFO: renamed from: 〇0oo0〇o, reason: contains not printable characters */
    public int m5050oo0o() throws RemoteException {
        int iM538 = m538(oOO0808);
        if (iM538 > 0) {
            oOO0808 = null;
        }
        return iM538;
    }

    /* JADX INFO: renamed from: 〇80o, reason: contains not printable characters */
    public int m50680o() {
        int i7;
        Ll1 ll1;
        LlLLL.m695O8("FCentralManager", "FAN:VS:[refreshWin][putVDIPProcessList:mPendingRefreshWinProcessInfo=" + OoO08o + "][000]");
        ILL ill = OoO08o;
        if (ill == null || (ll1 = ill.f608OO8) == null || ll1.f634o0O0O != 0) {
            i7 = -1;
        } else {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[refreshWin][putVDIPProcessList:mPendingRefreshWinProcessInfo=" + OoO08o + "][001]");
            com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii.m639O8oO888().getInstance(OoO08o.f608OO8.f627O8oO888).f808O8oO888.m118Ooo().get()).f776Oo.m114O8oO888(com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii.m639O8oO888().getInstance(OoO08o.f608OO8.f627O8oO888).f808O8oO888.m118Ooo().get()).f802oO.m118Ooo(), Integer.valueOf(OoO08o.f61300oOOo.f632o0o0), Boolean.valueOf(OoO08o.f61300oOOo.f633oO));
            OoO08o = null;
            i7 = 0;
        }
        Oo0(1000);
        return i7;
    }

    /* JADX INFO: renamed from: 〇8〇0, reason: contains not printable characters */
    public final int m50780() throws RemoteException {
        try {
            return m396O8oO888().getStationWinStatus(Process.myPid());
        } catch (RemoteException e7) {
            m451O8oO888((Throwable) e7);
            return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0044  */
    /* JADX INFO: renamed from: 〇8〇〇00, reason: contains not printable characters */
    public final int m508800() {
        Ll1 ll1;
        if (m457oo0OOO8().f579O8 == null) {
            return -1;
        }
        ArrayList<ILL> arrayList = f549O0O8Oo;
        if (arrayList.get(arrayList.size() - 1).f608OO8 != null) {
            ArrayList<ILL> arrayList2 = f549O0O8Oo;
            if (arrayList2.get(arrayList2.size() - 1).f608OO8.f627O8oO888 != null) {
                ArrayList<ILL> arrayList3 = f549O0O8Oo;
                ll1 = arrayList3.get(arrayList3.size() - 1).f608OO8;
            } else {
                ArrayList<ILL> arrayList4 = f549O0O8Oo;
                ll1 = arrayList4.get(arrayList4.size() - 1).f61300oOOo;
            }
        } else {
            ArrayList<ILL> arrayList5 = f549O0O8Oo;
            ll1 = arrayList5.get(arrayList5.size() - 1).f61300oOOo;
        }
        m536o0O0O(ll1.f627O8oO888);
        m495Oo();
        return 0;
    }

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public int m509O() throws RemoteException {
        int iM501Oo = m457oo0OOO8().m501Oo();
        if (iM501Oo == 10002) {
            m457oo0OOO8().O8();
            return -1;
        }
        if (iM501Oo != 10004) {
            return -1;
        }
        m523Ooo(false);
        m457oo0OOO8().m496O();
        return -1;
    }

    /* JADX INFO: renamed from: 〇O8O00oo〇, reason: contains not printable characters */
    public int m513O8O00oo() throws RemoteException {
        try {
            return m396O8oO888().getVDIPId();
        } catch (RemoteException e7) {
            m451O8oO888((Throwable) e7);
            return -1;
        }
    }

    /* JADX INFO: renamed from: 〇OO〇〇〇0, reason: contains not printable characters */
    public int m514OO0() throws RemoteException {
        return m510O8(-100);
    }

    /* JADX INFO: renamed from: 〇O〇, reason: contains not printable characters */
    public int m526O() throws RemoteException {
        try {
            return m396O8oO888().getVDipWinType();
        } catch (RemoteException e7) {
            m451O8oO888((Throwable) e7);
            return -1;
        }
    }

    /* JADX INFO: renamed from: 〇o08o, reason: contains not printable characters */
    public boolean m527o08o() throws RemoteException {
        return m50780() == 100;
    }

    /* JADX INFO: renamed from: 〇o8OOoO0, reason: contains not printable characters */
    public final int m530o8OOoO0() {
        if (m457oo0OOO8().Oo0 == null || m457oo0OOO8().f578O == null) {
            return -1;
        }
        m457oo0OOO8().Oo0.sendMessageDelayed(m457oo0OOO8().f578O, 10L);
        m457oo0OOO8().Oo0 = null;
        m457oo0OOO8().f578O = null;
        return -1;
    }

    /* JADX INFO: renamed from: 〇oO00O, reason: contains not printable characters */
    public int m534oO00O() {
        try {
            if (m396O8oO888() != null) {
                return m396O8oO888().getVDIPMainPid(null, null, 0);
            }
            return -1;
        } catch (RemoteException e7) {
            throw new RuntimeException(e7);
        }
    }

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public ILL m535o0O0O() {
        ILL ill = new ILL();
        ill.f607O8oO888 = null;
        if (ill.f610Oo8ooOo != null) {
            iILLL1 iilll1 = new iILLL1(lLi1LL.SYSDATATYPE_KEY, null);
            iilll1.m543O8oO888().f646O8oO888 = 4;
            ill.f610Oo8ooOo.put("SYSDATA_KEY_BACK", iilll1);
        }
        LlLLL.m693O8oO888("FCentralManager", "createVDIPProcessInfo: ret=" + ill);
        return ill;
    }

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public int m537() {
        try {
            FSurfaceInfo fSurfaceInfoM497O0O8Oo = m497O0O8Oo();
            LlLLL.m695O8("FCentralManager", "FAN:VS:[createVirtualDisplay][fSurfaceInfo.width=" + f569O80 + "][000]");
            LlLLL.m695O8("FCentralManager", "FAN:VS:[createVirtualDisplay][fSurfaceInfo.width=" + fSurfaceInfoM497O0O8Oo + "][000-001]");
            if (!f569O80 || m513O8O00oo() >= 0 || fSurfaceInfoM497O0O8Oo == null || fSurfaceInfoM497O0O8Oo.m1011o0o0() == null) {
                if (f569O80) {
                    LlLLL.m693O8oO888("FCentralManager", "createVirtualDisplay: new process, onCreateVirtualDisplayCompleted");
                    m530o8OOoO0();
                    f569O80 = false;
                } else {
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[createVirtualDisplay][getVDIPId()=" + m513O8O00oo() + ",fSurfaceInfo.getSuface()=" + fSurfaceInfoM497O0O8Oo.m1011o0o0() + "][003-001]");
                    m530o8OOoO0();
                }
                return -1;
            }
            o8 = ImageReader.newInstance(fSurfaceInfoM497O0O8Oo.m1013oO(), fSurfaceInfoM497O0O8Oo.m1009Ooo(), f555o8O08, f546O8);
            f55888O8008 = fSurfaceInfoM497O0O8Oo.m1011o0o0();
            LlLLL.m695O8("FCentralManager", "FAN:VS:[createVirtualDisplay][fSurfaceInfo.width=" + fSurfaceInfoM497O0O8Oo.m1013oO() + "][002]");
            DisplayManager displayManager = (DisplayManager) com.carbit.carboxcore.IL1Iii.m79800oOOo().getSystemService("display");
            f5608o00 = displayManager;
            displayManager.registerDisplayListener(this.f57780, null);
            f5598OOO = f5608o00.createVirtualDisplay("fan_VirtualDisplay", fSurfaceInfoM497O0O8Oo.m1013oO(), fSurfaceInfoM497O0O8Oo.m1009Ooo(), fSurfaceInfoM497O0O8Oo.m1004O8oO888(), f55888O8008, f564o0);
            LlLLL.m695O8("FCentralManager", "FAN:VS:[createVirtualDisplay][fSurfaceInfo.getSuface()=" + fSurfaceInfoM497O0O8Oo.m1011o0o0() + "][003]");
            f569O80 = false;
            return 0;
        } catch (RemoteException e7) {
            throw new RuntimeException(e7);
        }
    }

    public static Ll1 Oo0(Object obj) {
        LlLLL.m693O8oO888("FCentralManager", "serachSubViewRootByView: _obj=" + obj);
        LlLLL.m693O8oO888("FCentralManager", "serachSubViewRootByView: VDIPProcessList.size=" + f549O0O8Oo.size());
        Ll1 ll1 = null;
        for (int i7 = 0; i7 < f549O0O8Oo.size(); i7++) {
            ILL ill = f549O0O8Oo.get(i7);
            LlLLL.m693O8oO888("FCentralManager", "serachSubViewRootByView: processInfo=" + ill);
            Ll1 ll2 = ill.f61300oOOo;
            if (ll2.f627O8oO888 == obj) {
                ll1 = ll2;
                break;
            }
            if (!ill.f614O.isEmpty()) {
                for (int i8 = 0; i8 < ill.f614O.size(); i8++) {
                    if (ill.f614O.get(i8).f627O8oO888 == obj) {
                        ll1 = ill.f614O.get(i8);
                        break;
                    }
                }
            }
        }
        LlLLL.m693O8oO888("FCentralManager", "serachSubViewRootByView: ret=" + ll1);
        return ll1;
    }

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public static ILL m458O(Object obj) {
        LlLLL.m693O8oO888("FCentralManager", "========> serachVDIPProcessInfoItemByView: _obj=" + obj);
        ILL ill = null;
        if (obj != null) {
            LlLLL.m693O8oO888("FCentralManager", "serachVDIPProcessInfoItemByView: VDIPProcessList.size=" + f549O0O8Oo.size());
            for (int i7 = 0; i7 < f549O0O8Oo.size(); i7++) {
                ILL ill2 = f549O0O8Oo.get(i7);
                LlLLL.m693O8oO888("FCentralManager", "serachVDIPProcessInfoItemByView: processInfo.ViewObj.SubViewObj=" + ill2);
                if (ill2.f61300oOOo.f627O8oO888 == obj) {
                    ill = ill2;
                    break;
                }
                if (!ill2.f614O.isEmpty()) {
                    for (int i8 = 0; i8 < ill2.f614O.size(); i8++) {
                        if (ill2.f614O.get(i8).f627O8oO888 == obj) {
                            ill = ill2;
                            break;
                        }
                    }
                }
            }
        }
        LlLLL.m693O8oO888("FCentralManager", "serachVDIPProcessInfoItemByView: ret=" + ill);
        return ill;
    }

    @Override // com.carbit.carbox.CBCore.p.ILL
    /* JADX INFO: renamed from: 〇O8 */
    public String mo360O8() {
        return "central_management";
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m523Ooo(boolean z6) {
        LlLLL.m693O8oO888("FCentralManager", "changeIsRegStation: mIsRegStation=" + this.f581Ooo + ", isRegStation=" + z6);
        this.f581Ooo = z6;
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public void m529o0o0(String str, int i7, int i8) throws RemoteException {
        LlLLL.m693O8oO888("FCentralManager", "onIMEEventACK: _str=" + str + " ,_param1=" + i7 + " ,_param2=" + i8);
        m396O8oO888().onIMEEventACK(str, i7, i8);
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public void m533oO(Object obj) throws RemoteException {
        int i7;
        Ll1 ll1;
        Ll1 ll2;
        ArrayList<Ll1> arrayList;
        int i8;
        ILL illM458O = m458O(obj);
        OoO08o = null;
        LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:putVDIPProcessList:removeVDIPProcessInfoListItem][_obj=" + obj + "][000]");
        if (illM458O != null) {
            if (illM458O.f61300oOOo.f627O8oO888 != obj) {
                int i9 = 0;
                while (true) {
                    i7 = -1;
                    if (i9 >= illM458O.f614O.size()) {
                        break;
                    }
                    if (illM458O.f614O.get(i9).f627O8oO888 == obj) {
                        Ll1 ll3 = illM458O.f614O.get(i9);
                        if (ll3 != null) {
                            if (ll3.f627O8oO888 == illM458O.f608OO8.f627O8oO888) {
                                LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:putVDIPProcessList:removeVDIPProcessInfoListItem][FrontViewObj=" + illM458O.f608OO8.f627O8oO888 + "][TEST_000]");
                                if (illM458O.f614O.size() > 1) {
                                    LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:removeVDIPProcessInfoListItem][SubViewRootObjList.size()=" + illM458O.f614O.size() + "][TEST_000_001]");
                                    if (i9 > 0) {
                                        LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:removeVDIPProcessInfoListItem][j=" + i9 + "][TEST_000_002]");
                                        arrayList = illM458O.f614O;
                                        i8 = i9 - 1;
                                    } else if (i9 == 0) {
                                        LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:removeVDIPProcessInfoListItem][j=" + i9 + "][TEST_000_003]");
                                        arrayList = illM458O.f614O;
                                        i8 = i9 + 1;
                                    }
                                    ll2 = arrayList.get(i8);
                                    illM458O.f608OO8 = ll2;
                                } else if (illM458O.f614O.size() <= 1) {
                                    LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:removeVDIPProcessInfoListItem][SubViewRootObjList.size()=" + illM458O.f614O.size() + "][TEST_000_004]");
                                    ll2 = illM458O.f61300oOOo;
                                    illM458O.f608OO8 = ll2;
                                }
                            }
                            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:putVDIPProcessList:removeVDIPProcessInfoListItem][FrontViewObj=" + illM458O.f608OO8.f627O8oO888 + "][TEST_000_005]");
                            i7 = ll3.f629O;
                            com.carbit.carboxcore.fake.service.IL1Iii iL1Iii = ll3.f635;
                            if (iL1Iii != null) {
                                iL1Iii.m1321O8();
                                ll3.f635 = null;
                            }
                            illM458O.f614O.remove(ll3);
                        }
                        Object obj2 = illM458O.f608OO8.f627O8oO888;
                        if (obj2 != null) {
                            m536o0O0O(obj2);
                        } else if (f549O0O8Oo.size() > 1) {
                            ILL illM458O2 = m458O(illM458O.f612oo0OOO8);
                            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:putVDIPProcessList:removeVDIPProcessInfoListItem][processInfo_index=" + f549O0O8Oo.indexOf(illM458O) + "][TEST_000_005-001]");
                            if (illM458O2 != null) {
                                LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:putVDIPProcessList:removeVDIPProcessInfoListItem][tmpprocessInfo=" + illM458O2.f608OO8.f627O8oO888 + "][TEST_000_005-002]");
                                obj2 = illM458O2.f608OO8.f627O8oO888;
                                m536o0O0O(obj2);
                            }
                        }
                        LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:putVDIPProcessList:removeVDIPProcessInfoListItem][FrontViewObj=" + illM458O.f608OO8.f627O8oO888 + "][TEST_000_005_003]");
                        break;
                    }
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:putVDIPProcessList:removeVDIPProcessInfoListItem][FrontViewObj=" + illM458O.f608OO8.f627O8oO888 + "][TEST_000_006]");
                    i9++;
                }
                if (illM458O.f616Ooo != null && (ll1 = illM458O.f608OO8) != null && ll1.f627O8oO888 != null && com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii.m639O8oO888().getInstance(illM458O.f608OO8.f627O8oO888).f808O8oO888.m118Ooo().get()) != null && com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii.m639O8oO888().getInstance(illM458O.f608OO8.f627O8oO888).f808O8oO888.m118Ooo().get()).f802oO.m118Ooo() != null && i7 != 1000) {
                    OoO08o = illM458O;
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:putVDIPProcessList:removeVDIPProcessInfoListItem][FrontViewObj=" + illM458O.f608OO8.f627O8oO888 + "][TEST]");
                }
            } else {
                LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:putVDIPProcessList:removeVDIPProcessInfoListItem][_obj=" + obj + "][TEST_000_007]");
                com.carbit.carboxcore.fake.service.IL1Iii iL1Iii2 = illM458O.f61300oOOo.f635;
                if (iL1Iii2 != null) {
                    iL1Iii2.m1321O8();
                    illM458O.f61300oOOo.f635 = null;
                }
                f549O0O8Oo.remove(illM458O);
                if (f549O0O8Oo.size() == 0) {
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:putVDIPProcessList:removeVDIPProcessInfoListItem][VDIPProcessList.size=" + f549O0O8Oo.size() + "][TEST_000_008]");
                    m457oo0OOO8().oOO0808();
                } else {
                    m508800();
                }
                illM458O = null;
            }
        }
        LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:putVDIPProcessList:removeVDIPProcessInfoListItem][processInfo=" + illM458O + "][TEST_004e]");
    }

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public final void m536o0O0O(Object obj) {
        LlLLL.m699o0o0("FCentralManager", "setCurrentRootView: mCurrentRootView=" + this.f579O8 + ", viewRootImplW=" + obj);
        this.f579O8 = obj;
    }

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public final int m538(Object obj) throws RemoteException {
        Activity activity;
        LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:relayout.afterHook][g_tmpviewobj=" + obj + "][001]");
        if (obj == null) {
            return -1;
        }
        LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:relayout.afterHook][g_tmpviewobj=" + obj + "][001-001]");
        m466Ooo(com.carbit.carboxcore.IL1Iii.m79800oOOo().getPackageName());
        ILL illM458O = m458O(obj);
        if (illM458O != null && (activity = illM458O.f616Ooo) != null && !activity.toString().contains("XXXcom.example.my_virtualdisplay.MainActivity@") && com.carbit.carboxcore.IL1Iii.m795OO8().m498O80Oo0O() != null && com.carbit.carboxcore.IL1Iii.m795OO8().m498O80Oo0O().m984O8oO888() != null) {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:relayout.afterHook][activity=" + illM458O.f616Ooo + "][001-002]");
        }
        Ll1 ll1Oo0 = Oo0(obj);
        if (ll1Oo0 != null) {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:relayout.afterHook][subViewRoot=" + ll1Oo0.f627O8oO888 + "][001-003]");
            Rect rectM463Ooo = (com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii.m639O8oO888().getInstance(obj) == null || com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii.m639O8oO888().getInstance(obj).f808O8oO888.m118Ooo().get()) == null) ? null : m463Ooo(obj);
            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:relayout.afterHook][rect=" + rectM463Ooo + "][001-004]");
            if (rectM463Ooo != null) {
                ll1Oo0.Oo0.set(rectM463Ooo);
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static boolean m461O8(Object obj) {
        boolean z6;
        Throwable th;
        WeakReference<Object> weakReferenceM118Ooo;
        Object obj2;
        View viewM118Ooo;
        boolean z7;
        String str;
        boolean z8 = false;
        if (obj != null) {
            try {
                com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii iL1Iii = com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii.m639O8oO888().getInstance(obj);
                if (iL1Iii != null && iL1Iii.f808O8oO888.m124O8oO888() && (weakReferenceM118Ooo = iL1Iii.f808O8oO888.m118Ooo()) != null && (obj2 = weakReferenceM118Ooo.get()) != null && (viewM118Ooo = com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(obj2).Oo.m118Ooo()) != null) {
                    if (viewM118Ooo.getVisibility() == 0) {
                        z7 = true;
                        if (TextUtils.equals("com.android.internal.policy.DecorView", viewM118Ooo.getClass().getCanonicalName())) {
                            Window window = (Window) FRDecorView.get().getInstance(viewM118Ooo).mWindow.m118Ooo();
                            if (window == null || window.getAttributes() == null) {
                                try {
                                    str = "isWindowTouchable: decorView is VISIBLE, phoneWindow=" + window + ", viewRootImpl=" + obj2 + ", decorView=" + viewM118Ooo;
                                } catch (Throwable th2) {
                                    th = th2;
                                    z6 = z7;
                                    LlLLL.m698Ooo("FCentralManager", "isWindowTouchable: ", th);
                                    z8 = z6;
                                }
                            } else {
                                WindowManager.LayoutParams attributes = window.getAttributes();
                                int i7 = attributes.flags;
                                z6 = (i7 & 16) == 0 && (i7 & 8) == 0 && (i7 & 32) == 0;
                                try {
                                    LlLLL.m693O8oO888("FCentralManager", "isWindowTouchable: decorView is VISIBLE, attrs.flags=" + String.format("0x%04x", Integer.valueOf(attributes.flags)) + ", viewRootImpl=" + obj2 + ", decorView=" + viewM118Ooo);
                                } catch (Throwable th3) {
                                    th = th3;
                                    LlLLL.m698Ooo("FCentralManager", "isWindowTouchable: ", th);
                                }
                                z8 = z6;
                            }
                        } else {
                            LlLLL.m693O8oO888("FCentralManager", "isWindowTouchable: decorView is VISIBLE, decorView=" + viewM118Ooo);
                        }
                        z8 = z7;
                    } else {
                        z7 = false;
                        str = "isWindowTouchable: decorView.getVisibility()=" + viewM118Ooo.getVisibility() + ", viewRootImpl=" + obj2 + ", decorView=" + viewM118Ooo;
                    }
                    LlLLL.Oo0("FCentralManager", str);
                    z8 = z7;
                }
            } catch (Throwable th4) {
                z6 = false;
                th = th4;
            }
        }
        LlLLL.m693O8oO888("FCentralManager", "isWindowTouchable: isTouchAble=" + z8 + ", w=" + obj);
        return z8;
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static void m469o0o0(Object obj) {
        com.carbit.carbox.CBCore.a0.ILil iLil;
        if (obj == null || (iLil = com.carbit.carbox.CBCore.d0.I1I.f218oO) == null || iLil.m104O8oO888() != obj.getClass()) {
            LlLLL.m693O8oO888("FCentralManager", "printClientTransaction: return _clientTransaction=" + obj);
            return;
        }
        com.carbit.carbox.CBCore.d0.I1I iL1Iii = com.carbit.carbox.CBCore.d0.I1I.m163O8oO888().getInstance(obj);
        if (iL1Iii == null) {
            return;
        }
        LlLLL.m693O8oO888("FCentralManager", "printClientTransaction: ====> mActivityToken=" + iL1Iii.f220O8.m118Ooo());
        Object objM118Ooo = iL1Iii.f222o0o0.m118Ooo();
        LlLLL.m693O8oO888("FCentralManager", "printClientTransaction: mLifecycleStateRequest=" + objM118Ooo);
        if (com.carbit.carbox.CBCore.y.IL.m755o0o8() && objM118Ooo != null && com.carbit.carbox.CBCore.d0.ILil.f226O8oO888.m104O8oO888().isAssignableFrom(objM118Ooo.getClass())) {
            LlLLL.m693O8oO888("FCentralManager", "printClientTransaction:    mLifecycleStateRequest.activityToken=" + com.carbit.carbox.CBCore.d0.ILil.f227Ooo.m121O8oO888(objM118Ooo, new Object[0]));
        }
        List<Object> listM118Ooo = (com.carbit.carbox.CBCore.y.IL.m755o0o8() ? iL1Iii.f221Ooo : iL1Iii.f219O8oO888).m118Ooo();
        StringBuilder sb = new StringBuilder();
        sb.append("printClientTransaction: clientTransactionItemList size=");
        sb.append(listM118Ooo != null ? listM118Ooo.size() : 0);
        LlLLL.m693O8oO888("FCentralManager", sb.toString());
        if (listM118Ooo == null || listM118Ooo.isEmpty()) {
            return;
        }
        for (Object obj2 : listM118Ooo) {
            LlLLL.m693O8oO888("FCentralManager", "printClientTransaction:    item=" + obj2);
            if (com.carbit.carbox.CBCore.y.IL.m755o0o8() && obj2 != null && com.carbit.carbox.CBCore.d0.ILil.f226O8oO888.m104O8oO888().isAssignableFrom(obj2.getClass())) {
                LlLLL.m693O8oO888("FCentralManager", "printClientTransaction:        item.activityToken=" + com.carbit.carbox.CBCore.d0.ILil.f227Ooo.m121O8oO888(obj2, new Object[0]));
            }
        }
    }

    public int Oo0(int i7) {
        try {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[CreateVirtualDisplay:tofrontPLWindowASYN][id=" + m457oo0OOO8().o8o0() + "][001]");
            if (m457oo0OOO8().o8o0() <= 0) {
                return -1;
            }
            new Thread(new ILil(i7));
            return -1;
        } catch (RemoteException e7) {
            throw new RuntimeException(e7);
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public int m517Ooo(String str, int i7, int i8) {
        LlLLL.m693O8oO888("FCentralManager", "dispatchVDIPIMEEventACK _str=" + str + ",_param1=" + i7 + ",_param2=" + i8);
        if (str == null) {
            return -1;
        }
        LlLLL.m695O8("FCentralManager", "FAN:VS:[testLiteIME:Client:onIMEEventACK][mIMECurTextView=" + i7 + "][002]");
        if (i7 == 1000) {
            IInputMethodManagerProxy.m1304Oo();
            return 0;
        }
        if (i7 == 1001) {
            IInputMethodManagerProxy.m1298O8oO888(i8);
            return 0;
        }
        if (i8 > 0) {
            IInputMethodManagerProxy.m1299O8oO888(i8, 0);
        }
        IInputMethodManagerProxy.m1300O8oO888((CharSequence) str);
        return 0;
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public int m531oO(IBinder iBinder) throws RemoteException {
        if (m467o0o0(iBinder) != null) {
            return -1;
        }
        LlLLL.m695O8("FCentralManager", "FAN:VS:[Test_win_isResponseHomeSysKey_down:setStationWinHome][_token=" + iBinder + "][001]");
        return m500OoO();
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static ILL m467o0o0(IBinder iBinder) {
        ILL ill;
        LlLLL.m693O8oO888("FCentralManager", "serachVDIPProcessInfoItemByToken: _token=" + iBinder);
        LlLLL.m693O8oO888("FCentralManager", "serachVDIPProcessInfoItemByToken: VDIPProcessList.size=" + f549O0O8Oo.size());
        for (int i7 = 0; i7 < f549O0O8Oo.size(); i7++) {
            ill = f549O0O8Oo.get(i7);
            LlLLL.m693O8oO888("FCentralManager", "serachVDIPProcessInfoItemByToken: processInfo=" + ill);
            if (ill.f612oo0OOO8 == iBinder) {
                LlLLL.m693O8oO888("FCentralManager", "serachVDIPProcessInfoItemByToken: ret=" + ill);
                return ill;
            }
        }
        ill = null;
        LlLLL.m693O8oO888("FCentralManager", "serachVDIPProcessInfoItemByToken: ret=" + ill);
        return ill;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public void m512O8(String str, int i7, int i8) throws RemoteException {
        LlLLL.m693O8oO888("FCentralManager", "onIMEEvent: _str=" + str + " ,_param1=" + i7 + " ,_param2=" + i8);
        m396O8oO888().onIMEEvent(str, Process.myPid(), i7, i8);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public int m518Ooo(ArrayList<Message> arrayList, Message message) {
        Object objM447O8oO888;
        if (arrayList != null && message != null && (objM447O8oO888 = m447O8oO888(message.obj)) != null) {
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                if (m465Ooo(arrayList.get(i7).obj, objM447O8oO888.getClass().getCanonicalName()) != null) {
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:findMsgFromList:dispatchVDIPMsgStatck_DESTORY][index=" + i7 + ",objname=" + objM447O8oO888.getClass().getCanonicalName() + "][002]");
                    return i7;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public void m532oO(int i7) throws RemoteException {
        try {
            if (m457oo0OOO8().Oo() != null) {
                m457oo0OOO8().Oo().m996O8(i7);
            }
        } catch (RemoteException e7) {
            m451O8oO888((Throwable) e7);
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static Activity m460O8(IBinder iBinder) {
        if (iBinder != null) {
            return com.carbit.carbox.CBCore.a.IL1Iii.m33O8oO888(iBinder);
        }
        return null;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static Object m465Ooo(Object obj, String str) {
        com.carbit.carbox.CBCore.d0.I1I iL1Iii;
        if (obj == null || obj.getClass() != com.carbit.carbox.CBCore.d0.I1I.f218oO.m104O8oO888() || (iL1Iii = com.carbit.carbox.CBCore.d0.I1I.m163O8oO888().getInstance(obj)) == null || iL1Iii.f222o0o0.m118Ooo() == null) {
            return null;
        }
        Object objM118Ooo = iL1Iii.f222o0o0.m118Ooo();
        if ((objM118Ooo == null || objM118Ooo.getClass().getCanonicalName().contains(str)) && objM118Ooo != null) {
            return objM118Ooo;
        }
        return null;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m478O8oO888(ArrayList<Message> arrayList, Message message) {
        if (arrayList != null && message != null) {
            if (arrayList.size() == 0) {
                LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:findMsgFromList:dispatchVDIPMsgStatck_DESTORY][_list.size()=" + arrayList.size() + ",objname=" + m447O8oO888(message.obj) + ",_list=0][000-000]");
                arrayList.add(Message.obtain(message));
            } else if (m518Ooo(arrayList, message) < 0) {
                arrayList.add(Message.obtain(message));
                return 0;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final int m528o0o0(int i7) {
        if (i7 <= 0) {
            return -1;
        }
        this.f57600oOOo += i7;
        return 0;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m476O8oO888(String str) throws RemoteException {
        IFCentralManagerService iFCentralManagerServiceM396O8oO888;
        LlLLL.m693O8oO888("FCentralManager", "fan:vs:checkCurrentVDIPProcess: " + str);
        try {
            if (m457oo0OOO8().Oo() != null) {
                LlLLL.m693O8oO888("FCentralManager", "fan:vs:checkCurrentVDIPProcess: getCurrentVDIPProcessInfo != null");
                m494OO8();
                iFCentralManagerServiceM396O8oO888 = m396O8oO888();
            } else {
                if (str == null || com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m219O8oO888(str, com.carbit.carbox.CBCore.a.IL1Iii.Oo()) == null || com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m219O8oO888(str, com.carbit.carbox.CBCore.a.IL1Iii.Oo()).size() <= 0) {
                    return 0;
                }
                iFCentralManagerServiceM396O8oO888 = m396O8oO888();
            }
            iFCentralManagerServiceM396O8oO888.checkCurrentVDIPProcess(str, Process.myPid());
            return 0;
        } catch (RemoteException e7) {
            m451O8oO888((Throwable) e7);
            return 0;
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public int m511O8(String str) throws RemoteException {
        LlLLL.m693O8oO888("FCentralManager", "fan:vs:setCurrentProcessPkgName: _pkgname=" + str);
        try {
            return m396O8oO888().setCurrentVDIPProcessPkgName(str);
        } catch (RemoteException e7) {
            m451O8oO888((Throwable) e7);
            return -1;
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public ILL m520Ooo(IBinder iBinder) {
        ILL illM467o0o0 = m467o0o0(iBinder);
        if (illM467o0o0 == null) {
            illM467o0o0 = m535o0O0O();
        }
        LlLLL.m693O8oO888("FCentralManager", "getVDIPProcessInfoItem: ret=" + illM467o0o0);
        return illM467o0o0;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m450O8oO888(IBinder iBinder) throws RemoteException {
        Activity activityM460O8 = m460O8(iBinder);
        if (activityM460O8 != null) {
            if (f551O8O08OOo < 0 && !activityM460O8.toString().contains("XXXcom.example.my_virtualdisplay.MainActivity@") && !activityM460O8.toString().contains("org.qiyi.android.video.MainActivity@")) {
                activityM460O8.toString().contains("org.iqiyi.video.activity.PlayerActivity@");
            }
            if (activityM460O8.toString().contains("XXXcom.example.my_virtualdisplay.MainActivity@")) {
                LlLLL.m695O8("FCentralManager", "FAN:VS:[test:setDisplayInfo:checkVDIPInfo][getVDipWinToken=" + com.carbit.carboxcore.IL1Iii.m795OO8().m499O8O08OOo() + "][001]");
                if (f561800 == null || com.carbit.carboxcore.IL1Iii.m795OO8().m499O8O08OOo() != null || com.carbit.carboxcore.IL1Iii.m795OO8().m513O8O00oo() >= 0) {
                    return;
                }
                LlLLL.m695O8("FCentralManager", "FAN:VS:[test:setDisplayInfo:checkVDIPInfo][getVDIPId=" + com.carbit.carboxcore.IL1Iii.m795OO8().m513O8O00oo() + "][002]");
                FVDIPInfo fVDIPInfo = new FVDIPInfo();
                fVDIPInfo.m1017O8oO888(Process.myPid());
                fVDIPInfo.m1021Ooo(f563O);
                fVDIPInfo.m1018O8oO888(f561800);
                com.carbit.carboxcore.IL1Iii.m795OO8().m485O8oO888(fVDIPInfo);
                LlLLL.m695O8("FCentralManager", "FAN:VS:[checkVDIPInfo][mVDIPWinAttrs.token=" + f561800.token + "][002]");
            }
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static Rect m463Ooo(Object obj) {
        com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Rect> c0029ILil;
        Rect rectM118Ooo = null;
        if (obj == null) {
            return null;
        }
        com.carbit.carbox.CBCore.u0.lLi1LL iL1Iii = com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii.m639O8oO888().getInstance(obj).f808O8oO888.m118Ooo().get());
        if (com.carbit.carbox.CBCore.y.IL.m756oo0OOO8()) {
            Rect rectM118Ooo2 = iL1Iii.f783Oo.m118Ooo();
            Object objM118Ooo = iL1Iii.f79180.m118Ooo();
            LlLLL.m693O8oO888("FCentralManager", "getWindowRect: mWinFrame=" + rectM118Ooo2 + ", mTmpFrames=" + objM118Ooo);
            com.carbit.carbox.CBCore.c1.IL1Iii iL1Iii2 = com.carbit.carbox.CBCore.c1.IL1Iii.m158O8oO888().getInstance(objM118Ooo);
            if (iL1Iii2 != null) {
                c0029ILil = iL1Iii2.f205O8oO888;
            }
            LlLLL.m693O8oO888("FCentralManager", "getWindowRect: rect=" + rectM118Ooo + ", _obj=" + obj);
            return rectM118Ooo;
        }
        c0029ILil = com.carbit.carbox.CBCore.y.IL.m75700oOOo() ? iL1Iii.f781Oo8ooOo : iL1Iii.f783Oo;
        rectM118Ooo = c0029ILil.m118Ooo();
        LlLLL.m693O8oO888("FCentralManager", "getWindowRect: rect=" + rectM118Ooo + ", _obj=" + obj);
        return rectM118Ooo;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final int m510O8(int i7) throws RemoteException {
        int i8;
        LlLLL.m693O8oO888("FCentralManager", "setStationWinStatus: _winstatus=" + i7);
        synchronized (f554o0OoO) {
            try {
                m396O8oO888().setStationWinStatus(Process.myPid(), i7);
                i8 = 0;
            } catch (RemoteException e7) {
                m451O8oO888((Throwable) e7);
                i8 = -1;
            }
        }
        return i8;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static boolean m452O8oO888(IBinder iBinder, int i7) {
        LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:dispatchVDIPMsgStatck_DESTORY:checkVDIPMsgStatus][_token=" + iBinder + ",_processstate=" + i7 + "][000]");
        boolean z6 = false;
        if (iBinder != null) {
            boolean z7 = false;
            for (int i8 = 0; i8 < f549O0O8Oo.size(); i8++) {
                if (f549O0O8Oo.get(i8).f612oo0OOO8 == iBinder) {
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:dispatchVDIPMsgStatck_DESTORY:checkVDIPMsgStatus][act=" + f549O0O8Oo.get(i8).f616Ooo + ",size=" + f549O0O8Oo.get(i8).f615O8.size() + ",ProcessState=" + f549O0O8Oo.get(i8).f611o0o8.m541O8oO888() + "][001]");
                    if (f549O0O8Oo.get(i8).f619o0O0O) {
                        LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:dispatchVDIPMsgStatck_DESTORY:checkVDIPMsgStatus][act=" + f549O0O8Oo.get(i8).f616Ooo + ",size=" + f549O0O8Oo.get(i8).f615O8.size() + "][001-001]");
                        if (i7 == 1002) {
                            m462Ooo(f549O0O8Oo.get(i8).f617o0o0, "ResumeActivityItem");
                            if (f549O0O8Oo.get(i8).f611o0o8.m541O8oO888() < 1007 && f549O0O8Oo.get(i8).f611o0o8.m541O8oO888() >= 1002) {
                                m457oo0OOO8().Oo0(3000);
                                z7 = false;
                            }
                            f549O0O8Oo.get(i8).f611o0o8.m542O8oO888(i7);
                        } else if (i7 != 1006) {
                            f549O0O8Oo.get(i8).f619o0O0O = false;
                        } else {
                            m462Ooo(f549O0O8Oo.get(i8).f617o0o0, "StopActivityItem");
                        }
                        z7 = true;
                        f549O0O8Oo.get(i8).f611o0o8.m542O8oO888(i7);
                    } else {
                        LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:statck:checkVDIPMsgStatus][act=" + f549O0O8Oo.get(i8).f616Ooo + ",size=" + f549O0O8Oo.get(i8).f615O8.size() + "][002]");
                        if (i8 > 0) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("FAN:VS:[relayout:hook:view:life:statck:checkVDIPMsgStatus][act=");
                            int i9 = i8 - 1;
                            sb.append(f549O0O8Oo.get(i9).f616Ooo);
                            sb.append(",size=");
                            sb.append(f549O0O8Oo.get(i9).f615O8.size());
                            sb.append("][002-001]");
                            LlLLL.m695O8("FCentralManager", sb.toString());
                            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:statck:checkVDIPMsgStatus][isPending=" + f549O0O8Oo.get(i9).f619o0O0O + ",size=" + f549O0O8Oo.size() + "][003]");
                            if (f549O0O8Oo.get(i9).f619o0O0O && f549O0O8Oo.size() == i8 + 1 && f549O0O8Oo.get(i8).f615O8.size() > 1 && !f553o08o) {
                                LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:statck:checkVDIPMsgStatus][i=" + i8 + ",size=" + f549O0O8Oo.get(i8).f615O8.size() + "][003-001]");
                                f549O0O8Oo.get(i9).f619o0O0O = false;
                                Activity activity = f549O0O8Oo.get(i9).f616Ooo;
                                LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:statck:checkVDIPMsgStatus][act=" + f549O0O8Oo.get(i9).f616Ooo + ",size=" + f549O0O8Oo.get(i9).f615O8.size() + "][004]");
                            }
                        }
                    }
                }
            }
            z6 = z7;
        }
        LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:statck:checkVDIPMsgStatus][004e]");
        return z6;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static boolean m466Ooo(String str) {
        List<ActivityManager.RunningTaskInfo> runningTasks = m457oo0OOO8().f570OO8.getRunningTasks(1);
        return !runningTasks.isEmpty() && runningTasks.get(0).topActivity.getPackageName().equals(str);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    private void m451O8oO888(Throwable th) {
        th.printStackTrace();
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public boolean m525Ooo(Message message) throws RemoteException {
        return m491O8oO888(message);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m472O8oO888(Handler handler, Message message) {
        if (handler == null || message == null) {
            return -1;
        }
        this.Oo0 = handler;
        this.f578O = message;
        return m537();
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m521Ooo(KeyEvent keyEvent, int i7, int i8) throws RemoteException {
        m396O8oO888().onKeyEvent(keyEvent, i7, i8);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m477O8oO888(String str, int i7, int i8) {
        LlLLL.m693O8oO888("FCentralManager", "dispatchVDIPIMEEvent: _str=" + str + " ,_param1=" + i7 + " ,_param2=" + i8);
        StringBuilder sb = new StringBuilder();
        sb.append("FAN:VS:[testLiteIME:station:onIMEEvent][_str=");
        sb.append(str);
        sb.append(",_param1=");
        sb.append(i7);
        sb.append("][000]");
        LlLLL.m695O8("FCentralManager", sb.toString());
        LlLLL.m695O8("FCentralManager", "FAN:VS:[testLiteIME:station:onIMEEvent][_str=" + str + ",mVDIPIMEistener=" + m457oo0OOO8().Oo + "][000-001]");
        if (m457oo0OOO8().Oo == null) {
            return 0;
        }
        LlLLL.m695O8("FCentralManager", "FAN:VS:[testLiteIME:station:onIMEEvent][_str=" + str + ",_param1=" + i7 + "][001]");
        m457oo0OOO8().Oo.onStartVDIPIME(str, i7, i8);
        return 0;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m522Ooo(MotionEvent motionEvent, int i7, int i8) throws RemoteException {
        m396O8oO888().onTouchEvent(motionEvent, i7, i8);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m473O8oO888(KeyEvent keyEvent, int i7, int i8) {
        com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii iL1Iii;
        LlLLL.m695O8("FCentralManager", "FAN:VS:[testLiteIME:dispatchVDIPKeyEvent][_ev=" + keyEvent + "][001]");
        Object obj = this.f579O8;
        if (obj != null && (iL1Iii = com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii.m639O8oO888().getInstance(obj)) != null) {
            com.carbit.carbox.CBCore.u0.lLi1LL iL1Iii2 = com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(iL1Iii.f808O8oO888.m118Ooo().get());
            LlLLL.m695O8("FCentralManager", "FAN:VS:[testLiteIME:dispatchVDIPKeyEvent_fan250225][deliverInputEvent=" + iL1Iii2.f796OO0.m124O8oO888() + "][001]");
            LlLLL.m695O8("FCentralManager", "FAN:VS:[testLiteIME:dispatchVDIPKeyEvent_fan250225][obtainQueuedInputEvent=" + iL1Iii2.f782OoO.m124O8oO888() + "][001]");
            if (iL1Iii2.f782OoO.m124O8oO888()) {
                Object objM114O8oO888 = iL1Iii2.f782OoO.m114O8oO888(keyEvent, null, 0);
                LlLLL.m695O8("FCentralManager", "FAN:VS:[testLiteIME:dispatchVDIPKeyEvent_fan250225][obj=" + objM114O8oO888 + "][001]");
                IInputMethodManagerProxy.m1310O8(true);
                iL1Iii2.f796OO0.m114O8oO888(objM114O8oO888);
                return -1;
            }
            if (iL1Iii2.Oo.m118Ooo() != null) {
                LlLLL.m695O8("FCentralManager", "FAN:VS:[testLiteIME:dispatchVDIPKeyEvent][frDecorView=" + iL1Iii2.Oo.m118Ooo() + "][002]");
                IInputMethodManagerProxy.m1310O8(true);
                iL1Iii2.f7890oo0o.m114O8oO888(keyEvent);
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public int m516Ooo(int i7, int i8) {
        try {
            return m396O8oO888().retsetVDIPProcess(i7, i8);
        } catch (RemoteException e7) {
            throw new RuntimeException(e7);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static boolean m453O8oO888(IBinder iBinder, Message message, int i7) {
        com.carbit.carbox.CBCore.d0.I1I iL1Iii = com.carbit.carbox.CBCore.d0.I1I.m163O8oO888().getInstance(message.obj);
        boolean z6 = false;
        if (iBinder != null && iL1Iii != null) {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:statck:dispatchVDIPMsgStatck][_token=" + iBinder + ",_processstate=" + i7 + ",VDIPProcessList_Size=" + f549O0O8Oo.size() + "][000]");
            for (int i8 = 0; i8 < f549O0O8Oo.size(); i8++) {
                if (f549O0O8Oo.get(i8).f612oo0OOO8 == iBinder && ((!f553o08o || m457oo0OOO8().f579O8 == null || m458O(m457oo0OOO8().f579O8) == null || m458O(m457oo0OOO8().f579O8).f612oo0OOO8 != iL1Iii.f220O8.m118Ooo()) && !f549O0O8Oo.get(i8).f619o0O0O)) {
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:statck:dispatchVDIPMsgStatck][ProcessState_Sys=" + f549O0O8Oo.get(i8).Oo.m541O8oO888() + ",ProcessState=" + f549O0O8Oo.get(i8).f611o0o8.m541O8oO888() + ",i=" + i8 + "][000-001]");
                    if (f549O0O8Oo.get(i8).Oo.m541O8oO888() < 1005) {
                        if (i7 < 1005) {
                            f549O0O8Oo.get(i8).f615O8.add(Message.obtain(message));
                            m457oo0OOO8().m478O8oO888(f549O0O8Oo.get(i8).f615O8, message);
                            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:statck:dispatchVDIPMsgStatck][act=" + f549O0O8Oo.get(i8).f616Ooo + ",MsgObjList_Show_size=" + f549O0O8Oo.get(i8).f615O8.size() + "][002]");
                            if (i7 >= f549O0O8Oo.get(i8).f611o0o8.m541O8oO888()) {
                                z6 = true;
                            }
                        } else if (i7 > 1005) {
                            if (f549O0O8Oo.size() - 1 == i8 && i8 > 0) {
                                int i9 = i8 - 1;
                                m462Ooo(f549O0O8Oo.get(i9).f617o0o0, "PauseActivityItem");
                                f549O0O8Oo.get(i9).f619o0O0O = true;
                                f549O0O8Oo.get(i9).f620 = false;
                                LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:statck:dispatchVDIPMsgStatck][act=" + f549O0O8Oo.get(i9).f616Ooo + ",i=" + i8 + "][002-001-000]");
                            }
                            m457oo0OOO8().m478O8oO888(f549O0O8Oo.get(i8).f617o0o0, message);
                            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:statck:dispatchVDIPMsgStatck][act=" + f549O0O8Oo.get(i8).f616Ooo + ",MsgObjList_Hide_size=" + f549O0O8Oo.get(i8).f617o0o0.size() + "][002-001]");
                        }
                    } else if (f549O0O8Oo.get(i8).Oo.m541O8oO888() > 1005) {
                        if (i7 > 1005) {
                            if (f549O0O8Oo.get(i8).f611o0o8.m541O8oO888() >= 1005) {
                                f549O0O8Oo.get(i8).f611o0o8.m541O8oO888();
                            } else if (i8 < f549O0O8Oo.size() - 1 && (i7 == 1006 || i7 == 1007)) {
                                LlLLL.m695O8("FCentralManager", "FAN:VS:[dispatchVDIPMsgStatck][act=" + f549O0O8Oo.get(i8).f616Ooo + ",MsgObjList_Hide_size=" + f549O0O8Oo.get(i8).f617o0o0.size() + "][002-002-001]");
                            }
                            m457oo0OOO8().m478O8oO888(f549O0O8Oo.get(i8).f617o0o0, message);
                            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:statck:dispatchVDIPMsgStatck][act=" + f549O0O8Oo.get(i8).f616Ooo + ",MsgObjList_Hide_size=" + f549O0O8Oo.get(i8).f617o0o0.size() + "][002-002]");
                            if (i7 == 1008 && i8 > 0 && f549O0O8Oo.size() > 1 && f549O0O8Oo.size() - 1 == i8) {
                                int i10 = i8 - 1;
                                int iM462Ooo = m462Ooo(f549O0O8Oo.get(i10).f615O8, "ResumeActivityItem");
                                f549O0O8Oo.get(i10).f619o0O0O = true;
                                f549O0O8Oo.get(i10).f620 = false;
                                LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:statck:dispatchVDIPMsgStatck_DESTORY][act=" + f549O0O8Oo.get(i10).f616Ooo + ",tmp=" + f549O0O8Oo.get(i10).f618oO + ",i=" + i8 + "][002-001-001-test]");
                                if (f549O0O8Oo.get(i10).f616Ooo != null) {
                                    LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:statck:dispatchVDIPMsgStatck_DESTORY][act=" + f549O0O8Oo.get(i10).f616Ooo + ",retTmp=" + iM462Ooo + ",i=" + i8 + "][temp_001]");
                                    m457oo0OOO8().m471O8oO888(f549O0O8Oo.get(i10).f616Ooo);
                                }
                                f549O0O8Oo.get(i10).Oo.m542O8oO888(1001);
                                m457oo0OOO8().m536o0O0O(f549O0O8Oo.get(i10).f608OO8.f627O8oO888);
                            }
                        } else if (i7 < 1005) {
                            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:statck:dispatchVDIPMsgStatck][act=" + f549O0O8Oo.get(i8).f616Ooo + ",MsgObjList_Hide_size=" + f549O0O8Oo.get(i8).f615O8.size() + "][002-003]");
                            m457oo0OOO8().m478O8oO888(f549O0O8Oo.get(i8).f615O8, message);
                            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:statck:dispatchVDIPMsgStatck][act=" + f549O0O8Oo.get(i8).f616Ooo + ",MsgObjList_Hide_size=" + f549O0O8Oo.get(i8).f617o0o0.size() + "][002-001]");
                            if (f549O0O8Oo.size() > 0 && i7 == 1003) {
                                LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:statck:dispatchVDIPMsgStatck_DESTORY][_token=" + iL1Iii.f220O8.m118Ooo() + ",currentactivity=" + f549O0O8Oo.get(i8).f616Ooo + ",i=" + i8 + "][T001]");
                                f549O0O8Oo.get(i8).Oo.m542O8oO888(1001);
                                m457oo0OOO8().m471O8oO888(f549O0O8Oo.get(i8).f616Ooo);
                                f549O0O8Oo.get(i8).f619o0O0O = true;
                            }
                            if (f549O0O8Oo.size() > 1 && i7 == 1002 && f549O0O8Oo.size() - 1 == i8) {
                                m457oo0OOO8().m495Oo();
                            }
                        }
                    }
                    if (z6) {
                        f549O0O8Oo.get(i8).f611o0o8.m542O8oO888(i7);
                    }
                    f549O0O8Oo.get(i8).Oo.m542O8oO888(i7);
                    break;
                }
                if (f549O0O8Oo.get(i8).f619o0O0O) {
                    f549O0O8Oo.size();
                }
            }
        }
        return z6;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static int m462Ooo(ArrayList<Message> arrayList, String str) {
        Message messageM444O8oO888 = m444O8oO888(arrayList, str);
        if (messageM444O8oO888 == null) {
            return -1;
        }
        com.carbit.carbox.CBCore.s.IL.Oo0().m624O().removeCallbacksAndMessages(messageM444O8oO888);
        com.carbit.carbox.CBCore.s.IL.Oo0().m624O().sendMessageAtFrontOfQueue(Message.obtain(messageM444O8oO888));
        return 0;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m474O8oO888(MotionEvent motionEvent, int i7, int i8) {
        Object objM446O8oO888;
        Object obj;
        com.carbit.carbox.CBCore.u0.lLi1LL iL1Iii;
        com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii iL1Iii2;
        WeakReference<Object> weakReferenceM118Ooo;
        LlLLL.m693O8oO888("FCentralManager", "dispatchVDIPTouchEvent: _ev=" + motionEvent);
        Object obj2 = m457oo0OOO8().f579O8;
        if ((!m461O8(obj2) || !m454O8oO888(obj2, motionEvent)) && (objM446O8oO888 = m446O8oO888(motionEvent)) != null) {
            LlLLL.m693O8oO888("FCentralManager", "dispatchVDIPTouchEvent: ===> w=" + objM446O8oO888);
            obj2 = objM446O8oO888;
        }
        Rect rectM463Ooo = null;
        if (obj2 == null || (iL1Iii2 = com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii.m639O8oO888().getInstance(obj2)) == null || !iL1Iii2.f808O8oO888.m124O8oO888() || (weakReferenceM118Ooo = iL1Iii2.f808O8oO888.m118Ooo()) == null) {
            obj = null;
            iL1Iii = null;
        } else {
            obj = weakReferenceM118Ooo.get();
            iL1Iii = com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(obj);
        }
        LlLLL.m693O8oO888("FCentralManager", "dispatchVDIPTouchEvent: w=" + com.carbit.carbox.CBCore.a0.ILil.m79O8oO888(obj2) + "\n ,viewRootImpl=" + com.carbit.carbox.CBCore.a0.ILil.m79O8oO888(obj));
        if (iL1Iii == null) {
            return -1;
        }
        ILL illM458O = m458O(obj2);
        if (illM458O != null) {
            LlLLL.m693O8oO888("FCentralManager", "dispatchVDIPTouchEvent: FrontSubViewRoot.rect=" + illM458O.f608OO8.Oo0);
            try {
                rectM463Ooo = m463Ooo(obj2);
            } catch (Exception e7) {
                LlLLL.m698Ooo("FCentralManager", "dispatchVDIPTouchEvent: setWinFrameData error:", e7);
            }
            if (rectM463Ooo == null) {
                rectM463Ooo = illM458O.f608OO8.Oo0;
            }
            LlLLL.m693O8oO888("FCentralManager", "dispatchVDIPTouchEvent: rect=" + rectM463Ooo);
            if (rectM463Ooo.left >= 0) {
                motionEvent.setLocation(motionEvent.getX() - rectM463Ooo.left, motionEvent.getY() - rectM463Ooo.top);
            }
        }
        LlLLL.m693O8oO888("FCentralManager", "dispatchVDIPTouchEvent: dispatchInputEvent.call _ev=" + motionEvent);
        iL1Iii.f7890oo0o.m114O8oO888(MotionEvent.obtain(motionEvent));
        return -1;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public int m515Ooo(int i7) {
        if (i7 <= 10000 || i7 >= 10999) {
            return -1;
        }
        m457oo0OOO8().f574o0o8 = i7;
        LlLLL.m693O8oO888("FCentralManager", "setStationStaus: " + this.f574o0o8);
        return 0;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Object m448O8oO888(Object obj, String str) {
        com.carbit.carbox.CBCore.d0.I1I iL1Iii = com.carbit.carbox.CBCore.d0.I1I.m163O8oO888().getInstance(obj);
        LlLLL.m695O8("FCentralManager", "FAN:VS:[getActivityLifecycleItem:getActivityCallBackItem][ct=" + iL1Iii + "][001]");
        if (iL1Iii == null) {
            return null;
        }
        List<Object> listM118Ooo = (com.carbit.carbox.CBCore.y.IL.m755o0o8() ? iL1Iii.f221Ooo : iL1Iii.f219O8oO888).m118Ooo();
        StringBuilder sb = new StringBuilder();
        sb.append("getActivityCallBackItem: clientTransactionItemList=");
        sb.append(listM118Ooo);
        sb.append(" ,size=");
        sb.append(listM118Ooo != null ? listM118Ooo.size() : 0);
        LlLLL.m693O8oO888("FCentralManager", sb.toString());
        if (listM118Ooo == null) {
            return null;
        }
        LlLLL.m695O8("FCentralManager", "FAN:VS:[getActivityLifecycleItem:getActivityCallBackItem][_itemname=" + str + "][002]");
        for (Object obj2 : listM118Ooo) {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[getActivityLifecycleItem:getActivityCallBackItem][obj=" + obj2 + "][003]");
            if (obj2.getClass().toString().contains(str)) {
                return obj2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public int m519Ooo(Object[] objArr) throws RemoteException {
        if (!com.carbit.carbox.CBCore.y.IL.m756oo0OOO8()) {
            return m475O8oO888(objArr[0], (WindowManager.LayoutParams) objArr[2], ((Integer) objArr[5]).intValue(), ((Integer) objArr[6]).intValue());
        }
        LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life][LayoutParams.arg[2]=" + objArr[2] + "][000-TMP-001]");
        LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life][LayoutParams.arg[3]=" + objArr[3] + "][000-TMP-001]");
        return m475O8oO888(objArr[0], (WindowManager.LayoutParams) objArr[1], ((Integer) objArr[4]).intValue(), ((Integer) objArr[5]).intValue());
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Object m447O8oO888(Object obj) {
        com.carbit.carbox.CBCore.d0.I1I iL1Iii;
        Object objM118Ooo;
        if (obj == null || (iL1Iii = com.carbit.carbox.CBCore.d0.I1I.m163O8oO888().getInstance(obj)) == null || iL1Iii.f222o0o0.m118Ooo() == null || (objM118Ooo = iL1Iii.f222o0o0.m118Ooo()) == null) {
            return null;
        }
        return objM118Ooo;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m524Ooo(boolean z6, String str, int i7) {
        LlLLL.m693O8oO888("FCentralManager", "ShowOrCancelToastInner: show=" + z6 + " text=" + str + ", duration=" + i7);
        InterfaceC0440il interfaceC0440il = this.Oo;
        if (interfaceC0440il != null) {
            interfaceC0440il.showOrCancelToast(z6, str, i7);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public boolean m490O8oO888(int i7, String str, String str2) throws RemoteException {
        if (m457oo0OOO8().m497O0O8Oo() == null) {
            return false;
        }
        try {
            if (m396O8oO888() != null) {
                return m396O8oO888().getIsProcessDestory(i7, str, str2);
            }
            return false;
        } catch (RemoteException e7) {
            m451O8oO888((Throwable) e7);
            return false;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Message m444O8oO888(ArrayList<Message> arrayList, String str) {
        if (arrayList != null) {
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:statck:dispatchVDIPMsgStatck][_list.size()=" + arrayList.size() + ",index=" + i7 + "][002-001-000-001]");
                if (m465Ooo(arrayList.get(i7).obj, str) != null) {
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:statck:dispatchVDIPMsgStatck][_list.size()=" + arrayList.size() + ",_itemname=" + str + "][002-001-000-002]");
                    return arrayList.get(i7);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final boolean m493O8oO888(ILL ill, long j7, int i7, String str, Object obj) throws RemoteException {
        iILLL1 iilll1;
        if (ill == null || (iilll1 = ill.f610Oo8ooOo.get(str)) == null || iilll1.m545Ooo() != lLi1LL.SYSDATATYPE_KEY) {
            return true;
        }
        LlLLL.m695O8("FCentralManager", "FAN:VS:[Test_win_isResponseHomeSysKey_down][_action=" + i7 + "][000]");
        if (i7 != 0) {
            boolean zM544O8 = true ^ iilll1.m544O8();
            LlLLL.m695O8("FCentralManager", "FAN:VS:[Test_win_isResponseHomeSysKey_up][ret=" + zM544O8 + "][001-002]");
            return zM544O8;
        }
        if (iilll1.m543O8oO888().f647O8 > 0) {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[Test_win_isResponseHomeSysKey_down][INTERVAL=" + (j7 - iilll1.m543O8oO888().f647O8) + "][000-001]");
            LlLLL.m695O8("FCentralManager", "FAN:VS:[Test_win_isResponseHomeSysKey_down][isStationWinHome=" + m457oo0OOO8().m527o08o() + "][000-002]");
            if ((j7 - iilll1.m543O8oO888().f647O8 < 3000 && m457oo0OOO8().m527o08o()) || (j7 - iilll1.m543O8oO888().f647O8 < 800 && !m457oo0OOO8().m527o08o())) {
                iilll1.m546o0o0();
                return false;
            }
            LlLLL.m695O8("FCentralManager", "FAN:VS:[Test_win_isResponseHomeSysKey_down][ActTimeUs=" + iilll1.m543O8oO888().f647O8 + "][001-001]");
            iilll1.m547oO();
            if (m457oo0OOO8().m527o08o()) {
                m457oo0OOO8().m514OO0();
            }
        }
        iilll1.m543O8oO888().f648Ooo = i7;
        iilll1.m543O8oO888().f647O8 = j7;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004c  */
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static boolean m454O8oO888(Object obj, @NonNull MotionEvent motionEvent) {
        boolean z6;
        if (obj != null) {
            Rect rectM463Ooo = m463Ooo(obj);
            LlLLL.m693O8oO888("FCentralManager", "isWindowCanbeTouched: rect=" + rectM463Ooo);
            if (rectM463Ooo == null || motionEvent.getX() < rectM463Ooo.left || motionEvent.getX() > rectM463Ooo.right || motionEvent.getY() < rectM463Ooo.top || motionEvent.getY() > rectM463Ooo.bottom) {
                z6 = false;
            } else {
                z6 = true;
            }
        } else {
            z6 = false;
        }
        LlLLL.m693O8oO888("FCentralManager", "isWindowCanbeTouched: isCanbeTouched=" + z6 + ", w=" + obj);
        return z6;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public synchronized void m480O8oO888(int i7, int i8) {
        LlLLL.m699o0o0("FCentralManager", "moveTaskToFront: taskId=" + i7 + ", flags=" + i8);
        ((ActivityManager) com.carbit.carboxcore.IL1Iii.m79800oOOo().getSystemService(EasyDriveProp.ACTIVITY)).moveTaskToFront(i7, i8);
    }

    /* JADX WARN: Code duplicated, block: B:123:0x055b  */
    /* JADX WARN: Code duplicated, block: B:208:0x08e2  */
    /* JADX WARN: Code duplicated, block: B:210:0x08f2  */
    /* JADX WARN: Code duplicated, block: B:212:0x0922  */
    /* JADX WARN: Code duplicated, block: B:214:0x0949  */
    /* JADX WARN: Code duplicated, block: B:225:0x09da  */
    /* JADX WARN: Code duplicated, block: B:228:0x0a02  */
    /* JADX WARN: Code duplicated, block: B:230:0x0a73  */
    /* JADX WARN: Code duplicated, block: B:233:0x0ae5  */
    /* JADX WARN: Instruction removed from duplicated block: B:210:0x08f2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:212:0x0922, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:214:0x0949, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:225:0x09da, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:228:0x0a02, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:230:0x0a73, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:233:0x0ae5, please report this as an issue */
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final boolean m491O8oO888(Message message) throws RemoteException {
        L11I l11i;
        String str;
        String str2;
        String str3;
        ILL illM467o0o0;
        StringBuilder sb;
        String str4;
        LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION:dispatchVDIPMsgStatck][msg.what=" + message.what + "][000]");
        com.carbit.carbox.CBCore.d0.I1I iL1Iii = com.carbit.carbox.CBCore.d0.I1I.m163O8oO888().getInstance(message.obj);
        if (iL1Iii == null) {
            return false;
        }
        LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][mActivityToken=" + iL1Iii.f220O8.m118Ooo() + "][001]");
        m450O8oO888(iL1Iii.f220O8.m118Ooo());
        Activity activityM460O8 = m460O8(iL1Iii.f220O8.m118Ooo());
        LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION:dispatchVDIPMsgStatck][ct=" + iL1Iii.f220O8.m118Ooo() + "][000-001]");
        if (activityM460O8 != null) {
            activityM460O8.toString().contains("org.iqiyi.video.activity.PlayerActivity@");
        }
        if (activityM460O8 != null) {
            activityM460O8.toString().contains("XXXcom.example.my_virtualdisplay.MainActivity@");
        }
        LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION:dispatchVDIPMsgStatck][act=" + activityM460O8 + "][000-000-000]");
        if (f55780o != null && activityM460O8 != null && activityM460O8.getWindow() != null && activityM460O8.getWindow().getDecorView() != null) {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:TRANSACTION][mCurrentView=" + f55780o + "][000-000-001]");
            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:TRANSACTION][activity=" + activityM460O8 + ",getWindow=" + activityM460O8.getWindow() + "][000-000-002]");
            if (f55780o != activityM460O8.getWindow().getDecorView()) {
                LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:EXECUTE_TRANSACTION][activity=" + activityM460O8 + ",getDecorView=" + activityM460O8.getWindow().getDecorView() + "][000-000-003]");
            }
        }
        if (m465Ooo(message.obj, "PauseActivityItem") != null) {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:dispatchVDIPMsgStatck:VDIP_ACTITEM_PAUSE][act=" + activityM460O8 + ",ct=" + iL1Iii.f220O8.m118Ooo() + "]");
        }
        if (m465Ooo(message.obj, "StopActivityItem") != null) {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:dispatchVDIPMsgStatck:VDIP_ACTITEM_STOP][act=" + activityM460O8 + ",ct=" + iL1Iii.f220O8.m118Ooo() + "]");
        }
        if (m465Ooo(message.obj, "DestroyActivityItem") != null) {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:dispatchVDIPMsgStatck:VDIP_ACTITEM_DESTROY][act=" + activityM460O8 + ",ct=" + iL1Iii.f220O8.m118Ooo() + "]");
        }
        if (m465Ooo(message.obj, "ResumeActivityItem") != null) {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:dispatchVDIPMsgStatck:VDIP_ACTITEM_RESUME][act=" + activityM460O8 + ",ct=" + iL1Iii.f220O8.m118Ooo() + "]");
        }
        if (m465Ooo(message.obj, "StartActivityItem") != null) {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:dispatchVDIPMsgStatck:VDIP_ACTITEM_START][act=" + activityM460O8 + ",ct=" + iL1Iii.f220O8.m118Ooo() + "]");
        }
        if (m465Ooo(message.obj, "TopResumedActivityChangeItem") != null) {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:dispatchVDIPMsgStatck:VDIP_ACTITEM_TOPRESUME][act=" + activityM460O8 + ",ct=" + iL1Iii.f220O8.m118Ooo() + "]");
        }
        try {
            if (f563O < 0 && com.carbit.carboxcore.IL1Iii.m795OO8().m396O8oO888().getVDIPId() < 0 && message.what == com.carbit.carbox.CBCore.b0.iILLL1.IL.f145O8.m128Ooo().intValue() && iL1Iii.f220O8.m118Ooo() != null) {
                LlLLL.m695O8("FCentralManager", "FAN:VS:[test:setDisplayInfo:onHandleMessage][ct=" + iL1Iii + "][003]");
                f548O = iL1Iii.f220O8.m118Ooo();
                LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage][msg.what=" + message.what + ",token=" + iL1Iii.f220O8.m118Ooo() + "][000-001]");
            }
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
        try {
            if (f548O != iL1Iii.f220O8.m118Ooo() && (f561800 != null || com.carbit.carboxcore.IL1Iii.m795OO8().m396O8oO888().getVDipWinToken() != null)) {
                if ((f563O > 0 || com.carbit.carboxcore.IL1Iii.m795OO8().m396O8oO888().getVDIPId() > 0) && O8 == null && message.what == com.carbit.carbox.CBCore.b0.iILLL1.IL.f145O8.m128Ooo().intValue() && iL1Iii.f220O8.m118Ooo() != null) {
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][ct=" + iL1Iii + "][004]");
                    O8 = iL1Iii.f220O8.m118Ooo();
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage][msg.what=" + message.what + ",token=" + iL1Iii.f220O8.m118Ooo() + "][000-002]");
                }
            }
        } catch (RemoteException e8) {
            e8.printStackTrace();
        }
        if (O8 != null && message.what == com.carbit.carbox.CBCore.b0.iILLL1.IL.f145O8.m128Ooo().intValue() && f548O == iL1Iii.f220O8.m118Ooo()) {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage][msg.what=" + message.what + ",token=" + iL1Iii.f220O8.m118Ooo() + "][000-003]");
        }
        if (f566o8OOoO0 && ((f563O > 0 || com.carbit.carboxcore.IL1Iii.m795OO8().m396O8oO888().getVDIPId() > 0) && m465Ooo(message.obj, "StartActivityItem") != null)) {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][LifecycleItem=" + m465Ooo(message.obj, "StartActivityItem") + "][001-000]");
            if (activityM460O8 != null) {
                if (m452O8oO888(iL1Iii.f220O8.m118Ooo(), 1002)) {
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][ct=" + iL1Iii + "][005]");
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:statck:StartActivityItem][act=" + activityM460O8 + "][001]");
                } else {
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION:StartActivityItem][act=" + activityM460O8 + "][002]");
                    if (!m453O8oO888(iL1Iii.f220O8.m118Ooo(), message, 1002)) {
                        LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][ct=" + iL1Iii + "][005-001]");
                        return true;
                    }
                }
            }
        }
        if (f566o8OOoO0 && ((f563O > 0 || com.carbit.carboxcore.IL1Iii.m795OO8().m396O8oO888().getVDIPId() > 0) && m465Ooo(message.obj, "TopResumedActivityChangeItem") != null)) {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][LifecycleItem=" + m465Ooo(message.obj, "TopResumedActivityChangeItem") + "][001-000]");
            if (activityM460O8 != null) {
                if (m452O8oO888(iL1Iii.f220O8.m118Ooo(), 1004)) {
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][ct=" + iL1Iii + "][005]");
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:statck:TopResumedActivityChangeItem][act=" + activityM460O8 + "][001]");
                } else {
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION:TopResumedActivityChangeItem][act=" + activityM460O8 + "][002]");
                    if (!m453O8oO888(iL1Iii.f220O8.m118Ooo(), message, 1004)) {
                        LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][ct=" + iL1Iii + "][005-001]");
                        return true;
                    }
                }
            }
        }
        if (!f566o8OOoO0 || ((f563O <= 0 && com.carbit.carboxcore.IL1Iii.m795OO8().m396O8oO888().getVDIPId() <= 0) || m465Ooo(message.obj, "ResumeActivityItem") == null)) {
            l11i = this;
        } else {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][LifecycleItem=" + m465Ooo(message.obj, "ResumeActivityItem") + "][001-000]");
            if (activityM460O8 != null) {
                if (activityM460O8.toString().contains("XXXcom.example.my_virtualdisplay.MainActivity@")) {
                    l11i = this;
                } else {
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[tofrontPLWindow:handleMessage: ResumeActivityItem][act=" + activityM460O8 + "]");
                    try {
                        if (com.carbit.carboxcore.IL1Iii.m795OO8().m498O80Oo0O() == null || com.carbit.carboxcore.IL1Iii.m795OO8().m498O80Oo0O().m984O8oO888() == null) {
                            l11i = this;
                        } else {
                            LlLLL.m693O8oO888("FCentralManager", "onHandleMessage: moveTaskToFront " + com.carbit.carboxcore.IL1Iii.m795OO8().m498O80Oo0O().m984O8oO888());
                            l11i = this;
                            try {
                                l11i.m480O8oO888(com.carbit.carboxcore.IL1Iii.m795OO8().m498O80Oo0O().m984O8oO888().getIntExtra("int_temp", 0), 1);
                            } catch (RemoteException e9) {
                                e = e9;
                                e.printStackTrace();
                            }
                        }
                        m495Oo();
                    } catch (RemoteException e10) {
                        e = e10;
                        l11i = this;
                    }
                }
                if (m452O8oO888(iL1Iii.f220O8.m118Ooo(), 1003)) {
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][ct=" + iL1Iii + "][005]");
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:statck:ResumeActivityItem][act=" + activityM460O8 + "][001]");
                } else {
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION:ResumeActivityItem][act=" + activityM460O8 + "][002]");
                    if (!m453O8oO888(iL1Iii.f220O8.m118Ooo(), message, 1003)) {
                        LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][ct=" + iL1Iii + "][005-001]");
                        return true;
                    }
                }
            } else {
                l11i = this;
            }
        }
        if (!f566o8OOoO0 || (f563O <= 0 && com.carbit.carboxcore.IL1Iii.m795OO8().m396O8oO888().getVDIPId() <= 0)) {
            str = r12;
        } else {
            str = "PauseActivityItem";
            if (m465Ooo(message.obj, str) != null) {
                LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][LifecycleItem=" + m465Ooo(message.obj, str) + "][001-000]");
                if (activityM460O8 != null) {
                    if (m452O8oO888(iL1Iii.f220O8.m118Ooo(), 1006)) {
                        LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][ct=" + iL1Iii + "][005]");
                        LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:statck:PauseActivityItem][act=" + activityM460O8 + "][001]");
                    } else {
                        LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION:PauseActivityItem][act=" + activityM460O8 + "][002]");
                        if (!m453O8oO888(iL1Iii.f220O8.m118Ooo(), message, 1006)) {
                            LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][ct=" + iL1Iii + "][005-001]");
                            return true;
                        }
                    }
                }
            }
        }
        if (f566o8OOoO0 && (f563O > 0 || com.carbit.carboxcore.IL1Iii.m795OO8().m396O8oO888().getVDIPId() > 0)) {
            str2 = "StopActivityItem";
            if (m465Ooo(message.obj, str2) != null) {
                LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][LifecycleItem=" + m465Ooo(message.obj, str2) + "][001-000-000]");
                if (activityM460O8 != null) {
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION:StopActivityItem][act=" + activityM460O8 + "][001]");
                    StringBuilder sb2 = new StringBuilder();
                    str3 = "FAN:VS:[test:setDisplayInfo:onHandleMessage][ct=";
                    sb2.append(str3);
                    sb2.append(iL1Iii);
                    sb2.append("][006]");
                    LlLLL.m695O8("FCentralManager", sb2.toString());
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION:StopActivityItem][act=" + activityM460O8 + "][002]");
                    if (!m453O8oO888(iL1Iii.f220O8.m118Ooo(), message, 1007)) {
                        f553o08o = false;
                        if (f549O0O8Oo.size() > 0) {
                            ArrayList<ILL> arrayList = f549O0O8Oo;
                            if (!arrayList.get(arrayList.size() - 1).f620) {
                                ArrayList<ILL> arrayList2 = f549O0O8Oo;
                                if (arrayList2.get(arrayList2.size() - 1).f616Ooo == activityM460O8) {
                                    ArrayList<ILL> arrayList3 = f549O0O8Oo;
                                    arrayList3.get(arrayList3.size() - 1).f620 = true;
                                    ArrayList<ILL> arrayList4 = f549O0O8Oo;
                                    l11i.m471O8oO888(arrayList4.get(arrayList4.size() - 1).f616Ooo);
                                    LlLLL.m695O8("FCentralManager", "FAN:VS:[tofrontPLWindow:putVDIPProcessList:onHandleMessage:StopActivityItem][currentactivity=" + activityM460O8 + "][006-001-002]");
                                }
                            }
                        }
                        LlLLL.m695O8("FCentralManager", "FAN:VS:[tofrontPLWindow:onHandleMessage:StopActivityItem][ct=" + iL1Iii + "][006-001]");
                        return true;
                    }
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[tofrontPLWindow:onHandleMessage:StopActivityItem][ct=" + iL1Iii + "][006-002]");
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:activityResumed:StopActivityItem][act=" + activityM460O8 + "][T02]");
                    f553o08o = false;
                }
            }
            if (f566o8OOoO0 && ((f563O > 0 || com.carbit.carboxcore.IL1Iii.m795OO8().m396O8oO888().getVDIPId() > 0) && m465Ooo(message.obj, "DestroyActivityItem") != null)) {
                LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][LifecycleItem=" + m465Ooo(message.obj, "DestroyActivityItem") + "][001-000-001]");
                f565o08o = true;
                if (activityM460O8 != null) {
                    if (m452O8oO888(iL1Iii.f220O8.m118Ooo(), 1008)) {
                        LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION:DestroyActivityItem][act=" + activityM460O8 + "][001]");
                        sb = new StringBuilder();
                        sb.append(str3);
                        sb.append(iL1Iii);
                        str4 = "][007]";
                    } else {
                        LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION:DestroyActivityItem][act=" + activityM460O8 + "][002]");
                        if (!m453O8oO888(iL1Iii.f220O8.m118Ooo(), message, 1008)) {
                            LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION:DestroyActivityItem][FCentralManager.mCurrentRootView=" + m457oo0OOO8().f579O8 + "][007-001]");
                            if (m457oo0OOO8().f579O8 != null && m458O(m457oo0OOO8().f579O8).f608OO8.f629O == 1 && m458O(m457oo0OOO8().f579O8).f618oO != null) {
                                Message.obtain(m458O(m457oo0OOO8().f579O8).f618oO).obj = m458O(m457oo0OOO8().f579O8).Oo0;
                                sb = new StringBuilder();
                                sb.append("FAN:VS:[handleMessage:EXECUTE_TRANSACTION][msg=");
                                sb.append(m458O(m457oo0OOO8().f579O8).f618oO);
                                str4 = "][007-002]";
                            }
                        }
                    }
                    sb.append(str4);
                    LlLLL.m695O8("FCentralManager", sb.toString());
                }
            }
            if (m465Ooo(message.obj, str) == null || m465Ooo(message.obj, str2) != null) {
                LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION:StopActivityItem][act=" + activityM460O8 + "][TEMPTEST]");
                m449O8oO888(com.carbit.carboxcore.IL1Iii.m79800oOOo());
            }
            if (m465Ooo(message.obj, "ResumeActivityItem") != null) {
                LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][ct=" + iL1Iii + "][008]");
                illM467o0o0 = m467o0o0(iL1Iii.f220O8.m118Ooo());
                LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:runDaemon:HN][processInfo=" + illM467o0o0 + "][000]");
                LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:runDaemon:HN][token=" + iL1Iii.f220O8.m118Ooo() + "][000-001]");
                m457oo0OOO8().f583oO = Message.obtain(message);
                m457oo0OOO8().f583oO.obj = message.obj;
                if (illM467o0o0 != null) {
                    m457oo0OOO8().m478O8oO888(illM467o0o0.f615O8, message);
                    illM467o0o0.f618oO = Message.obtain(message);
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:runDaemon:onHandleMessage][ResumeObj=" + illM467o0o0.Oo0 + "][008-001]");
                }
                LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][LifecycleItem=" + m465Ooo(message.obj, "ResumeActivityItem") + "][001-000-002]");
                LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][isInit=" + com.carbit.carbox.CBCore.a.IL1Iii.m43O8().m60Oo8ooOo() + "][001-000-002-001]");
                if (com.carbit.carbox.CBCore.a.IL1Iii.m43O8().m60Oo8ooOo()) {
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][isInit=" + com.carbit.carbox.CBCore.a.IL1Iii.m43O8().f3O8oO888 + "][001-000-002-002]");
                    if (com.carbit.carbox.CBCore.a.IL1Iii.m43O8().f3O8oO888 != null && !com.carbit.carbox.CBCore.a.IL1Iii.m43O8().f3O8oO888.f20O8oO888.contains("XXXmy_virtualdisplay")) {
                        LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][isInit=" + com.carbit.carbox.CBCore.a.IL1Iii.m43O8().f3O8oO888.f20O8oO888 + "][001-000-002-003]");
                        LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][isInit=" + com.carbit.carboxcore.IL1Iii.Oo0().m403O8oO888(iL1Iii.f220O8.m118Ooo(), com.carbit.carbox.CBCore.a.IL1Iii.Oo()) + "][001-000-002-004]");
                        m449O8oO888(com.carbit.carboxcore.IL1Iii.m79800oOOo());
                    }
                }
            }
            LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION:dispatchVDIPMsgStatck][ret=false][E]");
            return false;
        }
        str2 = r15;
        str3 = "FAN:VS:[test:setDisplayInfo:onHandleMessage][ct=";
        if (f566o8OOoO0) {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][LifecycleItem=" + m465Ooo(message.obj, "DestroyActivityItem") + "][001-000-001]");
            f565o08o = true;
            if (activityM460O8 != null) {
                if (m452O8oO888(iL1Iii.f220O8.m118Ooo(), 1008)) {
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION:DestroyActivityItem][act=" + activityM460O8 + "][001]");
                    sb = new StringBuilder();
                    sb.append(str3);
                    sb.append(iL1Iii);
                    str4 = "][007]";
                } else {
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION:DestroyActivityItem][act=" + activityM460O8 + "][002]");
                    if (!m453O8oO888(iL1Iii.f220O8.m118Ooo(), message, 1008)) {
                        LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION:DestroyActivityItem][FCentralManager.mCurrentRootView=" + m457oo0OOO8().f579O8 + "][007-001]");
                        if (m457oo0OOO8().f579O8 != null) {
                            Message.obtain(m458O(m457oo0OOO8().f579O8).f618oO).obj = m458O(m457oo0OOO8().f579O8).Oo0;
                            sb = new StringBuilder();
                            sb.append("FAN:VS:[handleMessage:EXECUTE_TRANSACTION][msg=");
                            sb.append(m458O(m457oo0OOO8().f579O8).f618oO);
                            str4 = "][007-002]";
                        }
                    }
                }
                sb.append(str4);
                LlLLL.m695O8("FCentralManager", sb.toString());
            }
        }
        if (m465Ooo(message.obj, str) == null) {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION:StopActivityItem][act=" + activityM460O8 + "][TEMPTEST]");
            m449O8oO888(com.carbit.carboxcore.IL1Iii.m79800oOOo());
        } else {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION:StopActivityItem][act=" + activityM460O8 + "][TEMPTEST]");
            m449O8oO888(com.carbit.carboxcore.IL1Iii.m79800oOOo());
        }
        if (m465Ooo(message.obj, "ResumeActivityItem") != null) {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][ct=" + iL1Iii + "][008]");
            illM467o0o0 = m467o0o0(iL1Iii.f220O8.m118Ooo());
            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:runDaemon:HN][processInfo=" + illM467o0o0 + "][000]");
            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:runDaemon:HN][token=" + iL1Iii.f220O8.m118Ooo() + "][000-001]");
            m457oo0OOO8().f583oO = Message.obtain(message);
            m457oo0OOO8().f583oO.obj = message.obj;
            if (illM467o0o0 != null) {
                m457oo0OOO8().m478O8oO888(illM467o0o0.f615O8, message);
                illM467o0o0.f618oO = Message.obtain(message);
                LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:runDaemon:onHandleMessage][ResumeObj=" + illM467o0o0.Oo0 + "][008-001]");
            }
            LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][LifecycleItem=" + m465Ooo(message.obj, "ResumeActivityItem") + "][001-000-002]");
            LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][isInit=" + com.carbit.carbox.CBCore.a.IL1Iii.m43O8().m60Oo8ooOo() + "][001-000-002-001]");
            if (com.carbit.carbox.CBCore.a.IL1Iii.m43O8().m60Oo8ooOo()) {
                LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][isInit=" + com.carbit.carbox.CBCore.a.IL1Iii.m43O8().f3O8oO888 + "][001-000-002-002]");
                if (com.carbit.carbox.CBCore.a.IL1Iii.m43O8().f3O8oO888 != null) {
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][isInit=" + com.carbit.carbox.CBCore.a.IL1Iii.m43O8().f3O8oO888.f20O8oO888 + "][001-000-002-003]");
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION][isInit=" + com.carbit.carboxcore.IL1Iii.Oo0().m403O8oO888(iL1Iii.f220O8.m118Ooo(), com.carbit.carbox.CBCore.a.IL1Iii.Oo()) + "][001-000-002-004]");
                    m449O8oO888(com.carbit.carboxcore.IL1Iii.m79800oOOo());
                }
            }
        }
        LlLLL.m695O8("FCentralManager", "FAN:VS:[handleMessage:EXECUTE_TRANSACTION:dispatchVDIPMsgStatck][ret=false][E]");
        return false;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m486O8oO888(Object obj, Object obj2, Object obj3) throws RemoteException {
        ILL illM520Ooo;
        com.carbit.carboxcore.fake.service.IL1Iii iL1Iii;
        LlLLL.m693O8oO888("FCentralManager", "putVDIPProcessListItem: _obj=" + obj + ",_objwinattrs=" + obj2 + ",_objid=" + obj3);
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) obj2;
        if (layoutParams == null) {
            LlLLL.Oo0("FCentralManager", "putVDIPProcessListItem: WinLP==null, return!");
            return;
        }
        int i7 = layoutParams.type;
        IBinder iBinder = layoutParams.token;
        LlLLL.m693O8oO888("FCentralManager", "putVDIPProcessListItem: WinType=" + i7 + ",Token=" + iBinder);
        if (iBinder != null) {
            LlLLL.m693O8oO888("FCentralManager", "putVDIPProcessListItem: Token.getInterfaceDescriptor()=" + iBinder.getInterfaceDescriptor());
            if (iBinder.getInterfaceDescriptor() != null && iBinder.getInterfaceDescriptor().startsWith("ProjectionFloatWindow_")) {
                LlLLL.m693O8oO888("FCentralManager", "putVDIPProcessListItem: isProjectionFloatWindow, return!");
                return;
            }
        }
        Ll1 ll1 = null;
        if ((i7 >= 1000) && (i7 <= 1999)) {
            illM520Ooo = m458O(iBinder);
        } else if (i7 < 1000 || i7 == 2038) {
            illM520Ooo = m520Ooo(iBinder);
        } else {
            LlLLL.Oo0("FCentralManager", "putVDIPProcessListItem: ignore WinType=" + i7);
            illM520Ooo = null;
        }
        LlLLL.m693O8oO888("FCentralManager", "putVDIPProcessListItem: processInfo=" + illM520Ooo);
        if (illM520Ooo == null) {
            LlLLL.m693O8oO888("FCentralManager", "putVDIPProcessListItem: processInfo==null, return!");
            return;
        }
        if (illM520Ooo.f607O8oO888 == null) {
            illM520Ooo.f607O8oO888 = com.carbit.carbox.CBCore.b0.iILLL1.f11980.m131O8oO888(new Object[0]);
            f549O0O8Oo.add(illM520Ooo);
            LlLLL.m693O8oO888("FCentralManager", "putVDIPProcessListItem: processInfo.ProcessName is null, do VDIPProcessList.add: processInfo.ProcessName=" + illM520Ooo.f607O8oO888 + ", VDIPProcessList.size()=" + f549O0O8Oo.size());
        } else {
            LlLLL.Oo0("FCentralManager", "putVDIPProcessListItem: processInfo.ProcessName not null, don't VDIPProcessList.add: processInfo.ProcessName=" + illM520Ooo.f607O8oO888);
        }
        if (i7 < 1000) {
            illM520Ooo.f612oo0OOO8 = iBinder;
            if (com.carbit.carbox.CBCore.a.IL1Iii.m33O8oO888(iBinder) != null) {
                illM520Ooo.f616Ooo = com.carbit.carbox.CBCore.a.IL1Iii.m33O8oO888(iBinder);
            }
        }
        LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life:putVDIPProcessList][processInfo.activity=" + illM520Ooo.f616Ooo + ",ViewToken=" + illM520Ooo.f612oo0OOO8 + ",ProcessStatckSize=" + f549O0O8Oo.size() + "]000]");
        if (m457oo0OOO8().m396O8oO888().getVDIPRegState() != 0 || com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii.m639O8oO888().getInstance(obj) == null) {
            iL1Iii = null;
        } else {
            LlLLL.Oo0("FCentralManager", "FAN:VS:[relayout:hook:view:life:putVDIPProcessList][vrobj=" + com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii.m639O8oO888().getInstance(obj).f808O8oO888.m118Ooo().get() + "]000-001]");
            LlLLL.Oo0("FCentralManager", "FAN:VS:[relayout:hook:view:life:putVDIPProcessList][FCentralManager=" + com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii.m639O8oO888().getInstance(obj).f808O8oO888.m118Ooo().get()).f775OO8.m118Ooo() + "]000-002]");
            iL1Iii = new com.carbit.carboxcore.fake.service.IL1Iii(com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii.m639O8oO888().getInstance(obj).f808O8oO888.m118Ooo().get()));
            com.carbit.carbox.CBCore.q.I1I.m586O8oO888().m587O8oO888(iL1Iii);
            iL1Iii.mo351Ooo();
        }
        com.carbit.carbox.CBCore.s.I1I i1i = new com.carbit.carbox.CBCore.s.I1I(com.carbit.carbox.CBCore.u0.IL.m636O8oO888().getInstance(Choreographer.getInstance()));
        com.carbit.carbox.CBCore.q.I1I.m586O8oO888().m587O8oO888(i1i);
        i1i.mo351Ooo();
        if (illM520Ooo.f616Ooo != null) {
            FIDecorViewProxy fIDecorViewProxy = new FIDecorViewProxy(com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii.m639O8oO888().getInstance(obj).f808O8oO888.m118Ooo().get()));
            com.carbit.carbox.CBCore.q.I1I.m586O8oO888().m587O8oO888(fIDecorViewProxy);
            fIDecorViewProxy.mo351Ooo();
        }
        if (i7 == 1 || i7 == 2038) {
            Ll1 ll2 = illM520Ooo.f61300oOOo;
            ll2.f627O8oO888 = obj;
            ll2.f629O = i7;
            ll2.f635 = iL1Iii;
        } else {
            ll1 = new Ll1();
            ll1.f627O8oO888 = obj;
            ll1.f629O = i7;
            illM520Ooo.f614O.add(ll1);
        }
        m509O();
        if (illM520Ooo.f614O.size() == 1 && i7 != 1) {
            illM520Ooo.f608OO8 = ll1;
        } else if (illM520Ooo.f614O.isEmpty() && (i7 == 1 || i7 == 2038)) {
            illM520Ooo.f608OO8 = illM520Ooo.f61300oOOo;
        }
        Ll1 ll3 = illM520Ooo.f608OO8;
        if (ll3 != null) {
            m536o0O0O(ll3.f627O8oO888);
        }
        if (m457oo0OOO8().f583oO != null) {
            illM520Ooo.f618oO = Message.obtain(m457oo0OOO8().f583oO);
            illM520Ooo.Oo0 = m457oo0OOO8().f583oO.obj;
        }
        if (illM520Ooo.f616Ooo != null) {
            if (com.carbit.carboxcore.IL1Iii.m795OO8().m498O80Oo0O() != null) {
                LlLLL.m693O8oO888("FCentralManager", "putVDIPProcessListItem: moveTaskToFront activity=" + illM520Ooo.f616Ooo);
                m480O8oO888(illM520Ooo.f616Ooo.getTaskId(), 1);
            }
            m495Oo();
        }
        layoutParams.type = com.carbit.carboxcore.IL1Iii.m795OO8().m526O();
        layoutParams.token = com.carbit.carboxcore.IL1Iii.m795OO8().m499O8O08OOo();
        LlLLL.m695O8("FCentralManager", "putVDIPProcessListItem: change WinLP.type=" + layoutParams.type + ", WinLP.token=" + layoutParams.token);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m481O8oO888(InterfaceC0440il interfaceC0440il) throws RemoteException {
        LlLLL.m693O8oO888("FCentralManager", "regIMEStation() mIsRegStation=" + this.f581Ooo + ", _imelistener=" + interfaceC0440il);
        this.Oo = interfaceC0440il;
        StringBuilder sb = new StringBuilder();
        sb.append("regIMEStation() mVDIPIMEistener=");
        sb.append(this.Oo);
        LlLLL.m693O8oO888("FCentralManager", sb.toString());
        if (this.f581Ooo) {
            return;
        }
        try {
            LlLLL.m695O8("FCentralManager", "FAN:VS:[regIMEStation][_imelistener=" + interfaceC0440il + "][002]");
            if (interfaceC0440il != null) {
                LlLLL.m693O8oO888("FCentralManager", "regIMEStation() regStation ifstationmanagerservice=" + this.f572Oo8ooOo);
                if (m396O8oO888().regStation(0, this.f572Oo8ooOo) == 0) {
                    m523Ooo(true);
                }
            }
        } catch (RemoteException e7) {
            m523Ooo(false);
            m451O8oO888((Throwable) e7);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public boolean m492O8oO888(KeyEvent keyEvent) throws RemoteException {
        LlLLL.m695O8("FCentralManager", "FAN:VS:[Test_win_responseHomeBackWarp][getAction=" + keyEvent.getAction() + "][000]");
        if (keyEvent.getKeyCode() != 4 || f549O0O8Oo.size() != 1) {
            return true;
        }
        boolean zM493O8oO888 = m493O8oO888(f549O0O8Oo.get(0), SystemClock.uptimeMillis(), keyEvent.getAction(), "SYSDATA_KEY_BACK", keyEvent);
        LlLLL.m695O8("FCentralManager", "FAN:VS:[Test_win_responseHomeBackWarp][ret=" + zM493O8oO888 + "][001-001]");
        return zM493O8oO888;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m449O8oO888(Context context) {
        if (o8o0 || context == null || context.getPackageName().contains("XXXcom.example.my_virtualdisplay")) {
            return;
        }
        o8o0 = true;
        new Thread(new I1I());
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Object m446O8oO888(MotionEvent motionEvent) {
        int size = f549O0O8Oo.size();
        LlLLL.m693O8oO888("FCentralManager", "serachVDIPProcessInfoItemByTouchable: lenMain=" + size);
        for (int i7 = size + (-1); i7 >= 0; i7--) {
            try {
                ILL ill = f549O0O8Oo.get(i7);
                ArrayList<Ll1> arrayList = ill.f614O;
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    Object obj = arrayList.get(size2).f627O8oO888;
                    if (m461O8(obj) && m454O8oO888(obj, motionEvent)) {
                        return obj;
                    }
                }
                Object obj2 = ill.f61300oOOo.f627O8oO888;
                if (m461O8(obj2) && m454O8oO888(obj2, motionEvent)) {
                    return obj2;
                }
            } catch (Exception e7) {
                LlLLL.Oo0("FCentralManager", "serachVDIPProcessInfoItemByTouchable: " + e7.getMessage());
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m482O8oO888(FBootData fBootData) throws RemoteException {
        try {
            m396O8oO888().setBootData(fBootData);
        } catch (RemoteException e7) {
            m451O8oO888((Throwable) e7);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m483O8oO888(FProcessInfo fProcessInfo) throws RemoteException {
        LlLLL.m693O8oO888("FCentralManager", "fan:vs:setCurrentProcessInfo: _info=" + fProcessInfo);
        try {
            m396O8oO888().setCurrentVDIPProcessInfo(fProcessInfo);
        } catch (RemoteException e7) {
            m451O8oO888((Throwable) e7);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m487O8oO888(Object obj, Object obj2, Object obj3, Object obj4) throws RemoteException {
        String str;
        StringBuilder sb;
        LlLLL.m693O8oO888("FCentralManager", "setDisplayInfo: _objwin=" + obj + ", _objviewvisibility=" + obj3 + ", _objid=" + obj4);
        if (obj2 == null || obj == null || !com.carbit.carboxcore.IL1Iii.m801O8().OoO08o() || !(obj2 instanceof WindowManager.LayoutParams)) {
            return;
        }
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) obj2;
        LlLLL.m693O8oO888("FCentralManager", "setDisplayInfo: mVDIPId=" + f563O + ", getVDIPId()=" + m513O8O00oo() + ", getVDipWinToken()=" + m499O8O08OOo());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("setDisplayInfo: mVDIPWinAttrs=");
        sb2.append(f561800);
        sb2.append("\n, _objwinattrs=");
        sb2.append(obj2);
        LlLLL.m693O8oO888("FCentralManager", sb2.toString());
        String strM793O8oO888 = com.carbit.carboxcore.IL1Iii.m793O8oO888(com.carbit.carboxcore.IL1Iii.m79800oOOo());
        if (strM793O8oO888 != null && strM793O8oO888.endsWith(String.valueOf(5000)) && layoutParams.type == 2038) {
            LlLLL.Oo0("FCentralManager", "setDisplayInfo: return! processName=" + strM793O8oO888 + ", winAttrs.type=" + layoutParams.type);
            return;
        }
        boolean z6 = ((f561800 == null && m499O8O08OOo() == null) || ((Integer) obj3).intValue() == 0 || (f563O <= 0 && m513O8O00oo() <= 0)) ? false : true;
        LlLLL.m695O8("FCentralManager", "setDisplayInfo: isVisibility=" + z6 + ", token=" + layoutParams.token + ", type=" + layoutParams.type);
        if ((z6 || ((Integer) obj3).intValue() == 0) && (f563O > 0 || m513O8O00oo() > 0)) {
            if (f561800 != null || m499O8O08OOo() != null) {
                com.carbit.carboxcore.IL1Iii.m795OO8().m486O8oO888(obj, obj2, obj4);
                com.carbit.carboxcore.IL1Iii.m795OO8().m496O();
                return;
            }
            f561800 = layoutParams;
            LlLLL.m693O8oO888("FCentralManager", "setDisplayInfo: set mVDIPWinAttrs=" + f561800);
            FVDIPInfo fVDIPInfo = new FVDIPInfo();
            fVDIPInfo.m1017O8oO888(Process.myPid());
            fVDIPInfo.m1021Ooo(f563O);
            fVDIPInfo.m1018O8oO888(layoutParams);
            com.carbit.carboxcore.IL1Iii.m795OO8().m485O8oO888(fVDIPInfo);
            StringBuilder sb3 = new StringBuilder();
            sb3.append("setDisplayInfo: getVDipWinToken=");
            sb3.append(com.carbit.carboxcore.IL1Iii.m795OO8().m499O8O08OOo());
            str = "]002]";
            sb3.append("]002]");
            LlLLL.m695O8("FCentralManager", sb3.toString());
            sb = new StringBuilder();
            sb.append("setDisplayInfo: getVDIPId=");
            sb.append(com.carbit.carboxcore.IL1Iii.m795OO8().m513O8O00oo());
        } else {
            if (m457oo0OOO8().m396O8oO888().getVDIPRegState() != 1) {
                return;
            }
            sb = new StringBuilder();
            sb.append("FAN:VS:[setDisplayInfo:HVRCallbackProxy][toker=");
            sb.append(layoutParams.token);
            str = "]T001-001]";
        }
        sb.append(str);
        LlLLL.m695O8("FCentralManager", sb.toString());
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m489O8oO888(Object[] objArr) throws RemoteException {
        if (com.carbit.carbox.CBCore.y.IL.m756oo0OOO8()) {
            m487O8oO888(objArr[0], objArr[1], objArr[2], objArr[3]);
        } else {
            m487O8oO888(objArr[0], objArr[2], objArr[3], objArr[4]);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m485O8oO888(FVDIPInfo fVDIPInfo) throws RemoteException {
        if (fVDIPInfo != null) {
            try {
                m396O8oO888().setVDIPInfo(fVDIPInfo);
            } catch (RemoteException e7) {
                m451O8oO888((Throwable) e7);
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m484O8oO888(FSurfaceInfo fSurfaceInfo) throws RemoteException {
        LlLLL.m693O8oO888("FCentralManager", "fan:vs:setVDIPSurfaceInfo: _vdipsurfaceinfo=" + fSurfaceInfo);
        if (fSurfaceInfo != null) {
            try {
                m457oo0OOO8().m483O8oO888((FProcessInfo) null);
                f543O0o = false;
                m528o0o0(1);
                m396O8oO888().setSurfaceInfo(fSurfaceInfo, Process.myPid());
            } catch (RemoteException e7) {
                m451O8oO888((Throwable) e7);
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int m475O8oO888(Object obj, WindowManager.LayoutParams layoutParams, int i7, int i8) throws RemoteException {
        WindowManager.LayoutParams layoutParams2;
        LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life][processName=" + com.carbit.carbox.CBCore.a.IL1Iii.m43O8().f3O8oO888.f20O8oO888 + "][000]");
        LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life][obj=" + obj + "][000]");
        if (layoutParams != null) {
            oOO0808 = obj;
            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life][LayoutParams.width=" + layoutParams.width + "][000-TMP-001]");
            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life][LayoutParams.height=" + layoutParams.height + "][000-TMP-001]");
            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life][LayoutParams.horizontalMargin=" + layoutParams.horizontalMargin + "][000-TMP-001]");
            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life][LayoutParams.verticalMargin=" + layoutParams.verticalMargin + "][000-TMP-001]");
            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life][LayoutParams.horizontalWeight=" + layoutParams.horizontalWeight + "][000-TMP-001]");
            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life][LayoutParams.verticalWeight=" + layoutParams.verticalWeight + "][000-TMP-001]");
            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life][FCentralManager.mVDIPWinAttrs=" + f561800 + "][000-TMP-001]");
            LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life][vdipid=" + com.carbit.carboxcore.IL1Iii.m795OO8().m513O8O00oo() + "][000-TMP-001]");
            if (m513O8O00oo() > 0) {
                LlLLL.m693O8oO888("FCentralManager", "setWinState: _winattrs.screenBrightness=" + layoutParams.screenBrightness);
                layoutParams.screenBrightness = -1.0f;
            }
            if ((f561800 == null || !f552OoO) && com.carbit.carboxcore.IL1Iii.m795OO8().m513O8O00oo() > 0) {
                LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life][mVDIPWinAttrs.token=" + layoutParams.token + "][000-TMP]");
                ILL illM458O = m458O(obj);
                Ll1 ll1Oo0 = Oo0(obj);
                if (illM458O != null && ll1Oo0 != null) {
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[Test_win_setWinState][mPendingViewObjMutex=" + oOO0808 + "][001-000]");
                    if (illM458O.f608OO8.f627O8oO888 != m457oo0OOO8().f579O8) {
                        LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life][SubViewObj=" + illM458O.f608OO8.f627O8oO888 + "][DEBUG][001]");
                        LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life][mCurrentRootView=" + m457oo0OOO8().f579O8 + "][DEBUG][002]");
                    }
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life][subViewRoot=" + ll1Oo0.f627O8oO888 + "][DEBUG][003]");
                    Ll1 ll1 = illM458O.f608OO8;
                    if (ll1.f627O8oO888 == obj || ll1.f629O == 1000 || ll1Oo0.f629O == 1000) {
                        f547Oo = false;
                        ll1Oo0.f634o0O0O++;
                    } else {
                        f547Oo = true;
                    }
                } else if (illM458O == null && ll1Oo0 == null) {
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:isResponseHomeSysKey][setStationWinHome=" + com.carbit.carboxcore.IL1Iii.m795OO8().m513O8O00oo() + "][001Test");
                    m457oo0OOO8().m500OoO();
                }
                if (f547Oo) {
                    f547Oo = false;
                    LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life][_obj=" + obj + "][TEST]");
                    if (illM458O != null) {
                        Ll1 ll2 = illM458O.f61300oOOo;
                        ll2.f632o0o0 = i7;
                        if (i8 == 0) {
                            ll2.f633oO = true;
                        } else {
                            ll2.f633oO = false;
                        }
                    }
                    oOO0808 = null;
                    return 7;
                }
                LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life][_obj=" + obj + "][TEST_001]");
            }
            if (layoutParams.type <= 1999 && (((layoutParams2 = f561800) != null && layoutParams.token == layoutParams2.token) || ((com.carbit.carboxcore.IL1Iii.m795OO8().m396O8oO888().getVDipWinToken() != null && layoutParams.token == com.carbit.carboxcore.IL1Iii.m795OO8().m396O8oO888().getVDipWinToken()) || f5560oo0o >= 0))) {
                LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life][_winattrs.token=" + layoutParams.token + "][000-000]");
                int i9 = f5560oo0o;
                if (i9 < 0) {
                    WindowManager.LayoutParams layoutParams3 = f561800;
                    if (layoutParams3 != null) {
                        i9 = layoutParams3.type;
                        layoutParams.type = i9;
                    } else if (com.carbit.carboxcore.IL1Iii.m795OO8().m396O8oO888().getVDipWinType() >= 0) {
                        int vDipWinType = com.carbit.carboxcore.IL1Iii.m795OO8().m396O8oO888().getVDipWinType();
                        layoutParams.type = vDipWinType;
                        f5560oo0o = vDipWinType;
                    }
                } else {
                    layoutParams.type = i9;
                }
            }
            if (f561800 != null && com.carbit.carboxcore.IL1Iii.m795OO8().m513O8O00oo() < 0) {
                LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life][mVDIPWinAttrs.token=" + f561800.token + "][000-001-001]");
            }
        }
        LlLLL.m695O8("FCentralManager", "FAN:VS:[relayout:hook:view:life][_obj=" + obj + "][004e]");
        return -1;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m488O8oO888(boolean z6, String str, int i7) throws RemoteException {
        LlLLL.m693O8oO888("FCentralManager", "showOrCancelToast: show=" + z6 + " text=" + str + ", duration=" + i7);
        m396O8oO888().showOrCancelToast(Process.myPid(), z6, str, i7);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m479O8oO888(float f7, float f8) throws RemoteException {
        m396O8oO888().test(f7, f8);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m471O8oO888(Activity activity) {
        if (activity == null) {
            return -1;
        }
        LlLLL.m693O8oO888("FCentralManager", "tofrontActivity: activity=" + activity);
        m480O8oO888(activity.getTaskId(), 1);
        return 0;
    }
}
