package p000;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class nf1 implements h44 {

    /* JADX INFO: renamed from: a */
    public byte f11129a;

    /* JADX INFO: renamed from: b */
    public final ll3 f11130b;

    /* JADX INFO: renamed from: c */
    public final Inflater f11131c;

    /* JADX INFO: renamed from: d */
    public final iw1 f11132d;

    /* JADX INFO: renamed from: e */
    public final CRC32 f11133e;

    public nf1(InterfaceC0444at interfaceC0444at) {
        interfaceC0444at.getClass();
        ll3 ll3Var = new ll3(interfaceC0444at);
        this.f11130b = ll3Var;
        Inflater inflater = new Inflater(true);
        this.f11131c = inflater;
        this.f11132d = new iw1(ll3Var, inflater);
        this.f11133e = new CRC32();
    }

    /* JADX INFO: renamed from: b */
    public static void m7725b(int i, int i2, String str) throws IOException {
        if (i2 == i) {
            return;
        }
        StringBuilder sbM7641q = n32.m7641q(str, ": actual 0x");
        sbM7641q.append(o74.m7992m1(8, AbstractC2606oe.m8073a0(i2)));
        sbM7641q.append(" != expected 0x");
        sbM7641q.append(o74.m7992m1(8, AbstractC2606oe.m8073a0(i)));
        throw new IOException(sbM7641q.toString());
    }

    @Override // p000.h44
    /* JADX INFO: renamed from: c */
    public final ze4 mo4418c() {
        return this.f11130b.f10044a.mo4418c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f11132d.close();
    }

    /* JADX INFO: renamed from: i */
    public final void m7726i(C2714qs c2714qs, long j, long j2) {
        yv3 yv3Var = c2714qs.f14364a;
        yv3Var.getClass();
        while (true) {
            int i = yv3Var.f20043c;
            int i2 = yv3Var.f20042b;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            yv3Var = yv3Var.f20046f;
            yv3Var.getClass();
        }
        while (j2 > 0) {
            int i3 = (int) (((long) yv3Var.f20042b) + j);
            int iMin = (int) Math.min(yv3Var.f20043c - i3, j2);
            this.f11133e.update(yv3Var.f20041a, i3, iMin);
            j2 -= (long) iMin;
            yv3Var = yv3Var.f20046f;
            yv3Var.getClass();
            j = 0;
        }
    }

    @Override // p000.h44
    /* JADX INFO: renamed from: u */
    public final long mo4419u(long j, C2714qs c2714qs) throws IOException {
        nf1 nf1Var = this;
        c2714qs.getClass();
        if (j < 0) {
            C0522cg.m1951k(ba0.m1372k(j, "byteCount < 0: "));
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        byte b = nf1Var.f11129a;
        CRC32 crc32 = nf1Var.f11133e;
        ll3 ll3Var = nf1Var.f11130b;
        if (b == 0) {
            ll3Var.mo1223d(10L);
            C2714qs c2714qs2 = ll3Var.f10045b;
            byte bM9347z = c2714qs2.m9347z(3L);
            boolean z = ((bM9347z >> 1) & 1) == 1;
            if (z) {
                nf1Var.m7726i(c2714qs2, 0L, 10L);
            }
            m7725b(8075, ll3Var.readShort(), "ID1ID2");
            ll3Var.skip(8L);
            if (((bM9347z >> 2) & 1) == 1) {
                ll3Var.mo1223d(2L);
                if (z) {
                    m7726i(c2714qs2, 0L, 2L);
                }
                long jM9330V = c2714qs2.m9330V() & 65535;
                ll3Var.mo1223d(jM9330V);
                if (z) {
                    m7726i(c2714qs2, 0L, jM9330V);
                }
                ll3Var.skip(jM9330V);
            }
            if (((bM9347z >> 3) & 1) == 1) {
                long jM7265b = ll3Var.m7265b((byte) 0, 0L, Long.MAX_VALUE);
                if (jM7265b == -1) {
                    throw new EOFException();
                }
                if (z) {
                    m7726i(c2714qs2, 0L, jM7265b + 1);
                }
                ll3Var.skip(jM7265b + 1);
            }
            if (((bM9347z >> 4) & 1) == 1) {
                long jM7265b2 = ll3Var.m7265b((byte) 0, 0L, Long.MAX_VALUE);
                if (jM7265b2 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    nf1Var = this;
                    nf1Var.m7726i(c2714qs2, 0L, jM7265b2 + 1);
                } else {
                    nf1Var = this;
                }
                ll3Var.skip(jM7265b2 + 1);
            } else {
                nf1Var = this;
            }
            if (z) {
                m7725b(ll3Var.m7268p(), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            nf1Var.f11129a = (byte) 1;
        }
        if (nf1Var.f11129a == 1) {
            long j2 = c2714qs.f14365b;
            long jMo4419u = nf1Var.f11132d.mo4419u(j, c2714qs);
            if (jMo4419u != -1) {
                nf1Var.m7726i(c2714qs, j2, jMo4419u);
                return jMo4419u;
            }
            nf1Var.f11129a = (byte) 2;
        }
        if (nf1Var.f11129a == 2) {
            m7725b(ll3Var.m7266i(), (int) crc32.getValue(), "CRC");
            m7725b(ll3Var.m7266i(), (int) nf1Var.f11131c.getBytesWritten(), "ISIZE");
            nf1Var.f11129a = (byte) 3;
            if (!ll3Var.mo1224e()) {
                gu0.m4318i("gzip finished without exhausting source");
                return 0L;
            }
        }
        return -1L;
    }
}
