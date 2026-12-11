package p000;

import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ph2 implements lh2 {

    /* JADX INFO: renamed from: a */
    public final Matcher f13441a;

    /* JADX INFO: renamed from: b */
    public final CharSequence f13442b;

    /* JADX INFO: renamed from: c */
    public final oh2 f13443c;

    /* JADX INFO: renamed from: d */
    public nh2 f13444d;

    public ph2(Matcher matcher, CharSequence charSequence) {
        charSequence.getClass();
        this.f13441a = matcher;
        this.f13442b = charSequence;
        this.f13443c = new oh2(this);
    }

    /* JADX INFO: renamed from: a */
    public final List m8897a() {
        if (this.f13444d == null) {
            this.f13444d = new nh2(this);
        }
        nh2 nh2Var = this.f13444d;
        nh2Var.getClass();
        return nh2Var;
    }

    /* JADX INFO: renamed from: b */
    public final ey1 m8898b() {
        Matcher matcher = this.f13441a;
        return w95.m10964z(matcher.start(), matcher.end());
    }

    /* JADX INFO: renamed from: c */
    public final ph2 m8899c() {
        Matcher matcher = this.f13441a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.f13442b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        matcher2.getClass();
        return vx5.m10762a(matcher2, iEnd, charSequence);
    }
}
