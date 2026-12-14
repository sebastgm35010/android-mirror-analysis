package com.carbit.skin.attr;

import android.view.View;
import android.widget.EditText;
import com.carbit.skin.attr.base.SkinAttr;
import com.carbit.skin.loader.SkinManager;

/* JADX INFO: loaded from: classes3.dex */
public class TextColorHintAttr extends SkinAttr {
    @Override // com.carbit.skin.attr.base.SkinAttr
    protected void applySkin(View view) {
        if (view instanceof EditText) {
            EditText editText = (EditText) view;
            if (isColor()) {
                editText.setHintTextColor(SkinManager.getInstance().getColorStateList(this.attrValueRefId));
            }
        }
    }
}
