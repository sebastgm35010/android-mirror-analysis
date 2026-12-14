package com.smarx.notchlib.impl;

import android.annotation.TargetApi;
import android.app.Activity;
import android.graphics.Rect;
import android.text.TextUtils;
import com.smarx.notchlib.INotchScreen;
import com.smarx.notchlib.utils.ScreenUtil;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
@TargetApi(26)
public class OppoNotchScreen implements INotchScreen {
    private static String getScreenValue() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls.newInstance(), "ro.oppo.screen.heteromorphism");
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.smarx.notchlib.INotchScreen
    public void getNotchRect(Activity activity, INotchScreen.NotchSizeCallback notchSizeCallback) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        try {
            String screenValue = getScreenValue();
            if (TextUtils.isEmpty(screenValue)) {
                return;
            }
            String[] strArrSplit = screenValue.split(":");
            String[] strArrSplit2 = strArrSplit[0].split(",");
            String[] strArrSplit3 = strArrSplit[1].split(",");
            if (ScreenUtil.isPortrait(activity)) {
                iIntValue = Integer.valueOf(strArrSplit2[0]).intValue();
                iIntValue2 = Integer.valueOf(strArrSplit2[1]).intValue();
                iIntValue4 = Integer.valueOf(strArrSplit3[0]).intValue();
                iIntValue3 = Integer.valueOf(strArrSplit3[1]).intValue();
            } else {
                iIntValue = Integer.valueOf(strArrSplit2[1]).intValue();
                iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                int iIntValue5 = Integer.valueOf(strArrSplit3[1]).intValue();
                iIntValue3 = Integer.valueOf(strArrSplit3[0]).intValue();
                iIntValue4 = iIntValue5;
            }
            Rect rect = new Rect(iIntValue, iIntValue2, iIntValue4, iIntValue3);
            ArrayList arrayList = new ArrayList();
            arrayList.add(rect);
            notchSizeCallback.onResult(arrayList);
        } catch (Throwable unused) {
            notchSizeCallback.onResult(null);
        }
    }

    @Override // com.smarx.notchlib.INotchScreen
    public boolean hasNotch(Activity activity) {
        try {
            return activity.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.smarx.notchlib.INotchScreen
    @Deprecated
    public void setDisplayInNotch(Activity activity) {
    }
}
