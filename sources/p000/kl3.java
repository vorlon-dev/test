package p000;

import android.support.v4.media.session.PlaybackStateCompat;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kl3 implements InterfaceC3105zs {

    /* JADX INFO: renamed from: a */
    public final x34 f9332a;

    /* JADX INFO: renamed from: b */
    public final C2714qs f9333b;

    /* JADX INFO: renamed from: c */
    public boolean f9334c;

    public kl3(x34 x34Var) {
        x34Var.getClass();
        this.f9332a = x34Var;
        this.f9333b = new C2714qs();
    }

    @Override // p000.InterfaceC3105zs
    /* JADX INFO: renamed from: K */
    public final InterfaceC3105zs mo6857K(long j) {
        if (this.f9334c) {
            C0522cg.m1953m("closed");
            return null;
        }
        this.f9333b.m9339e0(j);
        m6859b();
        return this;
    }

    @Override // p000.InterfaceC3105zs
    /* JADX INFO: renamed from: a */
    public final C2714qs mo6858a() {
        return this.f9333b;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC3105zs m6859b() {
        if (this.f9334c) {
            C0522cg.m1953m("closed");
            return null;
        }
        C2714qs c2714qs = this.f9333b;
        long jM9345o = c2714qs.m9345o();
        if (jM9345o > 0) {
            this.f9332a.mo3071v(jM9345o, c2714qs);
        }
        return this;
    }

    @Override // p000.x34
    /* JADX INFO: renamed from: c */
    public final ze4 mo3070c() {
        return this.f9332a.mo3070c();
    }

    @Override // p000.x34, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        x34 x34Var = this.f9332a;
        if (this.f9334c) {
            return;
        }
        C2714qs c2714qs = this.f9333b;
        long j = c2714qs.f14365b;
        if (j > 0) {
            x34Var.mo3071v(j, c2714qs);
        }
        th = null;
        try {
            x34Var.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.f9334c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // p000.InterfaceC3105zs
    /* JADX INFO: renamed from: f */
    public final InterfaceC3105zs mo6860f() {
        if (this.f9334c) {
            C0522cg.m1953m("closed");
            return null;
        }
        C2714qs c2714qs = this.f9333b;
        long j = c2714qs.f14365b;
        if (j > 0) {
            this.f9332a.mo3071v(j, c2714qs);
        }
        return this;
    }

    @Override // p000.InterfaceC3105zs, p000.x34, java.io.Flushable
    public final void flush() {
        if (this.f9334c) {
            C0522cg.m1953m("closed");
            return;
        }
        C2714qs c2714qs = this.f9333b;
        long j = c2714qs.f14365b;
        x34 x34Var = this.f9332a;
        if (j > 0) {
            x34Var.mo3071v(j, c2714qs);
        }
        x34Var.flush();
    }

    @Override // p000.InterfaceC3105zs
    /* JADX INFO: renamed from: h */
    public final long mo6861h(h44 h44Var) {
        h44Var.getClass();
        long j = 0;
        while (true) {
            long jMo4419u = h44Var.mo4419u(PlaybackStateCompat.ACTION_PLAY_FROM_URI, this.f9333b);
            if (jMo4419u == -1) {
                return j;
            }
            j += jMo4419u;
            m6859b();
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f9334c;
    }

    @Override // p000.InterfaceC3105zs
    /* JADX INFO: renamed from: m */
    public final InterfaceC3105zs mo6862m(String str) {
        str.getClass();
        if (this.f9334c) {
            C0522cg.m1953m("closed");
            return null;
        }
        this.f9333b.m9342h0(str);
        m6859b();
        return this;
    }

    public final String toString() {
        return "buffer(" + this.f9332a + ')';
    }

    @Override // p000.x34
    /* JADX INFO: renamed from: v */
    public final void mo3071v(long j, C2714qs c2714qs) {
        c2714qs.getClass();
        if (this.f9334c) {
            C0522cg.m1953m("closed");
        } else {
            this.f9333b.mo3071v(j, c2714qs);
            m6859b();
        }
    }

    @Override // p000.InterfaceC3105zs
    /* JADX INFO: renamed from: w */
    public final InterfaceC3105zs mo6863w(C1545hu c1545hu) {
        c1545hu.getClass();
        if (this.f9334c) {
            C0522cg.m1953m("closed");
            return null;
        }
        this.f9333b.m9336b0(c1545hu);
        m6859b();
        return this;
    }

    @Override // p000.InterfaceC3105zs
    public final InterfaceC3105zs write(byte[] bArr) {
        bArr.getClass();
        if (this.f9334c) {
            C0522cg.m1953m("closed");
            return null;
        }
        this.f9333b.write(bArr, 0, bArr.length);
        m6859b();
        return this;
    }

    @Override // p000.InterfaceC3105zs
    public final InterfaceC3105zs writeByte(int i) {
        if (this.f9334c) {
            C0522cg.m1953m("closed");
            return null;
        }
        this.f9333b.m9337c0(i);
        m6859b();
        return this;
    }

    @Override // p000.InterfaceC3105zs
    public final InterfaceC3105zs writeInt(int i) {
        if (this.f9334c) {
            C0522cg.m1953m("closed");
            return null;
        }
        this.f9333b.m12284writeInt(i);
        m6859b();
        return this;
    }

    @Override // p000.InterfaceC3105zs
    public final InterfaceC3105zs writeShort(int i) {
        if (this.f9334c) {
            C0522cg.m1953m("closed");
            return null;
        }
        this.f9333b.m9340f0(i);
        m6859b();
        return this;
    }

    @Override // p000.InterfaceC3105zs
    /* JADX INFO: renamed from: y */
    public final InterfaceC3105zs mo6864y(long j) {
        if (this.f9334c) {
            C0522cg.m1953m("closed");
            return null;
        }
        this.f9333b.m9338d0(j);
        m6859b();
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (!this.f9334c) {
            int iWrite = this.f9333b.write(byteBuffer);
            m6859b();
            return iWrite;
        }
        C0522cg.m1953m("closed");
        return 0;
    }
}
