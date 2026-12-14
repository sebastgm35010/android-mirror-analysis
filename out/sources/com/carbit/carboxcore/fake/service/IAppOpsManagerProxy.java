package com.carbit.carboxcore.fake.service;

import android.app.AppOpsManager;
import com.carbit.carbox.CBCore.a0.ILil;
import com.carbit.carbox.CBCore.b0.C0435il;
import com.carbit.carbox.CBCore.o0.iILLL1;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.x.iIlLiL;
import com.carbit.carbox.CBCore.y.IL;
import com.carbit.carbox.CBCore.y.IiL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
import reflect.com.android.internal.app.IAppOpsService$Stub;

/* JADX INFO: loaded from: classes.dex */
public class IAppOpsManagerProxy extends com.carbit.carbox.CBCore.q.IL1Iii {

    @ProxyMethod("checkOperation")
    public static class CheckOperation extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("checkPackage")
    public static class CheckPackage extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return 0;
        }
    }

    @ProxyMethod("noteOperation")
    public static class NoteOperation extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("noteProxyOperation")
    public static class NoteProxyOperation extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ILil.m82O8oO888("IAppOpsManagerProxy", this, obj, method, objArr);
            if (!IL.m756oo0OOO8()) {
                return 0;
            }
            for (Object obj2 : objArr) {
                if (com.carbit.carbox.CBCore.e0.IL1Iii.f275O8oO888.m104O8oO888().isInstance(obj2)) {
                    IiL.m769O8oO888(obj2, com.carbit.carboxcore.IL1Iii.m797o0o8());
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("noteProxyOperationWithState")
    public static class NoteProxyOperationWithState extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ILil.m82O8oO888("IAppOpsManagerProxy", this, obj, method, objArr);
            if (!IL.m756oo0OOO8()) {
                return 0;
            }
            for (Object obj2 : objArr) {
                if (com.carbit.carbox.CBCore.e0.ILil.f278O8oO888.m104O8oO888().isInstance(obj2)) {
                    IiL.m768O8oO888(obj2);
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    public IAppOpsManagerProxy() {
        super(iILLL1.f528O8.m131O8oO888("appops"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        iIlLiL.m709Ooo(objArr);
        return super.invoke(obj, method, objArr);
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IAppOpsService$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("appops"));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        if (C0435il.f174Ooo != null) {
            try {
                C0435il.f174Ooo.m130Ooo((AppOpsManager) com.carbit.carboxcore.IL1Iii.m79800oOOo().getSystemService("appops"), m599O());
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
        m592O8oO888("appops");
    }
}
