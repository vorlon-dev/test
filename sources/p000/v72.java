package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class v72 implements Iterator, h42 {

    /* JADX INFO: renamed from: a */
    public final CharSequence f17506a;

    /* JADX INFO: renamed from: b */
    public int f17507b;

    /* JADX INFO: renamed from: c */
    public int f17508c;

    /* JADX INFO: renamed from: d */
    public int f17509d;

    /* JADX INFO: renamed from: e */
    public int f17510e;

    public v72(CharSequence charSequence) {
        charSequence.getClass();
        this.f17506a = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int i2;
        int i3 = this.f17507b;
        if (i3 != 0) {
            return i3 == 1;
        }
        if (this.f17510e < 0) {
            this.f17507b = 2;
            return false;
        }
        CharSequence charSequence = this.f17506a;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i4 = this.f17508c; i4 < length2; i4++) {
            char cCharAt = charSequence.charAt(i4);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i = (cCharAt == '\r' && (i2 = i4 + 1) < charSequence.length() && charSequence.charAt(i2) == '\n') ? 2 : 1;
                length = i4;
                this.f17507b = 1;
                this.f17510e = i;
                this.f17509d = length;
                return true;
            }
        }
        i = -1;
        this.f17507b = 1;
        this.f17510e = i;
        this.f17509d = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            qg1.m9207o();
            return null;
        }
        this.f17507b = 0;
        int i = this.f17509d;
        int i2 = this.f17508c;
        this.f17508c = this.f17510e + i;
        return this.f17506a.subSequence(i2, i).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
