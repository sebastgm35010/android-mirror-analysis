package com.carbit.carbox.CBCore.s;

import com.carbit.carbox.CBCore.o0.iILLL1;
import java.lang.reflect.Method;
import reflect.android.app.usage.IStorageStatsManager$Stub;

/* JADX INFO: loaded from: classes.dex */
public class I11li1 extends com.carbit.carbox.CBCore.q.IL1Iii {
    public I11li1() {
        super(iILLL1.f528O8.m131O8oO888("storagestats"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        com.carbit.carbox.CBCore.x.iIlLiL.m709Ooo(objArr);
        return super.invoke(obj, method, objArr);
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IStorageStatsManager$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("storagestats"));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888("storagestats");
    }
}
