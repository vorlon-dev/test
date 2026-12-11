package p000;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Unit;

/* JADX INFO: renamed from: hf */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1528hf implements x34 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6581a;

    /* JADX INFO: renamed from: b */
    public final Object f6582b;

    /* JADX INFO: renamed from: c */
    public final Object f6583c;

    public /* synthetic */ C1528hf(int i, Object obj, Object obj2) {
        this.f6581a = i;
        this.f6582b = obj;
        this.f6583c = obj2;
    }

    @Override // p000.x34
    /* JADX INFO: renamed from: c */
    public final ze4 mo3070c() {
        switch (this.f6581a) {
            case 0:
                return (e44) this.f6582b;
            default:
                return (ze4) this.f6583c;
        }
    }

    @Override // p000.x34, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i = this.f6581a;
        Object obj = this.f6582b;
        switch (i) {
            case 0:
                e44 e44Var = (e44) obj;
                C1528hf c1528hf = (C1528hf) this.f6583c;
                e44Var.m6751j();
                try {
                    try {
                        c1528hf.close();
                        Unit unit = Unit.INSTANCE;
                        if (e44Var.m6752k()) {
                            throw e44Var.m3299m(null);
                        }
                        return;
                    } catch (IOException e) {
                        if (!e44Var.m6752k()) {
                            throw e;
                        }
                        throw e44Var.m3299m(e);
                    }
                } catch (Throwable th) {
                    e44Var.m6752k();
                    throw th;
                }
            default:
                ((OutputStream) obj).close();
                return;
        }
    }

    @Override // p000.x34, java.io.Flushable
    public final void flush() throws IOException {
        int i = this.f6581a;
        Object obj = this.f6582b;
        switch (i) {
            case 0:
                e44 e44Var = (e44) obj;
                C1528hf c1528hf = (C1528hf) this.f6583c;
                e44Var.m6751j();
                try {
                    try {
                        c1528hf.flush();
                        Unit unit = Unit.INSTANCE;
                        if (e44Var.m6752k()) {
                            throw e44Var.m3299m(null);
                        }
                        return;
                    } catch (IOException e) {
                        if (!e44Var.m6752k()) {
                            throw e;
                        }
                        throw e44Var.m3299m(e);
                    }
                } catch (Throwable th) {
                    e44Var.m6752k();
                    throw th;
                }
            default:
                ((OutputStream) obj).flush();
                return;
        }
    }

    public final String toString() {
        switch (this.f6581a) {
            case 0:
                return "AsyncTimeout.sink(" + ((C1528hf) this.f6583c) + ')';
            default:
                return "sink(" + ((OutputStream) this.f6582b) + ')';
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009c A[LOOP:1: B:12:0x0064->B:25:0x009c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x009e A[SYNTHETIC] */
    @Override // p000.x34
    /* JADX INFO: renamed from: v */
    public final void mo3071v(long j, C2714qs c2714qs) {
        long j2;
        e44 e44Var;
        int i = this.f6581a;
        Object obj = this.f6582b;
        Object obj2 = this.f6583c;
        switch (i) {
            case 0:
                AbstractC2606oe.m8082f(c2714qs.f14365b, 0L, j);
                for (long j3 = j; j3 > 0; j3 -= j2) {
                    yv3 yv3Var = c2714qs.f14364a;
                    yv3Var.getClass();
                    j2 = 0;
                    try {
                        try {
                            while (j2 < PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                                j2 += (long) (yv3Var.f20043c - yv3Var.f20042b);
                                if (j2 >= j3) {
                                    j2 = j3;
                                    e44Var = (e44) obj;
                                    C1528hf c1528hf = (C1528hf) obj2;
                                    e44Var.m6751j();
                                    c1528hf.mo3071v(j2, c2714qs);
                                    Unit unit = Unit.INSTANCE;
                                    if (!e44Var.m6752k()) {
                                        throw e44Var.m3299m(null);
                                    }
                                } else {
                                    yv3Var = yv3Var.f20046f;
                                    yv3Var.getClass();
                                }
                            }
                            c1528hf.mo3071v(j2, c2714qs);
                            Unit unit2 = Unit.INSTANCE;
                            if (!e44Var.m6752k()) {
                                throw e44Var.m3299m(null);
                            }
                        } catch (IOException e) {
                            if (!e44Var.m6752k()) {
                                throw e;
                            }
                            throw e44Var.m3299m(e);
                        }
                    } catch (Throwable th) {
                        e44Var.m6752k();
                        throw th;
                    }
                    e44Var = (e44) obj;
                    C1528hf c1528hf2 = (C1528hf) obj2;
                    e44Var.m6751j();
                }
                return;
            default:
                AbstractC2606oe.m8082f(c2714qs.f14365b, 0L, j);
                long j4 = j;
                while (j4 > 0) {
                    ((ze4) obj2).mo6319f();
                    yv3 yv3Var2 = c2714qs.f14364a;
                    yv3Var2.getClass();
                    int iMin = (int) Math.min(j4, yv3Var2.f20043c - yv3Var2.f20042b);
                    ((OutputStream) obj).write(yv3Var2.f20041a, yv3Var2.f20042b, iMin);
                    int i2 = yv3Var2.f20042b + iMin;
                    yv3Var2.f20042b = i2;
                    long j5 = iMin;
                    j4 -= j5;
                    c2714qs.f14365b -= j5;
                    if (i2 == yv3Var2.f20043c) {
                        c2714qs.f14364a = yv3Var2.m11762a();
                        bw3.m1665a(yv3Var2);
                    }
                }
                return;
        }
    }
}
