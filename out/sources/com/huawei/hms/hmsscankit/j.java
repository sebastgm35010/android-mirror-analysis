package com.huawei.hms.hmsscankit;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.util.Log;
import com.huawei.hms.common.Preconditions;
import com.huawei.hms.feature.dynamic.DynamicModule;
import com.huawei.hms.hmsscankit.api.IRemoteCreator;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes5.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile Context f43548a;

    public static void a(Context context) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        context.getClassLoader().loadClass("com.huawei.hms.feature.DynamicModuleInitializer").getDeclaredMethod("initializeModule", Context.class).invoke(null, context);
    }

    static IRemoteCreator b(Context context) {
        Preconditions.checkNotNull(context);
        try {
            Context contextD = d(context);
            if (contextD == null) {
                return null;
            }
            Object objNewInstance = contextD.getClassLoader().loadClass("com.huawei.hms.scankit.Creator").newInstance();
            if (objNewInstance instanceof IBinder) {
                return IRemoteCreator.Stub.asInterface((IBinder) objNewInstance);
            }
            return null;
        } catch (ClassNotFoundException unused) {
            com.huawei.hms.scankit.util.a.b("exception", "ClassNotFoundException");
            return null;
        } catch (IllegalAccessException unused2) {
            com.huawei.hms.scankit.util.a.b("exception", "IllegalAccessException");
            return null;
        } catch (InstantiationException unused3) {
            com.huawei.hms.scankit.util.a.b("exception", "InstantiationException");
            return null;
        } catch (NoSuchMethodException unused4) {
            com.huawei.hms.scankit.util.a.b("exception", "NoSuchMethodException");
            return null;
        } catch (InvocationTargetException unused5) {
            com.huawei.hms.scankit.util.a.b("exception", "InvocationTargetException");
            return null;
        }
    }

    static IRemoteCreator c(Context context) {
        Preconditions.checkNotNull(context);
        try {
            Object objNewInstance = context.getClassLoader().loadClass("com.huawei.hms.scankit.Creator").newInstance();
            if (objNewInstance instanceof IBinder) {
                return IRemoteCreator.Stub.asInterface((IBinder) objNewInstance);
            }
        } catch (ClassNotFoundException unused) {
            com.huawei.hms.scankit.util.a.b("exception", "ClassNotFoundException");
        } catch (IllegalAccessException unused2) {
            com.huawei.hms.scankit.util.a.b("exception", "IllegalAccessException");
        } catch (InstantiationException unused3) {
            com.huawei.hms.scankit.util.a.b("exception", "InvocationTargetException");
        }
        return null;
    }

    public static Context d(Context context) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        Log.i("ScankitSDK", "ScankitSDK Version: SCANPLUS2.8.0.300");
        a(context);
        if (f43548a != null) {
            Log.i("ScankitSDK", "context has been inited");
            return f43548a;
        }
        try {
            int remoteVersion = DynamicModule.getRemoteVersion(context.getApplicationContext(), "huawei_module_scankit");
            int iE = e(context);
            if (iE > remoteVersion) {
                StringBuilder sb = new StringBuilder();
                sb.append("local Version is Higher");
                sb.append(iE);
                Log.i("ScankitSDK", sb.toString());
                a(context);
                return context;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("use remote scankit");
            sb2.append(remoteVersion);
            Log.i("ScankitSDK", sb2.toString());
            f43548a = DynamicModule.load(context.getApplicationContext(), DynamicModule.PREFER_REMOTE, "huawei_module_scankit").getModuleContext();
            return f43548a;
        } catch (DynamicModule.LoadingException unused) {
            a(context);
            Log.w("ScankitSDK", "Remote Load exception");
            return context;
        } catch (ClassNotFoundException unused2) {
            Log.e("ScankitSDK", "ClassNotFoundException exception");
            a(context);
            return context;
        } catch (IllegalAccessException unused3) {
            Log.e("ScankitSDK", "IllegalAccessException exception");
            a(context);
            return context;
        } catch (NoSuchMethodException unused4) {
            Log.e("ScankitSDK", "NoSuchMethodException exception");
            a(context);
            return context;
        } catch (RuntimeException unused5) {
            Log.e("ScankitSDK", "other RuntimeException exception");
            a(context);
            return context;
        } catch (InvocationTargetException unused6) {
            Log.e("ScankitSDK", "InvocationTargetException exception");
            a(context);
            return context;
        } catch (Exception unused7) {
            Log.e("ScankitSDK", "Exception exception");
            a(context);
            return context;
        } catch (Throwable unused8) {
            Log.e("ScankitSDK", "Throwable exception");
            a(context);
            return context;
        }
    }

    private static int e(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getInt("huawei_module_scankit_local", Integer.MAX_VALUE);
        } catch (PackageManager.NameNotFoundException unused) {
            com.huawei.hms.scankit.util.a.b("exception", "NameNotFoundException");
            return Integer.MAX_VALUE;
        }
    }
}
