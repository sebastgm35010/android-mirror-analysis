package com.mapbox.common;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.system.ErrnoException;
import android.system.Os;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.startup.Initializer;
import com.mapbox.common.core.module.CommonSingletonModuleProvider;
import com.mapbox.maps.MapboxConstants;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\t0\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u0010\u000f\u001a\u00020\rH\u0002¨\u0006\u0011"}, d2 = {"Lcom/mapbox/common/CoreInitializer;", "Landroidx/startup/Initializer;", "Lcom/mapbox/common/MapboxSDKCommon;", "()V", "create", "context", "Landroid/content/Context;", "dependencies", "", "Ljava/lang/Class;", "initializeTelemetryService", "", "isMapboxNativeTestApp", "", "setupSqlite", "shouldSkipInitialization", "Companion", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CoreInitializer implements Initializer<MapboxSDKCommon> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String SQLITE_TMPDIR_VAR_NAME = "SQLITE_TMPDIR";

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0007J\b\u0010\u0007\u001a\u00020\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mapbox/common/CoreInitializer$Companion;", "", "()V", "SQLITE_TMPDIR_VAR_NAME", "", "createSystemInformation", "Lcom/mapbox/common/SystemInformation;", "isEmulator", "", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0037  */
        /* JADX WARN: Code duplicated, block: B:12:0x0046  */
        /* JADX WARN: Code duplicated, block: B:14:0x0051  */
        /* JADX WARN: Code duplicated, block: B:16:0x0060  */
        /* JADX WARN: Code duplicated, block: B:18:0x006b  */
        /* JADX WARN: Code duplicated, block: B:20:0x0076  */
        /* JADX WARN: Code duplicated, block: B:22:0x0085  */
        /* JADX WARN: Code duplicated, block: B:24:0x0094  */
        /* JADX WARN: Code duplicated, block: B:26:0x009d  */
        /* JADX WARN: Code duplicated, block: B:28:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:30:0x00b3  */
        /* JADX WARN: Code duplicated, block: B:32:0x00be  */
        /* JADX WARN: Code duplicated, block: B:34:0x00c9  */
        /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:6:0x001f  */
        /* JADX WARN: Code duplicated, block: B:8:0x002c  */
        private final boolean isEmulator() {
            String FINGERPRINT;
            String HARDWARE;
            String MODEL;
            String MANUFACTURER;
            String PRODUCT;
            String BRAND = Build.BRAND;
            Intrinsics.i(BRAND, "BRAND");
            if (kotlin.text.m.I(BRAND, "generic", false, 2, null)) {
                String DEVICE = Build.DEVICE;
                Intrinsics.i(DEVICE, "DEVICE");
                if (!kotlin.text.m.I(DEVICE, "generic", false, 2, null)) {
                    FINGERPRINT = Build.FINGERPRINT;
                    Intrinsics.i(FINGERPRINT, "FINGERPRINT");
                    if (!kotlin.text.m.I(FINGERPRINT, "generic", false, 2, null)) {
                        Intrinsics.i(FINGERPRINT, "FINGERPRINT");
                        if (!kotlin.text.m.I(FINGERPRINT, "unknown", false, 2, null)) {
                            HARDWARE = Build.HARDWARE;
                            Intrinsics.i(HARDWARE, "HARDWARE");
                            if (!StringsKt__StringsKt.N(HARDWARE, "goldfish", false, 2, null)) {
                                Intrinsics.i(HARDWARE, "HARDWARE");
                                if (!StringsKt__StringsKt.N(HARDWARE, "ranchu", false, 2, null)) {
                                    MODEL = Build.MODEL;
                                    Intrinsics.i(MODEL, "MODEL");
                                    if (!StringsKt__StringsKt.N(MODEL, "google_sdk", false, 2, null)) {
                                        Intrinsics.i(MODEL, "MODEL");
                                        if (!StringsKt__StringsKt.N(MODEL, "Emulator", false, 2, null)) {
                                            Intrinsics.i(MODEL, "MODEL");
                                            if (!StringsKt__StringsKt.N(MODEL, "Android SDK built for x86", false, 2, null)) {
                                                MANUFACTURER = Build.MANUFACTURER;
                                                Intrinsics.i(MANUFACTURER, "MANUFACTURER");
                                                if (!StringsKt__StringsKt.N(MANUFACTURER, "Genymotion", false, 2, null)) {
                                                    PRODUCT = Build.PRODUCT;
                                                    Intrinsics.i(PRODUCT, "PRODUCT");
                                                    if (!StringsKt__StringsKt.N(PRODUCT, "sdk_google", false, 2, null)) {
                                                        Intrinsics.i(PRODUCT, "PRODUCT");
                                                        if (!StringsKt__StringsKt.N(PRODUCT, "google_sdk", false, 2, null)) {
                                                            Intrinsics.i(PRODUCT, "PRODUCT");
                                                            if (!StringsKt__StringsKt.N(PRODUCT, com.umeng.ccg.a.f46637u, false, 2, null)) {
                                                                Intrinsics.i(PRODUCT, "PRODUCT");
                                                                if (!StringsKt__StringsKt.N(PRODUCT, "sdk_x86", false, 2, null)) {
                                                                    Intrinsics.i(PRODUCT, "PRODUCT");
                                                                    if (!StringsKt__StringsKt.N(PRODUCT, "vbox86p", false, 2, null)) {
                                                                        Intrinsics.i(PRODUCT, "PRODUCT");
                                                                        if (!StringsKt__StringsKt.N(PRODUCT, "emulator", false, 2, null)) {
                                                                            Intrinsics.i(PRODUCT, "PRODUCT");
                                                                            if (StringsKt__StringsKt.N(PRODUCT, "simulator", false, 2, null)) {
                                                                                return false;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                FINGERPRINT = Build.FINGERPRINT;
                Intrinsics.i(FINGERPRINT, "FINGERPRINT");
                if (!kotlin.text.m.I(FINGERPRINT, "generic", false, 2, null)) {
                    Intrinsics.i(FINGERPRINT, "FINGERPRINT");
                    if (!kotlin.text.m.I(FINGERPRINT, "unknown", false, 2, null)) {
                        HARDWARE = Build.HARDWARE;
                        Intrinsics.i(HARDWARE, "HARDWARE");
                        if (!StringsKt__StringsKt.N(HARDWARE, "goldfish", false, 2, null)) {
                            Intrinsics.i(HARDWARE, "HARDWARE");
                            if (!StringsKt__StringsKt.N(HARDWARE, "ranchu", false, 2, null)) {
                                MODEL = Build.MODEL;
                                Intrinsics.i(MODEL, "MODEL");
                                if (!StringsKt__StringsKt.N(MODEL, "google_sdk", false, 2, null)) {
                                    Intrinsics.i(MODEL, "MODEL");
                                    if (!StringsKt__StringsKt.N(MODEL, "Emulator", false, 2, null)) {
                                        Intrinsics.i(MODEL, "MODEL");
                                        if (!StringsKt__StringsKt.N(MODEL, "Android SDK built for x86", false, 2, null)) {
                                            MANUFACTURER = Build.MANUFACTURER;
                                            Intrinsics.i(MANUFACTURER, "MANUFACTURER");
                                            if (!StringsKt__StringsKt.N(MANUFACTURER, "Genymotion", false, 2, null)) {
                                                PRODUCT = Build.PRODUCT;
                                                Intrinsics.i(PRODUCT, "PRODUCT");
                                                if (!StringsKt__StringsKt.N(PRODUCT, "sdk_google", false, 2, null)) {
                                                    Intrinsics.i(PRODUCT, "PRODUCT");
                                                    if (!StringsKt__StringsKt.N(PRODUCT, "google_sdk", false, 2, null)) {
                                                        Intrinsics.i(PRODUCT, "PRODUCT");
                                                        if (!StringsKt__StringsKt.N(PRODUCT, com.umeng.ccg.a.f46637u, false, 2, null)) {
                                                            Intrinsics.i(PRODUCT, "PRODUCT");
                                                            if (!StringsKt__StringsKt.N(PRODUCT, "sdk_x86", false, 2, null)) {
                                                                Intrinsics.i(PRODUCT, "PRODUCT");
                                                                if (!StringsKt__StringsKt.N(PRODUCT, "vbox86p", false, 2, null)) {
                                                                    Intrinsics.i(PRODUCT, "PRODUCT");
                                                                    if (!StringsKt__StringsKt.N(PRODUCT, "emulator", false, 2, null)) {
                                                                        Intrinsics.i(PRODUCT, "PRODUCT");
                                                                        if (StringsKt__StringsKt.N(PRODUCT, "simulator", false, 2, null)) {
                                                                            return false;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }

        @JvmStatic
        @NotNull
        public final SystemInformation createSystemInformation() {
            String str;
            String str2;
            String strValueOf;
            String str3;
            String absolutePath;
            String absolutePath2;
            PackageInfo packageInfo;
            Context context = MapboxSDKCommon.INSTANCE.getContext();
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0)) == null) {
                str = "unknown";
                str2 = str;
                strValueOf = str2;
            } else {
                String string = packageManager.getApplicationLabel(packageInfo.applicationInfo).toString();
                String str4 = packageInfo.versionName;
                if (str4 != null) {
                    Intrinsics.i(str4, "packageInfo.versionName");
                } else {
                    str4 = "";
                }
                str = string;
                strValueOf = String.valueOf(packageInfo.versionCode);
                str2 = str4;
            }
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            String str5 = (applicationInfo == null || (str3 = applicationInfo.packageName) == null) ? "unknown" : str3;
            String str6 = Build.DEVICE;
            if (str6 == null) {
                str6 = "";
            }
            String[] SUPPORTED_ABIS = Build.SUPPORTED_ABIS;
            Intrinsics.i(SUPPORTED_ABIS, "SUPPORTED_ABIS");
            String str7 = (String) ArraysKt___ArraysKt.K(SUPPORTED_ABIS);
            if (str7 == null) {
                str7 = "";
            }
            String str8 = Build.MODEL;
            String str9 = str6 + " (" + str7 + ((str8 == null || StringsKt__StringsKt.c0(str8)) ? "" : Intrinsics.s("; ", str8)) + ')';
            File filesDir = context.getFilesDir();
            String str10 = (filesDir == null || (absolutePath = filesDir.getAbsolutePath()) == null) ? "" : absolutePath;
            Resources resources = context.getResources();
            int identifier = resources != null ? resources.getIdentifier(MapboxConstants.MAPBOX_ACCESS_TOKEN_RESOURCE_NAME, TypedValues.Custom.S_STRING, str5) : 0;
            String string2 = identifier != 0 ? context.getResources().getString(identifier) : null;
            File cacheDir = context.getCacheDir();
            return new SystemInformation(Platform.ANDROID, AnalyticsConstants.SDK_TYPE, Build.VERSION.RELEASE.toString(), str, str5, str2, strValueOf, str9, str10, !isEmulator(), string2, (cacheDir == null || (absolutePath2 = cacheDir.getAbsolutePath()) == null) ? "" : absolutePath2);
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final SystemInformation createSystemInformation() {
        return INSTANCE.createSystemInformation();
    }

    private final void initializeTelemetryService() {
        try {
            if (shouldSkipInitialization()) {
                return;
            }
            String defaultMapboxAccessToken = INSTANCE.createSystemInformation().getDefaultMapboxAccessToken();
            if (defaultMapboxAccessToken != null) {
                TelemetryService orCreate = TelemetryService.getOrCreate(new EventsServerOptions(defaultMapboxAccessToken, "", null));
                Intrinsics.i(orCreate, "getOrCreate(options)");
                MapboxSDKCommon.INSTANCE.initTelemetryService$common_release(orCreate);
            } else {
                Log.info("Telemetry service not started, missing token", "telemetry");
            }
        } catch (Throwable th) {
            Log.info(Intrinsics.s("Telemetry service not started: ", th.getMessage()), "telemetry");
        }
    }

    private final boolean isMapboxNativeTestApp() {
        try {
            Context context = MapboxSDKCommon.INSTANCE.getContext();
            String packageName = context.getPackageName();
            if (!Intrinsics.e("com.mapbox.common.androidnativetest", packageName)) {
                return false;
            }
            ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(new ComponentName(packageName, "android.app.NativeActivity"), 128);
            Intrinsics.i(activityInfo, "packageManager.getActivi…T_META_DATA\n            )");
            Bundle bundle = activityInfo.metaData;
            return bundle.containsKey("android.app.lib_name") && Intrinsics.e("test-runner", bundle.getString("android.app.lib_name"));
        } catch (Throwable unused) {
            return false;
        }
    }

    private final void setupSqlite(Context context) throws ErrnoException {
        String str = Os.getenv(SQLITE_TMPDIR_VAR_NAME);
        if (str == null || StringsKt__StringsKt.c0(str)) {
            Os.setenv(SQLITE_TMPDIR_VAR_NAME, context.getCacheDir().getAbsolutePath(), true);
        }
    }

    private final boolean shouldSkipInitialization() {
        return isMapboxNativeTestApp() || !TelemetryUtils.getEventsCollectionState();
    }

    @Override // androidx.startup.Initializer
    @NotNull
    public List<Class<? extends Initializer<?>>> dependencies() {
        return kotlin.collections.f.k();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.startup.Initializer
    @NotNull
    public MapboxSDKCommon create(@NotNull Context context) throws ErrnoException {
        Intrinsics.j(context, "context");
        setupSqlite(context);
        MapboxSDKCommon mapboxSDKCommonInvoke = MapboxSDKCommon.INSTANCE.invoke(context);
        CommonSingletonModuleProvider.INSTANCE.getLoaderInstance().load(MapboxConstants.CORE_SHARED_LIBRARY_NAME);
        Log.info("Using Mapbox Common SDK v" + ((Object) Version.getCommonSDKVersionString()) + '(' + ((Object) Version.getCommonSDKRevisionString()) + ')', "common");
        initializeTelemetryService();
        return mapboxSDKCommonInvoke;
    }
}
