package com.carbit.carboxcore.fake.service;

import android.content.ComponentName;
import com.carbit.carbox.CBCore.o0.iILLL1;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
import reflect.android.view.IAutoFillManager$Stub;

/* JADX INFO: loaded from: classes.dex */
public class IAutofillManagerProxy extends com.carbit.carbox.CBCore.q.IL1Iii {

    @ProxyMethod("startSession")
    public static class StartSession extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            if (objArr != null) {
                for (int i7 = 0; i7 < objArr.length; i7++) {
                    Object obj2 = objArr[i7];
                    if (obj2 != null && (obj2 instanceof ComponentName)) {
                        objArr[i7] = new ComponentName(com.carbit.carboxcore.IL1Iii.Oo(), com.carbit.carbox.CBCore.v.IL1Iii.m644O8(com.carbit.carbox.CBCore.a.IL1Iii.Oo0()));
                    }
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    public IAutofillManagerProxy() {
        super(iILLL1.f528O8.m131O8oO888("autofill"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IAutoFillManager$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("autofill"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL1Iii, com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        m594O8oO888(new StartSession());
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888("autofill");
    }
}
