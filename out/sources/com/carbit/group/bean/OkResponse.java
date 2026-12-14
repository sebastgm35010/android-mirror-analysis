package com.carbit.group.bean;

import androidx.exifinterface.media.ExifInterface;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u001f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0002\u0010\tJ\u0006\u0010\u0012\u001a\u00020\u0013R\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR$\u0010\b\u001a\u0004\u0018\u00018\u00002\b\u0010\n\u001a\u0004\u0018\u00018\u0000@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/carbit/group/bean/OkResponse;", ExifInterface.GPS_DIRECTION_TRUE, "", "code", "", CrashHianalyticsData.MESSAGE, "", "(ILjava/lang/String;)V", "context", "(ILjava/lang/String;Ljava/lang/Object;)V", "<set-?>", "getCode", "()I", "getContext", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getMessage", "()Ljava/lang/String;", "success", "", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OkResponse<T> {
    private int code;

    @Nullable
    private T context;

    @Nullable
    private String message;

    public OkResponse(int i7, @NotNull String message) {
        Intrinsics.j(message, "message");
        this.code = i7;
        this.message = message;
    }

    public final int getCode() {
        return this.code;
    }

    @Nullable
    public final T getContext() {
        return this.context;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    public final boolean success() {
        return this.code == 0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OkResponse(int i7, @NotNull String message, T t6) {
        this(i7, message);
        Intrinsics.j(message, "message");
        this.context = t6;
    }
}
