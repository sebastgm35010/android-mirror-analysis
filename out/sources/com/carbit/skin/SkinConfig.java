package com.carbit.skin;

import com.blankj.utilcode.util.SPUtils;
import com.carbit.skin.attr.base.AttrFactory;
import com.carbit.skin.attr.base.SkinAttr;

/* JADX INFO: loaded from: classes3.dex */
public class SkinConfig {
    public static final String DEFAULT_SKIN = "skin_default";
    public static final String FONT_DIR_NAME = "fonts";
    public static final String NAMESPACE = "http://schemas.android.com/android/skin";
    public static final String PREF_CUSTOM_SKIN_PATH = "skin_custom_path";
    public static final String PREF_FONT_PATH = "skin_font_path";
    public static final String SKIN_DIR_NAME = "skin";
    private static int checkVersionCode = 1;
    private static boolean isCanChangeFont = false;
    private static boolean isCanChangeStatusColor = false;
    private static boolean isDebug = false;
    private static boolean isGlobalSkinApply = false;
    private static boolean needCheckVersion = false;

    public static void addSupportAttr(String str, SkinAttr skinAttr) {
        AttrFactory.addSupportAttr(str, skinAttr);
    }

    public static void enableGlobalSkinApply() {
        isGlobalSkinApply = true;
    }

    public static int getCheckVersionCode() {
        return checkVersionCode;
    }

    public static String getCustomSkinPath() {
        return SPUtils.getInstance().getString(PREF_CUSTOM_SKIN_PATH, DEFAULT_SKIN);
    }

    public static String getFontPath() {
        return SPUtils.getInstance().getString(PREF_FONT_PATH);
    }

    public static boolean isCanChangeFont() {
        return isCanChangeFont;
    }

    public static boolean isCanChangeStatusColor() {
        return isCanChangeStatusColor;
    }

    public static boolean isDebug() {
        return isDebug;
    }

    public static boolean isDefaultSkin() {
        return DEFAULT_SKIN.equals(getCustomSkinPath());
    }

    public static boolean isGlobalSkinApply() {
        return isGlobalSkinApply;
    }

    public static boolean isNeedCheckVersion() {
        return needCheckVersion;
    }

    public static void needCheckVersion(int i7) {
        needCheckVersion = true;
        checkVersionCode = i7;
    }

    public static void saveFontPath(String str) {
        SPUtils.getInstance().put(PREF_FONT_PATH, str);
    }

    public static void saveSkinPath(String str) {
        SPUtils.getInstance().put(PREF_CUSTOM_SKIN_PATH, str);
    }

    public static void setCanChangeFont(boolean z6) {
        isCanChangeFont = z6;
    }

    public static void setCanChangeStatusColor(boolean z6) {
        isCanChangeStatusColor = z6;
    }

    public static void setDebug(boolean z6) {
        isDebug = z6;
    }
}
