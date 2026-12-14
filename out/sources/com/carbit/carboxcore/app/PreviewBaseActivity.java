package com.carbit.carboxcore.app;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.carbit.carbox.CBCore.a0.ILil;
import com.carbit.carbox.CBCore.j0.IL1Iii;
import com.carbit.carbox.CBCore.x.I11L;
import com.carbit.carbox.CBCore.x.LlLLL;

/* JADX INFO: loaded from: classes.dex */
public abstract class PreviewBaseActivity extends Activity {
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static boolean m833O8oO888(Drawable drawable) {
        ILil.IiL<Boolean> iiL;
        if (!IL1Iii.f447O8oO888.m104O8oO888().isInstance(drawable) || (iiL = IL1Iii.f448Ooo) == null) {
            return false;
        }
        try {
            iiL.m121O8oO888(drawable, new Object[0]);
            return false;
        } catch (Throwable th) {
            LlLLL.m698Ooo("PreviewActivity", drawable + " is Bad background!", th);
            return true;
        }
    }

    public abstract String TAG();

    public final void showPreview(@NonNull I11L.IL1Iii iL1Iii) {
        I11L.IL1Iii.ILil iLil = iL1Iii.f849O8oO888;
        if (iLil.f852O8oO888) {
            return;
        }
        if (iLil.f854Ooo) {
            getWindow().addFlags(1024);
        }
        Drawable drawable = iL1Iii.f850Ooo.f851O8oO888;
        LlLLL.m697Ooo(TAG(), "view background:" + drawable);
        if (drawable == null) {
            drawable = iL1Iii.f849O8oO888.f855o0o0;
            LlLLL.m697Ooo(TAG(), "window background:" + drawable);
        }
        if (drawable == null || m833O8oO888(drawable)) {
            if (!iL1Iii.f849O8oO888.f853O8) {
                getWindow().setBackgroundDrawable(new ColorDrawable(-1));
            }
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.dimAmount = 0.4f;
            getWindow().setAttributes(attributes);
            getWindow().addFlags(2);
            return;
        }
        getWindow().setBackgroundDrawable(drawable);
        LlLLL.m697Ooo(TAG(), "set background:" + drawable);
    }
}
