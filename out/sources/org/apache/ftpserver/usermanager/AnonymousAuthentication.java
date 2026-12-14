package org.apache.ftpserver.usermanager;

import org.apache.ftpserver.ftplet.Authentication;
import org.apache.ftpserver.usermanager.impl.UserMetadata;

/* JADX INFO: loaded from: classes8.dex */
public class AnonymousAuthentication implements Authentication {
    private UserMetadata userMetadata;

    public AnonymousAuthentication() {
    }

    public UserMetadata getUserMetadata() {
        return this.userMetadata;
    }

    public AnonymousAuthentication(UserMetadata userMetadata) {
        this.userMetadata = userMetadata;
    }
}
