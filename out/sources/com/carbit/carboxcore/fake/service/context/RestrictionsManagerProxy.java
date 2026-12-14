package com.carbit.carboxcore.fake.service.context;

import com.carbit.carbox.CBCore.o0.iILLL1;
import com.carbit.carbox.CBCore.q.IL1Iii;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import com.mapbox.api.matching.v5.MapboxMapMatching;
import java.lang.reflect.Method;
import reflect.android.content.IRestrictionsManager$Stub;

/* JADX INFO: loaded from: classes.dex */
public class RestrictionsManagerProxy extends IL1Iii {

    @ProxyMethod("getApplicationRestrictions")
    public static class GetApplicationRestrictions extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            objArr[0] = com.carbit.carboxcore.IL1Iii.Oo();
            return method.invoke(obj, objArr);
        }
    }

    public RestrictionsManagerProxy() {
        super(iILLL1.f528O8.m131O8oO888(MapboxMapMatching.IGNORE_RESTRICTIONS));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IRestrictionsManager$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888(MapboxMapMatching.IGNORE_RESTRICTIONS));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888(MapboxMapMatching.IGNORE_RESTRICTIONS);
    }
}
