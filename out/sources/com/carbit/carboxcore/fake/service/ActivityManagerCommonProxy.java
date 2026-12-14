package com.carbit.carboxcore.fake.service;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.carbit.carbox.CBCore.a0.ILil;
import com.carbit.carbox.CBCore.p.L11I;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.x.iIlLiL;
import com.carbit.carbox.CBCore.y.IL;
import com.carbit.carboxcore.R;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class ActivityManagerCommonProxy {

    @ProxyMethod("activityDestroyed")
    public static class ActivityDestroyed extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ILil.m82O8oO888("ActivityManagerCommonProxy", this, obj, method, objArr);
            com.carbit.carboxcore.IL1Iii.Oo0().m424O8((IBinder) objArr[0]);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("activityResumed")
    public static class ActivityResumed extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ILil.m82O8oO888("ActivityManagerCommonProxy", this, obj, method, objArr);
            com.carbit.carboxcore.IL1Iii.Oo0().m432o0o0((IBinder) objArr[0]);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("finishActivity")
    public static class FinishActivity extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            LlLLL.m699o0o0("ActivityManagerCommonProxy", "finishActivity");
            ILil.m82O8oO888("ActivityManagerCommonProxy", this, obj, method, objArr);
            com.carbit.carboxcore.IL1Iii.Oo0().m433oO((IBinder) objArr[0]);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getAppTasks")
    public static class GetAppTasks extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            iIlLiL.m709Ooo(objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getCallingActivity")
    public static class GetCallingActivity extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return com.carbit.carboxcore.IL1Iii.Oo0().m403O8oO888((IBinder) objArr[0], com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        }
    }

    @ProxyMethod("getCallingPackage")
    public static class GetCallingPackage extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return com.carbit.carboxcore.IL1Iii.Oo0().m430Ooo((IBinder) objArr[0], com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        }
    }

    @ProxyMethod("startActivities")
    public static class StartActivities extends lLi1LL {
        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public int m1261O8() {
            return IL.m752OO8() ? 3 : 2;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ILil.m82O8oO888("ActivityManagerCommonProxy", this, obj, method, objArr);
            int iM1261O8 = m1261O8();
            Intent[] intentArr = (Intent[]) objArr[iM1261O8];
            String[] strArr = (String[]) objArr[iM1261O8 + 1];
            IBinder iBinder = (IBinder) objArr[iM1261O8 + 2];
            Bundle bundle = (Bundle) objArr[iM1261O8 + 3];
            if (!com.carbit.carbox.CBCore.x.IL.m681O8oO888(intentArr)) {
                return method.invoke(obj, objArr);
            }
            for (Intent intent : intentArr) {
                intent.setExtrasClassLoader(obj.getClass().getClassLoader());
            }
            return Integer.valueOf(com.carbit.carboxcore.IL1Iii.Oo0().m401O8oO888(com.carbit.carbox.CBCore.a.IL1Iii.Oo(), intentArr, strArr, iBinder, bundle));
        }
    }

    @ProxyMethod("startActivity")
    public static class StartActivity extends lLi1LL {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public static final /* synthetic */ boolean f1231O8oO888 = true;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        private int m1262Ooo(Object[] objArr) {
            for (int i7 = 0; i7 < objArr.length; i7++) {
                if (objArr[i7] instanceof Intent) {
                    return i7;
                }
            }
            return -1;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo604O8oO888(Object obj) throws RemoteException {
            LlLLL.m693O8oO888("ActivityManagerCommonProxy", "startActivity: afterHook result=" + obj);
            return super.mo604O8oO888(obj);
        }

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public final Bundle m1265O8(Object[] objArr) {
            Object obj = objArr[IL.m752OO8() ? '\t' : '\b'];
            if (obj instanceof Bundle) {
                return (Bundle) obj;
            }
            for (Object obj2 : objArr) {
                if (obj2 instanceof Bundle) {
                    return (Bundle) obj2;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
        public final int m1266o0o0(Object[] objArr) {
            Object obj = objArr[IL.m752OO8() ? (char) 7 : (char) 6];
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            for (Object obj2 : objArr) {
                if (obj2 instanceof Integer) {
                    return ((Integer) obj2).intValue();
                }
            }
            return 0;
        }

        /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
        public final String m1267oO(Object[] objArr) {
            Object obj = objArr[IL.m752OO8() ? (char) 4 : (char) 3];
            if (obj == null) {
                return null;
            }
            if (obj instanceof String) {
                return (String) obj;
            }
            for (Object obj2 : objArr) {
                if (obj2 instanceof String) {
                    return (String) obj2;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final int m1263O8oO888(Object[] objArr) {
            Object obj = objArr[IL.m752OO8() ? '\b' : (char) 7];
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            for (Object obj2 : objArr) {
                if (obj2 instanceof Integer) {
                    return ((Integer) obj2).intValue();
                }
            }
            return 0;
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            LlLLL.m699o0o0("ActivityManagerCommonProxy", "startActivity");
            ILil.m82O8oO888("ActivityManagerCommonProxy", this, obj, method, objArr);
            iIlLiL.m709Ooo(objArr);
            int iM1262Ooo = m1262Ooo(objArr);
            if (iM1262Ooo == -1) {
                LlLLL.m697Ooo("ActivityManagerCommonProxy", "startActivity: intentIndex -1");
                return method.invoke(obj, objArr);
            }
            Intent intent = (Intent) objArr[iM1262Ooo];
            if (!f1231O8oO888 && intent == null) {
                throw new AssertionError();
            }
            if (intent.getComponent() != null) {
                String strFlattenToShortString = intent.getComponent().flattenToShortString();
                if (TextUtils.equals(strFlattenToShortString, "com.ss.android.ugc.aweme/.account.business.login.DYLoginActivity")) {
                    LlLLL.Oo0("ActivityManagerCommonProxy", "startActivity: disable start: " + strFlattenToShortString);
                    L11I.m457oo0OOO8().m488O8oO888(true, com.carbit.carboxcore.IL1Iii.m79800oOOo().getString(R.string.feature_unavailable), 0);
                    return com.carbit.carbox.CBCore.b0.IL.f69O8.m128Ooo();
                }
                if (TextUtils.equals(strFlattenToShortString, "ru.yandex.yandexmaps/com.yandex.passport.internal.ui.router.GlobalRouterActivity")) {
                    LlLLL.Oo0("ActivityManagerCommonProxy", "startActivity: disable start: " + strFlattenToShortString);
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        LlLLL.m692O8oO888("ActivityManagerCommonProxy", intent);
                        Object obj2 = extras.get("CORRECTION_EXTRA");
                        Object obj3 = extras.get("ROAD_SIGN_EXTRA");
                        LlLLL.m693O8oO888("ActivityManagerCommonProxy", "startActivity: CORRECTION_EXTRA: " + obj2 + ", ROAD_SIGN_EXTRA: " + obj3);
                        if ("Login".equals(obj2) || "LOGIN".equals(obj3)) {
                            L11I.m457oo0OOO8().m488O8oO888(true, com.carbit.carboxcore.IL1Iii.m79800oOOo().getString(R.string.feature_unavailable), 0);
                            Intent intent2 = new Intent();
                            intent2.setComponent(new ComponentName(com.carbit.carboxcore.IL1Iii.Oo(), "com.carbit.carboxcore.proxy.InvalidActivity"));
                            objArr[iM1262Ooo] = intent2;
                            LlLLL.m693O8oO888("ActivityManagerCommonProxy", "startActivity: change intent=" + objArr[iM1262Ooo]);
                            return method.invoke(obj, objArr);
                        }
                    }
                }
            }
            String dataString = intent.getDataString();
            if (intent.getParcelableExtra("_cAr_b_oX_|_target_") != null) {
                return method.invoke(obj, objArr);
            }
            if (intent.hasExtra("android.provider.extra.APP_PACKAGE")) {
                intent.putExtra("android.provider.extra.APP_PACKAGE", com.carbit.carboxcore.IL1Iii.Oo());
            }
            if (com.carbit.carbox.CBCore.x.IL.m679O8oO888(intent)) {
                if (com.carbit.carboxcore.IL1Iii.m801O8().m824Ooo(com.carbit.carbox.CBCore.r.IL1Iii.m609O8oO888(com.carbit.carbox.CBCore.a.IL1Iii.m47o0O0O(), intent.getData()), com.carbit.carbox.CBCore.a.IL1Iii.Oo())) {
                    return 0;
                }
                intent.setData(com.carbit.carbox.CBCore.r.IL1Iii.m610Ooo(com.carbit.carbox.CBCore.a.IL1Iii.m47o0O0O(), intent.getData()));
                return method.invoke(obj, objArr);
            }
            if (dataString != null) {
                if (dataString.equals("package:" + com.carbit.carbox.CBCore.a.IL1Iii.m46oO())) {
                    intent.setData(Uri.parse("package:" + com.carbit.carboxcore.IL1Iii.Oo()));
                }
            }
            ResolveInfo resolveInfoM565O8 = com.carbit.carboxcore.IL1Iii.m805o0O0O().m565O8(intent, 128, m1267oO(objArr), com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            LlLLL.m697Ooo("ActivityManagerCommonProxy", "resolveInfo: " + resolveInfoM565O8);
            if (resolveInfoM565O8 == null) {
                String str = intent.getPackage();
                if (intent.getPackage() == null && intent.getComponent() == null) {
                    intent.setPackage(com.carbit.carbox.CBCore.a.IL1Iii.m46oO());
                } else {
                    str = intent.getPackage();
                }
                ResolveInfo resolveInfoM565O9 = com.carbit.carboxcore.IL1Iii.m805o0O0O().m565O8(intent, 128, m1267oO(objArr), com.carbit.carbox.CBCore.a.IL1Iii.Oo());
                LlLLL.m693O8oO888("ActivityManagerCommonProxy", "origPackage=" + str + ", resolveInfo: " + resolveInfoM565O9);
                if (resolveInfoM565O9 == null) {
                    intent.setPackage(str);
                    return method.invoke(obj, objArr);
                }
                resolveInfoM565O8 = resolveInfoM565O9;
            }
            intent.setExtrasClassLoader(obj.getClass().getClassLoader());
            ActivityInfo activityInfo = resolveInfoM565O8.activityInfo;
            intent.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
            int iOo = com.carbit.carbox.CBCore.a.IL1Iii.Oo();
            String strM1267oO = m1267oO(objArr);
            int iM1264O8oO888 = m1264O8oO888(objArr, IBinder.class);
            IBinder iBinder = (IBinder) objArr[iM1264O8oO888];
            String str2 = (String) objArr[iM1264O8oO888 + 1];
            int iM1266o0o0 = m1266o0o0(objArr);
            int iM1263O8oO888 = m1263O8oO888(objArr);
            Bundle bundleM1265O8 = m1265O8(objArr);
            LlLLL.Oo0("ActivityManagerCommonProxy", String.format("startActivityAms(userId(%s), intent(%s), resolvedType(%s), resultTo(%s), resultWho(%s), requestCode(%s), flags(%s), options(%s))", Integer.valueOf(iOo), intent, strM1267oO, iBinder, str2, Integer.valueOf(iM1266o0o0), Integer.valueOf(iM1263O8oO888), bundleM1265O8));
            com.carbit.carboxcore.IL1Iii.Oo0().m411O8oO888(iOo, intent, strM1267oO, iBinder, str2, iM1266o0o0, iM1263O8oO888, bundleM1265O8);
            return 0;
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final int m1264O8oO888(Object[] objArr, Class<?> cls) {
            for (int i7 = 4; i7 < objArr.length; i7++) {
                if (cls.isInstance(objArr[i7])) {
                    return i7;
                }
            }
            return IL.m752OO8() ? 5 : 4;
        }
    }
}
