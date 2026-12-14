package com.carbit.carboxcore.fake.service;

import android.os.IInterface;
import com.carbit.carbox.CBCore.o0.iILLL1;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.u0.IiL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.x.iIlLiL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
import reflect.android.view.IWindowManager$Stub;

/* JADX INFO: loaded from: classes.dex */
public class IWindowManagerProxy extends com.carbit.carbox.CBCore.q.IL1Iii {

    @ProxyMethod("isKeyguardLockedWithPackageName")
    public static class IsKeyguardLockedWithPackageName extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            iIlLiL.m709Ooo(objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("openSession")
    public static class OpenSession extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            LlLLL.m693O8oO888("WindowManagerStub", "IWindowManager.openSession:");
            IWindowSessionProxy.m1337OO8().m1338O8oO888((IInterface) method.invoke(obj, objArr));
            IWindowSessionProxy.m1337OO8().mo351Ooo();
            return IWindowSessionProxy.m1337OO8().m599O();
        }
    }

    public IWindowManagerProxy() {
        super(iILLL1.f528O8.m131O8oO888("window"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IWindowManager$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("window"));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888("window");
        IiL.f762Ooo.m127O8(null);
    }
}
