package com.google.auth.oauth2;

import com.google.api.client.util.Clock;
import com.google.auth.Credentials;
import com.google.auth.RequestMetadataCallback;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Iterables;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.ServiceLoader;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public class OAuth2Credentials extends Credentials {
    private static final long MINIMUM_TOKEN_MILLISECONDS = 300000;
    private static final long serialVersionUID = 4556936364828217687L;
    private transient List<CredentialsChangedListener> changeListeners;

    @VisibleForTesting
    transient Clock clock;
    private final Object lock;
    private Map<String, List<String>> requestMetadata;
    private AccessToken temporaryAccess;

    public interface CredentialsChangedListener {
        void onChanged(OAuth2Credentials oAuth2Credentials) throws IOException;
    }

    protected OAuth2Credentials() {
        this(null);
    }

    private Long getExpiresInMilliseconds() {
        Date expirationTime;
        AccessToken accessToken = this.temporaryAccess;
        if (accessToken == null || (expirationTime = accessToken.getExpirationTime()) == null) {
            return null;
        }
        return Long.valueOf(expirationTime.getTime() - this.clock.currentTimeMillis());
    }

    protected static <T> T getFromServiceLoader(Class<? extends T> cls, T t6) {
        return (T) Iterables.getFirst(ServiceLoader.load(cls), t6);
    }

    protected static <T> T newInstance(String str) throws IOException, ClassNotFoundException {
        try {
            return (T) Class.forName(str).newInstance();
        } catch (IllegalAccessException | InstantiationException e7) {
            throw new IOException(e7);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.clock = Clock.SYSTEM;
    }

    private boolean shouldRefresh() {
        Long expiresInMilliseconds = getExpiresInMilliseconds();
        return this.requestMetadata == null || (expiresInMilliseconds != null && expiresInMilliseconds.longValue() <= 300000);
    }

    private void useAccessToken(AccessToken accessToken) {
        this.temporaryAccess = accessToken;
        this.requestMetadata = Collections.singletonMap("Authorization", Collections.singletonList("Bearer " + accessToken.getTokenValue()));
    }

    public final void addChangeListener(CredentialsChangedListener credentialsChangedListener) {
        synchronized (this.lock) {
            try {
                if (this.changeListeners == null) {
                    this.changeListeners = new ArrayList();
                }
                this.changeListeners.add(credentialsChangedListener);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof OAuth2Credentials)) {
            return false;
        }
        OAuth2Credentials oAuth2Credentials = (OAuth2Credentials) obj;
        return Objects.equals(this.requestMetadata, oAuth2Credentials.requestMetadata) && Objects.equals(this.temporaryAccess, oAuth2Credentials.temporaryAccess);
    }

    public final AccessToken getAccessToken() {
        return this.temporaryAccess;
    }

    @Override // com.google.auth.Credentials
    public String getAuthenticationType() {
        return "OAuth2";
    }

    @Override // com.google.auth.Credentials
    public void getRequestMetadata(URI uri, Executor executor, RequestMetadataCallback requestMetadataCallback) {
        synchronized (this.lock) {
            try {
                if (shouldRefresh()) {
                    super.getRequestMetadata(uri, executor, requestMetadataCallback);
                } else {
                    requestMetadataCallback.onSuccess((Map) Preconditions.checkNotNull(this.requestMetadata, "cached requestMetadata"));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.auth.Credentials
    public boolean hasRequestMetadata() {
        return true;
    }

    @Override // com.google.auth.Credentials
    public boolean hasRequestMetadataOnly() {
        return true;
    }

    public int hashCode() {
        return Objects.hash(this.requestMetadata, this.temporaryAccess);
    }

    @Override // com.google.auth.Credentials
    public void refresh() throws IOException {
        synchronized (this.lock) {
            try {
                this.requestMetadata = null;
                this.temporaryAccess = null;
                useAccessToken((AccessToken) Preconditions.checkNotNull(refreshAccessToken(), "new access token"));
                List<CredentialsChangedListener> list = this.changeListeners;
                if (list != null) {
                    Iterator<CredentialsChangedListener> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().onChanged(this);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public AccessToken refreshAccessToken() throws IOException {
        throw new IllegalStateException("OAuth2Credentials instance does not support refreshing the access token. An instance with a new access token should be used, or a derived type that supports refreshing.");
    }

    public String toString() {
        return toStringHelper().toString();
    }

    protected MoreObjects.ToStringHelper toStringHelper() {
        return MoreObjects.toStringHelper(this).add("requestMetadata", this.requestMetadata).add("temporaryAccess", this.temporaryAccess);
    }

    public OAuth2Credentials(AccessToken accessToken) {
        this.lock = new byte[0];
        this.clock = Clock.SYSTEM;
        if (accessToken != null) {
            useAccessToken(accessToken);
        }
    }

    @Override // com.google.auth.Credentials
    public Map<String, List<String>> getRequestMetadata(URI uri) throws IOException {
        Map<String, List<String>> map;
        synchronized (this.lock) {
            try {
                if (shouldRefresh()) {
                    refresh();
                }
                map = (Map) Preconditions.checkNotNull(this.requestMetadata, "requestMetadata");
            } catch (Throwable th) {
                throw th;
            }
        }
        return map;
    }
}
