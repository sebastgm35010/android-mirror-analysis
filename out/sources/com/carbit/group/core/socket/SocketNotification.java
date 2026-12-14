package com.carbit.group.core.socket;

import androidx.core.app.NotificationCompat;
import com.carbit.group.core.LogUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n0.a;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b \u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ'\u0010\r\u001a\u00020\u00072\u0016\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000b0\n\"\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/carbit/group/core/socket/SocketNotification;", "Ln0/a$a;", "", NotificationCompat.CATEGORY_EVENT, "()Ljava/lang/String;", "Lorg/json/JSONObject;", "json", "", "onNotify", "(Lorg/json/JSONObject;)V", "", "", "args", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)V", "Lcom/carbit/group/core/socket/NotificationCallback;", "callback", "Lcom/carbit/group/core/socket/NotificationCallback;", "getCallback", "()Lcom/carbit/group/core/socket/NotificationCallback;", "<init>", "(Lcom/carbit/group/core/socket/NotificationCallback;)V", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1})
public abstract class SocketNotification implements a.InterfaceC0268a {

    @NotNull
    private final NotificationCallback callback;

    public SocketNotification(@NotNull NotificationCallback callback) {
        Intrinsics.j(callback, "callback");
        this.callback = callback;
    }

    @Override // n0.a.InterfaceC0268a
    public void call(@NotNull Object... args) throws JSONException {
        Intrinsics.j(args, "args");
        if (!(args.length == 0)) {
            Object obj = args[0];
            if (obj instanceof JSONObject) {
                LogUtil.Companion companion = LogUtil.INSTANCE;
                String strEvent = event();
                JSONObject jSONObject = (JSONObject) obj;
                String string = jSONObject.toString(2);
                Intrinsics.i(string, "obj.toString(2)");
                companion.d(strEvent, string);
                onNotify(jSONObject);
            }
        }
    }

    @NotNull
    public abstract String event();

    @NotNull
    protected final NotificationCallback getCallback() {
        return this.callback;
    }

    public abstract void onNotify(@NotNull JSONObject json);
}
