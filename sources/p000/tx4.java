package p000;

import com.google.firebase.firestore.FirebaseFirestoreSettings;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tx4 {
    public static final rx4 Companion = new rx4();

    /* JADX INFO: renamed from: a */
    public final String f16559a;

    /* JADX INFO: renamed from: b */
    public int f16560b;

    /* JADX INFO: renamed from: c */
    public final String f16561c;

    /* JADX INFO: renamed from: d */
    public String f16562d;

    /* JADX INFO: renamed from: e */
    public hf0 f16563e;

    /* JADX INFO: renamed from: f */
    public final hf0 f16564f;

    /* JADX INFO: renamed from: g */
    public long f16565g;

    /* JADX INFO: renamed from: h */
    public final long f16566h;

    /* JADX INFO: renamed from: i */
    public final long f16567i;

    /* JADX INFO: renamed from: j */
    public l70 f16568j;

    /* JADX INFO: renamed from: k */
    public final int f16569k;

    /* JADX INFO: renamed from: l */
    public final int f16570l;

    /* JADX INFO: renamed from: m */
    public final long f16571m;

    /* JADX INFO: renamed from: n */
    public long f16572n;

    /* JADX INFO: renamed from: o */
    public final long f16573o;

    /* JADX INFO: renamed from: p */
    public final long f16574p;

    /* JADX INFO: renamed from: q */
    public boolean f16575q;

    /* JADX INFO: renamed from: r */
    public final int f16576r;

    /* JADX INFO: renamed from: s */
    public final int f16577s;

    /* JADX INFO: renamed from: t */
    public final int f16578t;

    static {
        xc2.m11247j("WorkSpec");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ tx4(String str, int i, String str2, String str3, hf0 hf0Var, hf0 hf0Var2, long j, long j2, long j3, l70 l70Var, int i2, int i3, long j4, long j5, long j6, long j7, boolean z, int i4, int i5, int i6, int i7) {
        hf0 hf0Var3;
        hf0 hf0Var4;
        int i8 = (i6 & 2) != 0 ? 1 : i;
        String str4 = (i6 & 8) != 0 ? null : str3;
        if ((i6 & 16) != 0) {
            hf0 hf0Var5 = hf0.f6585c;
            hf0Var5.getClass();
            hf0Var3 = hf0Var5;
        } else {
            hf0Var3 = hf0Var;
        }
        if ((i6 & 32) != 0) {
            hf0 hf0Var6 = hf0.f6585c;
            hf0Var6.getClass();
            hf0Var4 = hf0Var6;
        } else {
            hf0Var4 = hf0Var2;
        }
        this(str, i8, str2, str4, hf0Var3, hf0Var4, (i6 & 64) != 0 ? 0L : j, (i6 & 128) != 0 ? 0L : j2, (i6 & 256) != 0 ? 0L : j3, (i6 & 512) != 0 ? l70.f9704i : l70Var, (i6 & 1024) != 0 ? 0 : i2, (i6 & 2048) != 0 ? 1 : i3, (i6 & 4096) != 0 ? 30000L : j4, (i6 & 8192) != 0 ? 0L : j5, (i6 & 16384) != 0 ? 0L : j6, (32768 & i6) != 0 ? -1L : j7, (65536 & i6) != 0 ? false : z, (131072 & i6) != 0 ? 1 : i4, (i6 & FirebaseFirestoreSettings.DEFAULT_GRPC_FLOW_CONTROL_WINDOW) != 0 ? 0 : i5, 0);
    }

    /* JADX INFO: renamed from: a */
    public final long m10197a() {
        int i;
        if (this.f16560b == 1 && (i = this.f16569k) > 0) {
            int i2 = this.f16570l;
            long j = this.f16571m;
            long jScalb = i2 == 2 ? j * ((long) i) : (long) Math.scalb(j, i - 1);
            long j2 = this.f16572n;
            if (jScalb > 18000000) {
                jScalb = 18000000;
            }
            return j2 + jScalb;
        }
        if (!m10199c()) {
            long jCurrentTimeMillis = this.f16572n;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return jCurrentTimeMillis + this.f16565g;
        }
        long j3 = this.f16572n;
        int i3 = this.f16577s;
        if (i3 == 0) {
            j3 += this.f16565g;
        }
        long j4 = this.f16567i;
        long j5 = this.f16566h;
        if (j4 != j5) {
            return j3 + j5 + (i3 == 0 ? (-1) * j4 : 0L);
        }
        return j3 + (i3 != 0 ? j5 : 0L);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m10198b() {
        return !nz1.m7903b(l70.f9704i, this.f16568j);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m10199c() {
        return this.f16566h != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tx4)) {
            return false;
        }
        tx4 tx4Var = (tx4) obj;
        return nz1.m7903b(this.f16559a, tx4Var.f16559a) && this.f16560b == tx4Var.f16560b && nz1.m7903b(this.f16561c, tx4Var.f16561c) && nz1.m7903b(this.f16562d, tx4Var.f16562d) && nz1.m7903b(this.f16563e, tx4Var.f16563e) && nz1.m7903b(this.f16564f, tx4Var.f16564f) && this.f16565g == tx4Var.f16565g && this.f16566h == tx4Var.f16566h && this.f16567i == tx4Var.f16567i && nz1.m7903b(this.f16568j, tx4Var.f16568j) && this.f16569k == tx4Var.f16569k && this.f16570l == tx4Var.f16570l && this.f16571m == tx4Var.f16571m && this.f16572n == tx4Var.f16572n && this.f16573o == tx4Var.f16573o && this.f16574p == tx4Var.f16574p && this.f16575q == tx4Var.f16575q && this.f16576r == tx4Var.f16576r && this.f16577s == tx4Var.f16577s && this.f16578t == tx4Var.f16578t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [int] */
    /* JADX WARN: Type inference failed for: r2v32, types: [int] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v39 */
    public final int hashCode() {
        int iM1367f = ba0.m1367f((ba0.m1357C(this.f16560b) + (this.f16559a.hashCode() * 31)) * 31, 31, this.f16561c);
        String str = this.f16562d;
        int iHashCode = (Long.hashCode(this.f16574p) + ((Long.hashCode(this.f16573o) + ((Long.hashCode(this.f16572n) + ((Long.hashCode(this.f16571m) + ((ba0.m1357C(this.f16570l) + ((Integer.hashCode(this.f16569k) + ((this.f16568j.hashCode() + ((Long.hashCode(this.f16567i) + ((Long.hashCode(this.f16566h) + ((Long.hashCode(this.f16565g) + ((this.f16564f.hashCode() + ((this.f16563e.hashCode() + ((iM1367f + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        boolean z = this.f16575q;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return Integer.hashCode(this.f16578t) + ((Integer.hashCode(this.f16577s) + ((ba0.m1357C(this.f16576r) + ((iHashCode + r2) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return ba0.m1379r(new StringBuilder("{WorkSpec: "), this.f16559a, '}');
    }

    public tx4(String str, int i, String str2, String str3, hf0 hf0Var, hf0 hf0Var2, long j, long j2, long j3, l70 l70Var, int i2, int i3, long j4, long j5, long j6, long j7, boolean z, int i4, int i5, int i6) {
        str.getClass();
        if (i == 0) {
            throw null;
        }
        str2.getClass();
        hf0Var.getClass();
        hf0Var2.getClass();
        l70Var.getClass();
        if (i3 != 0 && i4 != 0) {
            this.f16559a = str;
            this.f16560b = i;
            this.f16561c = str2;
            this.f16562d = str3;
            this.f16563e = hf0Var;
            this.f16564f = hf0Var2;
            this.f16565g = j;
            this.f16566h = j2;
            this.f16567i = j3;
            this.f16568j = l70Var;
            this.f16569k = i2;
            this.f16570l = i3;
            this.f16571m = j4;
            this.f16572n = j5;
            this.f16573o = j6;
            this.f16574p = j7;
            this.f16575q = z;
            this.f16576r = i4;
            this.f16577s = i5;
            this.f16578t = i6;
            return;
        }
        throw null;
    }
}
