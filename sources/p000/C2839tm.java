package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: tm */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2839tm implements Parcelable {
    public static final Parcelable.Creator<C2839tm> CREATOR = new d65(3);

    /* JADX INFO: renamed from: A */
    public final ArrayList f16262A;

    /* JADX INFO: renamed from: B */
    public final ArrayList f16263B;

    /* JADX INFO: renamed from: C */
    public final boolean f16264C;

    /* JADX INFO: renamed from: a */
    public final int[] f16265a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f16266b;

    /* JADX INFO: renamed from: c */
    public final int[] f16267c;

    /* JADX INFO: renamed from: d */
    public final int[] f16268d;

    /* JADX INFO: renamed from: e */
    public final int f16269e;

    /* JADX INFO: renamed from: f */
    public final String f16270f;

    /* JADX INFO: renamed from: v */
    public final int f16271v;

    /* JADX INFO: renamed from: w */
    public final int f16272w;

    /* JADX INFO: renamed from: x */
    public final CharSequence f16273x;

    /* JADX INFO: renamed from: y */
    public final int f16274y;

    /* JADX INFO: renamed from: z */
    public final CharSequence f16275z;

    public C2839tm(C2799sm c2799sm) {
        int size = c2799sm.f15556a.size();
        this.f16265a = new int[size * 6];
        if (!c2799sm.f15562g) {
            C0522cg.m1953m("Not on back stack");
            throw null;
        }
        this.f16266b = new ArrayList(size);
        this.f16267c = new int[size];
        this.f16268d = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            c81 c81Var = (c81) c2799sm.f15556a.get(i2);
            int i3 = i + 1;
            this.f16265a[i] = c81Var.f2103a;
            ArrayList arrayList = this.f16266b;
            t61 t61Var = c81Var.f2104b;
            arrayList.add(t61Var != null ? t61Var.mWho : null);
            int[] iArr = this.f16265a;
            iArr[i3] = c81Var.f2105c ? 1 : 0;
            iArr[i + 2] = c81Var.f2106d;
            iArr[i + 3] = c81Var.f2107e;
            int i4 = i + 5;
            iArr[i + 4] = c81Var.f2108f;
            i += 6;
            iArr[i4] = c81Var.f2109g;
            this.f16267c[i2] = c81Var.f2110h.ordinal();
            this.f16268d[i2] = c81Var.f2111i.ordinal();
        }
        this.f16269e = c2799sm.f15561f;
        this.f16270f = c2799sm.f15563h;
        this.f16271v = c2799sm.f15573r;
        this.f16272w = c2799sm.f15564i;
        this.f16273x = c2799sm.f15565j;
        this.f16274y = c2799sm.f15566k;
        this.f16275z = c2799sm.f15567l;
        this.f16262A = c2799sm.f15568m;
        this.f16263B = c2799sm.f15569n;
        this.f16264C = c2799sm.f15570o;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f16265a);
        parcel.writeStringList(this.f16266b);
        parcel.writeIntArray(this.f16267c);
        parcel.writeIntArray(this.f16268d);
        parcel.writeInt(this.f16269e);
        parcel.writeString(this.f16270f);
        parcel.writeInt(this.f16271v);
        parcel.writeInt(this.f16272w);
        TextUtils.writeToParcel(this.f16273x, parcel, 0);
        parcel.writeInt(this.f16274y);
        TextUtils.writeToParcel(this.f16275z, parcel, 0);
        parcel.writeStringList(this.f16262A);
        parcel.writeStringList(this.f16263B);
        parcel.writeInt(this.f16264C ? 1 : 0);
    }

    public C2839tm(Parcel parcel) {
        this.f16265a = parcel.createIntArray();
        this.f16266b = parcel.createStringArrayList();
        this.f16267c = parcel.createIntArray();
        this.f16268d = parcel.createIntArray();
        this.f16269e = parcel.readInt();
        this.f16270f = parcel.readString();
        this.f16271v = parcel.readInt();
        this.f16272w = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f16273x = (CharSequence) creator.createFromParcel(parcel);
        this.f16274y = parcel.readInt();
        this.f16275z = (CharSequence) creator.createFromParcel(parcel);
        this.f16262A = parcel.createStringArrayList();
        this.f16263B = parcel.createStringArrayList();
        this.f16264C = parcel.readInt() != 0;
    }
}
