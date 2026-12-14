package net.easyconn.carman.utils;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.TimeUnit;
import net.easyconn.carman.common.stats.EasyDriveProp;
import rx.Observable;
import rx.android.schedulers.AndroidSchedulers;
import rx.functions.Action1;

/* JADX INFO: loaded from: classes8.dex */
public class SpeechUtils {
    private static final String TAG = "SpeechUtils";
    private static volatile SpeechUtils mInstance;
    private Context context;

    private SpeechUtils() {
    }

    public static SpeechUtils getInstance() {
        if (mInstance == null) {
            synchronized (SpeechUtils.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new SpeechUtils();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    public void init(Context context) {
        this.context = context;
    }

    public boolean isPackageStarted(String str) {
        boolean z6 = false;
        try {
            for (ActivityManager.RunningServiceInfo runningServiceInfo : ((ActivityManager) this.context.getSystemService(EasyDriveProp.ACTIVITY)).getRunningServices(1000)) {
                if (runningServiceInfo.service.getPackageName().compareTo(str) == 0) {
                    L.e(TAG, String.format("package: %s, find ClassName: %s", str, runningServiceInfo.service.getClassName()));
                    z6 = true;
                    break;
                }
            }
        } catch (SecurityException | Exception unused) {
        }
        L.e(TAG, String.format("package {%s} is started {%s}", str, Boolean.valueOf(z6)));
        return z6;
    }

    public boolean openMusic(final Context context, String str, boolean z6) {
        String[] strArr = MusicHelper.FM_LAST_ANDROID;
        if (strArr[1].equals(str)) {
            try {
                BaseHelper.openApp(context.getApplicationContext(), strArr[1]);
                return true;
            } catch (Exception e7) {
                L.e(TAG, e7);
                return false;
            }
        }
        String[] strArr2 = MusicHelper.COM_SPOTIFY_MUSIC;
        if (strArr2[1].equals(str)) {
            try {
                getInstance().isPackageStarted(str);
                BaseHelper.openApp(context.getApplicationContext(), strArr2[1]);
                return true;
            } catch (Exception e8) {
                L.e(TAG, e8);
                return false;
            }
        }
        try {
            BaseHelper.openApp(context.getApplicationContext(), str);
            if (z6) {
                Observable.timer(3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Action1<Long>() { // from class: net.easyconn.carman.utils.SpeechUtils.1
                    @Override // rx.functions.Action1
                    public void call(Long l6) {
                        L.e(SpeechUtils.TAG, "-------call--------");
                        Intent intent = new Intent();
                        intent.setComponent(new ComponentName(context.getPackageName(), "net.easyconn.carman.HomeActivity"));
                        intent.setFlags(268435456);
                        context.getApplicationContext().startActivity(intent);
                    }
                });
            }
            return false;
        } catch (Exception e9) {
            L.e(TAG, e9);
            return false;
        }
    }
}
