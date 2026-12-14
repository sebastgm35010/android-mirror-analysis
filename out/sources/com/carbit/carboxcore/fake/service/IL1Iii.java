package com.carbit.carboxcore.fake.service;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.SparseIntArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.carbit.carbox.CBCore.x.LlLLL;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii implements com.carbit.carbox.CBCore.q.IL, Handler.Callback {

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public static String f125600oOOo = "FHVRCallbackProxy";

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public IL1Iii f1258O;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.u0.lLi1LL f1262oO;

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public GestureDetector.SimpleOnGestureListener f1257O8oO888 = new C0049IL1Iii();

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public GestureDetector f1260Ooo = new GestureDetector(this.f1257O8oO888);

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public boolean f1259O8 = false;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public Handler.Callback f1261o0o0 = null;
    public final SparseIntArray Oo0 = new SparseIntArray();

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public lLi1LL f1263o0O0O = lLi1LL.VIEWSTATUS_NONE;

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public Thread f1264 = null;

    public static /* synthetic */ class I1I {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public static final /* synthetic */ int[] f1265O8oO888;

        static {
            int[] iArr = new int[lLi1LL.values().length];
            f1265O8oO888 = iArr;
            try {
                iArr[lLi1LL.VIEWSTATUS_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.fake.service.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C0049IL1Iii extends GestureDetector.SimpleOnGestureListener {
        public C0049IL1Iii() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f7, float f8) {
            return false;
        }
    }

    public class ILil implements Runnable {
        public ILil() {
        }

        /* JADX INFO: Infinite loop detected, blocks: 9, insns: 0 */
        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    Thread.sleep(3000L);
                } catch (InterruptedException e7) {
                    e7.printStackTrace();
                }
                IL1Iii.this.f1262oO.O8.m114O8oO888(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, 300.0f, 300.0f, 0));
                IL1Iii.this.f1262oO.O8.m114O8oO888(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, 300.0f, 300.0f, 0));
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.fake.service.IL1Iii$I丨L, reason: invalid class name */
    public enum IL {
        INFOTYPE_NONE,
        INFOTYPE_VIEWSTATUS,
        INFOTYPE_GESTUREDETECTOR,
        INFOTYPE_GESTURELISTENER,
        INFOTYPE_END
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.fake.service.IL1Iii$l丨Li1LL, reason: invalid class name */
    public enum lLi1LL {
        VIEWSTATUS_NONE,
        VIEWSTATUS_CREATE,
        VIEWSTATUS_SHWOED,
        VIEWSTATUS_HITED,
        VIEWSTATUS_DESTROY,
        VIEWSTATUS_END
    }

    public IL1Iii(com.carbit.carbox.CBCore.u0.lLi1LL lli1ll) {
        this.f1262oO = null;
        this.f1258O = null;
        LlLLL.m695O8(f125600oOOo, "FAN:VS:[testLiteIME:HVRCallbackProxy][mHandler=" + lli1ll.f775OO8.m118Ooo() + "][000]");
        this.f1262oO = lli1ll;
        this.f1258O = this;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        LlLLL.m695O8(f125600oOOo, "FAN:VS:[testLiteIME:handleMessage][what=" + message.what + ",mobj=" + this.f1262oO + "][000]");
        if (message.what == com.carbit.carbox.CBCore.u0.lLi1LL.f772o0.m123Ooo().intValue()) {
            LlLLL.m695O8(f125600oOOo, "FAN:VS:[relayoutAsync:handleMessage][msg.arg1=" + message.arg1 + ",msg.arg2=" + message.arg2 + "][001]");
        }
        if (com.carbit.carbox.CBCore.y.IL.m75700oOOo() && message.what == com.carbit.carbox.CBCore.u0.lLi1LL.o8.m123Ooo().intValue() && I1I.f1265O8oO888[this.f1263o0O0O.ordinal()] == 1) {
            this.f1259O8 = true;
        }
        if (message.what != com.carbit.carbox.CBCore.u0.lLi1LL.Oo8.m123Ooo().intValue()) {
            return false;
        }
        lLi1LL lli1ll = this.f1263o0O0O;
        if ((lli1ll != lLi1LL.VIEWSTATUS_NONE && lli1ll != lLi1LL.VIEWSTATUS_DESTROY) || this.f1264 != null) {
            return false;
        }
        this.f1264 = new Thread(new ILil());
        return false;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public int m1321O8() {
        if (this.f1262oO == null || com.carbit.carbox.CBCore.o0.I1I.m358O8oO888().getInstance(m1320O8oO888(this.f1262oO)) == null) {
            return -1;
        }
        com.carbit.carbox.CBCore.o0.I1I.m358O8oO888().getInstance(m1320O8oO888(this.f1262oO)).f500O8oO888.m119Ooo(this.f1261o0o0);
        return -1;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final Handler.Callback m1322Ooo(com.carbit.carbox.CBCore.u0.lLi1LL lli1ll) {
        if (lli1ll == null || com.carbit.carbox.CBCore.o0.I1I.m358O8oO888().getInstance(m1320O8oO888(lli1ll)) == null) {
            return null;
        }
        return com.carbit.carbox.CBCore.o0.I1I.m358O8oO888().getInstance(m1320O8oO888(lli1ll)).f500O8oO888.m118Ooo();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Handler m1320O8oO888(com.carbit.carbox.CBCore.u0.lLi1LL lli1ll) {
        if (lli1ll != null) {
            return lli1ll.f775OO8.m118Ooo();
        }
        return null;
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: 〇Ooo */
    public void mo351Ooo() {
        LlLLL.m695O8(f125600oOOo, "injectHook: mobj=" + com.carbit.carbox.CBCore.a0.ILil.m79O8oO888(this.f1262oO));
        com.carbit.carbox.CBCore.u0.lLi1LL lli1ll = this.f1262oO;
        if (lli1ll != null) {
            this.f1261o0o0 = m1322Ooo(lli1ll);
            LlLLL.m695O8(f125600oOOo, "injectHook: mOtherCallback=" + this.f1261o0o0);
            Handler.Callback callback = this.f1261o0o0;
            if (callback != null && (callback == this || callback.getClass().getName().equals(getClass().getName()))) {
                LlLLL.m695O8(f125600oOOo, "FAN:VS:[getHCallback][mOtherCallback=" + this.f1261o0o0 + "][002]");
                this.f1261o0o0 = null;
            }
            LlLLL.m695O8(f125600oOOo, "FAN:VS:[getHCallback][getH(mobj)=" + m1320O8oO888(this.f1262oO) + "][003]");
            if (com.carbit.carbox.CBCore.o0.I1I.m358O8oO888().getInstance(m1320O8oO888(this.f1262oO)) != null) {
                com.carbit.carbox.CBCore.o0.I1I.m358O8oO888().getInstance(m1320O8oO888(this.f1262oO)).f500O8oO888.m119Ooo(this);
            }
        }
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        Handler.Callback callbackM1322Ooo = m1322Ooo(this.f1262oO);
        return (callbackM1322Ooo == null || callbackM1322Ooo == this) ? false : true;
    }
}
