package com.carbit.carbox.CBCore.x;

import android.content.Intent;
import android.os.Bundle;
import com.mapbox.maps.plugin.locationcomponent.ModelSourceWrapper;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class lL {
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m741O8oO888(Intent intent) {
        intent.setPackage(com.carbit.carboxcore.IL1Iii.m801O8().m816Oo());
        intent.putExtra("fromPackage", com.carbit.carboxcore.IL1Iii.m801O8().m814O80Oo0O());
        intent.putExtra("ownerPackage", com.carbit.carboxcore.IL1Iii.m801O8().m816Oo());
        intent.putExtra("toPackage", "com.carbit.service.display");
        com.carbit.carboxcore.IL1Iii.m79800oOOo().sendBroadcast(intent);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m739O8oO888(int i7) {
        Intent intent = new Intent("com.carbit.service.display.ACTION_REQUESTED_ORIENTATION");
        intent.putExtra(ModelSourceWrapper.ORIENTATION, i7);
        m741O8oO888(intent);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m740O8oO888(int i7, Bundle bundle) {
        Intent intent = new Intent("com.carbit.service.display.ACTION_SOFT_INPUT_RESULT");
        intent.putExtra("resultCode", i7);
        intent.putExtra("resultData", bundle);
        m741O8oO888(intent);
    }
}
