package j$.nio.file;

import java.net.URI;
import java.security.AccessController;

/* JADX INFO: renamed from: j$.nio.file.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC0877k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final AbstractC0875i f48103a = ((j$.nio.file.spi.c) AccessController.doPrivileged(new C0876j())).j(URI.create("file:///"));
}
