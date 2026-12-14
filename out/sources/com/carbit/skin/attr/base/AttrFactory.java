package com.carbit.skin.attr.base;

import com.carbit.skin.attr.BackgroundAttr;
import com.carbit.skin.attr.ImageViewSrcAttr;
import com.carbit.skin.attr.TextColorAttr;
import com.carbit.skin.attr.TextColorHintAttr;
import com.mapbox.common.location.LiveTrackingClientLifecycleMode;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class AttrFactory {
    private static HashMap<String, SkinAttr> sSupportAttr;

    static {
        HashMap<String, SkinAttr> map = new HashMap<>();
        sSupportAttr = map;
        map.put(LiveTrackingClientLifecycleMode.BACKGROUND, new BackgroundAttr());
        sSupportAttr.put("textColor", new TextColorAttr());
        sSupportAttr.put("textColorHint", new TextColorHintAttr());
        sSupportAttr.put("src", new ImageViewSrcAttr());
    }

    public static void addSupportAttr(String str, SkinAttr skinAttr) {
        sSupportAttr.put(str, skinAttr);
    }

    public static SkinAttr get(String str, int i7, String str2, String str3) {
        SkinAttr skinAttrM1764clone = sSupportAttr.get(str).m1764clone();
        if (skinAttrM1764clone == null) {
            return null;
        }
        skinAttrM1764clone.attrName = str;
        skinAttrM1764clone.attrValueRefId = i7;
        skinAttrM1764clone.attrValueRefName = str2;
        skinAttrM1764clone.attrValueTypeName = str3;
        return skinAttrM1764clone;
    }

    public static boolean isSupportedAttr(String str) {
        return sSupportAttr.containsKey(str);
    }
}
