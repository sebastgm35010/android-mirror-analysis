package com.carbit.carboxcore.fake.service;

import android.app.ActivityManager;
import android.os.IBinder;
import com.carbit.carbox.CBCore.q.ILil;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.x.lL;
import com.carbit.carbox.CBCore.y.lIiI;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class IActivityClientProxy extends ILil {

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public final Object f1239o0O0O;

    @ProxyMethod("activityDestroyed")
    public static class ActivityDestroyed extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IActivityClientProxy", this, obj, method, objArr);
            com.carbit.carbox.CBCore.p.ILil.Oo0().m424O8((IBinder) objArr[0]);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("activityIdle")
    public static class ActivityIdle extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IActivityClientProxy", this, obj, method, objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("activityPaused")
    public static class ActivityPaused extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IActivityClientProxy", this, obj, method, objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("activityResumed")
    public static class ActivityResumed extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IActivityClientProxy", this, obj, method, objArr);
            com.carbit.carbox.CBCore.p.ILil.Oo0().m432o0o0((IBinder) objArr[0]);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("activityStopped")
    public static class ActivityStopped extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IActivityClientProxy", this, obj, method, objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("finishActivity")
    public static class FinishActivity extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            LlLLL.m699o0o0("IActivityClientProxy", "finishActivity");
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IActivityClientProxy", this, obj, method, objArr);
            com.carbit.carbox.CBCore.p.ILil.Oo0().m433oO((IBinder) objArr[0]);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setRequestedOrientation")
    public static class SetRequestedOrientation extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IActivityClientProxy", this, obj, method, objArr);
            lL.m739O8oO888(((Integer) objArr[1]).intValue());
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setTaskDescription")
    public static class SetTaskDescription extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IActivityClientProxy", this, obj, method, objArr);
            objArr[1] = lIiI.m781O8oO888((ActivityManager.TaskDescription) objArr[1]);
            return method.invoke(obj, objArr);
        }
    }

    public IActivityClientProxy(Object obj) {
        this.f1239o0O0O = obj;
        LlLLL.m693O8oO888("IActivityClientProxy", "constructor: " + obj + " ,this=" + this);
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        Object obj = this.f1239o0O0O;
        if (obj != null) {
            return obj;
        }
        Object objM121O8oO888 = com.carbit.carbox.CBCore.t0.IL1Iii.f724O8.m121O8oO888(com.carbit.carbox.CBCore.b0.ILil.f62Ooo.m125O8oO888(com.carbit.carbox.CBCore.b0.ILil.f61O8.m131O8oO888(new Object[0])), new Object[0]);
        LlLLL.m693O8oO888("IActivityClientProxy", "getWho: " + com.carbit.carbox.CBCore.a0.ILil.m79O8oO888(objM121O8oO888));
        return objM121O8oO888;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        Object objM125O8oO888 = com.carbit.carbox.CBCore.b0.ILil.f62Ooo.m125O8oO888(com.carbit.carbox.CBCore.b0.ILil.f61O8.m131O8oO888(new Object[0]));
        LlLLL.m693O8oO888("IActivityClientProxy", "inject: start: object=" + com.carbit.carbox.CBCore.a0.ILil.m79O8oO888(com.carbit.carbox.CBCore.t0.IL1Iii.f724O8.m121O8oO888(objM125O8oO888, new Object[0])) + " ,mKnownInstance=" + com.carbit.carbox.CBCore.a0.ILil.m79O8oO888(com.carbit.carbox.CBCore.b0.ILil.IL1Iii.f65Ooo.m125O8oO888(objM125O8oO888)) + " ,proxyInvocation=" + com.carbit.carbox.CBCore.a0.ILil.m79O8oO888(obj2));
        com.carbit.carbox.CBCore.t0.IL1Iii.f725Ooo.m130Ooo(objM125O8oO888, obj2);
        Object objM131O8oO888 = com.carbit.carbox.CBCore.b0.ILil.f63o0o0.m131O8oO888(new Object[0]);
        StringBuilder sb = new StringBuilder();
        sb.append("inject: end : activityClientController=");
        sb.append(com.carbit.carbox.CBCore.a0.ILil.m79O8oO888(objM131O8oO888));
        LlLLL.m693O8oO888("IActivityClientProxy", sb.toString());
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo598O8oO888(boolean z6) {
        super.mo598O8oO888(z6);
    }
}
