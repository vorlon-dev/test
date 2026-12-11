package p000;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class no3 extends xl2 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f11288c = 1;

    /* JADX INFO: renamed from: d */
    public final Context f11289d;

    public no3(Context context) {
        super(9, 10);
        this.f11289d = context;
    }

    @Override // p000.xl2
    /* JADX INFO: renamed from: a */
    public final void mo7806a(a91 a91Var) {
        int i = this.f11288c;
        Context context = this.f11289d;
        switch (i) {
            case 0:
                if (this.f19050b >= 10) {
                    a91Var.m225L(new Object[]{"reschedule_needed", 1});
                    return;
                } else {
                    context.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                    return;
                }
            default:
                a91Var.f158a.execSQL("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
                if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                    long j = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
                    long j2 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
                    a91Var.m230b();
                    try {
                        a91Var.m225L(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j)});
                        a91Var.m225L(new Object[]{"reschedule_needed", Long.valueOf(j2)});
                        sharedPreferences.edit().clear().apply();
                        a91Var.m229U();
                        a91Var.m233p();
                    } catch (Throwable th) {
                        a91Var.m233p();
                        throw th;
                    }
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
                if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                    int i2 = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                    int i3 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                    a91Var.m230b();
                    try {
                        a91Var.m225L(new Object[]{"next_job_scheduler_id", Integer.valueOf(i2)});
                        a91Var.m225L(new Object[]{"next_alarm_manager_id", Integer.valueOf(i3)});
                        sharedPreferences2.edit().clear().apply();
                        a91Var.m229U();
                        return;
                    } finally {
                        a91Var.m233p();
                    }
                }
                return;
        }
    }

    public no3(Context context, int i, int i2) {
        super(i, i2);
        this.f11289d = context;
    }
}
