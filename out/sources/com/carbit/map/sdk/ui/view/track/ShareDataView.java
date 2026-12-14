package com.carbit.map.sdk.ui.view.track;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.http.data.ApiRequest;
import com.carbit.http.data.ApiResponse;
import com.carbit.http.data.ApiResponseCallback;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.CarbitMapSDKKt;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewShareDataBinding;
import com.carbit.map.sdk.db.controller.TrackController;
import com.carbit.map.sdk.db.controller.WayPointController;
import com.carbit.map.sdk.db.entity.TrackEntity;
import com.carbit.map.sdk.db.entity.WayPointEntity;
import com.carbit.map.sdk.entity.LoginUserInfo;
import com.carbit.map.sdk.entity.TrackRequest;
import com.carbit.map.sdk.entity.WayPointRequest;
import com.carbit.map.sdk.enums.PreviewMapType;
import com.carbit.map.sdk.service.MapServiceKt;
import com.carbit.map.sdk.ui.view.CarbitMapView;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.ui.view.common.ToolbarView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/carbit/map/sdk/ui/view/track/ShareDataView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewShareDataBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "type", "Lcom/carbit/map/sdk/enums/PreviewMapType;", "data", "", "toolbar", "Lcom/carbit/map/sdk/ui/view/common/ToolbarView;", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/carbit/map/sdk/enums/PreviewMapType;Ljava/lang/Object;Lcom/carbit/map/sdk/ui/view/common/ToolbarView;)V", "getData", "()Ljava/lang/Object;", "getToolbar", "()Lcom/carbit/map/sdk/ui/view/common/ToolbarView;", "getType", "()Lcom/carbit/map/sdk/enums/PreviewMapType;", "finish", "", "setToolbarView", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ShareDataView extends CustomView<ViewShareDataBinding> {

    @NotNull
    private static final String TAG = "ShareDataView";

    @NotNull
    private final Object data;

    @NotNull
    private final ToolbarView toolbar;

    @NotNull
    private final PreviewMapType type;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShareDataView(@NotNull Context context, @NotNull PreviewMapType type, @NotNull Object data, @NotNull ToolbarView toolbar) {
        this(context, null, type, data, toolbar, 2, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(type, "type");
        Intrinsics.j(data, "data");
        Intrinsics.j(toolbar, "toolbar");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    public static final void m1711_init_$lambda0(ShareDataView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        ViewShareDataBinding mBinding = this$0.getMBinding();
        Boolean checked = this$0.getMBinding().getChecked();
        Intrinsics.g(checked);
        mBinding.setChecked(Boolean.valueOf(!checked.booleanValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-1, reason: not valid java name */
    public static final void m1712_init_$lambda1(View view) {
        Function0<Unit> userAgreementOnClickListener = CarbitMapSDK.INSTANCE.getUserAgreementOnClickListener();
        if (userAgreementOnClickListener == null) {
            return;
        }
        userAgreementOnClickListener.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-4, reason: not valid java name */
    public static final void m1713_init_$lambda4(final ShareDataView this$0, Context context, View view) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(context, "$context");
        if (CarbitMapSDK.INSTANCE.getShowAbout() && !Intrinsics.e(this$0.getMBinding().getChecked(), Boolean.TRUE)) {
            XPopupUtil.showConfirm$default(XPopupUtil.INSTANCE, null, context.getString(R.string.need_agree_agreement), context.getString(R.string.mapbox_ok), null, true, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ShareDataView$3$1
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1717invoke() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1717invoke();
                    return Unit.f48771a;
                }
            }, 32, null);
            return;
        }
        if (this$0.getData() instanceof TrackEntity) {
            final TrackRequest trackRequest = new TrackRequest((TrackEntity) this$0.getData());
            Editable text = this$0.getMBinding().edtDescription.getText();
            if (text != null) {
                trackRequest.setDescription(text.toString());
            }
            CarbitMapSDKKt.verifyNetWork$default(null, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ShareDataView$3$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1718invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1718invoke() {
                    final TrackRequest trackRequest2 = trackRequest;
                    final ShareDataView shareDataView = this$0;
                    CarbitMapSDKKt.needAccountLogin(new Function3<String, String, String, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ShareDataView$3$3.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((String) obj, (String) obj2, (String) obj3);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull final String userId, @Nullable final String str, @Nullable String str2) {
                            Intrinsics.j(userId, "userId");
                            final TrackRequest trackRequest3 = trackRequest2;
                            final ShareDataView shareDataView2 = shareDataView;
                            CarbitMapSDKKt.verifyAccountToken(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ShareDataView.3.3.1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m1719invoke();
                                    return Unit.f48771a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m1719invoke() {
                                    trackRequest3.setUser_id(userId);
                                    trackRequest3.setUser_name(str);
                                    Call<ApiResponse<Object>> callSaveTrack = MapServiceKt.createMapService().saveTrack(new ApiRequest<>("track_edit", trackRequest3));
                                    C00911 c00911 = new Function2<Integer, String, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ShareDataView.3.3.1.1.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke(((Number) obj).intValue(), (String) obj2);
                                            return Unit.f48771a;
                                        }

                                        public final void invoke(int i7, @NotNull String noName_1) {
                                            Intrinsics.j(noName_1, "$noName_1");
                                            XPopupUtil.INSTANCE.showToast(R.string.share_fail);
                                        }
                                    };
                                    AnonymousClass2 anonymousClass2 = new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ShareDataView.3.3.1.1.2
                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m1720invoke();
                                            return Unit.f48771a;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m1720invoke() {
                                            CarbitMapSDK.INSTANCE.setLoginUserInfo(null);
                                            XPopupUtil.INSTANCE.showToast(R.string.group_error_code_1015);
                                        }
                                    };
                                    final ShareDataView shareDataView3 = shareDataView2;
                                    callSaveTrack.enqueue(new ApiResponseCallback(c00911, anonymousClass2, new Function1<Object, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ShareDataView.3.3.1.1.3
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m1721invoke(obj);
                                            return Unit.f48771a;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m1721invoke(@Nullable Object obj) {
                                            XPopupUtil.INSTANCE.showToast(R.string.share_success);
                                            String owner = ((TrackEntity) shareDataView3.getData()).getOwner();
                                            if (owner == null || owner.length() == 0) {
                                                CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
                                                if (carbitMapSDK.getLoginUserInfo() != null) {
                                                    TrackEntity trackEntity = (TrackEntity) shareDataView3.getData();
                                                    LoginUserInfo loginUserInfo = carbitMapSDK.getLoginUserInfo();
                                                    Intrinsics.g(loginUserInfo);
                                                    trackEntity.setOwner(loginUserInfo.getId());
                                                }
                                            }
                                            TrackController.INSTANCE.update((TrackEntity) shareDataView3.getData());
                                            shareDataView3.finish();
                                        }
                                    }));
                                }
                            });
                        }
                    });
                }
            }, 3, null);
            return;
        }
        if (this$0.getData() instanceof WayPointEntity) {
            final WayPointRequest wayPointRequest = new WayPointRequest((WayPointEntity) this$0.getData());
            Editable text2 = this$0.getMBinding().edtDescription.getText();
            if (text2 != null) {
                wayPointRequest.setDescription(text2.toString());
            }
            CarbitMapSDKKt.verifyNetWork$default(null, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ShareDataView$3$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1722invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1722invoke() {
                    final WayPointRequest wayPointRequest2 = wayPointRequest;
                    final ShareDataView shareDataView = this$0;
                    CarbitMapSDKKt.needAccountLogin(new Function3<String, String, String, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ShareDataView$3$5.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((String) obj, (String) obj2, (String) obj3);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull final String userId, @Nullable final String str, @Nullable String str2) {
                            Intrinsics.j(userId, "userId");
                            final WayPointRequest wayPointRequest3 = wayPointRequest2;
                            final ShareDataView shareDataView2 = shareDataView;
                            CarbitMapSDKKt.verifyAccountToken(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ShareDataView.3.5.1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m1723invoke();
                                    return Unit.f48771a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m1723invoke() {
                                    wayPointRequest3.setUser_id(userId);
                                    wayPointRequest3.setUser_name(str);
                                    Call<ApiResponse<Object>> callSaveWayPoint = MapServiceKt.createMapService().saveWayPoint(new ApiRequest<>("way_point_edit", wayPointRequest3));
                                    C00931 c00931 = new Function2<Integer, String, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ShareDataView.3.5.1.1.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke(((Number) obj).intValue(), (String) obj2);
                                            return Unit.f48771a;
                                        }

                                        public final void invoke(int i7, @NotNull String msg) {
                                            Intrinsics.j(msg, "msg");
                                            XPopupUtil.INSTANCE.showToast(R.string.share_fail);
                                        }
                                    };
                                    final ShareDataView shareDataView3 = shareDataView2;
                                    callSaveWayPoint.enqueue(new ApiResponseCallback(c00931, null, new Function1<Object, Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ShareDataView.3.5.1.1.2
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m1724invoke(obj);
                                            return Unit.f48771a;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m1724invoke(@Nullable Object obj) {
                                            XPopupUtil.INSTANCE.showToast(R.string.share_success);
                                            String owner = ((WayPointEntity) shareDataView3.getData()).getOwner();
                                            if (owner == null || owner.length() == 0) {
                                                CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
                                                if (carbitMapSDK.getLoginUserInfo() != null) {
                                                    WayPointEntity wayPointEntity = (WayPointEntity) shareDataView3.getData();
                                                    LoginUserInfo loginUserInfo = carbitMapSDK.getLoginUserInfo();
                                                    Intrinsics.g(loginUserInfo);
                                                    wayPointEntity.setOwner(loginUserInfo.getId());
                                                }
                                            }
                                            WayPointController.INSTANCE.update((WayPointEntity) shareDataView3.getData());
                                            shareDataView3.finish();
                                        }
                                    }, 2, null));
                                }
                            });
                        }
                    });
                }
            }, 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lambda-8$lambda-7, reason: not valid java name */
    public static final void m1714lambda8$lambda7(final ShareDataView this$0, final EditText edt) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(edt, "$edt");
        CarbitMapView carbitMapView = this$0.getCarbitMapView();
        if ((carbitMapView == null ? null : carbitMapView.getEditTextAttachCallback()) != null) {
            CarbitMapView carbitMapView2 = this$0.getCarbitMapView();
            if ((carbitMapView2 != null ? carbitMapView2.getEditTextDetachCallback() : null) != null) {
                edt.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.carbit.map.sdk.ui.view.track.d0
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z6) {
                        ShareDataView.m1715lambda8$lambda7$lambda5(this.f2147a, edt, view, z6);
                    }
                });
                edt.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.e0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ShareDataView.m1716lambda8$lambda7$lambda6(this.f2150b, edt, view);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lambda-8$lambda-7$lambda-5, reason: not valid java name */
    public static final void m1715lambda8$lambda7$lambda5(final ShareDataView this$0, EditText edt, View view, boolean z6) {
        Function1<EditText, Unit> editTextDetachCallback;
        Function4<EditText, String, Integer, Function0<Unit>, Unit> editTextAttachCallback;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(edt, "$edt");
        if (z6) {
            CarbitMapView carbitMapView = this$0.getCarbitMapView();
            if (carbitMapView == null || (editTextAttachCallback = carbitMapView.getEditTextAttachCallback()) == null) {
                return;
            }
            editTextAttachCallback.invoke(edt, this$0.getMBinding().btnSave.getText().toString(), 0, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ShareDataView$4$1$1$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1725invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1725invoke() {
                    this.this$0.getMBinding().btnSave.performClick();
                }
            });
            return;
        }
        CarbitMapView carbitMapView2 = this$0.getCarbitMapView();
        if (carbitMapView2 == null || (editTextDetachCallback = carbitMapView2.getEditTextDetachCallback()) == null) {
            return;
        }
        editTextDetachCallback.invoke(edt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lambda-8$lambda-7$lambda-6, reason: not valid java name */
    public static final void m1716lambda8$lambda7$lambda6(final ShareDataView this$0, EditText edt, View view) {
        Function4<EditText, String, Integer, Function0<Unit>, Unit> editTextAttachCallback;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(edt, "$edt");
        CarbitMapView carbitMapView = this$0.getCarbitMapView();
        if (carbitMapView == null || (editTextAttachCallback = carbitMapView.getEditTextAttachCallback()) == null) {
            return;
        }
        editTextAttachCallback.invoke(edt, this$0.getMBinding().btnSave.getText().toString(), 0, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ShareDataView$4$1$2$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1726invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1726invoke() {
                this.this$0.getMBinding().btnSave.performClick();
            }
        });
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void finish() {
        EditText editText = getMBinding().edtDescription;
        Intrinsics.i(editText, "mBinding.edtDescription");
        hideSoftInput(editText);
        super.finish();
    }

    @NotNull
    public final Object getData() {
        return this.data;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    @NotNull
    public ToolbarView getToolbar() {
        return this.toolbar;
    }

    @NotNull
    public final PreviewMapType getType() {
        return this.type;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void setToolbarView() {
        super.setToolbarView();
        getToolbar().clear();
        getToolbar().setOnBackClickListener(getBackClickListener());
        getToolbar().setTitle(R.string.preview_post_title);
    }

    public /* synthetic */ ShareDataView(Context context, AttributeSet attributeSet, PreviewMapType previewMapType, Object obj, ToolbarView toolbarView, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, previewMapType, obj, toolbarView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShareDataView(@NotNull final Context context, @Nullable AttributeSet attributeSet, @NotNull PreviewMapType type, @NotNull Object data, @NotNull ToolbarView toolbar) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(type, "type");
        Intrinsics.j(data, "data");
        Intrinsics.j(toolbar, "toolbar");
        this.type = type;
        this.data = data;
        this.toolbar = toolbar;
        inflate(R.layout.view_share_data);
        if (data instanceof TrackEntity) {
            getMBinding().setTrack((TrackEntity) data);
        }
        if (data instanceof WayPointEntity) {
            getMBinding().setPoint((WayPointEntity) data);
        }
        ViewShareDataBinding mBinding = getMBinding();
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        mBinding.setShowAgreement(Boolean.valueOf(carbitMapSDK.getShowAbout()));
        if (carbitMapSDK.getShowAbout()) {
            getMBinding().setChecked(Boolean.FALSE);
            getMBinding().ivCheckbox.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.f0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ShareDataView.m1711_init_$lambda0(this.f2153b, view);
                }
            });
            getMBinding().tvAgreement.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.g0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ShareDataView.m1712_init_$lambda1(view);
                }
            });
        }
        getMBinding().btnSave.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShareDataView.m1713_init_$lambda4(this.f2157b, context, view);
            }
        });
        setToolbarView();
        final EditText editText = getMBinding().edtDescription;
        editText.post(new Runnable() { // from class: com.carbit.map.sdk.ui.view.track.i0
            @Override // java.lang.Runnable
            public final void run() {
                ShareDataView.m1714lambda8$lambda7(this.f2161b, editText);
            }
        });
    }
}
