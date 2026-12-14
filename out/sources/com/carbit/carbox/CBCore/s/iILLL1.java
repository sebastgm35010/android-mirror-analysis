package com.carbit.carbox.CBCore.s;

import com.carbit.carbox.CBCore.q.lLi1LL;
import java.lang.reflect.Method;
import reflect.android.net.IConnectivityManager$Stub;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.s.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class iILLL1 extends com.carbit.carbox.CBCore.q.IL1Iii {

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.s.iI丨LLL1$IL1Iii */
    public class IL1Iii extends lLi1LL {
        public IL1Iii() {
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo606O8oO888() {
            return "getNetworkInfoForUid";
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.x.iIlLiL.m707O8(objArr);
            return method.invoke(obj, objArr);
        }
    }

    public iILLL1() {
        super(com.carbit.carbox.CBCore.o0.iILLL1.f528O8.m131O8oO888("connectivity"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o0〇o0 */
    public boolean mo601o0o0() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IConnectivityManager$Stub.asInterface.m131O8oO888(com.carbit.carbox.CBCore.o0.iILLL1.f528O8.m131O8oO888("connectivity"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL1Iii, com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        super.mo593();
        m594O8oO888(new IL1Iii());
        m594O8oO888(new com.carbit.carbox.CBCore.t.I1I("isTetheringSupported", Boolean.TRUE));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("requestNetwork"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getNetworkCapabilities"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("listenForNetwork"));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888("connectivity");
    }
}
