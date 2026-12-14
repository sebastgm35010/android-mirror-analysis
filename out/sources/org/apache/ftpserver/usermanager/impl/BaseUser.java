package org.apache.ftpserver.usermanager.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.ftpserver.ftplet.Authority;
import org.apache.ftpserver.ftplet.AuthorizationRequest;
import org.apache.ftpserver.ftplet.User;

/* JADX INFO: loaded from: classes8.dex */
public class BaseUser implements User {
    private List<? extends Authority> authorities;
    private String homeDir;
    private boolean isEnabled;
    private int maxIdleTimeSec;
    private String name;
    private String password;

    public BaseUser() {
        this.name = null;
        this.password = null;
        this.maxIdleTimeSec = 0;
        this.homeDir = null;
        this.isEnabled = true;
        this.authorities = new ArrayList();
    }

    @Override // org.apache.ftpserver.ftplet.User
    public AuthorizationRequest authorize(AuthorizationRequest authorizationRequest) {
        List<? extends Authority> list = this.authorities;
        if (list == null) {
            return null;
        }
        boolean z6 = false;
        for (Authority authority : list) {
            if (authority.canAuthorize(authorizationRequest)) {
                authorizationRequest = authority.authorize(authorizationRequest);
                if (authorizationRequest == null) {
                    return null;
                }
                z6 = true;
            }
        }
        if (z6) {
            return authorizationRequest;
        }
        return null;
    }

    @Override // org.apache.ftpserver.ftplet.User
    public List<Authority> getAuthorities() {
        List<? extends Authority> list = this.authorities;
        if (list != null) {
            return Collections.unmodifiableList(list);
        }
        return null;
    }

    @Override // org.apache.ftpserver.ftplet.User
    public boolean getEnabled() {
        return this.isEnabled;
    }

    @Override // org.apache.ftpserver.ftplet.User
    public String getHomeDirectory() {
        return this.homeDir;
    }

    @Override // org.apache.ftpserver.ftplet.User
    public int getMaxIdleTime() {
        return this.maxIdleTimeSec;
    }

    @Override // org.apache.ftpserver.ftplet.User
    public String getName() {
        return this.name;
    }

    @Override // org.apache.ftpserver.ftplet.User
    public String getPassword() {
        return this.password;
    }

    public void setAuthorities(List<Authority> list) {
        if (list != null) {
            this.authorities = Collections.unmodifiableList(list);
        } else {
            this.authorities = null;
        }
    }

    public void setEnabled(boolean z6) {
        this.isEnabled = z6;
    }

    public void setHomeDirectory(String str) {
        this.homeDir = str;
    }

    public void setMaxIdleTime(int i7) {
        this.maxIdleTimeSec = i7;
        if (i7 < 0) {
            this.maxIdleTimeSec = 0;
        }
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public String toString() {
        return this.name;
    }

    @Override // org.apache.ftpserver.ftplet.User
    public List<Authority> getAuthorities(Class<? extends Authority> cls) {
        ArrayList arrayList = new ArrayList();
        for (Authority authority : this.authorities) {
            if (authority.getClass().equals(cls)) {
                arrayList.add(authority);
            }
        }
        return arrayList;
    }

    public BaseUser(User user) {
        this.name = null;
        this.password = null;
        this.maxIdleTimeSec = 0;
        this.homeDir = null;
        this.isEnabled = true;
        this.authorities = new ArrayList();
        this.name = user.getName();
        this.password = user.getPassword();
        this.authorities = user.getAuthorities();
        this.maxIdleTimeSec = user.getMaxIdleTime();
        this.homeDir = user.getHomeDirectory();
        this.isEnabled = user.getEnabled();
    }
}
