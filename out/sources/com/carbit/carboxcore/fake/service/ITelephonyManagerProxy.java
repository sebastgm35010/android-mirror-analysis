package com.carbit.carboxcore.fake.service;

import com.carbit.carbox.CBCore.a0.ILil;
import com.carbit.carbox.CBCore.o0.iILLL1;
import com.carbit.carbox.CBCore.p.IL;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.x.iIi1;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
import net.easyconn.carman.mirror.PalaceGridItemLocal;
import reflect.com.android.internal.telephony.ITelephony$Stub;

/* JADX INFO: loaded from: classes.dex */
public class ITelephonyManagerProxy extends com.carbit.carbox.CBCore.q.IL1Iii {

    @ProxyMethod("getAllCellInfo")
    public static class GetAllCellInfo extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ILil.m82O8oO888("ITelephonyManagerProxy", this, obj, method, objArr);
            if (IL.m434O()) {
                return IL.Oo0().m435O8oO888(com.carbit.carbox.CBCore.a.IL1Iii.Oo(), com.carbit.carbox.CBCore.a.IL1Iii.m46oO());
            }
            try {
                return method.invoke(obj, objArr);
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    @ProxyMethod("getCellLocation")
    public static class GetCellLocation extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            if (!IL.m434O() || IL.Oo0().m438Ooo(com.carbit.carbox.CBCore.a.IL1Iii.Oo(), com.carbit.carbox.CBCore.a.IL1Iii.m46oO()) == null) {
                return method.invoke(obj, objArr);
            }
            return null;
        }
    }

    @ProxyMethod("getDeviceId")
    public static class GetDeviceId extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return iIi1.m701O8oO888(com.carbit.carboxcore.IL1Iii.Oo());
        }
    }

    @ProxyMethod("getDeviceIdWithFeature")
    public static class GetDeviceIdWithFeature extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return iIi1.m701O8oO888(com.carbit.carboxcore.IL1Iii.Oo());
        }
    }

    @ProxyMethod("getImeiForSlot")
    public static class GetImeiForSlot extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return iIi1.m701O8oO888(com.carbit.carboxcore.IL1Iii.Oo());
        }
    }

    @ProxyMethod("getLine1NumberForDisplay")
    public static class GetLine1NumberForDisplay extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return null;
        }
    }

    @ProxyMethod("getMeidForSlot")
    public static class GetMeidForSlot extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return iIi1.m701O8oO888(com.carbit.carboxcore.IL1Iii.Oo());
        }
    }

    @ProxyMethod("getNeighboringCellInfo")
    public static class GetNeighboringCellInfo extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return IL.m434O() ? IL.Oo0().m440o0o0(com.carbit.carbox.CBCore.a.IL1Iii.Oo(), com.carbit.carbox.CBCore.a.IL1Iii.m46oO()) : method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getNetworkOperator")
    public static class GetNetworkOperator extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getNetworkTypeForSubscriber")
    public static class GetNetworkTypeForSubscriber extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                return method.invoke(obj, objArr);
            } catch (Throwable unused) {
                return 0;
            }
        }
    }

    @ProxyMethod("getSubscriberId")
    public static class GetSubscriberId extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return iIi1.m701O8oO888(com.carbit.carboxcore.IL1Iii.Oo());
        }
    }

    @ProxyMethod("isUserDataEnabled")
    public static class IsUserDataEnabled extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return Boolean.TRUE;
        }
    }

    public ITelephonyManagerProxy() {
        super(iILLL1.f528O8.m131O8oO888(PalaceGridItemLocal.KEY_PHONE));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return ITelephony$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888(PalaceGridItemLocal.KEY_PHONE));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888(PalaceGridItemLocal.KEY_PHONE);
    }
}
