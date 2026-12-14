package com.google.auth.oauth2;

import com.google.auth.http.HttpTransportFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.security.AccessControlException;
import java.util.Collections;
import java.util.Locale;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes5.dex */
class DefaultCredentialsProvider {
    static final String APP_ENGINE_SIGNAL_CLASS = "com.google.appengine.api.utils.SystemProperty";
    static final String CLOUDSDK_CONFIG_DIRECTORY = "gcloud";
    static final String CLOUD_SHELL_ENV_VAR = "DEVSHELL_CLIENT_PORT";
    static final String CREDENTIAL_ENV_VAR = "GOOGLE_APPLICATION_CREDENTIALS";
    static final String HELP_PERMALINK = "https://developers.google.com/accounts/docs/application-default-credentials";
    static final String SKIP_APP_ENGINE_ENV_VAR = "GOOGLE_APPLICATION_CREDENTIALS_SKIP_APP_ENGINE";
    static final String WELL_KNOWN_CREDENTIALS_FILE = "application_default_credentials.json";
    private GoogleCredentials cachedCredentials = null;
    private boolean checkedAppEngine = false;
    private boolean checkedComputeEngine = false;

    DefaultCredentialsProvider() {
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    private final GoogleCredentials getDefaultCredentialsUnsynchronized(HttpTransportFactory httpTransportFactory) throws Throwable {
        GoogleCredentials googleCredentialsTryGetCloudShellCredentials;
        InputStream stream;
        String env = getEnv(CREDENTIAL_ENV_VAR);
        InputStream stream2 = null;
        if (env != null) {
            try {
                if (env.length() > 0) {
                    try {
                        File file = new File(env);
                        if (!isFile(file)) {
                            throw new IOException("File does not exist.");
                        }
                        stream = readStream(file);
                        try {
                            googleCredentialsTryGetCloudShellCredentials = GoogleCredentials.fromStream(stream, httpTransportFactory);
                            if (stream != null) {
                                stream.close();
                            }
                        } catch (IOException e7) {
                            e = e7;
                            throw new IOException(String.format("Error reading credential file from environment variable %s, value '%s': %s", CREDENTIAL_ENV_VAR, env, e.getMessage()), e);
                        } catch (AccessControlException unused) {
                            if (stream != null) {
                                stream.close();
                            }
                            googleCredentialsTryGetCloudShellCredentials = null;
                        } catch (Throwable th) {
                            th = th;
                            stream2 = stream;
                            if (stream2 != null) {
                                stream2.close();
                            }
                            throw th;
                        }
                    } catch (IOException e8) {
                        e = e8;
                    } catch (AccessControlException unused2) {
                        stream = null;
                    }
                } else {
                    googleCredentialsTryGetCloudShellCredentials = null;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            googleCredentialsTryGetCloudShellCredentials = null;
        }
        if (googleCredentialsTryGetCloudShellCredentials == null) {
            File wellKnownCredentialsFile = getWellKnownCredentialsFile();
            try {
                try {
                    if (isFile(wellKnownCredentialsFile)) {
                        stream2 = readStream(wellKnownCredentialsFile);
                        googleCredentialsTryGetCloudShellCredentials = GoogleCredentials.fromStream(stream2, httpTransportFactory);
                    }
                    if (stream2 != null) {
                        stream2.close();
                    }
                } catch (Throwable th3) {
                    if (stream2 != null) {
                        stream2.close();
                    }
                    throw th3;
                }
            } catch (IOException e9) {
                throw new IOException(String.format("Error reading credential file from location %s: %s", wellKnownCredentialsFile, e9.getMessage()));
            } catch (AccessControlException unused3) {
                if (stream2 != null) {
                }
            }
        }
        if (googleCredentialsTryGetCloudShellCredentials == null && !skipAppEngineCredentialsCheck()) {
            googleCredentialsTryGetCloudShellCredentials = tryGetAppEngineCredential();
        }
        if (googleCredentialsTryGetCloudShellCredentials == null) {
            googleCredentialsTryGetCloudShellCredentials = tryGetCloudShellCredentials();
        }
        return googleCredentialsTryGetCloudShellCredentials == null ? tryGetComputeCredentials(httpTransportFactory) : googleCredentialsTryGetCloudShellCredentials;
    }

    private final File getWellKnownCredentialsFile() {
        File file;
        String lowerCase = getProperty("os.name", "").toLowerCase(Locale.US);
        String env = getEnv("CLOUDSDK_CONFIG");
        if (env != null) {
            file = new File(env);
        } else {
            file = lowerCase.indexOf("windows") >= 0 ? new File(new File(getEnv("APPDATA")), CLOUDSDK_CONFIG_DIRECTORY) : new File(new File(getProperty("user.home", ""), ".config"), CLOUDSDK_CONFIG_DIRECTORY);
        }
        return new File(file, WELL_KNOWN_CREDENTIALS_FILE);
    }

    private boolean runningOnAppEngine() {
        try {
            try {
                Field field = forName(APP_ENGINE_SIGNAL_CLASS).getField("environment");
                return field.getType().getMethod(EasyDriveProp.VALUE, new Class[0]).invoke(field.get(null), new Object[0]) != null;
            } catch (IllegalAccessException | IllegalArgumentException | NoSuchFieldException | NoSuchMethodException | SecurityException | InvocationTargetException e7) {
                throw new RuntimeException(String.format("Unexpected error trying to determine if runnning on Google App Engine: %s", e7.getMessage()), e7);
            }
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private boolean skipAppEngineCredentialsCheck() {
        String env = getEnv(SKIP_APP_ENGINE_ENV_VAR);
        if (env != null) {
            return env.equalsIgnoreCase("true") || env.equals("1");
        }
        return false;
    }

    private GoogleCredentials tryGetAppEngineCredential() throws IOException {
        if (this.checkedAppEngine) {
            return null;
        }
        boolean zRunningOnAppEngine = runningOnAppEngine();
        this.checkedAppEngine = true;
        if (zRunningOnAppEngine) {
            return new AppEngineCredentials(Collections.emptyList());
        }
        return null;
    }

    private GoogleCredentials tryGetCloudShellCredentials() {
        String env = getEnv(CLOUD_SHELL_ENV_VAR);
        if (env != null) {
            return new CloudShellCredentials(Integer.parseInt(env));
        }
        return null;
    }

    private final GoogleCredentials tryGetComputeCredentials(HttpTransportFactory httpTransportFactory) {
        if (this.checkedComputeEngine) {
            return null;
        }
        boolean zRunningOnComputeEngine = ComputeEngineCredentials.runningOnComputeEngine(httpTransportFactory);
        this.checkedComputeEngine = true;
        if (zRunningOnComputeEngine) {
            return new ComputeEngineCredentials(httpTransportFactory);
        }
        return null;
    }

    Class<?> forName(String str) throws ClassNotFoundException {
        return Class.forName(str);
    }

    final GoogleCredentials getDefaultCredentials(HttpTransportFactory httpTransportFactory) throws IOException {
        synchronized (this) {
            try {
                if (this.cachedCredentials == null) {
                    this.cachedCredentials = getDefaultCredentialsUnsynchronized(httpTransportFactory);
                }
                GoogleCredentials googleCredentials = this.cachedCredentials;
                if (googleCredentials != null) {
                    return googleCredentials;
                }
                throw new IOException(String.format("The Application Default Credentials are not available. They are available if running in Google Compute Engine. Otherwise, the environment variable %s must be defined pointing to a file defining the credentials. See %s for more information.", CREDENTIAL_ENV_VAR, HELP_PERMALINK));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    String getEnv(String str) {
        return System.getenv(str);
    }

    String getProperty(String str, String str2) {
        return System.getProperty(str, str2);
    }

    boolean isFile(File file) {
        return file.isFile();
    }

    InputStream readStream(File file) throws FileNotFoundException {
        return new FileInputStream(file);
    }
}
