package com.carbit.skin.attr;

import android.view.View;
import android.widget.TextView;
import com.carbit.skin.attr.base.SkinAttr;
import com.carbit.skin.loader.SkinManager;
import com.carbit.skin.loader.SkinResources;
import com.carbit.skin.utils.SkinL;

/* JADX INFO: loaded from: classes3.dex */
public class TextColorAttr extends SkinAttr {
    @Override // com.carbit.skin.attr.base.SkinAttr
    protected void applySkin(View view) {
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (isColor()) {
                StringBuilder sb = new StringBuilder();
                sb.append("resources is ");
                sb.append(view.getResources() instanceof SkinResources ? "SkinResources" : "Resources");
                SkinL.w("TextColorAttr", sb.toString());
                textView.setTextColor(SkinManager.getInstance().getColorStateList(this.attrValueRefId));
            }
        }
    }
}
