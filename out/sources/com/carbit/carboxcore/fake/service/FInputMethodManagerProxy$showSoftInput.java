package com.carbit.carboxcore.fake.service;

import android.view.inputmethod.InputMethodManager;
import com.carbit.carbox.CBCore.p.L11I;
import com.carbit.carbox.CBCore.q.ILil;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.y.IL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@ProxyMethod("showSoftInput")
public class FInputMethodManagerProxy$showSoftInput extends lLi1LL {
    @Override // com.carbit.carbox.CBCore.q.lLi1LL
    /* JADX INFO: renamed from: 〇Ooo */
    public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
        if (com.carbit.carbox.CBCore.v0.IL1Iii.m649O8oO888().getInstance(com.carbit.carboxcore.IL1Iii.m79800oOOo().getSystemService(InputMethodManager.class)) != null) {
            InputMethodManager inputMethodManagerM131O8oO888 = IL.m75700oOOo() ? com.carbit.carbox.CBCore.v0.IL1Iii.f811O80Oo0O.m131O8oO888(Integer.valueOf(L11I.f563O), com.carbit.carboxcore.IL1Iii.m79800oOOo().getMainLooper()) : com.carbit.carbox.CBCore.v0.IL1Iii.Oo.m131O8oO888(Integer.valueOf(L11I.f563O));
            LlLLL.m695O8(ILil.f660O, "FAN:VS:[FInputMethodManagerProxy:HVRCallbackProxy:getWho][obj=" + inputMethodManagerM131O8oO888 + "][002-003]");
        }
        String str = ILil.f660O;
        LlLLL.m695O8(str, "FAN:VS:[FInputMethodManagerProxy:showSoftInput][method=" + method + "][001]");
        LlLLL.m695O8(str, "FAN:VS:[testIME:FInputMethodManagerProxy:showSoftInput][args[0]=" + objArr[0] + "][002]");
        com.carbit.carbox.CBCore.v0.IL1Iii iL1Iii = com.carbit.carbox.CBCore.v0.IL1Iii.m649O8oO888().getInstance(com.carbit.carbox.CBCore.v0.IL1Iii.f812o0o8.m123Ooo().get(0));
        LlLLL.m695O8(str, "FAN:VS:[testIME:FInputMethodManagerProxy:showSoftInput][obj=" + iL1Iii.f81500oOOo.m118Ooo() + "][002-001]");
        objArr[0] = iL1Iii.f81500oOOo.m118Ooo();
        return method.invoke(obj, objArr);
    }
}
