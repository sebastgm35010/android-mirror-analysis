package com.carbit.base.ui.page;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.carbit.http.data.ApiResponse;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseViewModel extends ViewModel {
    public MutableLiveData<ApiResponse> errorLiveData = new MutableLiveData<>();
    public MutableLiveData<Boolean> showLoading = new MutableLiveData<>();

    public abstract void parseArgs(@Nullable Bundle bundle);
}
