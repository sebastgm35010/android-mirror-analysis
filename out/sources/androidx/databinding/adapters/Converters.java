package androidx.databinding.adapters;

import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import androidx.databinding.BindingConversion;

/* JADX INFO: loaded from: classes.dex */
public class Converters {
    @BindingConversion
    public static ColorStateList convertColorToColorStateList(int i7) {
        return ColorStateList.valueOf(i7);
    }

    @BindingConversion
    public static ColorDrawable convertColorToDrawable(int i7) {
        return new ColorDrawable(i7);
    }
}
