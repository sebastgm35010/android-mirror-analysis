package com.carbit.map.sdk.ui.view.search;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.NetworkUtils;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.http.data.ApiResponse;
import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.listener.OnItemClickListener;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewSearchBinding;
import com.carbit.map.sdk.db.controller.SearchFavoriteController;
import com.carbit.map.sdk.entity.SearchResultItem;
import com.carbit.map.sdk.entity.SearchSuggestItem;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.ui.adapter.search.SearchAdapter;
import com.carbit.map.sdk.ui.adapter.search.SearchPagerAdapter;
import com.carbit.map.sdk.ui.adapter.search.SearchSuggestAdapter;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.utils.CarbitMapModeManager;
import com.carbit.map.sdk.utils.CarbitMapSearchEngine;
import com.carbit.skin.loader.SkinManager;
import com.umeng.analytics.AnalyticsConfig;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MD5Utils;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\u001bH\u0014J\b\u0010\u001d\u001a\u00020\bH\u0016J\b\u0010\u001e\u001a\u00020\u001bH\u0014J\u0010\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020!H\u0007J\b\u0010\"\u001a\u00020\u001bH\u0016J\b\u0010#\u001a\u00020\u001bH\u0002J\u0010\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020\u001bH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/carbit/map/sdk/ui/view/search/SearchView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewSearchBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "group", "", "land", "(Landroid/content/Context;Landroid/util/AttributeSet;ZZ)V", "isAddCompanyAddress", "isAddHomeAddress", "mAdapter", "Lcom/carbit/map/sdk/ui/adapter/search/SearchAdapter;", "mSuggestAdapter", "Lcom/carbit/map/sdk/ui/adapter/search/SearchSuggestAdapter;", "searchRunnable", "Ljava/lang/Runnable;", AnalyticsConfig.RTD_START_TIME, "", "getDrawable", "Landroid/graphics/drawable/Drawable;", "res", "", "resSelect", "init", "", "onAttachedToWindow", "onBackPressed", "onDetachedFromWindow", "onMessageEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/carbit/map/sdk/eventbus/MessageEvent;", "onThemeUpdate", "showNoResult", "updateCollectTopItem", "searchResultItem", "Lcom/carbit/map/sdk/entity/SearchResultItem;", "updateTabTitle", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchView extends CustomView<ViewSearchBinding> {

    @NotNull
    private static final String TAG = "SearchView";
    private final boolean group;
    private boolean isAddCompanyAddress;
    private boolean isAddHomeAddress;
    private final boolean land;
    private SearchAdapter mAdapter;
    private SearchSuggestAdapter mSuggestAdapter;

    @NotNull
    private final Runnable searchRunnable;
    private long startTime;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MessageType.values().length];
            iArr[MessageType.START_NAVIGATION_FORM_ROUTE.ordinal()] = 1;
            iArr[MessageType.SETTING_GROUP_DESTINATION_SCCUESS.ordinal()] = 2;
            iArr[MessageType.GO_SEARCH_ROUTE.ordinal()] = 3;
            iArr[MessageType.GO_SEARCH_RESULT.ordinal()] = 4;
            iArr[MessageType.SHOW_CONFIRM_DIALOG.ordinal()] = 5;
            iArr[MessageType.SEARCH_ADD_HOME_ADDRESS.ordinal()] = 6;
            iArr[MessageType.SEARCH_ADD_COMPANY_ADDRESS.ordinal()] = 7;
            iArr[MessageType.SEARCH_ADD_HOME_COMPANY_ADDRESS_RESULT.ordinal()] = 8;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchView(@NotNull Context context) {
        this(context, null, false, false, 14, null);
        Intrinsics.j(context, "context");
    }

    private final Drawable getDrawable(int res, int resSelect) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dp_20);
        Drawable drawable = SkinManager.getInstance().getDrawable(res, null, getResources());
        stateListDrawable.addState(new int[]{android.R.attr.state_selected}, SkinManager.getInstance().getDrawable(resSelect, null, getResources()));
        stateListDrawable.addState(new int[]{0}, drawable);
        stateListDrawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        return stateListDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-0, reason: not valid java name */
    public static final void m1651init$lambda0(SearchView this$0, View view, boolean z6) {
        Intrinsics.j(this$0, "this$0");
        if (z6) {
            return;
        }
        this$0.hideSoftInput(this$0.getMBinding().toolbar.getEditTextView().getEditText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-1, reason: not valid java name */
    public static final void m1652init$lambda1(SearchView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        if (this$0.isAddHomeAddress || this$0.isAddCompanyAddress) {
            this$0.getMBinding().setShowRecycler(Boolean.FALSE);
            this$0.isAddHomeAddress = false;
            this$0.isAddCompanyAddress = false;
            this$0.getMBinding().toolbar.getEditTextView().clear();
            this$0.hideSoftInput(this$0.getMBinding().toolbar.getEditTextView().getEditText());
            return;
        }
        if (!this$0.getMBinding().toolbar.getEditTextView().isNotEmpty()) {
            this$0.finish();
        } else {
            this$0.getMBinding().toolbar.getEditTextView().clear();
            this$0.hideSoftInput(this$0.getMBinding().toolbar.getEditTextView().getEditText());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-2, reason: not valid java name */
    public static final void m1653init$lambda2(SearchView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.getMBinding().pager.setCurrentItem(0, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-3, reason: not valid java name */
    public static final void m1654init$lambda3(SearchView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.getMBinding().pager.setCurrentItem(1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-4, reason: not valid java name */
    public static final void m1655init$lambda4(SearchView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.getMBinding().pager.setCurrentItem(2, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-5, reason: not valid java name */
    public static final void m1656init$lambda5(SearchView this$0, Editable it) {
        Intrinsics.j(this$0, "this$0");
        ViewSearchBinding mBinding = this$0.getMBinding();
        Intrinsics.i(it, "it");
        mBinding.setShowRecycler(Boolean.valueOf(!StringsKt__StringsKt.c0(it)));
        this$0.getMBinding().toolbar.getEditTextView().removeCallbacks(this$0.searchRunnable);
        if (it.length() != 0) {
            this$0.startTime = new Date().getTime();
            this$0.getMBinding().toolbar.getEditTextView().postDelayed(this$0.searchRunnable, 500L);
            return;
        }
        SearchSuggestAdapter searchSuggestAdapter = this$0.mSuggestAdapter;
        SearchSuggestAdapter searchSuggestAdapter2 = null;
        if (searchSuggestAdapter == null) {
            Intrinsics.B("mSuggestAdapter");
            searchSuggestAdapter = null;
        }
        searchSuggestAdapter.getData().clear();
        SearchSuggestAdapter searchSuggestAdapter3 = this$0.mSuggestAdapter;
        if (searchSuggestAdapter3 == null) {
            Intrinsics.B("mSuggestAdapter");
        } else {
            searchSuggestAdapter2 = searchSuggestAdapter3;
        }
        searchSuggestAdapter2.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-6, reason: not valid java name */
    public static final void m1657init$lambda6(SearchView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.hideSoftInput(this$0.getMBinding().toolbar.getEditTextView().getEditText());
        if (!NetworkUtils.isConnected()) {
            XPopupUtil.INSTANCE.showToast(R.string.network_error);
            return;
        }
        String string = StringsKt__StringsKt.Y0(String.valueOf(this$0.getMBinding().toolbar.getEditTextView().getText())).toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        SearchResultItem searchResultItem = new SearchResultItem(MD5Utils.Md5(string), string, true);
        EventBus.getDefault().post(new MessageEvent((this$0.isAddHomeAddress || this$0.isAddCompanyAddress) ? MessageType.GO_ADD_HOME_COMPANY_SEARCH_RESULT : MessageType.GO_SEARCH_RESULT).put(string).put(this$0.group));
        this$0.getMBinding().toolbar.getEditTextView().removeCallbacks(this$0.searchRunnable);
        kotlinx.coroutines.k.b(null, new SearchView$init$10$1(searchResultItem, null), 1, null);
        EventBus.getDefault().post(new MessageEvent(MessageType.SEARCH_HISTORY_CHANGE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-9, reason: not valid java name */
    public static final void m1658init$lambda9(SearchView this$0, BaseQuickAdapter noName_0, View noName_1, int i7) {
        String name;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(noName_0, "$noName_0");
        Intrinsics.j(noName_1, "$noName_1");
        if (!NetworkUtils.isConnected()) {
            XPopupUtil.INSTANCE.showToast(R.string.network_error);
            return;
        }
        SearchSuggestAdapter searchSuggestAdapter = this$0.mSuggestAdapter;
        MessageEvent messageEventPut = null;
        if (searchSuggestAdapter == null) {
            Intrinsics.B("mSuggestAdapter");
            searchSuggestAdapter = null;
        }
        SearchSuggestItem item = searchSuggestAdapter.getItem(i7);
        EventBus eventBus = EventBus.getDefault();
        String mapbox_id = item.getMapbox_id();
        if (mapbox_id != null && (name = item.getName()) != null) {
            messageEventPut = new MessageEvent((this$0.isAddHomeAddress || this$0.isAddCompanyAddress) ? MessageType.GO_ADD_HOME_COMPANY_SEARCH_RESULT : MessageType.GO_SEARCH_RESULT).put(mapbox_id).put(this$0.group).put("searchKeyWord", name);
        }
        eventBus.post(messageEventPut);
        EventBus.getDefault().post(new MessageEvent(MessageType.SEARCH_HISTORY_CHANGE));
        this$0.getMBinding().toolbar.getEditTextView().getEditText().clearFocus();
        this$0.hideSoftInput(this$0.getMBinding().toolbar.getEditTextView().getEditText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: searchRunnable$lambda-10, reason: not valid java name */
    public static final void m1659searchRunnable$lambda10(final SearchView this$0) {
        Intrinsics.j(this$0, "this$0");
        if (new Date().getTime() - this$0.startTime >= 500) {
            CarbitMapSearchEngine.INSTANCE.queryForSuggest(StringsKt__StringsKt.Y0(String.valueOf(this$0.getMBinding().toolbar.getEditTextView().getText())).toString(), 10, new Function1<List<? extends SearchSuggestItem>, Unit>() { // from class: com.carbit.map.sdk.ui.view.search.SearchView$searchRunnable$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((List<SearchSuggestItem>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@Nullable List<SearchSuggestItem> list) {
                    Unit unit = null;
                    SearchSuggestAdapter searchSuggestAdapter = null;
                    if (list != null) {
                        SearchView searchView = this.this$0;
                        if (list.isEmpty()) {
                            L.d("SearchView", " List<SearchResultItem> isEmpty");
                            searchView.showNoResult();
                        } else {
                            L.d("SearchView", Intrinsics.s(" List<SearchResultItem> : ", list));
                            SearchSuggestAdapter searchSuggestAdapter2 = searchView.mSuggestAdapter;
                            if (searchSuggestAdapter2 == null) {
                                Intrinsics.B("mSuggestAdapter");
                                searchSuggestAdapter2 = null;
                            }
                            searchSuggestAdapter2.setData$com_carbit_library(CollectionsKt___CollectionsKt.U0(list));
                            SearchSuggestAdapter searchSuggestAdapter3 = searchView.mSuggestAdapter;
                            if (searchSuggestAdapter3 == null) {
                                Intrinsics.B("mSuggestAdapter");
                            } else {
                                searchSuggestAdapter = searchSuggestAdapter3;
                            }
                            searchSuggestAdapter.notifyDataSetChanged();
                        }
                        unit = Unit.f48771a;
                    }
                    if (unit == null) {
                        SearchView searchView2 = this.this$0;
                        L.d("SearchView", " List<SearchResultItem> isEmpty");
                        searchView2.showNoResult();
                    }
                }
            }, new Function1<ApiResponse<Object>, Unit>() { // from class: com.carbit.map.sdk.ui.view.search.SearchView$searchRunnable$1$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ApiResponse<Object>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@Nullable ApiResponse<Object> apiResponse) {
                    XPopupUtil.INSTANCE.showToast(R.string.search_no_result);
                    L.d("SearchView", "vm.error");
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showNoResult() {
        XPopupUtil.INSTANCE.showToast(R.string.search_no_result);
        SearchSuggestAdapter searchSuggestAdapter = this.mSuggestAdapter;
        SearchSuggestAdapter searchSuggestAdapter2 = null;
        if (searchSuggestAdapter == null) {
            Intrinsics.B("mSuggestAdapter");
            searchSuggestAdapter = null;
        }
        searchSuggestAdapter.getData().clear();
        SearchSuggestAdapter searchSuggestAdapter3 = this.mSuggestAdapter;
        if (searchSuggestAdapter3 == null) {
            Intrinsics.B("mSuggestAdapter");
        } else {
            searchSuggestAdapter2 = searchSuggestAdapter3;
        }
        searchSuggestAdapter2.notifyDataSetChanged();
    }

    private final void updateCollectTopItem(SearchResultItem searchResultItem) {
        searchResultItem.setId(this.isAddHomeAddress ? "1" : "2");
        if (this.isAddHomeAddress || this.isAddCompanyAddress) {
            searchResultItem.setDescriptionText(searchResultItem.getName());
        }
        searchResultItem.setName(getContext().getString(this.isAddHomeAddress ? R.string.sdk_collection_home : R.string.sdk_collection_company));
        SearchFavoriteController.INSTANCE.update(searchResultItem);
        XPopupUtil.INSTANCE.showToast(R.string.sdk_add_place_success);
        EventBus.getDefault().post(new MessageEvent(MessageType.SEARCH_COLLECT_CHANGE));
        getMBinding().setShowRecycler(Boolean.FALSE);
        this.isAddHomeAddress = false;
        getMBinding().toolbar.getEditTextView().setText("");
        hideSoftInput(getMBinding().toolbar.getEditTextView().getEditText());
    }

    private final void updateTabTitle() {
        Drawable drawable = getDrawable(R.drawable.ic_tab_history_normal, R.drawable.ic_tab_history_selected);
        Drawable drawable2 = getDrawable(R.drawable.ic_tab_nearby_normal, R.drawable.ic_tab_nearby_selected);
        Drawable drawable3 = getDrawable(R.drawable.ic_tab_collect_normal, R.drawable.ic_tab_collect_selected);
        if (this.land) {
            getMBinding().vHistory.getLayoutParams().height = getResources().getDimensionPixelSize(R.dimen.dp_42);
            getMBinding().vNearby.getLayoutParams().height = getResources().getDimensionPixelSize(R.dimen.dp_42);
            getMBinding().vCollect.getLayoutParams().height = getResources().getDimensionPixelSize(R.dimen.dp_42);
            getMBinding().tvHistory.setCompoundDrawables(drawable, null, null, null);
            getMBinding().tvNearby.setCompoundDrawables(drawable2, null, null, null);
            getMBinding().tvCollect.setCompoundDrawables(drawable3, null, null, null);
            return;
        }
        getMBinding().vHistory.getLayoutParams().height = getResources().getDimensionPixelSize(R.dimen.dp_54);
        getMBinding().vNearby.getLayoutParams().height = getResources().getDimensionPixelSize(R.dimen.dp_54);
        getMBinding().vCollect.getLayoutParams().height = getResources().getDimensionPixelSize(R.dimen.dp_54);
        getMBinding().tvHistory.setCompoundDrawables(null, drawable, null, null);
        getMBinding().tvNearby.setCompoundDrawables(null, drawable2, null, null);
        getMBinding().tvCollect.setCompoundDrawables(null, drawable3, null, null);
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    public final void init() {
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        SearchSuggestAdapter searchSuggestAdapter = null;
        if (carbitMapSDK.isSearchBox()) {
            getMBinding().toolbar.setRightBtnText(null);
        } else {
            getMBinding().toolbar.setRightBtnText(getContext().getResources().getString(R.string.search_title));
        }
        if (CarbitMapModeManager.isFullView) {
            TranslucentStatusUtil.applyStatusBarMargin(getMBinding().toolbar, 0);
        }
        getMBinding().pager.setAdapter(new SearchPagerAdapter(this.group, this.land));
        getMBinding().toolbar.getEditTextView().getEditText().setImeOptions(carbitMapSDK.isSearchBox() ? 1 : 3);
        getMBinding().toolbar.getEditTextView().getEditText().setInputType(1);
        getMBinding().toolbar.getEditTextView().getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.carbit.map.sdk.ui.view.search.SearchView.init.1
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(@Nullable TextView v6, int actionId, @Nullable KeyEvent event) {
                if (actionId != 3) {
                    return false;
                }
                SearchView.this.getMBinding().toolbar.getRightTextButton().performClick();
                return true;
            }
        });
        getMBinding().toolbar.getEditTextView().getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.carbit.map.sdk.ui.view.search.b0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z6) {
                SearchView.m1651init$lambda0(this.f2099a, view, z6);
            }
        });
        getMBinding().toolbar.setToolbarBackClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.search.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchView.m1652init$lambda1(this.f2101b, view);
            }
        });
        updateTabTitle();
        getMBinding().vHistory.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.search.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchView.m1653init$lambda2(this.f2103b, view);
            }
        });
        getMBinding().vNearby.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.search.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchView.m1654init$lambda3(this.f2105b, view);
            }
        });
        getMBinding().vCollect.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.search.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchView.m1655init$lambda4(this.f2107b, view);
            }
        });
        this.mAdapter = new SearchAdapter();
        this.mSuggestAdapter = new SearchSuggestAdapter();
        ViewSearchBinding mBinding = getMBinding();
        SearchSuggestAdapter searchSuggestAdapter2 = this.mSuggestAdapter;
        if (searchSuggestAdapter2 == null) {
            Intrinsics.B("mSuggestAdapter");
            searchSuggestAdapter2 = null;
        }
        mBinding.setAdapter(searchSuggestAdapter2);
        getMBinding().recycler.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.carbit.map.sdk.ui.view.search.SearchView.init.7
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NotNull RecyclerView recyclerView, int newState) {
                Intrinsics.j(recyclerView, "recyclerView");
                if (newState == 1) {
                    SearchView searchView = SearchView.this;
                    searchView.hideSoftInput(searchView.getMBinding().toolbar.getEditTextView().getEditText());
                }
            }
        });
        getMBinding().toolbar.setAfterTextChanged(new TextViewBindingAdapter.AfterTextChanged() { // from class: com.carbit.map.sdk.ui.view.search.g0
            @Override // androidx.databinding.adapters.TextViewBindingAdapter.AfterTextChanged
            public final void afterTextChanged(Editable editable) {
                SearchView.m1656init$lambda5(this.f2109a, editable);
            }
        });
        getMBinding().pager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.carbit.map.sdk.ui.view.search.SearchView.init.9
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int state) {
                SearchView.this.getMBinding().toolbar.getEditTextView().getEditText().clearFocus();
                super.onPageScrollStateChanged(state);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                SearchView.this.getMBinding().toolbar.getEditTextView().getEditText().clearFocus();
                SearchView searchView = SearchView.this;
                searchView.hideSoftInput(searchView.getMBinding().toolbar.getEditTextView().getEditText());
                SearchView.this.getMBinding().setTabSelected(Integer.valueOf(position));
                if (position < 2) {
                    SearchView.this.isAddHomeAddress = false;
                    SearchView.this.isAddCompanyAddress = false;
                }
            }
        });
        getMBinding().toolbar.getRightTextButton().setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.search.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchView.m1657init$lambda6(this.f2110b, view);
            }
        });
        SearchSuggestAdapter searchSuggestAdapter3 = this.mSuggestAdapter;
        if (searchSuggestAdapter3 == null) {
            Intrinsics.B("mSuggestAdapter");
        } else {
            searchSuggestAdapter = searchSuggestAdapter3;
        }
        searchSuggestAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.carbit.map.sdk.ui.view.search.i0
            @Override // com.carbit.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                SearchView.m1658init$lambda9(this.f2112a, baseQuickAdapter, view, i7);
            }
        });
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        EventBus.getDefault().register(this);
        super.onAttachedToWindow();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public boolean onBackPressed() {
        if (!this.isAddHomeAddress && !this.isAddCompanyAddress) {
            if (getMBinding().toolbar.getEditTextView().onBackPressed()) {
                return super.onBackPressed();
            }
            return false;
        }
        getMBinding().setShowRecycler(Boolean.FALSE);
        this.isAddHomeAddress = false;
        this.isAddCompanyAddress = false;
        getMBinding().toolbar.getEditTextView().clear();
        hideSoftInput(getMBinding().toolbar.getEditTextView().getEditText());
        return false;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        EventBus.getDefault().unregister(this);
        hideSoftInput(getMBinding().toolbar.getEditTextView().getEditText());
        super.onDetachedFromWindow();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent event) {
        Intrinsics.j(event, "event");
        switch (WhenMappings.$EnumSwitchMapping$0[event.getType().ordinal()]) {
            case 1:
            case 2:
                finish();
                break;
            case 3:
            case 4:
            case 5:
                getMBinding().toolbar.getEditTextView().getEditText().clearFocus();
                hideSoftInput(getMBinding().toolbar.getEditTextView().getEditText());
                break;
            case 6:
                getMBinding().setShowRecycler(Boolean.TRUE);
                this.isAddHomeAddress = true;
                break;
            case 7:
                getMBinding().setShowRecycler(Boolean.TRUE);
                this.isAddCompanyAddress = true;
                break;
            case 8:
                updateCollectTopItem((SearchResultItem) event.getSerializable());
                getMBinding().toolbar.getEditTextView().getEditText().clearFocus();
                hideSoftInput(getMBinding().toolbar.getEditTextView().getEditText());
                break;
        }
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onThemeUpdate() {
        super.onThemeUpdate();
        updateTabTitle();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, false, false, 12, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchView(@NotNull Context context, @Nullable AttributeSet attributeSet, boolean z6) {
        this(context, attributeSet, z6, false, 8, null);
        Intrinsics.j(context, "context");
    }

    public /* synthetic */ SearchView(Context context, AttributeSet attributeSet, boolean z6, boolean z7, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, (i7 & 4) != 0 ? false : z6, (i7 & 8) != 0 ? true : z7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchView(@NotNull Context context, @Nullable AttributeSet attributeSet, boolean z6, boolean z7) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        this.group = z6;
        this.land = z7;
        this.startTime = new Date().getTime();
        inflate(R.layout.view_search);
        init();
        this.searchRunnable = new Runnable() { // from class: com.carbit.map.sdk.ui.view.search.a0
            @Override // java.lang.Runnable
            public final void run() {
                SearchView.m1659searchRunnable$lambda10(this.f2097b);
            }
        };
    }
}
