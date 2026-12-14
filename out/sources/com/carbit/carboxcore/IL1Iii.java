package com.carbit.carboxcore;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.shadowhook.ShadowHookeer;
import com.carbit.carbox.CBCore.b0.iILLL1;
import com.carbit.carbox.CBCore.o0.C0438il;
import com.carbit.carbox.CBCore.p.IiL;
import com.carbit.carbox.CBCore.p.L11I;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.x.llliI;
import com.carbit.carbox.CBCore.y.IL;
import com.carbit.carboxcore.IL1Iii;
import com.carbit.carboxcore.app.PreviewActivity;
import com.carbit.carboxcore.core.system.DaemonService;
import com.carbit.carboxcore.core.system.pm.FSurfaceInfo;
import com.carbit.carboxcore.entity.pm.InstallOption;
import com.carbit.carboxcore.entity.pm.InstallResult;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.FileUtils;
import top.canyie.cloudpine.Pine;
import top.canyie.cloudpine.b;
import top.canyie.pine.xposed.a;
import top.canyie.pine.xposed.c;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"StaticFieldLeak", "NewApi"})
public class IL1Iii {

    /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
    public static Context f916OO8;

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public I1I f919O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public Resources f922Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.b.ILil f923o0o0;

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public static final IL1Iii f91800oOOo = new IL1Iii();

    /* JADX INFO: renamed from: oo0〇OO〇O8, reason: contains not printable characters */
    public static String f917oo0OOO8 = "";

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final Map<String, IBinder> f921O8 = new HashMap();

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public final List<com.carbit.carbox.CBCore.b.IL1Iii> f924oO = new ArrayList();
    public final Handler Oo0 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public final int f920O = Process.myUid();

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public final int f925o0O0O = C0438il.f533Ooo.m131O8oO888(new Object[0]).intValue();

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public int f926 = 0;

    public enum I1I {
        Server,
        AppClient,
        Main,
        VDIP
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C0044IL1Iii extends a {
        public C0044IL1Iii() {
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            c0362a.d(null);
        }
    }

    public class ILil extends a {
        public ILil() {
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            Field field = (Field) c0362a.f60282c;
            if (!TextUtils.equals("android.app.ActivityThread.mInstrumentation", field.getDeclaringClass().getTypeName() + FileUtils.FILE_EXTENSION_SEPARATOR + field.getName()) || (c0362a.f60283d[1] instanceof com.carbit.carbox.CBCore.o.ILil)) {
                return;
            }
            c0362a.d(null);
        }
    }

    /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
    public static L11I m795OO8() {
        return L11I.m457oo0OOO8();
    }

    public static String Oo() {
        return m801O8().m814O80Oo0O();
    }

    public static com.carbit.carbox.CBCore.p.ILil Oo0() {
        return com.carbit.carbox.CBCore.p.ILil.Oo0();
    }

    /* JADX INFO: renamed from: O〇o8ooOo〇, reason: contains not printable characters */
    public static int m796Oo8ooOo() {
        return m801O8().f925o0O0O;
    }

    /* JADX INFO: renamed from: o0o8〇, reason: contains not printable characters */
    public static int m797o0o8() {
        return m801O8().f920O;
    }

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public static Context m79800oOOo() {
        return f916OO8;
    }

