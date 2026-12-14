package com.carbit.carboxcore.fake.service;

import android.content.Intent;
import androidx.annotation.RequiresApi;
import com.carbit.carbox.CBCore.o0.iILLL1;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.x.iIlLiL;
import com.carbit.carbox.CBCore.y.C0449il;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;
import java.util.ArrayList;
import reflect.android.content.pm.IShortcutService$Stub;

/* JADX INFO: loaded from: classes.dex */
public class IShortcutManagerProxy extends com.carbit.carbox.CBCore.q.IL1Iii {

    @ProxyMethod("createShortcutResultIntent")
    public static class CreateShortcutResultIntent extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return new Intent();
        }
    }

    @ProxyMethod("getMaxShortcutCountPerActivity")
    public static class GetMaxShortcutCountPerActivity extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return 0;
        }
    }

    public static class I1I extends lLi1LL {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public int f1283O8oO888;

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public String f1284O8;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public Object f1285Ooo;

        public I1I(String str, int i7, Object obj) {
            this.f1283O8oO888 = i7;
            this.f1285Ooo = obj;
            this.f1284O8 = str;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo606O8oO888() {
            return this.f1284O8;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        @RequiresApi(api = 25)
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return m1336O8oO888(method, this.f1285Ooo);
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final Object m1336O8oO888(Method method, Object obj) {
            if (!method.toString().contains("AndroidFuture") || !"setDynamicShortcuts".equals(method.getName())) {
                return obj;
            }
            Object objM115O8oO888 = com.carbit.carbox.CBCore.z0.IL1Iii.f914O8.m115O8oO888(new Object[0]);
            com.carbit.carbox.CBCore.z0.IL1Iii.f915Ooo.m121O8oO888(objM115O8oO888, obj);
            return objM115O8oO888;
        }
    }

    public class IL1Iii extends com.carbit.carbox.CBCore.t.IL1Iii {
        public IL1Iii(String str) {
            super(str);
        }

        @Override // com.carbit.carbox.CBCore.t.IL1Iii, com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) {
            return C0449il.m789O8oO888(new ArrayList());
        }
    }

    public class ILil extends com.carbit.carbox.CBCore.t.IL1Iii {
        public ILil(String str) {
            super(str);
        }

        @Override // com.carbit.carbox.CBCore.t.IL1Iii, com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) {
            return Boolean.FALSE;
        }
    }

    @ProxyMethod("requestPinShortcut")
    public static class RequestPinShortcut extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            if (objArr[objArr.length - 1].getClass() != com.carbit.carbox.CBCore.z0.IL1Iii.f913O8oO888.m104O8oO888()) {
                return Boolean.TRUE;
            }
            com.carbit.carbox.CBCore.z0.IL1Iii.f915Ooo.m121O8oO888(objArr[objArr.length - 1], "true");
            LlLLL.m693O8oO888(com.carbit.carbox.CBCore.q.ILil.f660O, "requestPinShortcut hook success " + objArr[objArr.length - 1]);
            return null;
        }
    }

    public IShortcutManagerProxy() {
        super(iILLL1.f528O8.m131O8oO888("shortcut"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        iIlLiL.m705O8oO888(objArr);
        return super.invoke(obj, method, objArr);
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IShortcutService$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("shortcut"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL1Iii, com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        super.mo593();
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getShortcuts"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("disableShortcuts"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("enableShortcuts"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getRemainingCallCount"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getRateLimitResetTime"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getIconMaxDimensions"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getMaxShortcutCountPerActivity"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("reportShortcutUsed"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("onApplicationActive"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("hasShortcutHostPermission"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("removeAllDynamicShortcuts"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("removeDynamicShortcuts"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("removeLongLivedShortcuts"));
        m594O8oO888(new I1I("pushDynamicShortcut", 1, null));
        Boolean bool = Boolean.FALSE;
        m594O8oO888(new I1I("addDynamicShortcuts", 1, bool));
        m594O8oO888(new I1I("setDynamicShortcuts", 1, bool));
        m594O8oO888(new IL1Iii("getManifestShortcuts"));
        m594O8oO888(new ILil("isRequestPinItemSupported"));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888("shortcut");
    }
}
