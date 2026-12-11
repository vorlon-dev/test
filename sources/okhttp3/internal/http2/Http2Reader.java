package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Unit;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal.concurrent.TaskQueue;
import p000.AbstractC2606oe;
import p000.C1545hu;
import p000.C2714qs;
import p000.InterfaceC0444at;
import p000.cy1;
import p000.gu0;
import p000.h10;
import p000.h44;
import p000.is0;
import p000.ll3;
import p000.n32;
import p000.qg1;
import p000.vc4;
import p000.w95;
import p000.ze4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Http2Reader implements Closeable {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: d */
    public static final Logger f12564d;

    /* JADX INFO: renamed from: a */
    public final InterfaceC0444at f12565a;

    /* JADX INFO: renamed from: b */
    public final ContinuationSource f12566b;

    /* JADX INFO: renamed from: c */
    public final Hpack.Reader f12567c;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        /* JADX INFO: renamed from: a */
        public static int m8460a(int i, int i2, int i3) throws IOException {
            if ((i2 & 8) != 0) {
                i--;
            }
            if (i3 <= i) {
                return i - i3;
            }
            gu0.m4318i(n32.m7628d(i3, i, "PROTOCOL_ERROR padding ", " > remaining length "));
            return 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface Handler {
    }

    static {
        Logger logger = Logger.getLogger(Http2.class.getName());
        logger.getClass();
        f12564d = logger;
    }

    public Http2Reader(InterfaceC0444at interfaceC0444at) {
        interfaceC0444at.getClass();
        this.f12565a = interfaceC0444at;
        ContinuationSource continuationSource = new ContinuationSource(interfaceC0444at);
        this.f12566b = continuationSource;
        this.f12567c = new Hpack.Reader(continuationSource);
    }

    /* JADX WARN: Code duplicated, block: B:173:0x0278  */
    /* JADX WARN: Code duplicated, block: B:175:0x027c  */
    /* JADX WARN: Code duplicated, block: B:230:0x0105 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:76:0x011b  */
    /* JADX WARN: Code duplicated, block: B:96:0x014b  */
    /* JADX INFO: renamed from: b */
    public final boolean m8457b(boolean z, Http2Connection.ReaderRunnable readerRunnable) throws Exception {
        int i;
        C1545hu c1545huMo1218A;
        Http2Connection http2Connection;
        Logger logger = f12564d;
        InterfaceC0444at interfaceC0444at = this.f12565a;
        try {
            interfaceC0444at.mo1223d(9L);
            int iM8270o = _UtilCommonKt.m8270o(interfaceC0444at);
            if (iM8270o > 16384) {
                gu0.m4318i(n32.m7629e(iM8270o, "FRAME_SIZE_ERROR: "));
                return false;
            }
            int i2 = interfaceC0444at.readByte() & 255;
            byte b = interfaceC0444at.readByte();
            int i3 = b & 255;
            int i4 = interfaceC0444at.readInt() & Integer.MAX_VALUE;
            if (i2 != 8 && logger.isLoggable(Level.FINE)) {
                logger.fine(Http2.m8442b(true, i4, iM8270o, i2, i3));
            }
            if (z && i2 != 4) {
                qg1.m9200h(Http2.m8441a(i2), "Expected a SETTINGS frame but was ");
                return false;
            }
            ErrorCode errorCode = null;
            switch (i2) {
                case 0:
                    if (i4 == 0) {
                        gu0.m4318i("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
                        return false;
                    }
                    boolean z2 = (b & 1) != 0;
                    if ((b & 32) != 0) {
                        gu0.m4318i("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
                        return false;
                    }
                    int i5 = (b & 8) != 0 ? interfaceC0444at.readByte() & 255 : 0;
                    Companion.getClass();
                    readerRunnable.m8452a(z2, i4, interfaceC0444at, Companion.m8460a(iM8270o, i3, i5));
                    interfaceC0444at.skip(i5);
                    return true;
                case 1:
                    if (i4 == 0) {
                        gu0.m4318i("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
                        return false;
                    }
                    boolean z3 = (b & 1) != 0;
                    int i6 = (b & 8) != 0 ? interfaceC0444at.readByte() & 255 : 0;
                    if ((b & 32) != 0) {
                        m8459o(readerRunnable, i4);
                        iM8270o -= 5;
                    }
                    Companion.getClass();
                    readerRunnable.m8453b(i4, m8458i(Companion.m8460a(iM8270o, i3, i6), i6, i3, i4), z3);
                    return true;
                case 2:
                    if (iM8270o != 5) {
                        gu0.m4318i(vc4.m10662o(iM8270o, "TYPE_PRIORITY length: ", " != 5"));
                        return false;
                    }
                    if (i4 != 0) {
                        m8459o(readerRunnable, i4);
                        return true;
                    }
                    gu0.m4318i("TYPE_PRIORITY streamId == 0");
                    return false;
                case 3:
                    if (iM8270o != 4) {
                        gu0.m4318i(vc4.m10662o(iM8270o, "TYPE_RST_STREAM length: ", " != 4"));
                        return false;
                    }
                    if (i4 == 0) {
                        gu0.m4318i("TYPE_RST_STREAM streamId == 0");
                        return false;
                    }
                    int i7 = interfaceC0444at.readInt();
                    ErrorCode.Companion.getClass();
                    for (ErrorCode errorCode2 : ErrorCode.values()) {
                        if (errorCode2.f12485a == i7) {
                            errorCode = errorCode2;
                            if (errorCode != null) {
                                readerRunnable.m8456e(i4, errorCode);
                                return true;
                            }
                            gu0.m4318i(n32.m7629e(i7, "TYPE_RST_STREAM unexpected error code: "));
                            return false;
                        }
                    }
                    if (errorCode != null) {
                        readerRunnable.m8456e(i4, errorCode);
                        return true;
                    }
                    gu0.m4318i(n32.m7629e(i7, "TYPE_RST_STREAM unexpected error code: "));
                    return false;
                case 4:
                    if (i4 != 0) {
                        gu0.m4318i("TYPE_SETTINGS streamId != 0");
                        return false;
                    }
                    if ((b & 1) != 0) {
                        if (iM8270o != 0) {
                            gu0.m4318i("FRAME_SIZE_ERROR ack frame should be empty!");
                            return false;
                        }
                        return true;
                    }
                    if (iM8270o % 6 != 0) {
                        gu0.m4318i(n32.m7629e(iM8270o, "TYPE_SETTINGS length % 6 != 0: "));
                        return false;
                    }
                    Settings settings = new Settings();
                    cy1 cy1VarM10962x = w95.m10962x(w95.m10964z(0, iM8270o), 6);
                    int i8 = cy1VarM10962x.f3315a;
                    int i9 = cy1VarM10962x.f3316b;
                    int i10 = cy1VarM10962x.f3317c;
                    int i11 = 2;
                    if ((i10 > 0 && i8 <= i9) || (i10 < 0 && i9 <= i8)) {
                        while (true) {
                            short s = interfaceC0444at.readShort();
                            byte[] bArr = _UtilCommonKt.f12192a;
                            int i12 = s & 65535;
                            i = interfaceC0444at.readInt();
                            if (i12 != 2) {
                                if (i12 != 4) {
                                    if (i12 == 5 && (i < 16384 || i > 16777215)) {
                                    }
                                } else if (i < 0) {
                                    gu0.m4318i("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                    return false;
                                }
                            } else if (i != 0 && i != 1) {
                                gu0.m4318i("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                return false;
                            }
                            settings.m8481b(i12, i);
                            if (i8 != i9) {
                                i8 += i10;
                            }
                        }
                        gu0.m4318i(n32.m7629e(i, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
                        return false;
                    }
                    Http2Connection http2Connection2 = Http2Connection.this;
                    TaskQueue.m8309c(http2Connection2.f12540w, vc4.m10665r(new StringBuilder(), http2Connection2.f12535c, " applyAndAckSettings"), 0L, new is0(i11, readerRunnable, settings), 6);
                    return true;
                case 5:
                    if (i4 == 0) {
                        gu0.m4318i("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
                        return false;
                    }
                    int i13 = (b & 8) != 0 ? interfaceC0444at.readByte() & 255 : 0;
                    int i14 = interfaceC0444at.readInt() & Integer.MAX_VALUE;
                    Companion.getClass();
                    readerRunnable.m8455d(i14, m8458i(Companion.m8460a(iM8270o - 4, i3, i13), i13, i3, i4));
                    return true;
                case 6:
                    if (iM8270o != 8) {
                        gu0.m4318i(n32.m7629e(iM8270o, "TYPE_PING length != 8: "));
                        return false;
                    }
                    if (i4 == 0) {
                        readerRunnable.m8454c(interfaceC0444at.readInt(), interfaceC0444at.readInt(), (b & 1) != 0);
                        return true;
                    }
                    gu0.m4318i("TYPE_PING streamId != 0");
                    return false;
                case 7:
                    if (iM8270o < 8) {
                        gu0.m4318i(n32.m7629e(iM8270o, "TYPE_GOAWAY length < 8: "));
                        return false;
                    }
                    if (i4 != 0) {
                        gu0.m4318i("TYPE_GOAWAY streamId != 0");
                        return false;
                    }
                    int i15 = interfaceC0444at.readInt();
                    int i16 = interfaceC0444at.readInt();
                    int i17 = iM8270o - 8;
                    ErrorCode.Companion.getClass();
                    for (ErrorCode errorCode3 : ErrorCode.values()) {
                        if (errorCode3.f12485a == i16) {
                            errorCode = errorCode3;
                            if (errorCode != null) {
                                gu0.m4318i(n32.m7629e(i16, "TYPE_GOAWAY unexpected error code: "));
                                return false;
                            }
                            c1545huMo1218A = C1545hu.f6799d;
                            if (i17 > 0) {
                                c1545huMo1218A = interfaceC0444at.mo1218A(i17);
                            }
                            c1545huMo1218A.getClass();
                            c1545huMo1218A.mo3213d();
                            http2Connection = Http2Connection.this;
                            synchronized (http2Connection) {
                                Object[] array = http2Connection.f12534b.values().toArray(new Http2Stream[0]);
                                http2Connection.f12538f = true;
                                Unit unit = Unit.INSTANCE;
                            }
                            for (Http2Stream http2Stream : (Http2Stream[]) array) {
                                if (http2Stream.f12576a <= i15 && http2Stream.m8467g()) {
                                    ErrorCode errorCode4 = ErrorCode.REFUSED_STREAM;
                                    synchronized (http2Stream) {
                                        try {
                                            if (http2Stream.m8466f() == null) {
                                                http2Stream.f12574A = errorCode4;
                                                http2Stream.notifyAll();
                                            }
                                            Unit unit2 = Unit.INSTANCE;
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    Http2Connection.this.m8449o(http2Stream.f12576a);
                                }
                            }
                            return true;
                        }
                    }
                    if (errorCode != null) {
                        gu0.m4318i(n32.m7629e(i16, "TYPE_GOAWAY unexpected error code: "));
                        return false;
                    }
                    c1545huMo1218A = C1545hu.f6799d;
                    if (i17 > 0) {
                        c1545huMo1218A = interfaceC0444at.mo1218A(i17);
                    }
                    c1545huMo1218A.getClass();
                    c1545huMo1218A.mo3213d();
                    http2Connection = Http2Connection.this;
                    synchronized (http2Connection) {
                        Object[] array2 = http2Connection.f12534b.values().toArray(new Http2Stream[0]);
                        http2Connection.f12538f = true;
                        Unit unit3 = Unit.INSTANCE;
                        while (i < r2) {
                            if (http2Stream.f12576a <= i15) {
                            }
                        }
                        return true;
                    }
                case 8:
                    try {
                        if (iM8270o != 4) {
                            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + iM8270o);
                        }
                        long j = 2147483647L & ((long) interfaceC0444at.readInt());
                        if (j == 0) {
                            throw new IOException("windowSizeIncrement was 0");
                        }
                        if (logger.isLoggable(Level.FINE)) {
                            logger.fine(Http2.m8443c(i4, iM8270o, j, true));
                        }
                        Http2Connection http2Connection3 = Http2Connection.this;
                        if (i4 == 0) {
                            synchronized (http2Connection3) {
                                http2Connection3.f12528K += j;
                                http2Connection3.notifyAll();
                                Unit unit4 = Unit.INSTANCE;
                            }
                            return true;
                        }
                        Http2Stream http2StreamM8448i = http2Connection3.m8448i(i4);
                        if (http2StreamM8448i != null) {
                            synchronized (http2StreamM8448i) {
                                http2StreamM8448i.f12580e += j;
                                if (j > 0) {
                                    http2StreamM8448i.notifyAll();
                                }
                                Unit unit5 = Unit.INSTANCE;
                            }
                            return true;
                        }
                        return true;
                    } catch (Exception e) {
                        logger.fine(Http2.m8442b(true, i4, iM8270o, 8, i3));
                        throw e;
                    }
                default:
                    interfaceC0444at.skip(iM8270o);
                    return true;
            }
        } catch (EOFException unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f12565a.close();
    }

    /* JADX INFO: renamed from: i */
    public final List m8458i(int i, int i2, int i3, int i4) throws IOException {
        ContinuationSource continuationSource = this.f12566b;
        continuationSource.f12572e = i;
        continuationSource.f12569b = i;
        continuationSource.f12573f = i2;
        continuationSource.f12570c = i3;
        continuationSource.f12571d = i4;
        Hpack.Reader reader = this.f12567c;
        ll3 ll3Var = reader.f12500c;
        ArrayList arrayList = reader.f12499b;
        while (!ll3Var.mo1224e()) {
            byte b = ll3Var.readByte();
            byte[] bArr = _UtilCommonKt.f12192a;
            int i5 = b & 255;
            if (i5 == 128) {
                gu0.m4318i("index == 0");
                return null;
            }
            if ((b & 128) == 128) {
                int iM8435e = reader.m8435e(i5, 127);
                int i6 = iM8435e - 1;
                if (i6 >= 0) {
                    Header[] headerArr = Hpack.f12496a;
                    if (i6 <= headerArr.length - 1) {
                        arrayList.add(headerArr[i6]);
                    }
                }
                int length = reader.f12502e + 1 + (i6 - Hpack.f12496a.length);
                if (length >= 0) {
                    Header[] headerArr2 = reader.f12501d;
                    if (length < headerArr2.length) {
                        Header header = headerArr2[length];
                        header.getClass();
                        arrayList.add(header);
                    }
                }
                gu0.m4318i(n32.m7629e(iM8435e, "Header index too large "));
                return null;
            }
            if (i5 == 64) {
                Header[] headerArr3 = Hpack.f12496a;
                C1545hu c1545huM8434d = reader.m8434d();
                Hpack.m8430a(c1545huM8434d);
                reader.m8433c(new Header(c1545huM8434d, reader.m8434d()));
            } else if ((b & 64) == 64) {
                reader.m8433c(new Header(reader.m8432b(reader.m8435e(i5, 63) - 1), reader.m8434d()));
            } else if ((b & 32) == 32) {
                int iM8435e2 = reader.m8435e(i5, 31);
                reader.f12498a = iM8435e2;
                if (iM8435e2 < 0 || iM8435e2 > 4096) {
                    qg1.m9197e(reader.f12498a, "Invalid dynamic table size update ");
                    return null;
                }
                int i7 = reader.f12504g;
                if (iM8435e2 < i7) {
                    if (iM8435e2 == 0) {
                        Header[] headerArr4 = reader.f12501d;
                        AbstractC2606oe.m8106v(headerArr4, 0, headerArr4.length);
                        reader.f12502e = reader.f12501d.length - 1;
                        reader.f12503f = 0;
                        reader.f12504g = 0;
                    } else {
                        reader.m8431a(i7 - iM8435e2);
                    }
                }
            } else if (i5 == 16 || i5 == 0) {
                Header[] headerArr5 = Hpack.f12496a;
                C1545hu c1545huM8434d2 = reader.m8434d();
                Hpack.m8430a(c1545huM8434d2);
                arrayList.add(new Header(c1545huM8434d2, reader.m8434d()));
            } else {
                arrayList.add(new Header(reader.m8432b(reader.m8435e(i5, 15) - 1), reader.m8434d()));
            }
        }
        List listM4386b1 = h10.m4386b1(arrayList);
        arrayList.clear();
        return listM4386b1;
    }

    /* JADX INFO: renamed from: o */
    public final void m8459o(Http2Connection.ReaderRunnable readerRunnable, int i) {
        InterfaceC0444at interfaceC0444at = this.f12565a;
        interfaceC0444at.readInt();
        interfaceC0444at.readByte();
        byte[] bArr = _UtilCommonKt.f12192a;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class ContinuationSource implements h44 {

        /* JADX INFO: renamed from: a */
        public final InterfaceC0444at f12568a;

        /* JADX INFO: renamed from: b */
        public int f12569b;

        /* JADX INFO: renamed from: c */
        public int f12570c;

        /* JADX INFO: renamed from: d */
        public int f12571d;

        /* JADX INFO: renamed from: e */
        public int f12572e;

        /* JADX INFO: renamed from: f */
        public int f12573f;

        public ContinuationSource(InterfaceC0444at interfaceC0444at) {
            interfaceC0444at.getClass();
            this.f12568a = interfaceC0444at;
        }

        @Override // p000.h44
        /* JADX INFO: renamed from: c */
        public final ze4 mo4418c() {
            return this.f12568a.mo4418c();
        }

        @Override // p000.h44
        /* JADX INFO: renamed from: u */
        public final long mo4419u(long j, C2714qs c2714qs) throws IOException {
            int i;
            int i2;
            c2714qs.getClass();
            do {
                int i3 = this.f12572e;
                InterfaceC0444at interfaceC0444at = this.f12568a;
                if (i3 == 0) {
                    interfaceC0444at.skip(this.f12573f);
                    this.f12573f = 0;
                    if ((this.f12570c & 4) == 0) {
                        i = this.f12571d;
                        int iM8270o = _UtilCommonKt.m8270o(interfaceC0444at);
                        this.f12572e = iM8270o;
                        this.f12569b = iM8270o;
                        int i4 = interfaceC0444at.readByte() & 255;
                        this.f12570c = interfaceC0444at.readByte() & 255;
                        Http2Reader.Companion.getClass();
                        Logger logger = Http2Reader.f12564d;
                        if (logger.isLoggable(Level.FINE)) {
                            C1545hu c1545hu = Http2.f12513a;
                            logger.fine(Http2.m8442b(true, this.f12571d, this.f12569b, i4, this.f12570c));
                        }
                        i2 = interfaceC0444at.readInt() & Integer.MAX_VALUE;
                        this.f12571d = i2;
                        if (i4 != 9) {
                            throw new IOException(i4 + " != TYPE_CONTINUATION");
                        }
                    }
                } else {
                    long jMo4419u = interfaceC0444at.mo4419u(Math.min(j, i3), c2714qs);
                    if (jMo4419u != -1) {
                        this.f12572e -= (int) jMo4419u;
                        return jMo4419u;
                    }
                }
                return -1L;
            } while (i2 == i);
            gu0.m4318i("TYPE_CONTINUATION streamId changed");
            return 0L;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }
}
