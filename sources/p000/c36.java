package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class c36 extends AbstractC1554i2 {
    public static final Parcelable.Creator<c36> CREATOR = new gn5(23);

    /* JADX INFO: renamed from: a */
    public final List f2028a;

    public c36(ArrayList arrayList) {
        this.f2028a = arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static c36 m1827i(ny5... ny5VarArr) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(ny5VarArr[0].f11474a));
        return new c36(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        List list = this.f2028a;
        if (list != null) {
            int iM10305v1 = u30.m10305v0(parcel, 1);
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(((Integer) list.get(i2)).intValue());
            }
            u30.m10313z0(parcel, iM10305v1);
        }
        u30.m10313z0(parcel, iM10305v0);
    }
}
