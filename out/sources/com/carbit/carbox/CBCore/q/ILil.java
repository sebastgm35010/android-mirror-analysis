package com.carbit.carbox.CBCore.q;

import android.text.TextUtils;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.x.iIlLiL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import com.carbit.carboxcore.fake.hook.ProxyMethods;
import com.carbit.carboxcore.fake.hook.ScanClass;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class ILil implements InvocationHandler, IL {

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public static final String f660O = "ILil";

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public Object f662O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public Object f663Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public boolean f664o0o0;

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Map<String, lLi1LL> f661O8oO888 = new HashMap();

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public boolean f665oO = false;
    public String Oo0 = null;

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m594O8oO888(lLi1LL lli1ll) {
        this.f661O8oO888.put(lli1ll.mo606O8oO888(), lli1ll);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public abstract void mo596O8oO888(Object obj, Object obj2);

    public Class<?> Oo0() {
        return null;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        String str;
        StringBuilder sb;
        String str2;
        String str3 = this.Oo0;
        if (str3 != null && str3.contains("XXXcom.example.my_virtualdisplay.MainActivity@")) {
            LlLLL.m695O8(f660O, "FAN:VS:[invoke][method=" + method + "][001-001]");
        }
        lLi1LL lli1ll = this.f661O8oO888.get(method.getName());
        if (lli1ll == null || !lli1ll.mo608Ooo()) {
            try {
                if (mo601o0o0()) {
                    com.carbit.carbox.CBCore.a0.ILil.m82O8oO888(f660O, this, this.f663Ooo, method, objArr);
                }
                return method.invoke(this.f663Ooo, objArr);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                Objects.requireNonNull(cause);
                throw cause;
            }
        }
        if (this.f665oO) {
            str = f660O;
            sb = new StringBuilder();
            sb.append("FAN:VS:[ClassInvocationStub][isReleaseHook=");
            sb.append(this.f665oO);
            str2 = "][001]";
        } else {
            if (!com.carbit.carbox.CBCore.a.IL1Iii.m43O8().m6480()) {
                Object objMo605O8oO888 = lli1ll.mo605O8oO888(this.f663Ooo, method, objArr);
                return objMo605O8oO888 != null ? objMo605O8oO888 : lli1ll.mo604O8oO888(lli1ll.mo607Ooo(this.f663Ooo, method, objArr));
            }
            str = f660O;
            sb = new StringBuilder();
            sb.append("FAN:VS:[ClassInvocationStub][mIsReleaseHook=");
            sb.append(com.carbit.carbox.CBCore.a.IL1Iii.m43O8().m6480());
            str2 = "][002]";
        }
        sb.append(str2);
        LlLLL.m695O8(str, sb.toString());
        return null;
    }

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public Object m599O() {
        return this.f662O8;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public void m600O8() {
        this.f662O8 = null;
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: 〇Ooo */
    public void mo351Ooo() {
        Object objMo603o0O0O = mo603o0O0O();
        this.f663Ooo = objMo603o0O0O;
        this.f665oO = false;
        if (objMo603o0O0O != null) {
            Class<?> clsOo0 = Oo0();
            if (clsOo0 == null) {
                clsOo0 = this.f663Ooo.getClass();
            }
            ClassLoader classLoaderM602oO = m602oO();
            if (classLoaderM602oO == null) {
                classLoaderM602oO = this.f663Ooo.getClass().getClassLoader();
            }
            Object objNewProxyInstance = Proxy.newProxyInstance(classLoaderM602oO, iIlLiL.m706O8oO888(clsOo0), this);
            this.f662O8 = objNewProxyInstance;
            if (!this.f664o0o0) {
                mo596O8oO888(this.f663Ooo, objNewProxyInstance);
            }
        }
        mo593();
        for (Class<?> cls : getClass().getDeclaredClasses()) {
            m595O8oO888(cls);
        }
        ScanClass scanClass = (ScanClass) getClass().getAnnotation(ScanClass.class);
        if (scanClass != null) {
            for (Class<?> cls2 : scanClass.value()) {
                for (Class<?> cls3 : cls2.getDeclaredClasses()) {
                    m595O8oO888(cls3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public boolean mo601o0o0() {
        return false;
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public ClassLoader m602oO() {
        return null;
    }

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public abstract Object mo603o0O0O();

    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m597O8oO888(String str, lLi1LL lli1ll) {
        this.f661O8oO888.put(str, lli1ll);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m595O8oO888(Class<?> cls) {
        ProxyMethod proxyMethod = (ProxyMethod) cls.getAnnotation(ProxyMethod.class);
        if (proxyMethod != null) {
            String strValue = proxyMethod.value();
            if (!TextUtils.isEmpty(strValue)) {
                try {
                    m597O8oO888(strValue, (lLi1LL) cls.newInstance());
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        ProxyMethods proxyMethods = (ProxyMethods) cls.getAnnotation(ProxyMethods.class);
        if (proxyMethods != null) {
            for (String str : proxyMethods.value()) {
                try {
                    m597O8oO888(str, (lLi1LL) cls.newInstance());
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void mo598O8oO888(boolean z6) {
        this.f664o0o0 = z6;
    }
}