    /* JADX INFO: renamed from: 〇8〇0, reason: contains not printable characters */
    public static PackageInfo m79980() {
        Context context = f916OO8;
        if (context != null) {
            try {
                return context.getPackageManager().getPackageInfo(f916OO8.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e7) {
                LlLLL.m698Ooo("CarBoxCore", "getPackageInfo: ", e7);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.p.I1I m800O() {
        return com.carbit.carbox.CBCore.p.I1I.Oo0();
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static IL1Iii m801O8() {
        return f91800oOOo;
    }

    /* JADX INFO: renamed from: 〇O8O00oo〇, reason: contains not printable characters */
    public static PackageManager m802O8O00oo() {
        return f916OO8.getPackageManager();
    }

    /* JADX INFO: renamed from: 〇o8OOoO0, reason: contains not printable characters */
    public static Object m803o8OOoO0() {
        return iILLL1.f117oo0OOO8.m131O8oO888(new Object[0]);
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static int m804oO() {
        ApplicationInfo applicationInfo;
        PackageInfo packageInfoM79980 = m79980();
        int i7 = (packageInfoM79980 == null || (applicationInfo = packageInfoM79980.applicationInfo) == null) ? 0 : applicationInfo.targetSdkVersion;
        LlLLL.m693O8oO888("CarBoxCore", "getAppTargetSdkVersion: " + i7);
        return i7;
    }

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.p.iILLL1 m805o0O0O() {
        return com.carbit.carbox.CBCore.p.iILLL1.m550O();
    }

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public static IiL m806() {
        return IiL.Oo0();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m807O8oO888() {
        int i7;
        try {
            if (com.carbit.carbox.CBCore.a.IL1Iii.m43O8() == null || com.carbit.carbox.CBCore.a.IL1Iii.m46oO() == null || !L11I.m457oo0OOO8().m490O8oO888(Process.myPid(), com.carbit.carbox.CBCore.a.IL1Iii.m46oO(), com.carbit.carbox.CBCore.a.IL1Iii.m42O())) {
                i7 = -1;
            } else {
                LlLLL.m695O8("CarBoxCore", "FAN:VS:[checkSysEnv][001]");
                com.carbit.carbox.CBCore.a.IL1Iii.m43O8().m66Ooo();
                LlLLL.m693O8oO888("CarBoxCore", "checkSysEnv: mVDIPInitLock.open()");
                com.carbit.carbox.CBCore.a.IL1Iii.m43O8().f9o0O0O.open();
                i7 = 0;
            }
            LlLLL.Oo0("CarBoxCore", "checkSysEnv: ret=" + i7);
            return i7;
        } catch (RemoteException e7) {
            throw new RuntimeException(e7);
        }
    }

    public boolean OoO08o() {
        return this.f923o0o0.isEnableEcMirror();
    }

    /* JADX INFO: renamed from: O〇0O8Oo, reason: contains not printable characters */
    public boolean m813O0O8Oo() {
        return this.f923o0o0.isEnableHookInstallApk();
    }

    /* JADX INFO: renamed from: O〇80Oo0O, reason: contains not printable characters */
    public String m814O80Oo0O() {
        return this.f923o0o0.getHostPackageName();
    }

    /* JADX INFO: renamed from: O〇8O08OOo, reason: contains not printable characters */
    public boolean m815O8O08OOo() {
        return this.f923o0o0.isEnableNotification();
    }

    /* JADX INFO: renamed from: O〇〇〇o, reason: contains not printable characters */
    public String m816Oo() {
        return this.f923o0o0.getOwnerPackageName();
    }

    public int o8o0() {
        return this.f923o0o0.getStatusBarHeight();
    }

    /* JADX INFO: renamed from: oo0〇OO〇O8, reason: contains not printable characters */
    public Handler m817oo0OOO8() {
        return this.Oo0;
    }

    /* JADX INFO: renamed from: o〇0〇8o〇, reason: contains not printable characters */
    public boolean m818o08o() {
        return this.f919O8oO888 == I1I.AppClient;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006a  */
    /* JADX WARN: Code duplicated, block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:15:0x006a, please report this as an issue */
    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m822Ooo() {
        llliI llliiM725O8oO888;
        Context contextM79800oOOo;
        String str;
        int i7;
        LlLLL.m697Ooo("CarBoxCore", "doCreate() mProcessType:" + this.f919O8oO888 + ", processName:" + f917oo0OOO8);
        if (!m826O()) {
            if (f917oo0OOO8.endsWith(String.valueOf(5000))) {
                llliiM725O8oO888 = llliI.m725O8oO888();
                contextM79800oOOo = m79800oOOo();
                str = f917oo0OOO8;
                i7 = 2;
            }
            if (!m818o08o() || m827o08o()) {
                com.carbit.carbox.CBCore.o.I1I.m345Ooo();
                if (m801O8().m827o08o()) {
                    LlLLL.m695O8("CarBoxCore", "FAN:VS:[createVirtualDisplay:attachBaseContext][mProcessType=" + m801O8().m827o08o() + "][005-003]");
                    m795OO8().m537();
                }
            }
            return;
        }
        llliiM725O8oO888 = llliI.m725O8oO888();
        contextM79800oOOo = m79800oOOo();
        str = f917oo0OOO8;
        i7 = 1;
        llliiM725O8oO888.m727O8oO888(contextM79800oOOo, str, i7);
        if (m818o08o()) {
        }
        com.carbit.carbox.CBCore.o.I1I.m345Ooo();
        if (m801O8().m827o08o()) {
            LlLLL.m695O8("CarBoxCore", "FAN:VS:[createVirtualDisplay:attachBaseContext][mProcessType=" + m801O8().m827o08o() + "][005-003]");
            m795OO8().m537();
        }
    }

    /* JADX INFO: renamed from: 〇O〇, reason: contains not printable characters */
    public boolean m826O() {
        return this.f919O8oO888 == I1I.Server;
    }

    /* JADX INFO: renamed from: 〇o08o, reason: contains not printable characters */
    public boolean m827o08o() {
        return this.f919O8oO888 == I1I.VDIP;
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public List<com.carbit.carbox.CBCore.b.IL1Iii> m828o0o0() {
        return this.f924oO;
    }

    /* JADX INFO: renamed from: 〇oO00O, reason: contains not printable characters */
    public String m830oO00O() {
        return this.f923o0o0.getSingleThirdApkName();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m811O8oO888(Context context, com.carbit.carbox.CBCore.b.ILil iLil) {
        ApplicationInfo applicationInfo;
        I1I i1i;
        StringBuilder sb;
        String str;
        if (iLil == null) {
            throw new IllegalArgumentException("ClientConfiguration is null!");
        }
        f916OO8 = context;
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            applicationInfo = null;
        }
        ShadowHookeer.init(new ShadowHookeer.ConfigBuilder().setMode(ShadowHookeer.Mode.UNIQUE).setDebuggable(false).build());
        b.f60265b = false;
        b.f60266c = false;
        b.f60267d = f916OO8.getDataDir().getAbsolutePath();
        File file = new File(b.f60267d, "status");
        if (!file.exists()) {
            file.mkdirs();
        }
        Pine.setDebuggable((applicationInfo.flags & 2) != 0);
        Pine.ensureInitialized();
        Pine.disableHiddenApiPolicy(true, true);
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Class<?> cls = Class.forName("dalvik.system.VMRuntime");
                cls.getDeclaredMethod("setHiddenApiExemptions", String[].class).invoke(cls.getDeclaredMethod("getRuntime", new Class[0]).invoke(null, new Object[0]), new String[]{""});
            } catch (ReflectiveOperationException e7) {
                LlLLL.m698Ooo("CarBoxCore", "Access Hidden API test failed", e7);
            }
        }
        try {
            c.e("dalvik.system.VMRuntime", context.getClassLoader(), "setHiddenApiExemptions", "java.lang.String[]", new C0044IL1Iii());
        } catch (Throwable th) {
            LlLLL.Oo0("CarBoxCore", "VMRuntime.setHiddenApiExemptions: " + th.getMessage());
        }
        try {
            c.e("java.lang.reflect.Field", context.getClassLoader(), "set", Object.class, Object.class, new ILil());
        } catch (Throwable th2) {
            LlLLL.Oo0("CarBoxCore", "reflect.Field.set: " + th2.getMessage());
        }
        this.f923o0o0 = iLil;
        LlLLL.m697Ooo("CarBoxCore", "doAttachBaseContext() sdkInfo:release, 1.0.39.7, d154b4bf");
        f917oo0OOO8 = m793O8oO888(m79800oOOo());
        LlLLL.m697Ooo("CarBoxCore", "doAttachBaseContext() processName:" + f917oo0OOO8);
        if (f917oo0OOO8.equals(Oo())) {
            this.f919O8oO888 = I1I.Main;
            if (m801O8().m830oO00O() != null) {
                m820Ooo(m79800oOOo());
            }
        } else {
            if (f917oo0OOO8.endsWith(m79800oOOo().getString(R.string.car_box_service_name))) {
                i1i = I1I.Server;
            } else {
                i1i = f917oo0OOO8.endsWith(m79800oOOo().getString(R.string.vdip_service_name)) ? I1I.VDIP : I1I.AppClient;
            }
            this.f919O8oO888 = i1i;
        }
        LlLLL.m695O8("CarBoxCore", "FAN:VS:[createVirtualDisplay:attachBaseContext][mProcessType=" + this.f919O8oO888 + "][005-001]");
        if (m801O8().m818o08o() || m801O8().m827o08o()) {
            com.carbit.carbox.CBCore.e.ILil.m188();
        }
        if (!m826O()) {
            com.carbit.carbox.CBCore.q.I1I.m586O8oO888().m590Ooo();
            return;
        }
        if (iLil.isEnableDaemonService()) {
            Intent intent = new Intent(m79800oOOo(), (Class<?>) DaemonService.class);
            if (IL.m763o0O0O()) {
                m79800oOOo().startForegroundService(intent);
                sb = new StringBuilder();
                str = "startForegroundService ";
            } else {
                m79800oOOo().startService(intent);
                sb = new StringBuilder();
                str = "startService ";
            }
            sb.append(str);
            sb.append(intent);
            LlLLL.m693O8oO888("CarBoxCore", sb.toString());
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public boolean m819O8(String str, int i7) {
        if (this.f923o0o0.isCheckInstallWithFile()) {
            LlLLL.m693O8oO888("CarBoxCore", "isCheckInstallWithFile");
            if (str != null && str.equalsIgnoreCase(m830oO00O())) {
                return com.carbit.carbox.CBCore.e.ILil.m177O8(str).exists();
            }
        }
        return m805o0O0O().m571Ooo(str, i7);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public Resources m820Ooo(Context context) {
        ApplicationInfo applicationInfo;
        if (this.f922Ooo == null) {
            System.currentTimeMillis();
            try {
                String strM830oO00O = m801O8().m830oO00O();
                if (strM830oO00O != null) {
                    PackageInfo packageInfoM567Ooo = m805o0O0O().m567Ooo(strM830oO00O, 0, 0);
                    String str = "";
                    if (packageInfoM567Ooo != null && (applicationInfo = packageInfoM567Ooo.applicationInfo) != null) {
                        str = applicationInfo.sourceDir;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        Method declaredMethod = AssetManager.class.getDeclaredMethod("addAssetPath", String.class);
                        declaredMethod.setAccessible(true);
                        AssetManager assetManager = (AssetManager) AssetManager.class.newInstance();
                        declaredMethod.invoke(assetManager, str);
                        this.f922Ooo = new Resources(assetManager, context.getResources().getDisplayMetrics(), context.getResources().getConfiguration());
                    }
                }
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
        return this.f922Ooo;
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public void m829o0o0(String str, int i7) {
        m805o0O0O().m566O8(str, i7);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public List<PackageInfo> m810O8oO888(int i7, int i8) {
        return m805o0O0O().m569Ooo(i7, i8);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public InstallResult m821Ooo(String str, int i7) {
        try {
            PackageInfo packageInfo = m802O8O00oo().getPackageInfo(str, 0);
            LlLLL.m695O8("CarBoxCore", "FAN:VS:[createVirtualDisplay:installPackageAsUser][sourceDir=" + packageInfo.applicationInfo.sourceDir + "][001]");
            return m805o0O0O().m556O8oO888(packageInfo.applicationInfo.sourceDir, InstallOption.m1234Ooo(), i7);
        } catch (PackageManager.NameNotFoundException e7) {
            e7.printStackTrace();
            return new InstallResult().m1238O8oO888(e7.getMessage());
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Intent m808O8oO888(String str, int i7) {
        return m805o0O0O().m552O8oO888(str, i7);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public boolean m823Ooo(@NonNull final Intent intent, final int i7, final int i8) {
        ActivityInfo activityInfo;
        LlLLL.m697Ooo("CarBoxCore", "launchApk() launchIntent:" + intent + " userId:" + i7 + " displayId:" + i8);
        if (!this.f923o0o0.isEnableLauncherActivity() || (activityInfo = (ActivityInfo) intent.getParcelableExtra("_cAr_b_oX_|activity_info")) == null) {
            Oo0().m415O8oO888(intent, i7, i8);
            return true;
        }
        PreviewActivity.start(activityInfo, i8);
        m817oo0OOO8().postDelayed(new Runnable() { // from class: j.a
            @Override // java.lang.Runnable
            public final void run() {
                IL1Iii.Oo0().m415O8oO888(intent, i7, i8);
            }
        }, 300L);
        return true;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static String m793O8oO888(Context context) {
        String str;
        if (!TextUtils.isEmpty(f917oo0OOO8)) {
            return f917oo0OOO8;
        }
        int iMyPid = Process.myPid();
        Iterator<ActivityManager.RunningAppProcessInfo> it = ((ActivityManager) context.getSystemService(EasyDriveProp.ACTIVITY)).getRunningAppProcesses().iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            ActivityManager.RunningAppProcessInfo next = it.next();
            if (next.pid == iMyPid) {
                str = next.processName;
                break;
            }
        }
        if (str != null) {
            return str;
        }
        String packageName = context.getPackageName();
        LlLLL.m693O8oO888("CarBoxCore", "getProcessName: processName is null,use packageName=" + packageName);
        return packageName;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public boolean m825Ooo(String str, int i7, int i8) {
        LlLLL.m697Ooo("CarBoxCore", "launchApkByVirtualDisplay() packageName:" + str + " userId:" + i7 + " displayId:" + i8);
        Intent intentM808O8oO888 = m808O8oO888(str, i7);
        try {
            FSurfaceInfo fSurfaceInfoM497O0O8Oo = L11I.m457oo0OOO8().m497O0O8Oo();
            if (intentM808O8oO888 != null && fSurfaceInfoM497O0O8Oo != null && L11I.m457oo0OOO8().m503o08o() == 1001) {
                try {
                    L11I.m457oo0OOO8().m511O8(str);
                    LlLLL.m695O8("CarBoxCore", "FAN:VS:[setVDIPSurfaceInfo:launchApkByVirtualDisplay][002]");
                    return m823Ooo(intentM808O8oO888, i7, i8);
                } catch (RemoteException e7) {
                    throw new RuntimeException(e7);
                }
            }
            LlLLL.m697Ooo("CarBoxCore", "launchApkByVirtualDisplay: return, fSurfaceInfo=" + fSurfaceInfoM497O0O8Oo + " ,launchIntent=" + intentM808O8oO888);
        } catch (RemoteException unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public InstallResult m809O8oO888(File file, int i7) {
        return m805o0O0O().m556O8oO888(file.getAbsolutePath(), InstallOption.m1233O8oO888(), i7);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public boolean m824Ooo(File file, int i7) {
        return this.f923o0o0.requestInstallPackage(file, i7);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public boolean m812O8oO888(String str, int i7, int i8) {
        LlLLL.m697Ooo("CarBoxCore", "launchApk() packageName:" + str + " userId:" + i7 + " displayId:" + i8);
        Intent intentM808O8oO888 = m808O8oO888(str, i7);
        if (intentM808O8oO888 == null) {
            return false;
        }
        return m823Ooo(intentM808O8oO888, i7, i8);
    }
}
