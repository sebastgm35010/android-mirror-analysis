package com.carbit.http.data;

import androidx.exifinterface.media.ExifInterface;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0006J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\fJ,\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0005\u001a\u0004\u0018\u00018\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/carbit/http/data/Context;", ExifInterface.GPS_DIRECTION_TRUE, "", "actionName", "", "data", "(Ljava/lang/String;Ljava/lang/Object;)V", "getActionName", "()Ljava/lang/String;", "setActionName", "(Ljava/lang/String;)V", "getData", "()Ljava/lang/Object;", "setData", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/carbit/http/data/Context;", "equals", "", "other", "hashCode", "", "toString", "module_http_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class Context<T> {

    @SerializedName("action_name")
    @Nullable
    private String actionName;

    @Nullable
    private T data;

    public Context(@Nullable String str, @Nullable T t6) {
        this.actionName = str;
        this.data = t6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Context copy$default(Context context, String str, Object obj, int i7, Object obj2) {
        if ((i7 & 1) != 0) {
            str = context.actionName;
        }
        if ((i7 & 2) != 0) {
            obj = context.data;
        }
        return context.copy(str, obj);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActionName() {
        return this.actionName;
    }

    @Nullable
    public final T component2() {
        return this.data;
    }

    @NotNull
    public final Context<T> copy(@Nullable String actionName, @Nullable T data) {
        return new Context<>(actionName, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Context)) {
            return false;
        }
        Context context = (Context) other;
        return Intrinsics.e(this.actionName, context.actionName) && Intrinsics.e(this.data, context.data);
    }

    @Nullable
    public final String getActionName() {
        return this.actionName;
    }

    @Nullable
    public final T getData() {
        return this.data;
    }

    public int hashCode() {
        String str = this.actionName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        T t6 = this.data;
        return iHashCode + (t6 != null ? t6.hashCode() : 0);
    }

    public final void setActionName(@Nullable String str) {
        this.actionName = str;
    }

    public final void setData(@Nullable T t6) {
        this.data = t6;
    }

    @NotNull
    public String toString() {
        return "Context(actionName=" + ((Object) this.actionName) + ", data=" + this.data + ')';
    }
}
