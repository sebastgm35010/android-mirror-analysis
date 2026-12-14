package com.carbit.skin.attr.base;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SkinAttr implements Cloneable {
    protected static final String RES_TYPE_NAME_COLOR = "color";
    protected static final String RES_TYPE_NAME_DRAWABLE = "drawable";
    protected static final String RES_TYPE_NAME_MIPMAP = "mipmap";
    protected String attrName;
    protected int attrValueRefId;
    protected String attrValueRefName;
    protected String attrValueTypeName;

    public void apply(View view) {
        applySkin(view);
    }

    protected abstract void applySkin(View view);

    protected boolean isColor() {
        return "color".equals(this.attrValueTypeName);
    }

    protected boolean isDrawable() {
        return RES_TYPE_NAME_DRAWABLE.equals(this.attrValueTypeName) || RES_TYPE_NAME_MIPMAP.equals(this.attrValueTypeName);
    }

    public String toString() {
        return "SkinAttr{attrName='" + this.attrName + "', attrValueRefId=" + this.attrValueRefId + ", attrValueRefName='" + this.attrValueRefName + "', attrValueTypeName='" + this.attrValueTypeName + "'}";
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public SkinAttr m1764clone() {
        try {
            return (SkinAttr) super.clone();
        } catch (CloneNotSupportedException e7) {
            e7.printStackTrace();
            return null;
        }
    }
}
