package com.carbit.carbox.CBCore.c;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.res.Configuration;
import com.carbit.carboxcore.entity.JobRecord;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final IL1Iii f190Ooo = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Map<Integer, JobRecord> f191O8oO888 = new HashMap();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static IL1Iii m136O8oO888() {
        return f190Ooo;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public void m140O8() {
        Iterator<JobRecord> it = this.f191O8oO888.values().iterator();
        while (it.hasNext()) {
            JobService jobService = it.next().f1170O8;
            if (jobService != null) {
                jobService.onLowMemory();
            }
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m141Ooo() {
        Iterator<JobRecord> it = this.f191O8oO888.values().iterator();
        while (it.hasNext()) {
            JobService jobService = it.next().f1170O8;
            if (jobService != null) {
                jobService.onDestroy();
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public JobService m137O8oO888(int i7) {
        JobService jobService;
        synchronized (this.f191O8oO888) {
            JobRecord jobRecord = this.f191O8oO888.get(Integer.valueOf(i7));
            if (jobRecord != null && (jobService = jobRecord.f1170O8) != null) {
                return jobService;
            }
            try {
                JobRecord jobRecordM359O8oO888 = com.carbit.carboxcore.IL1Iii.m800O().m359O8oO888(com.carbit.carbox.CBCore.a.IL1Iii.m42O(), i7);
                if (jobRecordM359O8oO888 == null) {
                    return null;
                }
                JobService jobServiceM50O8oO888 = com.carbit.carbox.CBCore.a.IL1Iii.m43O8().m50O8oO888(jobRecordM359O8oO888.f1171Ooo);
                jobRecordM359O8oO888.f1170O8 = jobServiceM50O8oO888;
                if (jobServiceM50O8oO888 == null) {
                    return null;
                }
                this.f191O8oO888.put(Integer.valueOf(i7), jobRecordM359O8oO888);
                return jobRecordM359O8oO888.f1170O8;
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public boolean m143Ooo(JobParameters jobParameters) {
        JobService jobServiceM137O8oO888 = m137O8oO888(jobParameters.getJobId());
        if (jobServiceM137O8oO888 == null) {
            return false;
        }
        boolean zOnStopJob = jobServiceM137O8oO888.onStopJob(jobParameters);
        jobServiceM137O8oO888.onDestroy();
        synchronized (this.f191O8oO888) {
            this.f191O8oO888.remove(Integer.valueOf(jobParameters.getJobId()));
        }
        return zOnStopJob;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m138O8oO888(Configuration configuration) {
        Iterator<JobRecord> it = this.f191O8oO888.values().iterator();
        while (it.hasNext()) {
            JobService jobService = it.next().f1170O8;
            if (jobService != null) {
                jobService.onConfigurationChanged(configuration);
            }
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m142Ooo(int i7) {
        Iterator<JobRecord> it = this.f191O8oO888.values().iterator();
        while (it.hasNext()) {
            JobService jobService = it.next().f1170O8;
            if (jobService != null) {
                jobService.onTrimMemory(i7);
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public boolean m139O8oO888(JobParameters jobParameters) {
        try {
            JobService jobServiceM137O8oO888 = m137O8oO888(jobParameters.getJobId());
            if (jobServiceM137O8oO888 == null) {
                return false;
            }
            return jobServiceM137O8oO888.onStartJob(jobParameters);
        } catch (Exception e7) {
            e7.printStackTrace();
            return false;
        }
    }
}
