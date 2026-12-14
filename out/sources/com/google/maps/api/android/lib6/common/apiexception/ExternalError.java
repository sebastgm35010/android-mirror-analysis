package com.google.maps.api.android.lib6.common.apiexception;

/* JADX INFO: loaded from: classes5.dex */
public class ExternalError extends Error implements ApiExpectedException {
    public ExternalError(Error error) {
        super(error);
    }
}
