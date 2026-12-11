package p000;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: gn */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1489gn {

    /* JADX INFO: renamed from: e */
    public static final Logger f6031e = Logger.getLogger(C1489gn.class.getName());

    /* JADX INFO: renamed from: a */
    public final ScheduledExecutorService f6032a;

    /* JADX INFO: renamed from: b */
    public final dd0 f6033b;

    /* JADX INFO: renamed from: c */
    public uu0 f6034c;

    /* JADX INFO: renamed from: d */
    public wx4 f6035d;

    public C1489gn(jc4 jc4Var, cg2 cg2Var, dd0 dd0Var) {
        this.f6032a = cg2Var;
        this.f6033b = dd0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m4236a(RunnableC0022af runnableC0022af) {
        this.f6033b.m3049f();
        if (this.f6034c == null) {
            this.f6034c = jc4.m6378w();
        }
        wx4 wx4Var = this.f6035d;
        if (wx4Var != null) {
            ya4 ya4Var = (ya4) wx4Var.f18595b;
            if (!ya4Var.f19559c && !ya4Var.f19558b) {
                return;
            }
        }
        long jM10439a = this.f6034c.m10439a();
        this.f6035d = this.f6033b.m3046c(runnableC0022af, jM10439a, TimeUnit.NANOSECONDS, this.f6032a);
        f6031e.log(Level.FINE, "Scheduling DNS resolution backoff for {0}ns", Long.valueOf(jM10439a));
    }
}
