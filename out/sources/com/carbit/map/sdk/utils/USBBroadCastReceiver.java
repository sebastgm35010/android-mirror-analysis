package com.carbit.map.sdk.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B=\u00126\u0010\u0002\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\u0002\u0010\u000bJ\u001c\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016R>\u0010\u0002\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/carbit/map/sdk/utils/USBBroadCastReceiver;", "Landroid/content/BroadcastReceiver;", "onUsbStateChangedListener", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "mounted", "", FileDownloadModel.PATH, "", "(Lkotlin/jvm/functions/Function2;)V", "onReceive", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class USBBroadCastReceiver extends BroadcastReceiver {

    @NotNull
    public static final String TAG = "USBBroadCastReceiver";

    @NotNull
    private final Function2<Boolean, String, Unit> onUsbStateChangedListener;

    /* JADX WARN: Multi-variable type inference failed */
    public USBBroadCastReceiver(@NotNull Function2<? super Boolean, ? super String, Unit> onUsbStateChangedListener) {
        Intrinsics.j(onUsbStateChangedListener, "onUsbStateChangedListener");
        this.onUsbStateChangedListener = onUsbStateChangedListener;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@Nullable Context context, @Nullable Intent intent) {
        Uri data;
        String path = (intent == null || (data = intent.getData()) == null) ? null : data.getPath();
        StringBuilder sb = new StringBuilder();
        sb.append((Object) (intent == null ? null : intent.getAction()));
        sb.append(':');
        sb.append((Object) path);
        L.d(TAG, sb.toString());
        String action = intent != null ? intent.getAction() : null;
        if (action != null && action.hashCode() == -1514214344 && action.equals("android.intent.action.MEDIA_MOUNTED")) {
            if (path == null) {
                return;
            }
            this.onUsbStateChangedListener.invoke(Boolean.TRUE, path);
        } else {
            if (path == null) {
                return;
            }
            this.onUsbStateChangedListener.invoke(Boolean.FALSE, path);
        }
    }
}
