package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lj1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9980a;

    /* JADX INFO: renamed from: b */
    public final String f9981b;

    /* JADX INFO: renamed from: c */
    public int f9982c;

    public lj1(String str) {
        this.f9980a = 1;
        this.f9982c = 0;
        this.f9981b = str;
    }

    /* JADX INFO: renamed from: a */
    public String m7248a(int i) {
        return this.f9981b.substring(i, this.f9982c);
    }

    /* JADX INFO: renamed from: b */
    public boolean m7249b(char c) {
        return this.f9981b.charAt(this.f9982c) == c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m7250c(String str) {
        return m7254g().startsWith(str);
    }

    /* JADX INFO: renamed from: d */
    public boolean m7251d() {
        return this.f9982c < this.f9981b.length();
    }

    /* JADX INFO: renamed from: e */
    public int m7252e() {
        return this.f9981b.codePointAt(this.f9982c);
    }

    /* JADX INFO: renamed from: f */
    public int m7253f() {
        int iCodePointAt = this.f9981b.codePointAt(this.f9982c);
        this.f9982c = Character.charCount(iCodePointAt) + this.f9982c;
        return iCodePointAt;
    }

    /* JADX INFO: renamed from: g */
    public String m7254g() {
        return this.f9981b.substring(this.f9982c);
    }

    /* JADX INFO: renamed from: h */
    public void m7255h(int i) {
        this.f9982c += i;
    }

    public String toString() {
        switch (this.f9980a) {
            case 1:
                return m7254g();
            default:
                return super.toString();
        }
    }

    public lj1(int i, String str) {
        this.f9980a = 0;
        this.f9982c = i;
        this.f9981b = str;
    }
}
