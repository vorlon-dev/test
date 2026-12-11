package p000;

import java.util.List;

/* JADX INFO: renamed from: xj */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C3005xj extends wc0 {

    /* JADX INFO: renamed from: a */
    public final String f19009a;

    /* JADX INFO: renamed from: b */
    public final String f19010b;

    /* JADX INFO: renamed from: c */
    public final String f19011c;

    /* JADX INFO: renamed from: d */
    public final long f19012d;

    /* JADX INFO: renamed from: e */
    public final Long f19013e;

    /* JADX INFO: renamed from: f */
    public final boolean f19014f;

    /* JADX INFO: renamed from: g */
    public final ec0 f19015g;

    /* JADX INFO: renamed from: h */
    public final vc0 f19016h;

    /* JADX INFO: renamed from: i */
    public final uc0 f19017i;

    /* JADX INFO: renamed from: j */
    public final fc0 f19018j;

    /* JADX INFO: renamed from: k */
    public final List f19019k;

    /* JADX INFO: renamed from: l */
    public final int f19020l;

    public C3005xj(String str, String str2, String str3, long j, Long l, boolean z, ec0 ec0Var, vc0 vc0Var, uc0 uc0Var, fc0 fc0Var, List list, int i) {
        this.f19009a = str;
        this.f19010b = str2;
        this.f19011c = str3;
        this.f19012d = j;
        this.f19013e = l;
        this.f19014f = z;
        this.f19015g = ec0Var;
        this.f19016h = vc0Var;
        this.f19017i = uc0Var;
        this.f19018j = fc0Var;
        this.f19019k = list;
        this.f19020l = i;
    }

    @Override // p000.wc0
    /* JADX INFO: renamed from: a */
    public final C2962wj mo10977a() {
        C2962wj c2962wj = new C2962wj();
        c2962wj.f18374a = this.f19009a;
        c2962wj.f18375b = this.f19010b;
        c2962wj.f18376c = this.f19011c;
        c2962wj.f18377d = this.f19012d;
        c2962wj.f18378e = this.f19013e;
        c2962wj.f18379f = this.f19014f;
        c2962wj.f18380g = this.f19015g;
        c2962wj.f18381h = this.f19016h;
        c2962wj.f18382i = this.f19017i;
        c2962wj.f18383j = this.f19018j;
        c2962wj.f18384k = this.f19019k;
        c2962wj.f18385l = this.f19020l;
        c2962wj.f18386m = (byte) 7;
        return c2962wj;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wc0) {
            C3005xj c3005xj = (C3005xj) ((wc0) obj);
            if (this.f19009a.equals(c3005xj.f19009a) && this.f19010b.equals(c3005xj.f19010b)) {
                String str = c3005xj.f19011c;
                String str2 = this.f19011c;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.f19012d == c3005xj.f19012d) {
                        Long l = c3005xj.f19013e;
                        Long l2 = this.f19013e;
                        if (l2 != null ? l2.equals(l) : l == null) {
                            if (this.f19014f == c3005xj.f19014f && this.f19015g.equals(c3005xj.f19015g)) {
                                vc0 vc0Var = c3005xj.f19016h;
                                vc0 vc0Var2 = this.f19016h;
                                if (vc0Var2 != null ? vc0Var2.equals(vc0Var) : vc0Var == null) {
                                    uc0 uc0Var = c3005xj.f19017i;
                                    uc0 uc0Var2 = this.f19017i;
                                    if (uc0Var2 != null ? uc0Var2.equals(uc0Var) : uc0Var == null) {
                                        fc0 fc0Var = c3005xj.f19018j;
                                        fc0 fc0Var2 = this.f19018j;
                                        if (fc0Var2 != null ? fc0Var2.equals(fc0Var) : fc0Var == null) {
                                            List list = c3005xj.f19019k;
                                            List list2 = this.f19019k;
                                            if (list2 != null ? list2.equals(list) : list == null) {
                                                if (this.f19020l == c3005xj.f19020l) {
                                                    return true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.f19009a.hashCode() ^ 1000003) * 1000003) ^ this.f19010b.hashCode()) * 1000003;
        String str = this.f19011c;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.f19012d;
        int i = (((iHashCode ^ iHashCode2) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        Long l = this.f19013e;
        int iHashCode3 = (((((i ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f19014f ? 1231 : 1237)) * 1000003) ^ this.f19015g.hashCode()) * 1000003;
        vc0 vc0Var = this.f19016h;
        int iHashCode4 = (iHashCode3 ^ (vc0Var == null ? 0 : vc0Var.hashCode())) * 1000003;
        uc0 uc0Var = this.f19017i;
        int iHashCode5 = (iHashCode4 ^ (uc0Var == null ? 0 : uc0Var.hashCode())) * 1000003;
        fc0 fc0Var = this.f19018j;
        int iHashCode6 = (iHashCode5 ^ (fc0Var == null ? 0 : fc0Var.hashCode())) * 1000003;
        List list = this.f19019k;
        return this.f19020l ^ ((iHashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Session{generator=");
        sb.append(this.f19009a);
        sb.append(", identifier=");
        sb.append(this.f19010b);
        sb.append(", appQualitySessionId=");
        sb.append(this.f19011c);
        sb.append(", startedAt=");
        sb.append(this.f19012d);
        sb.append(", endedAt=");
        sb.append(this.f19013e);
        sb.append(", crashed=");
        sb.append(this.f19014f);
        sb.append(", app=");
        sb.append(this.f19015g);
        sb.append(", user=");
        sb.append(this.f19016h);
        sb.append(", os=");
        sb.append(this.f19017i);
        sb.append(", device=");
        sb.append(this.f19018j);
        sb.append(", events=");
        sb.append(this.f19019k);
        sb.append(", generatorType=");
        return n32.m7630f(this.f19020l, "}", sb);
    }
}
