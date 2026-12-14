package com.carbit.map.sdk.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.FileUtils;
import com.carbit.base.utils.NumberUtilsKt;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.http.data.ApiRequest;
import com.carbit.http.data.ApiResponse;
import com.carbit.http.data.ApiResponseCallback;
import com.carbit.http.data.ApiService;
import com.carbit.map.sdk.CarbitMapSDKKt;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewMapUpdateBinding;
import com.carbit.map.sdk.entity.OfflineMap;
import com.carbit.map.sdk.entity.OfflineMapCheckUpdateRequest;
import com.carbit.map.sdk.entity.OfflineMapCheckUpdateResponse;
import com.carbit.map.sdk.service.MapService;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.carbit.map.sdk.utils.MbtilesFileUtil;
import com.carbit.map.sdk.utils.MbtilesFileUtilKt;
import com.carbit.map.server.MapResourceUtil;
import com.carbit.map.server.MapResourceUtilKt;
import com.carbit.map.server.MbtilesInfo;
import com.mapbox.api.geocoding.v6.models.V6Worldview;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u0019H\u0002J\b\u0010\u001b\u001a\u00020\u0019H\u0002J\u0006\u0010\u001c\u001a\u00020\u0019J\b\u0010\u001d\u001a\u00020\u0019H\u0016J\u0006\u0010\u001e\u001a\u00020\u0019J\u0006\u0010\u001f\u001a\u00020\u0019R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8BX\u0082\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\t8BX\u0082\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\t8BX\u0082\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000f¨\u0006!"}, d2 = {"Lcom/carbit/map/sdk/ui/view/MapUpdateView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewMapUpdateBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "contoursFileInfo", "Lcom/carbit/map/server/MbtilesInfo;", "getContoursFileInfo", "()Lcom/carbit/map/server/MbtilesInfo;", "contoursFileLength", "", "getContoursFileLength", "()J", "osmFileInfo", "getOsmFileInfo", "osmFileLength", "getOsmFileLength", "routesFileInfo", "getRoutesFileInfo", "routesFileLength", "getRoutesFileLength", "clearAllContours", "", "clearAllOsm", "clearAllTrail", "init", "onThemeUpdate", "refreshUI", "refreshUIDelay", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapUpdateView extends CustomView<ViewMapUpdateBinding> {

    @NotNull
    private static final String TAG = "MapUpdateView";

    @Nullable
    private MbtilesInfo contoursFileInfo;

    @Nullable
    private MbtilesInfo osmFileInfo;

    @Nullable
    private MbtilesInfo routesFileInfo;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MapUpdateView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.j(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearAllContours() {
        FileUtils.deleteAllInDir(MapResourceUtil.getContoursFolder$default(MapResourceUtil.INSTANCE, null, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearAllOsm() {
        MapResourceUtil mapResourceUtil = MapResourceUtil.INSTANCE;
        FileUtils.deleteAllInDir(MapResourceUtil.getBasicFolder$default(mapResourceUtil, null, 1, null));
        FileUtils.deleteAllInDir(MapResourceUtil.getOsmFolder$default(mapResourceUtil, null, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearAllTrail() {
        FileUtils.deleteAllInDir(MapResourceUtil.getRoutesFolder$default(MapResourceUtil.INSTANCE, null, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MbtilesInfo getContoursFileInfo() {
        File contoursFile = MapResourceUtil.INSTANCE.getContoursFile();
        if (contoursFile == null) {
            return null;
        }
        return MapResourceUtilKt.getInfo(contoursFile);
    }

    private final long getContoursFileLength() {
        File contoursFile = MapResourceUtil.INSTANCE.getContoursFile();
        if (contoursFile == null) {
            return 0L;
        }
        return contoursFile.length();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MbtilesInfo getOsmFileInfo() {
        File osmFile = MapResourceUtil.INSTANCE.getOsmFile();
        if (osmFile == null) {
            return null;
        }
        return MapResourceUtilKt.getInfo(osmFile);
    }

    private final long getOsmFileLength() {
        File osmFile = MapResourceUtil.INSTANCE.getOsmFile();
        if (osmFile == null) {
            return 0L;
        }
        return osmFile.length();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MbtilesInfo getRoutesFileInfo() {
        File routesFile = MapResourceUtil.INSTANCE.getRoutesFile();
        if (routesFile == null) {
            return null;
        }
        return MapResourceUtilKt.getInfo(routesFile);
    }

    private final long getRoutesFileLength() {
        File routesFile = MapResourceUtil.INSTANCE.getRoutesFile();
        if (routesFile == null) {
            return 0L;
        }
        return routesFile.length();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-0, reason: not valid java name */
    public static final void m1440init$lambda0(final MapUpdateView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        CarbitMapSDKKt.verifyOfflineRights$default(true, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView$init$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1446invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1446invoke() {
                String area;
                MapService mapService = (MapService) ApiService.create(MapService.class);
                MbtilesInfo osmFileInfo = this.this$0.getOsmFileInfo();
                String str = V6Worldview.USA;
                if (osmFileInfo != null && (area = osmFileInfo.getArea()) != null) {
                    str = area;
                }
                Call<ApiResponse<OfflineMapCheckUpdateResponse>> callCheckUpdateOfflineMap = mapService.checkUpdateOfflineMap(new ApiRequest<>("check_for_update", new OfflineMapCheckUpdateRequest(str)));
                AnonymousClass1 anonymousClass1 = new Function2<Integer, String, Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView$init$1$1.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke(((Number) obj).intValue(), (String) obj2);
                        return Unit.f48771a;
                    }

                    public final void invoke(int i7, @NotNull String msg) {
                        Intrinsics.j(msg, "msg");
                        XPopupUtil.showToast$default(XPopupUtil.INSTANCE, msg, 0L, 2, null);
                    }
                };
                final MapUpdateView mapUpdateView = this.this$0;
                callCheckUpdateOfflineMap.enqueue(new ApiResponseCallback(anonymousClass1, null, new Function1<OfflineMapCheckUpdateResponse, Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView$init$1$1.2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((OfflineMapCheckUpdateResponse) obj);
                        return Unit.f48771a;
                    }

                    /* JADX WARN: Code duplicated, block: B:16:0x006a  */
                    /* JADX WARN: Code duplicated, block: B:18:0x006e  */
                    /* JADX WARN: Code duplicated, block: B:20:0x0074  */
                    /* JADX WARN: Code duplicated, block: B:24:0x00b8  */
                    /* JADX WARN: Code duplicated, block: B:26:0x00be  */
                    /* JADX WARN: Code duplicated, block: B:27:0x00c0  */
                    /* JADX WARN: Code duplicated, block: B:29:0x00c6  */
                    /* JADX WARN: Code duplicated, block: B:33:0x010a  */
                    public final void invoke(@Nullable OfflineMapCheckUpdateResponse offlineMapCheckUpdateResponse) {
                        final String url;
                        String str2;
                        String string;
                        int version;
                        MbtilesInfo routesFileInfo;
                        int version2;
                        MbtilesInfo contoursFileInfo;
                        Unit unit = null;
                        if (offlineMapCheckUpdateResponse != null) {
                            final MapUpdateView mapUpdateView2 = mapUpdateView;
                            OfflineMap osm = offlineMapCheckUpdateResponse.getOsm();
                            OfflineMap contours = offlineMapCheckUpdateResponse.getContours();
                            OfflineMap trial = offlineMapCheckUpdateResponse.getTrial();
                            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            if (osm != null) {
                                if (mapUpdateView2.getOsmFileInfo() != null) {
                                    int version3 = osm.getVersion();
                                    MbtilesInfo osmFileInfo2 = mapUpdateView2.getOsmFileInfo();
                                    Intrinsics.g(osmFileInfo2);
                                    if (version3 <= Integer.parseInt(osmFileInfo2.getVersion())) {
                                        if (contours == null) {
                                            if (trial != null) {
                                                if (mapUpdateView2.getRoutesFileInfo() != null) {
                                                    version = trial.getVersion();
                                                    routesFileInfo = mapUpdateView2.getRoutesFileInfo();
                                                    Intrinsics.g(routesFileInfo);
                                                    if (version > Integer.parseInt(routesFileInfo.getVersion())) {
                                                    }
                                                }
                                                objectRef.f49119b = MapExtensionsKt.TRAIL_SOURCE_LAYER;
                                                Context context = mapUpdateView2.getContext();
                                                int i7 = R.string.setting_online_update_has_new_dialog_msg;
                                                String upperCase = ((String) objectRef.f49119b).toUpperCase();
                                                Intrinsics.i(upperCase, "this as java.lang.String).toUpperCase()");
                                                string = context.getString(i7, upperCase, NumberUtilsKt.fileSize(trial.getSize()));
                                                url = trial.getUrl();
                                                booleanRef.f49112b = mapUpdateView2.getRoutesFileInfo() != null;
                                            }
                                            url = null;
                                            str2 = null;
                                        } else {
                                            if (mapUpdateView2.getContoursFileInfo() != null) {
                                                version2 = contours.getVersion();
                                                contoursFileInfo = mapUpdateView2.getContoursFileInfo();
                                                Intrinsics.g(contoursFileInfo);
                                                if (version2 > Integer.parseInt(contoursFileInfo.getVersion())) {
                                                    if (trial != null) {
                                                        if (mapUpdateView2.getRoutesFileInfo() != null) {
                                                            version = trial.getVersion();
                                                            routesFileInfo = mapUpdateView2.getRoutesFileInfo();
                                                            Intrinsics.g(routesFileInfo);
                                                            if (version > Integer.parseInt(routesFileInfo.getVersion())) {
                                                            }
                                                        }
                                                        objectRef.f49119b = MapExtensionsKt.TRAIL_SOURCE_LAYER;
                                                        Context context2 = mapUpdateView2.getContext();
                                                        int i8 = R.string.setting_online_update_has_new_dialog_msg;
                                                        String upperCase2 = ((String) objectRef.f49119b).toUpperCase();
                                                        Intrinsics.i(upperCase2, "this as java.lang.String).toUpperCase()");
                                                        string = context2.getString(i8, upperCase2, NumberUtilsKt.fileSize(trial.getSize()));
                                                        url = trial.getUrl();
                                                        booleanRef.f49112b = mapUpdateView2.getRoutesFileInfo() != null;
                                                    }
                                                    url = null;
                                                    str2 = null;
                                                }
                                            }
                                            objectRef.f49119b = "contours";
                                            Context context3 = mapUpdateView2.getContext();
                                            int i9 = R.string.setting_online_update_has_new_dialog_msg;
                                            String upperCase3 = ((String) objectRef.f49119b).toUpperCase();
                                            Intrinsics.i(upperCase3, "this as java.lang.String).toUpperCase()");
                                            String string2 = context3.getString(i9, upperCase3, NumberUtilsKt.fileSize(contours.getSize()));
                                            String url2 = contours.getUrl();
                                            booleanRef.f49112b = mapUpdateView2.getContoursFileInfo() != null;
                                            str2 = string2;
                                            url = url2;
                                        }
                                    }
                                    str2 = string;
                                }
                                objectRef.f49119b = "osm";
                                string = mapUpdateView2.getContext().getString(R.string.setting_online_update_has_new_dialog_msg, "BASIC", NumberUtilsKt.fileSize(osm.getSize()));
                                url = osm.getUrl();
                                booleanRef.f49112b = mapUpdateView2.getOsmFileInfo() != null;
                                str2 = string;
                            } else if (contours == null) {
                                if (trial != null) {
                                    if (mapUpdateView2.getRoutesFileInfo() != null) {
                                        version = trial.getVersion();
                                        routesFileInfo = mapUpdateView2.getRoutesFileInfo();
                                        Intrinsics.g(routesFileInfo);
                                        if (version > Integer.parseInt(routesFileInfo.getVersion())) {
                                        }
                                    }
                                    objectRef.f49119b = MapExtensionsKt.TRAIL_SOURCE_LAYER;
                                    Context context4 = mapUpdateView2.getContext();
                                    int i10 = R.string.setting_online_update_has_new_dialog_msg;
                                    String upperCase4 = ((String) objectRef.f49119b).toUpperCase();
                                    Intrinsics.i(upperCase4, "this as java.lang.String).toUpperCase()");
                                    string = context4.getString(i10, upperCase4, NumberUtilsKt.fileSize(trial.getSize()));
                                    url = trial.getUrl();
                                    booleanRef.f49112b = mapUpdateView2.getRoutesFileInfo() != null;
                                    str2 = string;
                                }
                                url = null;
                                str2 = null;
                            } else {
                                if (mapUpdateView2.getContoursFileInfo() != null) {
                                    version2 = contours.getVersion();
                                    contoursFileInfo = mapUpdateView2.getContoursFileInfo();
                                    Intrinsics.g(contoursFileInfo);
                                    if (version2 > Integer.parseInt(contoursFileInfo.getVersion())) {
                                        if (trial != null) {
                                            if (mapUpdateView2.getRoutesFileInfo() != null) {
                                                version = trial.getVersion();
                                                routesFileInfo = mapUpdateView2.getRoutesFileInfo();
                                                Intrinsics.g(routesFileInfo);
                                                if (version > Integer.parseInt(routesFileInfo.getVersion())) {
                                                }
                                            }
                                            objectRef.f49119b = MapExtensionsKt.TRAIL_SOURCE_LAYER;
                                            Context context5 = mapUpdateView2.getContext();
                                            int i11 = R.string.setting_online_update_has_new_dialog_msg;
                                            String upperCase5 = ((String) objectRef.f49119b).toUpperCase();
                                            Intrinsics.i(upperCase5, "this as java.lang.String).toUpperCase()");
                                            string = context5.getString(i11, upperCase5, NumberUtilsKt.fileSize(trial.getSize()));
                                            url = trial.getUrl();
                                            booleanRef.f49112b = mapUpdateView2.getRoutesFileInfo() != null;
                                            str2 = string;
                                        }
                                        url = null;
                                        str2 = null;
                                    }
                                }
                                objectRef.f49119b = "contours";
                                Context context6 = mapUpdateView2.getContext();
                                int i12 = R.string.setting_online_update_has_new_dialog_msg;
                                String upperCase6 = ((String) objectRef.f49119b).toUpperCase();
                                Intrinsics.i(upperCase6, "this as java.lang.String).toUpperCase()");
                                String string3 = context6.getString(i12, upperCase6, NumberUtilsKt.fileSize(contours.getSize()));
                                String url3 = contours.getUrl();
                                booleanRef.f49112b = mapUpdateView2.getContoursFileInfo() != null;
                                str2 = string3;
                                url = url3;
                            }
                            if (url != null) {
                                XPopupUtil.showConfirm$default(XPopupUtil.INSTANCE, null, str2, mapUpdateView2.getResources().getString(R.string.setting_online_update), mapUpdateView2.getResources().getString(R.string.mapbox_cancel), false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView$init$1$1$2$1$1$1

                                    /* JADX INFO: renamed from: com.carbit.map.sdk.ui.view.MapUpdateView$init$1$1$2$1$1$1$1, reason: invalid class name */
                                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
                                    @DebugMetadata(c = "com.carbit.map.sdk.ui.view.MapUpdateView$init$1$1$2$1$1$1$1", f = "MapUpdateView.kt", i = {}, l = {144}, m = "invokeSuspend", n = {}, s = {})
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
                                        final /* synthetic */ String $it;
                                        final /* synthetic */ Ref.ObjectRef<String> $type;
                                        int label;
                                        final /* synthetic */ MapUpdateView this$0;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(MapUpdateView mapUpdateView, Ref.ObjectRef<String> objectRef, String str, Continuation<? super AnonymousClass1> continuation) {
                                            super(2, continuation);
                                            this.this$0 = mapUpdateView;
                                            this.$type = objectRef;
                                            this.$it = str;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        @NotNull
                                        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                                            return new AnonymousClass1(this.this$0, this.$type, this.$it, continuation);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        @Nullable
                                        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                                            Object objC = kotlin.coroutines.intrinsics.a.c();
                                            int i7 = this.label;
                                            if (i7 == 0) {
                                                ResultKt.b(obj);
                                                this.label = 1;
                                                if (kotlinx.coroutines.x0.a(500L, this) == objC) {
                                                    return objC;
                                                }
                                            } else {
                                                if (i7 != 1) {
                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }
                                                ResultKt.b(obj);
                                            }
                                            XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                                            String string = this.this$0.getResources().getString(R.string.setting_online_update_dialog_msg);
                                            String string2 = this.this$0.getResources().getString(R.string.setting_online_update);
                                            String string3 = this.this$0.getResources().getString(R.string.mapbox_cancel);
                                            final Ref.ObjectRef<String> objectRef = this.$type;
                                            final String str = this.$it;
                                            XPopupUtil.showConfirm$default(xPopupUtil, null, string, string2, string3, false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView.init.1.1.2.1.1.1.1.1

                                                /* JADX INFO: renamed from: com.carbit.map.sdk.ui.view.MapUpdateView$init$1$1$2$1$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                                                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
                                                @DebugMetadata(c = "com.carbit.map.sdk.ui.view.MapUpdateView$init$1$1$2$1$1$1$1$1$1", f = "MapUpdateView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                                                static final class C00581 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
                                                    final /* synthetic */ String $it;
                                                    final /* synthetic */ Ref.ObjectRef<String> $type;
                                                    int label;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    C00581(Ref.ObjectRef<String> objectRef, String str, Continuation<? super C00581> continuation) {
                                                        super(2, continuation);
                                                        this.$type = objectRef;
                                                        this.$it = str;
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    @NotNull
                                                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                                                        return new C00581(this.$type, this.$it, continuation);
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    @Nullable
                                                    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                                                        kotlin.coroutines.intrinsics.a.c();
                                                        if (this.label != 0) {
                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                        }
                                                        ResultKt.b(obj);
                                                        MbtilesFileUtil mbtilesFileUtil = MbtilesFileUtil.INSTANCE;
                                                        Object obj2 = this.$type.f49119b;
                                                        Intrinsics.g(obj2);
                                                        mbtilesFileUtil.download((String) obj2, this.$it, false);
                                                        return Unit.f48771a;
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    @Nullable
                                                    public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
                                                        return ((C00581) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
                                                    }
                                                }

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                @Override // kotlin.jvm.functions.Function0
                                                public /* bridge */ /* synthetic */ Object invoke() {
                                                    m1448invoke();
                                                    return Unit.f48771a;
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                public final void m1448invoke() {
                                                    kotlinx.coroutines.l.d(kotlinx.coroutines.o0.a(kotlinx.coroutines.d1.b()), null, null, new C00581(objectRef, str, null), 3, null);
                                                }
                                            }, 49, null);
                                            return Unit.f48771a;
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        @Nullable
                                        public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
                                            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
                                        }
                                    }

                                    /* JADX INFO: renamed from: com.carbit.map.sdk.ui.view.MapUpdateView$init$1$1$2$1$1$1$2, reason: invalid class name */
                                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
                                    @DebugMetadata(c = "com.carbit.map.sdk.ui.view.MapUpdateView$init$1$1$2$1$1$1$2", f = "MapUpdateView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                                    static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
                                        final /* synthetic */ String $it;
                                        final /* synthetic */ Ref.ObjectRef<String> $type;
                                        int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass2(Ref.ObjectRef<String> objectRef, String str, Continuation<? super AnonymousClass2> continuation) {
                                            super(2, continuation);
                                            this.$type = objectRef;
                                            this.$it = str;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        @NotNull
                                        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                                            return new AnonymousClass2(this.$type, this.$it, continuation);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        @Nullable
                                        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                                            kotlin.coroutines.intrinsics.a.c();
                                            if (this.label != 0) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            ResultKt.b(obj);
                                            MbtilesFileUtil mbtilesFileUtil = MbtilesFileUtil.INSTANCE;
                                            Object obj2 = this.$type.f49119b;
                                            Intrinsics.g(obj2);
                                            mbtilesFileUtil.download((String) obj2, this.$it, false);
                                            return Unit.f48771a;
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        @Nullable
                                        public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
                                            return ((AnonymousClass2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m1447invoke();
                                        return Unit.f48771a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m1447invoke() {
                                        if (booleanRef.f49112b) {
                                            kotlinx.coroutines.l.d(kotlinx.coroutines.s1.f53158b, kotlinx.coroutines.d1.c(), null, new AnonymousClass1(mapUpdateView2, objectRef, url, null), 2, null);
                                        } else {
                                            kotlinx.coroutines.l.d(kotlinx.coroutines.o0.a(kotlinx.coroutines.d1.b()), null, null, new AnonymousClass2(objectRef, url, null), 3, null);
                                        }
                                    }
                                }, 49, null);
                                unit = Unit.f48771a;
                            }
                            if (unit == null) {
                                XPopupUtil.INSTANCE.showToast(R.string.map_already_update);
                            }
                            unit = Unit.f48771a;
                        }
                        if (unit == null) {
                            XPopupUtil.INSTANCE.showToast(R.string.map_already_update);
                        }
                    }
                }, 2, null));
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-1, reason: not valid java name */
    public static final void m1441init$lambda1(View view) {
        MbtilesFileUtil.INSTANCE.pauseOrNot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-2, reason: not valid java name */
    public static final void m1442init$lambda2(final MapUpdateView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        CarbitMapSDKKt.verifyOfflineRights$default(false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView$init$5$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1450invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1450invoke() {
                FrameLayout frameLayout = this.this$0.getMBinding().vgNext;
                Context context = this.this$0.getContext();
                Intrinsics.i(context, "context");
                final MapUpdateView mapUpdateView = this.this$0;
                frameLayout.addView(new ReadUsbView(context, null, null, "osm", null, null, new Function1<File, Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView$init$5$1.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
                        invoke((File) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull final File it) throws Throwable {
                        Intrinsics.j(it, "it");
                        MbtilesInfo osmFileInfo = mapUpdateView.getOsmFileInfo();
                        if ((osmFileInfo == null ? null : osmFileInfo.getArea()) == null) {
                            mapUpdateView.clearAllOsm();
                            MbtilesFileUtil.copy$default(MbtilesFileUtil.INSTANCE, it, null, 2, null);
                            return;
                        }
                        MbtilesInfo osmFileInfo2 = mapUpdateView.getOsmFileInfo();
                        Intrinsics.g(osmFileInfo2);
                        String area = osmFileInfo2.getArea();
                        Intrinsics.g(area);
                        MbtilesInfo info = MapResourceUtilKt.getInfo(it);
                        if (Intrinsics.e(area, info != null ? info.getArea() : null)) {
                            XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                            String string = mapUpdateView.getContext().getString(R.string.setting_local_update_dialog_msg);
                            String string2 = mapUpdateView.getContext().getString(R.string.mapbox_ok);
                            String string3 = mapUpdateView.getContext().getString(R.string.mapbox_cancel);
                            final MapUpdateView mapUpdateView2 = mapUpdateView;
                            XPopupUtil.showConfirm$default(xPopupUtil, null, string, string2, string3, false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView.init.5.1.1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
                                    m1451invoke();
                                    return Unit.f48771a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m1451invoke() throws Throwable {
                                    mapUpdateView2.clearAllOsm();
                                    MbtilesFileUtil.copy$default(MbtilesFileUtil.INSTANCE, it, null, 2, null);
                                }
                            }, 32, null);
                            return;
                        }
                        XPopupUtil xPopupUtil2 = XPopupUtil.INSTANCE;
                        String string4 = mapUpdateView.getContext().getString(R.string.setting_local_update_change_area_dialog_msg);
                        String string5 = mapUpdateView.getContext().getString(R.string.mapbox_ok);
                        String string6 = mapUpdateView.getContext().getString(R.string.mapbox_cancel);
                        final MapUpdateView mapUpdateView3 = mapUpdateView;
                        XPopupUtil.showConfirm$default(xPopupUtil2, null, string4, string5, string6, false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView.init.5.1.1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
                                m1452invoke();
                                return Unit.f48771a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m1452invoke() throws Throwable {
                                mapUpdateView3.clearAllOsm();
                                mapUpdateView3.clearAllContours();
                                mapUpdateView3.clearAllTrail();
                                MbtilesFileUtil.copy$default(MbtilesFileUtil.INSTANCE, it, null, 2, null);
                            }
                        }, 32, null);
                    }
                }, 54, null));
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-3, reason: not valid java name */
    public static final void m1443init$lambda3(final MapUpdateView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        MbtilesInfo osmFileInfo = this$0.getOsmFileInfo();
        if ((osmFileInfo == null ? null : osmFileInfo.getArea()) == null) {
            return;
        }
        CarbitMapSDKKt.verifyOfflineRights$default(false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView$init$6$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1453invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1453invoke() {
                FrameLayout frameLayout = this.this$0.getMBinding().vgNext;
                Context context = this.this$0.getContext();
                Intrinsics.i(context, "context");
                MbtilesInfo osmFileInfo2 = this.this$0.getOsmFileInfo();
                Intrinsics.g(osmFileInfo2);
                String area = osmFileInfo2.getArea();
                Intrinsics.g(area);
                final MapUpdateView mapUpdateView = this.this$0;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView$init$6$1.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1454invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1454invoke() {
                        XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                        String string = mapUpdateView.getContext().getString(R.string.setting_local_update_no_map_tips, "CONTOURS");
                        Intrinsics.i(string, "context.getString(\n     …                        )");
                        XPopupUtil.showToast$default(xPopupUtil, string, 0L, 2, null);
                    }
                };
                final MapUpdateView mapUpdateView2 = this.this$0;
                frameLayout.addView(new ReadUsbView(context, null, area, "contours", null, function0, new Function1<File, Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView$init$6$1.2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
                        invoke((File) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull final File it) throws Throwable {
                        Intrinsics.j(it, "it");
                        if (mapUpdateView2.getContoursFileInfo() == null) {
                            mapUpdateView2.clearAllContours();
                            MbtilesFileUtil.copy$default(MbtilesFileUtil.INSTANCE, it, null, 2, null);
                            return;
                        }
                        XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                        String string = mapUpdateView2.getContext().getString(R.string.setting_local_update_dialog_msg);
                        String string2 = mapUpdateView2.getContext().getString(R.string.mapbox_ok);
                        String string3 = mapUpdateView2.getContext().getString(R.string.mapbox_cancel);
                        final MapUpdateView mapUpdateView3 = mapUpdateView2;
                        XPopupUtil.showConfirm$default(xPopupUtil, null, string, string2, string3, false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView.init.6.1.2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
                                m1455invoke();
                                return Unit.f48771a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m1455invoke() throws Throwable {
                                mapUpdateView3.clearAllContours();
                                MbtilesFileUtil.copy$default(MbtilesFileUtil.INSTANCE, it, null, 2, null);
                            }
                        }, 32, null);
                    }
                }, 18, null));
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-4, reason: not valid java name */
    public static final void m1444init$lambda4(final MapUpdateView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        MbtilesInfo osmFileInfo = this$0.getOsmFileInfo();
        if ((osmFileInfo == null ? null : osmFileInfo.getArea()) == null) {
            return;
        }
        CarbitMapSDKKt.verifyOfflineRights$default(false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView$init$7$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1456invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1456invoke() {
                FrameLayout frameLayout = this.this$0.getMBinding().vgNext;
                Context context = this.this$0.getContext();
                Intrinsics.i(context, "context");
                MbtilesInfo osmFileInfo2 = this.this$0.getOsmFileInfo();
                Intrinsics.g(osmFileInfo2);
                String area = osmFileInfo2.getArea();
                Intrinsics.g(area);
                final MapUpdateView mapUpdateView = this.this$0;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView$init$7$1.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1457invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1457invoke() {
                        XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                        String string = mapUpdateView.getContext().getString(R.string.setting_local_update_no_map_tips, "TRAIL");
                        Intrinsics.i(string, "context.getString(\n     …                        )");
                        XPopupUtil.showToast$default(xPopupUtil, string, 0L, 2, null);
                    }
                };
                final MapUpdateView mapUpdateView2 = this.this$0;
                frameLayout.addView(new ReadUsbView(context, null, area, MapExtensionsKt.TRAIL_SOURCE_LAYER, null, function0, new Function1<File, Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView$init$7$1.2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
                        invoke((File) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull final File it) throws Throwable {
                        Intrinsics.j(it, "it");
                        if (mapUpdateView2.getRoutesFileInfo() == null) {
                            mapUpdateView2.clearAllTrail();
                            MbtilesFileUtil.copy$default(MbtilesFileUtil.INSTANCE, it, null, 2, null);
                            return;
                        }
                        XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                        String string = mapUpdateView2.getContext().getString(R.string.setting_local_update_dialog_msg);
                        String string2 = mapUpdateView2.getContext().getString(R.string.mapbox_ok);
                        String string3 = mapUpdateView2.getContext().getString(R.string.mapbox_cancel);
                        final MapUpdateView mapUpdateView3 = mapUpdateView2;
                        XPopupUtil.showConfirm$default(xPopupUtil, null, string, string2, string3, false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView.init.7.1.2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
                                m1458invoke();
                                return Unit.f48771a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m1458invoke() throws Throwable {
                                mapUpdateView3.clearAllTrail();
                                MbtilesFileUtil.copy$default(MbtilesFileUtil.INSTANCE, it, null, 2, null);
                            }
                        }, 32, null);
                    }
                }, 18, null));
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: refreshUIDelay$lambda-5, reason: not valid java name */
    public static final void m1445refreshUIDelay$lambda5(MapUpdateView this$0) {
        Intrinsics.j(this$0, "this$0");
        this$0.refreshUI();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    public final void init() {
        refreshUI();
        getMBinding().tvUpdateOnline.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapUpdateView.m1440init$lambda0(this.f2083b, view);
            }
        });
        MbtilesFileUtil mbtilesFileUtil = MbtilesFileUtil.INSTANCE;
        mbtilesFileUtil.setOnlineDownloadStateCallback(new Function2<Boolean, Boolean, Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView.init.2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
                return Unit.f48771a;
            }

            public final void invoke(boolean z6, boolean z7) {
                MapUpdateView.this.getMBinding().setOnlineUpdateStart(Boolean.valueOf(z6));
                MapUpdateView.this.getMBinding().setOnlineUpdatePause(Boolean.valueOf(z7));
            }
        });
        mbtilesFileUtil.setOnlineDownloadProgressCallback(new Function3<Long, Long, Integer, Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView.init.3
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke(((Number) obj).longValue(), ((Number) obj2).longValue(), ((Number) obj3).intValue());
                return Unit.f48771a;
            }

            public final void invoke(long j7, long j8, int i7) {
                MapUpdateView.this.getMBinding().setOnlineUpdateProgressText(NumberUtilsKt.fileSize(j7) + '/' + NumberUtilsKt.fileSize(j8));
                MapUpdateView.this.getMBinding().setOnlineUpdateProgress(Integer.valueOf(i7));
            }
        });
        getMBinding().ivOnlineUpdatePause.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapUpdateView.m1441init$lambda1(view);
            }
        });
        getMBinding().tvUpdateLocalOsm.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapUpdateView.m1442init$lambda2(this.f2088b, view);
            }
        });
        getMBinding().tvUpdateLocalContours.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapUpdateView.m1443init$lambda3(this.f2091b, view);
            }
        });
        getMBinding().tvUpdateLocalTrail.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapUpdateView.m1444init$lambda4(this.f2094b, view);
            }
        });
        getMBinding().setLocalOsmProgress(0);
        mbtilesFileUtil.setOnLocalOsmProgress(new Function3<Long, Long, Integer, Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView.init.8
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke(((Number) obj).longValue(), ((Number) obj2).longValue(), ((Number) obj3).intValue());
                return Unit.f48771a;
            }

            public final void invoke(long j7, long j8, int i7) {
                MapUpdateView.this.getMBinding().setLocalOsmProgressText(NumberUtilsKt.fileSize(j7) + '/' + NumberUtilsKt.fileSize(j8));
                MapUpdateView.this.getMBinding().setLocalOsmProgress(Integer.valueOf(i7));
            }
        });
        getMBinding().setLocalContoursProgress(0);
        mbtilesFileUtil.setOnLocalContoursProgress(new Function3<Long, Long, Integer, Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView.init.9
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke(((Number) obj).longValue(), ((Number) obj2).longValue(), ((Number) obj3).intValue());
                return Unit.f48771a;
            }

            public final void invoke(long j7, long j8, int i7) {
                MapUpdateView.this.getMBinding().setLocalContoursProgressText(NumberUtilsKt.fileSize(j7) + '/' + NumberUtilsKt.fileSize(j8));
                MapUpdateView.this.getMBinding().setLocalContoursProgress(Integer.valueOf(i7));
            }
        });
        getMBinding().setLocalTrailProgress(0);
        mbtilesFileUtil.setOnLocalTrailProgress(new Function3<Long, Long, Integer, Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView.init.10
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke(((Number) obj).longValue(), ((Number) obj2).longValue(), ((Number) obj3).intValue());
                return Unit.f48771a;
            }

            public final void invoke(long j7, long j8, int i7) {
                MapUpdateView.this.getMBinding().setLocalTrailProgressText(NumberUtilsKt.fileSize(j7) + '/' + NumberUtilsKt.fileSize(j8));
                MapUpdateView.this.getMBinding().setLocalTrailProgress(Integer.valueOf(i7));
            }
        });
        mbtilesFileUtil.setOnUpdateCompleted(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.MapUpdateView.init.11
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1449invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1449invoke() {
                XPopupUtil.INSTANCE.showToast(R.string.completed);
                MapUpdateView.this.refreshUIDelay();
            }
        });
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onThemeUpdate() {
        getMBinding().toolbar.onThemeUpdate();
        super.onThemeUpdate();
    }

    public final void refreshUI() {
        String area;
        String mapType;
        String area2;
        String mapType2;
        String area3;
        String mapType3;
        getMBinding().tvStorage.setText(NumberUtilsKt.fileSize(getOsmFileLength() + getContoursFileLength() + getRoutesFileLength()) + '/' + NumberUtilsKt.fileSize(MbtilesFileUtil.INSTANCE.getTotalSpaceBytes(MapResourceUtil.getBasicFolder$default(MapResourceUtil.INSTANCE, null, 1, null))));
        getMBinding().setOnlineUpdateEnable(Boolean.valueOf(getOsmFileInfo() != null));
        getMBinding().setShowOsm(Boolean.valueOf(getOsmFileInfo() != null));
        TextView textView = getMBinding().tvOsmTitle;
        StringBuilder sb = new StringBuilder();
        MbtilesInfo osmFileInfo = getOsmFileInfo();
        sb.append((Object) ((osmFileInfo == null || (area = osmFileInfo.getArea()) == null) ? null : MbtilesFileUtilKt.fullName(area)));
        sb.append("   ");
        MbtilesInfo osmFileInfo2 = getOsmFileInfo();
        sb.append((Object) ((osmFileInfo2 == null || (mapType = osmFileInfo2.getMapType()) == null) ? null : MbtilesFileUtilKt.conversion(mapType)));
        textView.setText(sb.toString());
        TextView textView2 = getMBinding().tvOsmVersion;
        MbtilesInfo osmFileInfo3 = getOsmFileInfo();
        textView2.setText(Intrinsics.s("v. ", osmFileInfo3 == null ? null : osmFileInfo3.getVersion()));
        getMBinding().tvOsmStorage.setText(NumberUtilsKt.fileSize(getOsmFileLength()));
        getMBinding().setShowContours(Boolean.valueOf(getContoursFileInfo() != null));
        TextView textView3 = getMBinding().tvContoursTitle;
        StringBuilder sb2 = new StringBuilder();
        MbtilesInfo contoursFileInfo = getContoursFileInfo();
        sb2.append((Object) ((contoursFileInfo == null || (area2 = contoursFileInfo.getArea()) == null) ? null : MbtilesFileUtilKt.fullName(area2)));
        sb2.append("   ");
        MbtilesInfo contoursFileInfo2 = getContoursFileInfo();
        sb2.append((Object) ((contoursFileInfo2 == null || (mapType2 = contoursFileInfo2.getMapType()) == null) ? null : MbtilesFileUtilKt.conversion(mapType2)));
        textView3.setText(sb2.toString());
        TextView textView4 = getMBinding().tvContoursVersion;
        MbtilesInfo contoursFileInfo3 = getContoursFileInfo();
        textView4.setText(Intrinsics.s("v. ", contoursFileInfo3 == null ? null : contoursFileInfo3.getVersion()));
        getMBinding().tvContoursStorage.setText(NumberUtilsKt.fileSize(getContoursFileLength()));
        getMBinding().setShowTrail(Boolean.valueOf(getRoutesFileInfo() != null));
        TextView textView5 = getMBinding().tvTrailTitle;
        StringBuilder sb3 = new StringBuilder();
        MbtilesInfo routesFileInfo = getRoutesFileInfo();
        sb3.append((Object) ((routesFileInfo == null || (area3 = routesFileInfo.getArea()) == null) ? null : MbtilesFileUtilKt.fullName(area3)));
        sb3.append("   ");
        MbtilesInfo routesFileInfo2 = getRoutesFileInfo();
        sb3.append((Object) ((routesFileInfo2 == null || (mapType3 = routesFileInfo2.getMapType()) == null) ? null : MbtilesFileUtilKt.conversion(mapType3)));
        textView5.setText(sb3.toString());
        TextView textView6 = getMBinding().tvTrailVersion;
        MbtilesInfo routesFileInfo3 = getRoutesFileInfo();
        textView6.setText(Intrinsics.s("v. ", routesFileInfo3 != null ? routesFileInfo3.getVersion() : null));
        getMBinding().tvTrailStorage.setText(NumberUtilsKt.fileSize(getRoutesFileLength()));
        getMBinding().tvUpdateLocalContours.setEnabled(getOsmFileInfo() != null);
        getMBinding().tvUpdateLocalTrail.setEnabled(getOsmFileInfo() != null);
    }

    public final void refreshUIDelay() {
        postDelayed(new Runnable() { // from class: com.carbit.map.sdk.ui.view.n0
            @Override // java.lang.Runnable
            public final void run() {
                MapUpdateView.m1445refreshUIDelay$lambda5(this.f2080b);
            }
        }, 500L);
    }

    public /* synthetic */ MapUpdateView(Context context, AttributeSet attributeSet, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapUpdateView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        inflate(R.layout.view_map_update);
        init();
    }
}
