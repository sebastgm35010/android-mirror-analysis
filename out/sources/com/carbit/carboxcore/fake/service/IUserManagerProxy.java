package com.carbit.carboxcore.fake.service;

import com.carbit.carbox.CBCore.f0.Ll1;
import com.carbit.carbox.CBCore.o0.iILLL1;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.t.I1I;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
import java.util.ArrayList;
import reflect.android.os.IUserManager$Stub;

/* JADX INFO: loaded from: classes.dex */
public class IUserManagerProxy extends com.carbit.carbox.CBCore.q.IL1Iii {

    @ProxyMethod("getApplicationRestrictions")
    public static class GetApplicationRestrictions extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            objArr[0] = com.carbit.carboxcore.IL1Iii.Oo();
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getProfileParent")
    public static class GetProfileParent extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return Ll1.f342Ooo.m115O8oO888(Integer.valueOf(com.carbit.carbox.CBCore.a.IL1Iii.Oo()), "CarBox", Ll1.f341O8);
        }
    }

    @ProxyMethod("getUsers")
    public static class GetUsers extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return new ArrayList();
        }
    }

    public IUserManagerProxy() {
        super(iILLL1.f528O8.m131O8oO888("user"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IUserManager$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("user"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL1Iii, com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        m594O8oO888(new I1I("getProfileParent", null));
        m594O8oO888(new I1I("getUserIcon", null));
        m594O8oO888(new I1I("getDefaultGuestRestrictions", null));
        m594O8oO888(new I1I("setDefaultGuestRestrictions", null));
        m594O8oO888(new I1I("removeRestrictions", null));
        m594O8oO888(new I1I("createUser", null));
        m594O8oO888(new I1I("createProfileForUser", null));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888("user");
    }
}
