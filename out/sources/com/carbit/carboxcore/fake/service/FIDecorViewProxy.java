package com.carbit.carboxcore.fake.service;

import com.carbit.carbox.CBCore.q.ILil;
import com.carbit.carbox.CBCore.u0.lLi1LL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class FIDecorViewProxy extends ILil {

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public Object f123600oOOo = null;

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public Object f1237o0O0O;

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public lLi1LL f1238;

    @ProxyMethod("onWindowDragResizeStart")
    public static class onWindowDragResizeStart extends com.carbit.carbox.CBCore.q.lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo604O8oO888(Object obj) {
            return obj;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            LlLLL.m695O8("FIDecorViewProxy", "FAN:VS:[FIDecorViewProxy:onWindowDragResizeStart][who=" + obj + "][001]");
            return method.invoke(obj, objArr);
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo606O8oO888() {
            return "onWindowDragResizeStart";
        }
    }

    @ProxyMethod("onWindowSizeIsChanging")
    public static class onWindowSizeIsChanging extends com.carbit.carbox.CBCore.q.lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo604O8oO888(Object obj) {
            return obj;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            LlLLL.m695O8("FIDecorViewProxy", "FAN:VS:[FIDecorViewProxy:onWindowSizeIsChanging][who=" + obj + "][001]");
            return method.invoke(obj, objArr);
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo606O8oO888() {
            return "onWindowSizeIsChanging";
        }
    }

    public FIDecorViewProxy(lLi1LL lli1ll) {
        this.f1237o0O0O = null;
        this.f1238 = null;
        if (lli1ll != null) {
            this.f1238 = lli1ll;
            this.f1237o0O0O = lli1ll.Oo.m118Ooo();
        }
        LlLLL.m695O8("FIDecorViewProxy", "FAN:VS:[FIDecorViewProxy][mObj=" + this.f1237o0O0O + "][001]");
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        LlLLL.m695O8("FIDecorViewProxy", "FAN:VS:[FIDecorViewProxy][baseInvocation=" + obj + "][000]");
        LlLLL.m695O8("FIDecorViewProxy", "FAN:VS:[FIDecorViewProxy][proxyInvocation=" + obj2 + "][001]");
        this.f123600oOOo = obj2;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return this.f1237o0O0O;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return this.f123600oOOo != m599O();
    }
}
