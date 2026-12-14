package com.carbit.skin.base;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.LayoutInflaterCompat;
import com.carbit.skin.ISkinUpdate;
import com.carbit.skin.SkinConfig;
import com.carbit.skin.loader.SkinInflaterFactory;
import com.carbit.skin.loader.SkinManager;
import com.carbit.skin.loader.SkinResources;
import com.carbit.skin.utils.SkinL;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
public class SkinBaseActivity extends AppCompatActivity implements ISkinUpdate {
    private static final String TAG = "SkinBaseActivity";
    private SkinInflaterFactory mSkinInflaterFactory;

    private Class<AppCompatActivity> getSuperClassByName(String str) {
        Class superclass = getClass().getSuperclass();
        while (!superclass.getName().equals(str)) {
            superclass = superclass.getSuperclass();
        }
        return superclass;
    }

    private void setResources(Resources resources) {
        try {
            Field declaredField = getSuperClassByName(AppCompatActivity.class.getName()).getDeclaredField("mResources");
            declaredField.setAccessible(true);
            declaredField.set(this, resources);
        } catch (IllegalAccessException | NoSuchFieldException e7) {
            e7.printStackTrace();
        }
    }

    private void setSkinResources() {
        setResources(new SkinResources(getResources()));
    }

    public void changeStatusColor() {
        int colorPrimaryDark;
        if (SkinConfig.isCanChangeStatusColor() && (colorPrimaryDark = SkinManager.getInstance().getColorPrimaryDark()) != -1) {
            Window window = getWindow();
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(colorPrimaryDark);
        }
    }

    public SkinInflaterFactory getInflaterFactory() {
        return this.mSkinInflaterFactory;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        this.mSkinInflaterFactory = new SkinInflaterFactory(this);
        LayoutInflaterCompat.setFactory2(getLayoutInflater(), this.mSkinInflaterFactory);
        super.onCreate(bundle);
        changeStatusColor();
        if (SkinManager.getInstance().isExternalSkin()) {
            setSkinResources();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        SkinManager.getInstance().detach(this);
        this.mSkinInflaterFactory.clean();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        SkinManager.getInstance().attach(this);
    }

    public void onThemeUpdate() {
        SkinL.i(TAG, "onThemeUpdate");
        this.mSkinInflaterFactory.applySkin();
        changeStatusColor();
        if (SkinManager.getInstance().isExternalSkin()) {
            setSkinResources();
        } else if (getResources() instanceof SkinResources) {
            setResources(((SkinResources) getResources()).getOriginResources());
        }
    }
}
