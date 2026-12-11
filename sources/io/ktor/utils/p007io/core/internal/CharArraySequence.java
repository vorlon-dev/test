package io.ktor.utils.p007io.core.internal;

import p000.C0522cg;
import p000.j40;
import p000.n32;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CharArraySequence implements CharSequence {
    private final char[] array;
    private final int length;
    private final int offset;

    public CharArraySequence(char[] cArr, int i, int i2) {
        cArr.getClass();
        this.array = cArr;
        this.offset = i;
        this.length = i2;
    }

    private final Void indexOutOfBounds(int i) {
        StringBuilder sbM7639o = n32.m7639o(i, "String index out of bounds: ", " > ");
        sbM7639o.append(this.length);
        throw new IndexOutOfBoundsException(sbM7639o.toString());
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i) {
        return get(i);
    }

    public final char get(int i) {
        if (i < this.length) {
            return this.array[i + this.offset];
        }
        indexOutOfBounds(i);
        throw new j40(3);
    }

    public final int getLength() {
        return this.length;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return this.length;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        if (i < 0) {
            C0522cg.m1951k(n32.m7629e(i, "startIndex shouldn't be negative: "));
            return null;
        }
        int i3 = this.length;
        if (i > i3) {
            C0522cg.m1947g(this.length, n32.m7639o(i, "startIndex is too large: ", " > "));
            return null;
        }
        if (i + i2 > i3) {
            C0522cg.m1947g(this.length, n32.m7639o(i2, "endIndex is too large: ", " > "));
            return null;
        }
        if (i2 >= i) {
            return new CharArraySequence(this.array, this.offset + i, i2 - i);
        }
        C0522cg.m1951k(n32.m7628d(i, i2, "endIndex should be greater or equal to startIndex: ", " > "));
        return null;
    }
}
