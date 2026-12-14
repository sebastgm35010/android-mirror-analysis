package com.carbit.group.core.socket;

import android.app.Application;
import android.location.Location;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.carbit.group.GroupOption;
import com.carbit.group.bean.ErrorResponse;
import com.carbit.group.bean.WsConnParams;
import com.carbit.group.bean.socket.GroupConnectResponse;
import com.carbit.group.bean.socket.OnlineMembersResponse;
import com.carbit.group.bean.socket.ReportLocationResponse;
import com.carbit.group.bean.socket.bcst.GroupDestinationChangedBcst;
import com.carbit.group.bean.socket.bcst.GroupNameChangedBcst;
import com.carbit.group.bean.socket.bcst.GroupParamsChangedBcst;
import com.carbit.group.bean.socket.bcst.GroupPasswordChangedBcst;
import com.carbit.group.bean.socket.bcst.MemberSettingChangedBcst;
import com.carbit.group.bean.socket.bcst.MemberStatusBcst;
import com.carbit.group.bean.socket.bcst.ReportLocationBcst;
import com.carbit.group.bean.socket.ntf.DisconnectNtf;
import com.carbit.group.callback.Error;
import com.carbit.group.callback.ListenCallback;
import com.carbit.group.callback.ResponseCallback;
import com.carbit.group.core.LogUtil;
import com.carbit.group.core.MemoryCache;
import com.carbit.group.core.NetworkUtil;
import com.carbit.group.core.socket.request.JoinRequest;
import com.google.android.exoplayer2.util.MimeTypes;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import m0.b;
import m0.e;
import n0.a;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Õ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001L\b\u0000\u0018\u0000 j2\u00020\u0001:\u0001jB\u000f\u0012\u0006\u00104\u001a\u000203¢\u0006\u0004\bh\u0010iJ\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\tJ!\u0010\u000f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0012J+\u0010 \u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010\u0012J\u0017\u0010$\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010#¢\u0006\u0004\b$\u0010%J\r\u0010'\u001a\u00020&¢\u0006\u0004\b'\u0010(J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010)J%\u0010-\u001a\u00020\u00072\u0006\u0010+\u001a\u00020*2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010\u001d¢\u0006\u0004\b-\u0010.J#\u00101\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u00192\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002000\u001d¢\u0006\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010?R\u0018\u0010@\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u001e\u0010B\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010D\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u001c\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010J\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010P\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010S\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010V\u001a\u00020U8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010Y\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010ZR\u0014\u0010\\\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010ZR \u0010^\u001a\b\u0012\u0004\u0012\u00020\u001e0]8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u0014\u0010c\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010f\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010g¨\u0006k"}, d2 = {"Lcom/carbit/group/core/socket/WebSocket;", "", "", TypedValues.TransitionType.S_FROM, "getConnectAddress", "(Ljava/lang/String;)Ljava/lang/String;", "address", "", "wsConnect", "(Ljava/lang/String;)V", "reason", "disconnect", "", "code", CrashHianalyticsData.MESSAGE, "callbackError", "(ILjava/lang/String;)V", "registerNetworkReceiver", "()V", "unRegisterNetworkReceiver", "Lcom/carbit/group/GroupOption;", "option", "setOption", "(Lcom/carbit/group/GroupOption;)V", "release", "", "roomId", "Lcom/carbit/group/bean/WsConnParams;", "wsConnParams", "Lcom/carbit/group/callback/ResponseCallback;", "Lcom/carbit/group/bean/socket/GroupConnectResponse;", "callback", "groupConnect", "(JLcom/carbit/group/bean/WsConnParams;Lcom/carbit/group/callback/ResponseCallback;)V", "groupDisconnect", "Lcom/carbit/group/callback/ListenCallback;", "setListenCallback", "(Lcom/carbit/group/callback/ListenCallback;)V", "", "isConnected", "()Z", "()J", "Landroid/location/Location;", EasyDriveProp.LOC, "Lcom/carbit/group/bean/socket/ReportLocationResponse;", "reportLocation", "(Landroid/location/Location;Lcom/carbit/group/callback/ResponseCallback;)V", "id", "Lcom/carbit/group/bean/socket/OnlineMembersResponse;", "getOnlineMembers", "(JLcom/carbit/group/callback/ResponseCallback;)V", "Lcom/carbit/group/core/MemoryCache;", "memoryCache", "Lcom/carbit/group/core/MemoryCache;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "Lcom/carbit/group/core/socket/NetworkType;", "networkType", "Lcom/carbit/group/core/socket/NetworkType;", "Lm0/e;", "socket", "Lm0/e;", "J", "mListenCallback", "Lcom/carbit/group/callback/ListenCallback;", "mGroupConnectResponseCallback", "Lcom/carbit/group/callback/ResponseCallback;", "token", "Ljava/lang/String;", "Ljava/util/LinkedList;", "wsServers", "Ljava/util/LinkedList;", "Lcom/carbit/group/core/socket/NetworkReceiver;", "networkReceiver", "Lcom/carbit/group/core/socket/NetworkReceiver;", "com/carbit/group/core/socket/WebSocket$networkChangedListener$1", "networkChangedListener", "Lcom/carbit/group/core/socket/WebSocket$networkChangedListener$1;", "Lcom/carbit/group/core/socket/RequestFactory;", "mRequestFactory", "Lcom/carbit/group/core/socket/RequestFactory;", "Lcom/carbit/group/core/socket/BroadcastFactory;", "mBroadcastFactory", "Lcom/carbit/group/core/socket/BroadcastFactory;", "Lcom/carbit/group/core/socket/NotificationFactory;", "mNotificationFactory", "Lcom/carbit/group/core/socket/NotificationFactory;", "Ln0/a$a;", "EVENT_CONNECT", "Ln0/a$a;", "EVENT_DISCONNECT", "EVENT_CONNECT_ERROR", "Lcom/carbit/group/core/socket/RespCallback;", "mJoinRespCallback", "Lcom/carbit/group/core/socket/RespCallback;", "getMJoinRespCallback$module_group_sdk_release", "()Lcom/carbit/group/core/socket/RespCallback;", "Lcom/carbit/group/core/socket/BroadcastCallback;", "mBroadcastCallback", "Lcom/carbit/group/core/socket/BroadcastCallback;", "Lcom/carbit/group/core/socket/NotificationCallback;", "mNotificationCallback", "Lcom/carbit/group/core/socket/NotificationCallback;", "<init>", "(Lcom/carbit/group/core/MemoryCache;)V", "Companion", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1})
public final class WebSocket {

