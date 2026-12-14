package com.carbit.carboxcore.fake.service;

import com.carbit.carbox.CBCore.o0.iILLL1;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.y.IL;
import com.carbit.carbox.CBCore.y.IiL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import reflect.android.bluetooth.IBluetoothManager$Stub;

/* JADX INFO: loaded from: classes.dex */
public class IBluetoothManagerProxy extends com.carbit.carbox.CBCore.q.IL1Iii {

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public static Object f124400oOOo;

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public static Object f1245;

    @ProxyMethod("getAddress")
    public static class GetAddress extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IBluetoothManagerProxy", this, obj, method, objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getBluetoothGatt")
    public static class GetBluetoothGatt extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IBluetoothManagerProxy", this, obj, method, objArr);
            Object unused = IBluetoothManagerProxy.f124400oOOo = method.invoke(obj, objArr);
            return IBluetoothManagerProxy.f1245;
        }
    }

    @ProxyMethod("getProfileConnectionState")
    public static class GetProfileConnectionState extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IBluetoothManagerProxy", this, obj, method, objArr);
            return method.invoke(obj, objArr);
        }
    }

    public class IL1Iii implements InvocationHandler {
        public IL1Iii() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IBluetoothManagerProxy", this, IBluetoothManagerProxy.f124400oOOo, method, objArr);
            if (IBluetoothManagerProxy.f124400oOOo != null) {
                return method.invoke(IBluetoothManagerProxy.f124400oOOo, objArr);
            }
            return null;
        }
    }

    public static class ILil extends lLi1LL {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final String f1247O8oO888;

        public ILil(String str) {
            this.f1247O8oO888 = str;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo606O8oO888() {
            return this.f1247O8oO888;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IBluetoothManagerProxy", this, obj, method, objArr);
            IBluetoothManagerProxy.m1294Ooo(objArr);
            return method.invoke(obj, objArr);
        }
    }

    public IBluetoothManagerProxy() {
        super(iILLL1.f528O8.m131O8oO888("bluetooth_manager"));
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static void m1294Ooo(Object[] objArr) {
        if (objArr != null) {
            for (Object obj : objArr) {
                if (com.carbit.carbox.CBCore.e0.IL1Iii.f275O8oO888.m104O8oO888().isInstance(obj)) {
                    IiL.m769O8oO888(obj, com.carbit.carboxcore.IL1Iii.m797o0o8());
                }
            }
        }
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IBluetoothManager$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("bluetooth_manager"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL1Iii, com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        lLi1LL iL1Iii;
        m594O8oO888((lLi1LL) new com.carbit.carbox.CBCore.t.IL1Iii("getSystemConfigEnabledProfilesForPackage"));
        if (IL.m756oo0OOO8()) {
            m594O8oO888((lLi1LL) new ILil("enable"));
            m594O8oO888((lLi1LL) new ILil("enableNoAutoConnect"));
            m594O8oO888((lLi1LL) new ILil("disable"));
            m594O8oO888((lLi1LL) new ILil("getAddress"));
            m594O8oO888((lLi1LL) new ILil("getName"));
            m594O8oO888((lLi1LL) new ILil("onFactoryReset"));
            m594O8oO888((lLi1LL) new ILil("enableBle"));
            iL1Iii = new ILil("disableBle");
        } else {
            m594O8oO888((lLi1LL) new com.carbit.carbox.CBCore.t.IL1Iii("enable"));
            m594O8oO888((lLi1LL) new com.carbit.carbox.CBCore.t.IL1Iii("disable"));
            m594O8oO888((lLi1LL) new com.carbit.carbox.CBCore.t.IL1Iii("enableNoAutoConnect"));
            m594O8oO888((lLi1LL) new com.carbit.carbox.CBCore.t.IL1Iii("updateBleAppCount"));
            m594O8oO888((lLi1LL) new com.carbit.carbox.CBCore.t.IL1Iii("enableBle"));
            iL1Iii = new com.carbit.carbox.CBCore.t.IL1Iii("disableBle");
        }
        m594O8oO888(iL1Iii);
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888("bluetooth_manager");
        try {
            f1245 = Proxy.newProxyInstance(mo603o0O0O().getClass().getClassLoader(), new Class[]{Class.forName("android.bluetooth.IBluetoothGatt")}, new IL1Iii());
        } catch (ClassNotFoundException e7) {
            e7.printStackTrace();
        }
    }
}
