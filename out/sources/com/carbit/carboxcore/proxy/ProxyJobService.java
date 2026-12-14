package com.carbit.carboxcore.proxy;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.content.res.Configuration;
import com.carbit.carbox.CBCore.c.IL1Iii;
import com.carbit.carbox.CBCore.x.LlLLL;

/* JADX INFO: loaded from: classes.dex */
public class ProxyJobService extends JobService {

    public static class P0 extends ProxyJobService {
    }

    public static class P1 extends ProxyJobService {
    }

    public static class P10 extends ProxyJobService {
    }

    public static class P11 extends ProxyJobService {
    }

    public static class P12 extends ProxyJobService {
    }

    public static class P13 extends ProxyJobService {
    }

    public static class P14 extends ProxyJobService {
    }

    public static class P15 extends ProxyJobService {
    }

    public static class P16 extends ProxyJobService {
    }

    public static class P17 extends ProxyJobService {
    }

    public static class P18 extends ProxyJobService {
    }

    public static class P19 extends ProxyJobService {
    }

    public static class P2 extends ProxyJobService {
    }

    public static class P20 extends ProxyJobService {
    }

    public static class P21 extends ProxyJobService {
    }

    public static class P22 extends ProxyJobService {
    }

    public static class P23 extends ProxyJobService {
    }

    public static class P24 extends ProxyJobService {
    }

    public static class P25 extends ProxyJobService {
    }

    public static class P26 extends ProxyJobService {
    }

    public static class P27 extends ProxyJobService {
    }

    public static class P28 extends ProxyJobService {
    }

    public static class P29 extends ProxyJobService {
    }

    public static class P3 extends ProxyJobService {
    }

    public static class P30 extends ProxyJobService {
    }

    public static class P31 extends ProxyJobService {
    }

    public static class P32 extends ProxyJobService {
    }

    public static class P33 extends ProxyJobService {
    }

    public static class P34 extends ProxyJobService {
    }

    public static class P35 extends ProxyJobService {
    }

    public static class P36 extends ProxyJobService {
    }

    public static class P37 extends ProxyJobService {
    }

    public static class P38 extends ProxyJobService {
    }

    public static class P39 extends ProxyJobService {
    }

    public static class P4 extends ProxyJobService {
    }

    public static class P40 extends ProxyJobService {
    }

    public static class P41 extends ProxyJobService {
    }

    public static class P42 extends ProxyJobService {
    }

    public static class P43 extends ProxyJobService {
    }

    public static class P44 extends ProxyJobService {
    }

    public static class P45 extends ProxyJobService {
    }

    public static class P46 extends ProxyJobService {
    }

    public static class P47 extends ProxyJobService {
    }

    public static class P48 extends ProxyJobService {
    }

    public static class P49 extends ProxyJobService {
    }

    public static class P5 extends ProxyJobService {
    }

    public static class P6 extends ProxyJobService {
    }

    public static class P7 extends ProxyJobService {
    }

    public static class P8 extends ProxyJobService {
    }

    public static class P9 extends ProxyJobService {
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        IL1Iii.m136O8oO888().m138O8oO888(configuration);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        LlLLL.m693O8oO888("StubJobService", "onDestroy: this=" + this);
        IL1Iii.m136O8oO888().m141Ooo();
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        IL1Iii.m136O8oO888().m140O8();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i7, int i8) {
        LlLLL.m693O8oO888("StubJobService", "onStartCommand: flags=" + i7 + ", startId=" + i8 + " ,intent=" + intent + ", this=" + this);
        return 2;
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        LlLLL.m693O8oO888("StubJobService", "onStartJob: jobid=" + jobParameters.getJobId() + ", this=" + this);
        return IL1Iii.m136O8oO888().m139O8oO888(jobParameters);
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        LlLLL.m693O8oO888("StubJobService", "onStopJob: jobid=" + jobParameters.getJobId() + ", this=" + this);
        return IL1Iii.m136O8oO888().m143Ooo(jobParameters);
    }

    @Override // android.app.Service, android.content.ComponentCallbacks2
    public void onTrimMemory(int i7) {
        super.onTrimMemory(i7);
        IL1Iii.m136O8oO888().m142Ooo(i7);
    }
}
