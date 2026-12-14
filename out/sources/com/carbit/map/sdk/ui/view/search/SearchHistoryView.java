package com.carbit.map.sdk.ui.view.search;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.NetworkUtils;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.listener.OnItemClickListener;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ItemEmptyViewBinding;
import com.carbit.map.sdk.databinding.ItemFootViewBinding;
import com.carbit.map.sdk.databinding.ViewSearchHistoryBinding;
import com.carbit.map.sdk.db.controller.SearchHistoryController;
import com.carbit.map.sdk.entity.SearchResultItem;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.ui.adapter.search.SearchHistoryAdapter;
import com.carbit.map.sdk.ui.view.CustomView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u0013H\u0014J\b\u0010\u0016\u001a\u00020\u0013H\u0014J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\b\u0010\u001a\u001a\u00020\u0013H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/carbit/map/sdk/ui/view/search/SearchHistoryView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewSearchHistoryBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "group", "", "(Landroid/content/Context;Landroid/util/AttributeSet;Z)V", "adapter", "Lcom/carbit/map/sdk/ui/adapter/search/SearchHistoryAdapter;", "footViewBinding", "Lcom/carbit/map/sdk/databinding/ItemFootViewBinding;", "getString", "", "id", "", "init", "", "loadData", "onAttachedToWindow", "onDetachedFromWindow", "onMessageEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/carbit/map/sdk/eventbus/MessageEvent;", "onThemeUpdate", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchHistoryView extends CustomView<ViewSearchHistoryBinding> {

    @NotNull
    private static final String TAG = "SearchHistoryView";

    @NotNull
    private final SearchHistoryAdapter adapter;

    @Nullable
    private ItemFootViewBinding footViewBinding;
    private final boolean group;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MessageType.values().length];
            iArr[MessageType.SEARCH_HISTORY_CHANGE.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchHistoryView(@NotNull Context context) {
        this(context, null, false, 6, null);
        Intrinsics.j(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-1, reason: not valid java name */
    public static final void m1624init$lambda1(final SearchHistoryView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        EventBus.getDefault().post(new MessageEvent(MessageType.SHOW_CONFIRM_DIALOG));
        XPopupUtil.showConfirm$default(XPopupUtil.INSTANCE, null, this$0.getString(R.string.search_clear_history_confirm), this$0.getString(R.string.mapbox_ok), this$0.getString(R.string.mapbox_cancel), false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.search.SearchHistoryView$init$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1627invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1627invoke() {
                SearchHistoryController.INSTANCE.removeAll();
                this.this$0.adapter.getData().clear();
                this.this$0.adapter.notifyDataSetChanged();
            }
        }, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-3, reason: not valid java name */
    public static final void m1625init$lambda3(SearchHistoryView this$0, BaseQuickAdapter noName_0, View noName_1, int i7) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(noName_0, "$noName_0");
        Intrinsics.j(noName_1, "$noName_1");
        if (!NetworkUtils.isConnected()) {
            XPopupUtil.INSTANCE.showToast(R.string.network_error);
            return;
        }
        SearchResultItem item = this$0.adapter.getItem(i7);
        if (item.isHistoryWord()) {
            String name = item.getName();
            if (name != null) {
                EventBus.getDefault().post(new MessageEvent(MessageType.GO_SEARCH_RESULT).put(name).put(this$0.group));
            }
        } else {
            EventBus.getDefault().post(new MessageEvent(this$0.group ? MessageType.SETTING_GROUP_DESTINATION_SCCUESS : MessageType.GO_SEARCH_ROUTE).put(item));
        }
        kotlinx.coroutines.k.b(null, new SearchHistoryView$init$2$2(item, null), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-4, reason: not valid java name */
    public static final boolean m1626init$lambda4(SearchHistoryView this$0, View view, MotionEvent motionEvent) {
        Intrinsics.j(this$0, "this$0");
        this$0.hideSoftInput();
        return false;
    }

    private final void loadData() {
        List<SearchResultItem> all = SearchHistoryController.INSTANCE.getAll();
        if (CarbitMapSDK.INSTANCE.isSearchBox()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : all) {
                if (!((SearchResultItem) obj).isHistoryWord()) {
                    arrayList.add(obj);
                }
            }
            all = CollectionsKt___CollectionsKt.U0(arrayList);
        }
        this.adapter.setData$com_carbit_library(all);
        this.adapter.notifyDataSetChanged();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @NotNull
    public final String getString(int id) {
        String string = getContext().getString(id);
        Intrinsics.i(string, "context.getString(id)");
        return string;
    }

    public final void init() {
        TextView textView;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        ItemEmptyViewBinding itemEmptyViewBindingInflate = ItemEmptyViewBinding.inflate(layoutInflaterFrom);
        Intrinsics.i(itemEmptyViewBindingInflate, "inflate(inflater)");
        itemEmptyViewBindingInflate.setText(getResources().getString(R.string.search_history_empty));
        SearchHistoryAdapter searchHistoryAdapter = this.adapter;
        View root = itemEmptyViewBindingInflate.getRoot();
        Intrinsics.i(root, "emptyViewBinding.root");
        searchHistoryAdapter.setEmptyView(root);
        if (!this.group) {
            ItemFootViewBinding itemFootViewBindingInflate = ItemFootViewBinding.inflate(layoutInflaterFrom);
            this.footViewBinding = itemFootViewBindingInflate;
            if (itemFootViewBindingInflate != null && (textView = itemFootViewBindingInflate.tvClear) != null) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.search.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SearchHistoryView.m1624init$lambda1(this.f2100b, view);
                    }
                });
            }
            SearchHistoryAdapter searchHistoryAdapter2 = this.adapter;
            ItemFootViewBinding itemFootViewBinding = this.footViewBinding;
            Intrinsics.g(itemFootViewBinding);
            View root2 = itemFootViewBinding.getRoot();
            Intrinsics.i(root2, "footViewBinding!!.root");
            BaseQuickAdapter.addFooterView$default(searchHistoryAdapter2, root2, 0, 0, 6, null);
        }
        getMBinding().setAdapter(this.adapter);
        this.adapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.carbit.map.sdk.ui.view.search.d
            @Override // com.carbit.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                SearchHistoryView.m1625init$lambda3(this.f2102a, baseQuickAdapter, view, i7);
            }
        });
        getMBinding().recyclerView.setOnTouchListener(new View.OnTouchListener() { // from class: com.carbit.map.sdk.ui.view.search.e
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SearchHistoryView.m1626init$lambda4(this.f2104b, view, motionEvent);
            }
        });
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        loadData();
        EventBus.getDefault().register(this);
        super.onAttachedToWindow();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        EventBus.getDefault().unregister(this);
        super.onDetachedFromWindow();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent event) {
        Intrinsics.j(event, "event");
        if (WhenMappings.$EnumSwitchMapping$0[event.getType().ordinal()] == 1) {
            loadData();
        }
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onThemeUpdate() {
        super.onThemeUpdate();
        ItemFootViewBinding itemFootViewBinding = this.footViewBinding;
        if (itemFootViewBinding == null) {
            return;
        }
        itemFootViewBinding.invalidateAll();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchHistoryView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, false, 4, null);
        Intrinsics.j(context, "context");
    }

    public /* synthetic */ SearchHistoryView(Context context, AttributeSet attributeSet, boolean z6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, (i7 & 4) != 0 ? false : z6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchHistoryView(@NotNull Context context, @Nullable AttributeSet attributeSet, boolean z6) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        this.group = z6;
        this.adapter = new SearchHistoryAdapter();
        inflate(R.layout.view_search_history);
        init();
    }
}
