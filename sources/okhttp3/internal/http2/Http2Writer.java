package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Unit;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal.concurrent.Lockable;
import p000.AbstractC2606oe;
import p000.C0522cg;
import p000.C2714qs;
import p000.InterfaceC3105zs;
import p000.n32;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Http2Writer implements Closeable, Lockable {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: f */
    public static final Logger f12598f = Logger.getLogger(Http2.class.getName());

    /* JADX INFO: renamed from: a */
    public final InterfaceC3105zs f12599a;

    /* JADX INFO: renamed from: b */
    public final C2714qs f12600b;

    /* JADX INFO: renamed from: c */
    public int f12601c;

    /* JADX INFO: renamed from: d */
    public boolean f12602d;

    /* JADX INFO: renamed from: e */
    public final Hpack.Writer f12603e;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    public Http2Writer(InterfaceC3105zs interfaceC3105zs) {
        interfaceC3105zs.getClass();
        this.f12599a = interfaceC3105zs;
        C2714qs c2714qs = new C2714qs();
        this.f12600b = c2714qs;
        this.f12601c = 16384;
        this.f12603e = new Hpack.Writer(c2714qs);
    }

    /* JADX INFO: renamed from: L */
    public final void m8472L(int i, int i2, boolean z) {
        synchronized (this) {
            if (this.f12602d) {
                throw new IOException("closed");
            }
            m8477o(0, 8, 6, z ? 1 : 0);
            this.f12599a.writeInt(i);
            this.f12599a.writeInt(i2);
            this.f12599a.flush();
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m8473Q(int i, ErrorCode errorCode) {
        synchronized (this) {
            if (this.f12602d) {
                throw new IOException("closed");
            }
            if (errorCode.f12485a == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            m8477o(i, 4, 3, 0);
            this.f12599a.writeInt(errorCode.f12485a);
            this.f12599a.flush();
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m8474S(int i, long j) {
        synchronized (this) {
            try {
                if (this.f12602d) {
                    throw new IOException("closed");
                }
                if (j == 0 || j > 2147483647L) {
                    throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
                }
                Logger logger = f12598f;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(Http2.m8443c(i, 4, j, false));
                }
                m8477o(i, 4, 8, 0);
                this.f12599a.writeInt((int) j);
                this.f12599a.flush();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8475b(Settings settings) {
        settings.getClass();
        synchronized (this) {
            try {
                if (this.f12602d) {
                    throw new IOException("closed");
                }
                int i = this.f12601c;
                int i2 = settings.f12612a;
                if ((i2 & 32) != 0) {
                    i = settings.f12613b[5];
                }
                this.f12601c = i;
                if (((i2 & 2) != 0 ? settings.f12613b[1] : -1) != -1) {
                    Hpack.Writer writer = this.f12603e;
                    int i3 = (i2 & 2) != 0 ? settings.f12613b[1] : -1;
                    writer.getClass();
                    int iMin = Math.min(i3, 16384);
                    int i4 = writer.f12508d;
                    if (i4 != iMin) {
                        if (iMin < i4) {
                            writer.f12506b = Math.min(writer.f12506b, iMin);
                        }
                        writer.f12507c = true;
                        writer.f12508d = iMin;
                        int i5 = writer.f12512h;
                        if (iMin < i5) {
                            if (iMin == 0) {
                                Header[] headerArr = writer.f12509e;
                                AbstractC2606oe.m8106v(headerArr, 0, headerArr.length);
                                writer.f12510f = writer.f12509e.length - 1;
                                writer.f12511g = 0;
                                writer.f12512h = 0;
                            } else {
                                writer.m8436a(i5 - iMin);
                            }
                        }
                    }
                }
                m8477o(0, 0, 4, 1);
                this.f12599a.flush();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            this.f12602d = true;
            this.f12599a.close();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void flush() {
        synchronized (this) {
            if (this.f12602d) {
                throw new IOException("closed");
            }
            this.f12599a.flush();
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m8476i(boolean z, int i, C2714qs c2714qs, int i2) {
        synchronized (this) {
            if (this.f12602d) {
                throw new IOException("closed");
            }
            m8477o(i, i2, 0, z ? 1 : 0);
            if (i2 > 0) {
                InterfaceC3105zs interfaceC3105zs = this.f12599a;
                c2714qs.getClass();
                interfaceC3105zs.mo3071v(i2, c2714qs);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m8477o(int i, int i2, int i3, int i4) {
        if (i3 != 8) {
            Level level = Level.FINE;
            Logger logger = f12598f;
            if (logger.isLoggable(level)) {
                logger.fine(Http2.m8442b(false, i, i2, i3, i4));
            }
        }
        if (i2 > this.f12601c) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f12601c + ": " + i2).toString());
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            C0522cg.m1951k(n32.m7629e(i, "reserved bit set: "));
            return;
        }
        byte[] bArr = _UtilCommonKt.f12192a;
        InterfaceC3105zs interfaceC3105zs = this.f12599a;
        interfaceC3105zs.getClass();
        interfaceC3105zs.writeByte((i2 >>> 16) & 255);
        interfaceC3105zs.writeByte((i2 >>> 8) & 255);
        interfaceC3105zs.writeByte(i2 & 255);
        interfaceC3105zs.writeByte(i3 & 255);
        interfaceC3105zs.writeByte(i4 & 255);
        interfaceC3105zs.writeInt(i & Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: p */
    public final void m8478p(int i, ErrorCode errorCode, byte[] bArr) {
        synchronized (this) {
            if (this.f12602d) {
                throw new IOException("closed");
            }
            if (errorCode.f12485a == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            m8477o(0, bArr.length + 8, 7, 0);
            this.f12599a.writeInt(i);
            this.f12599a.writeInt(errorCode.f12485a);
            if (bArr.length != 0) {
                this.f12599a.write(bArr);
            }
            this.f12599a.flush();
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m8479z(boolean z, int i, ArrayList arrayList) {
        synchronized (this) {
            if (this.f12602d) {
                throw new IOException("closed");
            }
            this.f12603e.m8439d(arrayList);
            long j = this.f12600b.f14365b;
            long jMin = Math.min(this.f12601c, j);
            int i2 = j == jMin ? 4 : 0;
            if (z) {
                i2 |= 1;
            }
            m8477o(i, (int) jMin, 1, i2);
            this.f12599a.mo3071v(jMin, this.f12600b);
            if (j > jMin) {
                long j2 = j - jMin;
                while (j2 > 0) {
                    long jMin2 = Math.min(this.f12601c, j2);
                    j2 -= jMin2;
                    m8477o(i, (int) jMin2, 9, j2 == 0 ? 4 : 0);
                    this.f12599a.mo3071v(jMin2, this.f12600b);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
