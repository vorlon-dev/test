package p000;

import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.MessageLite;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ok2 implements t81 {

    /* JADX INFO: renamed from: B */
    public long f11889B;

    /* JADX INFO: renamed from: a */
    public final AbstractC2724r f11890a;

    /* JADX INFO: renamed from: c */
    public s23 f11892c;

    /* JADX INFO: renamed from: w */
    public final jg1 f11897w;

    /* JADX INFO: renamed from: x */
    public final h64 f11898x;

    /* JADX INFO: renamed from: y */
    public boolean f11899y;

    /* JADX INFO: renamed from: z */
    public int f11900z;

    /* JADX INFO: renamed from: b */
    public int f11891b = -1;

    /* JADX INFO: renamed from: d */
    public v00 f11893d = v00.f17387b;

    /* JADX INFO: renamed from: e */
    public boolean f11894e = true;

    /* JADX INFO: renamed from: f */
    public final nk2 f11895f = new nk2(this);

    /* JADX INFO: renamed from: v */
    public final ByteBuffer f11896v = ByteBuffer.allocate(5);

    /* JADX INFO: renamed from: A */
    public int f11888A = -1;

    public ok2(AbstractC2724r abstractC2724r, jg1 jg1Var, h64 h64Var) {
        this.f11890a = abstractC2724r;
        this.f11897w = jg1Var;
        this.f11898x = h64Var;
    }

    /* JADX INFO: renamed from: h */
    public static int m8152h(hh3 hh3Var, OutputStream outputStream) throws IOException {
        MessageLite messageLite = hh3Var.f6616a;
        if (messageLite != null) {
            int serializedSize = messageLite.getSerializedSize();
            hh3Var.f6616a.writeTo(outputStream);
            hh3Var.f6616a = null;
            return serializedSize;
        }
        ByteArrayInputStream byteArrayInputStream = hh3Var.f6618c;
        if (byteArrayInputStream == null) {
            return 0;
        }
        ExtensionRegistryLite extensionRegistryLite = jh3.f8456a;
        jd1.m6448t(outputStream, "outputStream cannot be null!");
        byte[] bArr = new byte[8192];
        long j = 0;
        while (true) {
            int i = byteArrayInputStream.read(bArr);
            if (i == -1) {
                int i2 = (int) j;
                hh3Var.f6618c = null;
                return i2;
            }
            outputStream.write(bArr, 0, i);
            j += (long) i;
        }
    }

    @Override // p000.t81
    /* JADX INFO: renamed from: a */
    public final void mo8153a(int i) {
        jd1.m6401A(this.f11891b == -1, "max size already set");
        this.f11891b = i;
    }

    @Override // p000.t81
    /* JADX INFO: renamed from: b */
    public final t81 mo8154b(boolean z) {
        this.f11894e = z;
        return this;
    }

    @Override // p000.t81
    /* JADX INFO: renamed from: c */
    public final t81 mo8155c(v00 v00Var) {
        this.f11893d = v00Var;
        return this;
    }

    @Override // p000.t81
    public final void close() {
        if (this.f11899y) {
            return;
        }
        this.f11899y = true;
        s23 s23Var = this.f11892c;
        if (s23Var != null && s23Var.f15142c == 0) {
            this.f11892c = null;
        }
        s23 s23Var2 = this.f11892c;
        this.f11892c = null;
        this.f11890a.m9433n(s23Var2, true, true, this.f11900z);
        this.f11900z = 0;
    }

    @Override // p000.t81
    /* JADX INFO: renamed from: d */
    public final void mo8156d(hh3 hh3Var) {
        if (this.f11899y) {
            C0522cg.m1953m("Framer already closed");
            return;
        }
        this.f11900z++;
        int i = this.f11888A + 1;
        this.f11888A = i;
        this.f11889B = 0L;
        h64 h64Var = this.f11898x;
        nz1[] nz1VarArr = h64Var.f6392a;
        nz1[] nz1VarArr2 = h64Var.f6392a;
        int i2 = 0;
        for (nz1 nz1Var : nz1VarArr) {
            nz1Var.mo7416B(i);
        }
        boolean z = this.f11894e && this.f11893d != v00.f17387b;
        try {
            int iAvailable = hh3Var.available();
            int iM8160i = (iAvailable == 0 || !z) ? m8160i(hh3Var, iAvailable) : m8158f(hh3Var);
            if (iAvailable != -1 && iM8160i != iAvailable) {
                throw j64.f8226n.m6334h(n32.m7628d(iM8160i, iAvailable, "Message length inaccurate ", " != ")).m6330a();
            }
            long j = iM8160i;
            for (nz1 nz1Var2 : nz1VarArr2) {
                nz1Var2.mo7418D(j);
            }
            long j2 = this.f11889B;
            for (nz1 nz1Var3 : nz1VarArr2) {
                nz1Var3.mo3154E(j2);
            }
            int i3 = this.f11888A;
            long j3 = this.f11889B;
            nz1[] nz1VarArr3 = h64Var.f6392a;
            int length = nz1VarArr3.length;
            while (i2 < length) {
                long j4 = j3;
                long j5 = j;
                nz1VarArr3[i2].mo7417C(i3, j4, j5);
                i2++;
                j = j5;
                j3 = j4;
            }
        } catch (IOException e) {
            throw j64.f8226n.m6334h("Failed to frame message").m6333g(e).m6330a();
        } catch (m64 e2) {
            throw e2;
        } catch (RuntimeException e3) {
            throw j64.f8226n.m6334h("Failed to frame message").m6333g(e3).m6330a();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m8157e(mk2 mk2Var, boolean z) {
        ArrayList arrayList = mk2Var.f10666a;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((s23) it.next()).f15142c;
        }
        int i2 = this.f11891b;
        if (i2 >= 0 && i > i2) {
            j64 j64Var = j64.f8223k;
            Locale locale = Locale.US;
            throw j64Var.m6334h("message too large " + i + " > " + i2).m6330a();
        }
        ByteBuffer byteBuffer = this.f11896v;
        byteBuffer.clear();
        byteBuffer.put(z ? (byte) 1 : (byte) 0).putInt(i);
        this.f11897w.getClass();
        s23 s23VarM6494g = jg1.m6494g(5);
        s23VarM6494g.m9729a(byteBuffer.array(), 0, byteBuffer.position());
        if (i == 0) {
            this.f11892c = s23VarM6494g;
            return;
        }
        int i3 = this.f11900z - 1;
        AbstractC2724r abstractC2724r = this.f11890a;
        abstractC2724r.m9433n(s23VarM6494g, false, false, i3);
        this.f11900z = 1;
        for (int i4 = 0; i4 < arrayList.size() - 1; i4++) {
            abstractC2724r.m9433n((s23) arrayList.get(i4), false, false, 0);
        }
        this.f11892c = (s23) arrayList.get(arrayList.size() - 1);
        this.f11889B = i;
    }

    /* JADX INFO: renamed from: f */
    public final int m8158f(hh3 hh3Var) throws IOException {
        OutputStream gZIPOutputStream;
        mk2 mk2Var = new mk2(this);
        switch (this.f11893d.f17388a) {
            case 0:
                gZIPOutputStream = mk2Var;
                break;
            default:
                gZIPOutputStream = new GZIPOutputStream(mk2Var);
                break;
        }
        try {
            int iM8152h = m8152h(hh3Var, gZIPOutputStream);
            gZIPOutputStream.close();
            int i = this.f11891b;
            if (i < 0 || iM8152h <= i) {
                m8157e(mk2Var, true);
                return iM8152h;
            }
            j64 j64Var = j64.f8223k;
            Locale locale = Locale.US;
            throw j64Var.m6334h("message too large " + iM8152h + " > " + i).m6330a();
        } catch (Throwable th) {
            gZIPOutputStream.close();
            throw th;
        }
    }

    @Override // p000.t81
    public final void flush() {
        s23 s23Var = this.f11892c;
        if (s23Var == null || s23Var.f15142c <= 0) {
            return;
        }
        this.f11892c = null;
        this.f11890a.m9433n(s23Var, false, true, this.f11900z);
        this.f11900z = 0;
    }

    /* JADX INFO: renamed from: g */
    public final void m8159g(byte[] bArr, int i, int i2) {
        while (i2 > 0) {
            s23 s23Var = this.f11892c;
            if (s23Var != null && s23Var.f15141b == 0) {
                this.f11892c = null;
                this.f11890a.m9433n(s23Var, false, false, this.f11900z);
                this.f11900z = 0;
            }
            if (this.f11892c == null) {
                this.f11897w.getClass();
                this.f11892c = jg1.m6494g(i2);
            }
            int iMin = Math.min(i2, this.f11892c.f15141b);
            this.f11892c.m9729a(bArr, i, iMin);
            i += iMin;
            i2 -= iMin;
        }
    }

    /* JADX INFO: renamed from: i */
    public final int m8160i(hh3 hh3Var, int i) throws IOException {
        if (i == -1) {
            mk2 mk2Var = new mk2(this);
            int iM8152h = m8152h(hh3Var, mk2Var);
            m8157e(mk2Var, false);
            return iM8152h;
        }
        this.f11889B = i;
        int i2 = this.f11891b;
        if (i2 >= 0 && i > i2) {
            j64 j64Var = j64.f8223k;
            Locale locale = Locale.US;
            throw j64Var.m6334h("message too large " + i + " > " + i2).m6330a();
        }
        ByteBuffer byteBuffer = this.f11896v;
        byteBuffer.clear();
        byteBuffer.put((byte) 0).putInt(i);
        if (this.f11892c == null) {
            int iPosition = byteBuffer.position() + i;
            this.f11897w.getClass();
            this.f11892c = jg1.m6494g(iPosition);
        }
        m8159g(byteBuffer.array(), 0, byteBuffer.position());
        return m8152h(hh3Var, this.f11895f);
    }

    @Override // p000.t81
    public final boolean isClosed() {
        return this.f11899y;
    }
}
