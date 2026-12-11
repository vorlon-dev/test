package p000;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.common.C0104C;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class r51 implements Runnable {

    /* JADX INFO: renamed from: e */
    public static final String f14587e = xc2.m11247j("ForceStopRunnable");

    /* JADX INFO: renamed from: f */
    public static final long f14588f = 315360000000L;

    /* JADX INFO: renamed from: a */
    public final Context f14589a;

    /* JADX INFO: renamed from: b */
    public final ix4 f14590b;

    /* JADX INFO: renamed from: c */
    public final kd1 f14591c;

    /* JADX INFO: renamed from: d */
    public int f14592d = 0;

    public r51(Context context, ix4 ix4Var) {
        this.f14589a = context.getApplicationContext();
        this.f14590b = ix4Var;
        this.f14591c = ix4Var.f7595g;
    }

    /* JADX INFO: renamed from: c */
    public static void m9451c(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i = Build.VERSION.SDK_INT >= 31 ? 167772160 : C0104C.BUFFER_FLAG_FIRST_SAMPLE;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i);
        long jCurrentTimeMillis = System.currentTimeMillis() + f14588f;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, broadcast);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0213  */
    /* JADX WARN: Code duplicated, block: B:108:0x022f  */
    /* JADX WARN: Code duplicated, block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final void m9452a() {
        boolean z;
        boolean z2;
        kd1 kd1Var = this.f14591c;
        String str = nb4.f11086e;
        Context context = this.f14589a;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        ArrayList<JobInfo> arrayListM7710e = nb4.m7710e(context, jobScheduler);
        ix4 ix4Var = this.f14590b;
        lb4 lb4VarMo1174q = ix4Var.f7591c.mo1174q();
        lb4VarMo1174q.getClass();
        fr3 fr3VarM3858o = fr3.m3858o(0, "SELECT DISTINCT work_spec_id FROM SystemIdInfo");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) lb4VarMo1174q.f9770b;
        workDatabase_Impl.m1615b();
        Cursor cursorM1619k = workDatabase_Impl.m1619k(fr3VarM3858o);
        try {
            ArrayList arrayList = new ArrayList(cursorM1619k.getCount());
            while (true) {
                String string = null;
                if (!cursorM1619k.moveToNext()) {
                    break;
                }
                if (!cursorM1619k.isNull(0)) {
                    string = cursorM1619k.getString(0);
                }
                arrayList.add(string);
            }
            cursorM1619k.close();
            fr3VarM3858o.m3866p();
            HashSet hashSet = new HashSet(arrayListM7710e != null ? arrayListM7710e.size() : 0);
            if (arrayListM7710e != null && !arrayListM7710e.isEmpty()) {
                for (JobInfo jobInfo : arrayListM7710e) {
                    gx4 gx4VarM7711f = nb4.m7711f(jobInfo);
                    if (gx4VarM7711f != null) {
                        hashSet.add(gx4VarM7711f.f6232a);
                    } else {
                        nb4.m7709b(jobScheduler, jobInfo.getId());
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                z = true;
                if (it.hasNext()) {
                    if (!hashSet.contains((String) it.next())) {
                        xc2.m11246h().m11249c(nb4.f11086e, "Reconciling jobs");
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            if (z2) {
                WorkDatabase workDatabase = ix4Var.f7591c;
                workDatabase.m1616c();
                try {
                    ux4 ux4VarMo1177t = workDatabase.mo1177t();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ux4VarMo1177t.m10528j(-1L, (String) it2.next());
                    }
                    workDatabase.m1621m();
                    workDatabase.m1618j();
                } catch (Throwable th) {
                    workDatabase.m1618j();
                    throw th;
                }
            }
            WorkDatabase workDatabase2 = ix4Var.f7591c;
            ux4 ux4VarMo1177t2 = workDatabase2.mo1177t();
            lx4 lx4VarMo1176s = workDatabase2.mo1176s();
            workDatabase2.m1616c();
            try {
                ArrayList<tx4> arrayListM10522d = ux4VarMo1177t2.m10522d();
                boolean zIsEmpty = arrayListM10522d.isEmpty();
                if (!zIsEmpty) {
                    for (tx4 tx4Var : arrayListM10522d) {
                        ux4VarMo1177t2.m10531m(1, tx4Var.f16559a);
                        ux4VarMo1177t2.m10528j(-1L, tx4Var.f16559a);
                    }
                }
                WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) lx4VarMo1176s.f10255b;
                workDatabase_Impl2.m1615b();
                kb4 kb4Var = (kb4) lx4VarMo1176s.f10257d;
                j91 j91VarM9714a = kb4Var.m9714a();
                workDatabase_Impl2.m1616c();
                try {
                    j91VarM9714a.m6365b();
                    workDatabase_Impl2.m1621m();
                    workDatabase_Impl2.m1618j();
                    kb4Var.m9715c(j91VarM9714a);
                    workDatabase2.m1621m();
                    workDatabase2.m1618j();
                    if (zIsEmpty && !z2) {
                        z = false;
                    }
                    Long lM9820j = ((WorkDatabase) ix4Var.f7595g.f9110b).mo1173p().m9820j("reschedule_needed");
                    String str2 = f14587e;
                    if (lM9820j != null && lM9820j.longValue() == 1) {
                        xc2.m11246h().m11249c(str2, "Rescheduling Workers.");
                        ix4Var.m5796e();
                        kd1 kd1Var2 = ix4Var.f7595g;
                        kd1Var2.getClass();
                        ((WorkDatabase) kd1Var2.f9110b).mo1173p().m9821k(new re3("reschedule_needed", 0L));
                        return;
                    }
                    try {
                        int i = Build.VERSION.SDK_INT;
                        int i2 = i >= 31 ? 570425344 : C0104C.BUFFER_FLAG_LAST_SAMPLE;
                        Intent intent = new Intent();
                        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
                        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i2);
                        if (i < 30) {
                            if (broadcast == null) {
                                m9451c(context);
                                xc2.m11246h().m11249c(str2, "Application was force-stopped, rescheduling.");
                                ix4Var.m5796e();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                kd1Var.getClass();
                                ((WorkDatabase) kd1Var.f9110b).mo1173p().m9821k(new re3("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis)));
                                return;
                            }
                            if (z) {
                                xc2.m11246h().m11249c(str2, "Found unfinished work, scheduling it.");
                                vt3.m10736a(ix4Var.f7590b, ix4Var.f7591c, ix4Var.f7593e);
                            }
                        }
                        if (broadcast != null) {
                            broadcast.cancel();
                        }
                        List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                        if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                            Long lM9820j2 = ((WorkDatabase) kd1Var.f9110b).mo1173p().m9820j("last_force_stop_ms");
                            long jLongValue = lM9820j2 != null ? lM9820j2.longValue() : 0L;
                            for (int i3 = 0; i3 < historicalProcessExitReasons.size(); i3++) {
                                ApplicationExitInfo applicationExitInfoM4310a = gu0.m4310a(historicalProcessExitReasons.get(i3));
                                if (applicationExitInfoM4310a.getReason() == 10 && applicationExitInfoM4310a.getTimestamp() >= jLongValue) {
                                    xc2.m11246h().m11249c(str2, "Application was force-stopped, rescheduling.");
                                    ix4Var.m5796e();
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    kd1Var.getClass();
                                    ((WorkDatabase) kd1Var.f9110b).mo1173p().m9821k(new re3("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis2)));
                                    return;
                                }
                            }
                        }
                        if (z) {
                            xc2.m11246h().m11249c(str2, "Found unfinished work, scheduling it.");
                            vt3.m10736a(ix4Var.f7590b, ix4Var.f7591c, ix4Var.f7593e);
                        }
                    } catch (IllegalArgumentException e) {
                        e = e;
                        if (xc2.m11246h().f18893b <= 5) {
                            Log.w(str2, "Ignoring exception", e);
                        }
                    } catch (SecurityException e2) {
                        e = e2;
                        if (xc2.m11246h().f18893b <= 5) {
                            Log.w(str2, "Ignoring exception", e);
                        }
                    }
                } catch (Throwable th2) {
                    workDatabase_Impl2.m1618j();
                    kb4Var.m9715c(j91VarM9714a);
                    throw th2;
                }
            } catch (Throwable th3) {
                workDatabase2.m1618j();
                throw th3;
            }
        } catch (Throwable th4) {
            cursorM1619k.close();
            fr3VarM3858o.m3866p();
            throw th4;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m9453b() {
        k04 k04Var = this.f14590b.f7590b;
        k04Var.getClass();
        boolean zIsEmpty = TextUtils.isEmpty(null);
        String str = f14587e;
        if (zIsEmpty) {
            xc2.m11246h().m11249c(str, "The default process name was not specified.");
            return true;
        }
        boolean zM6762a = kg3.m6762a(this.f14589a, k04Var);
        xc2.m11246h().m11249c(str, "Is default app process = " + zM6762a);
        return zM6762a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = f14587e;
        ix4 ix4Var = this.f14590b;
        try {
            if (!m9453b()) {
                ix4Var.m5795d();
                return;
            }
            while (true) {
                try {
                    u30.m10252J(this.f14589a);
                    xc2.m11246h().m11249c(str, "Performing cleanup operations.");
                    try {
                        m9452a();
                        ix4Var.m5795d();
                        return;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteTableLockedException e) {
                        int i = this.f14592d + 1;
                        this.f14592d = i;
                        if (i >= 3) {
                            xc2.m11246h().m11251f(str, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e);
                            IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e);
                            ix4Var.f7590b.getClass();
                            throw illegalStateException;
                        }
                        long j = ((long) i) * 300;
                        String str2 = "Retrying after " + j;
                        if (xc2.m11246h().f18893b <= 3) {
                            Log.d(str, str2, e);
                        }
                        try {
                            Thread.sleep(((long) this.f14592d) * 300);
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (SQLiteException e2) {
                    xc2.m11246h().m11250d(str, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e2);
                    ix4Var.f7590b.getClass();
                    throw illegalStateException2;
                }
            }
        } catch (Throwable th) {
            ix4Var.m5795d();
            throw th;
        }
    }
}
