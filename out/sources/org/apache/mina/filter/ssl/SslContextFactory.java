package org.apache.mina.filter.ssl;

import java.security.KeyStore;
import java.security.SecureRandom;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.ManagerFactoryParameters;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;

/* JADX INFO: loaded from: classes8.dex */
public class SslContextFactory {
    private String provider = null;
    private String protocol = "TLS";
    private SecureRandom secureRandom = null;
    private KeyStore keyManagerFactoryKeyStore = null;
    private char[] keyManagerFactoryKeyStorePassword = null;
    private KeyManagerFactory keyManagerFactory = null;
    private String keyManagerFactoryAlgorithm = null;
    private String keyManagerFactoryProvider = null;
    private boolean keyManagerFactoryAlgorithmUseDefault = true;
    private KeyStore trustManagerFactoryKeyStore = null;
    private TrustManagerFactory trustManagerFactory = null;
    private String trustManagerFactoryAlgorithm = null;
    private String trustManagerFactoryProvider = null;
    private boolean trustManagerFactoryAlgorithmUseDefault = true;
    private ManagerFactoryParameters trustManagerFactoryParameters = null;
    private int clientSessionCacheSize = -1;
    private int clientSessionTimeout = -1;
    private int serverSessionCacheSize = -1;
    private int serverSessionTimeout = -1;

    public SSLContext newInstance() throws Exception {
        KeyManager[] keyManagers;
        KeyManagerFactory keyManagerFactory = this.keyManagerFactory;
        TrustManagerFactory trustManagerFactory = this.trustManagerFactory;
        if (keyManagerFactory == null) {
            String defaultAlgorithm = this.keyManagerFactoryAlgorithm;
            if (defaultAlgorithm == null && this.keyManagerFactoryAlgorithmUseDefault) {
                defaultAlgorithm = KeyManagerFactory.getDefaultAlgorithm();
            }
            if (defaultAlgorithm != null) {
                String str = this.keyManagerFactoryProvider;
                keyManagerFactory = str == null ? KeyManagerFactory.getInstance(defaultAlgorithm) : KeyManagerFactory.getInstance(defaultAlgorithm, str);
            }
        }
        if (trustManagerFactory == null) {
            String defaultAlgorithm2 = this.trustManagerFactoryAlgorithm;
            if (defaultAlgorithm2 == null && this.trustManagerFactoryAlgorithmUseDefault) {
                defaultAlgorithm2 = TrustManagerFactory.getDefaultAlgorithm();
            }
            if (defaultAlgorithm2 != null) {
                String str2 = this.trustManagerFactoryProvider;
                trustManagerFactory = str2 == null ? TrustManagerFactory.getInstance(defaultAlgorithm2) : TrustManagerFactory.getInstance(defaultAlgorithm2, str2);
            }
        }
        TrustManager[] trustManagers = null;
        if (keyManagerFactory != null) {
            keyManagerFactory.init(this.keyManagerFactoryKeyStore, this.keyManagerFactoryKeyStorePassword);
            keyManagers = keyManagerFactory.getKeyManagers();
        } else {
            keyManagers = null;
        }
        if (trustManagerFactory != null) {
            ManagerFactoryParameters managerFactoryParameters = this.trustManagerFactoryParameters;
            if (managerFactoryParameters != null) {
                trustManagerFactory.init(managerFactoryParameters);
            } else {
                trustManagerFactory.init(this.trustManagerFactoryKeyStore);
            }
            trustManagers = trustManagerFactory.getTrustManagers();
        }
        String str3 = this.provider;
        SSLContext sSLContext = str3 == null ? SSLContext.getInstance(this.protocol) : SSLContext.getInstance(this.protocol, str3);
        sSLContext.init(keyManagers, trustManagers, this.secureRandom);
        if (this.clientSessionCacheSize >= 0) {
            sSLContext.getClientSessionContext().setSessionCacheSize(this.clientSessionCacheSize);
        }
        if (this.clientSessionTimeout >= 0) {
            sSLContext.getClientSessionContext().setSessionTimeout(this.clientSessionTimeout);
        }
        if (this.serverSessionCacheSize >= 0) {
            sSLContext.getServerSessionContext().setSessionCacheSize(this.serverSessionCacheSize);
        }
        if (this.serverSessionTimeout >= 0) {
            sSLContext.getServerSessionContext().setSessionTimeout(this.serverSessionTimeout);
        }
        return sSLContext;
    }

    public void setClientSessionCacheSize(int i7) {
        this.clientSessionCacheSize = i7;
    }

    public void setClientSessionTimeout(int i7) {
        this.clientSessionTimeout = i7;
    }

    public void setKeyManagerFactory(KeyManagerFactory keyManagerFactory) {
        this.keyManagerFactory = keyManagerFactory;
    }

    public void setKeyManagerFactoryAlgorithm(String str) {
        this.keyManagerFactoryAlgorithm = str;
    }

    public void setKeyManagerFactoryAlgorithmUseDefault(boolean z6) {
        this.keyManagerFactoryAlgorithmUseDefault = z6;
    }

    public void setKeyManagerFactoryKeyStore(KeyStore keyStore) {
        this.keyManagerFactoryKeyStore = keyStore;
    }

    public void setKeyManagerFactoryKeyStorePassword(String str) {
        if (str != null) {
            this.keyManagerFactoryKeyStorePassword = str.toCharArray();
        } else {
            this.keyManagerFactoryKeyStorePassword = null;
        }
    }

    public void setKeyManagerFactoryProvider(String str) {
        this.keyManagerFactoryProvider = str;
    }

    public void setProtocol(String str) {
        if (str == null) {
            throw new IllegalArgumentException("protocol");
        }
        this.protocol = str;
    }

    public void setProvider(String str) {
        this.provider = str;
    }

    public void setSecureRandom(SecureRandom secureRandom) {
        this.secureRandom = secureRandom;
    }

    public void setServerSessionCacheSize(int i7) {
        this.serverSessionCacheSize = i7;
    }

    public void setServerSessionTimeout(int i7) {
        this.serverSessionTimeout = i7;
    }

    public void setTrustManagerFactory(TrustManagerFactory trustManagerFactory) {
        this.trustManagerFactory = trustManagerFactory;
    }

    public void setTrustManagerFactoryAlgorithm(String str) {
        this.trustManagerFactoryAlgorithm = str;
    }

    public void setTrustManagerFactoryAlgorithmUseDefault(boolean z6) {
        this.trustManagerFactoryAlgorithmUseDefault = z6;
    }

    public void setTrustManagerFactoryKeyStore(KeyStore keyStore) {
        this.trustManagerFactoryKeyStore = keyStore;
    }

    public void setTrustManagerFactoryParameters(ManagerFactoryParameters managerFactoryParameters) {
        this.trustManagerFactoryParameters = managerFactoryParameters;
    }

    public void setTrustManagerFactoryProvider(String str) {
        this.trustManagerFactoryProvider = str;
    }
}
