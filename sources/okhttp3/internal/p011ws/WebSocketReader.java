package okhttp3.internal.p011ws;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.zip.Inflater;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import p000.C0522cg;
import p000.C1545hu;
import p000.C2714qs;
import p000.InterfaceC0444at;
import p000.gu0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class WebSocketReader implements Closeable {

    /* JADX INFO: renamed from: A */
    public final C2714qs f12728A;

    /* JADX INFO: renamed from: B */
    public MessageInflater f12729B;

    /* JADX INFO: renamed from: C */
    public final byte[] f12730C;

    /* JADX INFO: renamed from: a */
    public final InterfaceC0444at f12731a;

    /* JADX INFO: renamed from: b */
    public final FrameCallback f12732b;

    /* JADX INFO: renamed from: c */
    public final boolean f12733c;

    /* JADX INFO: renamed from: d */
    public final boolean f12734d;

    /* JADX INFO: renamed from: e */
    public boolean f12735e;

    /* JADX INFO: renamed from: f */
    public int f12736f;

    /* JADX INFO: renamed from: v */
    public long f12737v;

    /* JADX INFO: renamed from: w */
    public boolean f12738w;

    /* JADX INFO: renamed from: x */
    public boolean f12739x;

    /* JADX INFO: renamed from: y */
    public boolean f12740y;

    /* JADX INFO: renamed from: z */
    public final C2714qs f12741z;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface FrameCallback {
        /* JADX INFO: renamed from: b */
        void mo8528b(String str);

        /* JADX INFO: renamed from: d */
        void mo8529d(C1545hu c1545hu);

        /* JADX INFO: renamed from: e */
        void mo8530e(C1545hu c1545hu);

        /* JADX INFO: renamed from: g */
        void mo8531g(C1545hu c1545hu);

        /* JADX INFO: renamed from: h */
        void mo8532h(int i, String str);
    }

    public WebSocketReader(InterfaceC0444at interfaceC0444at, FrameCallback frameCallback, boolean z, boolean z2) {
        interfaceC0444at.getClass();
        this.f12731a = interfaceC0444at;
        this.f12732b = frameCallback;
        this.f12733c = z;
        this.f12734d = z2;
        this.f12741z = new C2714qs();
        this.f12728A = new C2714qs();
        this.f12730C = null;
    }

    /* JADX INFO: renamed from: b */
    public final void m8540b() throws IOException {
        m8542o();
        if (this.f12739x) {
            m8541i();
            return;
        }
        int i = this.f12736f;
        if (i != 1 && i != 2) {
            TimeZone timeZone = _UtilJvmKt.f12194a;
            String hexString = Integer.toHexString(i);
            hexString.getClass();
            throw new ProtocolException("Unknown opcode: ".concat(hexString));
        }
        while (!this.f12735e) {
            long j = this.f12737v;
            C2714qs c2714qs = this.f12728A;
            if (j > 0) {
                this.f12731a.mo1219E(j, c2714qs);
            }
            if (this.f12738w) {
                if (this.f12740y) {
                    MessageInflater messageInflater = this.f12729B;
                    if (messageInflater == null) {
                        messageInflater = new MessageInflater(this.f12734d);
                        this.f12729B = messageInflater;
                    }
                    Inflater inflater = messageInflater.f12686c;
                    C2714qs c2714qs2 = messageInflater.f12685b;
                    if (c2714qs2.f14365b != 0) {
                        C0522cg.m1952l("Failed requirement.");
                        return;
                    }
                    if (messageInflater.f12684a) {
                        inflater.reset();
                    }
                    c2714qs2.mo6861h(c2714qs);
                    c2714qs2.m12284writeInt(65535);
                    long bytesRead = inflater.getBytesRead() + c2714qs2.f14365b;
                    do {
                        messageInflater.f12687d.m5790b(Long.MAX_VALUE, c2714qs);
                        if (inflater.getBytesRead() >= bytesRead) {
                            break;
                        }
                    } while (!inflater.finished());
                }
                FrameCallback frameCallback = this.f12732b;
                if (i == 1) {
                    frameCallback.mo8528b(c2714qs.m9332X());
                    return;
                } else {
                    frameCallback.mo8529d(c2714qs.mo1218A(c2714qs.f14365b));
                    return;
                }
            }
            while (!this.f12735e) {
                m8542o();
                if (!this.f12739x) {
                    break;
                } else {
                    m8541i();
                }
            }
            if (this.f12736f != 0) {
                int i2 = this.f12736f;
                TimeZone timeZone2 = _UtilJvmKt.f12194a;
                String hexString2 = Integer.toHexString(i2);
                hexString2.getClass();
                throw new ProtocolException("Expected continuation opcode. Got: ".concat(hexString2));
            }
        }
        gu0.m4318i("closed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        MessageInflater messageInflater = this.f12729B;
        if (messageInflater != null) {
            messageInflater.close();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m8541i() throws ProtocolException, EOFException {
        short s;
        String strM9332X;
        long j = this.f12737v;
        C2714qs c2714qs = this.f12741z;
        if (j > 0) {
            this.f12731a.mo1219E(j, c2714qs);
        }
        int i = this.f12736f;
        FrameCallback frameCallback = this.f12732b;
        switch (i) {
            case 8:
                long j2 = c2714qs.f14365b;
                if (j2 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (j2 != 0) {
                    s = c2714qs.readShort();
                    strM9332X = c2714qs.m9332X();
                    String strM8538a = WebSocketProtocol.m8538a(s);
                    if (strM8538a != null) {
                        throw new ProtocolException(strM8538a);
                    }
                } else {
                    s = 1005;
                    strM9332X = "";
                }
                frameCallback.mo8532h(s, strM9332X);
                this.f12735e = true;
                return;
            case 9:
                frameCallback.mo8530e(c2714qs.mo1218A(c2714qs.f14365b));
                return;
            case 10:
                frameCallback.mo8531g(c2714qs.mo1218A(c2714qs.f14365b));
                return;
            default:
                int i2 = this.f12736f;
                TimeZone timeZone = _UtilJvmKt.f12194a;
                String hexString = Integer.toHexString(i2);
                hexString.getClass();
                throw new ProtocolException("Unknown control opcode: ".concat(hexString));
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m8542o() throws IOException {
        boolean z;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (this.f12735e) {
            gu0.m4318i("closed");
            return;
        }
        InterfaceC0444at interfaceC0444at = this.f12731a;
        long jMo6321h = interfaceC0444at.mo4418c().mo6321h();
        interfaceC0444at.mo4418c().mo6315b();
        try {
            byte b = interfaceC0444at.readByte();
            byte[] bArr = _UtilCommonKt.f12192a;
            interfaceC0444at.mo4418c().mo6320g(jMo6321h, timeUnit);
            int i = b & 15;
            this.f12736f = i;
            boolean z2 = (b & 128) != 0;
            this.f12738w = z2;
            boolean z3 = (b & 8) != 0;
            this.f12739x = z3;
            if (z3 && !z2) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z4 = (b & 64) != 0;
            if (i == 1 || i == 2) {
                if (!z4) {
                    z = false;
                } else {
                    if (!this.f12733c) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z = true;
                }
                this.f12740y = z;
            } else if (z4) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((b & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((b & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            byte b2 = interfaceC0444at.readByte();
            boolean z5 = (b2 & 128) != 0;
            if (z5) {
                throw new ProtocolException("Server-sent frames must not be masked.");
            }
            long j = b2 & 127;
            this.f12737v = j;
            if (j == 126) {
                this.f12737v = interfaceC0444at.readShort() & 65535;
            } else if (j == 127) {
                long j2 = interfaceC0444at.readLong();
                this.f12737v = j2;
                if (j2 < 0) {
                    long j3 = this.f12737v;
                    TimeZone timeZone = _UtilJvmKt.f12194a;
                    String hexString = Long.toHexString(j3);
                    hexString.getClass();
                    throw new ProtocolException("Frame length 0x" + hexString + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.f12739x && this.f12737v > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z5) {
                byte[] bArr2 = this.f12730C;
                bArr2.getClass();
                interfaceC0444at.readFully(bArr2);
            }
        } catch (Throwable th) {
            interfaceC0444at.mo4418c().mo6320g(jMo6321h, timeUnit);
            throw th;
        }
    }
}
