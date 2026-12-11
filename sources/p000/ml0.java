package p000;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ml0 implements ql0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10680a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ pl0 f10681b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Runnable f10682c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f10683d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f10684e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ TimeUnit f10685f;

    public /* synthetic */ ml0(pl0 pl0Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, int i) {
        this.f10680a = i;
        this.f10681b = pl0Var;
        this.f10682c = runnable;
        this.f10683d = j;
        this.f10684e = j2;
        this.f10685f = timeUnit;
    }

    @Override // p000.ql0
    /* JADX INFO: renamed from: b */
    public final ScheduledFuture mo6855b(r55 r55Var) {
        int i = this.f10680a;
        Runnable runnable = this.f10682c;
        pl0 pl0Var = this.f10681b;
        switch (i) {
            case 0:
                return pl0Var.f13520b.scheduleAtFixedRate(new nl0(pl0Var, runnable, r55Var, 0), this.f10683d, this.f10684e, this.f10685f);
            default:
                return pl0Var.f13520b.scheduleWithFixedDelay(new nl0(pl0Var, runnable, r55Var, 2), this.f10683d, this.f10684e, this.f10685f);
        }
    }
}
