package com.huawei.agconnect.core;

import com.huawei.agconnect.annotation.Singleton;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes5.dex */
public class Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class<?> f42951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class<?> f42952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f42953c;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Class<?> f42954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Class<?> f42955b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f42956c;

        private Builder(Class<?> cls, Class<?> cls2) {
            if (cls == null) {
                throw new IllegalArgumentException("the interface parameter cannot be NULL");
            }
            if (cls2 == null) {
                throw new IllegalArgumentException("the clazz parameter cannot be NULL");
            }
            if (cls2.isInterface() || !Modifier.isPublic(cls2.getModifiers())) {
                throw new IllegalArgumentException("the clazz parameter must be interface type and public");
            }
            this.f42954a = cls;
            this.f42955b = cls2;
            this.f42956c = cls2.isAnnotationPresent(Singleton.class);
        }

        public Service build() {
            Service service = new Service(this.f42954a, this.f42955b);
            service.f42953c = this.f42956c;
            return service;
        }

        public Builder isSingleton(boolean z6) {
            this.f42956c = z6;
            return this;
        }
    }

    private Service(Class<?> cls, Class<?> cls2) {
        this.f42951a = cls;
        this.f42952b = cls2;
    }

    public static Builder builder(Class<?> cls) {
        return new Builder(cls, cls);
    }

    public Class<?> getInterface() {
        return this.f42951a;
    }

    public Class<?> getType() {
        return this.f42952b;
    }

    public boolean isSingleton() {
        return this.f42953c;
    }

    public static Builder builder(Class<?> cls, Class<?> cls2) {
        return new Builder(cls, cls2);
    }
}
