package com.mapbox.search.ui.utils;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.recyclerview.widget.RecyclerView;
import com.mapbox.search.ui.R;
import com.mapbox.search.ui.utils.extenstion.ContextKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0002\u0010\fJ \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mapbox/search/ui/utils/OffsetItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "context", "Landroid/content/Context;", "offsetDimenRes", "", "drawableRes", "excludeLastItem", "", "applyPredicate", "Lkotlin/Function1;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "(Landroid/content/Context;IIZLkotlin/jvm/functions/Function1;)V", "drawable", "Landroid/graphics/drawable/Drawable;", "offsetPx", "onDrawOver", "", "canvas", "Landroid/graphics/Canvas;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OffsetItemDecoration extends RecyclerView.ItemDecoration {

    @NotNull
    private final Function1<RecyclerView.ViewHolder, Boolean> applyPredicate;

    @Nullable
    private final Drawable drawable;
    private final boolean excludeLastItem;
    private final int offsetPx;

    public /* synthetic */ OffsetItemDecoration(Context context, int i7, int i8, boolean z6, Function1 function1, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i9 & 2) != 0 ? R.dimen.mapbox_search_sdk_primary_layout_offset : i7, (i9 & 4) != 0 ? R.drawable.mapbox_search_sdk_list_divider : i8, (i9 & 8) != 0 ? false : z6, (i9 & 16) != 0 ? new Function1<RecyclerView.ViewHolder, Boolean>() { // from class: com.mapbox.search.ui.utils.OffsetItemDecoration.1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull RecyclerView.ViewHolder it) {
                Intrinsics.j(it, "it");
                return Boolean.TRUE;
            }
        } : function1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(@NotNull Canvas canvas, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
        Intrinsics.j(canvas, "canvas");
        Intrinsics.j(parent, "parent");
        Intrinsics.j(state, "state");
        if (this.drawable == null) {
            return;
        }
        RecyclerView.Adapter adapter = parent.getAdapter();
        Integer numValueOf = adapter == null ? null : Integer.valueOf(adapter.getItemCount());
        if (numValueOf == null) {
            return;
        }
        int iIntValue = numValueOf.intValue();
        int paddingLeft = parent.getPaddingLeft() + this.offsetPx;
        int width = (parent.getWidth() - parent.getPaddingRight()) - this.offsetPx;
        if (this.excludeLastItem) {
            iIntValue--;
        }
        if (iIntValue <= 0) {
            return;
        }
        int i7 = 0;
        while (true) {
            int i8 = i7 + 1;
            View childAt = parent.getChildAt(i7);
            if (childAt != null) {
                RecyclerView.ViewHolder viewHolder = parent.getChildViewHolder(childAt);
                Function1<RecyclerView.ViewHolder, Boolean> function1 = this.applyPredicate;
                Intrinsics.i(viewHolder, "viewHolder");
                if (((Boolean) function1.invoke(viewHolder)).booleanValue()) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                    }
                    int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) layoutParams)).bottomMargin;
                    this.drawable.setBounds(paddingLeft, bottom, width, this.drawable.getIntrinsicHeight() + bottom);
                    this.drawable.draw(canvas);
                }
            }
            if (i8 >= iIntValue) {
                return;
            } else {
                i7 = i8;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OffsetItemDecoration(@NotNull Context context, @DimenRes int i7, @DrawableRes int i8, boolean z6, @NotNull Function1<? super RecyclerView.ViewHolder, Boolean> applyPredicate) {
        Intrinsics.j(context, "context");
        Intrinsics.j(applyPredicate, "applyPredicate");
        this.excludeLastItem = z6;
        this.applyPredicate = applyPredicate;
        this.drawable = ContextKt.getDrawableCompat(context, i8);
        this.offsetPx = (int) context.getResources().getDimension(i7);
    }
}
