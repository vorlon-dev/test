package p000;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class n12 implements m12 {

    /* JADX INFO: renamed from: a */
    public final JobWorkItem f10921a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ o12 f10922b;

    public n12(o12 o12Var, JobWorkItem jobWorkItem) {
        this.f10922b = o12Var;
        this.f10921a = jobWorkItem;
    }

    @Override // p000.m12
    /* JADX INFO: renamed from: a */
    public final void mo7035a() {
        synchronized (this.f10922b.f11534b) {
            try {
                JobParameters jobParameters = this.f10922b.f11535c;
                if (jobParameters != null) {
                    jobParameters.completeWork(this.f10921a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.m12
    public final Intent getIntent() {
        return this.f10921a.getIntent();
    }
}
