package com.google.auth.oauth2;

import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.json.JsonObjectParser;
import com.google.api.client.util.GenericData;
import com.google.auth.http.HttpTransportFactory;
import com.google.common.base.MoreObjects;
import com.mapbox.navigation.route.internal.util.HttpUrlExKt;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.UnknownHostException;
import java.util.Date;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class ComputeEngineCredentials extends GoogleCredentials {
    static final String METADATA_SERVER_URL = "http://metadata.google.internal";
    private static final String PARSE_ERROR_PREFIX = "Error parsing token refresh response. ";
    static final String TOKEN_SERVER_ENCODED_URL = "http://metadata/computeMetadata/v1/instance/service-accounts/default/token";
    private static final long serialVersionUID = -4113476462526554235L;
    private transient HttpTransportFactory transportFactory;
    private final String transportFactoryClassName;

    public ComputeEngineCredentials() {
        this(null);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.transportFactory = (HttpTransportFactory) OAuth2Credentials.newInstance(this.transportFactoryClassName);
    }

    static boolean runningOnComputeEngine(HttpTransportFactory httpTransportFactory) {
        try {
            return OAuth2Utils.headersContainValue(httpTransportFactory.create().createRequestFactory().buildGetRequest(new GenericUrl(METADATA_SERVER_URL)).execute().getHeaders(), "Metadata-Flavor", "Google");
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // com.google.auth.oauth2.OAuth2Credentials
    public boolean equals(Object obj) {
        if (obj instanceof ComputeEngineCredentials) {
            return Objects.equals(this.transportFactoryClassName, ((ComputeEngineCredentials) obj).transportFactoryClassName);
        }
        return false;
    }

    @Override // com.google.auth.oauth2.OAuth2Credentials
    public int hashCode() {
        return Objects.hash(this.transportFactoryClassName);
    }

    @Override // com.google.auth.oauth2.OAuth2Credentials
    public AccessToken refreshAccessToken() throws IOException {
        HttpRequest httpRequestBuildGetRequest = this.transportFactory.create().createRequestFactory().buildGetRequest(new GenericUrl(TOKEN_SERVER_ENCODED_URL));
        httpRequestBuildGetRequest.setParser(new JsonObjectParser(OAuth2Utils.JSON_FACTORY));
        httpRequestBuildGetRequest.getHeaders().set("Metadata-Flavor", (Object) "Google");
        httpRequestBuildGetRequest.setThrowExceptionOnExecuteError(false);
        try {
            HttpResponse httpResponseExecute = httpRequestBuildGetRequest.execute();
            int statusCode = httpResponseExecute.getStatusCode();
            if (statusCode == 404) {
                throw new IOException(String.format("Error code %s trying to get security access token from Compute Engine metadata for the default service account. This may be because the virtual machine instance does not have permission scopes specified.", Integer.valueOf(statusCode)));
            }
            if (statusCode != 200) {
                throw new IOException(String.format("Unexpected Error code %s trying to get security access token from Compute Engine metadata for the default service account: %s", Integer.valueOf(statusCode), httpResponseExecute.parseAsString()));
            }
            if (httpResponseExecute.getContent() == null) {
                throw new IOException("Empty content from metadata token server request.");
            }
            GenericData genericData = (GenericData) httpResponseExecute.parseAs(GenericData.class);
            return new AccessToken(OAuth2Utils.validateString(genericData, HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM, PARSE_ERROR_PREFIX), new Date(this.clock.currentTimeMillis() + ((long) (OAuth2Utils.validateInt32(genericData, "expires_in", PARSE_ERROR_PREFIX) * 1000))));
        } catch (UnknownHostException e7) {
            throw new IOException("ComputeEngineCredentials cannot find the metadata server. This is likely because code is not running on Google Compute Engine.", e7);
        }
    }

    @Override // com.google.auth.oauth2.OAuth2Credentials
    public String toString() {
        return MoreObjects.toStringHelper(this).add("transportFactoryClassName", this.transportFactoryClassName).toString();
    }

    public ComputeEngineCredentials(HttpTransportFactory httpTransportFactory) {
        HttpTransportFactory httpTransportFactory2 = (HttpTransportFactory) MoreObjects.firstNonNull(httpTransportFactory, OAuth2Credentials.getFromServiceLoader(HttpTransportFactory.class, OAuth2Utils.HTTP_TRANSPORT_FACTORY));
        this.transportFactory = httpTransportFactory2;
        this.transportFactoryClassName = httpTransportFactory2.getClass().getName();
    }
}
