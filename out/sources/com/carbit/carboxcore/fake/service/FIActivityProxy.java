package com.carbit.carboxcore.fake.service;

import android.app.Activity;
import android.os.RemoteException;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.carbit.carbox.CBCore.p.L11I;
import com.carbit.carbox.CBCore.q.ILil;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class FIActivityProxy extends ILil {

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public Object f1233o0O0O;

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public Object f1234 = null;

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public Object f123200oOOo = null;

    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public static final /* synthetic */ int[] f1235O8oO888;

        static {
            int[] iArr = new int[com.carbit.carboxcore.fake.service.IL1Iii.IL.values().length];
            f1235O8oO888 = iArr;
            try {
                iArr[com.carbit.carboxcore.fake.service.IL1Iii.IL.INFOTYPE_VIEWSTATUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1235O8oO888[com.carbit.carboxcore.fake.service.IL1Iii.IL.INFOTYPE_NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1235O8oO888[com.carbit.carboxcore.fake.service.IL1Iii.IL.INFOTYPE_GESTUREDETECTOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1235O8oO888[com.carbit.carboxcore.fake.service.IL1Iii.IL.INFOTYPE_GESTURELISTENER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @ProxyMethod("TEST_dispatchTouchEvent")
    public static class TEST_dispatchTouchEvent extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo604O8oO888(Object obj) {
            return obj;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            LlLLL.m695O8("FIActivityProxy", "FAN:VS:[TEST_dispatchTouchEvent::hook][method=" + method + "][tmp]");
            int length = objArr.length;
            for (int i7 = 0; i7 < length; i7++) {
                Object obj2 = objArr[i7];
                if (obj2 != null && (obj2 instanceof MotionEvent)) {
                    MotionEvent motionEvent = (MotionEvent) obj2;
                    float x6 = motionEvent.getX();
                    float y6 = motionEvent.getY();
                    if (y6 > 0.0f) {
                        try {
                            ((MotionEvent) obj2).setLocation(x6 - 0.0f, y6 - 0.0f);
                            com.carbit.carboxcore.IL1Iii.m795OO8().m522Ooo((MotionEvent) obj2, 0, 0);
                        } catch (RemoteException e7) {
                            e7.printStackTrace();
                            LlLLL.m697Ooo("FIActivityProxy", "FAN:VS:[dispatchTouchEvent::hook][err=" + e7 + "][002-002]");
                        }
                    }
                }
            }
            return method.invoke(obj, objArr);
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo606O8oO888() {
            return "TEST_dispatchTouchEvent";
        }
    }

    @ProxyMethod("dispatchTouchEvent")
    public static class dispatchTouchEvent extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo604O8oO888(Object obj) {
            return obj;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carboxcore.fake.service.IL1Iii.IL il;
            com.carbit.carboxcore.fake.service.IL1Iii.lLi1LL lli1ll;
            if (obj instanceof Activity) {
                MotionEvent motionEvent = (MotionEvent) objArr[0];
                GestureDetector gestureDetector = (GestureDetector) FIActivityProxy.m1271Ooo(com.carbit.carboxcore.fake.service.IL1Iii.IL.INFOTYPE_GESTUREDETECTOR);
                if (gestureDetector != null) {
                    gestureDetector.onTouchEvent(motionEvent);
                }
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    il = com.carbit.carboxcore.fake.service.IL1Iii.IL.INFOTYPE_VIEWSTATUS;
                    lli1ll = com.carbit.carboxcore.fake.service.IL1Iii.lLi1LL.VIEWSTATUS_HITED;
                } else if (actionMasked == 1 || actionMasked == 3 || actionMasked == 4 || actionMasked == 6 || actionMasked == 11 || actionMasked == 12) {
                    il = com.carbit.carboxcore.fake.service.IL1Iii.IL.INFOTYPE_VIEWSTATUS;
                    lli1ll = com.carbit.carboxcore.fake.service.IL1Iii.lLi1LL.VIEWSTATUS_CREATE;
                }
                FIActivityProxy.m1270Ooo(il, obj, lli1ll, 0, 0);
            }
            return method.invoke(obj, objArr);
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo606O8oO888() {
            return "dispatchTouchEvent";
        }
    }

    @ProxyMethod("onActionModeStarted")
    public static class onActionModeStarted extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo604O8oO888(Object obj) {
            return obj;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            LlLLL.m695O8("FIActivityProxy", "FAN:VS:[IActivityProxy:onActionModeStarted][who=" + obj + "][001]");
            return method.invoke(obj, objArr);
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo606O8oO888() {
            return "onActionModeStarted";
        }
    }

    @ProxyMethod("onAttachedToWindow")
    public static class onAttachedToWindow extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo604O8oO888(Object obj) {
            return obj;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            LlLLL.m695O8("FIActivityProxy", "FAN:VS:[IActivityProxy:onAttachedToWindow][who=" + obj + "][001]");
            FIActivityProxy.m1270Ooo(com.carbit.carboxcore.fake.service.IL1Iii.IL.INFOTYPE_VIEWSTATUS, obj, com.carbit.carboxcore.fake.service.IL1Iii.lLi1LL.VIEWSTATUS_CREATE, 0, 0);
            return method.invoke(obj, objArr);
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo606O8oO888() {
            return "onAttachedToWindow";
        }
    }

    @ProxyMethod("onContentChanged")
    public static class onContentChanged extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo604O8oO888(Object obj) {
            return obj;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            LlLLL.m695O8("FIActivityProxy", "FAN:VS:[IActivityProxy:onContentChanged][who=" + obj + "][001]");
            return method.invoke(obj, objArr);
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo606O8oO888() {
            return "onContentChanged";
        }
    }

    @ProxyMethod("onDestroy")
    public static class onDestroy extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo604O8oO888(Object obj) {
            return obj;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            LlLLL.m695O8("FIActivityProxy", "FAN:VS:[IActivityProxy:onDestroy][who=" + obj + "][001]");
            return method.invoke(obj, objArr);
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo606O8oO888() {
            return "onDestroy";
        }
    }

    @ProxyMethod("onDetachedFromWindow")
    public static class onDetachedFromWindow extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo604O8oO888(Object obj) {
            return obj;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            LlLLL.m695O8("FIActivityProxy", "FAN:VS:[IActivityProxy:onDetachedFromWindow][who=" + obj + "][001]");
            FIActivityProxy.m1270Ooo(com.carbit.carboxcore.fake.service.IL1Iii.IL.INFOTYPE_VIEWSTATUS, obj, com.carbit.carboxcore.fake.service.IL1Iii.lLi1LL.VIEWSTATUS_DESTROY, 0, 0);
            return method.invoke(obj, objArr);
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo606O8oO888() {
            return "onDetachedFromWindow";
        }
    }

    @ProxyMethod("onPanelClosed")
    public static class onPanelClosed extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo604O8oO888(Object obj) {
            return obj;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            LlLLL.m695O8("FIActivityProxy", "FAN:VS:[IActivityProxy:onPanelClosed][who=" + obj + "][001]");
            LlLLL.m695O8("FIActivityProxy", "FAN:VS:[IActivityProxy:onPanelClosed][arg0=" + objArr[0] + "][002]");
            return method.invoke(obj, objArr);
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo606O8oO888() {
            return "onPanelClosed";
        }
    }

    @ProxyMethod("onWindowFocusChanged")
    public static class onWindowFocusChanged extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo604O8oO888(Object obj) {
            return obj;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            LlLLL.m695O8("FIActivityProxy", "FAN:VS:[IActivityProxy:onWindowFocusChanged][who=" + obj + "][001]");
            return method.invoke(obj, objArr);
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo606O8oO888() {
            return "onWindowFocusChanged";
        }
    }

    public FIActivityProxy(Activity activity) {
        this.f1233o0O0O = activity;
        LlLLL.m695O8("FIActivityProxy", "FAN:VS:[IActivityProxy][mObj=" + this.f1233o0O0O + "][001]");
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static Object m1271Ooo(com.carbit.carboxcore.fake.service.IL1Iii.IL il) {
        L11I.ILL illM458O = L11I.m458O(L11I.m457oo0OOO8().f579O8);
        int i7 = IL1Iii.f1235O8oO888[il.ordinal()];
        if (i7 != 3) {
            if (i7 == 4 && illM458O != null) {
                return illM458O.f61300oOOo.f635.f1257O8oO888;
            }
        } else if (illM458O != null) {
            return illM458O.f61300oOOo.f635.f1260Ooo;
        }
        return null;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return this.f1233o0O0O;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        m594O8oO888(new dispatchTouchEvent());
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static int m1270Ooo(com.carbit.carboxcore.fake.service.IL1Iii.IL il, Object obj, Object obj2, int i7, int i8) {
        L11I.ILL illM458O;
        com.carbit.carboxcore.fake.service.IL1Iii iL1Iii;
        if (IL1Iii.f1235O8oO888[il.ordinal()] != 1) {
            return -1;
        }
        if ((obj instanceof Activity) && (illM458O = L11I.m458O(L11I.m457oo0OOO8().f579O8)) != null && illM458O.f616Ooo == ((Activity) obj) && (iL1Iii = illM458O.f61300oOOo.f635) != null) {
            iL1Iii.f1263o0O0O = (com.carbit.carboxcore.fake.service.IL1Iii.lLi1LL) obj2;
        }
        return 0;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        LlLLL.m695O8("FIActivityProxy", "FAN:VS:[inject][proxyInvocation=" + m599O() + "][001]");
        L11I.f562OO0 = m599O();
        this.f123200oOOo = m599O();
        this.f1234 = obj2;
        LlLLL.m695O8("FIActivityProxy", "FAN:VS:[inject][002]");
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return this.f1234 != m599O();
    }
}
