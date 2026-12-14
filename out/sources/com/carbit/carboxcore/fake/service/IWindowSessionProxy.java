package com.carbit.carboxcore.fake.service;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import com.carbit.carbox.CBCore.a0.ILil;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class IWindowSessionProxy extends com.carbit.carbox.CBCore.q.IL1Iii {

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public IInterface f1290;

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public static final IWindowSessionProxy f128900oOOo = new IWindowSessionProxy(new IL1Iii());

    /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
    public static Runnable f1288OO8 = null;

    @ProxyMethod("addToDisplay")
    public static class AddToDisplay extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo604O8oO888(Object obj) {
            LlLLL.m695O8("WindowSessionStub", "FAN:VS:[setVDIPInfo:addToDisplay][result=" + obj + "][003]");
            return obj;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            Object obj2 = objArr[0];
            LlLLL.m699o0o0("WindowSessionStub", "addToDisplay: w=" + obj2 + " ,viewRootImpl=" + com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii.m639O8oO888().getInstance(obj2).f808O8oO888.m118Ooo().get()).getObj());
            for (Object obj3 : objArr) {
                if (obj3 != null && (obj3 instanceof WindowManager.LayoutParams)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("FAN:VS:[HVRCallbackProxy:addToDisplay][packageName=");
                    WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) obj3;
                    sb.append(layoutParams.packageName);
                    sb.append("][004-001]");
                    LlLLL.m695O8("WindowSessionStub", sb.toString());
                    layoutParams.packageName = com.carbit.carboxcore.IL1Iii.Oo();
                    LlLLL.m695O8("WindowSessionStub", "FAN:VS:[setVDIPInfo:addToDisplay][packageName=" + com.carbit.carboxcore.IL1Iii.Oo() + "][004-002]");
                }
            }
            if (com.carbit.carboxcore.IL1Iii.m801O8().OoO08o()) {
                com.carbit.carboxcore.IL1Iii.m795OO8().m489O8oO888(objArr);
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("addToDisplayAsUser")
    public static class AddToDisplayAsUser extends AddToDisplay {
    }

    public class IL1Iii implements IInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    @ProxyMethod("finishDrawing")
    public static class finishDrawing extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo604O8oO888(Object obj) throws RemoteException {
            return obj;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            LlLLL.m695O8("WindowSessionStub", "FAN:VS:[Test_win_finishDrawing][obj=" + obj + "][001-001]");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("grantEmbeddedWindowFocus")
    public static class grantEmbeddedWindowFocus extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo604O8oO888(Object obj) throws RemoteException {
            return obj;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            LlLLL.m695O8("WindowSessionStub", "FAN:VS:[Test_win_grantEmbeddedWindowFocus][obj=" + obj + "][001-001]");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("moveFocusToAdjacentWindow")
    public static class moveFocusToAdjacentWindow extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo604O8oO888(Object obj) throws RemoteException {
            return obj;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            LlLLL.m695O8("WindowSessionStub", "FAN:VS:[Test_win_moveFocusToAdjacentWindow][obj=" + obj + "][001-001]");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("relayout")
    public static class relayout extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo604O8oO888(Object obj) throws RemoteException {
            if (com.carbit.carboxcore.IL1Iii.m801O8().OoO08o()) {
                com.carbit.carbox.CBCore.v0.IL1Iii iL1Iii = com.carbit.carbox.CBCore.v0.IL1Iii.m649O8oO888().getInstance(com.carbit.carboxcore.IL1Iii.m79800oOOo().getSystemService(InputMethodManager.class));
                if (iL1Iii != null) {
                    LlLLL.m695O8("WindowSessionStub", "FAN:VS:[FInputMethodManagerProxy:getWho][obj=" + iL1Iii.f814O8oO888.m118Ooo() + "][002-005]");
                }
                LlLLL.m693O8oO888("WindowSessionStub", "FAN:VS:[test:setDisplayInfo] [result=" + obj + "][T002-008]");
                com.carbit.carboxcore.IL1Iii.m795OO8().m5050oo0o();
            }
            return obj;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            int iM519Ooo;
            Object obj2 = objArr[0];
            LlLLL.m699o0o0("WindowSessionStub", "relayout: w=" + obj2 + " ,viewRootImpl=" + com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii.m639O8oO888().getInstance(obj2).f808O8oO888.m118Ooo().get()).getObj());
            ILil.m82O8oO888("WindowSessionStub", this, obj, method, objArr);
            LlLLL.m695O8("WindowSessionStub", "FAN:VS:[setVDIPInfo:relayout][who=" + obj + "][003]");
            return (!com.carbit.carboxcore.IL1Iii.m801O8().OoO08o() || (iM519Ooo = com.carbit.carboxcore.IL1Iii.m795OO8().m519Ooo(objArr)) <= 0) ? method.invoke(obj, objArr) : Integer.valueOf(iM519Ooo);
        }
    }

    @ProxyMethod("remove")
    public static class remove extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo604O8oO888(Object obj) {
            if (com.carbit.carboxcore.IL1Iii.m801O8().OoO08o()) {
                com.carbit.carboxcore.IL1Iii.m795OO8().m50680o();
            }
            return obj;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            Object obj2 = objArr[0];
            LlLLL.m699o0o0("WindowSessionStub", "remove: w=" + obj2 + " ,viewRootImpl=" + com.carbit.carbox.CBCore.u0.lLi1LL.m638O8oO888().getInstance(com.carbit.carbox.CBCore.u0.lLi1LL.IL1Iii.m639O8oO888().getInstance(obj2).f808O8oO888.m118Ooo().get()).getObj());
            if (com.carbit.carboxcore.IL1Iii.m801O8().OoO08o()) {
                com.carbit.carboxcore.IL1Iii.m795OO8().m533oO(objArr[0]);
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setInsets")
    public static class setInsets extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo604O8oO888(Object obj) throws RemoteException {
            return obj;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            LlLLL.m695O8("WindowSessionStub", "FAN:VS:[Test_win_setInsets][obj=" + obj + "][001-001]");
            return method.invoke(obj, objArr);
        }
    }

    public IWindowSessionProxy(IInterface iInterface) {
        super(iInterface.asBinder());
        this.f1290 = iInterface;
    }

    /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
    public static IWindowSessionProxy m1337OO8() {
        return f128900oOOo;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
    }

    /* JADX INFO: renamed from: oo0〇OO〇O8, reason: contains not printable characters */
    public int m1339oo0OOO8() {
        this.f665oO = true;
        m600O8();
        m134000oOOo();
        return 0;
    }

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public int m134000oOOo() {
        return 0;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return this.f1290;
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m1338O8oO888(Object obj) {
        LlLLL.m699o0o0("WindowSessionStub", "initProxy: " + obj);
        IInterface iInterface = (IInterface) obj;
        m591O8oO888(iInterface.asBinder());
        this.f1290 = iInterface;
        this.f665oO = false;
        return 0;
    }
}
