package p000;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p12 extends q12 {

    /* JADX INFO: renamed from: d */
    public final JobInfo f13063d;

    /* JADX INFO: renamed from: e */
    public final JobScheduler f13064e;

    public p12(Context context, ComponentName componentName, int i) {
        super(componentName);
        m9025b(i);
        this.f13063d = new JobInfo.Builder(i, componentName).setOverrideDeadline(0L).build();
        this.f13064e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
    }

    @Override // p000.q12
    /* JADX INFO: renamed from: a */
    public final void mo6648a(Intent intent) {
        this.f13064e.enqueue(this.f13063d, new JobWorkItem(intent));
    }
}
