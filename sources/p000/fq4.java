package p000;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fq4 {

    /* JADX INFO: renamed from: b */
    public static final Pattern f5332b = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* JADX INFO: renamed from: c */
    public static fq4 f5333c;

    /* JADX INFO: renamed from: a */
    public final jc4 f5334a;

    public fq4(jc4 jc4Var) {
        this.f5334a = jc4Var;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3841a(C2838tl c2838tl) {
        if (TextUtils.isEmpty(c2838tl.f16243c)) {
            return true;
        }
        long j = c2838tl.f16246f + c2838tl.f16245e;
        this.f5334a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
