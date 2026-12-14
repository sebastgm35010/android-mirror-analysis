package com.carbit.carboxcore.fake.service.context;

import android.location.Location;
import com.carbit.carbox.CBCore.a.IL1Iii;
import com.carbit.carbox.CBCore.p.IL;
import com.carbit.carbox.CBCore.q.ILil;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LocationListenerProxy extends ILil {

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public Object f1291o0O0O;

    @ProxyMethod("onLocationChanged")
    public static class OnLocationChanged extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            Object obj2 = objArr[0];
            if (obj2 instanceof List) {
                List list = (List) obj2;
                list.clear();
                list.add(IL.Oo0().m437O8(IL1Iii.Oo(), IL1Iii.m46oO()).m1227O8oO888());
                objArr[0] = list;
            } else if (obj2 instanceof Location) {
                objArr[0] = IL.Oo0().m437O8(IL1Iii.Oo(), IL1Iii.m46oO()).m1227O8oO888();
            }
            return method.invoke(obj, objArr);
        }
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return this.f1291o0O0O;
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Object m1341O8oO888(Object obj) {
        this.f1291o0O0O = obj;
        mo351Ooo();
        return m599O();
    }
}
