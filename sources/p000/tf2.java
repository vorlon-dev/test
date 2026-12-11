package p000;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class tf2 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ eg2 f16070a;

    public tf2(eg2 eg2Var) {
        this.f16070a = eg2Var;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Logger logger = eg2.f4310d0;
        Level level = Level.SEVERE;
        StringBuilder sb = new StringBuilder("[");
        eg2 eg2Var = this.f16070a;
        sb.append(eg2Var.f4344a);
        sb.append("] Uncaught exception in the SynchronizationContext. Panic!");
        logger.log(level, sb.toString(), th);
        if (eg2Var.f4372z) {
            return;
        }
        eg2Var.f4372z = true;
        eg2Var.m3393q(true);
        eg2Var.m3397v(false);
        sf2 sf2Var = new sf2(th);
        eg2Var.f4371y = sf2Var;
        eg2Var.f4322E.m2001h(sf2Var);
        eg2Var.f4334Q.m1456i(null);
        eg2Var.f4332O.mo4751q(4, "PANIC! Entering TRANSIENT_FAILURE");
        eg2Var.f4364r.m187b(x60.f18735c);
    }
}
