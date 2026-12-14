package com.carbit.map.sdk.ui.view.search;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.blankj.utilcode.util.NetworkUtils;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.listener.OnItemClickListener;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewSearchNearbyBinding;
import com.carbit.map.sdk.entity.SearchNearbyItem;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.ui.adapter.search.SearchNearbyAdapter;
import com.carbit.map.sdk.ui.view.CustomView;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.L;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/carbit/map/sdk/ui/view/search/SearchNearbyView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewSearchNearbyBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "group", "", "land", "(Landroid/content/Context;Landroid/util/AttributeSet;ZZ)V", "init", "", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchNearbyView extends CustomView<ViewSearchNearbyBinding> {

    @NotNull
    private static final String TAG = "SearchNearbyView";
    private final boolean group;
    private final boolean land;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchNearbyView(@NotNull Context context) {
        this(context, null, false, false, 14, null);
        Intrinsics.j(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-0, reason: not valid java name */
    public static final void m1628init$lambda0(SearchNearbyView this$0, BaseQuickAdapter noName_0, View noName_1, int i7) {
        String strValueOf;
        int i8;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(noName_0, "$noName_0");
        Intrinsics.j(noName_1, "$noName_1");
        if (!NetworkUtils.isConnected()) {
            XPopupUtil.INSTANCE.showToast(R.string.network_error);
            return;
        }
        if (CarbitMapSDK.INSTANCE.isSearchBox()) {
            strValueOf = String.valueOf(i7);
        } else if (i7 == 0) {
            strValueOf = "gas_station";
        } else if (i7 == 1) {
            strValueOf = "indian_restaurant";
        } else if (i7 == 2) {
            strValueOf = "grocery";
        } else if (i7 != 3) {
            strValueOf = i7 != 4 ? "" : PlaceTypes.PARK;
        } else {
            strValueOf = PlaceTypes.CAFE;
        }
        if (i7 == 0) {
            i8 = R.string.search_nearby_gas;
        } else if (i7 == 1) {
            i8 = R.string.search_nearby_restaurant;
        } else if (i7 == 2) {
            i8 = R.string.search_nearby_store;
        } else if (i7 != 3) {
            i8 = i7 != 4 ? -1 : R.string.search_nearby_parking;
        } else {
            i8 = R.string.search_nearby_coffee;
        }
        L.d(TAG, Intrinsics.s("titleRes = ", Integer.valueOf(i8)));
        EventBus.getDefault().post(new MessageEvent(MessageType.GO_SEARCH_RESULT_BY_CATEGORY).put(strValueOf).put(this$0.group).put(i8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-1, reason: not valid java name */
    public static final boolean m1629init$lambda1(SearchNearbyView this$0, View view, MotionEvent motionEvent) {
        Intrinsics.j(this$0, "this$0");
        this$0.hideSoftInput();
        return false;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    public final void init() {
        if (this.land) {
            getMBinding().recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        } else {
            getMBinding().recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        SearchNearbyAdapter searchNearbyAdapter = new SearchNearbyAdapter(this.land);
        getMBinding().setAdapter(searchNearbyAdapter);
        searchNearbyAdapter.setData$com_carbit_library(ArraysKt___ArraysKt.I0(new SearchNearbyItem[]{new SearchNearbyItem(R.string.search_nearby_gas, R.drawable.ic_nearby_gas), new SearchNearbyItem(R.string.search_nearby_restaurant, R.drawable.ic_nearby_restaurant), new SearchNearbyItem(R.string.search_nearby_store, R.drawable.ic_nearby_store), new SearchNearbyItem(R.string.search_nearby_coffee, R.drawable.ic_nearby_coffee), new SearchNearbyItem(R.string.search_nearby_parking, R.drawable.ic_nearby_parking)}));
        searchNearbyAdapter.notifyDataSetChanged();
        searchNearbyAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.carbit.map.sdk.ui.view.search.f
            @Override // com.carbit.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                SearchNearbyView.m1628init$lambda0(this.f2106a, baseQuickAdapter, view, i7);
            }
        });
        getMBinding().recyclerView.setOnTouchListener(new View.OnTouchListener() { // from class: com.carbit.map.sdk.ui.view.search.g
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SearchNearbyView.m1629init$lambda1(this.f2108b, view, motionEvent);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchNearbyView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, false, false, 12, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchNearbyView(@NotNull Context context, @Nullable AttributeSet attributeSet, boolean z6) {
        this(context, attributeSet, z6, false, 8, null);
        Intrinsics.j(context, "context");
    }

    public /* synthetic */ SearchNearbyView(Context context, AttributeSet attributeSet, boolean z6, boolean z7, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, (i7 & 4) != 0 ? false : z6, (i7 & 8) != 0 ? true : z7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchNearbyView(@NotNull Context context, @Nullable AttributeSet attributeSet, boolean z6, boolean z7) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        this.group = z6;
        this.land = z7;
        inflate(R.layout.view_search_nearby);
        init();
    }
}
