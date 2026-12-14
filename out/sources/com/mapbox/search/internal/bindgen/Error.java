package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class Error {
    private Type type;
    private Object value;

    public enum Type {
        CONNECTION_ERROR,
        HTTP_ERROR,
        INTERNAL_ERROR,
        REQUEST_CANCELLED
    }

    public Error(@NonNull ConnectionError connectionError) {
        this.type = Type.CONNECTION_ERROR;
        this.value = connectionError;
    }

    public static Error valueOf(@NonNull ConnectionError connectionError) {
        return new Error(connectionError);
    }

    @NonNull
    public ConnectionError getConnectionError() {
        if (isConnectionError()) {
            return (ConnectionError) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (ConnectionError)");
    }

    @NonNull
    public HttpError getHttpError() {
        if (isHttpError()) {
            return (HttpError) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (HttpError)");
    }

    @NonNull
    public InternalError getInternalError() {
        if (isInternalError()) {
            return (InternalError) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (InternalError)");
    }

    @NonNull
    public RequestCancelled getRequestCancelled() {
        if (isRequestCancelled()) {
            return (RequestCancelled) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (RequestCancelled)");
    }

    public Type getTypeInfo() {
        return this.type;
    }

    public boolean isConnectionError() {
        return this.type == Type.CONNECTION_ERROR;
    }

    public boolean isHttpError() {
        return this.type == Type.HTTP_ERROR;
    }

    public boolean isInternalError() {
        return this.type == Type.INTERNAL_ERROR;
    }

    public boolean isRequestCancelled() {
        return this.type == Type.REQUEST_CANCELLED;
    }

    public static Error valueOf(@NonNull HttpError httpError) {
        return new Error(httpError);
    }

    public static Error valueOf(@NonNull InternalError internalError) {
        return new Error(internalError);
    }

    public Error(@NonNull HttpError httpError) {
        this.type = Type.HTTP_ERROR;
        this.value = httpError;
    }

    public static Error valueOf(@NonNull RequestCancelled requestCancelled) {
        return new Error(requestCancelled);
    }

    public Error(@NonNull InternalError internalError) {
        this.type = Type.INTERNAL_ERROR;
        this.value = internalError;
    }

    public Error(@NonNull RequestCancelled requestCancelled) {
        this.type = Type.REQUEST_CANCELLED;
        this.value = requestCancelled;
    }
}
