package p000;

import android.app.job.JobParameters;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ob4 {
    /* JADX INFO: renamed from: a */
    public static String[] m8025a(JobParameters jobParameters) {
        return jobParameters.getTriggeredContentAuthorities();
    }

    /* JADX INFO: renamed from: b */
    public static Uri[] m8026b(JobParameters jobParameters) {
        return jobParameters.getTriggeredContentUris();
    }
}
