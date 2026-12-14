package com.carbit.carboxcore.fake.service;

import android.app.ActivityManager;
import com.carbit.carbox.CBCore.a0.ILil;
import com.carbit.carbox.CBCore.o0.iILLL1;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.y.lIiI;
import com.carbit.carboxcore.entity.am.RunningTaskInfo;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import com.carbit.carboxcore.fake.hook.ScanClass;
import java.lang.reflect.Method;
import java.util.List;
import reflect.android.app.IActivityTaskManager$Stub;

/* JADX INFO: loaded from: classes.dex */
@ScanClass({ActivityManagerCommonProxy.class})
public class IActivityTaskManagerProxy extends com.carbit.carbox.CBCore.q.IL1Iii {

    @ProxyMethod("getTasks")
    public static class GetTasks extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ILil.m82O8oO888("IActivityTaskManagerProxy", obj, this, method, objArr);
            Object objInvoke = method.invoke(obj, objArr);
            if (objInvoke != null) {
                for (ActivityManager.RunningTaskInfo runningTaskInfo : (List) objInvoke) {
                    RunningTaskInfo runningTaskInfoM409O8oO888 = com.carbit.carbox.CBCore.p.ILil.Oo0().m409O8oO888(runningTaskInfo.id, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
                    if (runningTaskInfoM409O8oO888 != null) {
                        runningTaskInfo.topActivity = runningTaskInfoM409O8oO888.f1194o0o0;
                        runningTaskInfo.baseActivity = runningTaskInfoM409O8oO888.f1192O8;
                    }
                }
            }
            return objInvoke;
        }
    }

    @ProxyMethod("setTaskDescription")
    public static class SetTaskDescription extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            objArr[1] = lIiI.m781O8oO888((ActivityManager.TaskDescription) objArr[1]);
            return method.invoke(obj, objArr);
        }
    }

    public IActivityTaskManagerProxy() {
        super(iILLL1.f528O8.m131O8oO888("activity_task"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IActivityTaskManager$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("activity_task"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL1Iii, com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        m594O8oO888(new SetTaskDescription());
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888("activity_task");
        com.carbit.carbox.CBCore.t0.IL1Iii.f725Ooo.m130Ooo(com.carbit.carbox.CBCore.b0.lLi1LL.f171Ooo.m128Ooo(), IActivityTaskManager$Stub.asInterface.m131O8oO888(this));
    }
}
