package com.carbit.carbox.CBCore.x;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.File;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class I11L {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final WeakHashMap<String, IL1Iii> f848O8oO888 = new WeakHashMap<>();

    public static class IL1Iii {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final ILil f849O8oO888 = new ILil();

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public final C0042IL1Iii f850Ooo = new C0042IL1Iii();

        /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.I11L$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public static class C0042IL1Iii {

            /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
            public Drawable f851O8oO888;
        }

        public static class ILil {

            /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
            public boolean f852O8oO888;

            /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
            public boolean f853O8;

            /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
            public boolean f854Ooo;

            /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
            public Drawable f855o0o0;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static IL1Iii m658O8oO888(Context context, ActivityInfo activityInfo) {
        Resources.Theme themeNewTheme;
        synchronized (C0446lIII.class) {
            try {
                String str = activityInfo.packageName;
                int i7 = activityInfo.theme;
                if (i7 == 0) {
                    i7 = activityInfo.applicationInfo.theme;
                }
                IL1Iii iL1Iii = f848O8oO888.get(str);
                if (iL1Iii != null) {
                    return iL1Iii;
                }
                try {
                    try {
                        themeNewTheme = context.createPackageContext(str, 3).getResources().newTheme();
                    } catch (Exception e7) {
                        e7.printStackTrace();
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    File fileM177O8 = com.carbit.carbox.CBCore.e.ILil.m177O8(str);
                    LlLLL.m697Ooo("PreviewUtil", "getStyle: " + fileM177O8 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + fileM177O8.exists());
                    if (fileM177O8.exists()) {
                        Method declaredMethod = AssetManager.class.getDeclaredMethod("addAssetPath", String.class);
                        declaredMethod.setAccessible(true);
                        AssetManager assetManager = (AssetManager) AssetManager.class.newInstance();
                        declaredMethod.invoke(assetManager, fileM177O8.getAbsolutePath());
                        themeNewTheme = new Resources(assetManager, context.getResources().getDisplayMetrics(), context.getResources().getConfiguration()).newTheme();
                    } else {
                        themeNewTheme = null;
                    }
                }
                LlLLL.m697Ooo("PreviewUtil", "getStyle: " + str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + i7 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + themeNewTheme);
                if (themeNewTheme != null) {
                    IL1Iii iL1Iii2 = new IL1Iii();
                    TypedArray typedArrayObtainStyledAttributes = themeNewTheme.obtainStyledAttributes(i7, com.carbit.carbox.CBCore.x0.IL1Iii.f904.m128Ooo());
                    iL1Iii2.f849O8oO888.f852O8oO888 = typedArrayObtainStyledAttributes.getBoolean(com.carbit.carbox.CBCore.x0.IL1Iii.f894Oo8ooOo.m128Ooo().intValue(), false);
                    iL1Iii2.f849O8oO888.f854Ooo = typedArrayObtainStyledAttributes.getBoolean(com.carbit.carbox.CBCore.x0.IL1Iii.f893O80Oo0O.m128Ooo().intValue(), false);
                    iL1Iii2.f849O8oO888.f853O8 = typedArrayObtainStyledAttributes.getBoolean(com.carbit.carbox.CBCore.x0.IL1Iii.Oo.m128Ooo().intValue(), false);
                    iL1Iii2.f849O8oO888.f855o0o0 = typedArrayObtainStyledAttributes.getDrawable(com.carbit.carbox.CBCore.x0.IL1Iii.f89700oOOo.m128Ooo().intValue());
                    typedArrayObtainStyledAttributes.recycle();
                    TypedArray typedArrayObtainStyledAttributes2 = themeNewTheme.obtainStyledAttributes(activityInfo.theme, com.carbit.carbox.CBCore.x0.IL1Iii.f892OO8.m128Ooo());
                    iL1Iii2.f850Ooo.f851O8oO888 = typedArrayObtainStyledAttributes2.getDrawable(com.carbit.carbox.CBCore.x0.IL1Iii.f896oo0OOO8.m128Ooo().intValue());
                    typedArrayObtainStyledAttributes2.recycle();
                    f848O8oO888.put(str, iL1Iii2);
                    return iL1Iii2;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
