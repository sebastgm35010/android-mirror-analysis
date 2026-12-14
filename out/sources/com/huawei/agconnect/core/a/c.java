package com.huawei.agconnect.core.a;

import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.agconnect.core.Service;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<Class<?>, Service> f42960a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<Class<?>, Object> f42961b = new HashMap();

    c(List<Service> list) {
        if (list == null) {
            return;
        }
        for (Service service : list) {
            this.f42960a.put(service.getInterface(), service);
        }
    }

    private Object a(AGConnectInstance aGConnectInstance, Service service) {
        StringBuilder sb;
        Class<?> type = service.getType();
        if (type == null) {
            return null;
        }
        try {
            Constructor constructorA = a(type, Context.class, AGConnectInstance.class);
            if (constructorA != null) {
                return constructorA.newInstance(aGConnectInstance.getContext(), aGConnectInstance);
            }
            Constructor constructorA2 = a(type, Context.class);
            return constructorA2 != null ? constructorA2.newInstance(aGConnectInstance.getContext()) : type.newInstance();
        } catch (IllegalAccessException e7) {
            e = e7;
            sb = new StringBuilder();
            sb.append("Instantiate service exception ");
            sb.append(e.getLocalizedMessage());
            Log.e("ServiceRepository", sb.toString());
            return null;
        } catch (InstantiationException e8) {
            e = e8;
            sb = new StringBuilder();
            sb.append("Instantiate service exception ");
            sb.append(e.getLocalizedMessage());
            Log.e("ServiceRepository", sb.toString());
            return null;
        } catch (InvocationTargetException e9) {
            e = e9;
            sb = new StringBuilder();
            sb.append("Instantiate service exception ");
            sb.append(e.getLocalizedMessage());
            Log.e("ServiceRepository", sb.toString());
            return null;
        }
    }

    public <T> T a(AGConnectInstance aGConnectInstance, Class<?> cls) {
        T t6;
        Service service = this.f42960a.get(cls);
        if (service == null) {
            return null;
        }
        if (service.isSingleton() && (t6 = (T) this.f42961b.get(cls)) != null) {
            return t6;
        }
        T t7 = (T) a(aGConnectInstance, service);
        if (t7 != null && service.isSingleton()) {
            this.f42961b.put(cls, t7);
        }
        return t7;
    }

    private static Constructor a(Class cls, Class... clsArr) {
        boolean z6 = false;
        for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            if (parameterTypes.length == clsArr.length) {
                for (int i7 = 0; i7 < clsArr.length; i7++) {
                    z6 = parameterTypes[i7] == clsArr[i7];
                }
                if (z6) {
                    return constructor;
                }
            }
        }
        return null;
    }
}
