package com.carbit.library.adapter.base.listener;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public interface OnItemSwipeListener {
    void clearView(RecyclerView.ViewHolder viewHolder, int i7);

    void onItemSwipeMoving(Canvas canvas, RecyclerView.ViewHolder viewHolder, float f7, float f8, boolean z6);

    void onItemSwipeStart(RecyclerView.ViewHolder viewHolder, int i7);

    void onItemSwiped(RecyclerView.ViewHolder viewHolder, int i7);
}
