package com.carbit.carboxcore.fake.service;

import android.content.Context;
import com.carbit.carbox.CBCore.a0.ILil;
import com.carbit.carbox.CBCore.o0.iILLL1;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.x.iIlLiL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
import reflect.com.android.internal.telephony.ITelecomService$Stub;

/* JADX INFO: loaded from: classes.dex */
public class ITelecomProxy extends com.carbit.carbox.CBCore.q.IL1Iii {

    @ProxyMethod("getCallStateUsingPackage")
    public static class GetCallStateUsingPackage extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ILil.m83O8oO888("getCallStateUsingPackage", method, objArr);
            iIlLiL.m709Ooo(objArr);
            Context contextM79800oOOo = com.carbit.carboxcore.IL1Iii.m79800oOOo();
            if (contextM79800oOOo == null || contextM79800oOOo.checkCallingPermission("android.permission.READ_PHONE_STATE") != 0) {
                return method.invoke(obj, objArr);
            }
            return 0;
        }
    }

    public ITelecomProxy() {
        super(iILLL1.f528O8.m131O8oO888("telecom"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return ITelecomService$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("telecom"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL1Iii, com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("showInCallScreen"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getDefaultOutgoingPhoneAccount"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getUserSelectedOutgoingPhoneAccount"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getCallCapablePhoneAccounts"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getSelfManagedPhoneAccounts"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getOwnSelfManagedPhoneAccounts"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getPhoneAccountsSupportingScheme"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getPhoneAccountsForPackage"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getPhoneAccount"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("clearAccounts"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("isVoiceMailNumber"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getVoiceMailNumber"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getLine1Number"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("silenceRinger"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("isInCall"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("isInManagedCall"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("isRinging"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("acceptRingingCall"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("acceptRingingCallWithVideoState("));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("cancelMissedCallsNotification"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("handlePinMmi"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("handlePinMmiForPhoneAccount"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getAdnUriForPhoneAccount"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("isTtySupported"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getCurrentTtyMode"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("placeCall"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("endCall"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("startConference"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("setDefaultDialer"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("isIncomingCallPermitted"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("isOutgoingCallPermitted"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("isInSelfManagedCall"));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888("telecom");
    }
}
