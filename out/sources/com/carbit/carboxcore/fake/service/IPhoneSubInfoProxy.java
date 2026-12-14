package com.carbit.carboxcore.fake.service;

import android.telephony.TelephonyManager;
import android.util.Log;
import com.carbit.carbox.CBCore.o0.iILLL1;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.s0.ILil;
import com.carbit.carbox.CBCore.x.iIi1;
import com.carbit.carbox.CBCore.x.iIlLiL;
import com.carbit.carbox.CBCore.y.IL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
import net.easyconn.carman.mirror.PalaceGridItemLocal;

/* JADX INFO: loaded from: classes.dex */
public class IPhoneSubInfoProxy extends com.carbit.carbox.CBCore.q.IL1Iii {

    @ProxyMethod("getLine1NumberForSubscriber")
    public static class GetLine1NumberForSubscriber extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return null;
        }
    }

    @ProxyMethod("getSubscriberId")
    public static class GetSubscriberId extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                return IL.m75700oOOo() ? "unknown" : method.invoke(obj, method, objArr);
            } catch (Throwable unused) {
                return "unknown";
            }
        }
    }

    @ProxyMethod("getSubscriberIdForSubscriber")
    public static class GetSubscriberIdForSubscriber extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return iIi1.m701O8oO888(com.carbit.carboxcore.IL1Iii.Oo());
        }
    }

    public IPhoneSubInfoProxy() {
        super(iILLL1.f528O8.m131O8oO888("iphonesubinfo"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        Log.e("IPhoneSubInfoProxy", "Test");
        iIlLiL.m710o0o0(objArr);
        return super.invoke(obj, method, objArr);
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        if (IL.m752OO8()) {
            return ILil.f715o0o0.m128Ooo();
        }
        return ILil.f716oO.m121O8oO888((TelephonyManager) com.carbit.carboxcore.IL1Iii.m79800oOOo().getSystemService(PalaceGridItemLocal.KEY_PHONE), new Object[0]);
    }

    @Override // com.carbit.carbox.CBCore.q.IL1Iii, com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getNaiForSubscriber"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getDeviceSvn"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getDeviceSvnUsingSubId"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getGroupIdLevel1"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getGroupIdLevel1ForSubscriber"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getLine1AlphaTag"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getLine1AlphaTagForSubscriber"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getMsisdn"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getMsisdnForSubscriber"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getVoiceMailNumber"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getVoiceMailNumberForSubscriber"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getVoiceMailAlphaTag"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getVoiceMailAlphaTagForSubscriber"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getLine1Number"));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        if (IL.m752OO8()) {
            ILil.f715o0o0.m127O8(obj2);
        }
        m592O8oO888("iphonesubinfo");
    }
}
