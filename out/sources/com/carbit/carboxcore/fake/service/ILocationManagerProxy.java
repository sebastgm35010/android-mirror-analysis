package com.carbit.carboxcore.fake.service;

import android.location.ILocationListener;
import android.os.Build;
import android.os.IInterface;
import com.carbit.carbox.CBCore.a0.ILil;
import com.carbit.carbox.CBCore.o0.iILLL1;
import com.carbit.carbox.CBCore.p.IL;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.x.iIlLiL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import com.carbit.carboxcore.fake.service.context.LocationListenerProxy;
import java.lang.reflect.Method;
import java.util.Arrays;
import net.easyconn.carman.common.stats.EasyDriveProp;
import reflect.android.location.ILocationManager$Stub;

/* JADX INFO: loaded from: classes.dex */
public class ILocationManagerProxy extends com.carbit.carbox.CBCore.q.IL1Iii {

    @ProxyMethod("getAllProviders")
    public static class GetAllProviders extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return Arrays.asList("gps", "network");
        }
    }

    @ProxyMethod("getBestProvider")
    public static class GetBestProvider extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return IL.m434O() ? "gps" : method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getCurrentLocation")
    public static class GetCurrentLocation extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return IL.m434O() ? IL.Oo0().m437O8(com.carbit.carbox.CBCore.a.IL1Iii.Oo(), com.carbit.carbox.CBCore.a.IL1Iii.m46oO()).m1227O8oO888() : method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getLastKnownLocation")
    public static class GetLastKnownLocation extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return IL.m434O() ? IL.Oo0().m437O8(com.carbit.carbox.CBCore.a.IL1Iii.Oo(), com.carbit.carbox.CBCore.a.IL1Iii.m46oO()).m1227O8oO888() : method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getLastLocation")
    public static class GetLastLocation extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return IL.m434O() ? IL.Oo0().m437O8(com.carbit.carbox.CBCore.a.IL1Iii.Oo(), com.carbit.carbox.CBCore.a.IL1Iii.m46oO()).m1227O8oO888() : method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getProviderProperties")
    public static class GetProviderProperties extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            Object objInvoke = method.invoke(obj, objArr);
            if (IL.m434O()) {
                ILil.lLi1LL<Boolean> lli1ll = com.carbit.carbox.CBCore.n0.IL1Iii.f485Ooo;
                Boolean bool = Boolean.FALSE;
                lli1ll.m130Ooo(objInvoke, bool);
                if (IL.Oo0().m438Ooo(com.carbit.carbox.CBCore.a.IL1Iii.Oo(), com.carbit.carbox.CBCore.a.IL1Iii.m46oO()) == null) {
                    com.carbit.carbox.CBCore.n0.IL1Iii.f484O8.m130Ooo(objInvoke, bool);
                }
            }
            return objInvoke;
        }
    }

    @ProxyMethod("isLocationEnabledForUser")
    public static class IsLocationEnabledForUser extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ILil.m82O8oO888("ILocationManagerProxy", this, obj, method, objArr);
            Object objInvoke = method.invoke(obj, objArr);
            LlLLL.m693O8oO888("ILocationManagerProxy", "IsLocationEnabledForUser result:" + objInvoke);
            return objInvoke;
        }
    }

    @ProxyMethod("isProviderEnabledForUser")
    public static class IsProviderEnabledForUser extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ILil.m82O8oO888("ILocationManagerProxy", this, obj, method, objArr);
            if ("gps".equalsIgnoreCase(objArr[0].toString()) && Build.BOARD.equalsIgnoreCase("tangorpro")) {
                return Boolean.TRUE;
            }
            Object objInvoke = method.invoke(obj, objArr);
            LlLLL.m693O8oO888("ILocationManagerProxy", "isProviderEnabledForUser result:" + objInvoke);
            return objInvoke;
        }
    }

    @ProxyMethod("registerGnssStatusCallback")
    public static class RegisterGnssStatusCallback extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("registerLocationListener")
    public static class RegisterLocationListener extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            Object objM708Ooo;
            if (IL.m434O() && (objM708Ooo = iIlLiL.m708Ooo(objArr, ILocationListener.Stub.class)) != null) {
                try {
                    com.carbit.carbox.CBCore.m0.IL1Iii.C0035IL1Iii.f472Ooo.m130Ooo(objM708Ooo, new LocationListenerProxy().m1341O8oO888(com.carbit.carbox.CBCore.m0.IL1Iii.C0035IL1Iii.f472Ooo.m128Ooo()));
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("removeGpsStatusListener")
    public static class RemoveGpsStatusListener extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            iIlLiL.m710o0o0(objArr);
            if (IL.m434O()) {
                return 0;
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("removeUpdates")
    public static class RemoveUpdates extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            Object obj2 = objArr[0];
            if (!(obj2 instanceof IInterface)) {
                return method.invoke(obj, objArr);
            }
            IL.Oo0().m436O8oO888(((IInterface) obj2).asBinder());
            return 0;
        }
    }

    @ProxyMethod("requestLocationUpdates")
    public static class RequestLocationUpdates extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            if (IL.m434O()) {
                Object obj2 = objArr[1];
                if (obj2 instanceof IInterface) {
                    IL.Oo0().m439Ooo(((IInterface) obj2).asBinder());
                    return 0;
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setExtraLocationControllerPackageEnabled")
    public static class setExtraLocationControllerPackageEnabled extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return 0;
        }
    }

    public ILocationManagerProxy() {
        super(iILLL1.f528O8.m131O8oO888(EasyDriveProp.LOC));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        iIlLiL.m709Ooo(objArr);
        return super.invoke(obj, method, objArr);
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return ILocationManager$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888(EasyDriveProp.LOC));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888(EasyDriveProp.LOC);
    }
}
