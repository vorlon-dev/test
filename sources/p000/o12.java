package p000;

import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.os.IBinder;
import androidx.core.app.JobIntentService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class o12 extends JobServiceEngine implements j12 {

    /* JADX INFO: renamed from: a */
    public final JobIntentService f11533a;

    /* JADX INFO: renamed from: b */
    public final Object f11534b;

    /* JADX INFO: renamed from: c */
    public JobParameters f11535c;

    public o12(JobIntentService jobIntentService) {
        super(jobIntentService);
        this.f11534b = new Object();
        this.f11533a = jobIntentService;
    }

    /* JADX INFO: renamed from: a */
    public final IBinder m7940a() {
        return getBinder();
    }

    /* JADX INFO: renamed from: b */
    public final n12 m7941b() {
        synchronized (this.f11534b) {
            try {
                JobParameters jobParameters = this.f11535c;
                if (jobParameters == null) {
                    return null;
                }
                JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                if (jobWorkItemDequeueWork == null) {
                    return null;
                }
                jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(this.f11533a.getClassLoader());
                return new n12(this, jobWorkItemDequeueWork);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean onStartJob(JobParameters jobParameters) {
        this.f11535c = jobParameters;
        this.f11533a.ensureProcessorRunningLocked(false);
        return true;
    }

    public final boolean onStopJob(JobParameters jobParameters) {
        boolean zDoStopCurrentWork = this.f11533a.doStopCurrentWork();
        synchronized (this.f11534b) {
            this.f11535c = null;
        }
        return zDoStopCurrentWork;
    }
}
