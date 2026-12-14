package com.carbit.carboxcore.proxy;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.carbit.carbox.CBCore.a.IL1Iii;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.y.lLi1LL;
import com.carbit.carboxcore.entity.AppConfig;

/* JADX INFO: loaded from: classes.dex */
public class ProxyContentProvider extends ContentProvider {

    public static class P0 extends ProxyContentProvider {
    }

    public static class P1 extends ProxyContentProvider {
    }

    public static class P10 extends ProxyContentProvider {
    }

    public static class P11 extends ProxyContentProvider {
    }

    public static class P12 extends ProxyContentProvider {
    }

    public static class P13 extends ProxyContentProvider {
    }

    public static class P14 extends ProxyContentProvider {
    }

    public static class P15 extends ProxyContentProvider {
    }

    public static class P16 extends ProxyContentProvider {
    }

    public static class P17 extends ProxyContentProvider {
    }

    public static class P18 extends ProxyContentProvider {
    }

    public static class P19 extends ProxyContentProvider {
    }

    public static class P2 extends ProxyContentProvider {
    }

    public static class P20 extends ProxyContentProvider {
    }

    public static class P21 extends ProxyContentProvider {
    }

    public static class P22 extends ProxyContentProvider {
    }

    public static class P23 extends ProxyContentProvider {
    }

    public static class P24 extends ProxyContentProvider {
    }

    public static class P25 extends ProxyContentProvider {
    }

    public static class P26 extends ProxyContentProvider {
    }

    public static class P27 extends ProxyContentProvider {
    }

    public static class P28 extends ProxyContentProvider {
    }

    public static class P29 extends ProxyContentProvider {
    }

    public static class P3 extends ProxyContentProvider {
    }

    public static class P30 extends ProxyContentProvider {
    }

    public static class P31 extends ProxyContentProvider {
    }

    public static class P32 extends ProxyContentProvider {
    }

    public static class P33 extends ProxyContentProvider {
    }

    public static class P34 extends ProxyContentProvider {
    }

    public static class P35 extends ProxyContentProvider {
    }

    public static class P36 extends ProxyContentProvider {
    }

    public static class P37 extends ProxyContentProvider {
    }

    public static class P38 extends ProxyContentProvider {
    }

    public static class P39 extends ProxyContentProvider {
    }

    public static class P4 extends ProxyContentProvider {
    }

    public static class P40 extends ProxyContentProvider {
    }

    public static class P41 extends ProxyContentProvider {
    }

    public static class P42 extends ProxyContentProvider {
    }

    public static class P43 extends ProxyContentProvider {
    }

    public static class P44 extends ProxyContentProvider {
    }

    public static class P45 extends ProxyContentProvider {
    }

    public static class P46 extends ProxyContentProvider {
    }

    public static class P47 extends ProxyContentProvider {
    }

    public static class P48 extends ProxyContentProvider {
    }

    public static class P49 extends ProxyContentProvider {
    }

    public static class P5 extends ProxyContentProvider {
    }

    public static class P6 extends ProxyContentProvider {
    }

    public static class P7 extends ProxyContentProvider {
    }

    public static class P8 extends ProxyContentProvider {
    }

    public static class P9 extends ProxyContentProvider {
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Bundle call(@NonNull String str, @Nullable String str2, @Nullable Bundle bundle) {
        LlLLL.m693O8oO888("ProxyContentProvider", "call() with method: " + str + ", extras: " + bundle);
        if (str.equals("_cAr_b_oX_|_init_process_") && bundle != null) {
            bundle.setClassLoader(AppConfig.class.getClassLoader());
            AppConfig appConfig = (AppConfig) bundle.getParcelable("CarBox_client_config");
            if (appConfig != null) {
                IL1Iii.f1oo0OOO8 = appConfig.f1162O8oO888;
                IL1Iii.m43O8().m53O8oO888(appConfig);
                Bundle bundle2 = new Bundle();
                lLi1LL.m788O8oO888(bundle2, "_cAr_b_oX_|_client_", IL1Iii.m43O8());
                return bundle2;
            }
        }
        return super.call(str, str2, bundle);
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        LlLLL.m693O8oO888("ProxyContentProvider", uri.toString());
        return 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri uri) {
        LlLLL.m693O8oO888("ProxyContentProvider", uri.toString());
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        LlLLL.m693O8oO888("ProxyContentProvider", uri.toString());
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        LlLLL.m693O8oO888("ProxyContentProvider", uri.toString());
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        LlLLL.m693O8oO888("ProxyContentProvider", uri.toString());
        return 0;
    }
}
