package net.easyconn.carman;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.util.Map;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class i1 {
    protected static i1 mInstance;

    public static void destroy() {
        i1 i1Var = mInstance;
        if (i1Var != null) {
            i1Var.onDestroy();
            mInstance = null;
        }
    }

    public static void onAction(@NonNull h2.a aVar, String str) {
        onAction(aVar.value, aVar.parameterName, str);
    }

    public static void onActionOnline(@NonNull h2.a aVar, String str, String str2) {
        if (f2.b.e().f() == f2.d.ONLINE) {
            onAction(aVar.value, str, str2);
        }
    }

    public static void onKillProcess(Context context) {
        i1 i1Var = mInstance;
        if (i1Var != null) {
            i1Var.onKillProcessImpl(context);
        }
    }

    public static void onPageEnd(String str) {
        i1 i1Var = mInstance;
        if (i1Var != null) {
            i1Var.onPageEndImp(str);
        }
    }

    public static void onPageStart(String str) {
        i1 i1Var = mInstance;
        if (i1Var != null) {
            i1Var.onPageStartImp(str);
        }
    }

    public static void onPause(Activity activity) {
        i1 i1Var = mInstance;
        if (i1Var != null) {
            i1Var.onPauseImp(activity);
        }
    }

    public static void onProfileSignIn(String str, String str2) {
        i1 i1Var = mInstance;
        if (i1Var != null) {
            i1Var.onProfileSignInImp(str, str2);
        }
    }

    public static void onProfileSignOff() {
        i1 i1Var = mInstance;
        if (i1Var != null) {
            i1Var.onProfileSignOffImp();
        }
    }

    public static void onResume(Activity activity) {
        i1 i1Var = mInstance;
        if (i1Var != null) {
            i1Var.onResumeImp(activity);
        }
    }

    protected abstract void onActionImpl(String str, String str2);

    protected abstract void onActionImpl(String str, String str2, String str3);

    protected abstract void onActionImpl(String str, Map map, int i7);

    public abstract void onDestroy();

    public abstract void onKillProcessImpl(Context context);

    protected abstract void onPageEndImp(String str);

    protected abstract void onPageStartImp(String str);

    protected abstract void onPauseImp(Activity activity);

    protected abstract void onProfileSignInImp(String str, String str2);

    protected abstract void onProfileSignOffImp();

    protected abstract void onResumeImp(Activity activity);

    public static void onAction(@NonNull h2.a aVar, String str, String str2) {
        onAction(aVar.value, str, str2);
    }

    public static void onAction(@NonNull h2.a aVar, Map<String, String> map) {
        onAction(aVar.value, map);
    }

    public static void onActionOnline(@NonNull h2.a aVar, Map<String, String> map) {
        if (f2.b.e().f() == f2.d.ONLINE) {
            onAction(aVar.value, map);
        }
    }

    public static void onAction(@NonNull String str, String str2) {
        L.d(AnalyticsConstants.LOG_TAG, String.format("onAction() action:%s, val:%s", str, str2));
        i1 i1Var = mInstance;
        if (i1Var != null) {
            i1Var.onActionImpl(str, str2);
        }
    }

    public static void onActionOnline(@NonNull String str, String str2) {
        if (f2.b.e().f() == f2.d.ONLINE) {
            L.d(AnalyticsConstants.LOG_TAG, String.format("onAction() action:%s, val:%s", str, str2));
            i1 i1Var = mInstance;
            if (i1Var != null) {
                i1Var.onActionImpl(str, str2);
            }
        }
    }

    public static void onAction(@NonNull String str, String str2, String str3) {
        L.d(AnalyticsConstants.LOG_TAG, String.format("onAction() action:%s, key:%s, val:%s", str, str2, str3));
        i1 i1Var = mInstance;
        if (i1Var != null) {
            i1Var.onActionImpl(str, str2, str3);
        }
    }

    public static void onActionOnline(@NonNull String str, String str2, String str3) {
        if (f2.b.e().f() == f2.d.ONLINE) {
            L.d(AnalyticsConstants.LOG_TAG, String.format("onAction() action:%s, key:%s, val:%s", str, str2, str3));
            i1 i1Var = mInstance;
            if (i1Var != null) {
                i1Var.onActionImpl(str, str2, str3);
            }
        }
    }

    public static void onAction(@NonNull String str, Map<String, String> map) {
        L.d(AnalyticsConstants.LOG_TAG, String.format("onAction() action:%s, map:%s", str, map));
        i1 i1Var = mInstance;
        if (i1Var != null) {
            i1Var.onActionImpl(str, map, 1);
        }
    }

    public static void onAction(@NonNull String str, Map<String, String> map, int i7) {
        L.d(AnalyticsConstants.LOG_TAG, String.format("onAction() action:%s, map:%s, value:%s", str, map, Integer.valueOf(i7)));
        i1 i1Var = mInstance;
        if (i1Var != null) {
            i1Var.onActionImpl(str, map, i7);
        }
    }

    public static void onActionOnline(@NonNull String str, Map<String, String> map) {
        if (f2.b.e().f() == f2.d.ONLINE) {
            L.d(AnalyticsConstants.LOG_TAG, String.format("onAction() action:%s, map:%s", str, map));
            i1 i1Var = mInstance;
            if (i1Var != null) {
                i1Var.onActionImpl(str, map, 1);
            }
        }
    }

    public static void onActionOnline(@NonNull String str, Map<String, String> map, int i7) {
        if (f2.b.e().f() == f2.d.ONLINE) {
            L.d(AnalyticsConstants.LOG_TAG, String.format("onAction() action:%s, map:%s, value:%s", str, map, Integer.valueOf(i7)));
            i1 i1Var = mInstance;
            if (i1Var != null) {
                i1Var.onActionImpl(str, map, i7);
            }
        }
    }
}
