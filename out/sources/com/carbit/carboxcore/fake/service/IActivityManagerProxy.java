package com.carbit.carboxcore.fake.service;

import android.app.ActivityManager;
import android.app.IServiceConnection;
import android.app.Notification;
import android.app.Service;
import android.content.ComponentName;
import android.content.IIntentReceiver;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import com.carbit.carbox.CBCore.b0.Lil;
import com.carbit.carbox.CBCore.b0.iIi1;
import com.carbit.carbox.CBCore.e0.iILLL1;
import com.carbit.carbox.CBCore.f0.Ll1;
import com.carbit.carbox.CBCore.o.I1I;
import com.carbit.carbox.CBCore.q.ILil;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.x.iIlLiL;
import com.carbit.carbox.CBCore.y.C0449il;
import com.carbit.carbox.CBCore.y.IL;
import com.carbit.carbox.CBCore.y.lIiI;
import com.carbit.carboxcore.entity.AppConfig;
import com.carbit.carboxcore.entity.am.RunningServiceInfo;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import com.carbit.carboxcore.fake.hook.ScanClass;
import com.caverock.androidsvg.SVGParser;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ScanClass({ActivityManagerCommonProxy.class})
public class IActivityManagerProxy extends ILil {

    /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
    public static final IActivityManagerProxy f1240OO8 = new IActivityManagerProxy();

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public static HandlerThread f124100oOOo;

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public static Handler f1242;

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public Object f1243o0O0O = null;

    @ProxyMethod("bindIsolatedService")
    public static class BindIsolatedService extends BindService {
        @Override // com.carbit.carboxcore.fake.service.IActivityManagerProxy.BindService
        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public boolean mo1280O8() {
            return true;
        }
    }

