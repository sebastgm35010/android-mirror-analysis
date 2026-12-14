package com.mapbox.navigation.ui.utils.internal.extensions;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.method.TransformationMethod;
import android.view.View;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0003\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"getAsBitmap", "Landroid/graphics/Bitmap;", "Landroid/widget/TextView;", "measureTextWidth", "", "text", "", "libnavui-util_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "TextViewEx")
public final class TextViewEx {
    @NotNull
    public static final Bitmap getAsBitmap(@NotNull TextView textView) {
        Intrinsics.j(textView, "<this>");
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        textView.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        textView.layout(0, 0, textView.getMeasuredWidth(), textView.getMeasuredHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(textView.getMeasuredWidth(), textView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.i(bitmapCreateBitmap, "createBitmap(measuredWid… Bitmap.Config.ARGB_8888)");
        bitmapCreateBitmap.eraseColor(0);
        textView.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public static final float measureTextWidth(@NotNull TextView textView, @NotNull String text) {
        Intrinsics.j(textView, "<this>");
        Intrinsics.j(text, "text");
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        Object obj = text;
        if (transformationMethod != null) {
            CharSequence transformation = transformationMethod.getTransformation(text, textView);
            obj = text;
            if (transformation != null) {
                obj = transformation;
            }
        }
        return textView.getPaint().measureText(obj.toString()) + textView.getPaddingStart() + textView.getPaddingEnd();
    }
}
