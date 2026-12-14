package com.scwang.smartrefresh.layout.listener;

import com.scwang.smartrefresh.layout.api.RefreshFooter;
import com.scwang.smartrefresh.layout.api.RefreshHeader;

/* JADX INFO: loaded from: classes7.dex */
public interface OnMultiPurposeListener extends OnRefreshLoadMoreListener, OnStateChangedListener {
    void onFooterFinish(RefreshFooter refreshFooter, boolean z6);

    void onFooterMoving(RefreshFooter refreshFooter, boolean z6, float f7, int i7, int i8, int i9);

    void onFooterReleased(RefreshFooter refreshFooter, int i7, int i8);

    void onFooterStartAnimator(RefreshFooter refreshFooter, int i7, int i8);

    void onHeaderFinish(RefreshHeader refreshHeader, boolean z6);

    void onHeaderMoving(RefreshHeader refreshHeader, boolean z6, float f7, int i7, int i8, int i9);

    void onHeaderReleased(RefreshHeader refreshHeader, int i7, int i8);

    void onHeaderStartAnimator(RefreshHeader refreshHeader, int i7, int i8);
}
