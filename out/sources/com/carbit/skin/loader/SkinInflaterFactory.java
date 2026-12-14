package com.carbit.skin.loader;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.blankj.utilcode.util.CollectionUtils;
import com.carbit.skin.SkinConfig;
import com.carbit.skin.SkinItem;
import com.carbit.skin.attr.base.AttrFactory;
import com.carbit.skin.attr.base.SkinAttr;
import com.carbit.skin.utils.SkinL;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.common.location.LiveTrackingClientLifecycleMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class SkinInflaterFactory implements LayoutInflater.Factory2 {
    private static final String TAG = "SkinInflaterFactory";
    private AppCompatActivity mAppCompatActivity;
    private Map<View, SkinItem> mSkinItemMap = new HashMap();

    public SkinInflaterFactory(AppCompatActivity appCompatActivity) {
        this.mAppCompatActivity = appCompatActivity;
    }

    private void addSkinView(SkinItem skinItem) {
        if (this.mSkinItemMap.get(skinItem.view) != null) {
            this.mSkinItemMap.get(skinItem.view).attrs.addAll(skinItem.attrs);
        } else {
            this.mSkinItemMap.put(skinItem.view, skinItem);
        }
    }

    private void parseSkinAttr(Context context, AttributeSet attributeSet, View view) {
        int i7;
        ArrayList arrayList = new ArrayList();
        SkinL.i(TAG, "viewName:" + view.getClass().getSimpleName());
        int i8 = 0;
        int i9 = 0;
        while (i9 < attributeSet.getAttributeCount()) {
            String attributeName = attributeSet.getAttributeName(i9);
            String attributeValue = attributeSet.getAttributeValue(i9);
            SkinL.i(TAG, "    AttributeName:" + attributeName + "|attrValue:" + attributeValue);
            if (TtmlNode.TAG_STYLE.equals(attributeName)) {
                TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.textColor, R.attr.background}, i8, i8);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(i8, -1);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, -1);
                if (resourceId != -1) {
                    String resourceEntryName = context.getResources().getResourceEntryName(resourceId);
                    String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                    SkinAttr skinAttr = AttrFactory.get("textColor", resourceId, resourceEntryName, resourceTypeName);
                    SkinL.w(TAG, "    textColor in style is supported:\n    resource id:" + resourceId + "\n    attrName:" + attributeName + "\n    attrValue:" + attributeValue + "\n    entryName:" + resourceEntryName + "\n    typeName:" + resourceTypeName);
                    if (skinAttr != null) {
                        arrayList.add(skinAttr);
                    }
                    i7 = -1;
                } else {
                    i7 = -1;
                }
                if (resourceId2 != i7) {
                    String resourceEntryName2 = context.getResources().getResourceEntryName(resourceId2);
                    String resourceTypeName2 = context.getResources().getResourceTypeName(resourceId2);
                    SkinAttr skinAttr2 = AttrFactory.get(LiveTrackingClientLifecycleMode.BACKGROUND, resourceId2, resourceEntryName2, resourceTypeName2);
                    SkinL.w(TAG, "    background in style is supported:\n    resource id:" + resourceId2 + "\n    attrName:" + attributeName + "\n    attrValue:" + attributeValue + "\n    entryName:" + resourceEntryName2 + "\n    typeName:" + resourceTypeName2);
                    if (skinAttr2 != null) {
                        arrayList.add(skinAttr2);
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            } else {
                i9 = i9;
                if (AttrFactory.isSupportedAttr(attributeName) && attributeValue.startsWith("@")) {
                    try {
                        int i10 = Integer.parseInt(attributeValue.substring(1));
                        if (i10 != 0) {
                            String resourceEntryName3 = context.getResources().getResourceEntryName(i10);
                            String resourceTypeName3 = context.getResources().getResourceTypeName(i10);
                            SkinAttr skinAttr3 = AttrFactory.get(attributeName, i10, resourceEntryName3, resourceTypeName3);
                            SkinL.w(TAG, "    " + attributeName + " is supported:\n    resource id:" + i10 + "\n    attrName:" + attributeName + "\n    attrValue:" + attributeValue + "\n    entryName:" + resourceEntryName3 + "\n    typeName:" + resourceTypeName3);
                            if (skinAttr3 != null) {
                                arrayList.add(skinAttr3);
                            }
                        }
                    } catch (NumberFormatException e7) {
                        SkinL.e(TAG, e7.toString());
                    }
                }
            }
            i9++;
            i8 = 0;
        }
        if (CollectionUtils.isEmpty(arrayList)) {
            return;
        }
        SkinItem skinItem = new SkinItem();
        skinItem.view = view;
        skinItem.attrs = arrayList;
        this.mSkinItemMap.put(view, skinItem);
        if (SkinManager.getInstance().isExternalSkin()) {
            skinItem.apply();
        }
    }

    public void applySkin() {
        if (this.mSkinItemMap.isEmpty()) {
            return;
        }
        for (View view : this.mSkinItemMap.keySet()) {
            if (view != null) {
                this.mSkinItemMap.get(view).apply();
            }
        }
    }

    public void clean() {
        for (View view : this.mSkinItemMap.keySet()) {
            if (view != null) {
                this.mSkinItemMap.get(view).clean();
            }
        }
        TextViewRepository.remove(this.mAppCompatActivity);
        this.mSkinItemMap.clear();
        this.mSkinItemMap = null;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return null;
    }

    public void removeSkinView(View view) {
        SkinL.i(TAG, "removeSkinView:" + view);
        SkinItem skinItemRemove = this.mSkinItemMap.remove(view);
        if (skinItemRemove != null) {
            SkinL.w(TAG, "removeSkinView from mSkinItemMap:" + skinItemRemove.view);
        }
        if (SkinConfig.isCanChangeFont() && (view instanceof TextView)) {
            SkinL.e(TAG, "removeSkinView from TextViewRepository:" + view);
            TextViewRepository.remove(this.mAppCompatActivity, (TextView) view);
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewCreateView = this.mAppCompatActivity.getDelegate().createView(view, str, context, attributeSet);
        if ((viewCreateView instanceof TextView) && SkinConfig.isCanChangeFont()) {
            TextViewRepository.add(this.mAppCompatActivity, (TextView) viewCreateView);
        }
        if (SkinConfig.isGlobalSkinApply()) {
            if (viewCreateView == null) {
                viewCreateView = ViewProducer.createViewFromTag(context, str, attributeSet);
            }
            if (viewCreateView == null) {
                return null;
            }
            parseSkinAttr(context, attributeSet, viewCreateView);
        }
        return viewCreateView;
    }
}
