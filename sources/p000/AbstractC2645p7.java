package p000;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.C0434a;
import androidx.work.impl.background.systemalarm.SystemAlarmService;

/* JADX INFO: renamed from: p7 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2645p7 {

    /* JADX INFO: renamed from: a */
    public static final String f13194a = xc2.m11247j("Alarms");

    /* JADX INFO: renamed from: a */
    public static void m8758a(Context context, gx4 gx4Var, int i) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        String str = C0434a.f1004e;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        C0434a.m1185c(intent, gx4Var);
        PendingIntent service = PendingIntent.getService(context, i, intent, 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        xc2.m11246h().m11249c(f13194a, "Cancelling existing alarm with (workSpecId, systemId) (" + gx4Var + ", " + i + ")");
        alarmManager.cancel(service);
    }

    /* JADX INFO: renamed from: b */
    public static void m8759b(Context context, WorkDatabase workDatabase, gx4 gx4Var, long j) {
        lb4 lb4VarMo1174q = workDatabase.mo1174q();
        jb4 jb4VarM7122d = lb4VarMo1174q.m7122d(gx4Var);
        if (jb4VarM7122d != null) {
            int i = jb4VarM7122d.f8325c;
            m8758a(context, gx4Var, i);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            String str = C0434a.f1004e;
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_DELAY_MET");
            C0434a.m1185c(intent, gx4Var);
            PendingIntent service = PendingIntent.getService(context, i, intent, 201326592);
            if (alarmManager != null) {
                AbstractC2594o7.m7967a(alarmManager, 0, j, service);
                return;
            }
            return;
        }
        Object objM1620l = workDatabase.m1620l(new CallableC3044ye(new kl5(workDatabase), 3));
        objM1620l.getClass();
        int iIntValue = ((Number) objM1620l).intValue();
        lb4VarMo1174q.m7125j(new jb4(gx4Var.f6232a, gx4Var.f6233b, iIntValue));
        AlarmManager alarmManager2 = (AlarmManager) context.getSystemService("alarm");
        String str2 = C0434a.f1004e;
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_DELAY_MET");
        C0434a.m1185c(intent2, gx4Var);
        PendingIntent service2 = PendingIntent.getService(context, iIntValue, intent2, 201326592);
        if (alarmManager2 != null) {
            AbstractC2594o7.m7967a(alarmManager2, 0, j, service2);
        }
    }
}
