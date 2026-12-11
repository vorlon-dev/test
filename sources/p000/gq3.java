package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gq3 {

    /* JADX INFO: renamed from: a */
    public final boolean f6080a;

    /* JADX INFO: renamed from: b */
    public final List f6081b;

    /* JADX INFO: renamed from: c */
    public final Collection f6082c;

    /* JADX INFO: renamed from: d */
    public final Collection f6083d;

    /* JADX INFO: renamed from: e */
    public final int f6084e;

    /* JADX INFO: renamed from: f */
    public final jq3 f6085f;

    /* JADX INFO: renamed from: g */
    public final boolean f6086g;

    /* JADX INFO: renamed from: h */
    public final boolean f6087h;

    public gq3(List list, Collection collection, Collection collection2, jq3 jq3Var, boolean z, boolean z2, boolean z3, int i) {
        this.f6081b = list;
        jd1.m6448t(collection, "drainedSubstreams");
        this.f6082c = collection;
        this.f6085f = jq3Var;
        this.f6083d = collection2;
        this.f6086g = z;
        this.f6080a = z2;
        this.f6087h = z3;
        this.f6084e = i;
        jd1.m6401A(!z2 || list == null, "passThrough should imply buffer is null");
        jd1.m6401A((z2 && jq3Var == null) ? false : true, "passThrough should imply winningSubstream != null");
        jd1.m6401A(!z2 || (collection.size() == 1 && collection.contains(jq3Var)) || (collection.size() == 0 && jq3Var.f8623b), "passThrough should imply winningSubstream is drained");
        jd1.m6401A((z && jq3Var == null) ? false : true, "cancelled should imply committed");
    }

    /* JADX INFO: renamed from: a */
    public final gq3 m4264a(jq3 jq3Var) {
        Collection collectionUnmodifiableCollection;
        jd1.m6401A(!this.f6087h, "hedging frozen");
        jd1.m6401A(this.f6085f == null, "already committed");
        Collection collection = this.f6083d;
        if (collection == null) {
            collectionUnmodifiableCollection = Collections.singleton(jq3Var);
        } else {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.add(jq3Var);
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
        }
        return new gq3(this.f6081b, this.f6082c, collectionUnmodifiableCollection, this.f6085f, this.f6086g, this.f6080a, this.f6087h, this.f6084e + 1);
    }

    /* JADX INFO: renamed from: b */
    public final gq3 m4265b(jq3 jq3Var) {
        ArrayList arrayList = new ArrayList(this.f6083d);
        arrayList.remove(jq3Var);
        return new gq3(this.f6081b, this.f6082c, Collections.unmodifiableCollection(arrayList), this.f6085f, this.f6086g, this.f6080a, this.f6087h, this.f6084e);
    }

    /* JADX INFO: renamed from: c */
    public final gq3 m4266c(jq3 jq3Var, jq3 jq3Var2) {
        ArrayList arrayList = new ArrayList(this.f6083d);
        arrayList.remove(jq3Var);
        arrayList.add(jq3Var2);
        return new gq3(this.f6081b, this.f6082c, Collections.unmodifiableCollection(arrayList), this.f6085f, this.f6086g, this.f6080a, this.f6087h, this.f6084e);
    }

    /* JADX INFO: renamed from: d */
    public final gq3 m4267d(jq3 jq3Var) {
        jq3Var.f8623b = true;
        Collection collection = this.f6082c;
        if (!collection.contains(jq3Var)) {
            return this;
        }
        ArrayList arrayList = new ArrayList(collection);
        arrayList.remove(jq3Var);
        return new gq3(this.f6081b, Collections.unmodifiableCollection(arrayList), this.f6083d, this.f6085f, this.f6086g, this.f6080a, this.f6087h, this.f6084e);
    }

    /* JADX INFO: renamed from: e */
    public final gq3 m4268e(jq3 jq3Var) {
        List list;
        jd1.m6401A(!this.f6080a, "Already passThrough");
        boolean z = jq3Var.f8623b;
        Collection collectionUnmodifiableCollection = this.f6082c;
        if (!z) {
            if (collectionUnmodifiableCollection.isEmpty()) {
                collectionUnmodifiableCollection = Collections.singletonList(jq3Var);
            } else {
                ArrayList arrayList = new ArrayList(collectionUnmodifiableCollection);
                arrayList.add(jq3Var);
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
            }
        }
        Collection collection = collectionUnmodifiableCollection;
        jq3 jq3Var2 = this.f6085f;
        boolean z2 = jq3Var2 != null;
        if (z2) {
            jd1.m6401A(jq3Var2 == jq3Var, "Another RPC attempt has already committed");
            list = null;
        } else {
            list = this.f6081b;
        }
        return new gq3(list, collection, this.f6083d, this.f6085f, this.f6086g, z2, this.f6087h, this.f6084e);
    }
}
