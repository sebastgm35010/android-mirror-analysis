package com.carbit.carboxcore.core.system.am;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Binder;
import android.os.RemoteException;
import com.carbit.carbox.CBCore.f.I1I;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.entity.JobRecord;
import com.mapbox.search.result.SearchAddress;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ILil extends IBJobManagerService.Stub implements com.carbit.carbox.CBCore.f.ILil {

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final ILil f1014Ooo = new ILil();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final ConcurrentHashMap<String, JobRecord> f1015O8oO888 = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static ILil m917Ooo() {
        return f1014Ooo;
    }

    @Override // com.carbit.carbox.CBCore.f.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo220O8oO888() {
    }

    @Override // com.carbit.carboxcore.core.system.am.IBJobManagerService.Stub
    public synchronized int cancel(String str, int i7, int i8) throws RemoteException {
        JobRecord jobRecord;
        LlLLL.m693O8oO888("BJobManagerService", "cancel: processName=" + str + ", jobId: " + i7 + ", userId: " + i8);
        JobScheduler jobScheduler = (JobScheduler) com.carbit.carboxcore.IL1Iii.m79800oOOo().getSystemService("jobscheduler");
        for (String str2 : this.f1015O8oO888.keySet()) {
            if (str2.startsWith(str + "_") && (jobRecord = this.f1015O8oO888.get(str2)) != null && jobRecord.f1169O8oO888 != null) {
                LlLLL.m693O8oO888("BJobManagerService", "cancel: jobScheduler.cancel: jobId" + jobRecord.f1169O8oO888.getId());
                jobScheduler.cancel(jobRecord.f1169O8oO888.getId());
                this.f1015O8oO888.remove(str2);
            }
        }
        return i7;
    }

    @Override // com.carbit.carboxcore.core.system.am.IBJobManagerService.Stub
    public synchronized void cancelAll(String str, int i7) {
        LlLLL.m693O8oO888("BJobManagerService", "cancelAll: processName=" + str + ", userId: " + i7);
        JobScheduler jobScheduler = (JobScheduler) com.carbit.carboxcore.IL1Iii.m79800oOOo().getSystemService("jobscheduler");
        for (String str2 : this.f1015O8oO888.keySet()) {
            JobRecord jobRecord = this.f1015O8oO888.get(str2);
            if (jobRecord != null && jobRecord.f1169O8oO888 != null) {
                LlLLL.m693O8oO888("BJobManagerService", "cancelAll: jobScheduler.cancel: jobId" + jobRecord.f1169O8oO888.getId());
                jobScheduler.cancel(jobRecord.f1169O8oO888.getId());
                this.f1015O8oO888.remove(str2);
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.am.IBJobManagerService.Stub, com.carbit.carboxcore.core.system.am.IBJobManagerService
    public JobRecord queryJobRecord(String str, int i7, int i8) {
        return this.f1015O8oO888.get(m919O8oO888(str, i7));
    }

    @Override // com.carbit.carboxcore.core.system.am.IBJobManagerService.Stub
    public JobInfo schedule(JobInfo jobInfo, int i7) {
        ComponentName service = jobInfo.getService();
        LlLLL.Oo0("BJobManagerService", "schedule: " + jobInfo.getId() + SearchAddress.SEPARATOR + service + ", userId: " + i7);
        Intent intent = new Intent();
        intent.setComponent(service);
        ResolveInfo resolveInfoResolveService = com.carbit.carboxcore.core.system.pm.ILil.m1100Ooo().resolveService(intent, 128, null, i7);
        if (resolveInfoResolveService == null) {
            return jobInfo;
        }
        ServiceInfo serviceInfo = resolveInfoResolveService.serviceInfo;
        I1I i1iM217O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m217O8oO888(serviceInfo.packageName, serviceInfo.processName, i7);
        if (i1iM217O8oO888 != null || (i1iM217O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m218O8oO888(serviceInfo.packageName, serviceInfo.processName, i7, -1, Binder.getCallingPid())) != null) {
            return m918O8oO888(i1iM217O8oO888, jobInfo, serviceInfo);
        }
        throw new RuntimeException("Unable to create Process " + serviceInfo.processName);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final String m919O8oO888(String str, int i7) {
        return str + "_" + i7;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public JobInfo m918O8oO888(I1I i1i, JobInfo jobInfo, ServiceInfo serviceInfo) {
        JobRecord jobRecord = new JobRecord();
        jobRecord.f1169O8oO888 = jobInfo;
        jobRecord.f1171Ooo = serviceInfo;
        this.f1015O8oO888.put(m919O8oO888(i1i.f305Ooo, jobInfo.getId()), jobRecord);
        LlLLL.Oo0("BJobManagerService", "scheduleJob: " + i1i.f305Ooo + ", bPID: " + i1i.f308o0O0O + ", mServiceInfo: " + serviceInfo);
        com.carbit.carbox.CBCore.c0.IL1Iii.f199Ooo.m130Ooo(jobInfo, new ComponentName(com.carbit.carboxcore.IL1Iii.Oo(), com.carbit.carbox.CBCore.v.IL1Iii.m648oO(i1i.f308o0O0O)));
        return jobInfo;
    }
}
