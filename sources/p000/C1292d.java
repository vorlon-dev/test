package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: d */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1292d extends CancellationException {

    /* JADX INFO: renamed from: a */
    public final transient y21 f3339a;

    public C1292d(y21 y21Var) {
        super("Flow was aborted, no more elements needed");
        this.f3339a = y21Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
