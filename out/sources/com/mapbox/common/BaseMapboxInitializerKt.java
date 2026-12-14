package com.mapbox.common;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import com.umeng.analytics.pro.bc;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002\u001a\u0010\u0010\b\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\nH\u0002¨\u0006\u000b"}, d2 = {"gatherSystemInfo", "", "initializerData", "Lcom/mapbox/common/InitializerData;", "context", "Landroid/content/Context;", bc.aO, "", "skipFurtherInitialization", "", "Ljava/lang/Class;", "common_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class BaseMapboxInitializerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String gatherSystemInfo(InitializerData initializerData, Context context, Throwable th) {
        Object objB;
        Object objB2;
        ApplicationInfo applicationInfo;
        String str;
        String strA0;
        PackageManager packageManager;
        try {
            Result.Companion companion = Result.INSTANCE;
            objB = Result.b((Build.VERSION.SDK_INT < 26 || (packageManager = context.getPackageManager()) == null) ? null : Boolean.valueOf(packageManager.isInstantApp()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objB = Result.b(ResultKt.a(th2));
        }
        try {
            PackageManager packageManager2 = context.getPackageManager();
            if (packageManager2 == null || (applicationInfo = packageManager2.getApplicationInfo(context.getPackageName(), 0)) == null) {
                str = null;
            } else {
                String[] list = new File(applicationInfo.nativeLibraryDir).list();
                str = "";
                if (list != null && (strA0 = ArraysKt___ArraysKt.a0(list, null, null, null, 0, null, null, 63, null)) != null) {
                    str = strA0;
                }
            }
            objB2 = Result.b(str);
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.INSTANCE;
            objB2 = Result.b(ResultKt.a(th3));
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Failed to initialize: Attempt=");
        sb.append(initializerData.getCurrentInitAttempt());
        sb.append(", exception=[");
        sb.append((Object) th.getClass().getSimpleName());
        sb.append("], initializer called ");
        sb.append(SystemClock.elapsedRealtime() - initializerData.getFirstInitElapsedTimeMs());
        sb.append(" ms ago, exception.message=[");
        sb.append((Object) th.getMessage());
        sb.append("], exception.cause=[");
        Throwable cause = th.getCause();
        sb.append((Object) (cause == null ? null : cause.getClass().getSimpleName()));
        sb.append("], exception.cause.message=[");
        Throwable cause2 = th.getCause();
        sb.append((Object) (cause2 == null ? null : cause2.getMessage()));
        sb.append("], extractedNativeLibs=[");
        if (Result.f(objB2)) {
            objB2 = null;
        }
        sb.append(objB2);
        sb.append("], isInstantApp=[");
        sb.append(Result.f(objB) ? null : objB);
        sb.append("], isMainThread=[");
        sb.append(Intrinsics.e(Looper.myLooper(), Looper.getMainLooper()));
        sb.append(']');
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean skipFurtherInitialization(Class<?> cls) {
        InitializerData initializerData = BaseMapboxInitializer.INSTANCE.getInitializersMap().get(cls);
        if (initializerData == null) {
            return false;
        }
        return initializerData.getState() == InitializerState.SUCCESS || initializerData.getState() == InitializerState.IN_PROGRESS;
    }
}
