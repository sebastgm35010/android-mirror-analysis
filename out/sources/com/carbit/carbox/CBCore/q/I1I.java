package com.carbit.carbox.CBCore.q;

import com.carbit.carbox.CBCore.b0.iILLL1;
import com.carbit.carbox.CBCore.s.C0442lIII;
import com.carbit.carbox.CBCore.s.C0443il;
import com.carbit.carbox.CBCore.s.C1;
import com.carbit.carbox.CBCore.s.I11L;
import com.carbit.carbox.CBCore.s.I11li1;
import com.carbit.carbox.CBCore.s.IL;
import com.carbit.carbox.CBCore.s.ILL;
import com.carbit.carbox.CBCore.s.IiL;
import com.carbit.carbox.CBCore.s.L11I;
import com.carbit.carbox.CBCore.s.Lil;
import com.carbit.carbox.CBCore.s.LlLI1;
import com.carbit.carbox.CBCore.s.iIi1;
import com.carbit.carbox.CBCore.s.iIlLiL;
import com.carbit.carbox.CBCore.s.l;
import com.carbit.carbox.CBCore.s.lIlii;
import com.carbit.carbox.CBCore.s.lL;
import com.carbit.carbox.CBCore.s.lLi1LL;
import com.carbit.carbox.CBCore.s.llL1ii;
import com.carbit.carbox.CBCore.s.llliI;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.fake.service.IAccessibilityManagerProxy;
import com.carbit.carboxcore.fake.service.IAccountManagerProxy;
import com.carbit.carboxcore.fake.service.IActivityClientProxy;
import com.carbit.carboxcore.fake.service.IActivityManagerProxy;
import com.carbit.carboxcore.fake.service.IActivityTaskManagerProxy;
import com.carbit.carboxcore.fake.service.IAlarmManagerProxy;
import com.carbit.carboxcore.fake.service.IAppOpsManagerProxy;
import com.carbit.carboxcore.fake.service.IAutofillManagerProxy;
import com.carbit.carboxcore.fake.service.IBluetoothManagerProxy;
import com.carbit.carboxcore.fake.service.IDeviceIdentifiersPolicyProxy;
import com.carbit.carboxcore.fake.service.IDevicePolicyManagerProxy;
import com.carbit.carboxcore.fake.service.IDisplayManagerProxy;
import com.carbit.carboxcore.fake.service.IGraphicsStatsProxy;
import com.carbit.carboxcore.fake.service.IInputMethodManagerProxy;
import com.carbit.carboxcore.fake.service.IJobServiceProxy;
import com.carbit.carboxcore.fake.service.ILocationManagerProxy;
import com.carbit.carboxcore.fake.service.IMediaRouterServiceProxy;
import com.carbit.carboxcore.fake.service.IMediaSessionManagerProxy;
import com.carbit.carboxcore.fake.service.INetworkManagementServiceProxy;
import com.carbit.carboxcore.fake.service.INotificationManagerProxy;
import com.carbit.carboxcore.fake.service.IPackageManagerProxy;
import com.carbit.carboxcore.fake.service.IPhoneSubInfoProxy;
import com.carbit.carboxcore.fake.service.IShortcutManagerProxy;
import com.carbit.carboxcore.fake.service.IStorageManagerProxy;
import com.carbit.carboxcore.fake.service.ITelecomProxy;
import com.carbit.carboxcore.fake.service.ITelephonyManagerProxy;
import com.carbit.carboxcore.fake.service.ITelephonyRegistryProxy;
import com.carbit.carboxcore.fake.service.IUserManagerProxy;
import com.carbit.carboxcore.fake.service.IWifiManagerProxy;
import com.carbit.carboxcore.fake.service.IWindowManagerProxy;
import com.carbit.carboxcore.fake.service.context.ContentServiceProxy;
import com.carbit.carboxcore.fake.service.context.RestrictionsManagerProxy;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.HashMap;
import java.util.Map;
import reflect.oem.flyme.IFlymePermissionService;
import reflect.oem.vivo.IPopupCameraManager;
import reflect.oem.vivo.ISuperResolutionManager;
import reflect.oem.vivo.ISystemDefenceManager;
import reflect.oem.vivo.IVivoPermissonService;

