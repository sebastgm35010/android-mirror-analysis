package com.carbit.skin.attr;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.ImageView;
import com.carbit.skin.attr.base.SkinAttr;
import com.carbit.skin.loader.SkinManager;

/* JADX INFO: loaded from: classes3.dex */
public class ImageViewSrcAttr extends SkinAttr {
    @Override // com.carbit.skin.attr.base.SkinAttr
    protected void applySkin(View view) {
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            if (isDrawable()) {
                imageView.setImageDrawable(SkinManager.getInstance().getDrawable(this.attrValueRefId, null, view.getResources()));
            } else if (isColor()) {
                imageView.setImageDrawable(new ColorDrawable(SkinManager.getInstance().getColor(this.attrValueRefId)));
            }
        }
    }
}
