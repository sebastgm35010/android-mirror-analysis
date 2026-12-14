package com.google.android.libraries.navigation;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import com.google.android.libraries.navigation.environment.NavApiEnvironmentManager;
import com.google.android.libraries.navigation.internal.wf.bb;
import com.google.android.libraries.navigation.internal.wf.dy;
import com.google.android.libraries.navigation.internal.wf.ei;
import com.google.android.libraries.navigation.internal.wf.fv;
import com.google.android.libraries.navigation.internal.wf.gi;

/* JADX INFO: loaded from: classes4.dex */
public final class NavigationApi {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ForegroundServiceManager f5589b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final gi f5588a = new gi(bb.f38292d, com.google.android.libraries.navigation.internal.uv.c.f37796a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f5590c = false;

    public @interface ErrorCode {
        public static final int LOCATION_PERMISSION_MISSING = 4;
        public static final int NETWORK_ERROR = 3;
        public static final int NOT_AUTHORIZED = 1;
        public static final int TERMS_NOT_ACCEPTED = 2;
    }

    public interface NavigatorListener {
        void onError(@ErrorCode int i7);

        void onNavigatorReady(Navigator navigator);
    }

    public interface OnTermsResponseListener {
        void onTermsResponse(boolean z6);
    }

    private NavigationApi() {
    }

    public static boolean areTermsAccepted(Application application) {
        try {
            com.google.android.libraries.navigation.internal.aad.t.c(application, "The application provided is null.");
            com.google.android.libraries.navigation.environment.ak orCreate = NavApiEnvironmentManager.getOrCreate(application);
            orCreate.bk().a(com.google.android.libraries.navigation.internal.ys.p.Ce);
            return orCreate.v().d();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public static synchronized void clearForegroundServiceManager() {
        try {
            try {
                ForegroundServiceManager foregroundServiceManager = f5589b;
                if (foregroundServiceManager != null) {
                    foregroundServiceManager.f5586a.a(null);
                    foregroundServiceManager.f5586a.b(null);
                }
                f5590c = false;
                f5589b = null;
            } catch (Throwable th) {
                throw th;
            }
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    public static synchronized ForegroundServiceManager getForegroundServiceManager(Application application) {
        try {
            try {
                if (!f5590c || f5589b == null) {
                    initForegroundServiceManagerProvider(application, null, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
        return f5589b;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:7:0x0006
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:143)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String getNavSDKVersion() {
        /*
            java.lang.String r0 = "6.0.2"
            return r0
        L3:
            r0 = move-exception
            goto L6
        L5:
            r0 = move-exception
        L6:
            com.google.android.libraries.navigation.environment.b.c(r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.NavigationApi.getNavSDKVersion():java.lang.String");
    }

    public static void getNavigator(Activity activity, NavigatorListener navigatorListener) {
        try {
            getNavigator(activity, navigatorListener, TermsAndConditionsCheckOption.ENABLED);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public static void getNavigatorNoToS(Application application, NavigatorListener navigatorListener) {
        try {
            com.google.android.libraries.navigation.internal.aad.t.c(application, "The application provided is null.");
            com.google.android.libraries.navigation.environment.ak orCreate = NavApiEnvironmentManager.getOrCreate(application);
            ei.a().b(orCreate, dy.a(orCreate, f5588a), navigatorListener, TermsAndConditionsCheckOption.SKIPPED);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public static RoadSnappedLocationProvider getRoadSnappedLocationProvider(Application application) {
        try {
            com.google.android.libraries.navigation.internal.aad.t.c(application, "The application provided is null.");
            com.google.android.libraries.navigation.environment.ak orCreate = NavApiEnvironmentManager.getOrCreate(application);
            orCreate.bk().a(com.google.android.libraries.navigation.internal.ys.p.Ck);
            if (!ei.a().g()) {
                return null;
            }
            com.google.android.libraries.navigation.internal.ra.c cVarA = com.google.android.libraries.navigation.internal.ra.e.a();
            return new fv(new com.google.android.libraries.navigation.internal.uy.d(cVarA.B(), (com.google.android.libraries.navigation.internal.uy.a) ((com.google.android.libraries.navigation.environment.l) cVarA).Z.a()), orCreate.r(), orCreate.bg(), orCreate.Q());
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public static NavigationTransactionRecorder getTransactionRecorder(Application application) {
        try {
            com.google.android.libraries.navigation.internal.aad.t.c(application, "The application provided is null.");
            com.google.android.libraries.navigation.environment.ak orCreate = NavApiEnvironmentManager.getOrCreate(application);
            orCreate.bk().a(com.google.android.libraries.navigation.internal.ys.p.Cl);
            if (ei.a().g()) {
                return new NavigationTransactionRecorder(orCreate.am(), orCreate.bc(), orCreate.B(), orCreate.F(), orCreate.bk(), orCreate.bn(), orCreate.Q());
            }
            return null;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public static synchronized void initForegroundServiceManagerMessageAndIntent(Application application, Integer num, String str, Intent intent) {
        try {
            com.google.android.libraries.navigation.internal.aad.t.b(!f5590c, "ForegroundServiceManager has already been initialized");
            com.google.android.libraries.navigation.internal.aad.t.c(application, "The application provided is null.");
            f5589b = new ForegroundServiceManager(NavApiEnvironmentManager.getOrCreate(application), num, str, intent, null);
            getNavigator(application, new h(intent));
            f5590c = true;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public static synchronized void initForegroundServiceManagerProvider(Application application, Integer num, NotificationContentProvider notificationContentProvider) {
        try {
            com.google.android.libraries.navigation.internal.aad.t.b(!f5590c, "ForegroundServiceManager has already been initialized");
            com.google.android.libraries.navigation.internal.aad.t.c(application, "The application provided is null.");
            f5589b = new ForegroundServiceManager(NavApiEnvironmentManager.getOrCreate(application), num, null, null, notificationContentProvider);
            f5590c = true;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public static void resetTermsAccepted(Application application) {
        try {
            com.google.android.libraries.navigation.internal.aad.t.c(application, "The application provided is null.");
            com.google.android.libraries.navigation.internal.aad.t.b(!ei.a().f(), "Navigator has not been fetched.");
            com.google.android.libraries.navigation.environment.ak orCreate = NavApiEnvironmentManager.getOrCreate(application);
            orCreate.bk().a(com.google.android.libraries.navigation.internal.ys.p.aI);
            com.google.android.libraries.navigation.internal.gf.a aVarV = orCreate.v();
            com.google.android.libraries.navigation.internal.wg.f.b(((com.google.android.libraries.navigation.internal.wg.f) aVarV).f38655b.a());
            ((com.google.android.libraries.navigation.internal.wg.f) aVarV).f38658e.set(false);
            ((com.google.android.libraries.navigation.internal.wg.f) aVarV).f38657d.d(null);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public static void setAbnormalTerminationReportingEnabled(boolean z6) {
        try {
            NavApiEnvironmentManager.f5749a = z6;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public static void showTermsAndConditionsDialog(Activity activity, String str, OnTermsResponseListener onTermsResponseListener) {
        try {
            showTermsAndConditionsDialog(activity, str, null, null, onTermsResponseListener, TermsAndConditionsCheckOption.ENABLED);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public static void getNavigator(Activity activity, NavigatorListener navigatorListener, TermsAndConditionsCheckOption termsAndConditionsCheckOption) {
        try {
            com.google.android.libraries.navigation.internal.aad.t.c(activity, "The activity provided is null.");
            com.google.android.libraries.navigation.environment.ak orCreate = NavApiEnvironmentManager.getOrCreate(activity.getApplication());
            ei.a().b(orCreate, new dy(activity, orCreate, f5588a, new com.google.android.libraries.navigation.internal.wg.b(orCreate.y(), orCreate.F()), orCreate.aV(), orCreate.bk()), navigatorListener, termsAndConditionsCheckOption);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public static void showTermsAndConditionsDialog(Activity activity, String str, String str2, OnTermsResponseListener onTermsResponseListener) {
        try {
            showTermsAndConditionsDialog(activity, str, str2, null, onTermsResponseListener, TermsAndConditionsCheckOption.ENABLED);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public static void showTermsAndConditionsDialog(Activity activity, String str, String str2, TermsAndConditionsUIParams termsAndConditionsUIParams, OnTermsResponseListener onTermsResponseListener, TermsAndConditionsCheckOption termsAndConditionsCheckOption) {
        try {
            com.google.android.libraries.navigation.internal.aad.t.c(activity, "The activity provided is null.");
            com.google.android.libraries.navigation.environment.ak orCreate = NavApiEnvironmentManager.getOrCreate(activity.getApplication());
            orCreate.bk().a(com.google.android.libraries.navigation.internal.ys.p.aJ);
            f5588a.a(activity, orCreate.bk(), orCreate.v(), orCreate.bn(), str, str2, termsAndConditionsUIParams, onTermsResponseListener, termsAndConditionsCheckOption);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public static void getNavigator(Application application, NavigatorListener navigatorListener) {
        try {
            com.google.android.libraries.navigation.internal.aad.t.c(application, "The application provided is null.");
            com.google.android.libraries.navigation.environment.ak orCreate = NavApiEnvironmentManager.getOrCreate(application);
            ei.a().b(orCreate, dy.a(orCreate, f5588a), navigatorListener, TermsAndConditionsCheckOption.ENABLED);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
