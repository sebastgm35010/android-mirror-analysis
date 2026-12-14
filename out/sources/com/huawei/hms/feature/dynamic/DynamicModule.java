package com.huawei.hms.feature.dynamic;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.huawei.hms.common.util.Logger;
import com.huawei.hms.feature.dynamic.a.d;
import com.huawei.hms.feature.dynamic.a.e;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class DynamicModule {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f43122b = 256;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f43123c = -100;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f43127h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f43128i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f43129j = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f43130g;
    public static final VersionPolicy PREFER_REMOTE = new e();
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION = new com.huawei.hms.feature.dynamic.a.c();
    public static final VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION = new d();
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f43121a = DynamicModule.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal<HashMap<String, Boolean>> f43124d = new ThreadLocal<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ThreadLocal<HashMap<String, String>> f43125e = new ThreadLocal<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ThreadLocal<HashMap<String, IDynamicLoader>> f43126f = new ThreadLocal<>();

    public static class DynamicLoaderClassLoader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static HashMap<String, ClassLoader> f43136a = new HashMap<>();

        public static ClassLoader getsClassLoader(String str) {
            return f43136a.get(str);
        }

        public static void setsClassLoader(String str, ClassLoader classLoader) {
            f43136a.put(str, classLoader);
        }
    }

    public static class LoadingException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Bundle f43137a;

        private LoadingException(String str) {
            super(str);
        }

        public Bundle getBundle() {
            return this.f43137a;
        }

        /* synthetic */ LoadingException(String str, byte b7) {
            this(str);
        }

        private LoadingException(String str, Bundle bundle) {
            super(str);
            this.f43137a = bundle;
        }

        /* synthetic */ LoadingException(String str, Bundle bundle, byte b7) {
            this(str, bundle);
        }
    }

    public interface VersionPolicy {
        Bundle getModuleInfo(Context context, String str) throws LoadingException;
    }

    static class a extends Exception {
        private a(String str) {
            super(str);
        }

        /* synthetic */ a(String str, byte b7) {
            this(str);
        }
    }

    private DynamicModule(Context context) {
        this.f43130g = context;
    }

    public static Set<String> GetInstalledModuleInfo() {
        return c.a().f43183a;
    }

    private static Context a(Context context, String str, Bundle bundle, IDynamicLoader iDynamicLoader) throws LoadingException {
        try {
            IObjectWrapper iObjectWrapperLoad = iDynamicLoader.load(ObjectWrapper.wrap(context), str, bundle.getInt(b.f43167j), ObjectWrapper.wrap(bundle));
            if (ObjectWrapper.unwrap(iObjectWrapperLoad) == null) {
                Logger.w(f43121a, "Get remote context is null.");
                return null;
            }
            if (ObjectWrapper.unwrap(iObjectWrapperLoad) instanceof Context) {
                Logger.i(f43121a, "Get context success.");
                return (Context) ObjectWrapper.unwrap(iObjectWrapperLoad);
            }
            if (!ObjectWrapper.unwrap(iObjectWrapperLoad).getClass().getName().equals(LoadingException.class.getName())) {
                return null;
            }
            Bundle bundle2 = (Bundle) ObjectWrapper.unwrap(iObjectWrapperLoad).getClass().getDeclaredMethod("getBundle", new Class[0]).invoke(ObjectWrapper.unwrap(iObjectWrapperLoad), new Object[0]);
            Logger.w(f43121a, "Successfully get the bundle in exception.");
            throw new LoadingException("Failed to load, please check the bundle in exception.", bundle2, (byte) 0);
        } catch (LoadingException e7) {
            throw e7;
        } catch (Exception e8) {
            Logger.w(f43121a, "Failed to get remote module context.", e8);
            return null;
        }
    }

    private static Bundle b(Context context, String str) throws LoadingException {
        boolean z6 = false;
        try {
            try {
                Class<?> clsLoadClass = (context.getApplicationContext() == null ? context : context.getApplicationContext()).getClassLoader().loadClass(DynamicLoaderClassLoader.class.getName());
                Method declaredMethod = clsLoadClass.getDeclaredMethod("getsClassLoader", String.class);
                Method declaredMethod2 = clsLoadClass.getDeclaredMethod("setsClassLoader", String.class, ClassLoader.class);
                ClassLoader classLoader = (ClassLoader) declaredMethod.invoke(null, str);
                if (classLoader == null) {
                    try {
                        Logger.i(f43121a, "No available cached loader, query remote.");
                        Bundle bundleC = c(context, str);
                        synchronized (DynamicModule.class) {
                            try {
                                HashMap<String, String> map = f43125e.get();
                                Objects.requireNonNull(map);
                                String str2 = map.get(str);
                                if (TextUtils.isEmpty(str2)) {
                                    return bundleC;
                                }
                                com.huawei.hms.feature.dynamic.a.a aVar = new com.huawei.hms.feature.dynamic.a.a(str2, ClassLoader.getSystemClassLoader());
                                a(str, aVar);
                                declaredMethod2.invoke(null, str, aVar);
                                f43124d.set(new HashMap<String, Boolean>(str) { // from class: com.huawei.hms.feature.dynamic.DynamicModule.1

                                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                                    final /* synthetic */ String f43131a;

                                    {
                                        this.f43131a = str;
                                        put(str, Boolean.TRUE);
                                    }
                                });
                                return bundleC;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (a unused) {
                    }
                } else if (classLoader != ClassLoader.getSystemClassLoader()) {
                    Logger.i(f43121a, "Cached loader is available, ready to use it.");
                    try {
                        a(str, classLoader);
                    } catch (LoadingException e7) {
                        Logger.w(f43121a, "Get loader interface failed.", e7);
                    }
                    z6 = true;
                }
            } catch (LoadingException e8) {
                throw e8;
            }
        } catch (Exception e9) {
            Logger.w(f43121a, "failed to load.", e9);
        }
        HashMap<String, Boolean> map2 = new HashMap<>();
        map2.put(str, Boolean.valueOf(z6));
        f43124d.set(map2);
        return new Bundle();
    }

    private static Bundle c(Context context, String str) throws a, LoadingException {
        try {
            Bundle bundleD = d(context, str);
            String string = bundleD.getString(b.f43173p);
            if (!TextUtils.isEmpty(string) && new File(string).exists()) {
                f43125e.set(new HashMap<String, String>(str, string) { // from class: com.huawei.hms.feature.dynamic.DynamicModule.2

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ String f43132a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ String f43133b;

                    {
                        this.f43132a = str;
                        this.f43133b = string;
                        put(str, string);
                    }
                });
                Logger.i(f43121a, "Query remote version by module name:" + str + " success.");
                return bundleD;
            }
            Logger.w(f43121a, "The loader_path:" + string + " in query bundle is not available,change the module version to:-100");
            bundleD.putInt(b.f43167j, -100);
            return bundleD;
        } catch (LoadingException e7) {
            throw e7;
        } catch (Exception unused) {
            throw new a("failed to Query remote version.", (byte) 0);
        }
    }

    private static Bundle d(Context context, String str) throws a, LoadingException {
        byte b7 = 0;
        try {
            ContentResolver contentResolver = context.getContentResolver();
            if (contentResolver == null) {
                throw new a("Query remote version failed: null contentResolver.", b7);
            }
            Bundle bundleCall = contentResolver.call(Uri.parse(b.f43158a), str, (String) null, (Bundle) null);
            if (bundleCall == null) {
                Logger.w(f43121a, "Failed to get bundle info:null.");
                throw new a("Query remote version failed: null bundle info.", b7);
            }
            int i7 = bundleCall.getInt(b.f43164g);
            String string = bundleCall.getString(b.f43173p);
            String str2 = f43121a;
            Logger.i(str2, "bundle info: errorCode:" + i7 + ", moduleVersion:" + bundleCall.getInt(b.f43167j) + ", modulePath:" + bundleCall.getString(b.f43169l) + ", loader_version:" + bundleCall.getInt(b.f43172o) + ", loaderPath:" + string + ", armeabiType:" + bundleCall.getInt(b.f43174q));
            if (i7 == 0) {
                return bundleCall;
            }
            Logger.w(str2, "Failed to get " + str + " bundle info, errcode:" + i7);
            throw new LoadingException("Query " + str + " unavailable, errorCode:" + i7, bundleCall, b7);
        } catch (LoadingException e7) {
            throw e7;
        } catch (Exception unused) {
            throw new a("failed to get :" + str + " info.", b7);
        }
    }

    public static Bundle getLocalModuleInfo(Context context, String str) {
        int localVersion = getLocalVersion(context, str);
        Bundle bundle = new Bundle();
        bundle.putString(b.f43166i, str);
        bundle.putInt(b.f43168k, localVersion);
        return bundle;
    }

    public static int getLocalVersion(Context context, String str) {
        if (context == null || str.length() == 0 || str.length() > 256) {
            Logger.e(f43121a, "Invalid context or moduleName.");
            return 0;
        }
        try {
            String str2 = "com.huawei.hms.feature.dynamic.descriptors." + str + ".ModuleDescriptor";
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            return context.getClassLoader().loadClass(str2).getDeclaredField("MODULE_VERSION").getInt(null);
        } catch (ClassNotFoundException unused) {
            Logger.w(f43121a, "Cannot find the class of module descriptor for ".concat(str));
            return 0;
        } catch (Exception e7) {
            Logger.w(f43121a, "Get local module info failed.", e7);
            return 0;
        }
    }

    public static Bundle getRemoteModuleInfo(Context context, String str) throws LoadingException {
        try {
            synchronized (DynamicModule.class) {
                try {
                    ThreadLocal<HashMap<String, Boolean>> threadLocal = f43124d;
                    if (threadLocal.get() == null || threadLocal.get().get(str) == null || !threadLocal.get().get(str).booleanValue()) {
                        Bundle bundleB = b(context, str);
                        if (bundleB.getInt(b.f43167j) > 0) {
                            return bundleB;
                        }
                    }
                    if (threadLocal.get().get(str).booleanValue()) {
                        try {
                            return c(context, str);
                        } catch (a e7) {
                            Logger.w(f43121a, "Query remote module info in HMS failed.", e7);
                        }
                    }
                    return new Bundle();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (LoadingException e8) {
            throw e8;
        } catch (Exception e9) {
            Logger.w(f43121a, "Get remote module info for " + str + " failed.", e9);
        }
    }

    public static int getRemoteVersion(Context context, String str) throws LoadingException {
        byte b7 = 0;
        try {
            Bundle bundleC = c(context, str);
            if (bundleC != null && !bundleC.isEmpty()) {
                return bundleC.getInt(b.f43167j);
            }
            Logger.w(f43121a, "Query remote module:" + str + " info failed.");
            throw new LoadingException("Query remote module info failed: null or empty.", b7);
        } catch (a e7) {
            Logger.w(f43121a, "Query remote module:" + str + " exception:" + e7);
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    public static void install(Context context) {
        if (context == null) {
            Logger.e(f43121a, "The input context is null.");
            return;
        }
        byte b7 = 0;
        try {
            IDynamicInstall iDynamicInstallA = a(context);
            if (iDynamicInstallA == null) {
                throw new LoadingException("Get dynamicInstaller failed.", b7);
            }
            Bundle bundleInstall = iDynamicInstallA.install(ObjectWrapper.wrap(context), new Bundle());
            if (bundleInstall == null) {
                throw new LoadingException("Get install info failed: moduleBundle is null.", b7);
            }
            c.a().a(bundleInstall);
            Logger.i(f43121a, "Install module success.");
        } catch (RemoteException e7) {
            e = e7;
            if (f43127h != 2 || getLocalVersion(context, b.f43161d) <= 0) {
                Logger.w(f43121a, "Install module failed.", e);
            }
            String str = f43121a;
            Logger.i(str, "Ready to use local loader-fallback to retry:");
            try {
                Bundle bundleInstall2 = b(context).install(ObjectWrapper.wrap(context), new Bundle());
                if (bundleInstall2 == null) {
                    throw new LoadingException("Retry: get install info failed: moduleBundle is null.", b7);
                }
                c.a().a(bundleInstall2);
                Logger.i(str, "Retry install module with local loader-fallback success.");
            } catch (RemoteException e8) {
                e = e8;
                Logger.w(f43121a, "Retry failed with local loader-fallback.", e);
            } catch (LoadingException e9) {
                e = e9;
                Logger.w(f43121a, "Retry failed with local loader-fallback.", e);
            } catch (NullPointerException e10) {
                e = e10;
                Logger.w(f43121a, "Retry failed with local loader-fallback.", e);
            }
        } catch (LoadingException e11) {
            e = e11;
            if (f43127h != 2) {
            }
            Logger.w(f43121a, "Install module failed.", e);
        } catch (NullPointerException e12) {
            e = e12;
            if (f43127h != 2) {
            }
            Logger.w(f43121a, "Install module failed.", e);
        }
    }

    public static DynamicModule load(Context context, VersionPolicy versionPolicy, String str) throws LoadingException {
        byte b7 = 0;
        if (context == null || versionPolicy == null || str == null || str.length() == 0 || str.length() > 256) {
            throw new LoadingException("Null param, please check it.", b7);
        }
        try {
            try {
                Bundle moduleInfo = versionPolicy.getModuleInfo(context, str);
                if (moduleInfo.getInt(b.f43167j) <= 0) {
                    if (moduleInfo.getInt(b.f43168k) <= 0) {
                        throw new LoadingException("Query remote version and local version failed.", b7);
                    }
                    Logger.i(f43121a, "Remote version is invalid, use local context.");
                    return new DynamicModule(context.getApplicationContext());
                }
                try {
                    return a(context, str, moduleInfo);
                } catch (LoadingException e7) {
                    Logger.w(f43121a, "Failed to load remote module.", e7);
                    if (getLocalVersion(context, str) <= 0) {
                        return null;
                    }
                    Logger.d(f43121a, "Local module version is valid, use local fallback.");
                    return new DynamicModule(context.getApplicationContext());
                }
            } catch (LoadingException e8) {
                throw e8;
            }
        } catch (Exception e9) {
            Logger.e(f43121a, "Other exception:".concat(String.valueOf(e9)));
            throw new LoadingException("Load failed.", b7);
        }
    }

    public final Context getModuleContext() {
        return this.f43130g;
    }

    private static Bundle a(Context context, String str) throws a, LoadingException {
        byte b7 = 0;
        try {
            Bundle bundleD = d(context, str);
            String string = bundleD.getString(b.f43173p);
            if (TextUtils.isEmpty(string) || !new File(string).exists()) {
                Logger.w(f43121a, "The loader_path:" + string + " is not available.");
                throw new LoadingException("The loader_path in queryBundle is empty or not exist.", b7);
            }
            Logger.i(f43121a, "Query HMS module:" + str + " info success.");
            return bundleD;
        } catch (LoadingException e7) {
            throw e7;
        } catch (Exception unused) {
            throw new a("failed to get :" + str + " info.", b7);
        }
    }

    private static IDynamicInstall b(Context context) throws LoadingException {
        try {
            return (IDynamicInstall) context.getClassLoader().loadClass(b.f43163f).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e7) {
            throw new LoadingException("getLocalLoaderFallback: failed to instantiate dynamic loader: " + e7.getMessage(), (byte) 0);
        }
    }

    private static DynamicModule a(Context context, String str, Bundle bundle) throws LoadingException {
        Boolean bool;
        IDynamicLoader iDynamicLoader;
        byte b7 = 0;
        try {
            synchronized (DynamicModule.class) {
                HashMap<String, Boolean> map = f43124d.get();
                Objects.requireNonNull(map);
                bool = map.get(str);
                HashMap<String, IDynamicLoader> map2 = f43126f.get();
                Objects.requireNonNull(map2);
                iDynamicLoader = map2.get(str);
            }
            if (bool == null || iDynamicLoader == null) {
                throw new LoadingException("The loader for " + str + " was not prepared.", b7);
            }
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            Context contextA = a(context, str, bundle, iDynamicLoader);
            if (contextA != null) {
                return new DynamicModule(contextA);
            }
            throw new LoadingException("Failed to get remote module context: null", b7);
        } catch (LoadingException e7) {
            throw e7;
        } catch (Exception unused) {
            throw new LoadingException("Load Module Error.", b7);
        }
    }

    private static IDynamicInstall a(Context context) throws LoadingException {
        int i7;
        int localVersion;
        String string = null;
        byte b7 = 0;
        try {
            Bundle bundleA = a(context, b.f43161d);
            string = bundleA.getString(b.f43173p);
            i7 = bundleA.getInt(b.f43172o);
        } catch (Exception e7) {
            Logger.w(f43121a, "Cannot get remote HMS dynamicLoader.", e7);
            i7 = 0;
        }
        try {
            localVersion = getLocalVersion(context, b.f43161d);
        } catch (Exception e8) {
            Logger.w(f43121a, "Cannot find local dynamicLoader fallback.", e8);
            localVersion = 0;
        }
        String str = f43121a;
        Logger.i(str, "DynamicLoader remoteHMSVersion:" + i7 + ", hmsLoaderPath:" + string + ", localLoaderVersion:" + localVersion);
        int i8 = i7 > localVersion ? i7 : localVersion;
        if (i8 > 10009300) {
            if (i7 > localVersion) {
                Logger.i(str, "Choose hms dynamicLoader: ".concat(String.valueOf(string)));
                f43127h = 1;
                return a(string);
            }
            Logger.i(str, "Choose local dynamicLoader fallback: ");
            f43127h = 2;
            return b(context);
        }
        Logger.w(str, "The current version:" + i8 + " is too low.");
        throw new LoadingException("The loader version:" + i8 + " is too low to support HFF.", b7);
    }

    private static IDynamicInstall a(String str) throws LoadingException {
        byte b7 = 0;
        if (str != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return IDynamicInstall.Stub.asInterface((IBinder) new com.huawei.hms.feature.dynamic.a.a(str, ClassLoader.getSystemClassLoader()).loadClass(b.f43163f).getConstructor(new Class[0]).newInstance(new Object[0]));
                }
            } catch (ClassNotFoundException e7) {
                e = e7;
                throw new LoadingException("getHMSDynamicInstaller: failed to instantiate dynamic loader:" + e.getMessage(), b7);
            } catch (IllegalAccessException e8) {
                e = e8;
                throw new LoadingException("getHMSDynamicInstaller: failed to instantiate dynamic loader:" + e.getMessage(), b7);
            } catch (InstantiationException e9) {
                e = e9;
                throw new LoadingException("getHMSDynamicInstaller: failed to instantiate dynamic loader:" + e.getMessage(), b7);
            } catch (NoSuchMethodException e10) {
                e = e10;
                throw new LoadingException("getHMSDynamicInstaller: failed to instantiate dynamic loader:" + e.getMessage(), b7);
            } catch (InvocationTargetException e11) {
                e = e11;
                throw new LoadingException("getHMSDynamicInstaller: failed to instantiate dynamic loader:" + e.getMessage(), b7);
            }
        }
        throw new LoadingException("Failed to get dynamicLoader path.", b7);
    }

    private static void a(String str, ClassLoader classLoader) throws LoadingException {
        byte b7 = 0;
        try {
            f43126f.set(new HashMap<String, IDynamicLoader>(str, (IBinder) classLoader.loadClass(b.f43162e).getConstructor(new Class[0]).newInstance(new Object[0])) { // from class: com.huawei.hms.feature.dynamic.DynamicModule.3

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ String f43134a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ IBinder f43135b;

                {
                    this.f43134a = str;
                    this.f43135b = iBinder;
                    put(str, IDynamicLoader.Stub.asInterface(iBinder));
                }
            });
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e7) {
            throw new LoadingException("Failed to get loader interface:" + e7.getMessage(), b7);
        }
    }
}
