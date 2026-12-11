package p000;

import io.flutter.embedding.android.KeyboardMap;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mi1 implements Closeable {

    /* JADX INFO: renamed from: a */
    public final ll3 f10620a;

    /* JADX INFO: renamed from: b */
    public final ki1 f10621b;

    /* JADX INFO: renamed from: c */
    public final hh1 f10622c;

    public mi1(ll3 ll3Var) {
        this.f10620a = ll3Var;
        ki1 ki1Var = new ki1(ll3Var);
        this.f10621b = ki1Var;
        this.f10622c = new hh1(ki1Var);
    }

    /* JADX INFO: renamed from: L */
    public final void m7498L(j23 j23Var, int i, int i2) throws IOException {
        ms0 ms0Var;
        if (i != 4) {
            oi1.m8144c("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
            throw null;
        }
        if (i2 == 0) {
            oi1.m8144c("TYPE_RST_STREAM streamId == 0", new Object[0]);
            throw null;
        }
        int i3 = this.f10620a.readInt();
        ms0[] ms0VarArrValues = ms0.values();
        int length = ms0VarArrValues.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                ms0Var = null;
                break;
            }
            ms0Var = ms0VarArrValues[i4];
            if (ms0Var.f10776a == i3) {
                break;
            } else {
                i4++;
            }
        }
        if (ms0Var == null) {
            oi1.m8144c("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i3));
            throw null;
        }
        ((kx4) j23Var.f8126c).m6996q(1, i2, ms0Var);
        j64 j64VarM6331b = k23.m6661v(ms0Var).m6331b("Rst Stream");
        i64 i64Var = j64VarM6331b.f8230a;
        boolean z = i64Var == i64.CANCELLED || i64Var == i64.DEADLINE_EXCEEDED;
        synchronized (((k23) j23Var.f8128e).f8900k) {
            try {
                h23 h23Var = (h23) ((k23) j23Var.f8128e).f8903n.get(Integer.valueOf(i2));
                if (h23Var != null) {
                    jc4 jc4Var = h23Var.f6306l.f5532H;
                    ha3.f6472a.getClass();
                    ((k23) j23Var.f8128e).m6663i(i2, j64VarM6331b, ms0Var == ms0.REFUSED_STREAM ? k00.f8818b : k00.f8817a, z, null, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m7499Q(j23 j23Var, int i, byte b, int i2) throws IOException {
        boolean z;
        int i3 = 0;
        if (i2 != 0) {
            oi1.m8144c("TYPE_SETTINGS streamId != 0", new Object[0]);
            throw null;
        }
        if ((b & 1) != 0) {
            if (i == 0) {
                return;
            }
            oi1.m8144c("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            throw null;
        }
        if (i % 6 != 0) {
            oi1.m8144c("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
            throw null;
        }
        C2581nx c2581nx = new C2581nx(1);
        int i4 = 0;
        while (true) {
            short s = 4;
            if (i4 >= i) {
                ((kx4) j23Var.f8126c).m6997r(1, c2581nx);
                synchronized (((k23) j23Var.f8128e).f8900k) {
                    try {
                        if (c2581nx.m7883g(4)) {
                            ((k23) j23Var.f8128e).f8877C = c2581nx.f11434c[4];
                        }
                        if (c2581nx.m7883g(7)) {
                            int i5 = c2581nx.f11434c[7];
                            u96 u96Var = ((k23) j23Var.f8128e).f8899j;
                            if (i5 >= 0) {
                                int i6 = i5 - u96Var.f16848b;
                                u96Var.f16848b = i5;
                                for (e73 e73Var : ((k23) u96Var.f16849c).m6664j()) {
                                    e73Var.m3325a(i6);
                                }
                                z = i6 > 0;
                            } else {
                                u96Var.getClass();
                                C0522cg.m1952l(n32.m7629e(i5, "Invalid initial window size: "));
                            }
                        }
                        if (j23Var.f8125b) {
                            k23 k23Var = (k23) j23Var.f8128e;
                            pe6 pe6Var = k23Var.f8897h;
                            C3045yf c3045yf = k23Var.f8910u;
                            Iterator it = ((iz1) pe6Var.f13395c).f7653j.iterator();
                            if (it.hasNext()) {
                                it.next().getClass();
                                throw new ClassCastException();
                            }
                            k23Var.f8910u = c3045yf;
                            pe6 pe6Var2 = ((k23) j23Var.f8128e).f8897h;
                            iz1 iz1Var = (iz1) pe6Var2.f13395c;
                            iz1Var.f7652i.mo4751q(2, "READY");
                            iz1Var.f7654k.execute(new gz1(pe6Var2, i3));
                            j23Var.f8125b = false;
                        }
                        tt0 tt0Var = ((k23) j23Var.f8128e).f8898i;
                        kx4 kx4Var = tt0Var.f16489c;
                        if (kx4Var.m6992l()) {
                            ((Logger) kx4Var.f9527a).log((Level) kx4Var.f9528b, "OUTBOUND".concat(" SETTINGS: ack=true"));
                        }
                        try {
                            tt0Var.f16488b.m1438b(c2581nx);
                        } catch (IOException e) {
                            tt0Var.f16487a.m6669o(e);
                        }
                        if (z) {
                            ((k23) j23Var.f8128e).f8899j.m10345d();
                        }
                        ((k23) j23Var.f8128e).m6672s();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int i7 = c2581nx.f11433b;
                if (((i7 & 2) != 0 ? c2581nx.f11434c[1] : -1) >= 0) {
                    hh1 hh1Var = this.f10622c;
                    int i8 = (i7 & 2) != 0 ? c2581nx.f11434c[1] : -1;
                    hh1Var.f6610c = i8;
                    hh1Var.f6611d = i8;
                    int i9 = hh1Var.f6615h;
                    if (i8 < i9) {
                        if (i8 != 0) {
                            hh1Var.m4518a(i9 - i8);
                            return;
                        }
                        Arrays.fill(hh1Var.f6612e, (Object) null);
                        hh1Var.f6613f = hh1Var.f6612e.length - 1;
                        hh1Var.f6614g = 0;
                        hh1Var.f6615h = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            short s2 = this.f10620a.readShort();
            int i10 = this.f10620a.readInt();
            switch (s2) {
                case 1:
                case 6:
                    s = s2;
                    break;
                case 2:
                    if (i10 != 0 && i10 != 1) {
                        oi1.m8144c("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                        throw null;
                    }
                    s = s2;
                    break;
                    break;
                case 3:
                    break;
                case 4:
                    if (i10 < 0) {
                        oi1.m8144c("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                        throw null;
                    }
                    s = 7;
                    break;
                    break;
                case 5:
                    if (i10 < 16384 || i10 > 16777215) {
                        oi1.m8144c("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i10));
                        throw null;
                    }
                    s = s2;
                    break;
                    break;
                default:
                    continue;
                    i4 += 6;
                    break;
            }
            c2581nx.m7884i(s, i10);
            i4 += 6;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m7500b(j23 j23Var) throws IOException {
        boolean z;
        ti1 ti1Var;
        ms0 ms0Var;
        e73 e73Var;
        int i = 0;
        try {
            this.f10620a.mo1223d(9L);
            int iM8142a = oi1.m8142a(this.f10620a);
            if (iM8142a < 0 || iM8142a > 16384) {
                oi1.m8144c("FRAME_SIZE_ERROR: %s", Integer.valueOf(iM8142a));
                throw null;
            }
            byte b = (byte) (this.f10620a.readByte() & 255);
            byte b2 = (byte) (this.f10620a.readByte() & 255);
            int i2 = this.f10620a.readInt() & Integer.MAX_VALUE;
            Logger logger = oi1.f11844a;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(li1.m7242a(true, i2, iM8142a, b, b2));
            }
            switch (b) {
                case 0:
                    m7501i(j23Var, iM8142a, b2, i2);
                    return true;
                case 1:
                    m7503p(j23Var, iM8142a, b2, i2);
                    return true;
                case 2:
                    if (iM8142a != 5) {
                        oi1.m8144c("TYPE_PRIORITY length: %d != 5", Integer.valueOf(iM8142a));
                        throw null;
                    }
                    if (i2 == 0) {
                        oi1.m8144c("TYPE_PRIORITY streamId == 0", new Object[0]);
                        throw null;
                    }
                    ll3 ll3Var = this.f10620a;
                    ll3Var.readInt();
                    ll3Var.readByte();
                    return true;
                case 3:
                    m7498L(j23Var, iM8142a, i2);
                    return true;
                case 4:
                    m7499Q(j23Var, iM8142a, b2, i2);
                    return true;
                case 5:
                    m7504z(j23Var, iM8142a, b2, i2);
                    return true;
                case 6:
                    z = true;
                    if (iM8142a != 8) {
                        oi1.m8144c("TYPE_PING length != 8: %s", Integer.valueOf(iM8142a));
                        throw null;
                    }
                    if (i2 != 0) {
                        oi1.m8144c("TYPE_PING streamId != 0", new Object[0]);
                        throw null;
                    }
                    int i3 = this.f10620a.readInt();
                    int i4 = this.f10620a.readInt();
                    i = (b2 & 1) != 0 ? 1 : 0;
                    long j = (((long) i3) << 32) | (((long) i4) & KeyboardMap.kValueMask);
                    ((kx4) j23Var.f8126c).m6995p(1, j);
                    Object obj = ((k23) j23Var.f8128e).f8900k;
                    if (i != 0) {
                        synchronized (obj) {
                            try {
                                k23 k23Var = (k23) j23Var.f8128e;
                                ti1Var = k23Var.f8913x;
                                if (ti1Var != null) {
                                    long j2 = ti1Var.f16122a;
                                    if (j2 == j) {
                                        k23Var.f8913x = null;
                                    } else {
                                        Logger logger2 = k23.f8874Q;
                                        Level level = Level.WARNING;
                                        Locale locale = Locale.US;
                                        logger2.log(level, "Received unexpected ping ack. Expecting " + j2 + ", got " + j);
                                    }
                                } else {
                                    k23.f8874Q.warning("Received unexpected ping ack. No ping outstanding");
                                }
                                ti1Var = null;
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                        if (ti1Var != null) {
                            synchronized (ti1Var) {
                                try {
                                    if (!ti1Var.f16125d) {
                                        ti1Var.f16125d = true;
                                        long jM8756a = ti1Var.f16123b.m8756a();
                                        ti1Var.f16127f = jM8756a;
                                        LinkedHashMap linkedHashMap = ti1Var.f16124c;
                                        ti1Var.f16124c = null;
                                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                                            try {
                                                ((Executor) entry.getValue()).execute(new si1((a52) entry.getKey(), jM8756a));
                                            } catch (Throwable th2) {
                                                ti1.f16121g.log(Level.SEVERE, "Failed to execute PingCallback", th2);
                                            }
                                        }
                                    }
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            }
                        }
                        break;
                    } else {
                        synchronized (obj) {
                            ((k23) j23Var.f8128e).f8898i.m10127o(i3, i4, true);
                            break;
                        }
                    }
                    return z;
                case 7:
                    ll3 ll3Var2 = this.f10620a;
                    if (iM8142a < 8) {
                        oi1.m8144c("TYPE_GOAWAY length < 8: %s", Integer.valueOf(iM8142a));
                        throw null;
                    }
                    if (i2 != 0) {
                        oi1.m8144c("TYPE_GOAWAY streamId != 0", new Object[0]);
                        throw null;
                    }
                    int i5 = ll3Var2.readInt();
                    int i6 = ll3Var2.readInt();
                    int i7 = iM8142a - 8;
                    ms0[] ms0VarArrValues = ms0.values();
                    int length = ms0VarArrValues.length;
                    while (true) {
                        if (i < length) {
                            ms0Var = ms0VarArrValues[i];
                            if (ms0Var.f10776a != i6) {
                                i++;
                            }
                        } else {
                            ms0Var = null;
                        }
                    }
                    if (ms0Var == null) {
                        oi1.m8144c("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i6));
                        throw null;
                    }
                    C1545hu c1545huMo1218A = C1545hu.f6799d;
                    if (i7 > 0) {
                        c1545huMo1218A = ll3Var2.mo1218A(i7);
                    }
                    k23 k23Var2 = (k23) j23Var.f8128e;
                    ((kx4) j23Var.f8126c).m6994o(1, i5, ms0Var, c1545huMo1218A);
                    if (ms0Var == ms0.ENHANCE_YOUR_CALM) {
                        String strM4565s = c1545huMo1218A.m4565s();
                        k23.f8874Q.log(Level.WARNING, j23Var + ": Received GOAWAY with ENHANCE_YOUR_CALM. Debug data: " + strM4565s);
                        if ("too_many_pings".equals(strM4565s)) {
                            k23Var2.f8884J.run();
                        }
                    }
                    long j3 = ms0Var.f10776a;
                    jf1[] jf1VarArr = jf1.f8388d;
                    jf1 jf1Var = (j3 >= ((long) jf1VarArr.length) || j3 < 0) ? null : jf1VarArr[(int) j3];
                    j64 j64VarM6331b = (jf1Var == null ? j64.m6328d(jf1.f8387c.f8391b.f8230a.f7010a).m6334h("Unrecognized HTTP/2 error code: " + j3) : jf1Var.f8391b).m6331b("Received Goaway");
                    if (c1545huMo1218A.mo3213d() > 0) {
                        j64VarM6331b = j64VarM6331b.m6331b(c1545huMo1218A.m4565s());
                    }
                    Map map = k23.f8873P;
                    k23Var2.m6671r(i5, null, j64VarM6331b);
                    return true;
                case 8:
                    if (iM8142a != 4) {
                        oi1.m8144c("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(iM8142a));
                        throw null;
                    }
                    long j4 = ((long) this.f10620a.readInt()) & 2147483647L;
                    if (j4 == 0) {
                        oi1.m8144c("windowSizeIncrement was 0", new Object[0]);
                        throw null;
                    }
                    ((kx4) j23Var.f8126c).m6998s(1, i2, j4);
                    k23 k23Var3 = (k23) j23Var.f8128e;
                    if (j4 == 0) {
                        if (i2 == 0) {
                            k23.m6658f(k23Var3, "Received 0 flow control window increment.");
                            return true;
                        }
                        k23Var3.m6663i(i2, j64.f8226n.m6334h("Received 0 flow control window increment."), k00.f8817a, false, ms0.PROTOCOL_ERROR, null);
                        return true;
                    }
                    z = true;
                    synchronized (k23Var3.f8900k) {
                        k23 k23Var4 = (k23) j23Var.f8128e;
                        try {
                            if (i2 == 0) {
                                k23Var4.f8899j.m10344c(null, (int) j4);
                                return true;
                            }
                            h23 h23Var = (h23) k23Var4.f8903n.get(Integer.valueOf(i2));
                            k23 k23Var5 = (k23) j23Var.f8128e;
                            if (h23Var != null) {
                                u96 u96Var = k23Var5.f8899j;
                                g23 g23Var = h23Var.f6306l;
                                synchronized (g23Var.f5557v) {
                                    e73Var = g23Var.f5533I;
                                    break;
                                }
                                u96Var.m10344c(e73Var, (int) j4);
                            } else if (!k23Var5.m6667m(i2)) {
                                i = 1;
                            }
                            if (i != 0) {
                                k23.m6658f((k23) j23Var.f8128e, "Received window_update for unknown stream: " + i2);
                                return true;
                            }
                            return z;
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                default:
                    this.f10620a.skip(iM8142a);
                    return true;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f10620a.close();
    }

    /* JADX INFO: renamed from: i */
    public final void m7501i(j23 j23Var, int i, byte b, int i2) throws IOException {
        h23 h23Var;
        boolean z = (b & 1) != 0;
        if ((b & 32) != 0) {
            oi1.m8144c("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
            throw null;
        }
        short s = (b & 8) != 0 ? (short) (this.f10620a.readByte() & 255) : (short) 0;
        int iM8143b = oi1.m8143b(i, b, s);
        ll3 ll3Var = this.f10620a;
        ((kx4) j23Var.f8126c).m6993n(1, i2, ll3Var.f10045b, iM8143b, z);
        k23 k23Var = (k23) j23Var.f8128e;
        synchronized (k23Var.f8900k) {
            h23Var = (h23) k23Var.f8903n.get(Integer.valueOf(i2));
        }
        if (h23Var == null) {
            boolean zM6667m = ((k23) j23Var.f8128e).m6667m(i2);
            k23 k23Var2 = (k23) j23Var.f8128e;
            if (zM6667m) {
                synchronized (k23Var2.f8900k) {
                    ((k23) j23Var.f8128e).f8898i.m10128p(i2, ms0.STREAM_CLOSED);
                }
                ll3Var.skip(iM8143b);
            } else {
                k23.m6658f(k23Var2, "Received data for unknown stream: " + i2);
            }
            this.f10620a.skip(s);
        }
        long j = iM8143b;
        ll3Var.mo1223d(j);
        C2714qs c2714qs = new C2714qs();
        c2714qs.mo3071v(j, ll3Var.f10045b);
        jc4 jc4Var = h23Var.f6306l.f5532H;
        ha3.f6472a.getClass();
        synchronized (((k23) j23Var.f8128e).f8900k) {
            h23Var.f6306l.m4003j(i - iM8143b, c2714qs, z);
        }
        k23 k23Var3 = (k23) j23Var.f8128e;
        int i3 = k23Var3.f8908s + i;
        k23Var3.f8908s = i3;
        if (i3 >= k23Var3.f8895f * 0.5f) {
            synchronized (k23Var3.f8900k) {
                k23 k23Var4 = (k23) j23Var.f8128e;
                k23Var4.f8898i.m10129z(0, k23Var4.f8908s);
            }
            ((k23) j23Var.f8128e).f8908s = 0;
        }
        this.f10620a.skip(s);
    }

    /* JADX INFO: renamed from: o */
    public final ArrayList m7502o(int i, short s, byte b, int i2) throws IOException {
        ki1 ki1Var = this.f10621b;
        ki1Var.f9254e = i;
        ki1Var.f9251b = i;
        ki1Var.f9255f = s;
        ki1Var.f9252c = b;
        ki1Var.f9253d = i2;
        hh1 hh1Var = this.f10622c;
        ll3 ll3Var = hh1Var.f6609b;
        ArrayList arrayList = hh1Var.f6608a;
        while (!ll3Var.mo1224e()) {
            byte b2 = ll3Var.readByte();
            int i3 = b2 & 255;
            if (i3 == 128) {
                gu0.m4318i("index == 0");
                return null;
            }
            if ((b2 & 128) == 128) {
                int iM4522e = hh1Var.m4522e(i3, 127);
                int i4 = iM4522e - 1;
                if (i4 >= 0) {
                    dg1[] dg1VarArr = jh1.f8454b;
                    if (i4 <= dg1VarArr.length - 1) {
                        arrayList.add(dg1VarArr[i4]);
                    }
                }
                int length = hh1Var.f6613f + 1 + (i4 - jh1.f8454b.length);
                if (length >= 0) {
                    dg1[] dg1VarArr2 = hh1Var.f6612e;
                    if (length <= dg1VarArr2.length - 1) {
                        arrayList.add(dg1VarArr2[length]);
                    }
                }
                gu0.m4318i(n32.m7629e(iM4522e, "Header index too large "));
                return null;
            }
            if (i3 == 64) {
                C1545hu c1545huM4521d = hh1Var.m4521d();
                jh1.m6503a(c1545huM4521d);
                hh1Var.m4520c(new dg1(c1545huM4521d, hh1Var.m4521d()));
            } else if ((b2 & 64) == 64) {
                hh1Var.m4520c(new dg1(hh1Var.m4519b(hh1Var.m4522e(i3, 63) - 1), hh1Var.m4521d()));
            } else if ((b2 & 32) == 32) {
                int iM4522e2 = hh1Var.m4522e(i3, 31);
                hh1Var.f6611d = iM4522e2;
                if (iM4522e2 < 0 || iM4522e2 > hh1Var.f6610c) {
                    qg1.m9197e(hh1Var.f6611d, "Invalid dynamic table size update ");
                    return null;
                }
                int i5 = hh1Var.f6615h;
                if (iM4522e2 < i5) {
                    if (iM4522e2 == 0) {
                        Arrays.fill(hh1Var.f6612e, (Object) null);
                        hh1Var.f6613f = hh1Var.f6612e.length - 1;
                        hh1Var.f6614g = 0;
                        hh1Var.f6615h = 0;
                    } else {
                        hh1Var.m4518a(i5 - iM4522e2);
                    }
                }
            } else if (i3 == 16 || i3 == 0) {
                C1545hu c1545huM4521d2 = hh1Var.m4521d();
                jh1.m6503a(c1545huM4521d2);
                arrayList.add(new dg1(c1545huM4521d2, hh1Var.m4521d()));
            } else {
                arrayList.add(new dg1(hh1Var.m4519b(hh1Var.m4522e(i3, 15) - 1), hh1Var.m4521d()));
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        return arrayList2;
    }

    /* JADX INFO: renamed from: p */
    public final void m7503p(j23 j23Var, int i, byte b, int i2) throws IOException {
        j64 j64VarM6334h = null;
        boolean z = false;
        if (i2 == 0) {
            oi1.m8144c("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
            throw null;
        }
        boolean z2 = (b & 1) != 0;
        short s = (b & 8) != 0 ? (short) (this.f10620a.readByte() & 255) : (short) 0;
        if ((b & 32) != 0) {
            ll3 ll3Var = this.f10620a;
            ll3Var.readInt();
            ll3Var.readByte();
            i -= 5;
        }
        ArrayList arrayListM7502o = m7502o(oi1.m8143b(i, b, s), s, b, i2);
        kx4 kx4Var = (kx4) j23Var.f8126c;
        if (kx4Var.m6992l()) {
            ((Logger) kx4Var.f9527a).log((Level) kx4Var.f9528b, "INBOUND HEADERS: streamId=" + i2 + " headers=" + arrayListM7502o + " endStream=" + z2);
        }
        if (((k23) j23Var.f8128e).f8885K != Integer.MAX_VALUE) {
            long jMo3213d = 0;
            for (int i3 = 0; i3 < arrayListM7502o.size(); i3++) {
                dg1 dg1Var = (dg1) arrayListM7502o.get(i3);
                jMo3213d += (long) (dg1Var.f3659b.mo3213d() + dg1Var.f3658a.mo3213d() + 32);
            }
            int iMin = (int) Math.min(jMo3213d, 2147483647L);
            int i4 = ((k23) j23Var.f8128e).f8885K;
            if (iMin > i4) {
                j64 j64Var = j64.f8223k;
                Locale locale = Locale.US;
                j64VarM6334h = j64Var.m6334h("Response " + (z2 ? "trailer" : "header") + " metadata larger than " + i4 + ": " + iMin);
            }
        }
        synchronized (((k23) j23Var.f8128e).f8900k) {
            try {
                h23 h23Var = (h23) ((k23) j23Var.f8128e).f8903n.get(Integer.valueOf(i2));
                if (h23Var == null) {
                    if (((k23) j23Var.f8128e).m6667m(i2)) {
                        ((k23) j23Var.f8128e).f8898i.m10128p(i2, ms0.STREAM_CLOSED);
                    } else {
                        z = true;
                    }
                } else if (j64VarM6334h == null) {
                    jc4 jc4Var = h23Var.f6306l.f5532H;
                    ha3.f6472a.getClass();
                    h23Var.f6306l.m4004k(arrayListM7502o, z2);
                } else {
                    if (!z2) {
                        ((k23) j23Var.f8128e).f8898i.m10128p(i2, ms0.CANCEL);
                    }
                    h23Var.f6306l.m4006m(j64VarM6334h, false, new fl2());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            k23.m6658f((k23) j23Var.f8128e, "Received header for unknown stream: " + i2);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m7504z(j23 j23Var, int i, byte b, int i2) throws IOException {
        if (i2 == 0) {
            oi1.m8144c("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
            throw null;
        }
        short s = (b & 8) != 0 ? (short) (this.f10620a.readByte() & 255) : (short) 0;
        int i3 = this.f10620a.readInt() & Integer.MAX_VALUE;
        ArrayList arrayListM7502o = m7502o(oi1.m8143b(i - 4, b, s), s, b, i2);
        kx4 kx4Var = (kx4) j23Var.f8126c;
        if (kx4Var.m6992l()) {
            ((Logger) kx4Var.f9527a).log((Level) kx4Var.f9528b, "INBOUND PUSH_PROMISE: streamId=" + i2 + " promisedStreamId=" + i3 + " headers=" + arrayListM7502o);
        }
        synchronized (((k23) j23Var.f8128e).f8900k) {
            ((k23) j23Var.f8128e).f8898i.m10128p(i2, ms0.PROTOCOL_ERROR);
        }
    }
}
