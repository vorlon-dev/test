package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class y44 implements Iterator {

    /* JADX INFO: renamed from: b */
    public String f19379b;

    /* JADX INFO: renamed from: c */
    public final CharSequence f19380c;

    /* JADX INFO: renamed from: d */
    public final AbstractC0450ay f19381d;

    /* JADX INFO: renamed from: e */
    public final boolean f19382e;

    /* JADX INFO: renamed from: v */
    public int f19384v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ kl5 f19385w;

    /* JADX INFO: renamed from: a */
    public int f19378a = 2;

    /* JADX INFO: renamed from: f */
    public int f19383f = 0;

    public y44(kl5 kl5Var, a54 a54Var, CharSequence charSequence) {
        this.f19385w = kl5Var;
        this.f19381d = a54Var.f95a;
        this.f19382e = a54Var.f96b;
        this.f19384v = a54Var.f98d;
        this.f19380c = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String string;
        AbstractC0450ay abstractC0450ay;
        jd1.m6454z(this.f19378a != 4);
        int iM1357C = ba0.m1357C(this.f19378a);
        if (iM1357C == 0) {
            return true;
        }
        if (iM1357C != 2) {
            this.f19378a = 4;
            int i = this.f19383f;
            while (true) {
                int length = this.f19383f;
                if (length == -1) {
                    this.f19378a = 3;
                    string = null;
                    break;
                }
                C2936vx c2936vx = (C2936vx) this.f19385w.f9339b;
                CharSequence charSequence = this.f19380c;
                int length2 = charSequence.length();
                jd1.m6450v(length, length2);
                while (true) {
                    if (length >= length2) {
                        length = -1;
                        break;
                    }
                    if (c2936vx.mo1288c(charSequence.charAt(length))) {
                        break;
                    }
                    length++;
                }
                if (length == -1) {
                    length = charSequence.length();
                    this.f19383f = -1;
                } else {
                    this.f19383f = length + 1;
                }
                int i2 = this.f19383f;
                if (i2 == i) {
                    int i3 = i2 + 1;
                    this.f19383f = i3;
                    if (i3 > charSequence.length()) {
                        this.f19383f = -1;
                    }
                } else {
                    while (true) {
                        abstractC0450ay = this.f19381d;
                        if (i >= length || !abstractC0450ay.mo1288c(charSequence.charAt(i))) {
                            break;
                        }
                        i++;
                    }
                    while (length > i && abstractC0450ay.mo1288c(charSequence.charAt(length - 1))) {
                        length--;
                    }
                    if (!this.f19382e || i != length) {
                        int i4 = this.f19384v;
                        if (i4 == 1) {
                            length = charSequence.length();
                            this.f19383f = -1;
                            while (length > i && abstractC0450ay.mo1288c(charSequence.charAt(length - 1))) {
                                length--;
                            }
                        } else {
                            this.f19384v = i4 - 1;
                        }
                        string = charSequence.subSequence(i, length).toString();
                        break;
                    }
                    i = this.f19383f;
                }
            }
            this.f19379b = string;
            if (this.f19378a != 3) {
                this.f19378a = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            qg1.m9207o();
            return null;
        }
        this.f19378a = 2;
        String str = this.f19379b;
        this.f19379b = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
