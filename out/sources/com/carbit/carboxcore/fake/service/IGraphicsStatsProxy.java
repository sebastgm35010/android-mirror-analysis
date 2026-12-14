package com.carbit.carboxcore.fake.service;

import com.carbit.carbox.CBCore.o0.iILLL1;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.x.iIlLiL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
import reflect.android.view.IGraphicsStats$Stub;

/* JADX INFO: loaded from: classes.dex */
public class IGraphicsStatsProxy extends com.carbit.carbox.CBCore.q.IL1Iii {

    @ProxyMethod("requestBufferForProcess")
    public static class RequestBufferForProcess extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            iIlLiL.m709Ooo(objArr);
            return method.invoke(obj, objArr);
        }
    }

    public IGraphicsStatsProxy() {
        super(iILLL1.f528O8.m131O8oO888("graphicsstats"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IGraphicsStats$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("graphicsstats"));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888("graphicsstats");
    }
}
