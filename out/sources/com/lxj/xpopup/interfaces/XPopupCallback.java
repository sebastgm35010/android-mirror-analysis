package com.lxj.xpopup.interfaces;

import com.lxj.xpopup.core.BasePopupView;

/* JADX INFO: loaded from: classes5.dex */
public interface XPopupCallback {
    void beforeDismiss(BasePopupView basePopupView);

    void beforeShow(BasePopupView basePopupView);

    boolean onBackPressed(BasePopupView basePopupView);

    void onClickOutside(BasePopupView basePopupView);

    void onCreated(BasePopupView basePopupView);

    void onDismiss(BasePopupView basePopupView);

    void onDrag(BasePopupView basePopupView, int i7, float f7, boolean z6);

    void onKeyBoardStateChanged(BasePopupView basePopupView, int i7);

    void onShow(BasePopupView basePopupView);
}
