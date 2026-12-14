package com.carbit.map.sdk.ui.view.common;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.listener.OnItemClickListener;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewColorPickerBinding;
import com.carbit.map.sdk.databinding.ViewColorPickerLandBinding;
import com.carbit.map.sdk.db.controller.TrackController;
import com.carbit.map.sdk.db.entity.TrackEntity;
import com.carbit.map.sdk.db.entity.TrackEntityKt;
import com.carbit.map.sdk.db.entity.WayPointEntity;
import com.carbit.map.sdk.db.entity.WayPointEntityKt;
import com.carbit.map.sdk.enums.LayerColorType;
import com.carbit.map.sdk.enums.LayerIconType;
import com.carbit.map.sdk.enums.PreviewMapType;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.ui.adapter.ColorPickerAdapter;
import com.carbit.map.sdk.ui.adapter.IconPickerAdapter;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.utils.CarbitMapModeManager;
import com.mapbox.api.directions.v5.models.BannerComponents;
import com.mapbox.geojson.Feature;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010+\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020,H\u0002J\b\u0010.\u001a\u00020,H\u0002R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R(\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR(\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u001f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/carbit/map/sdk/ui/view/common/ColorPickerView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Landroidx/databinding/ViewDataBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "type", "Lcom/carbit/map/sdk/enums/PreviewMapType;", "land", "", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/carbit/map/sdk/enums/PreviewMapType;Z)V", "btnSave", "Landroid/widget/TextView;", "edtName", "Lcom/carbit/map/sdk/ui/view/common/ClearEditTextView;", "feature", "Lcom/mapbox/geojson/Feature;", "getLand", "()Z", "mColorAdapter", "Lcom/carbit/map/sdk/ui/adapter/ColorPickerAdapter;", "mIconAdapter", "Lcom/carbit/map/sdk/ui/adapter/IconPickerAdapter;", EasyDriveProp.VALUE, "Lcom/carbit/map/sdk/db/entity/WayPointEntity;", "pointEntity", "getPointEntity", "()Lcom/carbit/map/sdk/db/entity/WayPointEntity;", "setPointEntity", "(Lcom/carbit/map/sdk/db/entity/WayPointEntity;)V", "Lcom/carbit/map/sdk/db/entity/TrackEntity;", "trackEntity", "getTrackEntity", "()Lcom/carbit/map/sdk/db/entity/TrackEntity;", "setTrackEntity", "(Lcom/carbit/map/sdk/db/entity/TrackEntity;)V", "getType", "()Lcom/carbit/map/sdk/enums/PreviewMapType;", "viewColorPickerBinding", "Lcom/carbit/map/sdk/databinding/ViewColorPickerBinding;", "viewColorPickerLandBinding", "Lcom/carbit/map/sdk/databinding/ViewColorPickerLandBinding;", "finish", "", "setPointEditType", "setTrackType", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ColorPickerView extends CustomView<ViewDataBinding> {

    @Nullable
    private TextView btnSave;

    @Nullable
    private ClearEditTextView edtName;
    private Feature feature;
    private final boolean land;
    private ColorPickerAdapter mColorAdapter;
    private IconPickerAdapter mIconAdapter;

    @Nullable
    private WayPointEntity pointEntity;

    @Nullable
    private TrackEntity trackEntity;

    @NotNull
    private final PreviewMapType type;

    @Nullable
    private ViewColorPickerBinding viewColorPickerBinding;

    @Nullable
    private ViewColorPickerLandBinding viewColorPickerLandBinding;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PreviewMapType.values().length];
            iArr[PreviewMapType.TRACK.ordinal()] = 1;
            iArr[PreviewMapType.POINT_EDIT.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorPickerView(@NotNull Context context) {
        this(context, null, null, false, 14, null);
        Intrinsics.j(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-3, reason: not valid java name */
    public static final void m1504_init_$lambda3(ColorPickerView this$0, Editable editable) {
        Intrinsics.j(this$0, "this$0");
        TextView textView = this$0.btnSave;
        if (textView == null) {
            return;
        }
        textView.setEnabled(true);
    }

    private final void setPointEditType() {
        ViewColorPickerBinding viewColorPickerBinding = this.viewColorPickerBinding;
        if (viewColorPickerBinding != null) {
            viewColorPickerBinding.setIsTrack(Boolean.FALSE);
        }
        ViewColorPickerLandBinding viewColorPickerLandBinding = this.viewColorPickerLandBinding;
        if (viewColorPickerLandBinding != null) {
            viewColorPickerLandBinding.setIsTrack(Boolean.FALSE);
        }
        ColorPickerAdapter colorPickerAdapter = this.mColorAdapter;
        IconPickerAdapter iconPickerAdapter = null;
        if (colorPickerAdapter == null) {
            Intrinsics.B("mColorAdapter");
            colorPickerAdapter = null;
        }
        colorPickerAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.carbit.map.sdk.ui.view.common.j
            @Override // com.carbit.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                ColorPickerView.m1506setPointEditType$lambda8(this.f1981a, baseQuickAdapter, view, i7);
            }
        });
        IconPickerAdapter iconPickerAdapter2 = new IconPickerAdapter();
        this.mIconAdapter = iconPickerAdapter2;
        iconPickerAdapter2.setData$com_carbit_library(ArraysKt___ArraysKt.I0(LayerIconType.values()));
        ViewColorPickerBinding viewColorPickerBinding2 = this.viewColorPickerBinding;
        if (viewColorPickerBinding2 != null) {
            IconPickerAdapter iconPickerAdapter3 = this.mIconAdapter;
            if (iconPickerAdapter3 == null) {
                Intrinsics.B("mIconAdapter");
                iconPickerAdapter3 = null;
            }
            viewColorPickerBinding2.setIconAdapter(iconPickerAdapter3);
        }
        ViewColorPickerLandBinding viewColorPickerLandBinding2 = this.viewColorPickerLandBinding;
        if (viewColorPickerLandBinding2 != null) {
            IconPickerAdapter iconPickerAdapter4 = this.mIconAdapter;
            if (iconPickerAdapter4 == null) {
                Intrinsics.B("mIconAdapter");
                iconPickerAdapter4 = null;
            }
            viewColorPickerLandBinding2.setIconAdapter(iconPickerAdapter4);
        }
        IconPickerAdapter iconPickerAdapter5 = this.mIconAdapter;
        if (iconPickerAdapter5 == null) {
            Intrinsics.B("mIconAdapter");
        } else {
            iconPickerAdapter = iconPickerAdapter5;
        }
        iconPickerAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.carbit.map.sdk.ui.view.common.k
            @Override // com.carbit.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                ColorPickerView.m1507setPointEditType$lambda9(this.f1983a, baseQuickAdapter, view, i7);
            }
        });
        TextView textView = this.btnSave;
        if (textView == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.common.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ColorPickerView.m1505setPointEditType$lambda10(this.f1985b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setPointEditType$lambda-10, reason: not valid java name */
    public static final void m1505setPointEditType$lambda10(ColorPickerView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        EventBus eventBus = EventBus.getDefault();
        MessageEvent messageEvent = new MessageEvent(MessageType.MODIFY_WAY_POINT_ICON);
        ColorPickerAdapter colorPickerAdapter = this$0.mColorAdapter;
        IconPickerAdapter iconPickerAdapter = null;
        if (colorPickerAdapter == null) {
            Intrinsics.B("mColorAdapter");
            colorPickerAdapter = null;
        }
        MessageEvent messageEventPut = messageEvent.put("color", colorPickerAdapter.getSeleted());
        IconPickerAdapter iconPickerAdapter2 = this$0.mIconAdapter;
        if (iconPickerAdapter2 == null) {
            Intrinsics.B("mIconAdapter");
        } else {
            iconPickerAdapter = iconPickerAdapter2;
        }
        eventBus.post(messageEventPut.put(BannerComponents.ICON, iconPickerAdapter.getSeleted()));
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setPointEditType$lambda-8, reason: not valid java name */
    public static final void m1506setPointEditType$lambda8(ColorPickerView this$0, BaseQuickAdapter noName_0, View noName_1, int i7) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(noName_0, "$noName_0");
        Intrinsics.j(noName_1, "$noName_1");
        ColorPickerAdapter colorPickerAdapter = this$0.mColorAdapter;
        ColorPickerAdapter colorPickerAdapter2 = null;
        if (colorPickerAdapter == null) {
            Intrinsics.B("mColorAdapter");
            colorPickerAdapter = null;
        }
        ColorPickerAdapter colorPickerAdapter3 = this$0.mColorAdapter;
        if (colorPickerAdapter3 == null) {
            Intrinsics.B("mColorAdapter");
            colorPickerAdapter3 = null;
        }
        colorPickerAdapter.setSeleted(colorPickerAdapter3.getItem(i7));
        ColorPickerAdapter colorPickerAdapter4 = this$0.mColorAdapter;
        if (colorPickerAdapter4 == null) {
            Intrinsics.B("mColorAdapter");
            colorPickerAdapter4 = null;
        }
        ColorPickerAdapter colorPickerAdapter5 = this$0.mColorAdapter;
        if (colorPickerAdapter5 == null) {
            Intrinsics.B("mColorAdapter");
            colorPickerAdapter5 = null;
        }
        colorPickerAdapter4.notifyItemChanged(colorPickerAdapter5.getSelectPosition());
        ColorPickerAdapter colorPickerAdapter6 = this$0.mColorAdapter;
        if (colorPickerAdapter6 == null) {
            Intrinsics.B("mColorAdapter");
        } else {
            colorPickerAdapter2 = colorPickerAdapter6;
        }
        colorPickerAdapter2.notifyItemChanged(i7);
        TextView textView = this$0.btnSave;
        if (textView == null) {
            return;
        }
        textView.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setPointEditType$lambda-9, reason: not valid java name */
    public static final void m1507setPointEditType$lambda9(ColorPickerView this$0, BaseQuickAdapter noName_0, View noName_1, int i7) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(noName_0, "$noName_0");
        Intrinsics.j(noName_1, "$noName_1");
        IconPickerAdapter iconPickerAdapter = this$0.mIconAdapter;
        IconPickerAdapter iconPickerAdapter2 = null;
        if (iconPickerAdapter == null) {
            Intrinsics.B("mIconAdapter");
            iconPickerAdapter = null;
        }
        IconPickerAdapter iconPickerAdapter3 = this$0.mIconAdapter;
        if (iconPickerAdapter3 == null) {
            Intrinsics.B("mIconAdapter");
            iconPickerAdapter3 = null;
        }
        iconPickerAdapter.setSeleted(iconPickerAdapter3.getItem(i7));
        IconPickerAdapter iconPickerAdapter4 = this$0.mIconAdapter;
        if (iconPickerAdapter4 == null) {
            Intrinsics.B("mIconAdapter");
            iconPickerAdapter4 = null;
        }
        IconPickerAdapter iconPickerAdapter5 = this$0.mIconAdapter;
        if (iconPickerAdapter5 == null) {
            Intrinsics.B("mIconAdapter");
            iconPickerAdapter5 = null;
        }
        iconPickerAdapter4.notifyItemChanged(iconPickerAdapter5.getSelectPosition());
        IconPickerAdapter iconPickerAdapter6 = this$0.mIconAdapter;
        if (iconPickerAdapter6 == null) {
            Intrinsics.B("mIconAdapter");
        } else {
            iconPickerAdapter2 = iconPickerAdapter6;
        }
        iconPickerAdapter2.notifyItemChanged(i7);
        TextView textView = this$0.btnSave;
        if (textView == null) {
            return;
        }
        textView.setEnabled(true);
    }

    private final void setTrackType() {
        ViewColorPickerBinding viewColorPickerBinding = this.viewColorPickerBinding;
        if (viewColorPickerBinding != null) {
            viewColorPickerBinding.setIsTrack(Boolean.TRUE);
        }
        ViewColorPickerLandBinding viewColorPickerLandBinding = this.viewColorPickerLandBinding;
        if (viewColorPickerLandBinding != null) {
            viewColorPickerLandBinding.setIsTrack(Boolean.TRUE);
        }
        post(new Runnable() { // from class: com.carbit.map.sdk.ui.view.common.g
            @Override // java.lang.Runnable
            public final void run() {
                ColorPickerView.m1508setTrackType$lambda4(this.f1973b);
            }
        });
        ColorPickerAdapter colorPickerAdapter = this.mColorAdapter;
        if (colorPickerAdapter == null) {
            Intrinsics.B("mColorAdapter");
            colorPickerAdapter = null;
        }
        colorPickerAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.carbit.map.sdk.ui.view.common.h
            @Override // com.carbit.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                ColorPickerView.m1509setTrackType$lambda5(this.f1977a, baseQuickAdapter, view, i7);
            }
        });
        TextView textView = this.btnSave;
        if (textView == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.common.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ColorPickerView.m1510setTrackType$lambda7(this.f1979b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setTrackType$lambda-4, reason: not valid java name */
    public static final void m1508setTrackType$lambda4(ColorPickerView this$0) {
        Intrinsics.j(this$0, "this$0");
        ClearEditTextView clearEditTextView = this$0.edtName;
        if (clearEditTextView != null) {
            clearEditTextView.asTextType();
        }
        ClearEditTextView clearEditTextView2 = this$0.edtName;
        if (clearEditTextView2 == null) {
            return;
        }
        TrackEntity trackEntity = this$0.getTrackEntity();
        clearEditTextView2.setHint(trackEntity == null ? null : trackEntity.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setTrackType$lambda-5, reason: not valid java name */
    public static final void m1509setTrackType$lambda5(ColorPickerView this$0, BaseQuickAdapter noName_0, View noName_1, int i7) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(noName_0, "$noName_0");
        Intrinsics.j(noName_1, "$noName_1");
        ColorPickerAdapter colorPickerAdapter = this$0.mColorAdapter;
        ColorPickerAdapter colorPickerAdapter2 = null;
        if (colorPickerAdapter == null) {
            Intrinsics.B("mColorAdapter");
            colorPickerAdapter = null;
        }
        ColorPickerAdapter colorPickerAdapter3 = this$0.mColorAdapter;
        if (colorPickerAdapter3 == null) {
            Intrinsics.B("mColorAdapter");
            colorPickerAdapter3 = null;
        }
        colorPickerAdapter.setSeleted(colorPickerAdapter3.getItem(i7));
        ColorPickerAdapter colorPickerAdapter4 = this$0.mColorAdapter;
        if (colorPickerAdapter4 == null) {
            Intrinsics.B("mColorAdapter");
            colorPickerAdapter4 = null;
        }
        ColorPickerAdapter colorPickerAdapter5 = this$0.mColorAdapter;
        if (colorPickerAdapter5 == null) {
            Intrinsics.B("mColorAdapter");
            colorPickerAdapter5 = null;
        }
        colorPickerAdapter4.notifyItemChanged(colorPickerAdapter5.getSelectPosition());
        ColorPickerAdapter colorPickerAdapter6 = this$0.mColorAdapter;
        if (colorPickerAdapter6 == null) {
            Intrinsics.B("mColorAdapter");
            colorPickerAdapter6 = null;
        }
        colorPickerAdapter6.notifyItemChanged(i7);
        Feature feature = this$0.feature;
        if (feature == null) {
            Intrinsics.B("feature");
            feature = null;
        }
        ColorPickerAdapter colorPickerAdapter7 = this$0.mColorAdapter;
        if (colorPickerAdapter7 == null) {
            Intrinsics.B("mColorAdapter");
        } else {
            colorPickerAdapter2 = colorPickerAdapter7;
        }
        TrackEntityKt.setTrackColor(feature, colorPickerAdapter2.getSeleted());
        TextView textView = this$0.btnSave;
        if (textView == null) {
            return;
        }
        textView.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setTrackType$lambda-7, reason: not valid java name */
    public static final void m1510setTrackType$lambda7(ColorPickerView this$0, View view) {
        String text;
        Intrinsics.j(this$0, "this$0");
        TrackEntity trackEntity = this$0.getTrackEntity();
        if (trackEntity == null) {
            return;
        }
        ClearEditTextView clearEditTextView = this$0.edtName;
        Feature feature = null;
        String string = (clearEditTextView == null || (text = clearEditTextView.getText()) == null) ? null : StringsKt__StringsKt.Y0(text).toString();
        if (string != null && string.length() > 0) {
            trackEntity.setName(string);
            Feature feature2 = this$0.feature;
            if (feature2 == null) {
                Intrinsics.B("feature");
                feature2 = null;
            }
            TrackEntityKt.setTrackName(feature2, string);
        }
        Feature feature3 = this$0.feature;
        if (feature3 == null) {
            Intrinsics.B("feature");
        } else {
            feature = feature3;
        }
        trackEntity.setFeature(feature);
        TrackController.INSTANCE.update(trackEntity);
        EventBus.getDefault().post(new MessageEvent(MessageType.MODIFY_TRACK_DETAIL).put(trackEntity.getId()));
        this$0.finish();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void finish() {
        EditText editText;
        ClearEditTextView clearEditTextView = this.edtName;
        if (clearEditTextView != null && (editText = clearEditTextView.getEditText()) != null) {
            hideSoftInput(editText);
        }
        super.finish();
    }

    public final boolean getLand() {
        return this.land;
    }

    @Nullable
    public final WayPointEntity getPointEntity() {
        return this.pointEntity;
    }

    @Nullable
    public final TrackEntity getTrackEntity() {
        return this.trackEntity;
    }

    @NotNull
    public final PreviewMapType getType() {
        return this.type;
    }

    public final void setPointEntity(@Nullable WayPointEntity wayPointEntity) {
        if (wayPointEntity != null) {
            Feature feature = wayPointEntity.getFeature();
            this.feature = feature;
            IconPickerAdapter iconPickerAdapter = null;
            if (feature == null) {
                Intrinsics.B("feature");
                feature = null;
            }
            LayerColorType pointColor = WayPointEntityKt.getPointColor(feature);
            ColorPickerAdapter colorPickerAdapter = this.mColorAdapter;
            if (colorPickerAdapter == null) {
                Intrinsics.B("mColorAdapter");
                colorPickerAdapter = null;
            }
            colorPickerAdapter.setSeleted(pointColor);
            ColorPickerAdapter colorPickerAdapter2 = this.mColorAdapter;
            if (colorPickerAdapter2 == null) {
                Intrinsics.B("mColorAdapter");
                colorPickerAdapter2 = null;
            }
            colorPickerAdapter2.notifyDataSetChanged();
            Feature feature2 = this.feature;
            if (feature2 == null) {
                Intrinsics.B("feature");
                feature2 = null;
            }
            LayerIconType pointIcon = WayPointEntityKt.getPointIcon(feature2);
            IconPickerAdapter iconPickerAdapter2 = this.mIconAdapter;
            if (iconPickerAdapter2 == null) {
                Intrinsics.B("mIconAdapter");
                iconPickerAdapter2 = null;
            }
            iconPickerAdapter2.setSeleted(pointIcon);
            IconPickerAdapter iconPickerAdapter3 = this.mIconAdapter;
            if (iconPickerAdapter3 == null) {
                Intrinsics.B("mIconAdapter");
            } else {
                iconPickerAdapter = iconPickerAdapter3;
            }
            iconPickerAdapter.notifyDataSetChanged();
        }
        this.pointEntity = wayPointEntity;
    }

    public final void setTrackEntity(@Nullable TrackEntity trackEntity) {
        if (trackEntity != null) {
            Feature feature = trackEntity.getFeature();
            this.feature = feature;
            ColorPickerAdapter colorPickerAdapter = null;
            if (feature == null) {
                Intrinsics.B("feature");
                feature = null;
            }
            LayerColorType trackColor = TrackEntityKt.getTrackColor(feature);
            ColorPickerAdapter colorPickerAdapter2 = this.mColorAdapter;
            if (colorPickerAdapter2 == null) {
                Intrinsics.B("mColorAdapter");
                colorPickerAdapter2 = null;
            }
            colorPickerAdapter2.setSeleted(trackColor);
            ColorPickerAdapter colorPickerAdapter3 = this.mColorAdapter;
            if (colorPickerAdapter3 == null) {
                Intrinsics.B("mColorAdapter");
            } else {
                colorPickerAdapter = colorPickerAdapter3;
            }
            colorPickerAdapter.notifyDataSetChanged();
        }
        this.trackEntity = trackEntity;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorPickerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, null, false, 12, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorPickerView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull PreviewMapType type) {
        this(context, attributeSet, type, false, 8, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(type, "type");
    }

    public /* synthetic */ ColorPickerView(Context context, AttributeSet attributeSet, PreviewMapType previewMapType, boolean z6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, (i7 & 4) != 0 ? PreviewMapType.TRACK : previewMapType, (i7 & 8) != 0 ? true : z6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorPickerView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull PreviewMapType type, boolean z6) {
        ToolbarView toolbarView;
        ToolbarView toolbarView2;
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(type, "type");
        this.type = type;
        this.land = z6;
        inflate(z6 ? R.layout.view_color_picker_land : R.layout.view_color_picker);
        if (z6) {
            this.viewColorPickerLandBinding = (ViewColorPickerLandBinding) getMBinding();
        } else {
            this.viewColorPickerBinding = (ViewColorPickerBinding) getMBinding();
        }
        ColorPickerAdapter colorPickerAdapter = new ColorPickerAdapter();
        this.mColorAdapter = colorPickerAdapter;
        colorPickerAdapter.setData$com_carbit_library(ArraysKt___ArraysKt.I0(LayerColorType.values()));
        ViewColorPickerBinding viewColorPickerBinding = this.viewColorPickerBinding;
        if (viewColorPickerBinding != null) {
            ColorPickerAdapter colorPickerAdapter2 = this.mColorAdapter;
            if (colorPickerAdapter2 == null) {
                Intrinsics.B("mColorAdapter");
                colorPickerAdapter2 = null;
            }
            viewColorPickerBinding.setColorAdapter(colorPickerAdapter2);
        }
        ViewColorPickerLandBinding viewColorPickerLandBinding = this.viewColorPickerLandBinding;
        if (viewColorPickerLandBinding != null) {
            ColorPickerAdapter colorPickerAdapter3 = this.mColorAdapter;
            if (colorPickerAdapter3 == null) {
                Intrinsics.B("mColorAdapter");
                colorPickerAdapter3 = null;
            }
            viewColorPickerLandBinding.setColorAdapter(colorPickerAdapter3);
        }
        ViewColorPickerBinding viewColorPickerBinding2 = this.viewColorPickerBinding;
        TextView rightTextButton = viewColorPickerBinding2 == null ? null : viewColorPickerBinding2.btnSave;
        if (rightTextButton == null) {
            ViewColorPickerLandBinding viewColorPickerLandBinding2 = this.viewColorPickerLandBinding;
            rightTextButton = (viewColorPickerLandBinding2 == null || (toolbarView2 = viewColorPickerLandBinding2.toolbar) == null) ? null : toolbarView2.getRightTextButton();
        }
        this.btnSave = rightTextButton;
        ViewColorPickerLandBinding viewColorPickerLandBinding3 = this.viewColorPickerLandBinding;
        ClearEditTextView editTextView = (viewColorPickerLandBinding3 == null || (toolbarView = viewColorPickerLandBinding3.toolbar) == null) ? null : toolbarView.getEditTextView();
        if (editTextView == null) {
            ViewColorPickerBinding viewColorPickerBinding3 = this.viewColorPickerBinding;
            editTextView = viewColorPickerBinding3 == null ? null : viewColorPickerBinding3.edtName;
        }
        this.edtName = editTextView;
        TextView textView = this.btnSave;
        if (textView != null) {
            textView.setEnabled(true);
        }
        ViewColorPickerBinding viewColorPickerBinding4 = this.viewColorPickerBinding;
        ClearEditTextView clearEditTextView = viewColorPickerBinding4 != null ? viewColorPickerBinding4.edtName : null;
        if (clearEditTextView != null) {
            clearEditTextView.setAfterTextChanged(new TextViewBindingAdapter.AfterTextChanged() { // from class: com.carbit.map.sdk.ui.view.common.f
                @Override // androidx.databinding.adapters.TextViewBindingAdapter.AfterTextChanged
                public final void afterTextChanged(Editable editable) {
                    ColorPickerView.m1504_init_$lambda3(this.f1971a, editable);
                }
            });
        }
        int i7 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i7 == 1) {
            setTrackType();
        } else if (i7 == 2) {
            setPointEditType();
        }
        if (CarbitMapModeManager.isFullView) {
            TranslucentStatusUtil.applyStatusBarMargin(findViewById(R.id.toolbar), 0);
        }
    }
}
