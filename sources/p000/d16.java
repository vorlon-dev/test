package p000;

import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.gms.measurement.internal.C0538b;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class d16 extends i36 {

    /* JADX INFO: renamed from: d */
    public final HashMap f3380d;

    /* JADX INFO: renamed from: e */
    public final ws5 f3381e;

    /* JADX INFO: renamed from: f */
    public final ws5 f3382f;

    /* JADX INFO: renamed from: v */
    public final ws5 f3383v;

    /* JADX INFO: renamed from: w */
    public final ws5 f3384w;

    /* JADX INFO: renamed from: x */
    public final ws5 f3385x;

    /* JADX INFO: renamed from: y */
    public final ws5 f3386y;

    public d16(C0538b c0538b) {
        super(c0538b);
        this.f3380d = new HashMap();
        bt5 bt5Var = ((gu5) this.f19021a).f6169e;
        gu5.m4321k(bt5Var);
        this.f3381e = new ws5(bt5Var, "last_delete_stale", 0L);
        bt5 bt5Var2 = ((gu5) this.f19021a).f6169e;
        gu5.m4321k(bt5Var2);
        this.f3382f = new ws5(bt5Var2, "last_delete_stale_batch", 0L);
        bt5 bt5Var3 = ((gu5) this.f19021a).f6169e;
        gu5.m4321k(bt5Var3);
        this.f3383v = new ws5(bt5Var3, "backoff", 0L);
        bt5 bt5Var4 = ((gu5) this.f19021a).f6169e;
        gu5.m4321k(bt5Var4);
        this.f3384w = new ws5(bt5Var4, "last_upload", 0L);
        bt5 bt5Var5 = ((gu5) this.f19021a).f6169e;
        gu5.m4321k(bt5Var5);
        this.f3385x = new ws5(bt5Var5, "last_upload_attempt", 0L);
        bt5 bt5Var6 = ((gu5) this.f19021a).f6169e;
        gu5.m4321k(bt5Var6);
        this.f3386y = new ws5(bt5Var6, "midnight_offset", 0L);
    }

    /* JADX INFO: renamed from: S */
    public final Pair m2854S(t56 t56Var, vv5 vv5Var) {
        String str = t56Var.f15895a;
        lh0.m7225h(str);
        return (vv5Var.m10746i(tv5.AD_STORAGE) && t56Var.f15876C) ? m2855T(str) : new Pair("", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: T */
    public final Pair m2855T(String str) {
        c16 c16Var;
        C1469g7 c1469g7M4436a;
        mo1242N();
        gu5 gu5Var = (gu5) this.f19021a;
        jc4 jc4Var = gu5Var.f6175z;
        fh5 fh5Var = gu5Var.f6168d;
        jc4Var.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = this.f3380d;
        c16 c16Var2 = (c16) map.get(str);
        if (c16Var2 != null && jElapsedRealtime < c16Var2.f1973c) {
            return new Pair(c16Var2.f1971a, Boolean.valueOf(c16Var2.f1972b));
        }
        long jM3627W = fh5Var.m3627W(str, tq5.f16392b) + jElapsedRealtime;
        try {
            try {
                c1469g7M4436a = C1511h7.m4436a(gu5Var.f6165a);
            } catch (PackageManager.NameNotFoundException unused) {
                if (c16Var2 != null && jElapsedRealtime < c16Var2.f1973c + fh5Var.m3627W(str, tq5.f16395c)) {
                    return new Pair(c16Var2.f1971a, Boolean.valueOf(c16Var2.f1972b));
                }
                c1469g7M4436a = null;
            }
            if (c1469g7M4436a == null) {
                return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
            }
            String str2 = c1469g7M4436a.f5666c;
            c16Var = str2 != null ? new c16(jM3627W, str2, c1469g7M4436a.f5665b) : new c16(jM3627W, "", c1469g7M4436a.f5665b);
            map.put(str, c16Var);
            return new Pair(c16Var.f1971a, Boolean.valueOf(c16Var.f1972b));
        } catch (Exception e) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3243B.m12036b(e, "Unable to get advertising id");
            c16Var = new c16(jM3627W, "", false);
        }
    }

    /* JADX INFO: renamed from: U */
    public final String m2856U(t56 t56Var, vv5 vv5Var) {
        String str = t56Var.f15895a;
        lh0.m7225h(str);
        if (!vv5Var.m10746i(tv5.AD_STORAGE) || !t56Var.f15876C) {
            return "";
        }
        mo1242N();
        String str2 = (String) m2855T(str).first;
        MessageDigest messageDigestM6255h0 = j46.m6255h0();
        if (messageDigestM6255h0 == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestM6255h0.digest(str2.getBytes())));
    }

    @Override // p000.i36
    /* JADX INFO: renamed from: R */
    public final void mo2853R() {
    }
}
