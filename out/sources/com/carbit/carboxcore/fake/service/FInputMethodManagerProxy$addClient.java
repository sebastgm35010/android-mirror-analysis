package com.carbit.carboxcore.fake.service;

import android.os.Binder;
import com.carbit.carbox.CBCore.q.ILil;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@ProxyMethod("addClient")
public class FInputMethodManagerProxy$addClient extends lLi1LL {
    @Override // com.carbit.carbox.CBCore.q.lLi1LL
    /* JADX INFO: renamed from: 〇Ooo */
    public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
        String str = ILil.f660O;
        LlLLL.m695O8(str, "FAN:VS:[testIME:HVRCallbackProxy][FRInputMethodManager.sInstanceMap=" + com.carbit.carbox.CBCore.v0.IL1Iii.f812o0o8.m123Ooo().size() + "][T000]");
        LlLLL.m695O8(str, "FAN:VS:[testIME:FInputMethodManagerProxy:addClient][method=" + method + "][001]");
        LlLLL.m695O8(str, "FAN:VS:[testIME:FInputMethodManagerProxy:addClient][did=" + objArr[2] + "][002]");
        LlLLL.m695O8(str, "FAN:VS:[testIME:FInputMethodManagerProxy:addClient][args[1]=" + objArr[1] + "][002-001]");
        LlLLL.m695O8(str, "FAN:VS:[testIME:FInputMethodManagerProxy:addClient][args[0]=" + objArr[0] + "][002-002]");
        LlLLL.m695O8(str, "FAN:VS:[testIME:FInputMethodManagerProxy:addClient][getHostPkg=" + com.carbit.carboxcore.IL1Iii.Oo() + "][000]");
        LlLLL.m695O8(str, "FAN:VS:[testIME:FInputMethodManagerProxy:addClient][getCallingUid=" + Binder.getCallingUid() + "][000]");
        LlLLL.m695O8(str, "FAN:VS:[testIME:FInputMethodManagerProxy:addClient][getCallingPid=" + Binder.getCallingPid() + "][000]");
        LlLLL.m695O8(str, "FAN:VS:[testIME:FInputMethodManagerProxy:addClient][getUidByPid=" + com.carbit.carboxcore.IL1Iii.m805o0O0O().m562O8(Binder.getCallingPid()) + "][000]");
        LlLLL.m695O8(str, "FAN:VS:[testIME:FInputMethodManagerProxy:addClient][getHostUid=" + com.carbit.carboxcore.IL1Iii.m797o0o8() + "][000]");
        LlLLL.m695O8(str, "FAN:VS:[testIME:FInputMethodManagerProxy:addClient][getHostUserId=" + com.carbit.carboxcore.IL1Iii.m796Oo8ooOo() + "][000]");
        LlLLL.m695O8(str, "FAN:VS:[testIME:FInputMethodManagerProxy:addClient][getNameForUid1=" + com.carbit.carboxcore.IL1Iii.m802O8O00oo().getNameForUid(Binder.getCallingUid()) + "][000]");
        if (((Integer) objArr[2]).intValue() == 0) {
            LlLLL.m695O8(str, "FAN:VS:[testIME:FInputMethodManagerProxy:addClient][args[1]=" + objArr[1] + "][002-003]");
        }
        return method.invoke(obj, objArr);
    }
}
