package com.carbit.carboxcore.fake.service;

import android.os.IInterface;
import com.carbit.carbox.CBCore.o0.iILLL1;
import com.carbit.carbox.CBCore.q.ILil;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.s.lIiI;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.x.iIlLiL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
import reflect.android.media.session.ISessionManager$Stub;

/* JADX INFO: loaded from: classes.dex */
public class IMediaSessionManagerProxy extends com.carbit.carbox.CBCore.q.IL1Iii {

    @ProxyMethod("createSession")
    public static class CreateSession extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            if (objArr != null && objArr.length > 0 && (objArr[0] instanceof String)) {
                objArr[0] = com.carbit.carboxcore.IL1Iii.Oo();
            }
            Object objInvoke = method.invoke(obj, objArr);
            if (!(objInvoke instanceof IInterface)) {
                return objInvoke;
            }
            try {
                lIiI liii = new lIiI((IInterface) objInvoke);
                liii.mo351Ooo();
                Object objM599O = liii.m599O();
                if (objM599O == null) {
                    return objInvoke;
                }
                LlLLL.m693O8oO888(ILil.f660O, "createSession success: result=" + objInvoke + ", proxyInvocation=" + objM599O);
                return objM599O;
            } catch (Throwable th) {
                LlLLL.m698Ooo(ILil.f660O, "createSession", th);
                return objInvoke;
            }
        }
    }

    public IMediaSessionManagerProxy() {
        super(iILLL1.f528O8.m131O8oO888("media_session"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        iIlLiL.m705O8oO888(objArr);
        com.carbit.carbox.CBCore.a0.ILil.m83O8oO888(ILil.f660O, method, objArr);
        return super.invoke(obj, method, objArr);
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return ISessionManager$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("media_session"));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888("media_session");
    }
}
