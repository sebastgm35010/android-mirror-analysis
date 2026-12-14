package com.carbit.group.core.socket;

import androidx.exifinterface.media.ExifInterface;
import com.carbit.group.bean.ErrorResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0015\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00028\u0000H&¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/carbit/group/core/socket/RespCallback;", ExifInterface.GPS_DIRECTION_TRUE, "", "onFailure", "", "error", "Lcom/carbit/group/bean/ErrorResponse;", "onResponse", "response", "(Ljava/lang/Object;)V", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface RespCallback<T> {
    void onFailure(@NotNull ErrorResponse error);

    void onResponse(T response);
}
