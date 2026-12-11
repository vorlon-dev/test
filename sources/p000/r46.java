package p000;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class r46 extends l15 {
    /* JADX INFO: renamed from: V */
    public final yn1 m9449V(o13 o13Var, String str, int i, o13 o13Var2) {
        Parcel parcelM7045S = m7045S();
        bm5.m1577b(parcelM7045S, o13Var);
        parcelM7045S.writeString(str);
        parcelM7045S.writeInt(i);
        bm5.m1577b(parcelM7045S, o13Var2);
        Parcel parcelM7043Q = m7043Q(parcelM7045S, 2);
        yn1 yn1VarM7942T = o13.m7942T(parcelM7043Q.readStrongBinder());
        parcelM7043Q.recycle();
        return yn1VarM7942T;
    }

    /* JADX INFO: renamed from: W */
    public final yn1 m9450W(o13 o13Var, String str, int i, o13 o13Var2) {
        Parcel parcelM7045S = m7045S();
        bm5.m1577b(parcelM7045S, o13Var);
        parcelM7045S.writeString(str);
        parcelM7045S.writeInt(i);
        bm5.m1577b(parcelM7045S, o13Var2);
        Parcel parcelM7043Q = m7043Q(parcelM7045S, 3);
        yn1 yn1VarM7942T = o13.m7942T(parcelM7043Q.readStrongBinder());
        parcelM7043Q.recycle();
        return yn1VarM7942T;
    }
}
