package p000;

import java.net.URL;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: bw */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0496bw {

    /* JADX INFO: renamed from: a */
    public long f1796a;

    /* JADX INFO: renamed from: b */
    public int f1797b;

    /* JADX INFO: renamed from: c */
    public final Object f1798c;

    public C0496bw() {
        if (jc4.f8340y == null) {
            Pattern pattern = fq4.f5332b;
            jc4.f8340y = new jc4(29);
        }
        jc4 jc4Var = jc4.f8340y;
        if (fq4.f5333c == null) {
            fq4.f5333c = new fq4(jc4Var);
        }
        this.f1798c = fq4.f5333c;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001d  */
    /* JADX INFO: renamed from: a */
    public synchronized boolean m1662a() {
        boolean z;
        if (this.f1797b != 0) {
            ((fq4) this.f1798c).f5334a.getClass();
            if (System.currentTimeMillis() > this.f1796a) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m1663b(int i) {
        long jMin;
        if ((i >= 200 && i < 300) || i == 401 || i == 404) {
            synchronized (this) {
                this.f1797b = 0;
            }
            return;
        }
        this.f1797b++;
        synchronized (this) {
            if (i == 429 || (i >= 500 && i < 600)) {
                double dPow = Math.pow(2.0d, this.f1797b);
                ((fq4) this.f1798c).getClass();
                jMin = (long) Math.min(dPow + ((long) (Math.random() * 1000.0d)), 1800000.0d);
            } else {
                jMin = 86400000;
            }
            ((fq4) this.f1798c).f5334a.getClass();
            this.f1796a = System.currentTimeMillis() + jMin;
        }
        return;
        throw th;
    }

    public C0496bw(int i, URL url, long j) {
        this.f1797b = i;
        this.f1798c = url;
        this.f1796a = j;
    }
}
