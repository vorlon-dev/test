package p000;

import com.google.firebase.firestore.model.Document;
import com.google.firebase.firestore.model.DocumentKey;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: ke */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2411ke extends yr1 {

    /* JADX INFO: renamed from: a */
    public final Object[] f9131a;

    /* JADX INFO: renamed from: b */
    public final Object[] f9132b;

    /* JADX INFO: renamed from: c */
    public final Comparator f9133c;

    public C2411ke(Comparator comparator) {
        this.f9131a = new Object[0];
        this.f9132b = new Object[0];
        this.f9133c = comparator;
    }

    @Override // p000.yr1
    /* JADX INFO: renamed from: a */
    public final boolean mo6527a(Object obj) {
        return m6746k(obj) != -1;
    }

    @Override // p000.yr1
    /* JADX INFO: renamed from: b */
    public final Object mo6528b(DocumentKey documentKey) {
        int iM6746k = m6746k(documentKey);
        if (iM6746k != -1) {
            return this.f9132b[iM6746k];
        }
        return null;
    }

    @Override // p000.yr1
    /* JADX INFO: renamed from: c */
    public final Comparator mo6529c() {
        return this.f9133c;
    }

    @Override // p000.yr1
    /* JADX INFO: renamed from: d */
    public final Object mo6530d() {
        Object[] objArr = this.f9131a;
        if (objArr.length > 0) {
            return objArr[objArr.length - 1];
        }
        return null;
    }

    @Override // p000.yr1
    /* JADX INFO: renamed from: e */
    public final Object mo6531e() {
        Object[] objArr = this.f9131a;
        if (objArr.length > 0) {
            return objArr[0];
        }
        return null;
    }

    @Override // p000.yr1
    /* JADX INFO: renamed from: f */
    public final Object mo6532f(Document document) {
        int iM6746k = m6746k(document);
        if (iM6746k == -1) {
            C0522cg.m1952l("Can't find predecessor of nonexistent key");
            return null;
        }
        if (iM6746k <= 0) {
            return null;
        }
        return this.f9131a[iM6746k - 1];
    }

    @Override // p000.yr1
    /* JADX INFO: renamed from: g */
    public final int mo6533g(Document document) {
        return m6746k(document);
    }

    @Override // p000.yr1
    /* JADX INFO: renamed from: h */
    public final yr1 mo6534h(Object obj, Object obj2) {
        int iM6746k = m6746k(obj);
        Comparator comparator = this.f9133c;
        Object[] objArr = this.f9132b;
        Object[] objArr2 = this.f9131a;
        if (iM6746k != -1) {
            if (objArr2[iM6746k] == obj && objArr[iM6746k] == obj2) {
                return this;
            }
            int length = objArr2.length;
            Object[] objArr3 = new Object[length];
            System.arraycopy(objArr2, 0, objArr3, 0, length);
            objArr3[iM6746k] = obj;
            int length2 = objArr.length;
            Object[] objArr4 = new Object[length2];
            System.arraycopy(objArr, 0, objArr4, 0, length2);
            objArr4[iM6746k] = obj2;
            return new C2411ke(comparator, objArr3, objArr4);
        }
        if (objArr2.length > 25) {
            HashMap map = new HashMap(objArr2.length + 1);
            for (int i = 0; i < objArr2.length; i++) {
                map.put(objArr2[i], objArr[i]);
            }
            map.put(obj, obj2);
            return by3.m1680c(new ArrayList(map.keySet()), map, comparator);
        }
        int i2 = 0;
        while (i2 < objArr2.length && comparator.compare(objArr2[i2], obj) < 0) {
            i2++;
        }
        int length3 = objArr2.length + 1;
        Object[] objArr5 = new Object[length3];
        System.arraycopy(objArr2, 0, objArr5, 0, i2);
        objArr5[i2] = obj;
        int i3 = i2 + 1;
        System.arraycopy(objArr2, i2, objArr5, i3, (length3 - i2) - 1);
        int length4 = objArr.length + 1;
        Object[] objArr6 = new Object[length4];
        System.arraycopy(objArr, 0, objArr6, 0, i2);
        objArr6[i2] = obj2;
        System.arraycopy(objArr, i2, objArr6, i3, (length4 - i2) - 1);
        return new C2411ke(comparator, objArr5, objArr6);
    }

    @Override // p000.yr1
    /* JADX INFO: renamed from: i */
    public final Iterator mo6535i(Object obj) {
        int i = 0;
        while (true) {
            Object[] objArr = this.f9131a;
            if (i >= objArr.length || this.f9133c.compare(objArr[i], obj) >= 0) {
                break;
            }
            i++;
        }
        return new C2362je(this, i);
    }

    @Override // p000.yr1
    public final boolean isEmpty() {
        return this.f9131a.length == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C2362je(this, 0);
    }

    @Override // p000.yr1
    /* JADX INFO: renamed from: j */
    public final yr1 mo6536j(Object obj) {
        int iM6746k = m6746k(obj);
        if (iM6746k == -1) {
            return this;
        }
        Object[] objArr = this.f9131a;
        int length = objArr.length - 1;
        Object[] objArr2 = new Object[length];
        System.arraycopy(objArr, 0, objArr2, 0, iM6746k);
        int i = iM6746k + 1;
        System.arraycopy(objArr, i, objArr2, iM6746k, length - iM6746k);
        Object[] objArr3 = this.f9132b;
        int length2 = objArr3.length - 1;
        Object[] objArr4 = new Object[length2];
        System.arraycopy(objArr3, 0, objArr4, 0, iM6746k);
        System.arraycopy(objArr3, i, objArr4, iM6746k, length2 - iM6746k);
        return new C2411ke(this.f9133c, objArr2, objArr4);
    }

    /* JADX INFO: renamed from: k */
    public final int m6746k(Object obj) {
        int i = 0;
        for (Object obj2 : this.f9131a) {
            if (this.f9133c.compare(obj, obj2) == 0) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // p000.yr1
    public final int size() {
        return this.f9131a.length;
    }

    public C2411ke(Comparator comparator, Object[] objArr, Object[] objArr2) {
        this.f9131a = objArr;
        this.f9132b = objArr2;
        this.f9133c = comparator;
    }
}
