package net.easyconn.carman.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.internal.ViewUtils;

/* JADX INFO: loaded from: classes8.dex */
public class TranslucentStatusUtil {
    @SuppressLint({"RestrictedApi"})
    public static void applyStatusBarMargin(@Nullable final View view, final int i7) {
        if (view == null) {
            return;
        }
        ViewUtils.doOnApplyWindowInsets(view, new ViewUtils.OnApplyWindowInsetsListener() { // from class: net.easyconn.carman.utils.k1
            @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat, ViewUtils.RelativePadding relativePadding) {
                return TranslucentStatusUtil.lambda$applyStatusBarMargin$2(view, i7, view2, windowInsetsCompat, relativePadding);
            }
        });
    }

    @SuppressLint({"RestrictedApi"})
    public static void applyStatusBarPadding(@Nullable final View view) {
        if (view == null) {
            return;
        }
        ViewUtils.doOnApplyWindowInsets(view, new ViewUtils.OnApplyWindowInsetsListener() { // from class: net.easyconn.carman.utils.j1
            @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat, ViewUtils.RelativePadding relativePadding) {
                return TranslucentStatusUtil.lambda$applyStatusBarPadding$0(view, view2, windowInsetsCompat, relativePadding);
            }
        });
    }

    @SuppressLint({"RestrictedApi"})
    public static void cancelApplyStatusBarMargin(@Nullable final View view) {
        if (view == null) {
            return;
        }
        ViewUtils.doOnApplyWindowInsets(view, new ViewUtils.OnApplyWindowInsetsListener() { // from class: net.easyconn.carman.utils.i1
            @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat, ViewUtils.RelativePadding relativePadding) {
                return TranslucentStatusUtil.lambda$cancelApplyStatusBarMargin$3(view, view2, windowInsetsCompat, relativePadding);
            }
        });
    }

    @SuppressLint({"RestrictedApi"})
    public static void cancelApplyStatusBarPadding(@Nullable final View view) {
        if (view == null) {
            return;
        }
        ViewUtils.doOnApplyWindowInsets(view, new ViewUtils.OnApplyWindowInsetsListener() { // from class: net.easyconn.carman.utils.l1
            @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat, ViewUtils.RelativePadding relativePadding) {
                return TranslucentStatusUtil.lambda$cancelApplyStatusBarPadding$1(view, view2, windowInsetsCompat, relativePadding);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ WindowInsetsCompat lambda$applyStatusBarMargin$2(View view, int i7, View view2, WindowInsetsCompat windowInsetsCompat, ViewUtils.RelativePadding relativePadding) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.statusBars());
        ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = Math.abs(insets.bottom - insets.f1472top) + i7;
        return windowInsetsCompat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ WindowInsetsCompat lambda$applyStatusBarPadding$0(View view, View view2, WindowInsetsCompat windowInsetsCompat, ViewUtils.RelativePadding relativePadding) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.statusBars());
        relativePadding.f42849top += Math.abs(insets.bottom - insets.f1472top);
        relativePadding.applyToView(view);
        return windowInsetsCompat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ WindowInsetsCompat lambda$cancelApplyStatusBarMargin$3(View view, View view2, WindowInsetsCompat windowInsetsCompat, ViewUtils.RelativePadding relativePadding) {
        ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = 0;
        return windowInsetsCompat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ WindowInsetsCompat lambda$cancelApplyStatusBarPadding$1(View view, View view2, WindowInsetsCompat windowInsetsCompat, ViewUtils.RelativePadding relativePadding) {
        relativePadding.f42849top = 0;
        relativePadding.applyToView(view);
        return windowInsetsCompat;
    }

    public static void setColor(@NonNull Window window, @ColorInt int i7) {
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(67108864);
        window.clearFlags(134217728);
        window.getDecorView().setSystemUiVisibility(256);
        window.setStatusBarColor(i7);
        setTextDark(window, true);
    }

    private static void setTextDark(Window window, boolean z6) {
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        if (z6) {
            decorView.setSystemUiVisibility(systemUiVisibility | 8192);
        } else {
            decorView.setSystemUiVisibility(systemUiVisibility & (-8193));
        }
    }

    public static void setTransparent(@NonNull Window window) {
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(67108864);
        window.clearFlags(134217728);
        window.getDecorView().setSystemUiVisibility(1280);
        window.setStatusBarColor(0);
    }

    public static void setTextDark(Context context, boolean z6) {
        if (context instanceof Activity) {
            setTextDark(((Activity) context).getWindow(), z6);
        }
    }

    public static void setTransparent(Context context) {
        if (context instanceof Activity) {
            setTransparent(((Activity) context).getWindow());
        }
    }

    public static void setColor(Context context, @ColorInt int i7) {
        if (context instanceof Activity) {
            setColor(((Activity) context).getWindow(), i7);
        }
    }
}
