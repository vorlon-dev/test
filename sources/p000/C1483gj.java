package p000;

/* JADX INFO: renamed from: gj */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1483gj extends AbstractC2693q8 {

    /* JADX INFO: renamed from: a */
    public final Integer f5933a;

    /* JADX INFO: renamed from: b */
    public final String f5934b;

    /* JADX INFO: renamed from: c */
    public final String f5935c;

    /* JADX INFO: renamed from: d */
    public final String f5936d;

    /* JADX INFO: renamed from: e */
    public final String f5937e;

    /* JADX INFO: renamed from: f */
    public final String f5938f;

    /* JADX INFO: renamed from: g */
    public final String f5939g;

    /* JADX INFO: renamed from: h */
    public final String f5940h;

    /* JADX INFO: renamed from: i */
    public final String f5941i;

    /* JADX INFO: renamed from: j */
    public final String f5942j;

    /* JADX INFO: renamed from: k */
    public final String f5943k;

    /* JADX INFO: renamed from: l */
    public final String f5944l;

    public C1483gj(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f5933a = num;
        this.f5934b = str;
        this.f5935c = str2;
        this.f5936d = str3;
        this.f5937e = str4;
        this.f5938f = str5;
        this.f5939g = str6;
        this.f5940h = str7;
        this.f5941i = str8;
        this.f5942j = str9;
        this.f5943k = str10;
        this.f5944l = str11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC2693q8)) {
            return false;
        }
        AbstractC2693q8 abstractC2693q8 = (AbstractC2693q8) obj;
        if (!this.f5933a.equals(((C1483gj) abstractC2693q8).f5933a)) {
            return false;
        }
        if (!this.f5934b.equals(((C1483gj) abstractC2693q8).f5934b)) {
            return false;
        }
        if (!this.f5935c.equals(((C1483gj) abstractC2693q8).f5935c)) {
            return false;
        }
        if (!this.f5936d.equals(((C1483gj) abstractC2693q8).f5936d)) {
            return false;
        }
        if (!this.f5937e.equals(((C1483gj) abstractC2693q8).f5937e)) {
            return false;
        }
        if (!this.f5938f.equals(((C1483gj) abstractC2693q8).f5938f)) {
            return false;
        }
        if (!this.f5939g.equals(((C1483gj) abstractC2693q8).f5939g)) {
            return false;
        }
        if (!this.f5940h.equals(((C1483gj) abstractC2693q8).f5940h)) {
            return false;
        }
        if (!this.f5941i.equals(((C1483gj) abstractC2693q8).f5941i)) {
            return false;
        }
        if (!this.f5942j.equals(((C1483gj) abstractC2693q8).f5942j)) {
            return false;
        }
        if (this.f5943k.equals(((C1483gj) abstractC2693q8).f5943k)) {
            return this.f5944l.equals(((C1483gj) abstractC2693q8).f5944l);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5944l.hashCode() ^ ((((((((((((((((((((((this.f5933a.hashCode() ^ 1000003) * 1000003) ^ this.f5934b.hashCode()) * 1000003) ^ this.f5935c.hashCode()) * 1000003) ^ this.f5936d.hashCode()) * 1000003) ^ this.f5937e.hashCode()) * 1000003) ^ this.f5938f.hashCode()) * 1000003) ^ this.f5939g.hashCode()) * 1000003) ^ this.f5940h.hashCode()) * 1000003) ^ this.f5941i.hashCode()) * 1000003) ^ this.f5942j.hashCode()) * 1000003) ^ this.f5943k.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidClientInfo{sdkVersion=");
        sb.append(this.f5933a);
        sb.append(", model=");
        sb.append(this.f5934b);
        sb.append(", hardware=");
        sb.append(this.f5935c);
        sb.append(", device=");
        sb.append(this.f5936d);
        sb.append(", product=");
        sb.append(this.f5937e);
        sb.append(", osBuild=");
        sb.append(this.f5938f);
        sb.append(", manufacturer=");
        sb.append(this.f5939g);
        sb.append(", fingerprint=");
        sb.append(this.f5940h);
        sb.append(", locale=");
        sb.append(this.f5941i);
        sb.append(", country=");
        sb.append(this.f5942j);
        sb.append(", mccMnc=");
        sb.append(this.f5943k);
        sb.append(", applicationBuild=");
        return vc4.m10665r(sb, this.f5944l, "}");
    }
}
