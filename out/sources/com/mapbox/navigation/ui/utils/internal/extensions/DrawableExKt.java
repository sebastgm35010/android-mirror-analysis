package com.mapbox.navigation.ui.utils.internal.extensions;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002\u001a\n\u0010\b\u001a\u00020\u0001*\u00020\t\u001a\u001a\u0010\n\u001a\u00020\t*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u000b"}, d2 = {"blurBitmap", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "image", "radius", "", "scale", "getBitmap", "Landroid/graphics/drawable/Drawable;", "withBlurEffect", "libnavui-util_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class DrawableExKt {
    private static final Bitmap blurBitmap(Context context, Bitmap bitmap, float f7, float f8) {
        Object objB;
        try {
            Result.Companion companion = Result.INSTANCE;
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, c.c(bitmap.getWidth() * f8), c.c(bitmap.getHeight() * f8), false);
            Intrinsics.i(bitmapCreateScaledBitmap, "createScaledBitmap(image, width, height, false)");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap);
            Intrinsics.i(bitmapCreateBitmap, "createBitmap(inputBitmap)");
            RenderScript renderScriptCreate = RenderScript.create(context);
            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateScaledBitmap);
            Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
            scriptIntrinsicBlurCreate.setRadius(f7);
            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
            allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
            renderScriptCreate.destroy();
            objB = Result.b(bitmapCreateBitmap);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objB = Result.b(ResultKt.a(th));
        }
        Object obj = bitmap;
        if (!Result.f(objB)) {
            obj = objB;
        }
        return (Bitmap) obj;
    }

    static /* synthetic */ Bitmap blurBitmap$default(Context context, Bitmap bitmap, float f7, float f8, int i7, Object obj) {
        if ((i7 & 8) != 0) {
            f8 = 1.0f;
        }
        return blurBitmap(context, bitmap, f7, f8);
    }

    @NotNull
    public static final Bitmap getBitmap(@NotNull Drawable drawable) {
        Intrinsics.j(drawable, "<this>");
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            Intrinsics.i(bitmap, "{\n        this.bitmap\n    }");
            return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.i(bitmapCreateBitmap, "createBitmap(\n          …onfig.ARGB_8888\n        )");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    @NotNull
    public static final Drawable withBlurEffect(@NotNull Drawable drawable, @NotNull Context context, float f7) {
        Intrinsics.j(drawable, "<this>");
        Intrinsics.j(context, "context");
        return new BitmapDrawable(context.getResources(), blurBitmap$default(context, getBitmap(drawable), f7, 0.0f, 8, null));
    }
}
