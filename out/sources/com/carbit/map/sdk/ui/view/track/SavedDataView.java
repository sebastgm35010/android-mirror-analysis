package com.carbit.map.sdk.ui.view.track;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.listener.OnItemClickListener;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ItemEmptyViewBinding;
import com.carbit.map.sdk.databinding.ViewSavedDataBinding;
import com.carbit.map.sdk.db.controller.TrackController;
import com.carbit.map.sdk.db.controller.WayPointController;
import com.carbit.map.sdk.db.entity.TrackEntity;
import com.carbit.map.sdk.db.entity.WayPointEntity;
import com.carbit.map.sdk.entity.SavedData;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.ui.adapter.track.SavedDataAdapter;
import com.carbit.map.sdk.ui.view.CarbitMapView;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.utils.CarbitMapModeManager;
import com.carbit.map.sdk.utils.MapSettingUtil;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0014J\b\u0010\u0013\u001a\u00020\u0011H\u0014J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\b\u0010\u0017\u001a\u00020\u0011H\u0016J\b\u0010\u0018\u001a\u00020\u0011H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/carbit/map/sdk/ui/view/track/SavedDataView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewSavedDataBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "land", "", "(Landroid/content/Context;Landroid/util/AttributeSet;Z)V", "TAG", "", "emptyViewBinding", "Lcom/carbit/map/sdk/databinding/ItemEmptyViewBinding;", "mDataAdapter", "Lcom/carbit/map/sdk/ui/adapter/track/SavedDataAdapter;", "initView", "", "onAttachedToWindow", "onDetachedFromWindow", "onMessageEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/carbit/map/sdk/eventbus/MessageEvent;", "onThemeUpdate", "setData", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SavedDataView extends CustomView<ViewSavedDataBinding> {

    @NotNull
    private final String TAG;

    @Nullable
    private ItemEmptyViewBinding emptyViewBinding;
    private final boolean land;
    private SavedDataAdapter mDataAdapter;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MessageType.values().length];
            iArr[MessageType.UPDATE_IMG.ordinal()] = 1;
            iArr[MessageType.DELETE_TRACK.ordinal()] = 2;
            iArr[MessageType.DELETE_WAY_POINT.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SavedDataView(@NotNull Context context) {
        this(context, null, false, 6, null);
        Intrinsics.j(context, "context");
    }

    private final void initView() {
        View root;
        this.mDataAdapter = new SavedDataAdapter(this.land);
        ViewSavedDataBinding mBinding = getMBinding();
        SavedDataAdapter savedDataAdapter = this.mDataAdapter;
        SavedDataAdapter savedDataAdapter2 = null;
        if (savedDataAdapter == null) {
            Intrinsics.B("mDataAdapter");
            savedDataAdapter = null;
        }
        mBinding.setDataAdapter(savedDataAdapter);
        ViewSavedDataBinding mBinding2 = getMBinding();
        MapSettingUtil mapSettingUtil = MapSettingUtil.INSTANCE;
        mBinding2.setLogSwitch(Boolean.valueOf(mapSettingUtil.getSavedLogsSwitch()));
        getMBinding().setPlanSwitch(Boolean.valueOf(mapSettingUtil.getSavedPlansSwitch()));
        setData();
        getMBinding().tvLogs.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SavedDataView.m1707initView$lambda0(this.f2140b, view);
            }
        });
        getMBinding().tvPlans.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SavedDataView.m1708initView$lambda1(this.f2142b, view);
            }
        });
        SavedDataAdapter savedDataAdapter3 = this.mDataAdapter;
        if (savedDataAdapter3 == null) {
            Intrinsics.B("mDataAdapter");
            savedDataAdapter3 = null;
        }
        savedDataAdapter3.setOnItemClickListener(new OnItemClickListener() { // from class: com.carbit.map.sdk.ui.view.track.c0
            @Override // com.carbit.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                SavedDataView.m1709initView$lambda4(this.f2144a, baseQuickAdapter, view, i7);
            }
        });
        ItemEmptyViewBinding itemEmptyViewBindingInflate = ItemEmptyViewBinding.inflate(LayoutInflater.from(getContext()));
        this.emptyViewBinding = itemEmptyViewBindingInflate;
        if (itemEmptyViewBindingInflate != null) {
            itemEmptyViewBindingInflate.setText(getResources().getString(R.string.saved_no_data));
        }
        ItemEmptyViewBinding itemEmptyViewBinding = this.emptyViewBinding;
        if (itemEmptyViewBinding == null || (root = itemEmptyViewBinding.getRoot()) == null) {
            return;
        }
        SavedDataAdapter savedDataAdapter4 = this.mDataAdapter;
        if (savedDataAdapter4 == null) {
            Intrinsics.B("mDataAdapter");
        } else {
            savedDataAdapter2 = savedDataAdapter4;
        }
        savedDataAdapter2.setEmptyView(root);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-0, reason: not valid java name */
    public static final void m1707initView$lambda0(SavedDataView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        Boolean logSwitch = this$0.getMBinding().getLogSwitch();
        Intrinsics.g(logSwitch);
        boolean z6 = !logSwitch.booleanValue();
        this$0.getMBinding().setLogSwitch(Boolean.valueOf(z6));
        MapSettingUtil.INSTANCE.setSavedLogsSwitch(z6);
        this$0.setData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-1, reason: not valid java name */
    public static final void m1708initView$lambda1(SavedDataView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        Boolean planSwitch = this$0.getMBinding().getPlanSwitch();
        Intrinsics.g(planSwitch);
        boolean z6 = !planSwitch.booleanValue();
        this$0.getMBinding().setPlanSwitch(Boolean.valueOf(z6));
        MapSettingUtil.INSTANCE.setSavedPlansSwitch(z6);
        this$0.setData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: initView$lambda-4, reason: not valid java name */
    public static final void m1709initView$lambda4(SavedDataView this$0, BaseQuickAdapter adapter, View view, int i7) {
        String id;
        CarbitMapView carbitMapView;
        String id2;
        CarbitMapView carbitMapView2;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(adapter, "adapter");
        Intrinsics.j(view, "view");
        SavedDataAdapter savedDataAdapter = this$0.mDataAdapter;
        if (savedDataAdapter == null) {
            Intrinsics.B("mDataAdapter");
            savedDataAdapter = null;
        }
        SavedData savedData = (SavedData) savedDataAdapter.getItem(i7);
        if (savedData.getItemType() == 1) {
            TrackEntity trackEntity = savedData.getTrackEntity();
            if (trackEntity == null || (id2 = trackEntity.getId()) == null || (carbitMapView2 = this$0.getCarbitMapView()) == null) {
                return;
            }
            carbitMapView2.showTrackDetail(id2);
            return;
        }
        WayPointEntity wayPointEntity = savedData.getWayPointEntity();
        if (wayPointEntity == null || (id = wayPointEntity.getId()) == null || (carbitMapView = this$0.getCarbitMapView()) == null) {
            return;
        }
        carbitMapView.showWayPointDetail(id);
    }

    private final void setData() {
        ArrayList arrayList = new ArrayList();
        TrackController trackController = TrackController.INSTANCE;
        Boolean logSwitch = getMBinding().getLogSwitch();
        Intrinsics.g(logSwitch);
        Intrinsics.i(logSwitch, "mBinding.logSwitch!!");
        boolean zBooleanValue = logSwitch.booleanValue();
        Boolean planSwitch = getMBinding().getPlanSwitch();
        Intrinsics.g(planSwitch);
        Intrinsics.i(planSwitch, "mBinding.planSwitch!!");
        List<TrackEntity> entityByLogAndPlan = trackController.getEntityByLogAndPlan(zBooleanValue, planSwitch.booleanValue());
        ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(entityByLogAndPlan, 10));
        Iterator<T> it = entityByLogAndPlan.iterator();
        while (it.hasNext()) {
            arrayList2.add(new SavedData(1, (TrackEntity) it.next(), null, 4, null));
        }
        arrayList.addAll(CollectionsKt___CollectionsKt.U0(arrayList2));
        WayPointController wayPointController = WayPointController.INSTANCE;
        Boolean logSwitch2 = getMBinding().getLogSwitch();
        Intrinsics.g(logSwitch2);
        Intrinsics.i(logSwitch2, "mBinding.logSwitch!!");
        boolean zBooleanValue2 = logSwitch2.booleanValue();
        Boolean planSwitch2 = getMBinding().getPlanSwitch();
        Intrinsics.g(planSwitch2);
        Intrinsics.i(planSwitch2, "mBinding.planSwitch!!");
        List<WayPointEntity> entityByLogAndPlan2 = wayPointController.getEntityByLogAndPlan(zBooleanValue2, planSwitch2.booleanValue());
        ArrayList arrayList3 = new ArrayList(kotlin.collections.g.v(entityByLogAndPlan2, 10));
        Iterator<T> it2 = entityByLogAndPlan2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(new SavedData(2, null, (WayPointEntity) it2.next(), 2, null));
        }
        arrayList.addAll(CollectionsKt___CollectionsKt.U0(arrayList3));
        kotlin.collections.j.z(arrayList, new Comparator() { // from class: com.carbit.map.sdk.ui.view.track.z
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SavedDataView.m1710setData$lambda8((SavedData) obj, (SavedData) obj2);
            }
        });
        SavedDataAdapter savedDataAdapter = this.mDataAdapter;
        SavedDataAdapter savedDataAdapter2 = null;
        if (savedDataAdapter == null) {
            Intrinsics.B("mDataAdapter");
            savedDataAdapter = null;
        }
        savedDataAdapter.setData$com_carbit_library(arrayList);
        SavedDataAdapter savedDataAdapter3 = this.mDataAdapter;
        if (savedDataAdapter3 == null) {
            Intrinsics.B("mDataAdapter");
        } else {
            savedDataAdapter2 = savedDataAdapter3;
        }
        savedDataAdapter2.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setData$lambda-8, reason: not valid java name */
    public static final int m1710setData$lambda8(SavedData savedData, SavedData savedData2) {
        if (savedData == null || savedData2 == null) {
            return 0;
        }
        long time = savedData2.getTime() - savedData.getTime();
        if (time > 0) {
            return 1;
        }
        return time < 0 ? -1 : 0;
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
        int i7 = WhenMappings.$EnumSwitchMapping$0[event.getType().ordinal()];
        if (i7 == 1 || i7 == 2 || i7 == 3) {
            setData();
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
    public SavedDataView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, false, 4, null);
        Intrinsics.j(context, "context");
    }

    public /* synthetic */ SavedDataView(Context context, AttributeSet attributeSet, boolean z6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, (i7 & 4) != 0 ? true : z6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SavedDataView(@NotNull Context context, @Nullable AttributeSet attributeSet, boolean z6) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        this.land = z6;
        this.TAG = "SavedDataView";
        inflate(R.layout.view_saved_data);
        initView();
        if (CarbitMapModeManager.isFullView) {
            TranslucentStatusUtil.applyStatusBarMargin(getMBinding().toolbar, 0);
        }
    }
}
