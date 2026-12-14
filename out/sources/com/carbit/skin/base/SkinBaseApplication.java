package com.carbit.skin.base;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.carbit.skin.loader.SkinManager;

/* JADX INFO: loaded from: classes3.dex */
public class SkinBaseApplication extends Application {
    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        Utils.init(this);
        SkinManager.getInstance().init();
    }
}
