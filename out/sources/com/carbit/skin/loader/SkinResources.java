package com.carbit.skin.loader;

import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class SkinResources extends Resources {
    private Resources originResources;

    public SkinResources(Resources resources) {
        this(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.originResources = resources;
    }

    @Override // android.content.res.Resources
    public int getColor(int i7) throws Resources.NotFoundException {
        return SkinManager.getInstance().getColor(i7);
    }

    @Override // android.content.res.Resources
    @NonNull
    public ColorStateList getColorStateList(int i7) throws Resources.NotFoundException {
        return SkinManager.getInstance().getColorStateList(i7);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i7) throws Resources.NotFoundException {
        return SkinManager.getInstance().getDrawable(i7, null, this.originResources);
    }

    public Resources getOriginResources() {
        return this.originResources;
    }

    @Override // android.content.res.Resources
    public TypedArray obtainAttributes(AttributeSet attributeSet, int[] iArr) {
        return this.originResources.obtainAttributes(attributeSet, iArr);
    }

    @Override // android.content.res.Resources
    @NonNull
    public TypedArray obtainTypedArray(int i7) throws Resources.NotFoundException {
        return this.originResources.obtainTypedArray(i7);
    }

    @Override // android.content.res.Resources
    public int getColor(int i7, @Nullable Resources.Theme theme) throws Resources.NotFoundException {
        return SkinManager.getInstance().getColor(i7);
    }

    @Override // android.content.res.Resources
    @NonNull
    public ColorStateList getColorStateList(int i7, @Nullable Resources.Theme theme) throws Resources.NotFoundException {
        return SkinManager.getInstance().getColorStateList(i7);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i7, @Nullable Resources.Theme theme) throws Resources.NotFoundException {
        return SkinManager.getInstance().getDrawable(i7, theme, this.originResources);
    }

    public SkinResources(AssetManager assetManager, DisplayMetrics displayMetrics, Configuration configuration) {
        super(assetManager, displayMetrics, configuration);
    }
}
