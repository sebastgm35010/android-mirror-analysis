package org.apache.mina.filter.ssl;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;

/* JADX INFO: loaded from: classes8.dex */
public class KeyStoreFactory {
    private String type = "JKS";
    private String provider = null;
    private char[] password = null;
    private byte[] data = null;

    public KeyStore newInstance() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException {
        if (this.data == null) {
            throw new IllegalStateException("data property is not set.");
        }
        String str = this.provider;
        KeyStore keyStore = str == null ? KeyStore.getInstance(this.type) : KeyStore.getInstance(this.type, str);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.data);
        try {
            keyStore.load(byteArrayInputStream, this.password);
            return keyStore;
        } finally {
            try {
                byteArrayInputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    public void setData(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        this.data = bArr2;
    }

    public void setDataFile(File file) throws IOException {
        setData(new BufferedInputStream(new FileInputStream(file)));
    }

    public void setDataUrl(URL url) throws IOException {
        setData(url.openStream());
    }

    public void setPassword(String str) {
        if (str != null) {
            this.password = str.toCharArray();
        } else {
            this.password = null;
        }
    }

    public void setProvider(String str) {
        this.provider = str;
    }

    public void setType(String str) {
        if (str == null) {
            throw new IllegalArgumentException("type");
        }
        this.type = str;
    }

    private void setData(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                int i7 = inputStream.read();
                if (i7 < 0) {
                    setData(byteArrayOutputStream.toByteArray());
                    try {
                        inputStream.close();
                        return;
                    } catch (IOException unused) {
                        return;
                    }
                }
                byteArrayOutputStream.write(i7);
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
        }
    }
}
