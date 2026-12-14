package net.easyconn.carman.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.material.internal.ViewUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0016\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012J\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0016\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0010\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0016\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000fJ\u0016\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u0012J\u000e\u0010!\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\"\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lnet/easyconn/carman/utils/SystemWindowManager;", "", "()V", "TAG", "", "activityMap", "", "Landroid/app/Activity;", "Landroidx/core/view/WindowInsetsControllerCompat;", "applyInit", "", EasyDriveProp.ACTIVITY, "Landroidx/appcompat/app/AppCompatActivity;", "applyMapbox", ToastUtils.MODE.DARK, "", "applyNavigationBarBackground", "color", "", "applyNavigationBarIconTheme", "applyNavigationBarMargin", "insetsView", "Landroid/view/View;", "applyStateBarTextColor", "applyStatusBarIconTheme", "applyStatusBarMargin", "applyStatusBarTopMargin", "applyWindowBackground", "context", "Landroid/content/Context;", "useColorBg", "applyWindowBackgroundColor", "resId", "onActivityCreate", "onActivityDestroy", "module_common_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SystemWindowManager {

    @NotNull
    private static final String TAG = "SystemWindowManager";

    @NotNull
    public static final SystemWindowManager INSTANCE = new SystemWindowManager();

    @NotNull
    private static final Map<Activity, WindowInsetsControllerCompat> activityMap = new LinkedHashMap();

    private SystemWindowManager() {
    }

    private final void applyInit(AppCompatActivity activity) {
        WindowCompat.setDecorFitsSystemWindows(activity.getWindow(), true);
        activity.getWindow().setStatusBarColor(0);
        applyStatusBarIconTheme(activity, !Config.isCfMOTO());
        applyNavigationBarBackground(activity);
        applyNavigationBarIconTheme(activity, !Config.isCfMOTO());
        applyStateBarTextColor(activity, !Config.isCfMOTO());
    }

    private final void applyNavigationBarIconTheme(AppCompatActivity activity, boolean dark) {
        WindowInsetsControllerCompat windowInsetsControllerCompat = activityMap.get(activity);
        if (windowInsetsControllerCompat == null) {
            return;
        }
        windowInsetsControllerCompat.setAppearanceLightNavigationBars(!dark);
    }

    private final void applyStatusBarIconTheme(AppCompatActivity activity, boolean dark) {
        L.w(TAG, "applyStatusBarIconTheme dark =  " + dark);
        WindowInsetsControllerCompat windowInsetsControllerCompat = activityMap.get(activity);
        if (windowInsetsControllerCompat == null) {
            return;
        }
        windowInsetsControllerCompat.setAppearanceLightStatusBars(!dark);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat applyStatusBarTopMargin$lambda$1(View view, WindowInsetsCompat windowInsetsCompat, ViewUtils.RelativePadding relativePadding) {
        Insets insets;
        if (windowInsetsCompat != null && (insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.statusBars())) != null) {
            int iAbs = Math.abs(insets.bottom - insets.f1472top);
            ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
            Intrinsics.h(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = iAbs;
        }
        Intrinsics.g(windowInsetsCompat);
        return windowInsetsCompat;
    }

    public final void applyMapbox(@NotNull AppCompatActivity activity, boolean dark) {
        Intrinsics.j(activity, "activity");
        if (Config.isSdk()) {
            applyStatusBarIconTheme(activity, false);
        } else {
            applyStatusBarIconTheme(activity, dark);
        }
        applyNavigationBarIconTheme(activity, dark);
    }

    public final void applyNavigationBarBackground(@NotNull AppCompatActivity activity) {
        Intrinsics.j(activity, "activity");
        activity.getWindow().setNavigationBarColor(activity.getColor(net.easyconn.carman.theme.dark.R.color.c_dock));
    }

    @SuppressLint({"RestrictedApi"})
    public final void applyNavigationBarMargin(@NotNull View insetsView) {
        Intrinsics.j(insetsView, "insetsView");
        ViewUtils.doOnApplyWindowInsets(insetsView, new ViewUtils.OnApplyWindowInsetsListener() { // from class: net.easyconn.carman.utils.SystemWindowManager.applyNavigationBarMargin.1
            @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
            @NotNull
            public WindowInsetsCompat onApplyWindowInsets(@Nullable View view, @Nullable WindowInsetsCompat windowInsetsCompat, @Nullable ViewUtils.RelativePadding initialPadding) {
                Insets insets;
                if (windowInsetsCompat != null && (insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars())) != null) {
                    int iAbs = Math.abs(insets.bottom + insets.f1472top);
                    ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
                    Intrinsics.h(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = iAbs;
                }
                Intrinsics.g(windowInsetsCompat);
                return windowInsetsCompat;
            }
        });
    }

    public final void applyStateBarTextColor(@NotNull AppCompatActivity activity, boolean dark) {
        Intrinsics.j(activity, "activity");
        L.w(TAG, "applyStateBarTextColor");
        if (dark) {
            activity.getWindow().getDecorView().setSystemUiVisibility(0);
        } else {
            activity.getWindow().getDecorView().setSystemUiVisibility(8192);
        }
    }

    @SuppressLint({"RestrictedApi"})
    public final void applyStatusBarMargin(@NotNull View insetsView) {
        Intrinsics.j(insetsView, "insetsView");
        ViewUtils.doOnApplyWindowInsets(insetsView, new ViewUtils.OnApplyWindowInsetsListener() { // from class: net.easyconn.carman.utils.SystemWindowManager.applyStatusBarMargin.1
            @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
            @NotNull
            public WindowInsetsCompat onApplyWindowInsets(@Nullable View view, @Nullable WindowInsetsCompat windowInsetsCompat, @Nullable ViewUtils.RelativePadding initialPadding) {
                Insets insets;
                if (windowInsetsCompat != null && (insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.statusBars())) != null) {
                    int iAbs = Math.abs(insets.bottom - insets.f1472top);
                    if (initialPadding != null) {
                        initialPadding.f42849top += iAbs;
                        initialPadding.applyToView(view);
                    }
                }
                Intrinsics.g(windowInsetsCompat);
                return windowInsetsCompat;
            }
        });
    }

    @SuppressLint({"RestrictedApi"})
    public final void applyStatusBarTopMargin(@NotNull View insetsView) {
        Intrinsics.j(insetsView, "insetsView");
        ViewUtils.doOnApplyWindowInsets(insetsView, new ViewUtils.OnApplyWindowInsetsListener() { // from class: net.easyconn.carman.utils.h1
            @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat, ViewUtils.RelativePadding relativePadding) {
                return SystemWindowManager.applyStatusBarTopMargin$lambda$1(view, windowInsetsCompat, relativePadding);
            }
        });
    }

    public final void applyWindowBackground(@NotNull Context context, boolean useColorBg) {
        Intrinsics.j(context, "context");
        L.ps(TAG, "applyWindowBackground useColorBg = " + useColorBg);
        if ((context instanceof AppCompatActivity) && useColorBg) {
            ((AppCompatActivity) context).getWindow().setBackgroundDrawableResource(net.easyconn.carman.theme.dark.R.color.c_dock);
        }
    }

    public final void applyWindowBackgroundColor(@NotNull Context context, int resId) {
        Intrinsics.j(context, "context");
        L.ps(TAG, "applyWindowBackgroundColor resId = " + resId);
        if (context instanceof AppCompatActivity) {
            ((AppCompatActivity) context).getWindow().setBackgroundDrawableResource(resId);
        }
    }

    public final void onActivityCreate(@NotNull AppCompatActivity activity) {
        Intrinsics.j(activity, "activity");
        Map<Activity, WindowInsetsControllerCompat> map = activityMap;
        if (map.get(activity) != null) {
            L.w(TAG, "has activity return");
            return;
        }
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(activity.getWindow(), activity.getWindow().getDecorView());
        if (insetsController != null) {
            map.put(activity, insetsController);
            applyInit(activity);
        }
    }

    public final void onActivityDestroy(@NotNull AppCompatActivity activity) {
        Intrinsics.j(activity, "activity");
        activityMap.remove(activity);
    }

    public final void applyNavigationBarBackground(@NotNull AppCompatActivity activity, int color) {
        Intrinsics.j(activity, "activity");
        activity.getWindow().setNavigationBarColor(activity.getColor(color));
    }
}
