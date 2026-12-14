package com.carbit.skin.utils;

import android.graphics.Typeface;
import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.carbit.skin.SkinConfig;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class TypefaceUtils {
    public static Typeface CURRENT_TYPEFACE;

    public static Typeface createTypeface(String str) {
        Typeface typefaceCreateFromAsset;
        if (TextUtils.isEmpty(str)) {
            typefaceCreateFromAsset = Typeface.DEFAULT;
            SkinConfig.saveFontPath("");
        } else {
            typefaceCreateFromAsset = Typeface.createFromAsset(Utils.getApp().getAssets(), getFontPath(str));
            SkinConfig.saveFontPath(getFontPath(str));
        }
        CURRENT_TYPEFACE = typefaceCreateFromAsset;
        return typefaceCreateFromAsset;
    }

    private static String getFontPath(String str) {
        return SkinConfig.FONT_DIR_NAME + File.separator + str;
    }

    public static Typeface getTypeface() {
        String fontPath = SkinConfig.getFontPath();
        if (!TextUtils.isEmpty(fontPath)) {
            return Typeface.createFromAsset(Utils.getApp().getAssets(), fontPath);
        }
        Typeface typeface = Typeface.DEFAULT;
        SkinConfig.saveFontPath("");
        return typeface;
    }
}
