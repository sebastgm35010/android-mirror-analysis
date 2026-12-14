package com.carbit.carboxcore.fake.service;

import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@ProxyMethod("invalidateDrawable")
public class FIViewRootimplProxy$invalidateDrawable extends lLi1LL {
    @Override // com.carbit.carbox.CBCore.q.lLi1LL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public Object mo604O8oO888(Object obj) {
        return obj;
    }

    @Override // com.carbit.carbox.CBCore.q.lLi1LL
    /* JADX INFO: renamed from: 〇Ooo */
    public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
        LlLLL.m695O8("FIViewRootimplProxy", "FAN:VS:[FIViewRootimplProxy:invalidateDrawable][who=" + obj + "][001]");
        return method.invoke(obj, objArr);
    }

    @Override // com.carbit.carbox.CBCore.q.lLi1LL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public String mo606O8oO888() {
        return "invalidateDrawable";
    }
}
