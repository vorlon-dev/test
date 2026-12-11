package io.ktor.utils.p007io;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import p000.AbstractC3062yw;
import p000.n91;
import p000.oa1;
import p000.x90;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CloseToken {
    private final Throwable origin;

    public CloseToken(Throwable th) {
        this.origin = th;
    }

    public static /* synthetic */ Throwable wrapCause$default(CloseToken closeToken, n91 n91Var, int i, Object obj) {
        if ((i & 1) != 0) {
            n91Var = C20931.INSTANCE;
        }
        return closeToken.wrapCause(n91Var);
    }

    public final Unit throwOrNull(n91 n91Var) throws Throwable {
        n91Var.getClass();
        Throwable thWrapCause = wrapCause(n91Var);
        if (thWrapCause == null) {
            return null;
        }
        throw thWrapCause;
    }

    public final Throwable wrapCause(n91 n91Var) {
        n91Var.getClass();
        Object obj = this.origin;
        if (obj == null) {
            return null;
        }
        if (obj instanceof x90) {
            return ((x90) obj).createCopy();
        }
        return obj instanceof CancellationException ? AbstractC3062yw.m11772a(((CancellationException) obj).getMessage(), this.origin) : (Throwable) n91Var.invoke(obj);
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.CloseToken$wrapCause$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public /* synthetic */ class C20931 extends oa1 implements n91 {
        public static final C20931 INSTANCE = new C20931();

        public C20931() {
            super(1, ClosedByteChannelException.class, "<init>", "<init>(Ljava/lang/Throwable;)V", 0);
        }

        @Override // p000.n91
        public final ClosedByteChannelException invoke(Throwable th) {
            return new ClosedByteChannelException(th);
        }
    }
}
