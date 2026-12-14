package com.carbit.base;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.carbit.skin.base.SkinBaseApplication;

/* JADX INFO: loaded from: classes.dex */
public class BaseApplication extends SkinBaseApplication implements ViewModelStoreOwner {
    public boolean land = true;
    private ViewModelStore mAppViewModelStore;

    @Override // androidx.lifecycle.ViewModelStoreOwner
    @NonNull
    public ViewModelStore getViewModelStore() {
        return this.mAppViewModelStore;
    }

    @Override // com.carbit.skin.base.SkinBaseApplication, android.app.Application
    public void onCreate() {
        super.onCreate();
        this.mAppViewModelStore = new ViewModelStore();
    }
}
