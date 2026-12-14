package com.carbit.carboxcore.fake.service;

import com.carbit.carbox.CBCore.a0.ILil;
import com.carbit.carbox.CBCore.o0.iILLL1;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
import reflect.android.app.job.IJobScheduler$Stub;

/* JADX INFO: loaded from: classes.dex */
public class IJobServiceProxy extends com.carbit.carbox.CBCore.q.IL1Iii {

    @ProxyMethod("cancel")
    public static class Cancel extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ILil.m82O8oO888("JobServiceStub", this, obj, method, objArr);
            return null;
        }
    }

    @ProxyMethod("cancelAll")
    public static class CancelAll extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ILil.m82O8oO888("JobServiceStub", this, obj, method, objArr);
            return null;
        }
    }

    @ProxyMethod("enqueue")
    public static class Enqueue extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ILil.m82O8oO888("JobServiceStub", this, obj, method, objArr);
            return 1;
        }
    }

    @ProxyMethod("schedule")
    public static class Schedule extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ILil.m82O8oO888("JobServiceStub", this, obj, method, objArr);
            return 1;
        }
    }

    public IJobServiceProxy() {
        super(iILLL1.f528O8.m131O8oO888("jobscheduler"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IJobScheduler$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("jobscheduler"));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888("jobscheduler");
    }
}
