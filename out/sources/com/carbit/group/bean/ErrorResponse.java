package com.carbit.group.bean;

import com.carbit.group.callback.Error;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B\u000f\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0011\u001a\u00020\u0005H\u0016R\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/carbit/group/bean/ErrorResponse;", "", "code", "", CrashHianalyticsData.MESSAGE, "", "(ILjava/lang/String;)V", "throwable", "", "(Ljava/lang/Throwable;)V", "<set-?>", "getCode", "()I", "getMessage", "()Ljava/lang/String;", "getThrowable", "()Ljava/lang/Throwable;", "toString", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ErrorResponse {
    private int code;

    @Nullable
    private String message;

    @Nullable
    private Throwable throwable;

    public ErrorResponse(int i7, @Nullable String str) {
        this.code = i7;
        this.message = str;
    }

    public final int getCode() {
        return this.code;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final Throwable getThrowable() {
        return this.throwable;
    }

    @NotNull
    public String toString() {
        return "ErrorResponse(code=" + this.code + ", message='" + ((Object) this.message) + "', throwable=" + this.throwable + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ErrorResponse(@NotNull Throwable throwable) {
        Intrinsics.j(throwable, "throwable");
        String message = throwable.getMessage();
        this(Error.Code.ERROR_EXCEPTION, message == null ? "" : message);
        this.throwable = throwable;
    }
}
