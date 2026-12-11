package p000;

import android.os.Parcel;
import android.util.SparseIntArray;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ir4 extends hr4 {

    /* JADX INFO: renamed from: d */
    public final SparseIntArray f7493d;

    /* JADX INFO: renamed from: e */
    public final Parcel f7494e;

    /* JADX INFO: renamed from: f */
    public final int f7495f;

    /* JADX INFO: renamed from: g */
    public final int f7496g;

    /* JADX INFO: renamed from: h */
    public final String f7497h;

    /* JADX INFO: renamed from: i */
    public int f7498i;

    /* JADX INFO: renamed from: j */
    public int f7499j;

    /* JADX INFO: renamed from: k */
    public int f7500k;

    public ir4(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C1478ge(0), new C1478ge(0), new C1478ge(0));
    }

    @Override // p000.hr4
    /* JADX INFO: renamed from: a */
    public final ir4 mo4537a() {
        Parcel parcel = this.f7494e;
        int iDataPosition = parcel.dataPosition();
        int i = this.f7499j;
        if (i == this.f7495f) {
            i = this.f7496g;
        }
        return new ir4(parcel, iDataPosition, i, vc4.m10665r(new StringBuilder(), this.f7497h, "  "), this.f6764a, this.f6765b, this.f6766c);
    }

    @Override // p000.hr4
    /* JADX INFO: renamed from: e */
    public final boolean mo4541e(int i) {
        while (true) {
            int i2 = this.f7499j;
            int i3 = this.f7500k;
            if (i2 >= this.f7496g) {
                return i3 == i;
            }
            if (i3 == i) {
                return true;
            }
            if (String.valueOf(i3).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            int i4 = this.f7499j;
            Parcel parcel = this.f7494e;
            parcel.setDataPosition(i4);
            int i5 = parcel.readInt();
            this.f7500k = parcel.readInt();
            this.f7499j += i5;
        }
    }

    @Override // p000.hr4
    /* JADX INFO: renamed from: i */
    public final void mo4545i(int i) {
        int i2 = this.f7498i;
        SparseIntArray sparseIntArray = this.f7493d;
        Parcel parcel = this.f7494e;
        if (i2 >= 0) {
            int i3 = sparseIntArray.get(i2);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i3);
            parcel.writeInt(iDataPosition - i3);
            parcel.setDataPosition(iDataPosition);
        }
        this.f7498i = i;
        sparseIntArray.put(i, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i);
    }

    public ir4(Parcel parcel, int i, int i2, String str, C1478ge c1478ge, C1478ge c1478ge2, C1478ge c1478ge3) {
        super(c1478ge, c1478ge2, c1478ge3);
        this.f7493d = new SparseIntArray();
        this.f7498i = -1;
        this.f7500k = -1;
        this.f7494e = parcel;
        this.f7495f = i;
        this.f7496g = i2;
        this.f7499j = i;
        this.f7497h = str;
    }
}
