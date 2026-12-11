package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.PersistableBundle;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import p000.C0522cg;
import p000.gx4;
import p000.ix4;
import p000.lg3;
import p000.n64;
import p000.ob4;
import p000.p54;
import p000.pb4;
import p000.q54;
import p000.se3;
import p000.ut0;
import p000.xc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements ut0 {
    private static final String TAG = xc2.m11247j("SystemJobService");
    private final Map<gx4, JobParameters> mJobParameters = new HashMap();
    private final q54 mStartStopTokens = new q54();
    private ix4 mWorkManagerImpl;

    private static gx4 workGenerationalIdFromJobParameters(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new gx4(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            ix4 ix4VarM5792b = ix4.m5792b(getApplicationContext());
            this.mWorkManagerImpl = ix4VarM5792b;
            ix4VarM5792b.f7594f.m7194a(this);
        } catch (IllegalStateException unused) {
            if (Application.class.equals(getApplication().getClass())) {
                xc2.m11246h().m11253k(TAG, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
            } else {
                C0522cg.m1953m("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
            }
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ix4 ix4Var = this.mWorkManagerImpl;
        if (ix4Var != null) {
            ix4Var.f7594f.m7196d(this);
        }
    }

    @Override // p000.ut0
    public void onExecuted(gx4 gx4Var, boolean z) {
        JobParameters jobParametersRemove;
        xc2.m11246h().m11249c(TAG, gx4Var.f6232a + " executed on JobScheduler");
        synchronized (this.mJobParameters) {
            jobParametersRemove = this.mJobParameters.remove(gx4Var);
        }
        this.mStartStopTokens.m9046b(gx4Var);
        if (jobParametersRemove != null) {
            jobFinished(jobParametersRemove, z);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        if (this.mWorkManagerImpl == null) {
            xc2.m11246h().m11249c(TAG, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        gx4 gx4VarWorkGenerationalIdFromJobParameters = workGenerationalIdFromJobParameters(jobParameters);
        if (gx4VarWorkGenerationalIdFromJobParameters == null) {
            xc2.m11246h().m11250d(TAG, "WorkSpec id not found!");
            return false;
        }
        synchronized (this.mJobParameters) {
            try {
                if (this.mJobParameters.containsKey(gx4VarWorkGenerationalIdFromJobParameters)) {
                    xc2.m11246h().m11249c(TAG, "Job is already being executed by SystemJobService: " + gx4VarWorkGenerationalIdFromJobParameters);
                    return false;
                }
                xc2.m11246h().m11249c(TAG, "onStartJob for " + gx4VarWorkGenerationalIdFromJobParameters);
                this.mJobParameters.put(gx4VarWorkGenerationalIdFromJobParameters, jobParameters);
                se3 se3Var = new se3(16);
                if (ob4.m8026b(jobParameters) != null) {
                    se3Var.f15405c = Arrays.asList(ob4.m8026b(jobParameters));
                }
                if (ob4.m8025a(jobParameters) != null) {
                    se3Var.f15404b = Arrays.asList(ob4.m8025a(jobParameters));
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    pb4.m8816a(jobParameters);
                }
                this.mWorkManagerImpl.m5797f(this.mStartStopTokens.m9048d(gx4VarWorkGenerationalIdFromJobParameters), se3Var);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        boolean zContains;
        if (this.mWorkManagerImpl == null) {
            xc2.m11246h().m11249c(TAG, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        gx4 gx4VarWorkGenerationalIdFromJobParameters = workGenerationalIdFromJobParameters(jobParameters);
        if (gx4VarWorkGenerationalIdFromJobParameters == null) {
            xc2.m11246h().m11250d(TAG, "WorkSpec id not found!");
            return false;
        }
        xc2.m11246h().m11249c(TAG, "onStopJob for " + gx4VarWorkGenerationalIdFromJobParameters);
        synchronized (this.mJobParameters) {
            this.mJobParameters.remove(gx4VarWorkGenerationalIdFromJobParameters);
        }
        p54 p54VarM9046b = this.mStartStopTokens.m9046b(gx4VarWorkGenerationalIdFromJobParameters);
        if (p54VarM9046b != null) {
            ix4 ix4Var = this.mWorkManagerImpl;
            ix4Var.f7592d.m6477d(new n64(ix4Var, p54VarM9046b, false));
        }
        lg3 lg3Var = this.mWorkManagerImpl.f7594f;
        String str = gx4VarWorkGenerationalIdFromJobParameters.f6232a;
        synchronized (lg3Var.f9897A) {
            zContains = lg3Var.f9907y.contains(str);
        }
        return !zContains;
    }
}
