package com.carbit.carbox.CBCore.x;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.view.WindowManager;
import android.widget.TextView;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.material.badge.BadgeDrawable;
import i.c;
import i.d;

/* JADX INFO: loaded from: classes.dex */
public class llliI {

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static volatile llliI f872O8;

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public WindowManager f873O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public TextView f874Ooo;

    private llliI() {
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m727O8oO888(Context context, String str, int i7) {
        String str2;
        LlLLL.m693O8oO888("ProjectionFloatWindowUt", "checkAddFloatView: " + str + " ,index=" + i7 + " ,context=" + context);
        if (m728Ooo()) {
            str2 = "checkAddFloatView: isFloatViewShowing,return ";
        } else {
            if (C1.m744Ooo(context)) {
                try {
                    TextView textView = new TextView(context);
                    this.f874Ooo = textView;
                    textView.setLayerType(1, null);
                    this.f874Ooo.setBackgroundColor(Color.argb(1, 0, 0, 0));
                    Context applicationContext = context.getApplicationContext();
                    LlLLL.m693O8oO888("ProjectionFloatWindowUt", "checkAddFloatView: appContext=" + context);
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                    int i8 = Build.VERSION.SDK_INT;
                    if (i8 >= 26) {
                        layoutParams.type = 2038;
                    } else {
                        layoutParams.type = PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT;
                    }
                    layoutParams.format = 1;
                    layoutParams.flags = 1848;
                    layoutParams.alpha = 0.8f;
                    layoutParams.gravity = BadgeDrawable.TOP_END;
                    layoutParams.width = 2;
                    layoutParams.height = 2;
                    if (i8 >= 29) {
                        d.a();
                        layoutParams.token = c.a("ProjectionFloatWindow_" + str + "_" + i7);
                    }
                    m726O8oO888(applicationContext).addView(this.f874Ooo, layoutParams);
                    this.f874Ooo.isHardwareAccelerated();
                    return;
                } catch (Exception e7) {
                    e7.printStackTrace();
                    return;
                }
            }
            str2 = "checkAddFloatView: not hasSystemAlertWindowPermission,return ";
        }
        LlLLL.Oo0("ProjectionFloatWindowUt", str2);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public boolean m728Ooo() {
        return this.f874Ooo != null;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static llliI m725O8oO888() {
        if (f872O8 == null) {
            synchronized (llliI.class) {
                try {
                    if (f872O8 == null) {
                        f872O8 = new llliI();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f872O8;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final WindowManager m726O8oO888(Context context) {
        if (this.f873O8oO888 == null) {
            this.f873O8oO888 = (WindowManager) context.getSystemService("window");
        }
        return this.f873O8oO888;
    }
}
