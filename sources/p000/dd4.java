package p000;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class dd4 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3600b = AtomicIntegerFieldUpdater.newUpdater(dd4.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a */
    public kt0[] f3601a;

    /* JADX INFO: renamed from: a */
    public final void m3053a(kt0 kt0Var) {
        kt0Var.m6920c((lt0) this);
        kt0[] kt0VarArr = this.f3601a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f3600b;
        if (kt0VarArr == null) {
            kt0VarArr = new kt0[4];
            this.f3601a = kt0VarArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= kt0VarArr.length) {
            kt0VarArr = (kt0[]) Arrays.copyOf(kt0VarArr, atomicIntegerFieldUpdater.get(this) * 2);
            this.f3601a = kt0VarArr;
        }
        int i = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i + 1);
        kt0VarArr[i] = kt0Var;
        kt0Var.f9441b = i;
        m3055c(i);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[LOOP:0: B:9:0x003a->B:21:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007a A[EDGE_INSN: B:24:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[EDGE_INSN: B:25:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final kt0 m3054b(int i) {
        int i2;
        int i3;
        Object[] objArr;
        int i4;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.f3601a;
        objArr2.getClass();
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f3600b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i < atomicIntegerFieldUpdater.get(this)) {
            m3056d(i, atomicIntegerFieldUpdater.get(this));
            int i5 = (i - 1) / 2;
            if (i > 0) {
                kt0 kt0Var = objArr2[i];
                kt0Var.getClass();
                Object obj2 = objArr2[i5];
                obj2.getClass();
                if (kt0Var.compareTo(obj2) < 0) {
                    m3056d(i, i5);
                    m3055c(i5);
                } else {
                    while (true) {
                        i2 = i * 2;
                        i3 = i2 + 1;
                        if (i3 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        objArr = this.f3601a;
                        objArr.getClass();
                        i4 = i2 + 2;
                        if (i4 < atomicIntegerFieldUpdater.get(this)) {
                            comparable3 = objArr[i4];
                            comparable3.getClass();
                            obj = objArr[i3];
                            obj.getClass();
                            if (comparable3.compareTo(obj) >= 0) {
                                i4 = i3;
                            }
                        } else {
                            i4 = i3;
                        }
                        comparable = objArr[i];
                        comparable.getClass();
                        comparable2 = objArr[i4];
                        comparable2.getClass();
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        m3056d(i, i4);
                        i = i4;
                    }
                }
            } else {
                while (true) {
                    i2 = i * 2;
                    i3 = i2 + 1;
                    if (i3 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    objArr = this.f3601a;
                    objArr.getClass();
                    i4 = i2 + 2;
                    if (i4 < atomicIntegerFieldUpdater.get(this)) {
                        comparable3 = objArr[i4];
                        comparable3.getClass();
                        obj = objArr[i3];
                        obj.getClass();
                        if (comparable3.compareTo(obj) >= 0) {
                            i4 = i3;
                        }
                    } else {
                        i4 = i3;
                    }
                    comparable = objArr[i];
                    comparable.getClass();
                    comparable2 = objArr[i4];
                    comparable2.getClass();
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    m3056d(i, i4);
                    i = i4;
                }
            }
        }
        kt0 kt0Var2 = objArr2[atomicIntegerFieldUpdater.get(this)];
        kt0Var2.getClass();
        kt0Var2.m6920c(null);
        kt0Var2.f9441b = -1;
        objArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return kt0Var2;
    }

    /* JADX INFO: renamed from: c */
    public final void m3055c(int i) {
        while (i > 0) {
            kt0[] kt0VarArr = this.f3601a;
            kt0VarArr.getClass();
            int i2 = (i - 1) / 2;
            kt0 kt0Var = kt0VarArr[i2];
            kt0Var.getClass();
            kt0 kt0Var2 = kt0VarArr[i];
            kt0Var2.getClass();
            if (kt0Var.compareTo(kt0Var2) <= 0) {
                return;
            }
            m3056d(i, i2);
            i = i2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3056d(int i, int i2) {
        kt0[] kt0VarArr = this.f3601a;
        kt0VarArr.getClass();
        kt0 kt0Var = kt0VarArr[i2];
        kt0Var.getClass();
        kt0 kt0Var2 = kt0VarArr[i];
        kt0Var2.getClass();
        kt0VarArr[i] = kt0Var;
        kt0VarArr[i2] = kt0Var2;
        kt0Var.f9441b = i;
        kt0Var2.f9441b = i2;
    }
}
