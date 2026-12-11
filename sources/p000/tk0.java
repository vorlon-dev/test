package p000;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.C0434a;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tk0 implements zw4 {

    /* JADX INFO: renamed from: B */
    public static final String f16153B = xc2.m11247j("DelayMetCommandHandler");

    /* JADX INFO: renamed from: A */
    public final p54 f16154A;

    /* JADX INFO: renamed from: a */
    public final Context f16155a;

    /* JADX INFO: renamed from: b */
    public final int f16156b;

    /* JADX INFO: renamed from: c */
    public final gx4 f16157c;

    /* JADX INFO: renamed from: d */
    public final eb4 f16158d;

    /* JADX INFO: renamed from: e */
    public final jf4 f16159e;

    /* JADX INFO: renamed from: f */
    public final Object f16160f;

    /* JADX INFO: renamed from: v */
    public int f16161v;

    /* JADX INFO: renamed from: w */
    public final ExecutorC2514ma f16162w;

    /* JADX INFO: renamed from: x */
    public final rf1 f16163x;

    /* JADX INFO: renamed from: y */
    public PowerManager.WakeLock f16164y;

    /* JADX INFO: renamed from: z */
    public boolean f16165z;

    public tk0(Context context, int i, eb4 eb4Var, p54 p54Var) {
        this.f16155a = context;
        this.f16156b = i;
        this.f16158d = eb4Var;
        this.f16157c = p54Var.f13170a;
        this.f16154A = p54Var;
        by3 by3Var = eb4Var.f4225e.f7598j;
        jf4 jf4Var = eb4Var.f4222b;
        this.f16162w = (ExecutorC2514ma) jf4Var.f8403b;
        this.f16163x = (rf1) jf4Var.f8405d;
        this.f16159e = new jf4(by3Var, this);
        this.f16165z = false;
        this.f16161v = 0;
        this.f16160f = new Object();
    }

    /* JADX INFO: renamed from: a */
    public static void m10062a(tk0 tk0Var) {
        int i = tk0Var.f16156b;
        rf1 rf1Var = tk0Var.f16163x;
        Context context = tk0Var.f16155a;
        eb4 eb4Var = tk0Var.f16158d;
        gx4 gx4Var = tk0Var.f16157c;
        String str = gx4Var.f6232a;
        int i2 = tk0Var.f16161v;
        String str2 = f16153B;
        if (i2 >= 2) {
            xc2.m11246h().m11249c(str2, "Already stopped work for " + str);
            return;
        }
        tk0Var.f16161v = 2;
        xc2.m11246h().m11249c(str2, "Stopping work for WorkSpec " + str);
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        C0434a.m1185c(intent, gx4Var);
        rf1Var.execute(new RunnableC0517cc(eb4Var, i, 3, intent));
        if (!eb4Var.f4224d.m7195c(str)) {
            xc2.m11246h().m11249c(str2, "Processor does not have WorkSpec " + str + ". No need to reschedule");
            return;
        }
        xc2.m11246h().m11249c(str2, "WorkSpec " + str + " needs to be rescheduled");
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_SCHEDULE_WORK");
        C0434a.m1185c(intent2, gx4Var);
        rf1Var.execute(new RunnableC0517cc(eb4Var, i, 3, intent2));
    }

    @Override // p000.zw4
    /* JADX INFO: renamed from: b */
    public final void mo1187b(ArrayList arrayList) {
        this.f16162w.execute(new sk0(this, 0));
    }

    /* JADX INFO: renamed from: c */
    public final void m10063c() {
        synchronized (this.f16160f) {
            try {
                this.f16159e.m6485n();
                this.f16158d.f4223c.m11805a(this.f16157c);
                PowerManager.WakeLock wakeLock = this.f16164y;
                if (wakeLock != null && wakeLock.isHeld()) {
                    xc2.m11246h().m11249c(f16153B, "Releasing wakelock " + this.f16164y + "for WorkSpec " + this.f16157c);
                    this.f16164y.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m10064d() {
        String str = this.f16157c.f6232a;
        StringBuilder sbM7641q = n32.m7641q(str, " (");
        sbM7641q.append(this.f16156b);
        sbM7641q.append(")");
        this.f16164y = tt4.m10130a(this.f16155a, sbM7641q.toString());
        xc2 xc2VarM11246h = xc2.m11246h();
        String str2 = "Acquiring wakelock " + this.f16164y + "for WorkSpec " + str;
        String str3 = f16153B;
        xc2VarM11246h.m11249c(str3, str2);
        this.f16164y.acquire();
        tx4 tx4VarM10526h = this.f16158d.f4225e.f7591c.mo1177t().m10526h(str);
        if (tx4VarM10526h == null) {
            this.f16162w.execute(new sk0(this, 0));
            return;
        }
        boolean zM10198b = tx4VarM10526h.m10198b();
        this.f16165z = zM10198b;
        if (zM10198b) {
            this.f16159e.m6484l(Collections.singletonList(tx4VarM10526h));
            return;
        }
        xc2.m11246h().m11249c(str3, "No constraints for " + str);
        mo1188e(Collections.singletonList(tx4VarM10526h));
    }

    @Override // p000.zw4
    /* JADX INFO: renamed from: e */
    public final void mo1188e(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC2606oe.m8047B((tx4) it.next()).equals(this.f16157c)) {
                this.f16162w.execute(new sk0(this, 1));
                return;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m10065f(boolean z) {
        xc2 xc2VarM11246h = xc2.m11246h();
        StringBuilder sb = new StringBuilder("onExecuted ");
        gx4 gx4Var = this.f16157c;
        sb.append(gx4Var);
        sb.append(", ");
        sb.append(z);
        xc2VarM11246h.m11249c(f16153B, sb.toString());
        m10063c();
        int i = this.f16156b;
        eb4 eb4Var = this.f16158d;
        rf1 rf1Var = this.f16163x;
        Context context = this.f16155a;
        if (z) {
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            C0434a.m1185c(intent, gx4Var);
            rf1Var.execute(new RunnableC0517cc(eb4Var, i, 3, intent));
        }
        if (this.f16165z) {
            Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            rf1Var.execute(new RunnableC0517cc(eb4Var, i, 3, intent2));
        }
    }
}
