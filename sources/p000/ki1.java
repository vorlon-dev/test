package p000;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ki1 implements h44 {

    /* JADX INFO: renamed from: a */
    public final ll3 f9250a;

    /* JADX INFO: renamed from: b */
    public int f9251b;

    /* JADX INFO: renamed from: c */
    public byte f9252c;

    /* JADX INFO: renamed from: d */
    public int f9253d;

    /* JADX INFO: renamed from: e */
    public int f9254e;

    /* JADX INFO: renamed from: f */
    public short f9255f;

    public ki1(ll3 ll3Var) {
        this.f9250a = ll3Var;
    }

    @Override // p000.h44
    /* JADX INFO: renamed from: c */
    public final ze4 mo4418c() {
        return this.f9250a.f10044a.mo4418c();
    }

    @Override // p000.h44
    /* JADX INFO: renamed from: u */
    public final long mo4419u(long j, C2714qs c2714qs) throws IOException {
        int i;
        int i2;
        do {
            int i3 = this.f9254e;
            ll3 ll3Var = this.f9250a;
            if (i3 == 0) {
                ll3Var.skip(this.f9255f);
                this.f9255f = (short) 0;
                if ((this.f9252c & 4) == 0) {
                    i = this.f9253d;
                    int iM8142a = oi1.m8142a(ll3Var);
                    this.f9254e = iM8142a;
                    this.f9251b = iM8142a;
                    byte b = (byte) (ll3Var.readByte() & 255);
                    this.f9252c = (byte) (ll3Var.readByte() & 255);
                    Logger logger = oi1.f11844a;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(li1.m7242a(true, this.f9253d, this.f9251b, b, this.f9252c));
                    }
                    i2 = ll3Var.readInt() & Integer.MAX_VALUE;
                    this.f9253d = i2;
                    if (b != 9) {
                        oi1.m8144c("%s != TYPE_CONTINUATION", Byte.valueOf(b));
                        throw null;
                    }
                }
            } else {
                long jMo4419u = ll3Var.mo4419u(Math.min(j, i3), c2714qs);
                if (jMo4419u != -1) {
                    this.f9254e -= (int) jMo4419u;
                    return jMo4419u;
                }
            }
            return -1L;
        } while (i2 == i);
        oi1.m8144c("TYPE_CONTINUATION streamId changed", new Object[0]);
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
