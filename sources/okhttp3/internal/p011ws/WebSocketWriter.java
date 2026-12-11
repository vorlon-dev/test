package okhttp3.internal.p011ws;

import androidx.media3.extractor.p003ts.PsExtractor;
import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import p000.AbstractC0453b;
import p000.AbstractC2606oe;
import p000.AbstractC3062yw;
import p000.C0522cg;
import p000.C1545hu;
import p000.C2626os;
import p000.C2714qs;
import p000.InterfaceC3105zs;
import p000.ba0;
import p000.gu0;
import p000.n32;
import p000.qk0;
import p000.yv3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class WebSocketWriter implements Closeable {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3105zs f12742a;

    /* JADX INFO: renamed from: b */
    public final Random f12743b;

    /* JADX INFO: renamed from: c */
    public final boolean f12744c;

    /* JADX INFO: renamed from: d */
    public final boolean f12745d;

    /* JADX INFO: renamed from: e */
    public final long f12746e;

    /* JADX INFO: renamed from: f */
    public final C2714qs f12747f;

    /* JADX INFO: renamed from: v */
    public final C2714qs f12748v;

    /* JADX INFO: renamed from: w */
    public boolean f12749w;

    /* JADX INFO: renamed from: x */
    public MessageDeflater f12750x;

    /* JADX INFO: renamed from: y */
    public final byte[] f12751y;

    /* JADX INFO: renamed from: z */
    public final C2626os f12752z;

    public WebSocketWriter(InterfaceC3105zs interfaceC3105zs, Random random, boolean z, boolean z2, long j) {
        interfaceC3105zs.getClass();
        this.f12742a = interfaceC3105zs;
        this.f12743b = random;
        this.f12744c = z;
        this.f12745d = z2;
        this.f12746e = j;
        this.f12747f = new C2714qs();
        this.f12748v = interfaceC3105zs.mo6858a();
        this.f12751y = new byte[4];
        this.f12752z = new C2626os();
    }

    /* JADX INFO: renamed from: b */
    public final void m8543b(int i, C1545hu c1545hu) {
        if (this.f12749w) {
            gu0.m4318i("closed");
            return;
        }
        int iMo3213d = c1545hu.mo3213d();
        if (iMo3213d > 125) {
            C0522cg.m1952l("Payload size must be less than or equal to 125");
            return;
        }
        C2714qs c2714qs = this.f12748v;
        c2714qs.m9337c0(i | 128);
        c2714qs.m9337c0(iMo3213d | 128);
        byte[] bArr = this.f12751y;
        bArr.getClass();
        this.f12743b.nextBytes(bArr);
        c2714qs.write(bArr, 0, bArr.length);
        if (iMo3213d > 0) {
            long j = c2714qs.f14365b;
            c2714qs.m9336b0(c1545hu);
            C2626os c2626os = this.f12752z;
            c2626os.getClass();
            c2714qs.m9327S(c2626os);
            c2626os.m8649i(j);
            WebSocketProtocol.m8539b(c2626os, bArr);
            c2626os.close();
        }
        this.f12742a.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        MessageDeflater messageDeflater = this.f12750x;
        if (messageDeflater != null) {
            messageDeflater.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:90:0x01b7  */
    /* JADX INFO: renamed from: i */
    public final void m8544i(int i, C1545hu c1545hu) throws IOException {
        long j;
        yv3 yv3Var;
        long j2;
        int i2;
        long j3;
        int i3;
        long j4;
        C2626os c2626osM9327S;
        if (this.f12749w) {
            gu0.m4318i("closed");
            return;
        }
        C2714qs c2714qs = this.f12747f;
        c2714qs.m9336b0(c1545hu);
        int i4 = i | 128;
        if (!this.f12744c || c1545hu.f6800a.length < this.f12746e) {
            j = 0;
        } else {
            MessageDeflater messageDeflater = this.f12750x;
            if (messageDeflater == null) {
                messageDeflater = new MessageDeflater(this.f12745d);
                this.f12750x = messageDeflater;
            }
            qk0 qk0Var = messageDeflater.f12682d;
            C2714qs c2714qs2 = messageDeflater.f12680b;
            if (c2714qs2.f14365b != 0) {
                C0522cg.m1952l("Failed requirement.");
                return;
            }
            if (messageDeflater.f12679a) {
                messageDeflater.f12681c.reset();
            }
            qk0Var.mo3071v(c2714qs.f14365b, c2714qs);
            qk0Var.flush();
            C1545hu c1545hu2 = MessageDeflaterKt.f12683a;
            long length = c2714qs2.f14365b - ((long) c1545hu2.f6800a.length);
            int iMo3213d = c1545hu2.mo3213d();
            if (iMo3213d >= 0 && length >= 0) {
                long j5 = iMo3213d;
                j = 0;
                if (length + j5 <= c2714qs2.f14365b && iMo3213d <= c1545hu2.mo3213d()) {
                    try {
                        if (iMo3213d != 0) {
                            byte[] bArr = AbstractC0453b.f1233a;
                            long j6 = length + 1;
                            AbstractC2606oe.m8082f(c1545hu2.mo3213d(), 0L, j5);
                            if (iMo3213d <= 0) {
                                C0522cg.m1952l("byteCount == 0");
                                return;
                            }
                            if (length < 0) {
                                C0522cg.m1951k(ba0.m1372k(length, "fromIndex < 0: "));
                                return;
                            }
                            if (length > j6) {
                                StringBuilder sbM7640p = n32.m7640p(length, "fromIndex > toIndex: ", " > ");
                                sbM7640p.append(j6);
                                throw new IllegalArgumentException(sbM7640p.toString().toString());
                            }
                            long j7 = c2714qs2.f14365b;
                            if (j6 > j7) {
                                j6 = j7;
                            }
                            if (length == j6 || (yv3Var = c2714qs2.f14364a) == null) {
                                i2 = 0;
                                j2 = -1;
                            } else {
                                j2 = -1;
                                if (j7 - length < length) {
                                    while (j7 > length) {
                                        yv3Var = yv3Var.f20047g;
                                        yv3Var.getClass();
                                        j7 -= (long) (yv3Var.f20043c - yv3Var.f20042b);
                                    }
                                    i2 = 0;
                                    byte[] bArrMo3216h = c1545hu2.mo3216h();
                                    byte b = bArrMo3216h[0];
                                    long jMin = Math.min(j6, (c2714qs2.f14365b - j5) + 1);
                                    loop1: while (true) {
                                        if (j7 < jMin) {
                                            byte[] bArr2 = yv3Var.f20041a;
                                            long j8 = jMin;
                                            int iMin = (int) Math.min(yv3Var.f20043c, (((long) yv3Var.f20042b) + j8) - j7);
                                            for (int i5 = (int) ((((long) yv3Var.f20042b) + length) - j7); i5 < iMin; i5++) {
                                                if (bArr2[i5] == b && AbstractC0453b.m1300a(yv3Var, i5 + 1, bArrMo3216h, 1, iMo3213d)) {
                                                    j3 = ((long) (i5 - yv3Var.f20042b)) + j7;
                                                    break loop1;
                                                }
                                            }
                                            j7 += (long) (yv3Var.f20043c - yv3Var.f20042b);
                                            yv3Var = yv3Var.f20046f;
                                            yv3Var.getClass();
                                            length = j7;
                                            jMin = j8;
                                        }
                                    }
                                } else {
                                    i2 = 0;
                                    long j9 = 0;
                                    while (true) {
                                        long j10 = ((long) (yv3Var.f20043c - yv3Var.f20042b)) + j9;
                                        if (j10 > length) {
                                            break;
                                        }
                                        yv3Var = yv3Var.f20046f;
                                        yv3Var.getClass();
                                        j9 = j10;
                                    }
                                    byte[] bArrMo3216h2 = c1545hu2.mo3216h();
                                    byte b2 = bArrMo3216h2[0];
                                    long jMin2 = Math.min(j6, (c2714qs2.f14365b - j5) + 1);
                                    loop4: while (true) {
                                        if (j9 < jMin2) {
                                            byte[] bArr3 = yv3Var.f20041a;
                                            long j11 = jMin2;
                                            int iMin2 = (int) Math.min(yv3Var.f20043c, (((long) yv3Var.f20042b) + j11) - j9);
                                            for (int i6 = (int) ((((long) yv3Var.f20042b) + length) - j9); i6 < iMin2; i6++) {
                                                if (bArr3[i6] == b2 && AbstractC0453b.m1300a(yv3Var, i6 + 1, bArrMo3216h2, 1, iMo3213d)) {
                                                    j3 = ((long) (i6 - yv3Var.f20042b)) + j9;
                                                    break loop4;
                                                }
                                            }
                                            j9 += (long) (yv3Var.f20043c - yv3Var.f20042b);
                                            yv3Var = yv3Var.f20046f;
                                            yv3Var.getClass();
                                            length = j9;
                                            jMin2 = j11;
                                        }
                                    }
                                }
                                if (j3 != j2) {
                                    i3 = i2;
                                }
                                c2714qs.mo3071v(c2714qs2.f14365b, c2714qs2);
                                i4 = i | PsExtractor.AUDIO_STREAM;
                            }
                            j3 = j2;
                            if (j3 != j2) {
                                i3 = i2;
                            }
                            c2714qs.mo3071v(c2714qs2.f14365b, c2714qs2);
                            i4 = i | PsExtractor.AUDIO_STREAM;
                        }
                        c2626osM9327S.m8648b(j4);
                        c2626osM9327S.close();
                        c2714qs.mo3071v(c2714qs2.f14365b, c2714qs2);
                        i4 = i | PsExtractor.AUDIO_STREAM;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC3062yw.m11776e(c2626osM9327S, th);
                            throw th2;
                        }
                    }
                    j4 = c2714qs2.f14365b - 4;
                    c2626osM9327S = c2714qs2.m9327S(AbstractC2606oe.f11758a);
                }
                c2714qs2.m9337c0(i3);
                c2714qs.mo3071v(c2714qs2.f14365b, c2714qs2);
                i4 = i | PsExtractor.AUDIO_STREAM;
            } else {
                j = 0;
            }
            i3 = 0;
            c2714qs2.m9337c0(i3);
            c2714qs.mo3071v(c2714qs2.f14365b, c2714qs2);
            i4 = i | PsExtractor.AUDIO_STREAM;
        }
        long j12 = c2714qs.f14365b;
        C2714qs c2714qs3 = this.f12748v;
        c2714qs3.m9337c0(i4);
        if (j12 <= 125) {
            c2714qs3.m9337c0(((int) j12) | 128);
        } else if (j12 <= 65535) {
            c2714qs3.m9337c0(254);
            c2714qs3.m9340f0((int) j12);
        } else {
            c2714qs3.m9337c0(255);
            yv3 yv3VarM9335a0 = c2714qs3.m9335a0(8);
            byte[] bArr4 = yv3VarM9335a0.f20041a;
            int i7 = yv3VarM9335a0.f20043c;
            bArr4[i7] = (byte) ((j12 >>> 56) & 255);
            bArr4[i7 + 1] = (byte) ((j12 >>> 48) & 255);
            bArr4[i7 + 2] = (byte) ((j12 >>> 40) & 255);
            bArr4[i7 + 3] = (byte) ((j12 >>> 32) & 255);
            bArr4[i7 + 4] = (byte) ((j12 >>> 24) & 255);
            bArr4[i7 + 5] = (byte) ((j12 >>> 16) & 255);
            bArr4[i7 + 6] = (byte) ((j12 >>> 8) & 255);
            bArr4[i7 + 7] = (byte) (j12 & 255);
            yv3VarM9335a0.f20043c = i7 + 8;
            c2714qs3.f14365b += 8;
        }
        byte[] bArr5 = this.f12751y;
        bArr5.getClass();
        this.f12743b.nextBytes(bArr5);
        c2714qs3.write(bArr5, 0, bArr5.length);
        if (j12 > j) {
            C2626os c2626os = this.f12752z;
            c2626os.getClass();
            c2714qs.m9327S(c2626os);
            c2626os.m8649i(j);
            WebSocketProtocol.m8539b(c2626os, bArr5);
            c2626os.close();
        }
        c2714qs3.mo3071v(j12, c2714qs);
        this.f12742a.mo6860f();
    }
}
