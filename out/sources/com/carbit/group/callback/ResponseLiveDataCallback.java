package com.carbit.group.callback;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import com.carbit.group.bean.ErrorResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B%\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u0017\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\rR\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/carbit/group/callback/ResponseLiveDataCallback;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/carbit/group/callback/ResponseCallback;", "okData", "Landroidx/lifecycle/MutableLiveData;", "errorData", "Lcom/carbit/group/bean/ErrorResponse;", "(Landroidx/lifecycle/MutableLiveData;Landroidx/lifecycle/MutableLiveData;)V", "onFailure", "", "error", "onResponse", "response", "(Ljava/lang/Object;)V", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ResponseLiveDataCallback<T> extends ResponseCallback<T> {

    @Nullable
    private final MutableLiveData<ErrorResponse> errorData;

    @NotNull
    private final MutableLiveData<T> okData;

    public ResponseLiveDataCallback(@NotNull MutableLiveData<T> okData, @Nullable MutableLiveData<ErrorResponse> mutableLiveData) {
        Intrinsics.j(okData, "okData");
        this.okData = okData;
        this.errorData = mutableLiveData;
    }

    @Override // com.carbit.group.callback.ResponseCallback
    public void onFailure(@NotNull ErrorResponse error) {
        Intrinsics.j(error, "error");
        MutableLiveData<ErrorResponse> mutableLiveData = this.errorData;
        if (mutableLiveData == null) {
            return;
        }
        mutableLiveData.postValue(error);
    }

    @Override // com.carbit.group.callback.ResponseCallback
    public void onResponse(@Nullable T response) {
        this.okData.postValue(response);
    }

    public /* synthetic */ ResponseLiveDataCallback(MutableLiveData mutableLiveData, MutableLiveData mutableLiveData2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(mutableLiveData, (i7 & 2) != 0 ? null : mutableLiveData2);
    }
}
