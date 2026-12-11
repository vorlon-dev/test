package p000;

import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: renamed from: os */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2626os implements Closeable {

    /* JADX INFO: renamed from: a */
    public C2714qs f12876a;

    /* JADX INFO: renamed from: b */
    public boolean f12877b;

    /* JADX INFO: renamed from: c */
    public yv3 f12878c;

    /* JADX INFO: renamed from: e */
    public byte[] f12880e;

    /* JADX INFO: renamed from: d */
    public long f12879d = -1;

    /* JADX INFO: renamed from: f */
    public int f12881f = -1;

    /* JADX INFO: renamed from: v */
    public int f12882v = -1;

    /* JADX INFO: renamed from: b */
    public final void m8648b(long j) {
        C2714qs c2714qs = this.f12876a;
        if (c2714qs == null) {
            C0522cg.m1953m("not attached to a buffer");
            return;
        }
        if (!this.f12877b) {
            C0522cg.m1953m("resizeBuffer() only permitted for read/write buffers");
            return;
        }
        long j2 = c2714qs.f14365b;
        if (j <= j2) {
            if (j < 0) {
                C0522cg.m1951k(ba0.m1372k(j, "newSize < 0: "));
                return;
            }
            long j3 = j2 - j;
            while (j3 > 0) {
                yv3 yv3Var = c2714qs.f14364a;
                yv3Var.getClass();
                yv3 yv3Var2 = yv3Var.f20047g;
                yv3Var2.getClass();
                int i = yv3Var2.f20043c;
                long j4 = i - yv3Var2.f20042b;
                if (j4 > j3) {
                    yv3Var2.f20043c = i - ((int) j3);
                    break;
                } else {
                    c2714qs.f14364a = yv3Var2.m11762a();
                    bw3.m1665a(yv3Var2);
                    j3 -= j4;
                }
            }
            this.f12878c = null;
            this.f12879d = j;
            this.f12880e = null;
            this.f12881f = -1;
            this.f12882v = -1;
        } else if (j > j2) {
            long j5 = j - j2;
            int i2 = 1;
            boolean z = true;
            for (long j6 = 0; j5 > j6; j6 = 0) {
                yv3 yv3VarM9335a0 = c2714qs.m9335a0(i2);
                int iMin = (int) Math.min(j5, 8192 - yv3VarM9335a0.f20043c);
                int i3 = yv3VarM9335a0.f20043c + iMin;
                yv3VarM9335a0.f20043c = i3;
                j5 -= (long) iMin;
                if (z) {
                    this.f12878c = yv3VarM9335a0;
                    this.f12879d = j2;
                    this.f12880e = yv3VarM9335a0.f20041a;
                    this.f12881f = i3 - iMin;
                    this.f12882v = i3;
                    z = false;
                }
                i2 = 1;
            }
        }
        c2714qs.f14365b = j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f12876a == null) {
            C0522cg.m1953m("not attached to a buffer");
            return;
        }
        this.f12876a = null;
        this.f12878c = null;
        this.f12879d = -1L;
        this.f12880e = null;
        this.f12881f = -1;
        this.f12882v = -1;
    }

    /* JADX INFO: renamed from: i */
    public final int m8649i(long j) {
        C2714qs c2714qs = this.f12876a;
        if (c2714qs == null) {
            C0522cg.m1953m("not attached to a buffer");
            return 0;
        }
        if (j >= -1) {
            long j2 = c2714qs.f14365b;
            if (j <= j2) {
                if (j == -1 || j == j2) {
                    this.f12878c = null;
                    this.f12879d = j;
                    this.f12880e = null;
                    this.f12881f = -1;
                    this.f12882v = -1;
                    return -1;
                }
                yv3 yv3Var = c2714qs.f14364a;
                yv3 yv3Var2 = this.f12878c;
                long j3 = 0;
                if (yv3Var2 != null) {
                    long j4 = this.f12879d - ((long) (this.f12881f - yv3Var2.f20042b));
                    if (j4 > j) {
                        yv3Var2 = yv3Var;
                        yv3Var = yv3Var2;
                        j2 = j4;
                    } else {
                        j3 = j4;
                    }
                } else {
                    yv3Var2 = yv3Var;
                }
                if (j2 - j > j - j3) {
                    while (true) {
                        yv3Var2.getClass();
                        long j5 = ((long) (yv3Var2.f20043c - yv3Var2.f20042b)) + j3;
                        if (j < j5) {
                            break;
                        }
                        yv3Var2 = yv3Var2.f20046f;
                        j3 = j5;
                    }
                } else {
                    while (j2 > j) {
                        yv3Var.getClass();
                        yv3Var = yv3Var.f20047g;
                        yv3Var.getClass();
                        j2 -= (long) (yv3Var.f20043c - yv3Var.f20042b);
                    }
                    yv3Var2 = yv3Var;
                    j3 = j2;
                }
                if (this.f12877b) {
                    yv3Var2.getClass();
                    if (yv3Var2.f20044d) {
                        byte[] bArr = yv3Var2.f20041a;
                        yv3 yv3Var3 = new yv3(Arrays.copyOf(bArr, bArr.length), yv3Var2.f20042b, yv3Var2.f20043c, false, true);
                        if (c2714qs.f14364a == yv3Var2) {
                            c2714qs.f14364a = yv3Var3;
                        }
                        yv3Var2.m11763b(yv3Var3);
                        yv3 yv3Var4 = yv3Var3.f20047g;
                        yv3Var4.getClass();
                        yv3Var4.m11762a();
                        yv3Var2 = yv3Var3;
                    }
                }
                this.f12878c = yv3Var2;
                this.f12879d = j;
                yv3Var2.getClass();
                this.f12880e = yv3Var2.f20041a;
                int i = yv3Var2.f20042b + ((int) (j - j3));
                this.f12881f = i;
                int i2 = yv3Var2.f20043c;
                this.f12882v = i2;
                return i2 - i;
            }
        }
        StringBuilder sbM7640p = n32.m7640p(j, "offset=", " > size=");
        sbM7640p.append(c2714qs.f14365b);
        throw new ArrayIndexOutOfBoundsException(sbM7640p.toString());
    }
}
