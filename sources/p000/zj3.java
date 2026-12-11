package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zj3 extends i15 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int f20584m;

    /* JADX INFO: renamed from: n */
    public final Appendable f20585n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zj3(Appendable appendable, int i) {
        super(14);
        this.f20584m = i;
        this.f20585n = appendable;
    }

    @Override // p000.i15
    /* JADX INFO: renamed from: a */
    public final i15 mo4795a(char c) {
        switch (this.f20584m) {
            case 0:
                try {
                    this.f20585n.append(c);
                    return this;
                } catch (IOException e) {
                    throw new j40(e, 7);
                }
            default:
                ((StringBuilder) this.f20585n).append(c);
                return this;
        }
    }

    @Override // p000.i15
    /* JADX INFO: renamed from: b */
    public final i15 mo4796b(String str) {
        switch (this.f20584m) {
            case 0:
                try {
                    this.f20585n.append(str);
                    return this;
                } catch (IOException e) {
                    throw new j40(e, 7);
                }
            default:
                ((StringBuilder) this.f20585n).append((CharSequence) str);
                return this;
        }
    }

    @Override // p000.i15
    /* JADX INFO: renamed from: c */
    public final i15 mo4797c(char[] cArr, int i) {
        switch (this.f20584m) {
            case 0:
                try {
                    this.f20585n.append(new String(cArr, 0, i));
                    return this;
                } catch (IOException e) {
                    throw new j40(e, 7);
                }
            default:
                ((StringBuilder) this.f20585n).append(cArr, 0, i);
                return this;
        }
    }

    @Override // p000.i15
    public String toString() {
        switch (this.f20584m) {
            case 1:
                return ((StringBuilder) this.f20585n).toString();
            default:
                return super.toString();
        }
    }
}
