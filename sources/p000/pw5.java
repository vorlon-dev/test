package p000;

import android.os.Bundle;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pw5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13734a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AtomicReference f13735b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ zx5 f13736c;

    public pw5(zx5 zx5Var, AtomicReference atomicReference, int i) {
        this.f13734a = i;
        switch (i) {
            case 1:
                this.f13735b = atomicReference;
                Objects.requireNonNull(zx5Var);
                this.f13736c = zx5Var;
                break;
            case 2:
                this.f13735b = atomicReference;
                Objects.requireNonNull(zx5Var);
                this.f13736c = zx5Var;
                break;
            case 3:
                this.f13735b = atomicReference;
                Objects.requireNonNull(zx5Var);
                this.f13736c = zx5Var;
                break;
            case 4:
                this.f13735b = atomicReference;
                Objects.requireNonNull(zx5Var);
                this.f13736c = zx5Var;
                break;
            default:
                this.f13735b = atomicReference;
                Objects.requireNonNull(zx5Var);
                this.f13736c = zx5Var;
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m9012a() {
        AtomicReference atomicReference = this.f13735b;
        synchronized (atomicReference) {
            try {
                try {
                    gu5 gu5Var = (gu5) this.f13736c.f19021a;
                    atomicReference.set(Double.valueOf(gu5Var.f6168d.m3629Y(gu5Var.m4333r().m6579U(), tq5.f16402e0)));
                    this.f13735b.notify();
                } catch (Throwable th) {
                    this.f13735b.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13734a) {
            case 0:
                AtomicReference atomicReference = this.f13735b;
                synchronized (atomicReference) {
                    try {
                        try {
                            gu5 gu5Var = (gu5) this.f13736c.f19021a;
                            atomicReference.set(Boolean.valueOf(gu5Var.f6168d.m3630Z(gu5Var.m4333r().m6579U(), tq5.f16390a0)));
                            this.f13735b.notify();
                        } catch (Throwable th) {
                            throw th;
                        }
                    } catch (Throwable th2) {
                        this.f13735b.notify();
                        throw th2;
                    }
                }
                return;
            case 1:
                AtomicReference atomicReference2 = this.f13735b;
                synchronized (atomicReference2) {
                    try {
                        try {
                            gu5 gu5Var2 = (gu5) this.f13736c.f19021a;
                            atomicReference2.set(gu5Var2.f6168d.m3626V(gu5Var2.m4333r().m6579U(), tq5.f16393b0));
                            this.f13735b.notify();
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        this.f13735b.notify();
                        throw th4;
                    }
                }
                return;
            case 2:
                AtomicReference atomicReference3 = this.f13735b;
                synchronized (atomicReference3) {
                    try {
                        try {
                            gu5 gu5Var3 = (gu5) this.f13736c.f19021a;
                            atomicReference3.set(Long.valueOf(gu5Var3.f6168d.m3627W(gu5Var3.m4333r().m6579U(), tq5.f16396c0)));
                            this.f13735b.notify();
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    } catch (Throwable th6) {
                        this.f13735b.notify();
                        throw th6;
                    }
                }
                return;
            case 3:
                AtomicReference atomicReference4 = this.f13735b;
                synchronized (atomicReference4) {
                    try {
                        try {
                            gu5 gu5Var4 = (gu5) this.f13736c.f19021a;
                            atomicReference4.set(Integer.valueOf(gu5Var4.f6168d.m3628X(gu5Var4.m4333r().m6579U(), tq5.f16399d0)));
                            this.f13735b.notify();
                        } catch (Throwable th7) {
                            this.f13735b.notify();
                            throw th7;
                        }
                    } catch (Throwable th8) {
                        throw th8;
                    }
                }
                return;
            case 4:
                m9012a();
                return;
            case 5:
                zx5 zx5Var = this.f13736c;
                bt5 bt5Var = ((gu5) zx5Var.f19021a).f6169e;
                gu5.m4321k(bt5Var);
                Bundle bundleM1703t = bt5Var.f1732C.m1703t();
                a16 a16VarM4331p = ((gu5) zx5Var.f19021a).m4331p();
                AtomicReference atomicReference5 = this.f13735b;
                a16VarM4331p.mo1242N();
                a16VarM4331p.m11056P();
                a16VarM4331p.m104c0(new RunnableC2679q(a16VarM4331p, atomicReference5, a16VarM4331p.m106e0(false), bundleM1703t, 13, false));
                return;
            default:
                a16 a16VarM4331p2 = ((gu5) this.f13736c.f19021a).m4331p();
                c36 c36VarM1827i = c36.m1827i(ny5.SGTM_CLIENT);
                AtomicReference atomicReference6 = this.f13735b;
                a16VarM4331p2.mo1242N();
                a16VarM4331p2.m11056P();
                a16VarM4331p2.m104c0(new RunnableC2679q(a16VarM4331p2, atomicReference6, a16VarM4331p2.m106e0(false), c36VarM1827i, 14, false));
                return;
        }
    }

    public /* synthetic */ pw5(zx5 zx5Var, AtomicReference atomicReference, int i, boolean z) {
        this.f13734a = i;
        this.f13736c = zx5Var;
        this.f13735b = atomicReference;
    }
}
