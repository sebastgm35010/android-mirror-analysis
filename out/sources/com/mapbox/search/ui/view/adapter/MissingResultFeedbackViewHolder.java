package com.mapbox.search.ui.view.adapter;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.search.ui.R;
import com.mapbox.search.ui.utils.adapter.BaseViewHolder;
import com.mapbox.search.ui.view.SearchResultAdapterItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mapbox/search/ui/view/adapter/MissingResultFeedbackViewHolder;", "Lcom/mapbox/search/ui/utils/adapter/BaseViewHolder;", "Lcom/mapbox/search/ui/view/SearchResultAdapterItem$MissingResultFeedback;", "parent", "Landroid/view/ViewGroup;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/mapbox/search/ui/view/adapter/SearchViewResultsAdapter$Listener;", "(Landroid/view/ViewGroup;Lcom/mapbox/search/ui/view/adapter/SearchViewResultsAdapter$Listener;)V", "bind", "", "item", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MissingResultFeedbackViewHolder extends BaseViewHolder<SearchResultAdapterItem.MissingResultFeedback> {

    @NotNull
    private final SearchViewResultsAdapter.Listener listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MissingResultFeedbackViewHolder(@NotNull ViewGroup parent, @NotNull SearchViewResultsAdapter.Listener listener) {
        super(parent, R.layout.mapbox_search_sdk_result_missing_feedback_layout);
        Intrinsics.j(parent, "parent");
        Intrinsics.j(listener, "listener");
        this.listener = listener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bind$lambda-0, reason: not valid java name */
    public static final void m2429bind$lambda0(MissingResultFeedbackViewHolder this$0, SearchResultAdapterItem.MissingResultFeedback item, View view) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(item, "$item");
        this$0.listener.onMissingResultFeedbackClick(item);
    }

    @Override // com.mapbox.search.ui.utils.adapter.BaseViewHolder
    public void bind(@NotNull final SearchResultAdapterItem.MissingResultFeedback item) {
        Intrinsics.j(item, "item");
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.mapbox.search.ui.view.adapter.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MissingResultFeedbackViewHolder.m2429bind$lambda0(this.f45744b, item, view);
            }
        });
    }
}
