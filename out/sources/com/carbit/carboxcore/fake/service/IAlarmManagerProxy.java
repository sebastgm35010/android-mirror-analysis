package com.carbit.carboxcore.fake.service;

import android.os.WorkSource;
import androidx.core.app.NotificationCompat;
import com.carbit.carbox.CBCore.o0.iILLL1;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.t.I1I;
import com.carbit.carbox.CBCore.x.ILil;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
import reflect.android.app.IAlarmManager$Stub;

/* JADX INFO: loaded from: classes.dex */
public class IAlarmManagerProxy extends com.carbit.carbox.CBCore.q.IL1Iii {

    @ProxyMethod("set")
    public static class Set extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo605O8oO888(Object obj, Method method, Object[] objArr) throws Throwable {
            if (objArr[0] instanceof String) {
                objArr[0] = com.carbit.carboxcore.IL1Iii.Oo();
            }
            int iM669O8oO888 = ILil.m669O8oO888(objArr, (Class<?>) WorkSource.class);
            if (iM669O8oO888 >= 0) {
                objArr[iM669O8oO888] = null;
            }
            return Boolean.TRUE;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                return method.invoke(obj, method, objArr);
            } catch (Throwable th) {
                th.printStackTrace();
                return 0;
            }
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo606O8oO888() {
            return "set";
        }
    }

    @ProxyMethod("setTime")
    public static class SetTime extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo606O8oO888() {
            return "setTime";
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return Boolean.FALSE;
        }
    }

    public IAlarmManagerProxy() {
        super(iILLL1.f528O8.m131O8oO888(NotificationCompat.CATEGORY_ALARM));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IAlarmManager$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888(NotificationCompat.CATEGORY_ALARM));
    }

    @Override // com.carbit.carbox.CBCore.q.IL1Iii, com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        super.mo593();
        m594O8oO888(new I1I("setTimeZone", null));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888(NotificationCompat.CATEGORY_ALARM);
    }
}
