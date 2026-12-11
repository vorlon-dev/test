package p000;

import io.flutter.embedding.android.KeyboardMap;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class l13 {

    /* JADX INFO: renamed from: a */
    public transient Object[] f9606a;

    /* JADX INFO: renamed from: b */
    public transient int[] f9607b;

    /* JADX INFO: renamed from: c */
    public transient int f9608c;

    /* JADX INFO: renamed from: d */
    public transient int[] f9609d;

    /* JADX INFO: renamed from: e */
    public transient long[] f9610e;

    /* JADX INFO: renamed from: f */
    public transient float f9611f;

    /* JADX INFO: renamed from: g */
    public transient int f9612g;

    /* JADX INFO: renamed from: a */
    public final void m7036a(int i) {
        if (i > this.f9610e.length) {
            m7041f(i);
        }
        if (i >= this.f9612g) {
            m7042g(Math.max(2, Integer.highestOneBit(i - 1) << 1));
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m7037b(Object obj) {
        int iM7038c = m7038c(obj);
        if (iM7038c == -1) {
            return 0;
        }
        return this.f9607b[iM7038c];
    }

    /* JADX INFO: renamed from: c */
    public final int m7038c(Object obj) {
        int iM10776q = vx5.m10776q(obj);
        int[] iArr = this.f9609d;
        int i = iArr[(iArr.length - 1) & iM10776q];
        while (i != -1) {
            long j = this.f9610e[i];
            if (((int) (j >>> 32)) == iM10776q && tx3.m10184l(obj, this.f9606a[i])) {
                return i;
            }
            i = (int) j;
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m7039d(int i) {
        jd1.m6443o(i >= 0, "Initial capacity must be non-negative");
        int iMax = Math.max(i, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax > ((int) (1.0d * ((double) iHighestOneBit))) && (iHighestOneBit = iHighestOneBit << 1) <= 0) {
            iHighestOneBit = 1073741824;
        }
        int[] iArr = new int[iHighestOneBit];
        Arrays.fill(iArr, -1);
        this.f9609d = iArr;
        this.f9611f = 1.0f;
        this.f9606a = new Object[i];
        this.f9607b = new int[i];
        long[] jArr = new long[i];
        Arrays.fill(jArr, -1L);
        this.f9610e = jArr;
        this.f9612g = Math.max(1, (int) (iHighestOneBit * 1.0f));
    }

    /* JADX INFO: renamed from: e */
    public final void m7040e(int i, Object obj) {
        long j;
        if (i <= 0) {
            C0522cg.m1952l(n32.m7629e(i, "count must be positive but was: "));
            return;
        }
        long[] jArr = this.f9610e;
        Object[] objArr = this.f9606a;
        int[] iArr = this.f9607b;
        int iM10776q = vx5.m10776q(obj);
        int[] iArr2 = this.f9609d;
        int length = (iArr2.length - 1) & iM10776q;
        int i2 = this.f9608c;
        int i3 = iArr2[length];
        if (i3 == -1) {
            iArr2[length] = i2;
            j = KeyboardMap.kValueMask;
        } else {
            while (true) {
                long j2 = jArr[i3];
                j = KeyboardMap.kValueMask;
                if (((int) (j2 >>> 32)) == iM10776q && tx3.m10184l(obj, objArr[i3])) {
                    int i4 = iArr[i3];
                    iArr[i3] = i;
                    return;
                } else {
                    int i5 = (int) j2;
                    if (i5 == -1) {
                        jArr[i3] = ((-4294967296L) & j2) | (((long) i2) & KeyboardMap.kValueMask);
                        break;
                    }
                    i3 = i5;
                }
            }
        }
        if (i2 == Integer.MAX_VALUE) {
            C0522cg.m1953m("Cannot contain more than Integer.MAX_VALUE elements!");
            return;
        }
        int i6 = i2 + 1;
        int length2 = this.f9610e.length;
        if (i6 > length2) {
            int iMax = Math.max(1, length2 >>> 1) + length2;
            int i7 = iMax >= 0 ? iMax : Integer.MAX_VALUE;
            if (i7 != length2) {
                m7041f(i7);
            }
        }
        this.f9610e[i2] = (((long) iM10776q) << 32) | j;
        this.f9606a[i2] = obj;
        this.f9607b[i2] = i;
        this.f9608c = i6;
        if (i2 >= this.f9612g) {
            m7042g(this.f9609d.length * 2);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7041f(int i) {
        this.f9606a = Arrays.copyOf(this.f9606a, i);
        this.f9607b = Arrays.copyOf(this.f9607b, i);
        long[] jArr = this.f9610e;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i);
        if (i > length) {
            Arrays.fill(jArrCopyOf, length, i, -1L);
        }
        this.f9610e = jArrCopyOf;
    }

    /* JADX INFO: renamed from: g */
    public final void m7042g(int i) {
        if (this.f9609d.length >= 1073741824) {
            this.f9612g = Integer.MAX_VALUE;
            return;
        }
        int i2 = ((int) (i * this.f9611f)) + 1;
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        long[] jArr = this.f9610e;
        int i3 = i - 1;
        for (int i4 = 0; i4 < this.f9608c; i4++) {
            int i5 = (int) (jArr[i4] >>> 32);
            int i6 = i5 & i3;
            int i7 = iArr[i6];
            iArr[i6] = i4;
            jArr[i4] = (((long) i5) << 32) | (((long) i7) & KeyboardMap.kValueMask);
        }
        this.f9612g = i2;
        this.f9609d = iArr;
    }
}
