package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bg5 extends AbstractC1554i2 {
    public static final Parcelable.Creator<bg5> CREATOR = new wg5(2);

    /* JADX INFO: renamed from: a */
    public final List f1528a;

    /* JADX INFO: renamed from: b */
    public final pi5 f1529b;

    /* JADX INFO: renamed from: c */
    public final String f1530c;

    /* JADX INFO: renamed from: d */
    public final wl5 f1531d;

    /* JADX INFO: renamed from: e */
    public final i95 f1532e;

    /* JADX INFO: renamed from: f */
    public final List f1533f;

    public bg5(ArrayList arrayList, pi5 pi5Var, String str, wl5 wl5Var, i95 i95Var, ArrayList arrayList2) {
        lh0.m7228k(arrayList);
        this.f1528a = arrayList;
        lh0.m7228k(pi5Var);
        this.f1529b = pi5Var;
        lh0.m7225h(str);
        this.f1530c = str;
        this.f1531d = wl5Var;
        this.f1532e = i95Var;
        lh0.m7228k(arrayList2);
        this.f1533f = arrayList2;
    }

    /* JADX INFO: renamed from: i */
    public final ArrayList m1460i() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f1528a.iterator();
        while (it.hasNext()) {
            arrayList.add((bb3) it.next());
        }
        Iterator it2 = this.f1533f.iterator();
        while (it2.hasNext()) {
            arrayList.add((sj4) it2.next());
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10283i0(parcel, this.f1528a, 1);
        u30.m10275e0(parcel, 2, this.f1529b, i);
        u30.m10277f0(parcel, 3, this.f1530c);
        u30.m10275e0(parcel, 4, this.f1531d, i);
        u30.m10275e0(parcel, 5, this.f1532e, i);
        u30.m10283i0(parcel, this.f1533f, 6);
        u30.m10313z0(parcel, iM10305v0);
    }
}
