package com.carbit.map.sdk.ui.view.track;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.http.data.ApiRequest;
import com.carbit.http.data.ApiResponse;
import com.carbit.http.data.ApiResponseCallback;
import com.carbit.map.sdk.CarbitMapSDKKt;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewExploreTrackDetailBinding;
import com.carbit.map.sdk.db.controller.TrackController;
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
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0013\u001a\u00020\u0014H\u0016R(\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/carbit/map/sdk/ui/view/track/ExploreTrackDetailView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewExploreTrackDetailBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "toolbar", "Lcom/carbit/map/sdk/ui/view/common/ToolbarView;", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/carbit/map/sdk/ui/view/common/ToolbarView;)V", EasyDriveProp.VALUE, "Lcom/carbit/map/sdk/entity/ExploreItem;", "item", "getItem", "()Lcom/carbit/map/sdk/entity/ExploreItem;", "setItem", "(Lcom/carbit/map/sdk/entity/ExploreItem;)V", "getToolbar", "()Lcom/carbit/map/sdk/ui/view/common/ToolbarView;", "setToolbarView", "", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ExploreTrackDetailView extends CustomView<ViewExploreTrackDetailBinding> {

    @NotNull
    public static final String TAG = "ExploreTrackDetailView";

    @Nullable
    private ExploreItem item;

    @NotNull
    private final ToolbarView toolbar;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExploreTrackDetailView(@NotNull Context context, @NotNull ToolbarView toolbar) {
        this(context, null, toolbar, 2, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(toolbar, "toolbar");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    public static final void m1669_init_$lambda0(final ExploreTrackDetailView this$0, Context context, View view) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(context, "$context");
        ExploreItem item = this$0.getItem();
        if (item != null && item.getIRate() == 1) {
            XPopupUtil.INSTANCE.showToast(R.string.rate_fail);
            return;
        }
        XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
        RatingBarConfirmPopupViewKt.showRatingBarConfirm(xPopupUtil, context, (48 & 2) != 0 ? null : context.getString(R.string.explore_rate), (48 & 4) != 0 ? null : context.getString(R.string.mapbox_ok), (48 & 8) != 0 ? null : context.getString(R.string.mapbox_cancel), (48 & 16) != 0 ? 0 : 0, (48 & 32) != 0 ? null : null, new Function1<Float, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExploreTrackDetailView$1$1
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
                final ExploreTrackDetailView exploreTrackDetailView = this.this$0;
                CarbitMapSDKKt.verifyNetWork$default(null, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExploreTrackDetailView$1$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1672invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1672invoke() {
                        final ExploreTrackDetailView exploreTrackDetailView2 = exploreTrackDetailView;
                        final float f8 = f7;
                        CarbitMapSDKKt.needAccountLogin(new Function3<String, String, String, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExploreTrackDetailView.1.1.1.1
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
                                final ExploreTrackDetailView exploreTrackDetailView3 = exploreTrackDetailView2;
                                final float f9 = f8;
                                CarbitMapSDKKt.verifyAccountToken(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExploreTrackDetailView.1.1.1.1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m1673invoke();
                                        return Unit.f48771a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m1673invoke() {
                                        MapService mapServiceCreateMapService = MapServiceKt.createMapService();
                                        String str3 = userId;
                                        ExploreItem item2 = exploreTrackDetailView3.getItem();
                                        Call<ApiResponse<ExploreTrackData>> callRate = mapServiceCreateMapService.rate(new ApiRequest<>("rate", new RateOrLikeRequest("track", str3, item2 == null ? null : item2.getId(), Float.valueOf(f9))));
                                        C00811 c00811 = new Function2<Integer, String, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExploreTrackDetailView.1.1.1.1.1.1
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
                                        AnonymousClass2 anonymousClass2 = new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExploreTrackDetailView.1.1.1.1.1.2
                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                m1674invoke();
                                                return Unit.f48771a;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                            public final void m1674invoke() {
                                                XPopupUtil.INSTANCE.showToast(R.string.group_error_code_1015);
                                            }
                                        };
                                        final ExploreTrackDetailView exploreTrackDetailView4 = exploreTrackDetailView3;
                                        callRate.enqueue(new ApiResponseCallback(c00811, anonymousClass2, new Function1<ExploreTrackData, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExploreTrackDetailView.1.1.1.1.1.3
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
                                                ExploreTrackDetailView exploreTrackDetailView5 = exploreTrackDetailView4;
                                                ExploreItem item3 = exploreTrackDetailView5.getItem();
                                                if (item3 != null) {
                                                    item3.setIRate(1);
                                                }
                                                ExploreItem item4 = exploreTrackDetailView5.getItem();
                                                if (item4 != null) {
                                                    item4.setRateNum(info.getRateNum());
                                                }
                                                RatingBar ratingBar = exploreTrackDetailView5.getMBinding().ratingRate;
                                                ExploreItem item5 = exploreTrackDetailView5.getItem();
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
    public static final void m1670_init_$lambda2(ExploreTrackDetailView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        try {
            ExploreItem item = this$0.getItem();
            if (item == null) {
                return;
            }
            TrackController trackController = TrackController.INSTANCE;
            String code = item.getCode();
            Intrinsics.g(code);
            String name = item.getName();
            Intrinsics.g(name);
            String userId = item.getUserId();
            Intrinsics.g(userId);
            String userName = item.getUserName();
            String userAvatar = item.getUserAvatar();
            long createTimestamp = item.getCreateTimestamp();
            Double trackDistance = item.getTrackDistance();
            Intrinsics.g(trackDistance);
            double dDoubleValue = trackDistance.doubleValue();
            Long trackDuration = item.getTrackDuration();
            Intrinsics.g(trackDuration);
            long jLongValue = trackDuration.longValue();
            String strM1376getTrackGeojson = item.m1376getTrackGeojson();
            Intrinsics.g(strM1376getTrackGeojson);
            trackController.add(code, name, userId, userName, userAvatar, createTimestamp, dDoubleValue, jLongValue, strM1376getTrackGeojson, true);
            EventBus eventBus = EventBus.getDefault();
            MessageEvent messageEvent = new MessageEvent(MessageType.MODIFY_TRACK_DETAIL);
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
    public static final void m1671_init_$lambda3(final ExploreTrackDetailView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        CarbitMapSDKKt.verifyNetWork$default(null, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExploreTrackDetailView$3$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1675invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1675invoke() {
                final ExploreTrackDetailView exploreTrackDetailView = this.this$0;
                CarbitMapSDKKt.needAccountLogin(new Function3<String, String, String, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExploreTrackDetailView$3$1.1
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
                        final ExploreTrackDetailView exploreTrackDetailView2 = exploreTrackDetailView;
                        CarbitMapSDKKt.verifyAccountToken(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExploreTrackDetailView.3.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m1676invoke();
                                return Unit.f48771a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m1676invoke() {
                                MapService mapServiceCreateMapService = MapServiceKt.createMapService();
                                String str3 = userId;
                                ExploreItem item = exploreTrackDetailView2.getItem();
                                Call<ApiResponse<ExploreTrackData>> callLike = mapServiceCreateMapService.like(new ApiRequest<>("like", new RateOrLikeRequest("track", str3, item == null ? null : item.getId(), null, 8, null)));
                                C00831 c00831 = new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExploreTrackDetailView.3.1.1.1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m1677invoke();
                                        return Unit.f48771a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m1677invoke() {
                                        XPopupUtil.INSTANCE.showToast(R.string.group_error_code_1015);
                                    }
                                };
                                final ExploreTrackDetailView exploreTrackDetailView3 = exploreTrackDetailView2;
                                callLike.enqueue(new ApiResponseCallback(null, c00831, new Function1<ExploreTrackData, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ExploreTrackDetailView.3.1.1.1.2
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
                                        ExploreTrackDetailView exploreTrackDetailView4 = exploreTrackDetailView3;
                                        ExploreItem item2 = exploreTrackDetailView4.getItem();
                                        if (item2 != null) {
                                            item2.setILike(info.getILike());
                                        }
                                        ExploreItem item3 = exploreTrackDetailView4.getItem();
                                        if (item3 != null) {
                                            item3.setLikeNum(info.getLikeNum());
                                        }
                                        exploreTrackDetailView4.getMBinding().setItem(exploreTrackDetailView4.getItem());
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
        getToolbar().setTitle(R.string.explore_title);
    }

    public /* synthetic */ ExploreTrackDetailView(Context context, AttributeSet attributeSet, ToolbarView toolbarView, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, toolbarView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExploreTrackDetailView(@NotNull final Context context, @Nullable AttributeSet attributeSet, @NotNull ToolbarView toolbar) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(toolbar, "toolbar");
        this.toolbar = toolbar;
        inflate(R.layout.view_explore_track_detail);
        getMBinding().vgRate.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExploreTrackDetailView.m1669_init_$lambda0(this.f2145b, context, view);
            }
        });
        getMBinding().btnSave.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExploreTrackDetailView.m1670_init_$lambda2(this.f2149b, view);
            }
        });
        getMBinding().btnLike.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExploreTrackDetailView.m1671_init_$lambda3(this.f2152b, view);
            }
        });
        setToolbarView();
    }
}
