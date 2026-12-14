package h3;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import net.easyconn.carman.utils.DisplayUtil;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class k {
    public static void a(View view, Float f7) {
        L.d("WindowViewUtils", "autoSizeScale view=" + view.getWidth() + " , customScale=" + f7);
        if (view.getWidth() / view.getHeight() >= 1.6666666f) {
            return;
        }
        float fFloatValue = f7 != null ? f7.floatValue() : 1.25f;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = DisplayUtil.dp2Px(view.getContext(), 4.0f) + ((int) (view.getWidth() * fFloatValue));
        layoutParams.height = DisplayUtil.dp2Px(view.getContext(), 4.0f) + ((int) (view.getHeight() * fFloatValue));
        view.setLayoutParams(layoutParams);
        float f8 = 1.0f / fFloatValue;
        view.setScaleX(f8);
        view.setScaleY(f8);
        view.requestLayout();
    }

    public static void b(View view, Float f7) {
        L.d("WindowViewUtils", "autoSizeScale view=" + view + " , customScale=" + f7);
        float fFloatValue = f7 != null ? f7.floatValue() : 1.25f;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = DisplayUtil.dp2Px(view.getContext(), 4.0f) + ((int) (view.getWidth() * fFloatValue));
        layoutParams.height = DisplayUtil.dp2Px(view.getContext(), 4.0f) + ((int) (view.getHeight() * fFloatValue));
        view.setLayoutParams(layoutParams);
        float f8 = 1.0f / fFloatValue;
        view.setScaleX(f8);
        view.setScaleY(f8);
        view.requestLayout();
    }

    public static int c(Context context, int i7) {
        return (int) TypedValue.applyDimension(1, i7, context.getResources().getDisplayMetrics());
    }
}
