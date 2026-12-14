package com.carbit.http.data;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001b\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0006B\u0015\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\bHÆ\u0003J!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\bHÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/carbit/http/data/ApiRequest;", ExifInterface.GPS_DIRECTION_TRUE, "", "actionName", "", "data", "(Ljava/lang/String;Ljava/lang/Object;)V", "context", "Lcom/carbit/http/data/Context;", "(Lcom/carbit/http/data/Context;)V", "getContext", "()Lcom/carbit/http/data/Context;", "setContext", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "module_http_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ApiRequest<T> {

    @Nullable
    private Context<T> context;

    public ApiRequest(@Nullable Context<T> context) {
        this.context = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApiRequest copy$default(ApiRequest apiRequest, Context context, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            context = apiRequest.context;
        }
        return apiRequest.copy(context);
    }

    @Nullable
    public final Context<T> component1() {
        return this.context;
    }

    @NotNull
    public final ApiRequest<T> copy(@Nullable Context<T> context) {
        return new ApiRequest<>(context);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ApiRequest) && Intrinsics.e(this.context, ((ApiRequest) other).context);
    }

    @Nullable
    public final Context<T> getContext() {
        return this.context;
    }

    public int hashCode() {
        Context<T> context = this.context;
        if (context == null) {
            return 0;
        }
        return context.hashCode();
    }

    public final void setContext(@Nullable Context<T> context) {
        this.context = context;
    }

    @NotNull
    public String toString() {
        return "ApiRequest(context=" + this.context + ')';
    }

    public ApiRequest(@Nullable String str, @Nullable T t6) {
        this(new Context(str, t6));
    }
}
