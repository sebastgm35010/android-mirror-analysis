package com.carbit.skin.loader;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import com.blankj.utilcode.util.Utils;
import com.carbit.skin.ISkinUpdate;
import com.carbit.skin.SkinConfig;
import com.carbit.skin.SkinLoaderListener;
import com.carbit.skin.utils.ResourcesCompat;
import com.carbit.skin.utils.SkinFileUtils;
import com.carbit.skin.utils.SkinL;
import com.carbit.skin.utils.TypefaceUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SkinManager implements ISkinLoader {
    private static final String TAG = "SkinManager";

    @SuppressLint({"StaticFieldLeak"})
    private static volatile SkinManager mInstance;
    private Context context;
    private boolean isDefaultSkin = true;
    private Resources mResources;
    private List<ISkinUpdate> mSkinObservers;
    private String skinPackageName;

    private SkinManager() {
    }

    public static SkinManager getInstance() {
        if (mInstance == null) {
            synchronized (SkinManager.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new SkinManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    private void setUpSkinFile() {
        try {
            for (String str : this.context.getAssets().list(SkinConfig.SKIN_DIR_NAME)) {
                SkinFileUtils.copySkinAssetsToDir(str, SkinFileUtils.getSkinDir());
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
    }

    @Override // com.carbit.skin.loader.ISkinLoader
    public void attach(ISkinUpdate iSkinUpdate) {
        if (this.mSkinObservers == null) {
            this.mSkinObservers = new ArrayList();
        }
        if (this.mSkinObservers.contains(iSkinUpdate)) {
            return;
        }
        this.mSkinObservers.add(iSkinUpdate);
    }

    @Override // com.carbit.skin.loader.ISkinLoader
    public void detach(ISkinUpdate iSkinUpdate) {
        List<ISkinUpdate> list = this.mSkinObservers;
        if (list == null || !list.contains(iSkinUpdate)) {
            return;
        }
        this.mSkinObservers.remove(iSkinUpdate);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int getColor(int i7) {
        int color = this.context.getResources().getColor(i7);
        if (isExternalSkin()) {
            String resourceEntryName = this.context.getResources().getResourceEntryName(i7);
            int identifier = this.mResources.getIdentifier(resourceEntryName, "color", this.skinPackageName);
            if (identifier != 0) {
                color = this.mResources.getColor(identifier);
            }
            SkinL.i(TAG, "getColor >> resId:" + i7 + " resName:" + resourceEntryName + " trueResId:" + color + "   " + Integer.toHexString(color));
        }
        return color;
    }

    public int getColorPrimaryDark() {
        int identifier;
        Resources resources = this.mResources;
        if (resources == null || (identifier = resources.getIdentifier("colorPrimaryDark", "color", this.skinPackageName)) <= 0) {
            return -1;
        }
        return this.mResources.getColor(identifier);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ColorStateList getColorStateList(int i7) {
        String resourceEntryName = this.context.getResources().getResourceEntryName(i7);
        if (!isExternalSkin()) {
            return ContextCompat.getColorStateList(this.context, i7);
        }
        int identifier = this.mResources.getIdentifier(resourceEntryName, "color", this.skinPackageName);
        return identifier == 0 ? ContextCompat.getColorStateList(this.context, i7) : this.mResources.getColorStateList(identifier, null);
    }

    public String getCurSkinPackageName() {
        return this.skinPackageName;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Drawable getDrawable(int i7, @Nullable Resources.Theme theme, Resources resources) {
        SkinL.i(TAG, "getDrawable: resources = " + resources.getDisplayMetrics());
        Drawable drawable = resources.getDrawable(i7, theme);
        if (isExternalSkin()) {
            String resourceEntryName = this.context.getResources().getResourceEntryName(i7);
            int identifier = this.mResources.getIdentifier(resourceEntryName, "drawable", this.skinPackageName);
            if (identifier == 0) {
                identifier = this.mResources.getIdentifier(resourceEntryName, "mipmap", this.skinPackageName);
            }
            if (identifier != 0) {
                drawable = this.mResources.getDrawable(identifier, theme);
            }
            SkinL.i(TAG, "getDrawable >> resId:" + i7 + " resName:" + resourceEntryName + " trueResId:" + identifier);
        }
        return drawable;
    }

    public Resources getResources() {
        return this.mResources;
    }

    public void init() {
        this.context = Utils.getApp();
        TypefaceUtils.CURRENT_TYPEFACE = TypefaceUtils.getTypeface();
        setUpSkinFile();
        SkinConfig.enableGlobalSkinApply();
        String customSkinPath = SkinConfig.getCustomSkinPath();
        boolean zIsDefaultSkin = SkinConfig.isDefaultSkin();
        this.isDefaultSkin = zIsDefaultSkin;
        if (zIsDefaultSkin) {
            return;
        }
        loadSkin(customSkinPath, null);
    }

    public boolean isExternalSkin() {
        return (this.isDefaultSkin || this.mResources == null) ? false : true;
    }

    public void loadFont(String str) {
        TextViewRepository.applyFont(TypefaceUtils.createTypeface(str));
    }

    @SuppressLint({"StaticFieldLeak"})
    public void loadSkin(String str, final SkinLoaderListener skinLoaderListener) {
        new AsyncTask<String, Void, Resources>() { // from class: com.carbit.skin.loader.SkinManager.1
            @Override // android.os.AsyncTask
            protected void onPreExecute() {
                SkinLoaderListener skinLoaderListener2 = skinLoaderListener;
                if (skinLoaderListener2 != null) {
                    skinLoaderListener2.onStart();
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public Resources doInBackground(String... strArr) {
                try {
                    if (strArr.length != 1) {
                        return null;
                    }
                    String str2 = SkinFileUtils.getSkinDir() + File.separator + strArr[0];
                    SkinL.i(SkinManager.TAG, "skinPackagePath:" + str2);
                    if (!new File(str2).exists()) {
                        return null;
                    }
                    SkinManager.this.skinPackageName = SkinManager.this.context.getPackageManager().getPackageArchiveInfo(str2, 1).packageName;
                    AssetManager assetManager = (AssetManager) AssetManager.class.newInstance();
                    assetManager.getClass().getMethod("addAssetPath", String.class).invoke(assetManager, str2);
                    Resources resources = SkinManager.this.context.getResources();
                    Resources resources2 = ResourcesCompat.getResources(assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
                    SkinConfig.saveSkinPath(strArr[0]);
                    SkinManager.this.isDefaultSkin = false;
                    return resources2;
                } catch (Exception e7) {
                    e7.printStackTrace();
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public void onPostExecute(Resources resources) {
                SkinManager.this.mResources = resources;
                if (SkinManager.this.mResources != null) {
                    SkinLoaderListener skinLoaderListener2 = skinLoaderListener;
                    if (skinLoaderListener2 != null) {
                        skinLoaderListener2.onSuccess();
                    }
                    SkinManager.this.notifySkinUpdate();
                    return;
                }
                SkinManager.this.isDefaultSkin = true;
                SkinLoaderListener skinLoaderListener3 = skinLoaderListener;
                if (skinLoaderListener3 != null) {
                    skinLoaderListener3.onFailed("没有获取到资源");
                }
            }
        }.execute(str);
    }

    @Override // com.carbit.skin.loader.ISkinLoader
    public void notifySkinUpdate() {
        List<ISkinUpdate> list = this.mSkinObservers;
        if (list != null) {
            Iterator<ISkinUpdate> it = list.iterator();
            while (it.hasNext()) {
                it.next().onThemeUpdate();
            }
        }
    }

    public void restoreDefaultTheme() {
        SkinConfig.saveSkinPath(SkinConfig.DEFAULT_SKIN);
        this.isDefaultSkin = true;
        this.mResources = this.context.getResources();
        this.skinPackageName = this.context.getPackageName();
        notifySkinUpdate();
    }
}
