package com.carbit.carboxcore.fake.service;

import com.carbit.carbox.CBCore.p.L11I;
import com.carbit.carbox.CBCore.q.ILil;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.x.iIlLiL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class IDisplayManagerProxy extends ILil {

    @ProxyMethod("createVirtualDisplay")
    public static class CreateVirtualDisplay extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo604O8oO888(Object obj) {
            L11I.f563O = ((Integer) obj).intValue();
            return obj;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            iIlLiL.m709Ooo(objArr);
            return method.invoke(obj, objArr);
        }
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        com.carbit.carbox.CBCore.l0.IL1Iii.f461Ooo.m130Ooo(com.carbit.carbox.CBCore.l0.IL1Iii.f460O8.m131O8oO888(new Object[0]), m599O());
        if (com.carbit.carboxcore.IL1Iii.m801O8().m827o08o()) {
            LlLLL.m695O8(ILil.f660O, "FAN:VS:[createVirtualDisplay:attachBaseContext][mProcessType=" + com.carbit.carboxcore.IL1Iii.m801O8().m827o08o() + "][005-004]");
        }
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return com.carbit.carbox.CBCore.l0.IL1Iii.f461Ooo.m125O8oO888(com.carbit.carbox.CBCore.l0.IL1Iii.f460O8.m131O8oO888(new Object[0]));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        m594O8oO888(new CreateVirtualDisplay());
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return com.carbit.carbox.CBCore.l0.IL1Iii.f461Ooo.m125O8oO888(com.carbit.carbox.CBCore.l0.IL1Iii.f460O8.m131O8oO888(new Object[0])) != m599O();
    }
}
