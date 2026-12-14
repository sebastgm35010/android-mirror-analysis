package com.mapbox.search.ui.view;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.search.ui.R;
import com.mapbox.search.ui.utils.OffsetItemDecoration;
import com.mapbox.search.ui.utils.ThemePatcherKt;
import com.mapbox.search.ui.utils.extenstion.ContextKt;
import com.mapbox.search.ui.view.adapter.SearchHistoryViewHolder;
import com.mapbox.search.ui.view.adapter.SearchResultViewHolder;
import com.mapbox.search.ui.view.adapter.SearchViewResultsAdapter;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000g\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0012\u0018\u00002\u00020\u0001:\u0002'(B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000bJ\u000e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000bJ\u0016\u0010\u001f\u001a\u00020\u00192\f\u0010 \u001a\b\u0012\u0002\b\u0003\u0018\u00010!H\u0016J\u0014\u0010\"\u001a\u00020\u00192\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0012\u0010$\u001a\u00020\u00192\b\u0010%\u001a\u0004\u0018\u00010&H\u0016R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/mapbox/search/ui/view/SearchResultsView;", "Landroidx/recyclerview/widget/RecyclerView;", "outerContext", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "actionListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/mapbox/search/ui/view/SearchResultsView$ActionListener;", "adapterItems", "", "Lcom/mapbox/search/ui/view/SearchResultAdapterItem;", "getAdapterItems", "()Ljava/util/List;", "adapterListener", "com/mapbox/search/ui/view/SearchResultsView$adapterListener$1", "Lcom/mapbox/search/ui/view/SearchResultsView$adapterListener$1;", "isInitialized", "", "searchAdapter", "Lcom/mapbox/search/ui/view/adapter/SearchViewResultsAdapter;", "addActionListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "initialize", "configuration", "Lcom/mapbox/search/ui/view/SearchResultsView$Configuration;", "removeActionListener", "setAdapter", "adapter", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "setAdapterItems", "items", "setLayoutManager", TtmlNode.TAG_LAYOUT, "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "ActionListener", "Configuration", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchResultsView extends RecyclerView {

    @NotNull
    private final CopyOnWriteArrayList<ActionListener> actionListeners;

    @NotNull
    private final SearchResultsView$adapterListener$1 adapterListener;
    private boolean isInitialized;
    private SearchViewResultsAdapter searchAdapter;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000bH&¨\u0006\r"}, d2 = {"Lcom/mapbox/search/ui/view/SearchResultsView$ActionListener;", "", "onErrorItemClick", "", "item", "Lcom/mapbox/search/ui/view/SearchResultAdapterItem$Error;", "onHistoryItemClick", "Lcom/mapbox/search/ui/view/SearchResultAdapterItem$History;", "onMissingResultFeedbackClick", "Lcom/mapbox/search/ui/view/SearchResultAdapterItem$MissingResultFeedback;", "onPopulateQueryClick", "Lcom/mapbox/search/ui/view/SearchResultAdapterItem$Result;", "onResultItemClick", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface ActionListener {
        void onErrorItemClick(@NotNull SearchResultAdapterItem.Error item);

        void onHistoryItemClick(@NotNull SearchResultAdapterItem.History item);

        void onMissingResultFeedbackClick(@NotNull SearchResultAdapterItem.MissingResultFeedback item);

        void onPopulateQueryClick(@NotNull SearchResultAdapterItem.Result item);

        void onResultItemClick(@NotNull SearchResultAdapterItem.Result item);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/ui/view/SearchResultsView$Configuration;", "", "commonConfiguration", "Lcom/mapbox/search/ui/view/CommonSearchViewConfiguration;", "(Lcom/mapbox/search/ui/view/CommonSearchViewConfiguration;)V", "getCommonConfiguration", "()Lcom/mapbox/search/ui/view/CommonSearchViewConfiguration;", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Configuration {

        @NotNull
        private final CommonSearchViewConfiguration commonConfiguration;

        public Configuration(@NotNull CommonSearchViewConfiguration commonConfiguration) {
            Intrinsics.j(commonConfiguration, "commonConfiguration");
            this.commonConfiguration = commonConfiguration;
        }

        @NotNull
        public final CommonSearchViewConfiguration getCommonConfiguration() {
            return this.commonConfiguration;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchResultsView(@NotNull Context outerContext) {
        this(outerContext, null, 0, 6, null);
        Intrinsics.j(outerContext, "outerContext");
    }

    public final void addActionListener(@NotNull ActionListener listener) {
        Intrinsics.j(listener, "listener");
        this.actionListeners.add(listener);
    }

    @NotNull
    public final List<SearchResultAdapterItem> getAdapterItems() {
        SearchViewResultsAdapter searchViewResultsAdapter = this.searchAdapter;
        if (searchViewResultsAdapter == null) {
            Intrinsics.B("searchAdapter");
            searchViewResultsAdapter = null;
        }
        return searchViewResultsAdapter.getItems();
    }

    public final void initialize(@NotNull Configuration configuration) {
        Intrinsics.j(configuration, "configuration");
        if (!(!this.isInitialized)) {
            throw new IllegalStateException("Already initialized".toString());
        }
        this.isInitialized = true;
        this.searchAdapter = new SearchViewResultsAdapter(configuration.getCommonConfiguration().getDistanceUnitType());
        super.setLayoutManager(new LinearLayoutManager(getContext()));
        SearchViewResultsAdapter searchViewResultsAdapter = this.searchAdapter;
        if (searchViewResultsAdapter == null) {
            Intrinsics.B("searchAdapter");
            searchViewResultsAdapter = null;
        }
        super.setAdapter(searchViewResultsAdapter);
        SearchViewResultsAdapter searchViewResultsAdapter2 = this.searchAdapter;
        if (searchViewResultsAdapter2 == null) {
            Intrinsics.B("searchAdapter");
            searchViewResultsAdapter2 = null;
        }
        searchViewResultsAdapter2.setListener(this.adapterListener);
        RecyclerView.ItemAnimator itemAnimator = getItemAnimator();
        SimpleItemAnimator simpleItemAnimator = itemAnimator instanceof SimpleItemAnimator ? (SimpleItemAnimator) itemAnimator : null;
        if (simpleItemAnimator != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
        Context context = getContext();
        Intrinsics.i(context, "context");
        addItemDecoration(new OffsetItemDecoration(context, 0, 0, false, new Function1<RecyclerView.ViewHolder, Boolean>() { // from class: com.mapbox.search.ui.view.SearchResultsView.initialize.2
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull RecyclerView.ViewHolder viewHolder) {
                Intrinsics.j(viewHolder, "viewHolder");
                return Boolean.valueOf(viewHolder instanceof SearchHistoryViewHolder ? true : viewHolder instanceof SearchResultViewHolder);
            }
        }, 14, null));
    }

    public final void removeActionListener(@NotNull ActionListener listener) {
        Intrinsics.j(listener, "listener");
        this.actionListeners.remove(listener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(@Nullable RecyclerView.Adapter<?> adapter) {
        throw new IllegalStateException("Don't call this function, internal adapter is used");
    }

    public final void setAdapterItems(@NotNull List<? extends SearchResultAdapterItem> items) {
        Intrinsics.j(items, "items");
        if (!this.isInitialized) {
            throw new IllegalStateException("Initialize this view first".toString());
        }
        SearchViewResultsAdapter searchViewResultsAdapter = this.searchAdapter;
        if (searchViewResultsAdapter == null) {
            Intrinsics.B("searchAdapter");
            searchViewResultsAdapter = null;
        }
        searchViewResultsAdapter.setItems(items);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(@Nullable RecyclerView.LayoutManager layout) {
        throw new IllegalStateException("Don't call this function, internal LayoutManager is used");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchResultsView(@NotNull Context outerContext, @Nullable AttributeSet attributeSet) {
        this(outerContext, attributeSet, 0, 4, null);
        Intrinsics.j(outerContext, "outerContext");
    }

    public /* synthetic */ SearchResultsView(Context context, AttributeSet attributeSet, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i8 & 2) != 0 ? null : attributeSet, (i8 & 4) != 0 ? 0 : i7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.mapbox.search.ui.view.SearchResultsView$adapterListener$1] */
    @JvmOverloads
    public SearchResultsView(@NotNull Context outerContext, @Nullable AttributeSet attributeSet, int i7) {
        super(ThemePatcherKt.wrapWithSearchTheme(outerContext), attributeSet, i7);
        Intrinsics.j(outerContext, "outerContext");
        this.actionListeners = new CopyOnWriteArrayList<>();
        this.adapterListener = new SearchViewResultsAdapter.Listener() { // from class: com.mapbox.search.ui.view.SearchResultsView$adapterListener$1
            @Override // com.mapbox.search.ui.view.adapter.SearchViewResultsAdapter.Listener
            public void onErrorItemClick(@NotNull SearchResultAdapterItem.Error item) {
                Intrinsics.j(item, "item");
                Iterator it = this.this$0.actionListeners.iterator();
                while (it.hasNext()) {
                    ((SearchResultsView.ActionListener) it.next()).onErrorItemClick(item);
                }
            }

            @Override // com.mapbox.search.ui.view.adapter.SearchViewResultsAdapter.Listener
            public void onHistoryItemClick(@NotNull SearchResultAdapterItem.History item) {
                Intrinsics.j(item, "item");
                Iterator it = this.this$0.actionListeners.iterator();
                while (it.hasNext()) {
                    ((SearchResultsView.ActionListener) it.next()).onHistoryItemClick(item);
                }
            }

            @Override // com.mapbox.search.ui.view.adapter.SearchViewResultsAdapter.Listener
            public void onMissingResultFeedbackClick(@NotNull SearchResultAdapterItem.MissingResultFeedback item) {
                Intrinsics.j(item, "item");
                Iterator it = this.this$0.actionListeners.iterator();
                while (it.hasNext()) {
                    ((SearchResultsView.ActionListener) it.next()).onMissingResultFeedbackClick(item);
                }
            }

            @Override // com.mapbox.search.ui.view.adapter.SearchViewResultsAdapter.Listener
            public void onPopulateQueryClick(@NotNull SearchResultAdapterItem.Result item) {
                Intrinsics.j(item, "item");
                Iterator it = this.this$0.actionListeners.iterator();
                while (it.hasNext()) {
                    ((SearchResultsView.ActionListener) it.next()).onPopulateQueryClick(item);
                }
            }

            @Override // com.mapbox.search.ui.view.adapter.SearchViewResultsAdapter.Listener
            public void onResultItemClick(@NotNull SearchResultAdapterItem.Result item) {
                Intrinsics.j(item, "item");
                Iterator it = this.this$0.actionListeners.iterator();
                while (it.hasNext()) {
                    ((SearchResultsView.ActionListener) it.next()).onResultItemClick(item);
                }
            }
        };
        if (getBackground() == null) {
            Context context = getContext();
            Intrinsics.i(context, "context");
            Integer numResolveAttr = ContextKt.resolveAttr(context, R.attr.mapboxSearchSdkBackgroundColor);
            if (numResolveAttr == null) {
                return;
            }
            setBackground(new ColorDrawable(numResolveAttr.intValue()));
        }
    }
}
