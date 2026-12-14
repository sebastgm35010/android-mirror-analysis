package com.carbit.map.sdk.ui.view.track;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.SPUtils;
import com.carbit.base.utils.NumberUtilsKt;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewWayPointEditDetailBinding;
import com.carbit.map.sdk.db.controller.WayPointController;
import com.carbit.map.sdk.db.entity.WayPointEntity;
import com.carbit.map.sdk.db.entity.WayPointEntityKt;
import com.carbit.map.sdk.entity.LoginUserInfo;
import com.carbit.map.sdk.enums.InputType;
import com.carbit.map.sdk.enums.LayerColorType;
import com.carbit.map.sdk.enums.LayerIconType;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.ui.view.CarbitMapView;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.ui.view.common.CommonInputView;
import com.carbit.map.sdk.utils.IDGenerator;
import com.google.gson.JsonObject;
import com.mapbox.api.directions.v5.models.BannerComponents;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapView;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.apache.ftpserver.ftplet.FtpReply;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BE\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\b\u0010%\u001a\u00020&H\u0014J\b\u0010'\u001a\u00020&H\u0014J\u0010\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020*H\u0007J\u0006\u0010+\u001a\u00020&J\u0012\u0010,\u001a\u00020&2\b\u0010-\u001a\u0004\u0018\u00010.H\u0002J\u001a\u0010/\u001a\u00020&2\b\b\u0002\u00100\u001a\u00020\n2\u0006\u00101\u001a\u000202H\u0002J\u000e\u00103\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u00064"}, d2 = {"Lcom/carbit/map/sdk/ui/view/track/WayPointEditView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewWayPointEditDetailBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "mapView", "Lcom/mapbox/maps/MapView;", "isEdit", "", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "entity", "Lcom/carbit/map/sdk/db/entity/WayPointEntity;", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/mapbox/maps/MapView;ZLcom/mapbox/geojson/Point;Lcom/carbit/map/sdk/db/entity/WayPointEntity;)V", "count", "", "getEntity", "()Lcom/carbit/map/sdk/db/entity/WayPointEntity;", "setEntity", "(Lcom/carbit/map/sdk/db/entity/WayPointEntity;)V", "feature", "Lcom/mapbox/geojson/Feature;", "getFeature", "()Lcom/mapbox/geojson/Feature;", "setFeature", "(Lcom/mapbox/geojson/Feature;)V", "()Z", "setEdit", "(Z)V", "getMapView", "()Lcom/mapbox/maps/MapView;", "getPoint", "()Lcom/mapbox/geojson/Point;", "setPoint", "(Lcom/mapbox/geojson/Point;)V", "onAttachedToWindow", "", "onDetachedFromWindow", "onMessageEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/carbit/map/sdk/eventbus/MessageEvent;", "save", "showModifyNameDialog", "hint", "", "showModifyPointView", "isLatitude", EasyDriveProp.VALUE, "", "update", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class WayPointEditView extends CustomView<ViewWayPointEditDetailBinding> {
    private int count;

    @Nullable
    private WayPointEntity entity;
    public Feature feature;
    private boolean isEdit;

    @NotNull
    private final MapView mapView;

    @Nullable
    private Point point;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MessageType.values().length];
            iArr[MessageType.MODIFY_WAY_POINT_ICON.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WayPointEditView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull MapView mapView) {
        this(context, attributeSet, mapView, false, null, null, 56, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(mapView, "mapView");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-2, reason: not valid java name */
    public static final void m1751_init_$lambda2(WayPointEditView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.showModifyNameDialog(this$0.getMBinding().getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-3, reason: not valid java name */
    public static final void m1752_init_$lambda3(WayPointEditView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        Point point = this$0.getPoint();
        Intrinsics.g(point);
        this$0.showModifyPointView(false, point.longitude());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-4, reason: not valid java name */
    public static final void m1753_init_$lambda4(WayPointEditView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        Point point = this$0.getPoint();
        Intrinsics.g(point);
        this$0.showModifyPointView(true, point.latitude());
    }

    private final void showModifyNameDialog(String hint) {
        CarbitMapView carbitMapView = getCarbitMapView();
        if (carbitMapView == null) {
            return;
        }
        Context context = getContext();
        Intrinsics.i(context, "context");
        String string = getResources().getString(R.string.way_point_title);
        Intrinsics.i(string, "resources.getString(R.string.way_point_title)");
        CarbitMapView.startView$default(carbitMapView, new CommonInputView(context, null, string, null, hint, null, InputType.TEXT, 0, null, new Function1<String, Boolean>() { // from class: com.carbit.map.sdk.ui.view.track.WayPointEditView.showModifyNameDialog.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable String str) {
                if (str != null && str.length() != 0) {
                    WayPointEntityKt.setPointName(WayPointEditView.this.getFeature(), str);
                    WayPointEditView.this.getMBinding().setName(str);
                }
                return Boolean.TRUE;
            }
        }, FtpReply.REPLY_426_CONNECTION_CLOSED_TRANSFER_ABORTED, null), null, 2, null);
    }

    private final void showModifyPointView(final boolean isLatitude, double value) {
        CarbitMapView carbitMapView = getCarbitMapView();
        if (carbitMapView == null) {
            return;
        }
        Context context = getContext();
        Intrinsics.i(context, "context");
        String string = getResources().getString(isLatitude ? R.string.latitude : R.string.longitude);
        Intrinsics.i(string, "resources.getString(if (… else R.string.longitude)");
        CarbitMapView.startView$default(carbitMapView, new CommonInputView(context, null, string, null, NumberUtilsKt.digits$default(value, 5, 0, 2, (Object) null), null, InputType.COORDINATE, 0, null, new Function1<String, Boolean>() { // from class: com.carbit.map.sdk.ui.view.track.WayPointEditView.showModifyPointView.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable String str) {
                Point newPoint;
                if (str == null || str.length() == 0) {
                    return Boolean.TRUE;
                }
                try {
                    double d7 = Double.parseDouble(str);
                    if (isLatitude) {
                        if (d7 <= 90.0d && d7 >= -90.0d) {
                            Point point = this.getPoint();
                            Intrinsics.g(point);
                            newPoint = Point.fromLngLat(point.longitude(), d7);
                        }
                        XPopupUtil.INSTANCE.showToast(R.string.point_error);
                        return Boolean.FALSE;
                    }
                    if (d7 <= 180.0d && d7 >= -180.0d) {
                        Point point2 = this.getPoint();
                        Intrinsics.g(point2);
                        newPoint = Point.fromLngLat(d7, point2.latitude());
                    }
                    XPopupUtil.INSTANCE.showToast(R.string.point_error);
                    return Boolean.FALSE;
                    EventBus eventBus = EventBus.getDefault();
                    MessageEvent messageEvent = new MessageEvent(MessageType.MODIFY_WAY_POINT_LNGLAT);
                    Intrinsics.i(newPoint, "newPoint");
                    eventBus.post(messageEvent.put(newPoint));
                    return Boolean.TRUE;
                } catch (NumberFormatException unused) {
                    XPopupUtil.INSTANCE.showToast(R.string.point_error);
                    return Boolean.FALSE;
                }
            }
        }, FtpReply.REPLY_426_CONNECTION_CLOSED_TRANSFER_ABORTED, null), null, 2, null);
    }

    static /* synthetic */ void showModifyPointView$default(WayPointEditView wayPointEditView, boolean z6, double d7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = false;
        }
        wayPointEditView.showModifyPointView(z6, d7);
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public final WayPointEntity getEntity() {
        return this.entity;
    }

    @NotNull
    public final Feature getFeature() {
        Feature feature = this.feature;
        if (feature != null) {
            return feature;
        }
        Intrinsics.B("feature");
        return null;
    }

    @NotNull
    public final MapView getMapView() {
        return this.mapView;
    }

    @Nullable
    public final Point getPoint() {
        return this.point;
    }

    /* JADX INFO: renamed from: isEdit, reason: from getter */
    public final boolean getIsEdit() {
        return this.isEdit;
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
            WayPointEntityKt.setPointColorAndIcon(getFeature(), (LayerColorType) event.getSerializable("color"), (LayerIconType) event.getSerializable(BannerComponents.ICON));
            ImageView imageView = getMBinding().btnIcon;
            Feature feature = getFeature();
            Context context = getContext();
            Intrinsics.i(context, "context");
            imageView.setImageDrawable(WayPointEntityKt.getPointDrawable$default(feature, context, 0, 2, null));
            WayPointEntity wayPointEntity = this.entity;
            Intrinsics.g(wayPointEntity);
            wayPointEntity.setFeature(getFeature());
        }
    }

    public final void save() {
        WayPointEntity wayPointEntity = this.entity;
        if (wayPointEntity == null) {
            return;
        }
        wayPointEntity.setName(WayPointEntityKt.getPointName(getFeature()));
        wayPointEntity.setFeature(getFeature());
        Boolean isEdit = getMBinding().getIsEdit();
        Intrinsics.g(isEdit);
        Intrinsics.i(isEdit, "mBinding.isEdit!!");
        if (isEdit.booleanValue()) {
            WayPointController.INSTANCE.update(wayPointEntity);
        } else {
            WayPointController.INSTANCE.add(wayPointEntity);
            SPUtils.getInstance().put(WayPointController.TRACK_INDEX, this.count + 1);
            XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
            String string = getResources().getString(R.string.track_saved_success, wayPointEntity.getName());
            Intrinsics.i(string, "resources.getString(\n   …ame\n                    )");
            XPopupUtil.showToast$default(xPopupUtil, string, 0L, 2, null);
        }
        EventBus.getDefault().post(new MessageEvent(MessageType.MODIFY_WAY_POINT_DETAIL).put(wayPointEntity.getId()));
    }

    public final void setEdit(boolean z6) {
        this.isEdit = z6;
    }

    public final void setEntity(@Nullable WayPointEntity wayPointEntity) {
        this.entity = wayPointEntity;
    }

    public final void setFeature(@NotNull Feature feature) {
        Intrinsics.j(feature, "<set-?>");
        this.feature = feature;
    }

    public final void setPoint(@Nullable Point point) {
        this.point = point;
    }

    public final void update(@NotNull Point point) {
        Intrinsics.j(point, "point");
        this.point = point;
        getMBinding().setLatitude(NumberUtilsKt.digits$default(point.latitude(), 5, 0, 2, (Object) null));
        getMBinding().setLongitude(NumberUtilsKt.digits$default(point.longitude(), 5, 0, 2, (Object) null));
        Feature newFeature = Feature.fromGeometry(point, getFeature().properties(), getFeature().id());
        Intrinsics.i(newFeature, "newFeature");
        setFeature(newFeature);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WayPointEditView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull MapView mapView, boolean z6) {
        this(context, attributeSet, mapView, z6, null, null, 48, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(mapView, "mapView");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WayPointEditView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull MapView mapView, boolean z6, @Nullable Point point) {
        this(context, attributeSet, mapView, z6, point, null, 32, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(mapView, "mapView");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WayPointEditView(@NotNull Context context, @NotNull MapView mapView) {
        this(context, null, mapView, false, null, null, 58, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(mapView, "mapView");
    }

    public /* synthetic */ WayPointEditView(Context context, AttributeSet attributeSet, MapView mapView, boolean z6, Point point, WayPointEntity wayPointEntity, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, mapView, (i7 & 8) != 0 ? false : z6, (i7 & 16) != 0 ? null : point, (i7 & 32) != 0 ? null : wayPointEntity);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WayPointEditView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull MapView mapView, boolean z6, @Nullable Point point, @Nullable WayPointEntity wayPointEntity) {
        String id;
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(mapView, "mapView");
        this.mapView = mapView;
        this.isEdit = z6;
        this.point = point;
        this.entity = wayPointEntity;
        inflate(R.layout.view_way_point_edit_detail);
        getMBinding().setIsEdit(Boolean.valueOf(this.isEdit));
        if (this.isEdit) {
            WayPointEntity wayPointEntity2 = this.entity;
            if (wayPointEntity2 != null) {
                setFeature(wayPointEntity2.getFeature());
                getMBinding().setName(wayPointEntity2.getName());
                setPoint(wayPointEntity2.getPoint());
                ViewWayPointEditDetailBinding mBinding = getMBinding();
                Point point2 = getPoint();
                Intrinsics.g(point2);
                mBinding.setLatitude(NumberUtilsKt.digits$default(point2.latitude(), 5, 0, 2, (Object) null));
                ViewWayPointEditDetailBinding mBinding2 = getMBinding();
                Point point3 = getPoint();
                Intrinsics.g(point3);
                mBinding2.setLongitude(NumberUtilsKt.digits$default(point3.longitude(), 5, 0, 2, (Object) null));
            }
        } else {
            Point point4 = this.point;
            if (point4 != null) {
                String id2 = IDGenerator.INSTANCE.getId();
                int i7 = SPUtils.getInstance().getInt(WayPointController.TRACK_INDEX, 1);
                this.count = i7;
                String strS = Intrinsics.s("waypoint", Integer.valueOf(i7));
                CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
                LoginUserInfo loginUserInfo = carbitMapSDK.getLoginUserInfo();
                String str = (loginUserInfo == null || (id = loginUserInfo.getId()) == null) ? "" : id;
                LoginUserInfo loginUserInfo2 = carbitMapSDK.getLoginUserInfo();
                String nickName = loginUserInfo2 == null ? null : loginUserInfo2.getNickName();
                LoginUserInfo loginUserInfo3 = carbitMapSDK.getLoginUserInfo();
                setEntity(new WayPointEntity(id2, strS, str, nickName, loginUserInfo3 == null ? null : loginUserInfo3.getAvatar(), 0L, null, false, false, false, 0L, 2016, null));
                Feature featureFromGeometry = Feature.fromGeometry(point4, new JsonObject(), id2);
                Intrinsics.i(featureFromGeometry, "fromGeometry(it, properties, id)");
                setFeature(featureFromGeometry);
                getFeature().addStringProperty("id", id2);
                WayPointEntityKt.setPointColorAndIcon(getFeature(), LayerColorType.BLUE, LayerIconType.GENERAL);
                WayPointEntityKt.setPointName(getFeature(), strS);
                WayPointEntity entity = getEntity();
                Intrinsics.g(entity);
                entity.setFeature(getFeature());
                WayPointEntity entity2 = getEntity();
                Intrinsics.g(entity2);
                entity2.setTime(new Date().getTime());
                WayPointEntity entity3 = getEntity();
                Intrinsics.g(entity3);
                entity3.setLog(true);
                getMBinding().setName(strS);
                getMBinding().setLatitude(NumberUtilsKt.digits$default(point4.latitude(), 5, 0, 2, (Object) null));
                getMBinding().setLongitude(NumberUtilsKt.digits$default(point4.longitude(), 5, 0, 2, (Object) null));
            }
        }
        getMBinding().tvName.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.x0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WayPointEditView.m1751_init_$lambda2(this.f2205b, view);
            }
        });
        getMBinding().tvLongitude.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.y0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WayPointEditView.m1752_init_$lambda3(this.f2208b, view);
            }
        });
        getMBinding().tvLatitude.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.z0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WayPointEditView.m1753_init_$lambda4(this.f2209b, view);
            }
        });
        getMBinding().btnIcon.setImageDrawable(WayPointEntityKt.getPointDrawable$default(getFeature(), context, 0, 2, null));
    }
}
