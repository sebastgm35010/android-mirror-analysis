package com.huawei.agconnect.core.service.auth;

import com.huawei.hmf.tasks.Task;

/* JADX INFO: loaded from: classes5.dex */
public interface CredentialsProvider {
    Task<Token> getTokens();
}
