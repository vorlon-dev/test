package p000;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ml3 implements y34 {

    /* JADX INFO: renamed from: a */
    public final uk3 f10688a;

    /* JADX INFO: renamed from: b */
    public boolean f10689b;

    /* JADX INFO: renamed from: c */
    public final C2757rs f10690c = new C2757rs();

    public ml3(uk3 uk3Var) {
        this.f10688a = uk3Var;
    }

    @Override // p000.y34
    /* JADX INFO: renamed from: C */
    public final void mo7525C(short s) {
        if (this.f10689b) {
            C0522cg.m1953m("Sink is closed.");
        } else {
            this.f10690c.mo7525C(s);
            mo7529q();
        }
    }

    @Override // p000.y34
    /* JADX INFO: renamed from: F */
    public final void mo7526F(byte b) {
        if (this.f10689b) {
            C0522cg.m1953m("Sink is closed.");
        } else {
            this.f10690c.mo7526F(b);
            mo7529q();
        }
    }

    @Override // p000.y34
    /* JADX INFO: renamed from: M */
    public final void mo7527M(i44 i44Var, long j) throws EOFException {
        if (this.f10689b) {
            C0522cg.m1953m("Sink is closed.");
            return;
        }
        if (j < 0) {
            C0522cg.m1951k(ba0.m1372k(j, "byteCount: "));
            return;
        }
        long j2 = j;
        while (j2 > 0) {
            long atMostTo = i44Var.readAtMostTo(this.f10690c, j2);
            if (atMostTo == -1) {
                throw new EOFException(n32.m7635k(n32.m7640p(j, "Source exhausted before reading ", " bytes from it (number of bytes read: "), j - j2, ")."));
            }
            j2 -= atMostTo;
            mo7529q();
        }
    }

    @Override // p000.y34
    /* JADX INFO: renamed from: a */
    public final C2757rs mo7528a() {
        return this.f10690c;
    }

    @Override // p000.uk3, java.lang.AutoCloseable
    public final void close() throws Throwable {
        uk3 uk3Var = this.f10688a;
        if (this.f10689b) {
            return;
        }
        C2757rs c2757rs = this.f10690c;
        long j = c2757rs.f14975c;
        if (j > 0) {
            uk3Var.write(c2757rs, j);
        }
        th = null;
        try {
            uk3Var.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.f10689b = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // p000.uk3, java.io.Flushable
    public final void flush() {
        if (this.f10689b) {
            C0522cg.m1953m("Sink is closed.");
            return;
        }
        C2757rs c2757rs = this.f10690c;
        long j = c2757rs.f14975c;
        uk3 uk3Var = this.f10688a;
        if (j > 0) {
            uk3Var.write(c2757rs, j);
        }
        uk3Var.flush();
    }

    @Override // p000.y34
    /* JADX INFO: renamed from: q */
    public final void mo7529q() {
        if (this.f10689b) {
            C0522cg.m1953m("Sink is closed.");
            return;
        }
        C2757rs c2757rs = this.f10690c;
        long jM9638b = c2757rs.m9638b();
        if (jM9638b > 0) {
            this.f10688a.write(c2757rs, jM9638b);
        }
    }

    @Override // p000.y34
    /* JADX INFO: renamed from: r */
    public final long mo7530r(vk3 vk3Var) {
        vk3Var.getClass();
        long j = 0;
        if (this.f10689b) {
            C0522cg.m1953m("Sink is closed.");
            return 0L;
        }
        while (true) {
            long atMostTo = vk3Var.readAtMostTo(this.f10690c, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (atMostTo == -1) {
                return j;
            }
            j += atMostTo;
            mo7529q();
        }
    }

    public final String toString() {
        return "buffered(" + this.f10688a + ')';
    }

    @Override // p000.uk3
    public final void write(C2757rs c2757rs, long j) {
        c2757rs.getClass();
        if (this.f10689b) {
            C0522cg.m1953m("Sink is closed.");
        } else if (j < 0) {
            C0522cg.m1951k(ba0.m1372k(j, "byteCount: "));
        } else {
            this.f10690c.write(c2757rs, j);
            mo7529q();
        }
    }

    @Override // p000.y34
    public final void writeInt(int i) {
        if (this.f10689b) {
            C0522cg.m1953m("Sink is closed.");
        } else {
            this.f10690c.writeInt(i);
            mo7529q();
        }
    }

    @Override // p000.y34
    public final void writeLong(long j) {
        if (this.f10689b) {
            C0522cg.m1953m("Sink is closed.");
        } else {
            this.f10690c.writeLong(j);
            mo7529q();
        }
    }

    @Override // p000.y34
    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        if (!this.f10689b) {
            nz1.m7906e(bArr.length, i, i2);
            this.f10690c.write(bArr, i, i2);
            mo7529q();
            return;
        }
        C0522cg.m1953m("Sink is closed.");
    }
}
