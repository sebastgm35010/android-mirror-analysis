package net.easyconn.carman.utils;

import android.content.Context;
import android.os.Build;
import androidx.appcompat.app.AppCompatDelegate;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.utils.SunriseSunsetUtil;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes8.dex */
public class MapThemeModeUtils {
    private static final int MAPBOX_DARK = 4;
    private static final int MAPBOX_LIGHT = 2;
    private static final String TAG = "MapThemeModeUtils";
    private static MapThemeModeUtils instance;
    private final Context context;
    private boolean isNight;

    private MapThemeModeUtils() {
        Context applicationContext = net.easyconn.carman.common.base.x.a().getApplicationContext();
        this.context = applicationContext;
        this.isNight = SpUtil.getBoolean(applicationContext, "sp_mapbox_night_mode_in", false);
        L.d(TAG, "MapThemeModeUtils: isNight = " + this.isNight);
    }

    public static MapThemeModeUtils get() {
        if (instance == null) {
            synchronized (MapThemeModeUtils.class) {
                try {
                    if (instance == null) {
                        instance = new MapThemeModeUtils();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setOutMode$0(int i7) {
        setMode(i7 == 4);
    }

    public int getOutMode() {
        return SpUtil.getInt(this.context, "sp_mapbox_night_mode_out", 0);
    }

    public boolean isNight() {
        L.d(TAG, "isNight ：" + this.isNight);
        return this.isNight;
    }

    public void saveMode() {
        SpUtil.put(this.context, "sp_mapbox_night_mode_in", Boolean.valueOf(this.isNight));
    }

    public void setMode(boolean z6) {
        L.d(TAG, "setMode isNightMode： " + z6);
        if (!Config.isSdk()) {
            L.d(TAG, "setDefaultNightMode");
            AppCompatDelegate.setDefaultNightMode(z6 ? 2 : 1);
        }
        this.isNight = z6;
        saveMode();
        CarbitMapSDK.INSTANCE.setDarkMode(z6);
    }

    public void setOutMode(final int i7) {
        L.d(TAG, "setOutMode isNightMode：" + i7);
        SpUtil.put(this.context, "sp_mapbox_night_mode_out", Integer.valueOf(i7));
        CarbitMapSDK.INSTANCE.setSkinEnable(Config.isSdk() && i7 == 0 && Build.VERSION.SDK_INT >= 26);
        if (i7 == 2 || i7 == 4) {
            SunriseSunsetUtil.INSTANCE.stopTimer();
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.utils.k0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f57750b.lambda$setOutMode$0(i7);
                }
            });
            EventBus.getDefault().post(new g2.a(1703));
        }
    }
}
