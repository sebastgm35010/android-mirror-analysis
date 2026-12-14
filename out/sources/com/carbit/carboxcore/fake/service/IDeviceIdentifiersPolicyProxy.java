package com.carbit.carboxcore.fake.service;

import com.carbit.carbox.CBCore.o0.iILLL1;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.x.iIi1;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
import reflect.android.os.IDeviceIdentifiersPolicyService$Stub;

/* JADX INFO: loaded from: classes.dex */
public class IDeviceIdentifiersPolicyProxy extends com.carbit.carbox.CBCore.q.IL1Iii {

    @ProxyMethod("getSerialForPackage")
    public static class GetSerialForPackage extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return iIi1.m701O8oO888(com.carbit.carboxcore.IL1Iii.Oo());
        }
    }

    public IDeviceIdentifiersPolicyProxy() {
        super(iILLL1.f528O8.m131O8oO888("device_identifiers"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IDeviceIdentifiersPolicyService$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("device_identifiers"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL1Iii, com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getSerialForPackage"));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888("device_identifiers");
    }
}