    @ProxyMethod("bindService")
    public static class BindService extends lLi1LL {
        /* JADX INFO: renamed from: 〇O8 */
        public boolean mo1280O8() {
            return false;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            Object obj2;
            StringBuilder sb;
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IActivityManagerProxy", this, obj, method, objArr);
            Intent intent = (Intent) objArr[2];
            String str = (String) objArr[3];
            IServiceConnection iServiceConnection = (IServiceConnection) objArr[4];
            int length = objArr.length - 2;
            if (objArr.length >= 8 && (objArr[length] instanceof String)) {
                objArr[length] = com.carbit.carboxcore.IL1Iii.Oo();
            }
            if (intent.getComponent() == null || !IActivityManagerProxy.m1277Ooo(intent.getComponent().getClassName())) {
                if (mo1280O8()) {
                    objArr[6] = null;
                }
                int intExtra = intent.getIntExtra("_cAr_b_oX_|_UserId", -1);
                if (intExtra == -1) {
                    intExtra = com.carbit.carbox.CBCore.a.IL1Iii.Oo();
                }
                ResolveInfo resolveInfoM574o0o0 = com.carbit.carboxcore.IL1Iii.m805o0O0O().m574o0o0(intent, 0, str, intExtra);
                if (resolveInfoM574o0o0 != null || com.carbit.carbox.CBCore.e.IL1Iii.m167O8oO888(intent.getComponent())) {
                    LlLLL.m693O8oO888("IActivityManagerProxy", "bindService: " + intent + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + resolveInfoM574o0o0);
                    Intent intentM404O8oO888 = com.carbit.carboxcore.IL1Iii.Oo0().m404O8oO888(intent, iServiceConnection != null ? iServiceConnection.asBinder() : null, str, intExtra);
                    if (iServiceConnection != null) {
                        if (intent.getComponent() == null && resolveInfoM574o0o0 != null) {
                            ServiceInfo serviceInfo = resolveInfoM574o0o0.serviceInfo;
                            intent.setComponent(new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        }
                        objArr[4] = com.carbit.carbox.CBCore.o.lLi1LL.m355O8oO888(iServiceConnection, intent);
                    }
                    objArr[2] = intentM404O8oO888;
                    if (!IL.m756oo0OOO8()) {
                        return method.invoke(obj, objArr);
                    }
                    if (intentM404O8oO888 != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("connect proxy: ");
                        sb = sb2;
                        obj2 = objArr[4];
                    } else {
                        Log.e("IActivityManagerProxy", "proxyIntent is null!!!!");
                    }
                }
                return method.invoke(obj, objArr);
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append("directly bindService: ");
            sb = sb3;
            obj2 = intent;
            sb.append(obj2);
            LlLLL.m693O8oO888("IActivityManagerProxy", sb.toString());
            return method.invoke(obj, objArr);
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public boolean mo608Ooo() {
            return com.carbit.carboxcore.IL1Iii.m801O8().m818o08o() || com.carbit.carboxcore.IL1Iii.m801O8().m826O() || com.carbit.carboxcore.IL1Iii.m801O8().m827o08o();
        }
    }

    @ProxyMethod("bindServiceInstance")
    public static class BindServiceInstance extends BindService {
    }

    @ProxyMethod("broadcastIntent")
    public static class BroadcastIntent extends lLi1LL {
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public int m1281O8oO888(Object[] objArr) {
            for (int i7 = 0; i7 < objArr.length; i7++) {
                if (objArr[i7] instanceof Intent) {
                    return i7;
                }
            }
            return 1;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IActivityManagerProxy", this, obj, method, objArr);
            int iM1281O8oO888 = m1281O8oO888(objArr);
            Intent intent = (Intent) objArr[iM1281O8oO888];
            String str = (String) objArr[iM1281O8oO888 + 1];
            if (intent != null && intent.getPackage() != null) {
                String str2 = intent.getPackage();
                if (str2.equals(com.carbit.carboxcore.IL1Iii.m801O8().m816Oo())) {
                    String stringExtra = intent.getStringExtra("toPackage");
                    if (stringExtra != null && stringExtra.length() > 0) {
                        intent.setPackage(stringExtra);
                    }
                    LlLLL.m697Ooo("IActivityManagerProxy", "cmpPackageName " + str2);
                    return method.invoke(obj, objArr);
                }
            }
            Intent intentM427Ooo = com.carbit.carboxcore.IL1Iii.Oo0().m427Ooo(intent, str, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            if (intentM427Ooo == null) {
                LlLLL.m697Ooo("IActivityManagerProxy", "proxyIntent is null");
                return 0;
            }
            intentM427Ooo.setExtrasClassLoader(com.carbit.carbox.CBCore.a.IL1Iii.m48());
            com.carbit.carbox.CBCore.w.ILil.m655O8oO888(intentM427Ooo, intent, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            objArr[iM1281O8oO888] = intentM427Ooo;
            for (int i7 = 0; i7 < objArr.length; i7++) {
                if (objArr[i7] instanceof String[]) {
                    objArr[i7] = null;
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("broadcastIntentWithFeature")
    public static class BroadcastIntentWithFeature extends BroadcastIntent {
    }

    @ProxyMethod("checkPermission")
    public static class CheckPermission extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            String str = (String) objArr[0];
            if (str.equals("android.permission.ACCOUNT_MANAGER") || str.equals("android.permission.SEND_SMS") || str.endsWith(".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION")) {
                return 0;
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("checkUriPermission")
    public static class CheckUriPermission extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return 0;
        }
    }

    @ProxyMethod("getContentProvider")
    public static class GetContentProvider extends lLi1LL {
        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public final int m1282O8() {
            return IL.m75700oOOo() ? 2 : 1;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Exception {
            IBinder iBinderM406O8oO888;
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IActivityManagerProxy", this, obj, method, objArr);
            int iM1282O8 = m1282O8();
            Object obj2 = objArr[iM1282O8];
            LlLLL.m693O8oO888("IActivityManagerProxy", "Innovate getContentProvider: " + obj2);
            if (!(obj2 instanceof String)) {
                return method.invoke(obj, objArr);
            }
            if (com.carbit.carbox.CBCore.v.IL1Iii.m642O8oO888((String) obj2)) {
                LlLLL.m693O8oO888("IActivityManagerProxy", "ProxyManifest.isProxy: " + obj2);
                return method.invoke(obj, objArr);
            }
            if (IL.m75700oOOo()) {
                objArr[1] = com.carbit.carboxcore.IL1Iii.Oo();
            }
            if (obj2.equals("settings") || obj2.equals(SVGParser.XML_STYLESHEET_ATTR_MEDIA) || obj2.equals("telephony")) {
                Object objInvoke = method.invoke(obj, objArr);
                I1I.m344O8oO888(objInvoke, (String) obj2);
                return objInvoke;
            }
            LlLLL.m693O8oO888("IActivityManagerProxy", "Hook getContentProvider: " + obj2);
            ProviderInfo providerInfoM573o0o0 = com.carbit.carboxcore.IL1Iii.m805o0O0O().m573o0o0((String) obj2, 128, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            LlLLL.m693O8oO888("IActivityManagerProxy", com.carbit.carbox.CBCore.a.IL1Iii.Oo0() + " --> Hook app: " + obj2 + ",providerInfo: " + providerInfoM573o0o0);
            if (com.carbit.carbox.CBCore.a.IL1Iii.Oo0() == -1 || providerInfoM573o0o0 == null) {
                iBinderM406O8oO888 = null;
            } else {
                AppConfig appConfigM407O8oO888 = com.carbit.carboxcore.IL1Iii.Oo0().m407O8oO888(providerInfoM573o0o0.packageName, providerInfoM573o0o0.processName, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
                LlLLL.m693O8oO888("IActivityManagerProxy", appConfigM407O8oO888.f1164O8 + " bPID  <--> AppPid " + com.carbit.carbox.CBCore.a.IL1Iii.Oo0());
                iBinderM406O8oO888 = appConfigM407O8oO888.f1164O8 != com.carbit.carbox.CBCore.a.IL1Iii.Oo0() ? com.carbit.carboxcore.IL1Iii.Oo0().m406O8oO888(providerInfoM573o0o0) : null;
                objArr[iM1282O8] = com.carbit.carbox.CBCore.v.IL1Iii.m647o0o0(appConfigM407O8oO888.f1164O8);
                objArr[m1283o0o0()] = Integer.valueOf(com.carbit.carboxcore.IL1Iii.m796Oo8ooOo());
            }
            if (iBinderM406O8oO888 == null) {
                LlLLL.m697Ooo("IActivityManagerProxy", "Hook providerBinder is null: " + obj2);
                return null;
            }
            Object objInvoke2 = method.invoke(obj, objArr);
            Lil.IL1Iii.f79Ooo.m130Ooo(objInvoke2, providerInfoM573o0o0);
            IInterface iInterfaceM131O8oO888 = iILLL1.f291Ooo.m131O8oO888(iBinderM406O8oO888);
            if (iInterfaceM131O8oO888 == null) {
                LlLLL.m697Ooo("IActivityManagerProxy", "==================todo need fix ContentProviderNative.asInterface====================");
            }
            IInterface iInterfaceM634O8oO888 = new com.carbit.carbox.CBCore.u.IL1Iii().m634O8oO888(iInterfaceM131O8oO888, com.carbit.carbox.CBCore.a.IL1Iii.m46oO());
            if (iInterfaceM634O8oO888 == null) {
                LlLLL.m697Ooo("IActivityManagerProxy", "==================todo need fix ContentProviderStub.wrapper====================");
            }
            Lil.IL1Iii.f78O8.m130Ooo(objInvoke2, iInterfaceM634O8oO888);
            LlLLL.m693O8oO888("IActivityManagerProxy", "set " + providerInfoM573o0o0);
            return objInvoke2;
        }

        /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
        public final int m1283o0o0() {
            return m1282O8() + 1;
        }
    }

    @ProxyMethod("getContentProviderExternal")
    public static class GetContentProviderExternal extends GetContentProvider {
        @Override // com.carbit.carboxcore.fake.service.IActivityManagerProxy.GetContentProvider, com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Exception {
            LlLLL.m693O8oO888("IActivityManagerProxy", "Innovate getContentProviderExternal: " + objArr);
            return super.mo607Ooo(obj, method, objArr);
        }
    }

    @ProxyMethod("getCurrentUser")
    public static class GetCurrentUser extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return Ll1.f342Ooo.m115O8oO888(Integer.valueOf(com.carbit.carbox.CBCore.a.IL1Iii.Oo()), "CarBox", Ll1.f341O8.m128Ooo());
        }
    }

    @ProxyMethod("getHistoricalProcessExitReasons")
    public static class GetHistoricalProcessExitReasons extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return C0449il.m789O8oO888(new ArrayList());
        }
    }

    @ProxyMethod("getIntentSender")
    public static class GetIntentSender extends lLi1LL {
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final int m1284O8oO888(Object[] objArr) {
            for (int i7 = 0; i7 < objArr.length; i7++) {
                if (objArr[i7] instanceof Intent[]) {
                    return i7;
                }
            }
            return IL.m752OO8() ? 6 : 5;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IActivityManagerProxy", this, obj, method, objArr);
            int iIntValue = ((Integer) objArr[0]).intValue();
            Intent[] intentArr = (Intent[]) objArr[m1284O8oO888(objArr)];
            iIlLiL.m709Ooo(objArr);
            for (int i7 = 0; i7 < intentArr.length; i7++) {
                Intent intent = intentArr[i7];
                LlLLL.m693O8oO888("IActivityManagerProxy", method.getName() + " type=" + iIntValue + " ,intent[" + i7 + "]=" + intent);
                if (iIntValue == 1 || iIntValue == 2) {
                    Intent intent2 = new Intent();
                    intent2.setComponent(new ComponentName(com.carbit.carboxcore.IL1Iii.Oo(), com.carbit.carbox.CBCore.v.IL1Iii.Oo0(com.carbit.carbox.CBCore.a.IL1Iii.Oo0())));
                    com.carbit.carbox.CBCore.w.I1I.m651O8oO888(intent2, intent, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
                    intentArr[i7] = intent2;
                }
            }
            IInterface iInterface = (IInterface) method.invoke(obj, objArr);
            if (iInterface != null) {
                String[] strArrM572Ooo = com.carbit.carbox.CBCore.p.iILLL1.m550O().m572Ooo(com.carbit.carbox.CBCore.a.IL1Iii.m4100oOOo());
                if (strArrM572Ooo.length < 1) {
                    strArrM572Ooo = new String[]{com.carbit.carboxcore.IL1Iii.Oo()};
                }
                com.carbit.carboxcore.IL1Iii.Oo0().m418O8oO888(iInterface.asBinder(), strArrM572Ooo[0], com.carbit.carbox.CBCore.a.IL1Iii.m4100oOOo());
            }
            return iInterface;
        }
    }

    @ProxyMethod("getIntentSenderWithFeature")
    public static class GetIntentSenderWithFeature extends GetIntentSender {
    }

    @ProxyMethod("getIntentSenderWithFeatureAsApp")
    public static class GetIntentSenderWithFeatureAsApp extends GetIntentSender {
    }

    @ProxyMethod("getIntentSenderWithSourceToken")
    public static class GetIntentSenderWithSourceToken extends GetIntentSender {
    }

    @ProxyMethod("getPackageForIntentSender")
    public static class GetPackageForIntentSender extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return com.carbit.carboxcore.IL1Iii.Oo0().m410O8oO888(((IInterface) objArr[0]).asBinder());
        }
    }

    @ProxyMethod("getPersistedUriPermissions")
    public static class GetPersistedUriPermissions extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            if (!com.carbit.carboxcore.IL1Iii.m801O8().m818o08o()) {
                return method.invoke(obj, objArr);
            }
            iIlLiL.m709Ooo(objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getRunningAppProcesses")
    public static class GetRunningAppProcesses extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IActivityManagerProxy", this, obj, method, objArr);
            Object objInvoke = method.invoke(obj, objArr);
            if (objInvoke == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList((List) objInvoke);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) it.next();
                if (runningAppProcessInfo.uid == com.carbit.carboxcore.IL1Iii.m797o0o8()) {
                    AppConfig appConfigM428Ooo = com.carbit.carbox.CBCore.p.ILil.Oo0().m428Ooo(runningAppProcessInfo.pid);
                    if (appConfigM428Ooo == null || appConfigM428Ooo.Oo0 != com.carbit.carbox.CBCore.a.IL1Iii.Oo()) {
                        it.remove();
                    } else {
                        String str = appConfigM428Ooo.f1162O8oO888;
                        String str2 = appConfigM428Ooo.f1165Ooo;
                        if (str2 != null) {
                            runningAppProcessInfo.importanceReasonCode = 0;
                            runningAppProcessInfo.importanceReasonPid = 0;
                            runningAppProcessInfo.importanceReasonComponent = null;
                            runningAppProcessInfo.processName = str2;
                        }
                        runningAppProcessInfo.pkgList = new String[]{str};
                        runningAppProcessInfo.uid = appConfigM428Ooo.f1167oO;
                    }
                }
            }
            return arrayList;
        }
    }

    @ProxyMethod("getServices")
    public static class GetServices extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            RunningServiceInfo runningServiceInfoM408O8oO888 = com.carbit.carbox.CBCore.p.ILil.Oo0().m408O8oO888(com.carbit.carbox.CBCore.a.IL1Iii.m46oO(), com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            return runningServiceInfoM408O8oO888 == null ? new ArrayList() : runningServiceInfoM408O8oO888.f1190O8oO888;
        }
    }

    @ProxyMethod("grantUriPermission")
    public static class GrantUriPermission extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return null;
        }
    }

