package okhttp3;

import io.ktor.sse.ServerSentEventKt;
import java.io.Closeable;
import p000.C1331du;
import p000.C1545hu;
import p000.C2714qs;
import p000.ba0;
import p000.h44;
import p000.w63;
import p000.x63;
import p000.ze4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class MultipartReader implements Closeable {
    public static final Companion Companion = new Companion();

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Part implements Closeable {
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class PartSource implements h44 {
        @Override // p000.h44
        /* JADX INFO: renamed from: c */
        public final ze4 mo4418c() {
            return null;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw null;
        }

        @Override // p000.h44
        /* JADX INFO: renamed from: u */
        public final long mo4419u(long j, C2714qs c2714qs) {
            c2714qs.getClass();
            if (j >= 0) {
                throw null;
            }
            throw new IllegalArgumentException(ba0.m1372k(j, "byteCount < 0: ").toString());
        }
    }

    static {
        w63 w63Var = x63.Companion;
        C1545hu.Companion.getClass();
        C1545hu[] c1545huArr = {C1331du.m3192c(ServerSentEventKt.END_OF_LINE), C1331du.m3192c("--"), C1331du.m3192c(ServerSentEventKt.SPACE), C1331du.m3192c("\t")};
        w63Var.getClass();
        w63.m10845b(c1545huArr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
