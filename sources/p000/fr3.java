package p000;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fr3 implements oa4, na4 {
    public static final er3 Companion = new er3();

    /* JADX INFO: renamed from: x */
    public static final TreeMap f5343x = new TreeMap();

    /* JADX INFO: renamed from: a */
    public final int f5344a;

    /* JADX INFO: renamed from: b */
    public volatile String f5345b;

    /* JADX INFO: renamed from: c */
    public final long[] f5346c;

    /* JADX INFO: renamed from: d */
    public final double[] f5347d;

    /* JADX INFO: renamed from: e */
    public final String[] f5348e;

    /* JADX INFO: renamed from: f */
    public final byte[][] f5349f;

    /* JADX INFO: renamed from: v */
    public final int[] f5350v;

    /* JADX INFO: renamed from: w */
    public int f5351w;

    public fr3(int i) {
        this.f5344a = i;
        int i2 = i + 1;
        this.f5350v = new int[i2];
        this.f5346c = new long[i2];
        this.f5347d = new double[i2];
        this.f5348e = new String[i2];
        this.f5349f = new byte[i2][];
    }

    /* JADX INFO: renamed from: o */
    public static final fr3 m3858o(int i, String str) {
        Companion.getClass();
        TreeMap treeMap = f5343x;
        synchronized (treeMap) {
            Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i));
            if (entryCeilingEntry == null) {
                Unit unit = Unit.INSTANCE;
                fr3 fr3Var = new fr3(i);
                fr3Var.f5345b = str;
                fr3Var.f5351w = i;
                return fr3Var;
            }
            treeMap.remove(entryCeilingEntry.getKey());
            fr3 fr3Var2 = (fr3) entryCeilingEntry.getValue();
            fr3Var2.getClass();
            fr3Var2.f5345b = str;
            fr3Var2.f5351w = i;
            return fr3Var2;
        }
    }

    @Override // p000.na4
    /* JADX INFO: renamed from: B */
    public final void mo3859B(int i, String str) {
        str.getClass();
        this.f5350v[i] = 4;
        this.f5348e[i] = str;
    }

    @Override // p000.na4
    /* JADX INFO: renamed from: G */
    public final void mo3860G(int i, long j) {
        this.f5350v[i] = 2;
        this.f5346c[i] = j;
    }

    @Override // p000.na4
    /* JADX INFO: renamed from: H */
    public final void mo3861H(int i, byte[] bArr) {
        this.f5350v[i] = 5;
        this.f5349f[i] = bArr;
    }

    @Override // p000.na4
    /* JADX INFO: renamed from: N */
    public final void mo3862N(int i) {
        this.f5350v[i] = 1;
    }

    @Override // p000.oa4
    /* JADX INFO: renamed from: b */
    public final String mo3863b() {
        String str = this.f5345b;
        if (str != null) {
            return str;
        }
        C0522cg.m1953m("Required value was null.");
        return null;
    }

    @Override // p000.na4
    /* JADX INFO: renamed from: g */
    public final void mo3864g(int i, double d) {
        this.f5350v[i] = 3;
        this.f5347d[i] = d;
    }

    @Override // p000.oa4
    /* JADX INFO: renamed from: i */
    public final void mo3865i(na4 na4Var) {
        int i = this.f5351w;
        if (1 > i) {
            return;
        }
        int i2 = 1;
        while (true) {
            int i3 = this.f5350v[i2];
            if (i3 == 1) {
                na4Var.mo3862N(i2);
            } else if (i3 == 2) {
                na4Var.mo3860G(i2, this.f5346c[i2]);
            } else if (i3 == 3) {
                na4Var.mo3864g(i2, this.f5347d[i2]);
            } else if (i3 == 4) {
                String str = this.f5348e[i2];
                if (str == null) {
                    C0522cg.m1952l("Required value was null.");
                    return;
                }
                na4Var.mo3859B(i2, str);
            } else if (i3 == 5) {
                byte[] bArr = this.f5349f[i2];
                if (bArr == null) {
                    C0522cg.m1952l("Required value was null.");
                    return;
                }
                na4Var.mo3861H(i2, bArr);
            }
            if (i2 == i) {
                return;
            } else {
                i2++;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m3866p() {
        TreeMap treeMap = f5343x;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f5344a), this);
            Companion.getClass();
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                it.getClass();
                while (true) {
                    int i = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i;
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
