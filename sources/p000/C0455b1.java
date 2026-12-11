package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: b1 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class C0455b1 implements Iterator, h42 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1243a;

    /* JADX INFO: renamed from: b */
    public int f1244b;

    /* JADX INFO: renamed from: c */
    public final Object f1245c;

    public C0455b1(fs0 fs0Var) {
        this.f1243a = 2;
        this.f1245c = fs0Var;
        this.f1244b = fs0Var.f19605c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f1243a;
        Object obj = this.f1245c;
        switch (i) {
            case 0:
                return this.f1244b < ((AbstractC1340e1) obj).mo2843a();
            case 1:
                return this.f1244b < ((Object[]) obj).length;
            case 2:
                return this.f1244b > 0;
            case 3:
                return this.f1244b < ((byte[]) obj).length;
            case 4:
                return this.f1244b < ((int[]) obj).length;
            case 5:
                return this.f1244b < ((long[]) obj).length;
            default:
                return this.f1244b < ((short[]) obj).length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f1243a;
        Object obj = this.f1245c;
        switch (i) {
            case 0:
                if (!hasNext()) {
                    qg1.m9207o();
                    return null;
                }
                int i2 = this.f1244b;
                this.f1244b = i2 + 1;
                return ((AbstractC1340e1) obj).get(i2);
            case 1:
                try {
                    int i3 = this.f1244b;
                    this.f1244b = i3 + 1;
                    return ((Object[]) obj)[i3];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.f1244b--;
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                fs0 fs0Var = (fs0) obj;
                int i4 = fs0Var.f19605c;
                int i5 = this.f1244b;
                this.f1244b = i5 - 1;
                return fs0Var.f19607e[i4 - i5];
            case 3:
                int i6 = this.f1244b;
                byte[] bArr = (byte[]) obj;
                if (i6 >= bArr.length) {
                    throw new NoSuchElementException(String.valueOf(i6));
                }
                this.f1244b = i6 + 1;
                return new an4(bArr[i6]);
            case 4:
                int i7 = this.f1244b;
                int[] iArr = (int[]) obj;
                if (i7 >= iArr.length) {
                    throw new NoSuchElementException(String.valueOf(i7));
                }
                this.f1244b = i7 + 1;
                return new gn4(iArr[i7]);
            case 5:
                int i8 = this.f1244b;
                long[] jArr = (long[]) obj;
                if (i8 >= jArr.length) {
                    throw new NoSuchElementException(String.valueOf(i8));
                }
                this.f1244b = i8 + 1;
                return new mn4(jArr[i8]);
            default:
                int i9 = this.f1244b;
                short[] sArr = (short[]) obj;
                if (i9 >= sArr.length) {
                    throw new NoSuchElementException(String.valueOf(i9));
                }
                this.f1244b = i9 + 1;
                return new sn4(sArr[i9]);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1243a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 4:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 5:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C0455b1(Object[] objArr) {
        this.f1243a = 1;
        objArr.getClass();
        this.f1245c = objArr;
    }

    public /* synthetic */ C0455b1(Object obj, int i) {
        this.f1243a = i;
        this.f1245c = obj;
    }
}
