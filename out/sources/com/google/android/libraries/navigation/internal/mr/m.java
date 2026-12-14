package com.google.android.libraries.navigation.internal.mr;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecyclerView f29038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RecyclerView.OnItemTouchListener f29039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f29040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f29041d;

    private m(RecyclerView recyclerView) {
        this.f29038a = recyclerView;
    }

    public static final m a(RecyclerView recyclerView) {
        m mVar = (m) recyclerView.getTag(2131361935);
        if (mVar != null) {
            return mVar;
        }
        m mVar2 = new m(recyclerView);
        mVar2.b(recyclerView.getAdapter());
        recyclerView.setTag(2131361935, mVar2);
        return mVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(RecyclerView.Adapter adapter) {
        if (adapter instanceof j) {
            j jVar = (j) adapter;
            jVar.a(this);
            jVar.b(this);
        }
    }
}
