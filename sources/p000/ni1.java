package p000;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ni1 implements Closeable {

    /* JADX INFO: renamed from: a */
    public final kl3 f11170a;

    /* JADX INFO: renamed from: b */
    public final C2714qs f11171b;

    /* JADX INFO: renamed from: c */
    public final ih1 f11172c;

    /* JADX INFO: renamed from: d */
    public int f11173d;

    /* JADX INFO: renamed from: e */
    public boolean f11174e;

    public ni1(kl3 kl3Var) {
        this.f11170a = kl3Var;
        C2714qs c2714qs = new C2714qs();
        this.f11171b = c2714qs;
        this.f11172c = new ih1(c2714qs);
        this.f11173d = 16384;
    }

    /* JADX INFO: renamed from: b */
    public final void m7735b(int i, int i2, byte b, byte b2) {
        Logger logger = oi1.f11844a;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(li1.m7242a(false, i, i2, b, b2));
        }
        int i3 = this.f11173d;
        if (i2 > i3) {
            Locale locale = Locale.US;
            C0522cg.m1952l(n32.m7628d(i3, i2, "FRAME_SIZE_ERROR length > ", ": "));
            return;
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            Locale locale2 = Locale.US;
            C0522cg.m1952l(n32.m7629e(i, "reserved bit set: "));
            return;
        }
        kl3 kl3Var = this.f11170a;
        kl3Var.writeByte((i2 >>> 16) & 255);
        kl3Var.writeByte((i2 >>> 8) & 255);
        kl3Var.writeByte(i2 & 255);
        kl3Var.writeByte(b & 255);
        kl3Var.writeByte(b2 & 255);
        kl3Var.writeInt(i & Integer.MAX_VALUE);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f11174e = true;
        this.f11170a.close();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0058  */
    /* JADX INFO: renamed from: i */
    public final void m7736i(int i, List list, boolean z) throws IOException {
        int length;
        int length2;
        if (this.f11174e) {
            gu0.m4318i("closed");
            return;
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            dg1 dg1Var = (dg1) list.get(i2);
            C1545hu c1545huMo3223q = dg1Var.f3658a.mo3223q();
            C1545hu c1545hu = dg1Var.f3659b;
            Integer num = (Integer) jh1.f8455c.get(c1545huMo3223q);
            if (num != null) {
                int iIntValue = num.intValue();
                length2 = iIntValue + 1;
                if (length2 < 2 || length2 > 7) {
                    length = length2;
                    length2 = -1;
                } else {
                    dg1[] dg1VarArr = jh1.f8454b;
                    if (dg1VarArr[iIntValue].f3659b.equals(c1545hu)) {
                        length = length2;
                    } else if (dg1VarArr[length2].f3659b.equals(c1545hu)) {
                        length2 = iIntValue + 2;
                        length = length2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                }
            } else {
                length = -1;
                length2 = -1;
            }
            ih1 ih1Var = this.f11172c;
            if (length2 == -1) {
                int i3 = ih1Var.f7213d + 1;
                while (true) {
                    dg1[] dg1VarArr2 = ih1Var.f7211b;
                    if (i3 >= dg1VarArr2.length) {
                        break;
                    }
                    if (dg1VarArr2[i3].f3658a.equals(c1545huMo3223q)) {
                        if (ih1Var.f7211b[i3].f3659b.equals(c1545hu)) {
                            length2 = (i3 - ih1Var.f7213d) + jh1.f8454b.length;
                            break;
                        } else if (length == -1) {
                            length = (i3 - ih1Var.f7213d) + jh1.f8454b.length;
                        }
                    }
                    i3++;
                }
            }
            if (length2 != -1) {
                ih1Var.m4940c(length2, 127, 128);
            } else if (length == -1) {
                ih1Var.f7210a.m9337c0(64);
                ih1Var.m4939b(c1545huMo3223q);
                ih1Var.m4939b(c1545hu);
                ih1Var.m4938a(dg1Var);
            } else {
                C1545hu c1545hu2 = jh1.f8453a;
                c1545huMo3223q.getClass();
                c1545hu2.getClass();
                if (!c1545huMo3223q.mo3219l(0, c1545hu2, c1545hu2.mo3213d()) || dg1.f3657h.equals(c1545huMo3223q)) {
                    ih1Var.m4940c(length, 63, 64);
                    ih1Var.m4939b(c1545hu);
                    ih1Var.m4938a(dg1Var);
                } else {
                    ih1Var.m4940c(length, 15, 0);
                    ih1Var.m4939b(c1545hu);
                }
            }
        }
        C2714qs c2714qs = this.f11171b;
        long j = c2714qs.f14365b;
        int iMin = (int) Math.min(this.f11173d, j);
        long j2 = iMin;
        byte b = j == j2 ? (byte) 4 : (byte) 0;
        if (z) {
            b = (byte) (b | 1);
        }
        m7735b(i, iMin, (byte) 1, b);
        kl3 kl3Var = this.f11170a;
        kl3Var.mo3071v(j2, c2714qs);
        if (j > j2) {
            long j3 = j - j2;
            while (j3 > 0) {
                int iMin2 = (int) Math.min(this.f11173d, j3);
                long j4 = iMin2;
                j3 -= j4;
                m7735b(i, iMin2, (byte) 9, j3 == 0 ? (byte) 4 : (byte) 0);
                kl3Var.mo3071v(j4, c2714qs);
            }
        }
    }
}
