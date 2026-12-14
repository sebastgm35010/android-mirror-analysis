package net.easyconn.carman;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.Log;
import androidx.multidex.MultiDexApplication;
import com.carbit.map.sdk.CarbitMapSDK;
import com.umeng.analytics.MobclickAgent;
import com.umeng.commonsdk.UMConfigure;
import net.easyconn.carman.bridge.VM2Bridge;
import net.easyconn.carman.mirror.vm.VmFlowManager;
import net.easyconn.carman.utils.AppInfoUtil;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.LocalConfigFileUtils;
import net.easyconn.carman.utils.ReflectUtil;

/* JADX INFO: loaded from: classes7.dex */
public class MainApp extends MultiDexApplication {

    class a implements m2.i {
        a() {
        }

        @Override // m2.i
        public String a() {
            return MainApp.this.getString(R.string.mapbox_access_token);
        }

        @Override // m2.i
        public String b() {
            return "carbit://spotify.callback";
        }

        @Override // m2.i
        public String c() {
            return "56688d4f793d4b4c9780ab3ec6a8eec1";
        }
    }

    private void b() {
        L.setLogLevel(f2.b.e().k());
        j.i().f(new Runnable() { // from class: net.easyconn.carman.g1
            @Override // java.lang.Runnable
            public final void run() {
                MainApp.c();
            }
        });
        if (q2.h0.K()) {
            CarbitMapSDK.INSTANCE.initLogConfig(this, f2.b.e().C());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c() {
        L.deletePanicLog();
        L.deleteOldSimpleFiles();
    }

    @Override // androidx.multidex.MultiDexApplication, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        String strE = f2.a.e(this);
        Log.d("MainApp", "attachBaseContext: currentProcessName=" + strE);
        if (VM2Bridge.getImpl().enableVm()) {
            VM2Bridge.getImpl().attachBaseContext(this);
            if (TextUtils.isEmpty(strE) || VM2Bridge.getImpl().isVM2ClientAppProcess(strE)) {
                Log.w("MainApp", "attachBaseContext: isVM2ClientAppProcess, not init");
                return;
            }
        } else {
            Log.d("MainApp", "attachBaseContext: not enableVm");
        }
        q2.h0.F().r(context);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        q2.h0.F().g0(configuration);
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        q2.h0.F().E0(this);
        LocalConfigFileUtils.getInstance().initConfig(this);
        String strE = f2.a.e(this);
        String packageName = getPackageName();
        if (!strE.equals(packageName + ":filedownloader")) {
            if (!strE.equals(packageName + ":server")) {
                if (!strE.startsWith(packageName + ":native")) {
                    VmFlowManager.K().R(this, f2.b.e().F() || f2.b.e().q());
                    if (strE.equals(getPackageName())) {
                        ReflectUtil.ecPreInit(this, "_Full", "54e51b834", new a());
                        b();
                        startService(new Intent(this, (Class<?>) SocketService.class));
                        z2.h.k().i(this, null);
                        if (Config.get().isOnline() && !UMConfigure.isInit) {
                            UMConfigure.init(this, "59daeb36bbea835e2e00001a", "_Full", 1, null);
                            MobclickAgent.setPageCollectionMode(MobclickAgent.PageMode.MANUAL);
                            MobclickAgent.setCatchUncaughtExceptions(false);
                        }
                        registerActivityLifecycleCallbacks(new net.easyconn.carman.common.base.y());
                        g5.f.D().I(getApplicationContext(), null);
                        return;
                    }
                    return;
                }
            }
        }
        L.e("MainApp", "preInit() currentProcessName: " + strE + " ,availRamStr=" + Formatter.formatFileSize(this, AppInfoUtil.getAvailRam(this)));
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        q2.h0.F().k0();
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
        q2.h0.F().r0();
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public void onTrimMemory(int i7) {
        super.onTrimMemory(i7);
        q2.h0.F().s0(i7);
    }
}
