package p000;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.os.PersistableBundle;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ly5 extends wq5 {

    /* JADX INFO: renamed from: c */
    public JobScheduler f10274c;

    @Override // p000.wq5
    /* JADX INFO: renamed from: R */
    public final boolean mo93R() {
        return true;
    }

    /* JADX INFO: renamed from: S */
    public final void m7351S(long j) {
        gu5 gu5Var = (gu5) this.f19021a;
        m11056P();
        mo1242N();
        JobScheduler jobScheduler = this.f10274c;
        if (jobScheduler != null && jobScheduler.getPendingJob("measurement-client".concat(String.valueOf(gu5Var.f6165a.getPackageName())).hashCode()) != null) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3244C.m12035a("[sgtm] There's an existing pending job, skip this schedule.");
            return;
        }
        int iM7352T = m7352T();
        if (iM7352T != 2) {
            cs5 cs5Var2 = gu5Var.f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3244C.m12036b(vc4.m10672y(iM7352T), "[sgtm] Not eligible for Scion upload");
            return;
        }
        cs5 cs5Var3 = gu5Var.f6170f;
        gu5.m4323m(cs5Var3);
        cs5Var3.f3244C.m12036b(Long.valueOf(j), "[sgtm] Scheduling Scion upload, millis");
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
        JobInfo jobInfoBuild = new JobInfo.Builder("measurement-client".concat(String.valueOf(gu5Var.f6165a.getPackageName())).hashCode(), new ComponentName(gu5Var.f6165a, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j).setOverrideDeadline(j + j).setExtras(persistableBundle).build();
        JobScheduler jobScheduler2 = this.f10274c;
        lh0.m7228k(jobScheduler2);
        int iSchedule = jobScheduler2.schedule(jobInfoBuild);
        cs5 cs5Var4 = gu5Var.f6170f;
        gu5.m4323m(cs5Var4);
        cs5Var4.f3244C.m12036b(iSchedule == 1 ? "SUCCESS" : "FAILURE", "[sgtm] Scion upload job scheduled with result");
    }

    /* JADX INFO: renamed from: T */
    public final int m7352T() {
        gu5 gu5Var = (gu5) this.f19021a;
        m11056P();
        mo1242N();
        if (this.f10274c == null) {
            return 7;
        }
        Boolean boolM3632b0 = gu5Var.f6168d.m3632b0("google_analytics_sgtm_upload_enabled");
        if (!(boolM3632b0 == null ? false : boolM3632b0.booleanValue())) {
            return 8;
        }
        if (gu5Var.m4333r().f8658y < 119000) {
            return 6;
        }
        if (j46.m6257j0(gu5Var.f6165a)) {
            return !gu5Var.m4331p().m97V() ? 5 : 2;
        }
        return 3;
    }
}
