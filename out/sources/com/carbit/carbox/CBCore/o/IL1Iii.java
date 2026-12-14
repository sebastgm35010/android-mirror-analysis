package com.carbit.carbox.CBCore.o;

import android.app.Activity;
import android.app.Application;
import android.app.Instrumentation;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.os.PersistableBundle;
import com.carbit.carbox.CBCore.b0.iILLL1;
import com.carbit.carbox.CBCore.q.IL;
import com.carbit.carbox.CBCore.x.ILL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.y.IiL;
import com.carbit.carboxcore.fake.service.IActivityClientProxy;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class IL1Iii extends ILil implements IL {

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static final IL1Iii f487O8 = new IL1Iii();

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final String f488Ooo = "IL1Iii";

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static final /* synthetic */ boolean f489o0o0 = true;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static IL1Iii m346o0o0() {
        return f487O8;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m347O8oO888(Activity activity) {
        LlLLL.m693O8oO888(f488Ooo, "checkActivity: " + activity.getClass().getName());
        m350O8();
        com.carbit.carbox.CBCore.q.I1I.m586O8oO888().m588O8oO888(IActivityClientProxy.class);
        ActivityInfo activityInfoM125O8oO888 = com.carbit.carbox.CBCore.b0.IL1Iii.f54Ooo.m125O8oO888(activity);
        IiL.m766O8oO888((Context) activity);
        com.carbit.carbox.CBCore.y.IL1Iii.m746O8oO888(activity);
        if (activityInfoM125O8oO888.theme != 0) {
            activity.getTheme().applyStyle(activityInfoM125O8oO888.theme, true);
        }
        com.carbit.carbox.CBCore.y.ILil.m749O8oO888(activity, activityInfoM125O8oO888.screenOrientation);
    }

    @Override // com.carbit.carbox.CBCore.o.ILil, android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle bundle) {
        m347O8oO888(activity);
        super.callActivityOnCreate(activity, bundle);
    }

    @Override // com.carbit.carbox.CBCore.o.ILil, android.app.Instrumentation
    public void callApplicationOnCreate(Application application) {
        m350O8();
        super.callApplicationOnCreate(application);
    }

    @Override // com.carbit.carbox.CBCore.o.ILil, android.app.Instrumentation
    public Activity newActivity(ClassLoader classLoader, String str, Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        try {
            LlLLL.m693O8oO888(f488Ooo, "newActivity: cl=" + classLoader + " className=" + str + " intent=" + intent);
            return super.newActivity(classLoader, str, intent);
        } catch (ClassNotFoundException unused) {
            return this.f490O8oO888.newActivity(classLoader, str, intent);
        }
    }

    @Override // com.carbit.carbox.CBCore.o.ILil, android.app.Instrumentation
    public Application newApplication(ClassLoader classLoader, String str, Context context) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        LlLLL.m699o0o0(f488Ooo, "newApplication: className=" + str + " ,context=" + context);
        Context contextM668O8oO888 = ILL.m668O8oO888(context);
        IiL.m766O8oO888(contextM668O8oO888);
        return super.newApplication(classLoader, str, contextM668O8oO888);
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final void m350O8() {
        com.carbit.carbox.CBCore.q.I1I.m586O8oO888().m588O8oO888(com.carbit.carbox.CBCore.s.IL.class);
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void mo351Ooo() {
        try {
            Instrumentation instrumentationM352oO = m352oO();
            if (instrumentationM352oO != this && !m349O8oO888(instrumentationM352oO)) {
                this.f490O8oO888 = instrumentationM352oO;
                iILLL1.f126.m130Ooo(com.carbit.carboxcore.IL1Iii.m803o8OOoO0(), this);
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public final Instrumentation m352oO() {
        return iILLL1.f126.m125O8oO888(com.carbit.carboxcore.IL1Iii.m803o8OOoO0());
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final boolean m349O8oO888(Instrumentation instrumentation) {
        if (instrumentation instanceof IL1Iii) {
            return true;
        }
        Class<?> superclass = instrumentation.getClass();
        if (Instrumentation.class.equals(superclass)) {
            return false;
        }
        do {
            if (!f489o0o0 && superclass == null) {
                throw new AssertionError();
            }
            for (Field field : superclass.getDeclaredFields()) {
                if (Instrumentation.class.isAssignableFrom(field.getType())) {
                    field.setAccessible(true);
                    try {
                        if (field.get(instrumentation) instanceof IL1Iii) {
                            return true;
                        }
                    } catch (Exception unused) {
                        return false;
                    }
                }
            }
            superclass = superclass.getSuperclass();
        } while (!Instrumentation.class.equals(superclass));
        return false;
    }

    @Override // com.carbit.carbox.CBCore.o.ILil, android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        m347O8oO888(activity);
        super.callActivityOnCreate(activity, bundle, persistableBundle);
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public boolean mo348O8oO888() {
        return !m349O8oO888(m352oO());
    }
}
