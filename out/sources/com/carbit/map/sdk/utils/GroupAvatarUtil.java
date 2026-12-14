package com.carbit.map.sdk.utils;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.l;
import kotlinx.coroutines.s1;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/carbit/map/sdk/utils/GroupAvatarUtil;", "", "()V", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupAvatarUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Executor executor;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J2\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u00060\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/carbit/map/sdk/utils/GroupAvatarUtil$Companion;", "", "()V", "executor", "Ljava/util/concurrent/Executor;", "getBitmap", "", "context", "Landroid/content/Context;", HttpConstants.AVATAR, "", "callback", "Lkotlin/Function2;", "Landroid/graphics/Bitmap;", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: getBitmap$lambda-0, reason: not valid java name */
        public static final void m1756getBitmap$lambda0(Context context, String avatar, Function2 callback) {
            Intrinsics.j(context, "$context");
            Intrinsics.j(avatar, "$avatar");
            Intrinsics.j(callback, "$callback");
            long jCurrentTimeMillis = System.currentTimeMillis();
            Bitmap bitmap = (Bitmap) Glide.with(context).asBitmap().circleCrop().diskCacheStrategy(DiskCacheStrategy.ALL).load(avatar).submit().get();
            L.d("GroupAvatarUtil", "getBitmap() url:" + avatar + ", size:" + bitmap.getByteCount() + ", width:" + bitmap.getWidth() + ", height:" + bitmap.getHeight() + ", cost：" + (System.currentTimeMillis() - jCurrentTimeMillis));
            l.d(s1.f53158b, d1.c(), null, new GroupAvatarUtil$Companion$getBitmap$1$1(callback, avatar, bitmap, null), 2, null);
        }

        public final void getBitmap(@NotNull final Context context, @NotNull final String avatar, @NotNull final Function2<? super String, ? super Bitmap, Unit> callback) {
            Intrinsics.j(context, "context");
            Intrinsics.j(avatar, "avatar");
            Intrinsics.j(callback, "callback");
            GroupAvatarUtil.executor.execute(new Runnable() { // from class: com.carbit.map.sdk.utils.c
                @Override // java.lang.Runnable
                public final void run() {
                    GroupAvatarUtil.Companion.m1756getBitmap$lambda0(context, avatar, callback);
                }
            });
        }

        private Companion() {
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(5);
        Intrinsics.i(scheduledExecutorServiceNewScheduledThreadPool, "newScheduledThreadPool(5)");
        executor = scheduledExecutorServiceNewScheduledThreadPool;
    }
}
