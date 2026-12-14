package com.carbit.map.sdk.ui.adapter.search;

import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.GsonUtils;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.viewholder.BaseDataBindingHolder;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ItemSearchCollectBinding;
import com.carbit.map.sdk.db.controller.SearchFavoriteController;
import com.carbit.map.sdk.entity.SearchResultItem;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u000f\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001e\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0014J(\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u0002H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/carbit/map/sdk/ui/adapter/search/SearchCollectAdapter;", "Lcom/carbit/library/adapter/base/BaseQuickAdapter;", "Lcom/carbit/map/sdk/entity/SearchResultItem;", "Lcom/carbit/library/adapter/base/viewholder/BaseDataBindingHolder;", "Lcom/carbit/map/sdk/databinding/ItemSearchCollectBinding;", "group", "", "(Z)V", "TAG", "", "convert", "", "holder", "item", "showRightBtn", "binding", "tvAddress", "Landroid/widget/TextView;", "btnImageRight", "Landroid/widget/ImageView;", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchCollectAdapter extends BaseQuickAdapter<SearchResultItem, BaseDataBindingHolder<ItemSearchCollectBinding>> {

    @NotNull
    private final String TAG;
    private final boolean group;

    public SearchCollectAdapter() {
        this(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: convert$lambda-0, reason: not valid java name */
    public static final void m1381convert$lambda0(SearchCollectAdapter this$0, final SearchResultItem item, View view) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(item, "$item");
        EventBus.getDefault().post(new MessageEvent(MessageType.SHOW_CONFIRM_DIALOG));
        XPopupUtil.showConfirm$default(XPopupUtil.INSTANCE, null, this$0.getContext().getString(R.string.cancel_collect_content), this$0.getContext().getString(R.string.mapbox_ok), this$0.getContext().getString(R.string.mapbox_cancel), false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.adapter.search.SearchCollectAdapter$convert$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1383invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1383invoke() {
                SearchFavoriteController.INSTANCE.remove(item);
                EventBus.getDefault().post(new MessageEvent(MessageType.SEARCH_COLLECT_CHANGE));
            }
        }, 32, null);
    }

    private final void showRightBtn(ItemSearchCollectBinding binding, TextView tvAddress, ImageView btnImageRight, final SearchResultItem item) {
        if (Intrinsics.e(item.getId(), "1") || Intrinsics.e(item.getId(), "2")) {
            binding.setEmpty(Boolean.valueOf(item.getCoordinate() == null));
        }
        btnImageRight.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.adapter.search.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchCollectAdapter.m1382showRightBtn$lambda1(item, this, view);
            }
        });
        Log.d(this.TAG, Intrinsics.s("item== ", GsonUtils.toJson(item)));
        if (item.getCoordinate() != null) {
            tvAddress.setText(TextUtils.isEmpty(item.getDescriptionText()) ? "" : item.getDescriptionText());
        } else {
            item.setDescriptionText(getContext().getString(R.string.sdk_collection_not_set));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showRightBtn$lambda-1, reason: not valid java name */
    public static final void m1382showRightBtn$lambda1(SearchResultItem item, final SearchCollectAdapter this$0, View view) {
        Intrinsics.j(item, "$item");
        Intrinsics.j(this$0, "this$0");
        if (Intrinsics.e(item.getId(), "1")) {
            if (item.getCoordinate() == null) {
                Log.e(this$0.TAG, "添加家庭地址");
                EventBus.getDefault().post(new MessageEvent(MessageType.SEARCH_ADD_HOME_ADDRESS));
            } else {
                EventBus.getDefault().post(new MessageEvent(MessageType.SHOW_CONFIRM_DIALOG));
                XPopupUtil.showConfirm$default(XPopupUtil.INSTANCE, null, this$0.getContext().getString(R.string.confirm_delete_place), this$0.getContext().getString(R.string.mapbox_ok), this$0.getContext().getString(R.string.mapbox_cancel), false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.adapter.search.SearchCollectAdapter$showRightBtn$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1384invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1384invoke() {
                        SearchFavoriteController.INSTANCE.addDefaultHome(this.this$0.getContext());
                        EventBus.getDefault().post(new MessageEvent(MessageType.SEARCH_COLLECT_CHANGE));
                    }
                }, 32, null);
            }
        }
        if (Intrinsics.e(item.getId(), "2")) {
            if (item.getCoordinate() == null) {
                Log.e(this$0.TAG, "添加公司地址");
                EventBus.getDefault().post(new MessageEvent(MessageType.SEARCH_ADD_COMPANY_ADDRESS));
            } else {
                EventBus.getDefault().post(new MessageEvent(MessageType.SHOW_CONFIRM_DIALOG));
                XPopupUtil.showConfirm$default(XPopupUtil.INSTANCE, null, this$0.getContext().getString(R.string.confirm_delete_place), this$0.getContext().getString(R.string.mapbox_ok), this$0.getContext().getString(R.string.mapbox_cancel), false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.adapter.search.SearchCollectAdapter$showRightBtn$1$2
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1385invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1385invoke() {
                        SearchFavoriteController.INSTANCE.addDefaultCompany(this.this$0.getContext());
                        EventBus.getDefault().post(new MessageEvent(MessageType.SEARCH_COLLECT_CHANGE));
                    }
                }, 32, null);
            }
        }
    }

    public /* synthetic */ SearchCollectAdapter(boolean z6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? false : z6);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.carbit.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseDataBindingHolder<ItemSearchCollectBinding> holder, @NotNull final SearchResultItem item) {
        Intrinsics.j(holder, "holder");
        Intrinsics.j(item, "item");
        ItemSearchCollectBinding itemSearchCollectBinding = (ItemSearchCollectBinding) holder.getDataBinding();
        if (itemSearchCollectBinding != null) {
            itemSearchCollectBinding.setItem(item);
            itemSearchCollectBinding.btnImageRight.setVisibility(this.group ? 8 : 0);
            String id = item.getId();
            if (Intrinsics.e(id, "1")) {
                itemSearchCollectBinding.setType(1);
                itemSearchCollectBinding.tvName.setText(getContext().getString(R.string.sdk_collection_home));
            } else if (Intrinsics.e(id, "2")) {
                itemSearchCollectBinding.setType(2);
                itemSearchCollectBinding.tvName.setText(getContext().getString(R.string.sdk_collection_company));
            } else {
                itemSearchCollectBinding.setType(0);
                itemSearchCollectBinding.tvName.setText(item.getName());
            }
            if (Intrinsics.e(item.getId(), "1") || Intrinsics.e(item.getId(), "2")) {
                TextView textView = itemSearchCollectBinding.tvAddress;
                Intrinsics.i(textView, "binding.tvAddress");
                ImageView imageView = itemSearchCollectBinding.btnImageRight;
                Intrinsics.i(imageView, "binding.btnImageRight");
                showRightBtn(itemSearchCollectBinding, textView, imageView, item);
            } else {
                itemSearchCollectBinding.btnImageRight.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.adapter.search.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SearchCollectAdapter.m1381convert$lambda0(this.f1938b, item, view);
                    }
                });
            }
            itemSearchCollectBinding.executePendingBindings();
        }
    }

    public SearchCollectAdapter(boolean z6) {
        super(R.layout.item_search_collect, null, 2, null);
        this.group = z6;
        this.TAG = "SearchCollectAdapter";
    }
}
