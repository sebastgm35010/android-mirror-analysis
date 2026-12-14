package net.easyconn.carman.widge;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import net.easyconn.carman.utils.ScreenUtils;

/* JADX INFO: loaded from: classes8.dex */
public class CustomDividerItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f58423a;

    public CustomDividerItemDecoration(int i7) {
        this.f58423a = i7;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (recyclerView.getChildAdapterPosition(view) == this.f58423a - 1) {
            rect.bottom = ScreenUtils.dp2px(recyclerView.getContext(), 32);
        } else {
            rect.bottom = ScreenUtils.dp2px(recyclerView.getContext(), 10);
        }
    }
}
