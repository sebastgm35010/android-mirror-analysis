package com.google.android.libraries.navigation.internal.yo;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes4.dex */
final class w extends b implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MessageDigest f40569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f40570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f40571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f40572d;

    public w(String str, int i7, String str2) {
        ar.q("Hashing.sha256()");
        this.f40572d = "Hashing.sha256()";
        MessageDigest messageDigestF = f(str);
        this.f40569a = messageDigestF;
        int digestLength = messageDigestF.getDigestLength();
        boolean z6 = false;
        if (i7 >= 4 && i7 <= digestLength) {
            z6 = true;
        }
        ar.g(z6, "bytes (%s) must be >= 4 and < %s", i7, digestLength);
        this.f40570b = i7;
        this.f40571c = g(messageDigestF);
    }

    private static MessageDigest f(String str) {
        try {
            return MessageDigest.getInstance(str);
        } catch (NoSuchAlgorithmException e7) {
            throw new AssertionError(e7);
        }
    }

    private static boolean g(MessageDigest messageDigest) {
        try {
            messageDigest.clone();
            return true;
        } catch (CloneNotSupportedException unused) {
            return false;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.android.libraries.navigation.internal.yo.m
    public final n e() {
        if (this.f40571c) {
            try {
                return new u((MessageDigest) this.f40569a.clone(), this.f40570b);
            } catch (CloneNotSupportedException unused) {
            }
        }
        return new u(f(this.f40569a.getAlgorithm()), this.f40570b);
    }

    public final String toString() {
        return this.f40572d;
    }

    Object writeReplace() {
        return new v(this.f40569a.getAlgorithm(), this.f40570b, this.f40572d);
    }

    public w() {
        MessageDigest messageDigestF = f("SHA-256");
        this.f40569a = messageDigestF;
        this.f40570b = messageDigestF.getDigestLength();
        this.f40572d = "Hashing.sha256()";
        this.f40571c = g(messageDigestF);
    }
}
