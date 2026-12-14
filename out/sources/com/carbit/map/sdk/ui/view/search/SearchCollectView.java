package com.carbit.map.sdk.ui.view.search;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.NetworkUtils;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.listener.OnItemClickListener;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ItemEmptyViewBinding;
import com.carbit.map.sdk.databinding.ViewSearchCollectBinding;
import com.carbit.map.sdk.db.controller.SearchFavoriteController;
import com.carbit.map.sdk.entity.SearchResultItem;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.ui.adapter.search.SearchCollectAdapter;
import com.carbit.map.sdk.ui.view.CustomView;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.L;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0007J\b\u0010\u0011\u001a\u00020\u000fH\u0014J\b\u0010\u0012\u001a\u00020\u000fH\u0014J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\b\u0010\u0016\u001a\u00020\u000fH\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/carbit/map/sdk/ui/view/search/SearchCollectView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewSearchCollectBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "group", "", "(Landroid/content/Context;Landroid/util/AttributeSet;Z)V", "adapter", "Lcom/carbit/map/sdk/ui/adapter/search/SearchCollectAdapter;", "emptyViewBinding", "Lcom/carbit/map/sdk/databinding/ItemEmptyViewBinding;", "addDefaultItem", "", "init", "onAttachedToWindow", "onDetachedFromWindow", "onMessageEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/carbit/map/sdk/eventbus/MessageEvent;", "onThemeUpdate", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchCollectView extends CustomView<ViewSearchCollectBinding> {

    @NotNull
    private static final String TAG = "SearchCollectView";

    @NotNull
    private final SearchCollectAdapter adapter;

    @Nullable
    private ItemEmptyViewBinding emptyViewBinding;
    private final boolean group;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MessageType.values().length];
            iArr[MessageType.SEARCH_COLLECT_CHANGE.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchCollectView(@NotNull Context context) {
        this(context, null, false, 6, null);
        Intrinsics.j(context, "context");
    }

    private final void addDefaultItem() {
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        L.d(TAG, Intrinsics.s("addDefaultItem()  fixedPlaceEnable : ", Boolean.valueOf(carbitMapSDK.getFixedPlaceEnable())));
        if (carbitMapSDK.getFixedPlaceEnable()) {
            List<SearchResultItem> all = SearchFavoriteController.INSTANCE.getAll();
            L.d(TAG, Intrinsics.s("addDefaultItem list : ", GsonUtils.toJson(all)));
            List<SearchResultItem> list = all;
            boolean z6 = list instanceof Collection;
            if (!z6 || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        L.d(TAG, "addDefaultItem HOME");
                        SearchFavoriteController searchFavoriteController = SearchFavoriteController.INSTANCE;
                        Context context = getContext();
                        Intrinsics.i(context, "context");
                        searchFavoriteController.addDefaultHome(context);
                        break;
                    }
                } while (!Intrinsics.e(((SearchResultItem) it.next()).getId(), "1"));
            } else {
                L.d(TAG, "addDefaultItem HOME");
                SearchFavoriteController searchFavoriteController2 = SearchFavoriteController.INSTANCE;
                Context context2 = getContext();
                Intrinsics.i(context2, "context");
                searchFavoriteController2.addDefaultHome(context2);
                break;
            }
            if (!z6 || !list.isEmpty()) {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.e(((SearchResultItem) it2.next()).getId(), "2")) {
                        return;
                    }
                }
            }
            L.d(TAG, "addDefaultItem COMPANY");
            SearchFavoriteController searchFavoriteController3 = SearchFavoriteController.INSTANCE;
            Context context3 = getContext();
            Intrinsics.i(context3, "context");
            searchFavoriteController3.addDefaultCompany(context3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-0, reason: not valid java name */
    public static final void m1622init$lambda0(SearchCollectView this$0, BaseQuickAdapter noName_0, View noName_1, int i7) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(noName_0, "$noName_0");
        Intrinsics.j(noName_1, "$noName_1");
        if (!NetworkUtils.isConnected()) {
            XPopupUtil.INSTANCE.showToast(R.string.network_error);
        } else {
            if (this$0.adapter.getData().get(i7).getCoordinate() == null && (Intrinsics.e(this$0.adapter.getData().get(i7).getId(), "1") || Intrinsics.e(this$0.adapter.getData().get(i7).getId(), "2"))) {
                return;
            }
            EventBus.getDefault().post(new MessageEvent(this$0.group ? MessageType.SETTING_GROUP_DESTINATION_SCCUESS : MessageType.GO_SEARCH_ROUTE).put(this$0.adapter.getItem(i7)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-1, reason: not valid java name */
    public static final boolean m1623init$lambda1(SearchCollectView this$0, View view, MotionEvent motionEvent) {
        Intrinsics.j(this$0, "this$0");
        this$0.hideSoftInput();
        return false;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void init() {
        ItemEmptyViewBinding itemEmptyViewBindingInflate = ItemEmptyViewBinding.inflate(LayoutInflater.from(getContext()));
        this.emptyViewBinding = itemEmptyViewBindingInflate;
        if (itemEmptyViewBindingInflate != null) {
            itemEmptyViewBindingInflate.setText(getResources().getString(R.string.search_collect_empty));
        }
        SearchCollectAdapter searchCollectAdapter = this.adapter;
        ItemEmptyViewBinding itemEmptyViewBinding = this.emptyViewBinding;
        Intrinsics.g(itemEmptyViewBinding);
        View root = itemEmptyViewBinding.getRoot();
        Intrinsics.i(root, "emptyViewBinding!!.root");
        searchCollectAdapter.setEmptyView(root);
        addDefaultItem();
        this.adapter.setData$com_carbit_library(SearchFavoriteController.INSTANCE.getAll());
        this.adapter.notifyDataSetChanged();
        getMBinding().setAdapter(this.adapter);
        this.adapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.carbit.map.sdk.ui.view.search.a
            @Override // com.carbit.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                SearchCollectView.m1622init$lambda0(this.f2096a, baseQuickAdapter, view, i7);
            }
        });
        getMBinding().recyclerView.setOnTouchListener(new View.OnTouchListener() { // from class: com.carbit.map.sdk.ui.view.search.b
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SearchCollectView.m1623init$lambda1(this.f2098b, view, motionEvent);
            }
        });
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        EventBus.getDefault().register(this);
        super.onAttachedToWindow();
        init();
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
            this.adapter.setData$com_carbit_library(SearchFavoriteController.INSTANCE.getAll());
            this.adapter.notifyDataSetChanged();
        }
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onThemeUpdate() {
        super.onThemeUpdate();
        ItemEmptyViewBinding itemEmptyViewBinding = this.emptyViewBinding;
        if (itemEmptyViewBinding == null) {
            return;
        }
        itemEmptyViewBinding.invalidateAll();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchCollectView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, false, 4, null);
        Intrinsics.j(context, "context");
    }

    public /* synthetic */ SearchCollectView(Context context, AttributeSet attributeSet, boolean z6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, (i7 & 4) != 0 ? false : z6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchCollectView(@NotNull Context context, @Nullable AttributeSet attributeSet, boolean z6) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        this.group = z6;
        this.adapter = new SearchCollectAdapter(z6);
        inflate(R.layout.view_search_collect);
    }
}
