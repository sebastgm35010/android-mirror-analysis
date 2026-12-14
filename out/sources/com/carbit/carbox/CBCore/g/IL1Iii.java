package com.carbit.carbox.CBCore.g;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import com.carbit.carboxcore.core.system.pm.iILLL1;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii {
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public XmlResourceParser m238O8oO888(Context context, ServiceInfo serviceInfo, String str) {
        int i7;
        Bundle bundle = serviceInfo.metaData;
        if (bundle != null && (i7 = bundle.getInt(str)) != 0) {
            try {
                Resources resourcesM237O8oO888 = m237O8oO888(context, serviceInfo.applicationInfo);
                if (resourcesM237O8oO888 == null) {
                    return null;
                }
                return resourcesM237O8oO888.getXml(i7);
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Resources m237O8oO888(Context context, ApplicationInfo applicationInfo) {
        return iILLL1.m1169O8oO888(context, applicationInfo);
    }
}
