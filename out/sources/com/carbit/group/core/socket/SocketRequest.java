package com.carbit.group.core.socket;

import android.app.Application;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.carbit.group.bean.ErrorResponse;
import com.carbit.group.callback.Error;
import com.carbit.group.core.LogUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m0.e;
import n0.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a¢\u0006\u0004\b \u0010!J\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0015\u001a\u00020\u000b2\u0016\u0010\u0014\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00130\u0012\"\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001f¨\u0006\""}, d2 = {"Lcom/carbit/group/core/socket/SocketRequest;", ExifInterface.GPS_DIRECTION_TRUE, "Ln0/a$a;", "", "requestEvent", "()Ljava/lang/String;", "responseEvent", "Lorg/json/JSONObject;", "getRequestJson", "()Lorg/json/JSONObject;", "json", "", "onResponse", "(Lorg/json/JSONObject;)V", "Lm0/e;", "socket", "emit", "(Lm0/e;)V", "", "", "args", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)V", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "Lcom/carbit/group/core/socket/RespCallback;", "callback", "Lcom/carbit/group/core/socket/RespCallback;", "getCallback", "()Lcom/carbit/group/core/socket/RespCallback;", "Lm0/e;", "<init>", "(Landroid/app/Application;Lcom/carbit/group/core/socket/RespCallback;)V", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1})
public abstract class SocketRequest<T> implements a.InterfaceC0268a {

    @NotNull
    private final Application application;

    @NotNull
    private final RespCallback<T> callback;

    @Nullable
    private e socket;

    public SocketRequest(@NotNull Application application, @NotNull RespCallback<T> callback) {
        Intrinsics.j(application, "application");
        Intrinsics.j(callback, "callback");
        this.application = application;
        this.callback = callback;
    }

    @Override // n0.a.InterfaceC0268a
    public void call(@NotNull Object... args) throws JSONException {
        Intrinsics.j(args, "args");
        e eVar = this.socket;
        if (eVar != null) {
            Intrinsics.g(eVar);
            eVar.d(responseEvent(), this);
            this.socket = null;
        }
        if (!(args.length == 0)) {
            Object obj = args[0];
            if (obj instanceof JSONObject) {
                LogUtil.Companion companion = LogUtil.INSTANCE;
                String strResponseEvent = responseEvent();
                JSONObject jSONObject = (JSONObject) obj;
                String string = jSONObject.toString(2);
                Intrinsics.i(string, "obj.toString(2)");
                companion.d(strResponseEvent, string);
                int iOptInt = jSONObject.optInt("code", -1);
                String message = Error.getMessage(this.application, iOptInt);
                if (message == null) {
                    message = jSONObject.optString(CrashHianalyticsData.MESSAGE);
                }
                if (iOptInt != 0) {
                    this.callback.onFailure(new ErrorResponse(iOptInt, message));
                } else {
                    onResponse(jSONObject);
                }
            }
        }
    }

    public final void emit(@Nullable e socket) throws JSONException {
        if (socket != null && socket.z()) {
            this.socket = socket;
            if (responseEvent().length() > 0) {
                socket.d(responseEvent(), this);
                socket.e(responseEvent(), this);
            }
            JSONObject requestJson = getRequestJson();
            LogUtil.Companion companion = LogUtil.INSTANCE;
            String strRequestEvent = requestEvent();
            String string = requestJson.toString(2);
            Intrinsics.i(string, "requestJson.toString(2)");
            companion.d(strRequestEvent, string);
            socket.a(requestEvent(), requestJson);
        }
    }

    @NotNull
    protected final RespCallback<T> getCallback() {
        return this.callback;
    }

    @NotNull
    public JSONObject getRequestJson() {
        return new JSONObject();
    }

    public abstract void onResponse(@NotNull JSONObject json);

    @NotNull
    public abstract String requestEvent();

    @NotNull
    public abstract String responseEvent();
}
