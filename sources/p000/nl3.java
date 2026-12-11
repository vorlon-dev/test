package p000;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class nl3 implements i44 {

    /* JADX INFO: renamed from: a */
    public final vk3 f11259a;

    /* JADX INFO: renamed from: b */
    public boolean f11260b;

    /* JADX INFO: renamed from: c */
    public final C2757rs f11261c;

    public nl3(vk3 vk3Var) {
        vk3Var.getClass();
        this.f11259a = vk3Var;
        this.f11261c = new C2757rs();
    }

    @Override // p000.i44
    /* JADX INFO: renamed from: D */
    public final int mo4806D(byte[] bArr, int i, int i2) {
        bArr.getClass();
        nz1.m7906e(bArr.length, i, i2);
        C2757rs c2757rs = this.f11261c;
        if (c2757rs.f14975c == 0 && this.f11259a.readAtMostTo(c2757rs, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return c2757rs.mo4806D(bArr, i, ((int) Math.min(i2 - i, c2757rs.f14975c)) + i);
    }

    @Override // p000.i44
    /* JADX INFO: renamed from: J */
    public final void mo4807J(uk3 uk3Var, long j) throws EOFException {
        C2757rs c2757rs = this.f11261c;
        uk3Var.getClass();
        try {
            mo4809d(j);
            c2757rs.mo4807J(uk3Var, j);
        } catch (EOFException e) {
            uk3Var.write(c2757rs, c2757rs.f14975c);
            throw e;
        }
    }

    @Override // p000.i44
    /* JADX INFO: renamed from: a */
    public final C2757rs mo4808a() {
        return this.f11261c;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        if (this.f11260b) {
            return;
        }
        this.f11260b = true;
        this.f11259a.close();
        C2757rs c2757rs = this.f11261c;
        c2757rs.skip(c2757rs.f14975c);
    }

    @Override // p000.i44
    /* JADX INFO: renamed from: d */
    public final void mo4809d(long j) throws EOFException {
        if (!request(j)) {
            throw new EOFException(n32.m7631g(j, "Source doesn't contain required number of bytes (", ")."));
        }
    }

    @Override // p000.i44
    /* JADX INFO: renamed from: e */
    public final boolean mo4810e() {
        if (this.f11260b) {
            C0522cg.m1953m("Source is closed.");
            return false;
        }
        C2757rs c2757rs = this.f11261c;
        return c2757rs.mo4810e() && this.f11259a.readAtMostTo(c2757rs, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
    }

    @Override // p000.i44
    /* JADX INFO: renamed from: k */
    public final long mo4811k(uk3 uk3Var) {
        C2757rs c2757rs;
        uk3Var.getClass();
        long j = 0;
        while (true) {
            vk3 vk3Var = this.f11259a;
            c2757rs = this.f11261c;
            if (vk3Var.readAtMostTo(c2757rs, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                break;
            }
            long jM9638b = c2757rs.m9638b();
            if (jM9638b > 0) {
                j += jM9638b;
                uk3Var.write(c2757rs, jM9638b);
            }
        }
        long j2 = c2757rs.f14975c;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        uk3Var.write(c2757rs, j2);
        return j3;
    }

    @Override // p000.i44
    public final nl3 peek() {
        if (!this.f11260b) {
            return new nl3(new ga3(this));
        }
        C0522cg.m1953m("Source is closed.");
        return null;
    }

    @Override // p000.vk3
    public final long readAtMostTo(C2757rs c2757rs, long j) {
        c2757rs.getClass();
        if (this.f11260b) {
            C0522cg.m1953m("Source is closed.");
            return 0L;
        }
        if (j < 0) {
            C0522cg.m1951k(ba0.m1372k(j, "byteCount: "));
            return 0L;
        }
        C2757rs c2757rs2 = this.f11261c;
        if (c2757rs2.f14975c == 0 && this.f11259a.readAtMostTo(c2757rs2, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1L;
        }
        return c2757rs2.readAtMostTo(c2757rs, Math.min(j, c2757rs2.f14975c));
    }

    @Override // p000.i44
    public final byte readByte() throws EOFException {
        mo4809d(1L);
        return this.f11261c.readByte();
    }

    @Override // p000.i44
    public final int readInt() throws EOFException {
        mo4809d(4L);
        return this.f11261c.readInt();
    }

    @Override // p000.i44
    public final long readLong() throws EOFException {
        mo4809d(8L);
        return this.f11261c.readLong();
    }

    @Override // p000.i44
    public final short readShort() throws EOFException {
        mo4809d(2L);
        return this.f11261c.readShort();
    }

    @Override // p000.i44
    public final boolean request(long j) {
        C2757rs c2757rs;
        if (this.f11260b) {
            C0522cg.m1953m("Source is closed.");
            return false;
        }
        if (j < 0) {
            C0522cg.m1951k(ba0.m1372k(j, "byteCount: "));
            return false;
        }
        do {
            c2757rs = this.f11261c;
            if (c2757rs.f14975c >= j) {
                return true;
            }
        } while (this.f11259a.readAtMostTo(c2757rs, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1);
        return false;
    }

    public final String toString() {
        return "buffered(" + this.f11259a + ')';
    }
}
