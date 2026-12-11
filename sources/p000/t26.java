package p000;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.measurement.internal.C0538b;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class t26 extends i36 {

    /* JADX INFO: renamed from: d */
    public final AlarmManager f15815d;

    /* JADX INFO: renamed from: e */
    public w16 f15816e;

    /* JADX INFO: renamed from: f */
    public Integer f15817f;

    public t26(C0538b c0538b) {
        super(c0538b);
        this.f15815d = (AlarmManager) ((gu5) this.f19021a).f6165a.getSystemService("alarm");
    }

    @Override // p000.i36
    /* JADX INFO: renamed from: R */
    public final void mo2853R() {
        AlarmManager alarmManager = this.f15815d;
        if (alarmManager != null) {
            Context context = ((gu5) this.f19021a).f6165a;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), fm5.f5141a));
        }
        m9932U();
    }

    /* JADX INFO: renamed from: S */
    public final xj5 m9930S() {
        if (this.f15816e == null) {
            this.f15816e = new w16(this, this.f17438b.f2458A, 1);
        }
        return this.f15816e;
    }

    /* JADX INFO: renamed from: T */
    public final void m9931T() {
        m4804P();
        gu5 gu5Var = (gu5) this.f19021a;
        cs5 cs5Var = gu5Var.f6170f;
        gu5.m4323m(cs5Var);
        cs5Var.f3244C.m12035a("Unscheduling upload");
        AlarmManager alarmManager = this.f15815d;
        if (alarmManager != null) {
            Context context = gu5Var.f6165a;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), fm5.f5141a));
        }
        m9930S().m11326c();
        m9932U();
    }

    /* JADX INFO: renamed from: U */
    public final void m9932U() {
        JobScheduler jobScheduler = (JobScheduler) ((gu5) this.f19021a).f6165a.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(m9933V());
        }
    }

    /* JADX INFO: renamed from: V */
    public final int m9933V() {
        if (this.f15817f == null) {
            this.f15817f = Integer.valueOf("measurement".concat(String.valueOf(((gu5) this.f19021a).f6165a.getPackageName())).hashCode());
        }
        return this.f15817f.intValue();
    }
}
