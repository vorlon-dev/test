package p000;

import android.net.Uri;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class d76 implements j66 {

    /* JADX INFO: renamed from: a */
    public boolean f3500a;

    static {
        new AtomicInteger();
    }

    @Override // p000.j66
    /* JADX INFO: renamed from: d */
    public final Object mo2925d(lb4 lb4Var) throws IOException {
        if (this.f3500a) {
            if (((ir1) lb4Var.f9771c).isEmpty()) {
                return ((g76) lb4Var.f9770b).mo4066c((Uri) lb4Var.f9773e);
            }
            throw new b10("Short circuit would skip transforms.");
        }
        Closeable closeableM11687T = ym4.m11687T(lb4Var);
        try {
            if (!(closeableM11687T instanceof t66)) {
                throw new IOException("Not convertible and fallback to pipe is disabled.");
            }
            File fileZza = ((t66) closeableM11687T).zza();
            if (closeableM11687T != null) {
                closeableM11687T.close();
            }
            return fileZza;
        } catch (Throwable th) {
            if (closeableM11687T != null) {
                try {
                    closeableM11687T.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
