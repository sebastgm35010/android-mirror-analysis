package com.carbit.carbox.CBCore.u;

import android.os.Bundle;
import android.os.IInterface;
import com.carbit.carbox.CBCore.y.IiL;
import java.lang.reflect.Method;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii extends com.carbit.carbox.CBCore.q.ILil {

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public IInterface f726o0O0O;

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public String f727;

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
    }

    @Override // com.carbit.carbox.CBCore.q.ILil, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        if ("asBinder".equals(method.getName())) {
            return method.invoke(this.f726o0O0O, objArr);
        }
        if (objArr != null && objArr.length > 0) {
            Object obj2 = objArr[0];
            if (obj2 instanceof String) {
                objArr[0] = this.f727;
                if ("android_id".equals(obj2)) {
                    return m633O8oO888("android_id", "");
                }
            } else if (com.carbit.carbox.CBCore.e0.IL1Iii.f275O8oO888.m104O8oO888().isInstance(obj2)) {
                IiL.m769O8oO888(obj2, com.carbit.carboxcore.IL1Iii.m797o0o8());
            }
        }
        return method.invoke(this.f726o0O0O, objArr);
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return this.f726o0O0O;
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Bundle m633O8oO888(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("name", str);
        bundle.putString(EasyDriveProp.VALUE, str2);
        return bundle;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public IInterface m634O8oO888(IInterface iInterface, String str) {
        this.f726o0O0O = iInterface;
        this.f727 = str;
        mo351Ooo();
        return (IInterface) m599O();
    }
}
