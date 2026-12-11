package p000;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nb4 implements tt3 {

    /* JADX INFO: renamed from: e */
    public static final String f11086e = xc2.m11247j("SystemJobScheduler");

    /* JADX INFO: renamed from: a */
    public final Context f11087a;

    /* JADX INFO: renamed from: b */
    public final JobScheduler f11088b;

    /* JADX INFO: renamed from: c */
    public final ix4 f11089c;

    /* JADX INFO: renamed from: d */
    public final mb4 f11090d;

    public nb4(Context context, ix4 ix4Var) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        mb4 mb4Var = new mb4(context);
        this.f11087a = context;
        this.f11089c = ix4Var;
        this.f11088b = jobScheduler;
        this.f11090d = mb4Var;
    }

    /* JADX INFO: renamed from: b */
    public static void m7709b(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable th) {
            xc2.m11246h().m11251f(f11086e, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i)), th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static ArrayList m7710e(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            xc2.m11246h().m11251f(f11086e, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static gx4 m7711f(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new gx4(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // p000.tt3
    /* JADX INFO: renamed from: a */
    public final void mo7712a(String str) {
        ArrayList arrayList;
        Context context = this.f11087a;
        JobScheduler jobScheduler = this.f11088b;
        ArrayList<JobInfo> arrayListM7710e = m7710e(context, jobScheduler);
        if (arrayListM7710e == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            for (JobInfo jobInfo : arrayListM7710e) {
                gx4 gx4VarM7711f = m7711f(jobInfo);
                if (gx4VarM7711f != null && str.equals(gx4VarM7711f.f6232a)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m7709b(jobScheduler, ((Integer) it.next()).intValue());
        }
        lb4 lb4VarMo1174q = this.f11089c.f7591c.mo1174q();
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) lb4VarMo1174q.f9770b;
        workDatabase_Impl.m1615b();
        kb4 kb4Var = (kb4) lb4VarMo1174q.f9773e;
        j91 j91VarM9714a = kb4Var.m9714a();
        if (str == null) {
            j91VarM9714a.mo3862N(1);
        } else {
            j91VarM9714a.mo3859B(1, str);
        }
        workDatabase_Impl.m1616c();
        try {
            j91VarM9714a.m6365b();
            workDatabase_Impl.m1621m();
        } finally {
            workDatabase_Impl.m1618j();
            kb4Var.m9715c(j91VarM9714a);
        }
    }

    @Override // p000.tt3
    /* JADX INFO: renamed from: c */
    public final void mo7713c(tx4... tx4VarArr) {
        int iIntValue;
        ix4 ix4Var = this.f11089c;
        WorkDatabase workDatabase = ix4Var.f7591c;
        final kl5 kl5Var = new kl5(workDatabase);
        for (tx4 tx4Var : tx4VarArr) {
            workDatabase.m1616c();
            try {
                ux4 ux4VarMo1177t = workDatabase.mo1177t();
                String str = tx4Var.f16559a;
                tx4 tx4VarM10526h = ux4VarMo1177t.m10526h(str);
                String str2 = f11086e;
                if (tx4VarM10526h == null) {
                    xc2.m11246h().m11253k(str2, "Skipping scheduling " + str + " because it's no longer in the DB");
                    workDatabase.m1621m();
                } else if (tx4VarM10526h.f16560b != 1) {
                    xc2.m11246h().m11253k(str2, "Skipping scheduling " + str + " because it is no longer enqueued");
                    workDatabase.m1621m();
                } else {
                    gx4 gx4VarM8047B = AbstractC2606oe.m8047B(tx4Var);
                    jb4 jb4VarM7122d = workDatabase.mo1174q().m7122d(gx4VarM8047B);
                    if (jb4VarM7122d != null) {
                        iIntValue = jb4VarM7122d.f8325c;
                    } else {
                        ix4Var.f7590b.getClass();
                        final int i = ix4Var.f7590b.f8831b;
                        Object objM1620l = ((WorkDatabase) kl5Var.f9339b).m1620l(new Callable() { // from class: eq1
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                WorkDatabase workDatabase2 = (WorkDatabase) kl5Var.f9339b;
                                Long lM9820j = workDatabase2.mo1173p().m9820j("next_job_scheduler_id");
                                int i2 = 0;
                                int iLongValue = lM9820j != null ? (int) lM9820j.longValue() : 0;
                                workDatabase2.mo1173p().m9821k(new re3("next_job_scheduler_id", Long.valueOf(iLongValue == Integer.MAX_VALUE ? 0 : iLongValue + 1)));
                                if (iLongValue < 0 || iLongValue > i) {
                                    workDatabase2.mo1173p().m9821k(new re3("next_job_scheduler_id", 1L));
                                } else {
                                    i2 = iLongValue;
                                }
                                return Integer.valueOf(i2);
                            }
                        });
                        objM1620l.getClass();
                        iIntValue = ((Number) objM1620l).intValue();
                    }
                    if (jb4VarM7122d == null) {
                        ix4Var.f7591c.mo1174q().m7125j(new jb4(gx4VarM8047B.f6232a, gx4VarM8047B.f6233b, iIntValue));
                    }
                    m7715g(tx4Var, iIntValue);
                    workDatabase.m1621m();
                }
                workDatabase.m1618j();
            } catch (Throwable th) {
                workDatabase.m1618j();
                throw th;
            }
        }
    }

    @Override // p000.tt3
    /* JADX INFO: renamed from: d */
    public final boolean mo7714d() {
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final void m7715g(tx4 tx4Var, int i) {
        JobScheduler jobScheduler = this.f11088b;
        JobInfo jobInfoM7449a = this.f11090d.m7449a(tx4Var, i);
        xc2 xc2VarM11246h = xc2.m11246h();
        StringBuilder sb = new StringBuilder("Scheduling work ID ");
        String str = tx4Var.f16559a;
        sb.append(str);
        sb.append("Job ID ");
        sb.append(i);
        String string = sb.toString();
        String str2 = f11086e;
        xc2VarM11246h.m11249c(str2, string);
        try {
            if (jobScheduler.schedule(jobInfoM7449a) == 0) {
                xc2.m11246h().m11253k(str2, "Unable to schedule work ID " + str);
                if (tx4Var.f16575q && tx4Var.f16576r == 1) {
                    tx4Var.f16575q = false;
                    xc2.m11246h().m11249c(str2, "Scheduling a non-expedited job (work ID " + str + ")");
                    m7715g(tx4Var, i);
                }
            }
        } catch (IllegalStateException e) {
            ArrayList arrayListM7710e = m7710e(this.f11087a, jobScheduler);
            int size = arrayListM7710e != null ? arrayListM7710e.size() : 0;
            Locale locale = Locale.getDefault();
            Integer numValueOf = Integer.valueOf(size);
            ix4 ix4Var = this.f11089c;
            String str3 = String.format(locale, "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", numValueOf, Integer.valueOf(ix4Var.f7591c.mo1177t().m10523e().size()), Integer.valueOf(ix4Var.f7590b.f8832c));
            xc2.m11246h().m11250d(str2, str3);
            IllegalStateException illegalStateException = new IllegalStateException(str3, e);
            ix4Var.f7590b.getClass();
            throw illegalStateException;
        } catch (Throwable th) {
            xc2.m11246h().m11251f(str2, "Unable to schedule " + tx4Var, th);
        }
    }
}
