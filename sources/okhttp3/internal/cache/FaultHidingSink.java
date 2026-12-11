package okhttp3.internal.cache;

import java.io.IOException;
import p000.C2714qs;
import p000.g61;
import p000.n91;
import p000.x34;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class FaultHidingSink extends g61 {

    /* JADX INFO: renamed from: b */
    public final n91 f12261b;

    /* JADX INFO: renamed from: c */
    public boolean f12262c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaultHidingSink(x34 x34Var, n91 n91Var) {
        super(x34Var);
        x34Var.getClass();
        this.f12261b = n91Var;
    }

    @Override // p000.g61, p000.x34, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            super.close();
        } catch (IOException e) {
            this.f12262c = true;
            this.f12261b.invoke(e);
        }
    }

    @Override // p000.g61, p000.x34, java.io.Flushable
    public final void flush() {
        if (this.f12262c) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.f12262c = true;
            this.f12261b.invoke(e);
        }
    }

    @Override // p000.g61, p000.x34
    /* JADX INFO: renamed from: v */
    public final void mo3071v(long j, C2714qs c2714qs) {
        if (this.f12262c) {
            c2714qs.skip(j);
            return;
        }
        try {
            this.f5651a.mo3071v(j, c2714qs);
        } catch (IOException e) {
            this.f12262c = true;
            this.f12261b.invoke(e);
        }
    }
}
