package com.carbit.carbox.CBCore.u0;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Handler;
import android.os.IInterface;
import android.view.Choreographer;
import android.view.Display;
import android.view.InputEvent;
import android.view.Surface;
import android.view.View;
import android.view.WindowManager;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.u0.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class lLi1LL extends com.carbit.carbox.CBCore.a0.IL1Iii<lLi1LL> {

    /* JADX INFO: renamed from: O8〇, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.L11I<Integer> f767O8;
    public static com.carbit.carbox.CBCore.a0.ILil.L11I<Integer> Oo8;
    public static com.carbit.carbox.CBCore.a0.ILil.L11I<Integer> o8;

    /* JADX INFO: renamed from: o〇〇〇8O0〇8, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.L11I<Integer> f768o8O08;

    /* JADX INFO: renamed from: 〇88O8008〇, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.L11I<Integer> f76988O8008;

    /* JADX INFO: renamed from: 〇8OOO, reason: contains not printable characters */
    public static final com.carbit.carbox.CBCore.a0.ILil f7708OOO;

    /* JADX INFO: renamed from: 〇8o00〇, reason: contains not printable characters */
    public static final lLi1LL f7718o00;

    /* JADX INFO: renamed from: 〇o0, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.L11I<Integer> f772o0;

    /* JADX INFO: renamed from: 〇〇O8〇0〇, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.L11I<Integer> f773O80;
    public com.carbit.carbox.CBCore.a0.ILil.I1I<Void> O8;

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Object> f774O8oO888;

    /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Handler> f775OO8;
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<View> Oo;
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Display> Oo0;
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Rect> OoO08o;

    /* JADX INFO: renamed from: Oo〇, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.I1I<Integer> f776Oo;

    /* JADX INFO: renamed from: O〇, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Choreographer> f777O;

    /* JADX INFO: renamed from: O〇0O8Oo, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Rect> f778O0O8Oo;

    /* JADX INFO: renamed from: O〇80Oo0O, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Object> f779O80Oo0O;

    /* JADX INFO: renamed from: O〇8O08OOo, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Rect> f780O8O08OOo;

    /* JADX INFO: renamed from: O〇o8ooOo〇, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Rect> f781Oo8ooOo;

    /* JADX INFO: renamed from: O〇oO, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.I1I<Object> f782OoO;

    /* JADX INFO: renamed from: O〇〇〇o, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Rect> f783Oo;

    /* JADX INFO: renamed from: o0o8〇, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Region> f784o0o8;
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Boolean> o8o0;
    public com.carbit.carbox.CBCore.a0.ILil.I1I<Integer> oOO0808;

    /* JADX INFO: renamed from: oo0〇OO〇O8, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Rect> f785oo0OOO8;

    /* JADX INFO: renamed from: o〇0〇8o〇, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Rect> f786o08o;

    /* JADX INFO: renamed from: o〇0〇OoO, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.I1I<Object> f787o0OoO;

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Thread> f78800oOOo;

    /* JADX INFO: renamed from: 〇0oo0〇o, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.I1I<Void> f7890oo0o;

    /* JADX INFO: renamed from: 〇80o, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Runnable> f79080o;

    /* JADX INFO: renamed from: 〇8〇0, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Object> f79180;

    /* JADX INFO: renamed from: 〇8〇〇00, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.I1I<Void> f792800;

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Object> f793O;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Context> f794O8;

    /* JADX INFO: renamed from: 〇O8O00oo〇, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Boolean> f795O8O00oo;

    /* JADX INFO: renamed from: 〇OO〇〇〇0, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.I1I<Void> f796OO0;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Object> f797Ooo;

    /* JADX INFO: renamed from: 〇O〇, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.I1I<View> f798O;

    /* JADX INFO: renamed from: 〇o08o, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.I1I<Void> f799o08o;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Object> f800o0o0;

    /* JADX INFO: renamed from: 〇o8OOoO0, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.I1I<Void> f801o8OOoO0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<WindowManager.LayoutParams> f802oO;

    /* JADX INFO: renamed from: 〇oO00O, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Boolean> f803oO00O;

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Object> f804o0O0O;

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Surface> f805;

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.u0.l丨Li1LL$IL1Iii */
    public static class IL1Iii extends com.carbit.carbox.CBCore.a0.IL1Iii<IL1Iii> {

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public static IL1Iii f806O8;

        /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
        public static final com.carbit.carbox.CBCore.a0.ILil f807o0o0 = com.carbit.carbox.CBCore.a0.ILil.m100oO("android.view.ViewRootImpl$W");

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<WeakReference<Object>> f808O8oO888;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<IInterface> f809Ooo;

        public IL1Iii() {
            com.carbit.carbox.CBCore.a0.ILil iLil = f807o0o0;
            this.f808O8oO888 = iLil.m103O8oO888("mViewAncestor");
            this.f809Ooo = iLil.m103O8oO888("mWindowSession");
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public static IL1Iii m639O8oO888() {
            if (f806O8 == null) {
                IL1Iii iL1Iii = new IL1Iii();
                f806O8 = iL1Iii;
                iL1Iii.initSuper(f807o0o0, iL1Iii);
            }
            return f806O8;
        }
    }

    static {
        com.carbit.carbox.CBCore.a0.ILil iLilM100oO = com.carbit.carbox.CBCore.a0.ILil.m100oO("android.view.ViewRootImpl");
        f7708OOO = iLilM100oO;
        f7718o00 = new lLi1LL();
        Oo8 = iLilM100oO.m105O("MSG_PROCESS_INPUT_EVENTS");
        f76988O8008 = iLilM100oO.m105O("MSG_DISPATCH_INPUT_EVENT");
        f768o8O08 = iLilM100oO.m105O("MSG_INVALIDATE");
        f767O8 = iLilM100oO.m105O("MSG_DISPATCH_WINDOW_SHOWN");
        o8 = iLilM100oO.m105O("MSG_SYSTEM_GESTURE_EXCLUSION_CHANGED");
        f772o0 = iLilM100oO.m105O("MSG_WINDOW_MOVED");
        f773O80 = iLilM100oO.m105O("MSG_SHOW_INSETS");
    }

    public lLi1LL() {
        com.carbit.carbox.CBCore.a0.ILil iLil = f7708OOO;
        this.f774O8oO888 = iLil.m103O8oO888("mWindow");
        this.f797Ooo = iLil.m103O8oO888("mWindowSession");
        this.f794O8 = iLil.m103O8oO888("mContext");
        this.f800o0o0 = iLil.m103O8oO888("mInputChannel");
        this.f802oO = iLil.m103O8oO888("mWindowAttributes");
        this.Oo0 = iLil.m103O8oO888("mDisplay");
        this.f793O = iLil.m103O8oO888("mSurfaceSession");
        this.f804o0O0O = iLil.m103O8oO888("mBoundsSurfaceControl");
        this.f805 = iLil.m103O8oO888("mBoundsSurface");
        this.f78800oOOo = iLil.m103O8oO888("mThread");
        this.f775OO8 = iLil.m103O8oO888("mHandler");
        this.f785oo0OOO8 = iLil.m103O8oO888("mLastLayoutFrame");
        this.f779O80Oo0O = iLil.m103O8oO888("mInputEventReceiver");
        this.Oo = iLil.m103O8oO888("mView");
        this.f784o0o8 = iLil.m103O8oO888("mTransparentRegion");
        this.f781Oo8ooOo = iLil.m103O8oO888("mTmpFrame");
        this.f783Oo = iLil.m103O8oO888("mWinFrame");
        this.f79180 = iLil.m103O8oO888("mTmpFrames");
        this.f795O8O00oo = iLil.m103O8oO888("mWindowFocusChanged");
        this.f803oO00O = iLil.m103O8oO888("mUpcomingWindowFocus");
        this.o8o0 = iLil.m103O8oO888("mAdded");
        this.f786o08o = iLil.m103O8oO888("mPendingOverscanInsets");
        this.OoO08o = iLil.m103O8oO888("mPendingContentInsets");
        this.f778O0O8Oo = iLil.m103O8oO888("mPendingVisibleInsets");
        this.f780O8O08OOo = iLil.m103O8oO888("mPendingStableInsets");
        this.f798O = iLil.m102O8oO888("getView", new Class[0]);
        Class cls = Boolean.TYPE;
        this.f799o08o = iLil.m102O8oO888("windowFocusChanged", cls, cls);
        this.f801o8OOoO0 = iLil.m102O8oO888("windowFocusChanged", cls);
        this.f79080o = iLil.m103O8oO888("mTraversalRunnable");
        this.f777O = iLil.m103O8oO888("mChoreographer");
        this.O8 = iLil.m102O8oO888("enqueueInputEvent", InputEvent.class);
        Class<?> clsM86O8 = com.carbit.carbox.CBCore.a0.ILil.m86O8("android.view.InputEventReceiver");
        Class cls2 = Integer.TYPE;
        this.f792800 = iLil.m102O8oO888("enqueueInputEvent", InputEvent.class, clsM86O8, cls2, cls);
        this.f782OoO = iLil.m102O8oO888("obtainQueuedInputEvent", InputEvent.class, com.carbit.carbox.CBCore.a0.ILil.m86O8("android.view.InputEventReceiver"), cls2);
        this.f796OO0 = iLil.m102O8oO888("deliverInputEvent", com.carbit.carbox.CBCore.a0.ILil.m86O8("android.view.ViewRootImpl$QueuedInputEvent"));
        this.f7890oo0o = iLil.m102O8oO888("dispatchInputEvent", InputEvent.class);
        this.f776Oo = iLil.m102O8oO888("relayoutWindow", WindowManager.LayoutParams.class, cls2, cls);
        this.oOO0808 = iLil.m102O8oO888("getDisplayId", new Class[0]);
        this.f787o0OoO = iLil.m102O8oO888("getImeFocusController", new Class[0]);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static lLi1LL m638O8oO888() {
        lLi1LL lli1ll = f7718o00;
        lli1ll.initSuper(f7708OOO, lli1ll);
        return lli1ll;
    }
}
