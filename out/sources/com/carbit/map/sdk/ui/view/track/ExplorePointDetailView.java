package com.carbit.map.sdk.ui.view.track;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.http.data.ApiRequest;
import com.carbit.http.data.ApiResponse;
import com.carbit.http.data.ApiResponseCallback;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.CarbitMapSDKKt;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewExplorePointDetailBinding;
import com.carbit.map.sdk.db.controller.WayPointController;
import com.carbit.map.sdk.db.entity.WayPointEntity;
import com.carbit.map.sdk.entity.ExploreItem;
import com.carbit.map.sdk.entity.ExploreTrackData;
import com.carbit.map.sdk.entity.RateOrLikeRequest;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.service.MapService;
import com.carbit.map.sdk.service.MapServiceKt;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.ui.view.common.RatingBar;
import com.carbit.map.sdk.ui.view.common.RatingBarConfirmPopupViewKt;
import com.carbit.map.sdk.ui.view.common.ToolbarView;
import com.carbit.map.sdk.utils.CarbitMapModeManager;
import com.mapbox.api.tilequery.TilequeryCriteria;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0013\u001a\u00020\u0014H\u0016R(\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/carbit/map/sdk/ui/view/track/ExplorePointDetailView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewExplorePointDetailBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "toolbar", "Lcom/carbit/map/sdk/ui/view/common/ToolbarView;", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/carbit/map/sdk/ui/view/common/ToolbarView;)V", EasyDriveProp.VALUE, "Lcom/carbit/map/sdk/entity/ExploreItem;", "item", "getItem", "()Lcom/carbit/map/sdk/entity/ExploreItem;", "setItem", "(Lcom/carbit/map/sdk/entity/ExploreItem;)V", "getToolbar", "()Lcom/carbit/map/sdk/ui/view/common/ToolbarView;", "setToolbarView", "", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ExplorePointDetailView extends CustomView<ViewExplorePointDetailBinding> {

    @NotNull
    public static final String TAG = "ExplorePointDetailView";

    @Nullable
    private ExploreItem item;

    @NotNull
    private final ToolbarView toolbar;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExplorePointDetailView(@NotNull Context context, @NotNull ToolbarView toolbar) {
        this(context, null, toolbar, 2, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(toolbar, "toolbar");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    public static final void m1660_init_$lambda0(final ExplorePointDetailView this$0, Context context, View view) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(context, "$context");
        ExploreItem item = this$0.getItem();
        if (item != null && item.getIRate() == 1) {
            XPopupUtil.INSTANCE.showToast(R.string.rate_fail);
            return;
        }
        XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
        RatingBarConfirmPopupViewKt.showRatingBarConfirm(xPopupUtil, context, (48 & 2) != 0 ? null : context.getString(R.string.explore_rate), (48 & 4) != 0 ? null : context.getString(R.string.mapbox_ok), (48 & 8) != 0 ? null : context.getString(R.string.mapbox_cancel), (48 & 16) != 0 ? 0 : 0, (48 & 32) != 0 ? null : null, new Function1<Float, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExplorePointDetailView$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).floatValue());
                return Unit.f48771a;
            }

            public final void invoke(final float f7) {
                if (f7 == 0.0f) {
                    return;
                }
                final ExplorePointDetailView explorePointDetailView = this.this$0;
                CarbitMapSDKKt.verifyNetWork$default(null, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExplorePointDetailView$1$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1663invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1663invoke() {
                        final ExplorePointDetailView explorePointDetailView2 = explorePointDetailView;
                        final float f8 = f7;
                        CarbitMapSDKKt.needAccountLogin(new Function3<String, String, String, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExplorePointDetailView.1.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((String) obj, (String) obj2, (String) obj3);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull final String userId, @Nullable String str, @Nullable String str2) {
                                Intrinsics.j(userId, "userId");
                                final ExplorePointDetailView explorePointDetailView3 = explorePointDetailView2;
                                final float f9 = f8;
                                CarbitMapSDKKt.verifyAccountToken(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExplorePointDetailView.1.1.1.1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m1664invoke();
                                        return Unit.f48771a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m1664invoke() {
                                        MapService mapServiceCreateMapService = MapServiceKt.createMapService();
                                        String str3 = userId;
                                        ExploreItem item2 = explorePointDetailView3.getItem();
                                        Call<ApiResponse<ExploreTrackData>> callRate = mapServiceCreateMapService.rate(new ApiRequest<>("rate", new RateOrLikeRequest(TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, str3, item2 == null ? null : item2.getId(), Float.valueOf(f9))));
                                        C00761 c00761 = new Function2<Integer, String, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExplorePointDetailView.1.1.1.1.1.1
                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                invoke(((Number) obj).intValue(), (String) obj2);
                                                return Unit.f48771a;
                                            }

                                            public final void invoke(int i7, @NotNull String noName_1) {
                                                Intrinsics.j(noName_1, "$noName_1");
                                                XPopupUtil.INSTANCE.showToast(R.string.rate_fail);
                                            }
                                        };
                                        AnonymousClass2 anonymousClass2 = new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExplorePointDetailView.1.1.1.1.1.2
                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                m1665invoke();
                                                return Unit.f48771a;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                            public final void m1665invoke() {
                                                CarbitMapSDK.INSTANCE.setLoginUserInfo(null);
                                                XPopupUtil.INSTANCE.showToast(R.string.group_error_code_1015);
                                            }
                                        };
                                        final ExplorePointDetailView explorePointDetailView4 = explorePointDetailView3;
                                        callRate.enqueue(new ApiResponseCallback(c00761, anonymousClass2, new Function1<ExploreTrackData, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExplorePointDetailView.1.1.1.1.1.3
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                invoke((ExploreTrackData) obj);
                                                return Unit.f48771a;
                                            }

                                            public final void invoke(@Nullable ExploreTrackData exploreTrackData) {
                                                ExploreItem info;
                                                Double rateNum;
                                                if (exploreTrackData == null || (info = exploreTrackData.getInfo()) == null) {
                                                    return;
                                                }
                                                ExplorePointDetailView explorePointDetailView5 = explorePointDetailView4;
                                                ExploreItem item3 = explorePointDetailView5.getItem();
                                                if (item3 != null) {
                                                    item3.setIRate(1);
                                                }
                                                ExploreItem item4 = explorePointDetailView5.getItem();
                                                if (item4 != null) {
                                                    item4.setRateNum(info.getRateNum());
                                                }
                                                RatingBar ratingBar = explorePointDetailView5.getMBinding().ratingRate;
                                                ExploreItem item5 = explorePointDetailView5.getItem();
                                                float fDoubleValue = 0.0f;
                                                if (item5 != null && (rateNum = item5.getRateNum()) != null) {
                                                    fDoubleValue = (float) rateNum.doubleValue();
                                                }
                                                ratingBar.setStar(fDoubleValue);
                                                EventBus.getDefault().post(new MessageEvent(MessageType.MODIFY_EXPLORE_ITEM).put(info));
                                            }
                                        }));
                                    }
                                });
                            }
                        });
                    }
                }, 3, null);
            }
        });
        xPopupUtil.showToast(R.string.rate_tips);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-2, reason: not valid java name */
    public static final void m1661_init_$lambda2(ExplorePointDetailView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        try {
            ExploreItem item = this$0.getItem();
            if (item == null) {
                return;
            }
            WayPointController wayPointController = WayPointController.INSTANCE;
            String code = item.getCode();
            Intrinsics.g(code);
            String name = item.getName();
            Intrinsics.g(name);
            String userId = item.getUserId();
            Intrinsics.g(userId);
            String userName = item.getUserName();
            String userAvatar = item.getUserAvatar();
            long createTimestamp = item.getCreateTimestamp();
            String geojson = item.getGeojson();
            Intrinsics.g(geojson);
            wayPointController.add(new WayPointEntity(code, name, userId, userName, userAvatar, createTimestamp, geojson, false, false, true, 0L, 1408, null));
            EventBus eventBus = EventBus.getDefault();
            MessageEvent messageEvent = new MessageEvent(MessageType.MODIFY_WAY_POINT_DETAIL);
            String code2 = item.getCode();
            Intrinsics.g(code2);
            eventBus.post(messageEvent.put(code2));
            XPopupUtil.INSTANCE.showToast(R.string.share_save_success);
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-3, reason: not valid java name */
    public static final void m1662_init_$lambda3(final ExplorePointDetailView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        CarbitMapSDKKt.verifyNetWork$default(null, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExplorePointDetailView$3$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1666invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1666invoke() {
                final ExplorePointDetailView explorePointDetailView = this.this$0;
                CarbitMapSDKKt.needAccountLogin(new Function3<String, String, String, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExplorePointDetailView$3$1.1
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((String) obj, (String) obj2, (String) obj3);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull final String userId, @Nullable String str, @Nullable String str2) {
                        Intrinsics.j(userId, "userId");
                        final ExplorePointDetailView explorePointDetailView2 = explorePointDetailView;
                        CarbitMapSDKKt.verifyAccountToken(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExplorePointDetailView.3.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m1667invoke();
                                return Unit.f48771a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m1667invoke() {
                                MapService mapServiceCreateMapService = MapServiceKt.createMapService();
                                String str3 = userId;
                                ExploreItem item = explorePointDetailView2.getItem();
                                Call<ApiResponse<ExploreTrackData>> callLike = mapServiceCreateMapService.like(new ApiRequest<>("like", new RateOrLikeRequest(TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, str3, item == null ? null : item.getId(), null, 8, null)));
                                C00781 c00781 = new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExplorePointDetailView.3.1.1.1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m1668invoke();
                                        return Unit.f48771a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m1668invoke() {
                                        CarbitMapSDK.INSTANCE.setLoginUserInfo(null);
                                        XPopupUtil.INSTANCE.showToast(R.string.group_error_code_1015);
                                    }
                                };
                                final ExplorePointDetailView explorePointDetailView3 = explorePointDetailView2;
                                callLike.enqueue(new ApiResponseCallback(null, c00781, new Function1<ExploreTrackData, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExplorePointDetailView.3.1.1.1.2
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((ExploreTrackData) obj);
                                        return Unit.f48771a;
                                    }

                                    public final void invoke(@Nullable ExploreTrackData exploreTrackData) {
                                        ExploreItem info;
                                        if (exploreTrackData == null || (info = exploreTrackData.getInfo()) == null) {
                                            return;
                                        }
                                        ExplorePointDetailView explorePointDetailView4 = explorePointDetailView3;
                                        ExploreItem item2 = explorePointDetailView4.getItem();
                                        if (item2 != null) {
                                            item2.setILike(info.getILike());
                                        }
                                        ExploreItem item3 = explorePointDetailView4.getItem();
                                        if (item3 != null) {
                                            item3.setLikeNum(info.getLikeNum());
                                        }
                                        explorePointDetailView4.getMBinding().setItem(explorePointDetailView4.getItem());
                                        EventBus.getDefault().post(new MessageEvent(MessageType.MODIFY_EXPLORE_ITEM).put(info));
                                    }
                                }, 1, null));
                            }
                        });
                    }
                });
            }
        }, 3, null);
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public final ExploreItem getItem() {
        return this.item;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    @NotNull
    public ToolbarView getToolbar() {
        return this.toolbar;
    }

    public final void setItem(@Nullable ExploreItem exploreItem) {
        Double rateNum;
        getMBinding().setItem(exploreItem);
        RatingBar ratingBar = getMBinding().ratingRate;
        float fDoubleValue = 0.0f;
        if (exploreItem != null && (rateNum = exploreItem.getRateNum()) != null) {
            fDoubleValue = (float) rateNum.doubleValue();
        }
        ratingBar.setStar(fDoubleValue);
        this.item = exploreItem;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void setToolbarView() {
        super.setToolbarView();
        getToolbar().setOnBackClickListener(getBackClickListener());
        getToolbar().setTitle(R.string.explore_title);
    }

    public /* synthetic */ ExplorePointDetailView(Context context, AttributeSet attributeSet, ToolbarView toolbarView, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, toolbarView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExplorePointDetailView(@NotNull final Context context, @Nullable AttributeSet attributeSet, @NotNull ToolbarView toolbar) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(toolbar, "toolbar");
        this.toolbar = toolbar;
        inflate(R.layout.view_explore_point_detail);
        if (CarbitMapModeManager.isFullView) {
            TranslucentStatusUtil.applyStatusBarMargin(findViewById(R.id.toolbar), 0);
        }
        getMBinding().vgRate.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExplorePointDetailView.m1660_init_$lambda0(this.f2138b, context, view);
            }
        });
        getMBinding().btnSave.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExplorePointDetailView.m1661_init_$lambda2(this.f2141b, view);
            }
        });
        getMBinding().btnLike.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExplorePointDetailView.m1662_init_$lambda3(this.f2143b, view);
            }
        });
        setToolbarView();
    }
}
