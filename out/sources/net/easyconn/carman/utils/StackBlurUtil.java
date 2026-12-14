package net.easyconn.carman.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class StackBlurUtil {
    private static final int RADIUS = 20;
    private static final float SCALE = 0.125f;
    private static final String TAG = "StackBlurUtil";

    @Nullable
    private static Bitmap mLandBitmap;

    @Nullable
    private static Bitmap mPortBitmap;

    @Nullable
    public static Bitmap getBitmap(boolean z6) {
        if (mPortBitmap == null || mLandBitmap == null) {
            loadBitmap();
        }
        return z6 ? mLandBitmap : mPortBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$loadBitmap$0() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Resources resources = net.easyconn.carman.common.base.x.a().getResources();
        mPortBitmap = rsBlur(net.easyconn.carman.common.base.x.a(), BitmapFactory.decodeResource(resources, net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_img_verticalbg), 20.0f, SCALE);
        L.d(TAG, "loadBitmap: port bitmap cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        mLandBitmap = rsBlur(net.easyconn.carman.common.base.x.a(), BitmapFactory.decodeResource(resources, net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_img_horizontalbg), 20.0f, SCALE);
        L.d(TAG, "loadBitmap: land bitmap cost: " + (System.currentTimeMillis() - jCurrentTimeMillis2));
    }

    public static void loadBitmap() {
        if (mPortBitmap == null || mLandBitmap == null) {
            net.easyconn.carman.j.s(new Runnable() { // from class: net.easyconn.carman.utils.f1
                @Override // java.lang.Runnable
                public final void run() {
                    StackBlurUtil.lambda$loadBitmap$0();
                }
            });
        }
    }

    public static void release() {
        Bitmap bitmap = mLandBitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Bitmap bitmap2 = mPortBitmap;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
    }

    private static Bitmap rsBlur(Context context, Bitmap bitmap, float f7, float f8) {
        int width = (int) (bitmap.getWidth() * f8);
        int height = (int) (bitmap.getHeight() * f8);
        L.d(TAG, "rsBlur: radius=" + f7 + " ,scale=" + f8 + " ,scaleWidth=" + width + " ,scaleHeight=" + height);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, false);
        StringBuilder sb = new StringBuilder();
        sb.append("rsBlur: size:");
        sb.append(bitmapCreateScaledBitmap.getWidth());
        sb.append(",");
        sb.append(bitmapCreateScaledBitmap.getHeight());
        L.i(TAG, sb.toString());
        RenderScript renderScriptCreate = RenderScript.create(context);
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateScaledBitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
        Allocation allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
        scriptIntrinsicBlurCreate.setRadius(f7);
        scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
        allocationCreateTyped.copyTo(bitmapCreateScaledBitmap);
        renderScriptCreate.destroy();
        return bitmapCreateScaledBitmap;
    }

    public static Bitmap rsBlur(Context context, int i7, float f7, Bitmap bitmap) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * f7), (int) (bitmap.getHeight() * f7), false);
        bitmap.recycle();
        RenderScript renderScriptCreate = RenderScript.create(context);
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateScaledBitmap);
        Allocation allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
        scriptIntrinsicBlurCreate.setRadius(i7);
        scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
        allocationCreateTyped.copyTo(bitmapCreateScaledBitmap);
        renderScriptCreate.destroy();
        L.d(TAG, "rsBlur() cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        return bitmapCreateScaledBitmap;
    }
}
