package com.carbit.carboxcore.fake.service;

import android.app.Notification;
import android.content.pm.ResolveInfo;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import androidx.core.app.i;
import androidx.core.app.l;
import com.carbit.carbox.CBCore.a0.ILil;
import com.carbit.carbox.CBCore.b0.C1;
import com.carbit.carbox.CBCore.b0.lL;
import com.carbit.carbox.CBCore.f0.C0437il;
import com.carbit.carbox.CBCore.p.L11I;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.x.iIlLiL;
import com.carbit.carbox.CBCore.y.C0449il;
import com.carbit.carbox.CBCore.y.IL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import com.mapbox.api.directions.v5.models.StepManeuver;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class INotificationManagerProxy extends com.carbit.carbox.CBCore.q.IL1Iii {

    @ProxyMethod("areNotificationsEnabled")
    public static class AreNotificationsEnabled extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            Object objInvoke = method.invoke(obj, objArr);
            LlLLL.m693O8oO888("INotificationManagerProxy", "AreNotificationsEnabled: " + objInvoke);
            return objInvoke;
        }
    }

    @ProxyMethod("cancelNotificationWithTag")
    public static class CancelNotificationWithTag extends lLi1LL {
        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public int m1325O8() {
            return m1326o0o0() + 1;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            String str = (String) objArr[m1326o0o0()];
            com.carbit.carbox.CBCore.p.lLi1LL.Oo0().m577O8oO888(((Integer) objArr[m1325O8()]).intValue(), str);
            return 0;
        }

        /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
        public int m1326o0o0() {
            return IL.m752OO8() ? 2 : 1;
        }
    }

    @ProxyMethod("cancelToast")
    public static class CancelToast extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ILil.m82O8oO888("INotificationManagerProxy", this, obj, method, objArr);
            L11I.m457oo0OOO8().m488O8oO888(false, "", 0);
            return null;
        }
    }

    @RequiresApi(api = 26)
    @ProxyMethod("createNotificationChannelGroups")
    public static class CreateNotificationChannelGroups extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            iIlLiL.m709Ooo(objArr);
            Iterator<ResolveInfo> it = C0437il.Oo0.m121O8oO888(objArr[1], new Object[0]).iterator();
            while (it.hasNext()) {
                com.carbit.carbox.CBCore.p.lLi1LL.Oo0().m580O8oO888(l.a(it.next()));
            }
            return 0;
        }
    }

    @RequiresApi(api = 26)
    @ProxyMethod("createNotificationChannels")
    public static class CreateNotificationChannels extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            List<ResolveInfo> listM121O8oO888 = C0437il.Oo0.m121O8oO888(objArr[1], new Object[0]);
            if (listM121O8oO888 == null) {
                return 0;
            }
            Iterator<ResolveInfo> it = listM121O8oO888.iterator();
            while (it.hasNext()) {
                com.carbit.carbox.CBCore.p.lLi1LL.Oo0().m579O8oO888(i.a(it.next()));
            }
            return 0;
        }
    }

    @ProxyMethod("deleteNotificationChannel")
    public static class DeleteNotificationChannel extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            iIlLiL.m709Ooo(objArr);
            com.carbit.carbox.CBCore.p.lLi1LL.Oo0().m581O8oO888((String) objArr[1]);
            return 0;
        }
    }

    @ProxyMethod("deleteNotificationChannelGroup")
    public static class DeleteNotificationChannelGroup extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            iIlLiL.m709Ooo(objArr);
            com.carbit.carbox.CBCore.p.lLi1LL.Oo0().m583Ooo((String) objArr[1]);
            return 0;
        }
    }

    @ProxyMethod("enqueueNotificationWithTag")
    public static class EnqueueNotificationWithTag extends lLi1LL {
        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public int m1327O8() {
            return m1328o0o0() + 1;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            String str = (String) objArr[m1328o0o0()];
            com.carbit.carbox.CBCore.p.lLi1LL.Oo0().m578O8oO888(((Integer) objArr[m1327O8()]).intValue(), str, (Notification) iIlLiL.m703O8oO888(objArr, Notification.class));
            return 0;
        }

        /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
        public int m1328o0o0() {
            return 2;
        }
    }

    @ProxyMethod("enqueueTextToast")
    public static class EnqueueTextToast extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            LlLLL.m699o0o0("INotificationManagerProxy", "FAN:VS:[enqueueTextToast:setStationWinHome][_token=0][000]");
            for (Object obj2 : objArr) {
                if (obj2 != null && (obj2 instanceof IBinder)) {
                    L11I.m457oo0OOO8().m531oO((IBinder) obj2);
                    break;
                }
            }
            L11I.m457oo0OOO8().m488O8oO888(true, ((CharSequence) objArr[2]).toString(), ((Integer) objArr[3]).intValue());
            return Boolean.TRUE;
        }
    }

    @ProxyMethod("enqueueTextToastForDex")
    public static class EnqueueTextToastForDex extends EnqueueTextToast {
    }

    @ProxyMethod("enqueueTextToastWithType")
    public static class EnqueueTextToastWithType extends EnqueueTextToast {
    }

    @ProxyMethod("enqueueToast")
    public static class EnqueueToast extends lLi1LL {
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final TextView m1329O8oO888(View view) {
            if (view instanceof TextView) {
                return (TextView) view;
            }
            TextView textViewM1329O8oO888 = null;
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i7 = 0; i7 < viewGroup.getChildCount() && (textViewM1329O8oO888 = m1329O8oO888(viewGroup.getChildAt(i7))) == null; i7++) {
                }
            }
            return textViewM1329O8oO888;
        }

        /* JADX WARN: Code duplicated, block: B:33:0x0099 A[PHI: r3
  0x0099: PHI (r3v11 java.lang.Object) = (r3v10 java.lang.Object), (r3v17 java.lang.Object) binds: [B:32:0x0097, B:27:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            Object obj2;
            Object obj3;
            Object obj4;
            View view;
            TextView textViewM1329O8oO888;
            LlLLL.m699o0o0("INotificationManagerProxy", "FAN:VS:[enqueueToast:setStationWinHome][_token=0][000], Thread.getDefaultUncaughtExceptionHandler()=" + Thread.getDefaultUncaughtExceptionHandler());
            for (Object obj5 : objArr) {
                if (obj5 != null && (obj5 instanceof IBinder)) {
                    L11I.m457oo0OOO8().m531oO((IBinder) obj5);
                    break;
                }
            }
            if (IL.m752OO8()) {
                obj2 = objArr[2];
                obj3 = objArr[3];
            } else {
                obj2 = objArr[1];
                obj3 = objArr[2];
            }
            int iIntValue = ((Integer) obj3).intValue();
            if (obj2 != null && TextUtils.equals(obj2.getClass().getName(), C1.f180O8oO888.m104O8oO888().getName())) {
                Object objM125O8oO888 = C1.f182Ooo.m125O8oO888(obj2);
                if (objM125O8oO888 == null) {
                    Object objM125O8oO889 = C1.f181O8.m125O8oO888(obj2);
                    if (objM125O8oO889 instanceof WeakReference) {
                        obj4 = ((WeakReference) objM125O8oO889).get();
                        if (obj4 instanceof View) {
                            view = (View) obj4;
                        }
                    }
                    view = null;
                } else if (objM125O8oO888 instanceof View) {
                    view = (View) objM125O8oO888;
                } else {
                    if (objM125O8oO888 instanceof WeakReference) {
                        obj4 = ((WeakReference) objM125O8oO888).get();
                        if (obj4 instanceof View) {
                            view = (View) obj4;
                        }
                    }
                    view = null;
                }
                if (view != null && (textViewM1329O8oO888 = m1329O8oO888(view)) != null) {
                    L11I.m457oo0OOO8().m488O8oO888(true, textViewM1329O8oO888.getText().toString(), iIntValue);
                }
            }
            return Boolean.TRUE;
        }
    }

    @ProxyMethod("enqueueToastForDex")
    public static class EnqueueToastForDex extends EnqueueToast {
    }

    @ProxyMethod("enqueueToastWithType")
    public static class EnqueueToastWithType extends EnqueueToast {
    }

    @ProxyMethod("getNotificationChannel")
    public static class GetNotificationChannel extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return com.carbit.carbox.CBCore.p.lLi1LL.Oo0().m582O8((String) objArr[objArr.length - 1]);
        }
    }

    @ProxyMethod("getNotificationChannelGroups")
    public static class GetNotificationChannelGroups extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return C0449il.m789O8oO888(com.carbit.carbox.CBCore.p.lLi1LL.Oo0().m584o0o0(com.carbit.carbox.CBCore.a.IL1Iii.m46oO()));
        }
    }

    @ProxyMethod("getNotificationChannels")
    public static class GetNotificationChannels extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return C0449il.m789O8oO888(com.carbit.carbox.CBCore.p.lLi1LL.Oo0().m585oO(com.carbit.carbox.CBCore.a.IL1Iii.m46oO()));
        }
    }

    @ProxyMethod("removeEdgeNotification")
    public static class RemoveEdgeNotification extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            if (!IL.m753O80Oo0O()) {
                return null;
            }
            iIlLiL.m709Ooo(objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getNotificationChannelGroup")
    public static class getNotificationChannelGroup extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return com.carbit.carbox.CBCore.p.lLi1LL.Oo0().m576O8oO888((String) objArr[0], com.carbit.carbox.CBCore.a.IL1Iii.m46oO());
        }
    }

    public INotificationManagerProxy() {
        super(lL.f176O8.m131O8oO888(new Object[0]).asBinder());
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        iIlLiL.m705O8oO888(objArr);
        if (!com.carbit.carboxcore.IL1Iii.m801O8().m815O8O08OOo()) {
            return method.invoke(this.f663Ooo, objArr);
        }
        ILil.m83O8oO888("INotificationManagerProxy", method, objArr);
        return super.invoke(obj, method, objArr);
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return lL.f176O8.m131O8oO888(new Object[0]);
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        lL.f177Ooo.m127O8(m599O());
        m592O8oO888(StepManeuver.NOTIFICATION);
    }
}
