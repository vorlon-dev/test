package p000;

import androidx.media3.common.C0104C;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: renamed from: sz */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC2814sz implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15764a = 1;

    /* JADX INFO: renamed from: b */
    public final long f15765b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f15766c;

    public RunnableC2814sz(dn5 dn5Var, long j) {
        this.f15765b = j;
        Objects.requireNonNull(dn5Var);
        this.f15766c = dn5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f15764a;
        long j = this.f15765b;
        Object obj = this.f15766c;
        switch (i) {
            case 0:
                eg1 eg1Var = new eg1(1);
                C2854tz c2854tz = (C2854tz) obj;
                c2854tz.f16621i.mo1516d(eg1Var);
                long jAbs = Math.abs(j) / C0104C.NANOS_PER_SECOND;
                long jAbs2 = Math.abs(j) % C0104C.NANOS_PER_SECOND;
                StringBuilder sb = new StringBuilder("deadline exceeded after ");
                if (j < 0) {
                    sb.append('-');
                }
                sb.append(jAbs);
                Locale locale = Locale.US;
                sb.append(String.format(locale, ".%09d", Long.valueOf(jAbs2)));
                sb.append("s. ");
                Long l = (Long) c2854tz.f16620h.m1255a(nz1.f11478a);
                sb.append(String.format(locale, "Name resolution delay %.9f seconds. ", Double.valueOf(l == null ? 0.0d : l.longValue() / C2854tz.f16612r)));
                sb.append(eg1Var);
                c2854tz.f16621i.mo1517f(j64.f8220h.m6331b(sb.toString()));
                break;
            case 1:
                ((dn5) obj).m3139U(j);
                break;
            default:
                zy5 zy5Var = (zy5) obj;
                dn5 dn5Var = ((gu5) zy5Var.f19021a).f6147C;
                gu5.m4320j(dn5Var);
                dn5Var.m3136R(j);
                zy5Var.f20853e = null;
                break;
        }
    }

    public RunnableC2814sz(zy5 zy5Var, long j) {
        this.f15765b = j;
        Objects.requireNonNull(zy5Var);
        this.f15766c = zy5Var;
    }

    public RunnableC2814sz(C2854tz c2854tz, long j) {
        this.f15766c = c2854tz;
        this.f15765b = j;
    }
}