    @ProxyMethod("handleIncomingUser")
    public static class HandleIncomingUser extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            if (!com.carbit.carboxcore.IL1Iii.m801O8().m818o08o()) {
                return method.invoke(obj, objArr);
            }
            int length = objArr.length - 1;
            if (objArr[length] instanceof String) {
                objArr[length] = com.carbit.carboxcore.IL1Iii.Oo();
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("peekService")
    public static class PeekService extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            iIlLiL.m710o0o0(objArr);
            return com.carbit.carboxcore.IL1Iii.Oo0().m405O8oO888((Intent) objArr[0], (String) objArr[1], com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        }
    }

    @ProxyMethod("publishContentProviders")
    public static class PublishContentProviders extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IActivityManagerProxy", this, obj, method, objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("registerReceiver")
    public static class RegisterReceiver extends lLi1LL {
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public int m1285O8oO888(Object[] objArr) {
            if (objArr[objArr.length - 3] instanceof String) {
                return objArr.length - 3;
            }
            if (IL.m756oo0OOO8()) {
                return 6;
            }
            return IL.m752OO8() ? 5 : 4;
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public int mo1286Ooo(Object[] objArr) {
            for (int i7 = 0; i7 < objArr.length; i7++) {
                if (objArr[i7] instanceof IIntentReceiver) {
                    return i7;
                }
            }
            return 2;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IActivityManagerProxy", this, obj, method, objArr);
            iIlLiL.m709Ooo(objArr);
            int iMo1286Ooo = mo1286Ooo(objArr);
            LlLLL.m693O8oO888("IActivityManagerProxy", "registerReceiver [" + iMo1286Ooo + "]" + objArr[iMo1286Ooo]);
            Object obj2 = objArr[iMo1286Ooo];
            if (obj2 != null) {
                IIntentReceiver iIntentReceiver = (IIntentReceiver) obj2;
                IIntentReceiver iIntentReceiverM353O8oO888 = com.carbit.carbox.CBCore.o.IL.m353O8oO888(iIntentReceiver, 2);
                try {
                    if (iIntentReceiver instanceof com.carbit.carbox.CBCore.o.IL) {
                        LlLLL.m693O8oO888("IActivityManagerProxy", "receiver is InnerReceiverDelegate");
                    } else {
                        WeakReference<?> weakReferenceM125O8oO888 = iIi1.IL1Iii.C0030IL1Iii.f108Ooo.m125O8oO888(iIntentReceiver);
                        if (weakReferenceM125O8oO888 != null) {
                            iIi1.IL1Iii.f106Ooo.m130Ooo(weakReferenceM125O8oO888.get(), iIntentReceiverM353O8oO888);
                        }
                    }
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
                objArr[iMo1286Ooo] = iIntentReceiverM353O8oO888;
            }
            if (objArr[m1285O8oO888(objArr)] != null) {
                objArr[m1285O8oO888(objArr)] = null;
            }
            if (Build.VERSION.SDK_INT >= 34 && com.carbit.carboxcore.IL1Iii.m804oO() >= 34) {
                try {
                    int iIntValue = ((Integer) objArr[objArr.length - 1]).intValue();
                    LlLLL.m693O8oO888("IActivityManagerProxy", "registerReceiver: original flags=" + iIntValue);
                    if ((iIntValue & 4) != 0) {
                        iIntValue &= -5;
                    }
                    int i7 = iIntValue | 2;
                    LlLLL.m693O8oO888("IActivityManagerProxy", "registerReceiver: new flags=" + i7);
                    objArr[objArr.length + (-1)] = Integer.valueOf(i7);
                } catch (Exception e8) {
                    LlLLL.m696O8("IActivityManagerProxy", "registerReceiver: add Context.RECEIVER_EXPORTED", e8);
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("registerReceiverWithFeature")
    public static class RegisterReceiverWithFeature extends RegisterReceiver {
        @Override // com.carbit.carboxcore.fake.service.IActivityManagerProxy.RegisterReceiver
        /* JADX INFO: renamed from: 〇Ooo */
        public int mo1286Ooo(Object[] objArr) {
            for (int i7 = 0; i7 < objArr.length; i7++) {
                if (objArr[i7] instanceof IIntentReceiver) {
                    return i7;
                }
            }
            if (IL.m756oo0OOO8()) {
                return 4;
            }
            return IL.m752OO8() ? 3 : 2;
        }
    }

    @ProxyMethod("setPackageAskScreenCompat")
    public static class SetPackageAskScreenCompat extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            if (objArr.length > 0 && (objArr[0] instanceof String)) {
                objArr[0] = com.carbit.carboxcore.IL1Iii.Oo();
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setServiceForeground")
    public static class SetServiceForeground extends lLi1LL {
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public static /* synthetic */ void m1287O8oO888(ComponentName componentName, Notification notification, int i7, int i8) {
            Service serviceM147O8oO888 = com.carbit.carbox.CBCore.c.ILil.m144O8oO888().m147O8oO888(componentName);
            if (serviceM147O8oO888 != null) {
                IActivityManagerProxy.m1276Ooo(serviceM147O8oO888, notification, i7, componentName, i8);
                return;
            }
            LlLLL.m693O8oO888("IActivityManagerProxy", "proxyService is null by:" + componentName);
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ServiceInfo serviceInfoM575o0o0;
            if (!com.carbit.carboxcore.IL1Iii.m801O8().m815O8O08OOo()) {
                return 0;
            }
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IActivityManagerProxy", this, obj, method, objArr);
            final ComponentName componentName = (ComponentName) objArr[0];
            Object obj2 = objArr[3];
            if (obj2 == null) {
                LlLLL.m693O8oO888("IActivityManagerProxy", "setServiceForeground, stopForeground: ");
                if (componentName.getPackageName().startsWith(com.carbit.carboxcore.IL1Iii.Oo())) {
                    return method.invoke(obj, objArr);
                }
                Object obj3 = objArr[4];
                if (obj3 instanceof Integer) {
                    int iIntValue = ((Integer) obj3).intValue();
                    Service serviceM147O8oO888 = com.carbit.carbox.CBCore.c.ILil.m144O8oO888().m147O8oO888(componentName);
                    if (serviceM147O8oO888 != null) {
                        LlLLL.m693O8oO888("IActivityManagerProxy", "setServiceForeground: proxyService.stopForeground: " + iIntValue);
                        serviceM147O8oO888.stopForeground(iIntValue);
                    }
                }
                return 0;
            }
            final Notification notification = (Notification) obj2;
            LlLLL.m693O8oO888("IActivityManagerProxy", "setServiceForeground, startForeground: " + notification);
            if (componentName.getPackageName().startsWith(com.carbit.carboxcore.IL1Iii.Oo())) {
                Object objInvoke = method.invoke(obj, objArr);
                LlLLL.m693O8oO888("IActivityManagerProxy", "setServiceForeground: method.invoke who=" + obj + " ,result=" + objInvoke);
                return objInvoke;
            }
            final int iIntValue2 = ((Integer) objArr[2]).intValue();
            final int iIntValue3 = ((Integer) objArr[5]).intValue();
            LlLLL.m693O8oO888("IActivityManagerProxy", "setServiceForeground() before foregroundServiceType: " + iIntValue3);
            if (IL.m75700oOOo() && iIntValue3 == -1 && (serviceInfoM575o0o0 = com.carbit.carbox.CBCore.p.iILLL1.m550O().m575o0o0(componentName, 0, com.carbit.carbox.CBCore.a.IL1Iii.Oo())) != null) {
                iIntValue3 = serviceInfoM575o0o0.getForegroundServiceType();
            }
            LlLLL.m693O8oO888("IActivityManagerProxy", "setServiceForeground()  after foregroundServiceType: " + iIntValue3);
            Service serviceM147O8oO889 = com.carbit.carbox.CBCore.c.ILil.m144O8oO888().m147O8oO888(componentName);
            if (serviceM147O8oO889 != null) {
                IActivityManagerProxy.m1276Ooo(serviceM147O8oO889, notification, iIntValue2, componentName, iIntValue3);
            } else {
                IActivityManagerProxy.f1242.postDelayed(new Runnable() { // from class: com.carbit.carboxcore.fake.service.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        IActivityManagerProxy.SetServiceForeground.m1287O8oO888(componentName, notification, iIntValue2, iIntValue3);
                    }
                }, 1000L);
            }
            return 0;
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

    @ProxyMethod("startService")
    public static class StartService extends lLi1LL {
        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public int m1288O8() {
            return IL.m763o0O0O() ? 3 : -1;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IActivityManagerProxy", this, obj, method, objArr);
            Intent intent = (Intent) objArr[1];
            String str = (String) objArr[2];
            if (com.carbit.carboxcore.IL1Iii.m805o0O0O().m574o0o0(intent, 0, str, com.carbit.carbox.CBCore.a.IL1Iii.Oo()) == null) {
                LlLLL.m693O8oO888("IActivityManagerProxy", "resolveInfo == null");
                return method.invoke(obj, objArr);
            }
            int iM1288O8 = m1288O8();
            boolean zBooleanValue = iM1288O8 != -1 ? ((Boolean) objArr[iM1288O8]).booleanValue() : false;
            LlLLL.m693O8oO888("IActivityManagerProxy", "startService " + intent + " requireForeground " + zBooleanValue);
            return com.carbit.carboxcore.IL1Iii.Oo0().m402O8oO888(intent, str, zBooleanValue, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        }
    }

    @ProxyMethod("stopService")
    public static class StopService extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return Integer.valueOf(com.carbit.carboxcore.IL1Iii.Oo0().m423O8((Intent) objArr[1], (String) objArr[2], com.carbit.carbox.CBCore.a.IL1Iii.Oo()));
        }
    }

    @ProxyMethod("stopServiceToken")
    public static class StopServiceToken extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carboxcore.IL1Iii.Oo0().m413O8oO888((ComponentName) objArr[0], (IBinder) objArr[1], com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            return Boolean.TRUE;
        }
    }

    @ProxyMethod("unbindService")
    public static class UnbindService extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            IServiceConnection iServiceConnection = (IServiceConnection) objArr[0];
            if (iServiceConnection == null) {
                return method.invoke(obj, objArr);
            }
            com.carbit.carboxcore.IL1Iii.Oo0().m425O8(iServiceConnection.asBinder(), com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            com.carbit.carbox.CBCore.o.lLi1LL lli1llM356O8oO888 = com.carbit.carbox.CBCore.o.lLi1LL.m356O8oO888(iServiceConnection.asBinder());
            if (lli1llM356O8oO888 != null) {
                objArr[0] = lli1llM356O8oO888;
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("unregisterReceiver")
    public static class UnregisterReceiver extends lLi1LL {
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public int m1289O8oO888(Object[] objArr) {
            for (int i7 = 0; i7 < objArr.length; i7++) {
                if (objArr[i7] instanceof IIntentReceiver) {
                    return i7;
                }
            }
            return 0;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("IActivityManagerProxy", this, obj, method, objArr);
            int iM1289O8oO888 = m1289O8oO888(objArr);
            LlLLL.m693O8oO888("IActivityManagerProxy", "UnregisterReceiver [" + iM1289O8oO888 + "]" + objArr[iM1289O8oO888]);
            Object obj2 = objArr[iM1289O8oO888];
            if (obj2 != null) {
                objArr[iM1289O8oO888] = com.carbit.carbox.CBCore.o.IL.m353O8oO888((IIntentReceiver) obj2, 2);
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getUidForIntentSender")
    public static class getUidForIntentSender extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return Integer.valueOf(com.carbit.carboxcore.IL1Iii.Oo0().m426Ooo(((IInterface) objArr[0]).asBinder()));
        }
    }

    /* JADX INFO: renamed from: oo0〇OO〇O8, reason: contains not printable characters */
    public static IActivityManagerProxy m1274oo0OOO8() {
        return f1240OO8;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static boolean m1277Ooo(String str) {
        String[] strArr = {"org.chromium.content.app.SandboxedProcessService", "org.chromium.android_webview.services.MetricsBridgeService", "org.chromium.android_webview.services.VariationsSeedServer", "org.chromium.android_webview.services.ComponentsProviderService"};
        for (int i7 = 0; i7 < 4; i7++) {
            if (str.contains(strArr[i7])) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
    public int m1278OO8() {
        HandlerThread handlerThread = f124100oOOo;
        if (handlerThread == null) {
            return -1;
        }
        handlerThread.quitSafely();
        f124100oOOo = null;
        return -1;
    }

    public int Oo() {
        this.f665oO = true;
        m1278OO8();
        return -1;
    }

    /* JADX INFO: renamed from: O〇80Oo0O, reason: contains not printable characters */
    public int m1279O80Oo0O() {
        this.f665oO = false;
        if (f1242 != null) {
            return -1;
        }
        HandlerThread handlerThread = new HandlerThread("IActivityManagerProxyThread");
        handlerThread.start();
        f1242 = new Handler(handlerThread.getLooper());
        f124100oOOo = handlerThread;
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0029  */
    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        Object objM131O8oO888;
        com.carbit.carbox.CBCore.a0.ILil.lLi1LL<Object> lli1ll;
        if (!IL.m763o0O0O()) {
            if (IL.m758O()) {
                objM131O8oO888 = com.carbit.carbox.CBCore.b0.I1I.f49O8.m131O8oO888(new Object[0]);
            } else if (IL.m761o0o0()) {
                lli1ll = com.carbit.carbox.CBCore.b0.I1I.f50Ooo;
            } else {
                objM131O8oO888 = null;
            }
            if (objM131O8oO888 == null) {
                LlLLL.m697Ooo("IActivityManagerProxy", "===============todo need fix iActivityManager==================");
            }
            Object objM121O8oO888 = com.carbit.carbox.CBCore.t0.IL1Iii.f724O8.m121O8oO888(objM131O8oO888, new Object[0]);
            this.f1243o0O0O = objM121O8oO888;
            return objM121O8oO888;
        }
        lli1ll = com.carbit.carbox.CBCore.b0.IL.f70Ooo;
        objM131O8oO888 = lli1ll.m128Ooo();
        if (objM131O8oO888 == null) {
            LlLLL.m697Ooo("IActivityManagerProxy", "===============todo need fix iActivityManager==================");
        }
        Object objM121O8oO889 = com.carbit.carbox.CBCore.t0.IL1Iii.f724O8.m121O8oO888(objM131O8oO888, new Object[0]);
        this.f1243o0O0O = objM121O8oO889;
        return objM121O8oO889;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        super.mo593();
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getAppStartMode"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("setAppLockedVerifying"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("reportJunkFromApp"));
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static void m1276Ooo(Service service, Notification notification, int i7, ComponentName componentName, int i8) {
        com.carbit.carboxcore.core.system.notification.IL1Iii.m944O8oO888(notification, "startForegroundByProxyService Start");
        int iM940O8oO888 = com.carbit.carboxcore.core.system.notification.IL1Iii.m940O8oO888(com.carbit.carbox.CBCore.a.IL1Iii.Oo(), i7, componentName.getPackageName());
        com.carbit.carboxcore.core.system.notification.IL1Iii.m943O8oO888(notification, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        LlLLL.m693O8oO888("IActivityManagerProxy", "startForegroundByProxyService: " + notification);
        com.carbit.carboxcore.core.system.notification.IL1Iii.m944O8oO888(notification, "startForegroundByProxyService End");
        if (Build.VERSION.SDK_INT >= 29) {
            service.startForeground(iM940O8oO888, notification, i8);
        } else {
            service.startForeground(iM940O8oO888, notification);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        Object objM131O8oO888;
        com.carbit.carbox.CBCore.a0.ILil.lLi1LL<Object> lli1ll;
        if (!IL.m763o0O0O()) {
            if (IL.m761o0o0()) {
                lli1ll = com.carbit.carbox.CBCore.b0.I1I.f50Ooo;
            } else {
                objM131O8oO888 = com.carbit.carbox.CBCore.b0.I1I.f49O8.m131O8oO888(new Object[0]);
            }
            if (objM131O8oO888 == null) {
                LlLLL.m697Ooo("IActivityManagerProxy", "=============== todo need fix iActivityManager==================");
            }
            com.carbit.carbox.CBCore.t0.IL1Iii.f725Ooo.m130Ooo(objM131O8oO888, obj2);
        }
        lli1ll = com.carbit.carbox.CBCore.b0.IL.f70Ooo;
        objM131O8oO888 = lli1ll.m128Ooo();
        if (objM131O8oO888 == null) {
            LlLLL.m697Ooo("IActivityManagerProxy", "=============== todo need fix iActivityManager==================");
        }
        com.carbit.carbox.CBCore.t0.IL1Iii.f725Ooo.m130Ooo(objM131O8oO888, obj2);
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return m599O() != mo603o0O0O();
    }
}