    @NotNull
    private static final String TAG = "WebSocket";

    @NotNull
    private final a.InterfaceC0268a EVENT_CONNECT;

    @NotNull
    private final a.InterfaceC0268a EVENT_CONNECT_ERROR;

    @NotNull
    private final a.InterfaceC0268a EVENT_DISCONNECT;
    private Application application;

    @NotNull
    private final BroadcastCallback mBroadcastCallback;
    private BroadcastFactory mBroadcastFactory;

    @Nullable
    private ResponseCallback<GroupConnectResponse> mGroupConnectResponseCallback;

    @NotNull
    private final RespCallback<GroupConnectResponse> mJoinRespCallback;

    @Nullable
    private ListenCallback mListenCallback;

    @NotNull
    private final NotificationCallback mNotificationCallback;
    private NotificationFactory mNotificationFactory;
    private RequestFactory mRequestFactory;

    @NotNull
    private final MemoryCache memoryCache;

    @NotNull
    private final WebSocket$networkChangedListener$1 networkChangedListener;

    @Nullable
    private NetworkReceiver networkReceiver;
    private NetworkType networkType;
    private long roomId;

    @Nullable
    private e socket;

    @Nullable
    private String token;

    @NotNull
    private LinkedList<String> wsServers;

    /* JADX WARN: Type inference failed for: r2v2, types: [com.carbit.group.core.socket.WebSocket$networkChangedListener$1] */
    public WebSocket(@NotNull MemoryCache memoryCache) {
        Intrinsics.j(memoryCache, "memoryCache");
        this.memoryCache = memoryCache;
        this.wsServers = new LinkedList<>();
        this.networkChangedListener = new NetworkReceiver.INetworkChangedListener() { // from class: com.carbit.group.core.socket.WebSocket$networkChangedListener$1
            @Override // com.carbit.group.core.socket.NetworkReceiver.INetworkChangedListener
            public void onNetworkChanged(@NotNull NetworkType type) {
                Intrinsics.j(type, "type");
                this.this$0.networkType = type;
            }
        };
        this.EVENT_CONNECT = new a.InterfaceC0268a() { // from class: com.carbit.group.core.socket.WebSocket$EVENT_CONNECT$1
            @Override // n0.a.InterfaceC0268a
            public void call(@NotNull Object... args) throws JSONException {
                Intrinsics.j(args, "args");
                LogUtil.INSTANCE.d("WebSocket", "Socket Connect Success ------>>>>>>>>>>>>>>>>>>>>>>>>");
                e eVar = this.this$0.socket;
                if (eVar == null) {
                    return;
                }
                WebSocket webSocket = this.this$0;
                eVar.d("connect", this);
                String str = webSocket.token;
                if (str == null || str.length() == 0) {
                    webSocket.disconnect("token(" + ((Object) webSocket.token) + ") null or empty");
                    webSocket.callbackError(-1, "token(" + ((Object) webSocket.token) + ") null or empty");
                    return;
                }
                RequestFactory requestFactory = webSocket.mRequestFactory;
                RequestFactory requestFactory2 = null;
                if (requestFactory == null) {
                    Intrinsics.B("mRequestFactory");
                    requestFactory = null;
                }
                JoinRequest join = requestFactory.getJoin();
                String str2 = webSocket.token;
                Intrinsics.g(str2);
                join.setToken(str2);
                RequestFactory requestFactory3 = webSocket.mRequestFactory;
                if (requestFactory3 == null) {
                    Intrinsics.B("mRequestFactory");
                } else {
                    requestFactory2 = requestFactory3;
                }
                requestFactory2.getJoin().emit(webSocket.socket);
            }
        };
        this.EVENT_DISCONNECT = new a.InterfaceC0268a() { // from class: com.carbit.group.core.socket.WebSocket$EVENT_DISCONNECT$1
            @Override // n0.a.InterfaceC0268a
            public void call(@NotNull Object... args) {
                String strValueOf;
                Intrinsics.j(args, "args");
                e eVar = this.this$0.socket;
                if (eVar != null) {
                    eVar.b();
                }
                Application application = null;
                this.this$0.socket = null;
                if (args.length == 0) {
                    LogUtil.INSTANCE.d("WebSocket", Intrinsics.s("Socket Disconnect ------>>>>>>>>>>>>>>>>>>>>>>>> args: ", args));
                    Application application2 = this.this$0.application;
                    if (application2 == null) {
                        Intrinsics.B(MimeTypes.BASE_TYPE_APPLICATION);
                    } else {
                        application = application2;
                    }
                    strValueOf = Error.getMessage(application, Error.Code.ERROR_SOCKET_DISCONNECT);
                    if (strValueOf == null) {
                        strValueOf = "On Disconnect";
                    }
                } else {
                    LogUtil.INSTANCE.d("WebSocket", Intrinsics.s("Socket Disconnect ------>>>>>>>>>>>>>>>>>>>>>>>> obj: ", args[0]));
                    Application application3 = this.this$0.application;
                    if (application3 == null) {
                        Intrinsics.B(MimeTypes.BASE_TYPE_APPLICATION);
                    } else {
                        application = application3;
                    }
                    String message = Error.getMessage(application, Error.Code.ERROR_SOCKET_DISCONNECT);
                    strValueOf = message == null ? String.valueOf(args[0]) : message;
                }
                Intrinsics.i(strValueOf, "if (args.isEmpty()) {\n  ….toString()\n            }");
                this.this$0.callbackError(Error.Code.ERROR_SOCKET_DISCONNECT, strValueOf);
            }
        };
        this.EVENT_CONNECT_ERROR = new a.InterfaceC0268a() { // from class: com.carbit.group.core.socket.WebSocket$EVENT_CONNECT_ERROR$1
            @Override // n0.a.InterfaceC0268a
            public void call(@NotNull Object... args) {
                Intrinsics.j(args, "args");
                e eVar = this.this$0.socket;
                if (eVar != null) {
                    eVar.b();
                }
                this.this$0.socket = null;
                String connectAddress = this.this$0.getConnectAddress("connect error");
                if (connectAddress != null && connectAddress.length() != 0) {
                    this.this$0.wsConnect(connectAddress);
                    return;
                }
                if (args.length == 0) {
                    LogUtil.INSTANCE.e("WebSocket", Intrinsics.s("Socket Connect Error ------>>>>>>>>>>>>>>>>>>>>>>>> args:", args));
                    this.this$0.callbackError(-1, "error empty");
                    return;
                }
                Object obj = args[0];
                if (obj instanceof Exception) {
                    LogUtil.INSTANCE.e("WebSocket", Intrinsics.s("Socket Connect Error ------>>>>>>>>>>>>>>>>>>>>>>>> exception obj:", obj));
                    this.this$0.callbackError(-1, ((Exception) obj).getMessage());
                } else {
                    LogUtil.INSTANCE.e("WebSocket", Intrinsics.s("Socket Connect Error ------>>>>>>>>>>>>>>>>>>>>>>>> obj:", obj));
                    this.this$0.callbackError(-1, obj.toString());
                }
            }
        };
        this.mJoinRespCallback = new RespCallback<GroupConnectResponse>() { // from class: com.carbit.group.core.socket.WebSocket$mJoinRespCallback$1
            @Override // com.carbit.group.core.socket.RespCallback
            public void onFailure(@NotNull ErrorResponse error) {
                Intrinsics.j(error, "error");
                this.this$0.disconnect("join onFailure()");
                ResponseCallback responseCallback = this.this$0.mGroupConnectResponseCallback;
                if (responseCallback != null) {
                    responseCallback._onFailure$module_group_sdk_release(error);
                }
                this.this$0.mGroupConnectResponseCallback = null;
            }

            @Override // com.carbit.group.core.socket.RespCallback
            public void onResponse(@NotNull GroupConnectResponse response) {
                Intrinsics.j(response, "response");
                ResponseCallback responseCallback = this.this$0.mGroupConnectResponseCallback;
                if (responseCallback != null) {
                    responseCallback._onResponse$module_group_sdk_release(response);
                }
                NotificationFactory notificationFactory = null;
                this.this$0.mGroupConnectResponseCallback = null;
                BroadcastFactory broadcastFactory = this.this$0.mBroadcastFactory;
                if (broadcastFactory == null) {
                    Intrinsics.B("mBroadcastFactory");
                    broadcastFactory = null;
                }
                broadcastFactory.on(this.this$0.socket);
                NotificationFactory notificationFactory2 = this.this$0.mNotificationFactory;
                if (notificationFactory2 == null) {
                    Intrinsics.B("mNotificationFactory");
                } else {
                    notificationFactory = notificationFactory2;
                }
                notificationFactory.on(this.this$0.socket);
            }
        };
        this.mBroadcastCallback = new BroadcastCallback() { // from class: com.carbit.group.core.socket.WebSocket$mBroadcastCallback$1
            @Override // com.carbit.group.core.socket.BroadcastCallback
            public void onGroupDestinationChanged(@NotNull GroupDestinationChangedBcst bcst) {
                Intrinsics.j(bcst, "bcst");
                ListenCallback listenCallback = this.this$0.mListenCallback;
                if (listenCallback == null) {
                    return;
                }
                listenCallback._onGroupDestinationChangedBcst$module_group_sdk_release(bcst);
            }

            @Override // com.carbit.group.core.socket.BroadcastCallback
            public void onGroupNameChanged(@NotNull GroupNameChangedBcst bcst) {
                Intrinsics.j(bcst, "bcst");
                ListenCallback listenCallback = this.this$0.mListenCallback;
                if (listenCallback == null) {
                    return;
                }
                listenCallback._onGroupNameChangedBcst$module_group_sdk_release(bcst);
            }

            @Override // com.carbit.group.core.socket.BroadcastCallback
            public void onGroupParamsChanged(@NotNull GroupParamsChangedBcst bcst) {
                Intrinsics.j(bcst, "bcst");
                ListenCallback listenCallback = this.this$0.mListenCallback;
                if (listenCallback == null) {
                    return;
                }
                listenCallback._onGroupParamsChangedBcst$module_group_sdk_release(bcst);
            }

            @Override // com.carbit.group.core.socket.BroadcastCallback
            public void onGroupPasswordChanged(@NotNull GroupPasswordChangedBcst bcst) {
                Intrinsics.j(bcst, "bcst");
                ListenCallback listenCallback = this.this$0.mListenCallback;
                if (listenCallback == null) {
                    return;
                }
                listenCallback._onGroupPasswordChangedBcst$module_group_sdk_release(bcst);
            }

            @Override // com.carbit.group.core.socket.BroadcastCallback
            public void onMemberJoined(@NotNull MemberStatusBcst bcst) {
                Intrinsics.j(bcst, "bcst");
                ListenCallback listenCallback = this.this$0.mListenCallback;
                if (listenCallback == null) {
                    return;
                }
                listenCallback._onMemberJoinedBcst$module_group_sdk_release(bcst);
            }

            @Override // com.carbit.group.core.socket.BroadcastCallback
            public void onMemberLeft(@NotNull MemberStatusBcst bcst) {
                Intrinsics.j(bcst, "bcst");
                ListenCallback listenCallback = this.this$0.mListenCallback;
                if (listenCallback == null) {
                    return;
                }
                listenCallback._onMemberLeftBcst$module_group_sdk_release(bcst);
            }

            @Override // com.carbit.group.core.socket.BroadcastCallback
            public void onMemberReportLocation(@NotNull ReportLocationBcst bcst) {
                Intrinsics.j(bcst, "bcst");
                ListenCallback listenCallback = this.this$0.mListenCallback;
                if (listenCallback == null) {
                    return;
                }
                listenCallback._onMemberReportLocationBcst$module_group_sdk_release(bcst);
            }

            @Override // com.carbit.group.core.socket.BroadcastCallback
            public void onMemberSettingChanged(@NotNull MemberSettingChangedBcst bcst) {
                Intrinsics.j(bcst, "bcst");
                ListenCallback listenCallback = this.this$0.mListenCallback;
                if (listenCallback == null) {
                    return;
                }
                listenCallback._onMemberSettingChangedBcst$module_group_sdk_release(bcst);
            }
        };
        this.mNotificationCallback = new NotificationCallback() { // from class: com.carbit.group.core.socket.WebSocket$mNotificationCallback$1
            @Override // com.carbit.group.core.socket.NotificationCallback
            public void onDisconnect(@NotNull DisconnectNtf ntf) {
                Intrinsics.j(ntf, "ntf");
                ListenCallback listenCallback = this.this$0.mListenCallback;
                if (listenCallback == null) {
                    return;
                }
                listenCallback._onDisconnectNtf$module_group_sdk_release(ntf);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callbackError(int code, String message) {
        ResponseCallback<GroupConnectResponse> responseCallback = this.mGroupConnectResponseCallback;
        if (responseCallback != null) {
            Intrinsics.g(responseCallback);
            responseCallback._onFailure$module_group_sdk_release(new ErrorResponse(code, message));
            this.mGroupConnectResponseCallback = null;
        } else {
            ListenCallback listenCallback = this.mListenCallback;
            if (listenCallback == null) {
                return;
            }
            listenCallback._onGroupDisconnect$module_group_sdk_release(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void disconnect(String reason) {
        if (this.socket != null) {
            LogUtil.INSTANCE.d(TAG, "disconnect() socket:" + this.socket + ", reason:" + reason);
            e eVar = this.socket;
            Intrinsics.g(eVar);
            eVar.b();
            e eVar2 = this.socket;
            Intrinsics.g(eVar2);
            eVar2.B();
            this.socket = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized String getConnectAddress(String from) {
        LogUtil.INSTANCE.d(TAG, "getConnectAddress() from:" + from + " wsServers:" + this.wsServers);
        if (this.wsServers.isEmpty()) {
            return null;
        }
        return this.wsServers.removeFirst();
    }

    private final void registerNetworkReceiver() {
        if (this.networkReceiver == null) {
            Application application = this.application;
            if (application == null) {
                Intrinsics.B(MimeTypes.BASE_TYPE_APPLICATION);
                application = null;
            }
            NetworkReceiver networkReceiver = new NetworkReceiver(application, this.networkChangedListener);
            this.networkReceiver = networkReceiver;
            Intrinsics.g(networkReceiver);
            networkReceiver.register();
        }
    }

    private final void unRegisterNetworkReceiver() {
        NetworkReceiver networkReceiver = this.networkReceiver;
        if (networkReceiver != null) {
            Intrinsics.g(networkReceiver);
            networkReceiver.unRegister();
            this.networkReceiver = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wsConnect(String address) {
        disconnect("wsConnect");
        NetworkUtil.Companion companion = NetworkUtil.INSTANCE;
        Application application = this.application;
        NetworkType networkType = null;
        if (application == null) {
            Intrinsics.B(MimeTypes.BASE_TYPE_APPLICATION);
            application = null;
        }
        NetworkType networkType2 = companion.getNetworkType(application);
        this.networkType = networkType2;
        if (networkType2 == null) {
            Intrinsics.B("networkType");
        } else {
            networkType = networkType2;
        }
        if (networkType == NetworkType.NULL) {
            callbackError(-1, "not Available network");
            return;
        }
        if (address == null || address.length() == 0) {
            callbackError(-1, "no Has connect address");
            return;
        }
        registerNetworkReceiver();
        try {
            e eVarA = b.a(companion.appendWebSocketAddress(address), b.a.c().t(4000L).a());
            eVarA.e("connect", this.EVENT_CONNECT);
            eVarA.e("disconnect", this.EVENT_DISCONNECT);
            eVarA.e("connect_error", this.EVENT_CONNECT_ERROR);
            eVarA.y();
            LogUtil.INSTANCE.d(TAG, Intrinsics.s("connect WebSocket address:", address));
            Unit unit = Unit.f48771a;
            this.socket = eVarA;
        } catch (Exception e7) {
            LogUtil.INSTANCE.stack(TAG, e7);
            callbackError(-1, e7.getMessage());
        }
    }

    @NotNull
    public final RespCallback<GroupConnectResponse> getMJoinRespCallback$module_group_sdk_release() {
        return this.mJoinRespCallback;
    }

    public final void getOnlineMembers(long id, @NotNull ResponseCallback<OnlineMembersResponse> callback) throws JSONException {
        Intrinsics.j(callback, "callback");
        if (!isConnected()) {
            callback._onFailure$module_group_sdk_release(new ErrorResponse(-1, "request failure because Socket Disconnect"));
            return;
        }
        RequestFactory requestFactory = this.mRequestFactory;
        RequestFactory requestFactory2 = null;
        if (requestFactory == null) {
            Intrinsics.B("mRequestFactory");
            requestFactory = null;
        }
        requestFactory.setMOnlineMembersCallback(callback);
        RequestFactory requestFactory3 = this.mRequestFactory;
        if (requestFactory3 == null) {
            Intrinsics.B("mRequestFactory");
            requestFactory3 = null;
        }
        requestFactory3.getOnlineMembers().setRoomId(id);
        RequestFactory requestFactory4 = this.mRequestFactory;
        if (requestFactory4 == null) {
            Intrinsics.B("mRequestFactory");
        } else {
            requestFactory2 = requestFactory4;
        }
        requestFactory2.getOnlineMembers().emit(this.socket);
    }

    public final void groupConnect(long roomId, @NotNull WsConnParams wsConnParams, @NotNull ResponseCallback<GroupConnectResponse> callback) {
        Intrinsics.j(wsConnParams, "wsConnParams");
        Intrinsics.j(callback, "callback");
        if (wsConnParams.getToken().length() == 0) {
            callback.onFailure(new ErrorResponse(-1, "token empty"));
            return;
        }
        if (wsConnParams.getWsServers().isEmpty()) {
            callback.onFailure(new ErrorResponse(-1, "not Available socket address"));
            return;
        }
        this.roomId = roomId;
        this.token = wsConnParams.getToken();
        this.wsServers.clear();
        this.wsServers.addAll(wsConnParams.getWsServers());
        this.mGroupConnectResponseCallback = callback;
        wsConnect(getConnectAddress("groupConnect"));
    }

    public final void groupDisconnect() {
        this.roomId = 0L;
        this.wsServers.clear();
        this.token = null;
        this.mGroupConnectResponseCallback = null;
        disconnect("groupDisconnect");
    }

    public final boolean isConnected() {
        e eVar = this.socket;
        if (eVar == null) {
            return false;
        }
        return eVar.z();
    }

    public final void release() {
        unRegisterNetworkReceiver();
        disconnect("release");
        this.mListenCallback = null;
        this.mGroupConnectResponseCallback = null;
    }

    public final void reportLocation(@NotNull Location location, @Nullable ResponseCallback<ReportLocationResponse> callback) throws JSONException {
        Intrinsics.j(location, "location");
        if (!isConnected()) {
            if (callback == null) {
                return;
            }
            callback._onFailure$module_group_sdk_release(new ErrorResponse(-1, "request failure because Socket Disconnect"));
            return;
        }
        RequestFactory requestFactory = this.mRequestFactory;
        RequestFactory requestFactory2 = null;
        if (requestFactory == null) {
            Intrinsics.B("mRequestFactory");
            requestFactory = null;
        }
        requestFactory.setMReportLocationCallback(callback);
        RequestFactory requestFactory3 = this.mRequestFactory;
        if (requestFactory3 == null) {
            Intrinsics.B("mRequestFactory");
            requestFactory3 = null;
        }
        requestFactory3.getReportLocation().setLocation(location);
        RequestFactory requestFactory4 = this.mRequestFactory;
        if (requestFactory4 == null) {
            Intrinsics.B("mRequestFactory");
        } else {
            requestFactory2 = requestFactory4;
        }
        requestFactory2.getReportLocation().emit(this.socket);
    }

    /* JADX INFO: renamed from: roomId, reason: from getter */
    public final long getRoomId() {
        return this.roomId;
    }

    public final void setListenCallback(@Nullable ListenCallback callback) {
        this.mListenCallback = callback;
    }

    public final void setOption(@NotNull GroupOption option) {
        Intrinsics.j(option, "option");
        Application application = option.getApplication();
        this.application = application;
        if (this.mRequestFactory == null) {
            if (application == null) {
                Intrinsics.B(MimeTypes.BASE_TYPE_APPLICATION);
                application = null;
            }
            this.mRequestFactory = new RequestFactory(application, this);
        }
        if (this.mBroadcastFactory == null) {
            this.mBroadcastFactory = new BroadcastFactory(this.mBroadcastCallback);
        }
        if (this.mNotificationFactory == null) {
            this.mNotificationFactory = new NotificationFactory(this.mNotificationCallback);
        }
    }
}
