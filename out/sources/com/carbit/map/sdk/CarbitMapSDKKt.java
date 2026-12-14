package com.carbit.map.sdk;

import com.blankj.utilcode.util.NetworkUtils;
import com.blankj.utilcode.util.Utils;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.http.data.ApiRequest;
import com.carbit.http.data.ApiResponseCallback;
import com.carbit.http.data.interceptor.CarbitInterceptor;
import com.carbit.map.sdk.entity.LoginData;
import com.carbit.map.sdk.entity.LoginUserInfo;
import com.carbit.map.sdk.service.MapServiceKt;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.s1;
import kotlinx.coroutines.x0;
import net.easyconn.carman.common.httpapi.HttpConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\u001aY\u0010\u0000\u001a\u00020\u00012O\u0010\u0002\u001aK\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u0003H\u0000\u001a\u0016\u0010\n\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0000\u001a4\u0010\f\u001a\u00020\u00012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0000\u001a\u001e\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0000\u001a\u0016\u0010\u0012\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0000\u001a\u0016\u0010\u0013\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0000\u001a\u0016\u0010\u0014\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0000\u001a2\u0010\u0015\u001a\u00020\u00012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b\u001a*\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00112\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0000\u001a\u0016\u0010\u0019\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0000\u001a\u0016\u0010\u001a\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0000\u001a \u0010\u001b\u001a\u00020\u00012\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0000¨\u0006\u001e"}, d2 = {"needAccountLogin", "", "doNext", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "userId", "nickName", HttpConstants.AVATAR, "needDeviceLogin", "Lkotlin/Function0;", "showNetDialog", FileDownloadModel.ERR_MSG, "cancelListener", "skinChangedListeners", "isDarkMode", "", "verifyAccountToken", "verifyGroupPermission", "verifyNavigationPermission", "verifyNetWork", "verifyOfflineRights", "verifyWifi", "verifyWifiMsg", "verifyOnlineRights", "verifyStoragePermission", "verifyTrackPermission", "type", "", "module_map_sdk_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class CarbitMapSDKKt {

    /* JADX INFO: renamed from: com.carbit.map.sdk.CarbitMapSDKKt$showNetDialog$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.CarbitMapSDKKt$showNetDialog$1", f = "CarbitMapSDK.kt", i = {}, l = {811}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $cancelListener;
        final /* synthetic */ Function0<Unit> $doNext;
        final /* synthetic */ String $errMsg;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Function0<Unit> function0, Function0<Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$errMsg = str;
            this.$cancelListener = function0;
            this.$doNext = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$errMsg, this.$cancelListener, this.$doNext, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                this.label = 1;
                if (x0.a(500L, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
            String string = this.$errMsg;
            if (string == null) {
                string = Utils.getApp().getString(R.string.network_error);
                Intrinsics.i(string, "getApp().getString(R.string.network_error)");
            }
            String str = string;
            String string2 = Utils.getApp().getString(R.string.retry);
            String string3 = Utils.getApp().getString(R.string.close);
            final Function0<Unit> function0 = this.$cancelListener;
            Function0<Unit> function1 = new Function0<Unit>() { // from class: com.carbit.map.sdk.CarbitMapSDKKt.showNetDialog.1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1361invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1361invoke() {
                    Function0<Unit> function2 = function0;
                    if (function2 == null) {
                        return;
                    }
                    function2.invoke();
                }
            };
            final String str2 = this.$errMsg;
            final Function0<Unit> function2 = this.$cancelListener;
            final Function0<Unit> function3 = this.$doNext;
            xPopupUtil.showConfirm(null, str, string2, string3, false, function1, new Function0<Unit>() { // from class: com.carbit.map.sdk.CarbitMapSDKKt.showNetDialog.1.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1362invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1362invoke() {
                    CarbitMapSDKKt.verifyNetWork(str2, function2, function3);
                }
            });
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public static final void needAccountLogin(@NotNull final Function3<? super String, ? super String, ? super String, Unit> doNext) {
        Intrinsics.j(doNext, "doNext");
        Function1<Function1<? super LoginUserInfo, Unit>, Unit> needAccountLogin = CarbitMapSDK.INSTANCE.getNeedAccountLogin();
        if (needAccountLogin == null) {
            return;
        }
        needAccountLogin.invoke(new Function1<LoginUserInfo, Unit>() { // from class: com.carbit.map.sdk.CarbitMapSDKKt$needAccountLogin$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((LoginUserInfo) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable LoginUserInfo loginUserInfo) {
                String id;
                CarbitMapSDK.INSTANCE.setLoginUserInfo(loginUserInfo);
                if (loginUserInfo == null || (id = loginUserInfo.getId()) == null) {
                    return;
                }
                doNext.invoke(id, loginUserInfo.getNickName(), loginUserInfo.getAvatar());
            }
        });
    }

    public static final void needDeviceLogin(@NotNull final Function0<Unit> doNext) {
        Unit unit;
        Intrinsics.j(doNext, "doNext");
        Function1<Function0<Unit>, Unit> needDeviceLogin = CarbitMapSDK.INSTANCE.getNeedDeviceLogin();
        if (needDeviceLogin == null) {
            unit = null;
        } else {
            needDeviceLogin.invoke(new Function0<Unit>() { // from class: com.carbit.map.sdk.CarbitMapSDKKt$needDeviceLogin$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1360invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1360invoke() {
                    doNext.invoke();
                }
            });
            unit = Unit.f48771a;
        }
        if (unit == null) {
            doNext.invoke();
        }
    }

    public static final void showNetDialog(@Nullable String str, @Nullable Function0<Unit> function0, @NotNull Function0<Unit> doNext) {
        Intrinsics.j(doNext, "doNext");
        l.d(s1.f53158b, d1.c(), null, new AnonymousClass1(str, function0, doNext, null), 2, null);
    }

    public static /* synthetic */ void showNetDialog$default(String str, Function0 function0, Function0 function1, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = null;
        }
        if ((i7 & 2) != 0) {
            function0 = null;
        }
        showNetDialog(str, function0, function1);
    }

    public static final void skinChangedListeners(boolean z6, @NotNull Function0<Unit> doNext) {
        Unit unit;
        Intrinsics.j(doNext, "doNext");
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        carbitMapSDK.setDarkMode(z6);
        Function1<Boolean, Unit> skinChangedListeners = carbitMapSDK.getSkinChangedListeners();
        if (skinChangedListeners == null) {
            unit = null;
        } else {
            skinChangedListeners.invoke(Boolean.valueOf(z6));
            unit = Unit.f48771a;
        }
        if (unit == null) {
            doNext.invoke();
        }
    }

    public static final void verifyAccountToken(@NotNull final Function0<Unit> doNext) {
        Intrinsics.j(doNext, "doNext");
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        if (carbitMapSDK.getLoginUserInfo() == null) {
            return;
        }
        String str = CarbitInterceptor.userToken;
        if (str != null && str.length() != 0) {
            doNext.invoke();
            return;
        }
        LoginUserInfo loginUserInfo = carbitMapSDK.getLoginUserInfo();
        if (loginUserInfo == null) {
            return;
        }
        MapServiceKt.createMapService().login(new ApiRequest<>(HttpConstants.LOGIN, new LoginData(loginUserInfo.getId(), loginUserInfo.getNickName(), loginUserInfo.getAvatar(), null, null, 24, null))).enqueue(new ApiResponseCallback(new Function2<Integer, String, Unit>() { // from class: com.carbit.map.sdk.CarbitMapSDKKt$verifyAccountToken$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke(((Number) obj).intValue(), (String) obj2);
                return Unit.f48771a;
            }

            public final void invoke(int i7, @NotNull String msg) {
                Intrinsics.j(msg, "msg");
                XPopupUtil.showToast$default(XPopupUtil.INSTANCE, msg, 0L, 2, null);
            }
        }, null, new Function1<LoginData, Unit>() { // from class: com.carbit.map.sdk.CarbitMapSDKKt$verifyAccountToken$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((LoginData) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable LoginData loginData) {
                String token;
                if (loginData == null || (token = loginData.getToken()) == null) {
                    return;
                }
                Function0<Unit> function0 = doNext;
                CarbitInterceptor.userToken = token;
                function0.invoke();
            }
        }, 2, null));
    }

    public static final void verifyGroupPermission(@NotNull Function0<Unit> doNext) {
        Unit unit;
        Intrinsics.j(doNext, "doNext");
        Function1<Function0<Unit>, Unit> verifyGroupPermissionBlock = CarbitMapSDK.INSTANCE.getVerifyGroupPermissionBlock();
        if (verifyGroupPermissionBlock == null) {
            unit = null;
        } else {
            verifyGroupPermissionBlock.invoke(doNext);
            unit = Unit.f48771a;
        }
        if (unit == null) {
            doNext.invoke();
        }
    }

    public static final void verifyNavigationPermission(@NotNull Function0<Unit> doNext) {
        Unit unit;
        Intrinsics.j(doNext, "doNext");
        Function1<Function0<Unit>, Unit> verifyNavigationPermissionBlock = CarbitMapSDK.INSTANCE.getVerifyNavigationPermissionBlock();
        if (verifyNavigationPermissionBlock == null) {
            unit = null;
        } else {
            verifyNavigationPermissionBlock.invoke(doNext);
            unit = Unit.f48771a;
        }
        if (unit == null) {
            doNext.invoke();
        }
    }

    public static final void verifyNetWork(@Nullable String str, @Nullable Function0<Unit> function0, @NotNull Function0<Unit> doNext) {
        Intrinsics.j(doNext, "doNext");
        if (NetworkUtils.isConnected()) {
            doNext.invoke();
        } else {
            showNetDialog(str, function0, doNext);
        }
    }

    public static /* synthetic */ void verifyNetWork$default(String str, Function0 function0, Function0 function1, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = null;
        }
        if ((i7 & 2) != 0) {
            function0 = null;
        }
        verifyNetWork(str, function0, function1);
    }

    public static final void verifyOfflineRights(boolean z6, @Nullable String str, @NotNull Function0<Unit> doNext) {
        Unit unit;
        Intrinsics.j(doNext, "doNext");
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        Function3<Boolean, String, Function0<Unit>, Unit> verifyOfflineRightsBlock = carbitMapSDK.getVerifyOfflineRightsBlock();
        if (verifyOfflineRightsBlock == null) {
            unit = null;
        } else {
            if (carbitMapSDK.getRightLimit()) {
                verifyOfflineRightsBlock.invoke(Boolean.valueOf(z6), str, doNext);
            } else {
                doNext.invoke();
            }
            unit = Unit.f48771a;
        }
        if (unit == null) {
            doNext.invoke();
        }
    }

    public static /* synthetic */ void verifyOfflineRights$default(boolean z6, String str, Function0 function0, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str = null;
        }
        verifyOfflineRights(z6, str, function0);
    }

    public static final void verifyOnlineRights(@NotNull Function0<Unit> doNext) {
        Unit unit;
        Intrinsics.j(doNext, "doNext");
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        Function1<Function0<Unit>, Unit> verifyOnlineRightsBlock = carbitMapSDK.getVerifyOnlineRightsBlock();
        if (verifyOnlineRightsBlock == null) {
            unit = null;
        } else {
            if (carbitMapSDK.getRightLimit()) {
                verifyOnlineRightsBlock.invoke(doNext);
            } else {
                doNext.invoke();
            }
            unit = Unit.f48771a;
        }
        if (unit == null) {
            doNext.invoke();
        }
    }

    public static final void verifyStoragePermission(@NotNull Function0<Unit> doNext) {
        Unit unit;
        Intrinsics.j(doNext, "doNext");
        Function1<Function0<Unit>, Unit> verifyStoragePermissionBlock = CarbitMapSDK.INSTANCE.getVerifyStoragePermissionBlock();
        if (verifyStoragePermissionBlock == null) {
            unit = null;
        } else {
            verifyStoragePermissionBlock.invoke(doNext);
            unit = Unit.f48771a;
        }
        if (unit == null) {
            doNext.invoke();
        }
    }

    public static final void verifyTrackPermission(int i7, @NotNull Function0<Unit> doNext) {
        Unit unit;
        Intrinsics.j(doNext, "doNext");
        Function2<Integer, Function0<Unit>, Unit> verifyTrackPermissionBlock = CarbitMapSDK.INSTANCE.getVerifyTrackPermissionBlock();
        if (verifyTrackPermissionBlock == null) {
            unit = null;
        } else {
            verifyTrackPermissionBlock.invoke(Integer.valueOf(i7), doNext);
            unit = Unit.f48771a;
        }
        if (unit == null) {
            doNext.invoke();
        }
    }

    public static /* synthetic */ void verifyTrackPermission$default(int i7, Function0 function0, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i7 = 0;
        }
        verifyTrackPermission(i7, function0);
    }
}
