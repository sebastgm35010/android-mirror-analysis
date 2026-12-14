package com.google.android.libraries.navigation.internal.mr;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public class f extends h {
    public f(Object... objArr) {
        super(objArr);
    }

    @Override // com.google.android.libraries.navigation.internal.mr.h
    public final RecyclerView.LayoutManager a(Context context) {
        return new GridLayoutManager(context, 2);
    }
}