/* JADX INFO: loaded from: classes.dex */
public class I1I {

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final I1I f657Ooo = new I1I();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Map<Class<?>, IL> f658O8oO888 = new HashMap();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m587O8oO888(IL il) {
        this.f658O8oO888.put(il.getClass(), il);
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public void m589O8() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (IL il : this.f658O8oO888.values()) {
            try {
                il.mo351Ooo();
            } catch (Exception e7) {
                LlLLL.m693O8oO888("HookManager", "hook error: " + il + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + e7.getMessage());
            }
        }
        LlLLL.m693O8oO888("HookManager", "injectAll cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m590Ooo() {
        if (com.carbit.carboxcore.IL1Iii.m801O8().m818o08o() || com.carbit.carboxcore.IL1Iii.m801O8().m826O() || com.carbit.carboxcore.IL1Iii.m801O8().m827o08o()) {
            LlLLL.m695O8("HookManager", "FAN:VS:[createVirtualDisplay:attachBaseContext][mProcessType=" + com.carbit.carboxcore.IL1Iii.m801O8().m827o08o() + "][005-002]");
            m587O8oO888(new IDisplayManagerProxy());
            m587O8oO888(new ILocationManagerProxy());
            IActivityManagerProxy.m1274oo0OOO8().m1279O80Oo0O();
            m587O8oO888(IActivityManagerProxy.m1274oo0OOO8());
            IPackageManagerProxy.m1331OO8().m1335O8(iILLL1.f121O8.m128Ooo().asBinder());
            m587O8oO888(IPackageManagerProxy.m1331OO8());
            m587O8oO888(new ITelephonyManagerProxy());
            m587O8oO888(new ITelecomProxy());
            if (!com.carbit.carboxcore.IL1Iii.m801O8().m827o08o()) {
                LlLLL.m695O8("HookManager", "FAN:VS:[createVirtualDisplay:runTargetActivity][pkg=1][T000]");
                IL.Oo0().m630();
                m587O8oO888(IL.Oo0());
            }
            m587O8oO888(new IInputMethodManagerProxy());
            m587O8oO888(new IWifiManagerProxy());
            m587O8oO888(new C0442lIII());
            m587O8oO888(new IBluetoothManagerProxy());
            m587O8oO888(new lL());
            m587O8oO888(new IAppOpsManagerProxy());
            m587O8oO888(new INotificationManagerProxy());
            m587O8oO888(new IAlarmManagerProxy());
            m587O8oO888(new lLi1LL());
            m587O8oO888(new ContentServiceProxy());
            m587O8oO888(new IWindowManagerProxy());
            m587O8oO888(new IUserManagerProxy());
            m587O8oO888(new RestrictionsManagerProxy());
            m587O8oO888(new IMediaSessionManagerProxy());
            m587O8oO888(new IStorageManagerProxy());
            m587O8oO888(new ILL());
            m587O8oO888(new IJobServiceProxy());
            m587O8oO888(new IAccessibilityManagerProxy());
            m587O8oO888(new ITelephonyRegistryProxy());
            m587O8oO888(new IDevicePolicyManagerProxy());
            m587O8oO888(new IAccountManagerProxy());
            m587O8oO888(new iIlLiL());
            m587O8oO888(new com.carbit.carbox.CBCore.s.iILLL1());
            m587O8oO888(new IPhoneSubInfoProxy());
            m587O8oO888(new IMediaRouterServiceProxy());
            m587O8oO888(new lIlii());
            m587O8oO888(new C1());
            m587O8oO888(new LlLI1());
            m587O8oO888(com.carbit.carbox.CBCore.o.IL1Iii.m346o0o0());
            m587O8oO888(new com.carbit.carbox.CBCore.s.IL1Iii());
            if (com.carbit.carbox.CBCore.y.IL.m756oo0OOO8()) {
                m587O8oO888(new IActivityClientProxy(null));
            }
            if (com.carbit.carbox.CBCore.y.IL.m752OO8()) {
                m587O8oO888(new Lil());
            }
            if (com.carbit.carbox.CBCore.y.IL.m75700oOOo()) {
                m587O8oO888(new IDeviceIdentifiersPolicyProxy());
                m587O8oO888(new iIi1());
                m587O8oO888(new IActivityTaskManagerProxy());
            }
            if (com.carbit.carbox.CBCore.y.IL.m764()) {
                m587O8oO888(new l());
            }
            if (com.carbit.carbox.CBCore.y.IL.m760Ooo() && IFlymePermissionService.f60096a != null) {
                m587O8oO888(new C0443il());
            }
            if (com.carbit.carbox.CBCore.y.IL.m763o0O0O()) {
                m587O8oO888(new IAutofillManagerProxy());
                m587O8oO888(new I11li1());
            }
            if (com.carbit.carbox.CBCore.y.IL.m758O()) {
                m587O8oO888(new IiL());
                m587O8oO888(new INetworkManagementServiceProxy());
                m587O8oO888(new IShortcutManagerProxy());
            }
            if (com.carbit.carbox.CBCore.y.IL.m762oO()) {
                m587O8oO888(new L11I());
                m587O8oO888(new IGraphicsStatsProxy());
            }
            if (com.carbit.carbox.CBCore.y.IL.m761o0o0()) {
                m587O8oO888(new IJobServiceProxy());
            }
            if (com.carbit.carbox.CBCore.y.IL.m754Oo8ooOo()) {
                if (IPopupCameraManager.f60097a != null) {
                    m587O8oO888(new llL1ii());
                }
                if (ISuperResolutionManager.f60098a != null) {
                    m587O8oO888(new I11L());
                }
                if (ISystemDefenceManager.f60099a != null) {
                    m587O8oO888(new llliI());
                }
                if (IVivoPermissonService.f60100a != null) {
                    m587O8oO888(new com.carbit.carbox.CBCore.s.LlLLL());
                }
            }
        }
        m589O8();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m588O8oO888(Class<?> cls) {
        IL il = this.f658O8oO888.get(cls);
        if (il == null || !il.mo348O8oO888()) {
            cls.getSimpleName();
        } else {
            cls.getSimpleName();
            il.mo351Ooo();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static I1I m586O8oO888() {
        return f657Ooo;
    }
}
