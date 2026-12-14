package com.carbit.skin.attr;

import android.view.View;
import com.carbit.skin.attr.base.SkinAttr;
import com.carbit.skin.loader.SkinManager;

/* JADX INFO: loaded from: classes3.dex */
public class BackgroundAttr extends SkinAttr {
    @Override // com.carbit.skin.attr.base.SkinAttr
    protected void applySkin(View view) {
        if (isColor()) {
            view.setBackgroundColor(SkinManager.getInstance().getColor(this.attrValueRefId));
        } else if (isDrawable()) {
            view.setBackground(SkinManager.getInstance().getDrawable(this.attrValueRefId, null, view.getResources()));
        }
    }
}
