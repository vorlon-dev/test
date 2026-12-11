package p000;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mb4 {

    /* JADX INFO: renamed from: b */
    public static final String f10468b = xc2.m11247j("SystemJobInfoConverter");

    /* JADX INFO: renamed from: a */
    public final ComponentName f10469a;

    public mb4(Context context) {
        this.f10469a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final JobInfo m7449a(tx4 tx4Var, int i) {
        int i2;
        l70 l70Var = tx4Var.f16568j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", tx4Var.f16559a);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", tx4Var.f16578t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", tx4Var.m10199c());
        JobInfo.Builder builder = new JobInfo.Builder(i, this.f10469a);
        boolean z = l70Var.f9706b;
        Set<k70> set = l70Var.f9712h;
        JobInfo.Builder requiresCharging = builder.setRequiresCharging(z);
        boolean z2 = l70Var.f9707c;
        JobInfo.Builder extras = requiresCharging.setRequiresDeviceIdle(z2).setExtras(persistableBundle);
        int i3 = l70Var.f9705a;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 30 || i3 != 6) {
            int iM1357C = ba0.m1357C(i3);
            if (iM1357C == 0) {
                i2 = 0;
            } else if (iM1357C == 1) {
                i2 = 1;
            } else if (iM1357C != 2) {
                i2 = 3;
                if (iM1357C != 3) {
                    i2 = 4;
                    if (iM1357C != 4 || i4 < 26) {
                        xc2.m11246h().m11249c(f10468b, "API version too low. Cannot convert network type value ".concat(n32.m7645u(i3)));
                        i2 = 1;
                    }
                }
            } else {
                i2 = 2;
            }
            extras.setRequiredNetworkType(i2);
        } else {
            extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
        if (!z2) {
            extras.setBackoffCriteria(tx4Var.f16571m, tx4Var.f16570l == 2 ? 0 : 1);
        }
        long jMax = Math.max(tx4Var.m10197a() - System.currentTimeMillis(), 0L);
        if (i4 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!tx4Var.f16575q) {
            extras.setImportantWhileForeground(true);
        }
        if (!set.isEmpty()) {
            for (k70 k70Var : set) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(k70Var.f8987a, k70Var.f8988b ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(l70Var.f9710f);
            extras.setTriggerContentMaxDelay(l70Var.f9711g);
        }
        extras.setPersisted(false);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 26) {
            extras.setRequiresBatteryNotLow(l70Var.f9708d);
            extras.setRequiresStorageNotLow(l70Var.f9709e);
        }
        Object[] objArr = tx4Var.f16569k > 0;
        boolean z3 = jMax > 0;
        if (i5 >= 31 && tx4Var.f16575q && objArr == false && !z3) {
            extras.setExpedited(true);
        }
        return extras.build();
    }
}
