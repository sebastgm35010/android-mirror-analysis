package com.carbit.map.sdk.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.entity.LoginUserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\n"}, d2 = {"Lcom/carbit/map/sdk/broadcast/LoginBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LoginBroadcastReceiver extends BroadcastReceiver {

    @NotNull
    public static final String BROADCAST_ACTION = "com.carbit.map.login";

    @NotNull
    public static final String MAP_LOGIN_AVATAR = "MAP_LOGIN_AVATAR";

    @NotNull
    public static final String MAP_LOGIN_ID = "MAP_LOGIN_ID";

    @NotNull
    public static final String MAP_LOGIN_NAME = "MAP_LOGIN_NAME";

    @Override // android.content.BroadcastReceiver
    public void onReceive(@Nullable Context context, @Nullable Intent intent) {
        String stringExtra;
        String stringExtra2;
        if (intent == null || !Intrinsics.e(intent.getAction(), BROADCAST_ACTION) || (stringExtra = intent.getStringExtra(MAP_LOGIN_ID)) == null || stringExtra.length() == 0 || (stringExtra2 = intent.getStringExtra(MAP_LOGIN_NAME)) == null || stringExtra2.length() == 0) {
            return;
        }
        CarbitMapSDK.INSTANCE.setLoginUserInfo(new LoginUserInfo(stringExtra, stringExtra2, intent.getStringExtra(MAP_LOGIN_AVATAR)));
    }
}
