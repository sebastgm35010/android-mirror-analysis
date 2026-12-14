package com.carbit.carbox.CBCore.t;

import com.carbit.carbox.CBCore.q.lLi1LL;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class ILil extends lLi1LL {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int f721O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final String f722Ooo;

    public ILil(String str, int i7) {
        this.f721O8oO888 = i7;
        this.f722Ooo = str;
    }

    @Override // com.carbit.carbox.CBCore.q.lLi1LL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public String mo606O8oO888() {
        return this.f722Ooo;
    }

    @Override // com.carbit.carbox.CBCore.q.lLi1LL
    /* JADX INFO: renamed from: 〇Ooo */
    public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
        ((Integer) objArr[this.f721O8oO888]).intValue();
        objArr[this.f721O8oO888] = Integer.valueOf(com.carbit.carboxcore.IL1Iii.m797o0o8());
        return method.invoke(obj, objArr);
    }
}
