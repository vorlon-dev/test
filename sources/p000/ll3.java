package p000;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ll3 implements InterfaceC0444at {

    /* JADX INFO: renamed from: a */
    public final h44 f10044a;

    /* JADX INFO: renamed from: b */
    public final C2714qs f10045b;

    /* JADX INFO: renamed from: c */
    public boolean f10046c;

    public ll3(h44 h44Var) {
        h44Var.getClass();
        this.f10044a = h44Var;
        this.f10045b = new C2714qs();
    }

    @Override // p000.InterfaceC0444at
    /* JADX INFO: renamed from: A */
    public final C1545hu mo1218A(long j) {
        mo1223d(j);
        return this.f10045b.mo1218A(j);
    }

    @Override // p000.InterfaceC0444at
    /* JADX INFO: renamed from: E */
    public final void mo1219E(long j, C2714qs c2714qs) throws EOFException {
        C2714qs c2714qs2 = this.f10045b;
        try {
            mo1223d(j);
            c2714qs2.mo1219E(j, c2714qs);
        } catch (EOFException e) {
            c2714qs.mo6861h(c2714qs2);
            throw e;
        }
    }

    @Override // p000.InterfaceC0444at
    /* JADX INFO: renamed from: I */
    public final String mo1220I(Charset charset) {
        charset.getClass();
        h44 h44Var = this.f10044a;
        C2714qs c2714qs = this.f10045b;
        c2714qs.mo6861h(h44Var);
        return c2714qs.m9331W(c2714qs.f14365b, charset);
    }

    @Override // p000.InterfaceC0444at
    /* JADX INFO: renamed from: P */
    public final int mo1221P(x63 x63Var) {
        C2714qs c2714qs;
        x63Var.getClass();
        if (this.f10046c) {
            C0522cg.m1953m("closed");
            return 0;
        }
        do {
            c2714qs = this.f10045b;
            int iM1302c = AbstractC0453b.m1302c(c2714qs, x63Var, true);
            if (iM1302c != -2) {
                if (iM1302c == -1) {
                    break;
                }
                c2714qs.skip(x63Var.f18741a[iM1302c].mo3213d());
                return iM1302c;
            }
        } while (this.f10044a.mo4419u(PlaybackStateCompat.ACTION_PLAY_FROM_URI, c2714qs) != -1);
        return -1;
    }

    @Override // p000.InterfaceC0444at
    /* JADX INFO: renamed from: R */
    public final long mo1222R() {
        C2714qs c2714qs;
        mo1223d(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            boolean zRequest = request(i2);
            c2714qs = this.f10045b;
            if (!zRequest) {
                break;
            }
            byte bM9347z = c2714qs.m9347z(i);
            if ((bM9347z < 48 || bM9347z > 57) && ((bM9347z < 97 || bM9347z > 102) && (bM9347z < 65 || bM9347z > 70))) {
                if (i != 0) {
                    break;
                }
                AbstractC2606oe.m8084g(16);
                String string = Integer.toString(bM9347z, 16);
                string.getClass();
                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
            }
            i = i2;
        }
        return c2714qs.mo1222R();
    }

    /* JADX INFO: renamed from: b */
    public final long m7265b(byte b, long j, long j2) {
        if (this.f10046c) {
            C0522cg.m1953m("closed");
            return 0L;
        }
        if (0 > j2) {
            C0522cg.m1951k(ba0.m1372k(j2, "fromIndex=0 toIndex="));
            return 0L;
        }
        long jMax = 0;
        while (jMax < j2) {
            C2714qs c2714qs = this.f10045b;
            byte b2 = b;
            long j3 = j2;
            long jM9325L = c2714qs.m9325L(b2, jMax, j3);
            if (jM9325L != -1) {
                return jM9325L;
            }
            long j4 = c2714qs.f14365b;
            if (j4 >= j3 || this.f10044a.mo4419u(PlaybackStateCompat.ACTION_PLAY_FROM_URI, c2714qs) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    @Override // p000.h44
    /* JADX INFO: renamed from: c */
    public final ze4 mo4418c() {
        return this.f10044a.mo4418c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.f10046c) {
            return;
        }
        this.f10046c = true;
        this.f10044a.close();
        this.f10045b.m9343i();
    }

    @Override // p000.InterfaceC0444at
    /* JADX INFO: renamed from: d */
    public final void mo1223d(long j) {
        if (!request(j)) {
            throw new EOFException();
        }
    }

    @Override // p000.InterfaceC0444at
    /* JADX INFO: renamed from: e */
    public final boolean mo1224e() {
        if (this.f10046c) {
            C0522cg.m1953m("closed");
            return false;
        }
        C2714qs c2714qs = this.f10045b;
        return c2714qs.mo1224e() && this.f10044a.mo4419u(PlaybackStateCompat.ACTION_PLAY_FROM_URI, c2714qs) == -1;
    }

    /* JADX INFO: renamed from: i */
    public final int m7266i() {
        mo1223d(4L);
        return AbstractC2606oe.m8068W(this.f10045b.readInt());
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f10046c;
    }

    @Override // p000.InterfaceC0444at
    /* JADX INFO: renamed from: j */
    public final String mo1225j(long j) throws EOFException {
        if (j < 0) {
            C0522cg.m1951k(ba0.m1372k(j, "limit < 0: "));
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jM7265b = m7265b((byte) 10, 0L, j2);
        C2714qs c2714qs = this.f10045b;
        if (jM7265b != -1) {
            return AbstractC0453b.m1301b(jM7265b, c2714qs);
        }
        if (j2 < Long.MAX_VALUE && request(j2) && c2714qs.m9347z(j2 - 1) == 13 && request(j2 + 1) && c2714qs.m9347z(j2) == 10) {
            return AbstractC0453b.m1301b(j2, c2714qs);
        }
        C2714qs c2714qs2 = new C2714qs();
        c2714qs.m9346p(c2714qs2, 0L, Math.min(32L, c2714qs.f14365b));
        throw new EOFException("\\n not found: limit=" + Math.min(c2714qs.f14365b, j) + " content=" + c2714qs2.mo1218A(c2714qs2.f14365b).mo3214e() + (char) 8230);
    }

    @Override // p000.InterfaceC0444at
    /* JADX INFO: renamed from: n */
    public final long mo1226n(C1545hu c1545hu) {
        c1545hu.getClass();
        long jMax = 0;
        if (this.f10046c) {
            C0522cg.m1953m("closed");
            return 0L;
        }
        while (true) {
            C2714qs c2714qs = this.f10045b;
            long jM9326Q = c2714qs.m9326Q(c1545hu, jMax);
            if (jM9326Q != -1) {
                return jM9326Q;
            }
            long j = c2714qs.f14365b;
            if (this.f10044a.mo4419u(PlaybackStateCompat.ACTION_PLAY_FROM_URI, c2714qs) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j);
        }
    }

    /* JADX INFO: renamed from: o */
    public final long m7267o() throws EOFException {
        mo1223d(8L);
        long j = this.f10045b.readLong();
        return ((j & 255) << 56) | (((-72057594037927936L) & j) >>> 56) | ((71776119061217280L & j) >>> 40) | ((280375465082880L & j) >>> 24) | ((1095216660480L & j) >>> 8) | ((4278190080L & j) << 8) | ((16711680 & j) << 24) | ((65280 & j) << 40);
    }

    /* JADX INFO: renamed from: p */
    public final short m7268p() {
        mo1223d(2L);
        return this.f10045b.m9330V();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        C2714qs c2714qs = this.f10045b;
        if (c2714qs.f14365b == 0 && this.f10044a.mo4419u(PlaybackStateCompat.ACTION_PLAY_FROM_URI, c2714qs) == -1) {
            return -1;
        }
        return c2714qs.read(byteBuffer);
    }

    @Override // p000.InterfaceC0444at
    public final byte readByte() {
        mo1223d(1L);
        return this.f10045b.readByte();
    }

    @Override // p000.InterfaceC0444at
    public final void readFully(byte[] bArr) throws EOFException {
        C2714qs c2714qs = this.f10045b;
        bArr.getClass();
        try {
            mo1223d(bArr.length);
            c2714qs.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                long j = c2714qs.f14365b;
                if (j <= 0) {
                    throw e;
                }
                int i2 = c2714qs.read(bArr, i, (int) j);
                if (i2 == -1) {
                    a73.m199j();
                    return;
                }
                i += i2;
            }
        }
    }

    @Override // p000.InterfaceC0444at
    public final int readInt() {
        mo1223d(4L);
        return this.f10045b.readInt();
    }

    @Override // p000.InterfaceC0444at
    public final long readLong() {
        mo1223d(8L);
        return this.f10045b.readLong();
    }

    @Override // p000.InterfaceC0444at
    public final short readShort() {
        mo1223d(2L);
        return this.f10045b.readShort();
    }

    public final boolean request(long j) {
        C2714qs c2714qs;
        if (j < 0) {
            C0522cg.m1951k(ba0.m1372k(j, "byteCount < 0: "));
            return false;
        }
        if (this.f10046c) {
            C0522cg.m1953m("closed");
            return false;
        }
        do {
            c2714qs = this.f10045b;
            if (c2714qs.f14365b >= j) {
                return true;
            }
        } while (this.f10044a.mo4419u(PlaybackStateCompat.ACTION_PLAY_FROM_URI, c2714qs) != -1);
        return false;
    }

    @Override // p000.InterfaceC0444at
    public final void skip(long j) {
        if (this.f10046c) {
            C0522cg.m1953m("closed");
            return;
        }
        while (j > 0) {
            C2714qs c2714qs = this.f10045b;
            if (c2714qs.f14365b == 0 && this.f10044a.mo4419u(PlaybackStateCompat.ACTION_PLAY_FROM_URI, c2714qs) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, c2714qs.f14365b);
            c2714qs.skip(jMin);
            j -= jMin;
        }
    }

    @Override // p000.InterfaceC0444at
    /* JADX INFO: renamed from: t */
    public final String mo1227t() {
        return mo1225j(Long.MAX_VALUE);
    }

    public final String toString() {
        return "buffer(" + this.f10044a + ')';
    }

    @Override // p000.h44
    /* JADX INFO: renamed from: u */
    public final long mo4419u(long j, C2714qs c2714qs) {
        c2714qs.getClass();
        if (j < 0) {
            C0522cg.m1951k(ba0.m1372k(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.f10046c) {
            C0522cg.m1953m("closed");
            return 0L;
        }
        C2714qs c2714qs2 = this.f10045b;
        if (c2714qs2.f14365b == 0) {
            if (j == 0) {
                return 0L;
            }
            if (this.f10044a.mo4419u(PlaybackStateCompat.ACTION_PLAY_FROM_URI, c2714qs2) == -1) {
                return -1L;
            }
        }
        return c2714qs2.mo4419u(Math.min(j, c2714qs2.f14365b), c2714qs);
    }

    /* JADX INFO: renamed from: z */
    public final String m7269z(long j) {
        mo1223d(j);
        return this.f10045b.m9331W(j, C2542my.f10865b);
    }
}
