package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import java.util.concurrent.Executor;
import p000.C1393em;
import p000.C2527ml;
import p000.bl4;
import p000.bs3;
import p000.lx4;
import p000.tu0;
import p000.xf3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStartJob$0(JobParameters jobParameters) {
        jobFinished(jobParameters, false);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        bl4.m1522b(getApplicationContext());
        lx4 lx4VarM3422a = C1393em.m3422a();
        lx4VarM3422a.m7335N(string);
        lx4VarM3422a.f10257d = xf3.m11289b(i);
        if (string2 != null) {
            lx4VarM3422a.f10256c = Base64.decode(string2, 0);
        }
        C2527ml c2527ml = bl4.m1521a().f1626d;
        ((Executor) c2527ml.f10676v).execute(new bs3(c2527ml, lx4VarM3422a.m7341q(), i2, new tu0(15, this, jobParameters), 1));
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
