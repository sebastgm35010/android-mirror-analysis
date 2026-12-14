package com.carbit.map.sdk.ui.view.track;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.http.data.ApiRequest;
import com.carbit.http.data.ApiResponse;
import com.carbit.http.data.ApiResponseCallback;
import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.listener.OnItemClickListener;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.CarbitMapSDKKt;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ItemEmptyViewBinding;
import com.carbit.map.sdk.databinding.ViewExploreBinding;
import com.carbit.map.sdk.entity.ExploreData;
import com.carbit.map.sdk.entity.ExploreItem;
import com.carbit.map.sdk.entity.ExploreRequest;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.service.MapServiceKt;
import com.carbit.map.sdk.ui.adapter.track.ExploreAdapter;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.utils.CarbitMapModeManager;
import com.carbit.map.sdk.utils.MapSettingUtil;
import com.lxj.xpopup.impl.LoadingPopupView;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\bH\u0002J\b\u0010!\u001a\u00020\u001fH\u0002J\b\u0010\"\u001a\u00020\u001fH\u0002J\b\u0010#\u001a\u00020\u001fH\u0014J\b\u0010$\u001a\u00020\u001fH\u0014J\u0010\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020'H\u0007J\u0010\u0010(\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\rH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R&\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8B@BX\u0082\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\u0016\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b8B@BX\u0082\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR&\u0010\u001b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b8B@BX\u0082\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001a¨\u0006*"}, d2 = {"Lcom/carbit/map/sdk/ui/view/track/ExploreView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewExploreBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "land", "", "(Landroid/content/Context;Landroid/util/AttributeSet;Z)V", "TAG", "", EasyDriveProp.VALUE, "", "filterPosition", "getFilterPosition", "()I", "setFilterPosition", "(I)V", "mAdapter", "Lcom/carbit/map/sdk/ui/adapter/track/ExploreAdapter;", "page", "pointSwitch", "getPointSwitch", "()Z", "setPointSwitch", "(Z)V", "trackSwitch", "getTrackSwitch", "setTrackSwitch", "clickable", "", "b", "getData", "initView", "onAttachedToWindow", "onDetachedFromWindow", "onMessageEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/carbit/map/sdk/eventbus/MessageEvent;", "setFilter", "position", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ExploreView extends CustomView<ViewExploreBinding> {

    @NotNull
    private final String TAG;
    private int filterPosition;
    private final boolean land;
    private ExploreAdapter mAdapter;
    private int page;
    private boolean pointSwitch;
    private boolean trackSwitch;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MessageType.values().length];
            iArr[MessageType.MODIFY_EXPLORE_ITEM.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExploreView(@NotNull Context context) {
        this(context, null, false, 6, null);
        Intrinsics.j(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clickable(boolean b7) {
        getMBinding().tvTracks.setClickable(b7);
        getMBinding().tvPoints.setClickable(b7);
        getMBinding().tvFilter.setClickable(b7);
    }

    private final void getData() {
        final String str;
        String str2;
        clickable(false);
        if (this.page == 0) {
            getMBinding().layoutRefresh.setEnableLoadMore(false);
        }
        int filterPosition = getFilterPosition();
        if (filterPosition != 0) {
            str = filterPosition != 1 ? "like_num" : "rate_num";
        } else {
            str = "upload_time";
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ExploreAdapter exploreAdapter = null;
        if (getTrackSwitch()) {
            str2 = getPointSwitch() ? null : "track";
        } else {
            if (!getPointSwitch()) {
                ExploreAdapter exploreAdapter2 = this.mAdapter;
                if (exploreAdapter2 == null) {
                    Intrinsics.B("mAdapter");
                    exploreAdapter2 = null;
                }
                exploreAdapter2.getData().clear();
                ExploreAdapter exploreAdapter3 = this.mAdapter;
                if (exploreAdapter3 == null) {
                    Intrinsics.B("mAdapter");
                } else {
                    exploreAdapter = exploreAdapter3;
                }
                exploreAdapter.notifyDataSetChanged();
                clickable(true);
                return;
            }
            str2 = TilequeryCriteria.TILEQUERY_GEOMETRY_POINT;
        }
        objectRef.f49119b = str2;
        CarbitMapSDKKt.verifyNetWork$default(null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExploreView.getData.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1688invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1688invoke() {
                ExploreView.this.finish();
            }
        }, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExploreView.getData.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1689invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1689invoke() {
                final ExploreView exploreView = ExploreView.this;
                final String str3 = str;
                final Ref.ObjectRef<String> objectRef2 = objectRef;
                CarbitMapSDKKt.needAccountLogin(new Function3<String, String, String, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExploreView.getData.2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((String) obj, (String) obj2, (String) obj3);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull final String userId, @Nullable String str4, @Nullable String str5) {
                        Intrinsics.j(userId, "userId");
                        final ExploreView exploreView2 = exploreView;
                        final String str6 = str3;
                        final Ref.ObjectRef<String> objectRef3 = objectRef2;
                        CarbitMapSDKKt.verifyAccountToken(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExploreView.getData.2.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m1690invoke();
                                return Unit.f48771a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m1690invoke() {
                                final LoadingPopupView loadingPopupViewShowLoadingDialog$default = exploreView2.page == 0 ? XPopupUtil.showLoadingDialog$default(XPopupUtil.INSTANCE, null, 1, null) : null;
                                Call<ApiResponse<ExploreData>> explore = MapServiceKt.createMapService().getExplore(new ApiRequest<>("list", new ExploreRequest(userId, exploreView2.page, str6, (String) objectRef3.f49119b, null, 16, null)));
                                final ExploreView exploreView3 = exploreView2;
                                Function2<Integer, String, Unit> function2 = new Function2<Integer, String, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExploreView.getData.2.1.1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke(((Number) obj).intValue(), (String) obj2);
                                        return Unit.f48771a;
                                    }

                                    public final void invoke(int i7, @NotNull String noName_1) {
                                        Intrinsics.j(noName_1, "$noName_1");
                                        XPopupUtil.INSTANCE.dismissLoadingDialog(loadingPopupViewShowLoadingDialog$default);
                                        exploreView3.clickable(true);
                                        exploreView3.getMBinding().layoutRefresh.finishLoadMore();
                                    }
                                };
                                final ExploreView exploreView4 = exploreView2;
                                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExploreView.getData.2.1.1.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m1691invoke();
                                        return Unit.f48771a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m1691invoke() {
                                        exploreView4.getMBinding().layoutRefresh.finishLoadMore();
                                        CarbitMapSDK.INSTANCE.setLoginUserInfo(null);
                                        XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                                        xPopupUtil.dismissLoadingDialog(loadingPopupViewShowLoadingDialog$default);
                                        exploreView4.clickable(true);
                                        xPopupUtil.showToast(R.string.group_error_code_1015);
                                        exploreView4.finish();
                                    }
                                };
                                final ExploreView exploreView5 = exploreView2;
                                explore.enqueue(new ApiResponseCallback(function2, function0, new Function1<ExploreData, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExploreView.getData.2.1.1.3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((ExploreData) obj);
                                        return Unit.f48771a;
                                    }

                                    public final void invoke(@Nullable ExploreData exploreData) {
                                        exploreView5.getMBinding().layoutRefresh.finishLoadMore();
                                        XPopupUtil.INSTANCE.dismissLoadingDialog(loadingPopupViewShowLoadingDialog$default);
                                        exploreView5.clickable(true);
                                        ExploreAdapter exploreAdapter4 = null;
                                        List<ExploreItem> list = exploreData == null ? null : exploreData.getList();
                                        if (list == null || list.isEmpty()) {
                                            exploreView5.getMBinding().layoutRefresh.setEnableLoadMore(false);
                                        } else {
                                            if (exploreView5.page == 0) {
                                                ExploreAdapter exploreAdapter5 = exploreView5.mAdapter;
                                                if (exploreAdapter5 == null) {
                                                    Intrinsics.B("mAdapter");
                                                    exploreAdapter5 = null;
                                                }
                                                exploreAdapter5.getData().clear();
                                            }
                                            ExploreAdapter exploreAdapter6 = exploreView5.mAdapter;
                                            if (exploreAdapter6 == null) {
                                                Intrinsics.B("mAdapter");
                                                exploreAdapter6 = null;
                                            }
                                            List<T> data = exploreAdapter6.getData();
                                            List<ExploreItem> list2 = exploreData == null ? null : exploreData.getList();
                                            Intrinsics.g(list2);
                                            data.addAll(CollectionsKt___CollectionsKt.U0(list2));
                                            ExploreAdapter exploreAdapter7 = exploreView5.mAdapter;
                                            if (exploreAdapter7 == null) {
                                                Intrinsics.B("mAdapter");
                                            } else {
                                                exploreAdapter4 = exploreAdapter7;
                                            }
                                            exploreAdapter4.notifyDataSetChanged();
                                            exploreView5.getMBinding().layoutRefresh.setEnableLoadMore(true);
                                        }
                                        exploreView5.page++;
                                    }
                                }));
                            }
                        });
                    }
                });
            }
        }, 1, null);
    }

    private final int getFilterPosition() {
        return MapSettingUtil.INSTANCE.getExploreFilterType();
    }

    private final boolean getPointSwitch() {
        return MapSettingUtil.INSTANCE.getExplorePointSwitch();
    }

    private final boolean getTrackSwitch() {
        return MapSettingUtil.INSTANCE.getExploreTrackSwitch();
    }

    private final void initView() {
        getMBinding().layoutRefresh.setEnableRefresh(false);
        getMBinding().layoutRefresh.setEnableLoadMore(false);
        getMBinding().setShowFilter(Boolean.FALSE);
        final String[] stringArray = getResources().getStringArray(R.array.array_filter);
        Intrinsics.i(stringArray, "resources.getStringArray(R.array.array_filter)");
        getMBinding().setFilter(stringArray[getFilterPosition()]);
        getMBinding().tvFilter.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExploreView.m1678initView$lambda0(this.f2154b, view);
            }
        });
        getMBinding().tvFilterTime.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExploreView.m1679initView$lambda1(this.f2155b, stringArray, view);
            }
        });
        getMBinding().tvFilterRating.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExploreView.m1680initView$lambda2(this.f2159b, stringArray, view);
            }
        });
        getMBinding().tvFilterLikes.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExploreView.m1681initView$lambda3(this.f2163b, stringArray, view);
            }
        });
        getMBinding().setTrackSwitch(Boolean.valueOf(getTrackSwitch()));
        getMBinding().setPointSwitch(Boolean.valueOf(getPointSwitch()));
        getMBinding().tvTracks.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExploreView.m1682initView$lambda4(this.f2166b, view);
            }
        });
        getMBinding().tvPoints.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExploreView.m1683initView$lambda5(this.f2170b, view);
            }
        });
        getMBinding().toolbar.setOnTouchListener(new View.OnTouchListener() { // from class: com.carbit.map.sdk.ui.view.track.m
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return ExploreView.m1684initView$lambda6(this.f2173b, view, motionEvent);
            }
        });
        getMBinding().recyclerView.setOnTouchListener(new View.OnTouchListener() { // from class: com.carbit.map.sdk.ui.view.track.n
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return ExploreView.m1685initView$lambda7(this.f2177b, view, motionEvent);
            }
        });
        this.mAdapter = new ExploreAdapter(this.land);
        ViewExploreBinding mBinding = getMBinding();
        ExploreAdapter exploreAdapter = this.mAdapter;
        ExploreAdapter exploreAdapter2 = null;
        if (exploreAdapter == null) {
            Intrinsics.B("mAdapter");
            exploreAdapter = null;
        }
        mBinding.setAdapter(exploreAdapter);
        ExploreAdapter exploreAdapter3 = this.mAdapter;
        if (exploreAdapter3 == null) {
            Intrinsics.B("mAdapter");
            exploreAdapter3 = null;
        }
        exploreAdapter3.setOnItemClickListener(new OnItemClickListener() { // from class: com.carbit.map.sdk.ui.view.track.o
            @Override // com.carbit.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                ExploreView.m1686initView$lambda8(this.f2179a, baseQuickAdapter, view, i7);
            }
        });
        ItemEmptyViewBinding itemEmptyViewBindingInflate = ItemEmptyViewBinding.inflate(LayoutInflater.from(getContext()));
        Intrinsics.i(itemEmptyViewBindingInflate, "inflate(inflater)");
        itemEmptyViewBindingInflate.setText(getResources().getString(R.string.saved_no_data));
        ExploreAdapter exploreAdapter4 = this.mAdapter;
        if (exploreAdapter4 == null) {
            Intrinsics.B("mAdapter");
        } else {
            exploreAdapter2 = exploreAdapter4;
        }
        View root = itemEmptyViewBindingInflate.getRoot();
        Intrinsics.i(root, "emptyViewBinding.root");
        exploreAdapter2.setEmptyView(root);
        getData();
        getMBinding().layoutRefresh.setOnLoadMoreListener(new OnLoadMoreListener() { // from class: com.carbit.map.sdk.ui.view.track.p
            @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout refreshLayout) {
                ExploreView.m1687initView$lambda9(this.f2181b, refreshLayout);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-0, reason: not valid java name */
    public static final void m1678initView$lambda0(ExploreView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        ViewExploreBinding mBinding = this$0.getMBinding();
        Boolean showFilter = this$0.getMBinding().getShowFilter();
        Intrinsics.g(showFilter);
        mBinding.setShowFilter(Boolean.valueOf(!showFilter.booleanValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-1, reason: not valid java name */
    public static final void m1679initView$lambda1(ExploreView this$0, String[] filterArray, View view) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(filterArray, "$filterArray");
        this$0.getMBinding().setFilter(filterArray[0]);
        this$0.setFilter(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-2, reason: not valid java name */
    public static final void m1680initView$lambda2(ExploreView this$0, String[] filterArray, View view) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(filterArray, "$filterArray");
        this$0.getMBinding().setFilter(filterArray[1]);
        this$0.setFilter(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-3, reason: not valid java name */
    public static final void m1681initView$lambda3(ExploreView this$0, String[] filterArray, View view) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(filterArray, "$filterArray");
        this$0.getMBinding().setFilter(filterArray[2]);
        this$0.setFilter(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-4, reason: not valid java name */
    public static final void m1682initView$lambda4(ExploreView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        ViewExploreBinding mBinding = this$0.getMBinding();
        Boolean trackSwitch = this$0.getMBinding().getTrackSwitch();
        Intrinsics.g(trackSwitch);
        mBinding.setTrackSwitch(Boolean.valueOf(!trackSwitch.booleanValue()));
        Boolean trackSwitch2 = this$0.getMBinding().getTrackSwitch();
        Intrinsics.g(trackSwitch2);
        Intrinsics.i(trackSwitch2, "mBinding.trackSwitch!!");
        this$0.setTrackSwitch(trackSwitch2.booleanValue());
        this$0.page = 0;
        this$0.getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-5, reason: not valid java name */
    public static final void m1683initView$lambda5(ExploreView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        ViewExploreBinding mBinding = this$0.getMBinding();
        Boolean pointSwitch = this$0.getMBinding().getPointSwitch();
        Intrinsics.g(pointSwitch);
        mBinding.setPointSwitch(Boolean.valueOf(!pointSwitch.booleanValue()));
        Boolean pointSwitch2 = this$0.getMBinding().getPointSwitch();
        Intrinsics.g(pointSwitch2);
        Intrinsics.i(pointSwitch2, "mBinding.pointSwitch!!");
        this$0.setPointSwitch(pointSwitch2.booleanValue());
        this$0.page = 0;
        this$0.getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-6, reason: not valid java name */
    public static final boolean m1684initView$lambda6(ExploreView this$0, View view, MotionEvent motionEvent) {
        Intrinsics.j(this$0, "this$0");
        this$0.getMBinding().setShowFilter(Boolean.FALSE);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-7, reason: not valid java name */
    public static final boolean m1685initView$lambda7(ExploreView this$0, View view, MotionEvent motionEvent) {
        Intrinsics.j(this$0, "this$0");
        this$0.getMBinding().setShowFilter(Boolean.FALSE);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-8, reason: not valid java name */
    public static final void m1686initView$lambda8(final ExploreView this$0, BaseQuickAdapter noName_0, View noName_1, final int i7) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(noName_0, "$noName_0");
        Intrinsics.j(noName_1, "$noName_1");
        this$0.getMBinding().setShowFilter(Boolean.FALSE);
        CarbitMapSDKKt.verifyOfflineRights$default(true, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExploreView$initView$9$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1692invoke();
                return Unit.f48771a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1692invoke() {
                ExploreAdapter exploreAdapter = this.this$0.mAdapter;
                if (exploreAdapter == null) {
                    Intrinsics.B("mAdapter");
                    exploreAdapter = null;
                }
                ExploreItem exploreItem = (ExploreItem) exploreAdapter.getItem(i7);
                if (exploreItem.getItemType() == 0) {
                    String code = exploreItem.getCode();
                    if (code == null) {
                        return;
                    }
                    EventBus.getDefault().post(new MessageEvent(MessageType.SHOW_EXPLORE_TRACK).put(code));
                    return;
                }
                String id = exploreItem.getId();
                if (id == null) {
                    return;
                }
                EventBus.getDefault().post(new MessageEvent(MessageType.SHOW_EXPLORE_POINT).put(id));
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-9, reason: not valid java name */
    public static final void m1687initView$lambda9(ExploreView this$0, RefreshLayout it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        this$0.getData();
    }

    private final void setFilter(int position) {
        setFilterPosition(position);
        getMBinding().setShowFilter(Boolean.FALSE);
        this.page = 0;
        getData();
    }

    private final void setFilterPosition(int i7) {
        MapSettingUtil.INSTANCE.setExploreFilterType(i7);
        this.filterPosition = i7;
    }

    private final void setPointSwitch(boolean z6) {
        MapSettingUtil.INSTANCE.setExplorePointSwitch(z6);
        this.pointSwitch = z6;
    }

    private final void setTrackSwitch(boolean z6) {
        MapSettingUtil.INSTANCE.setExploreTrackSwitch(z6);
        this.trackSwitch = z6;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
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
            ExploreItem exploreItem = (ExploreItem) event.getSerializable();
            ExploreAdapter exploreAdapter = this.mAdapter;
            if (exploreAdapter == null) {
                Intrinsics.B("mAdapter");
                exploreAdapter = null;
            }
            int i7 = 0;
            for (T t6 : exploreAdapter.getData()) {
                int i8 = i7 + 1;
                if (Intrinsics.e(t6.getId(), exploreItem.getId())) {
                    t6.setRateNum(exploreItem.getRateNum());
                    t6.setLikeNum(exploreItem.getLikeNum());
                    ExploreAdapter exploreAdapter2 = this.mAdapter;
                    if (exploreAdapter2 == null) {
                        Intrinsics.B("mAdapter");
                        exploreAdapter2 = null;
                    }
                    exploreAdapter2.notifyItemChanged(i7);
                }
                i7 = i8;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExploreView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, false, 4, null);
        Intrinsics.j(context, "context");
    }

    public /* synthetic */ ExploreView(Context context, AttributeSet attributeSet, boolean z6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, (i7 & 4) != 0 ? true : z6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExploreView(@NotNull Context context, @Nullable AttributeSet attributeSet, boolean z6) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        this.land = z6;
        this.TAG = "ExploreView";
        this.trackSwitch = true;
        this.pointSwitch = true;
        inflate(R.layout.view_explore);
        initView();
        if (CarbitMapModeManager.isFullView) {
            TranslucentStatusUtil.applyStatusBarMargin(getMBinding().toolbar, 0);
            TranslucentStatusUtil.applyStatusBarMargin(findViewById(R.id.tv_filter_label), 0);
            TranslucentStatusUtil.applyStatusBarMargin(findViewById(R.id.tv_filter), 0);
        }
    }
}
