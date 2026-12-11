package p000;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class q36 extends l15 {
    /* JADX INFO: renamed from: V */
    public final yn1 m9029V(o13 o13Var, String str, int i) {
        Parcel parcelM7045S = m7045S();
        bm5.m1577b(parcelM7045S, o13Var);
        parcelM7045S.writeString(str);
        parcelM7045S.writeInt(i);
        Parcel parcelM7043Q = m7043Q(parcelM7045S, 2);
        yn1 yn1VarM7942T = o13.m7942T(parcelM7043Q.readStrongBinder());
        parcelM7043Q.recycle();
        return yn1VarM7942T;
    }

    /* JADX INFO: renamed from: W */
    public final yn1 m9030W(o13 o13Var, String str, int i) {
        Parcel parcelM7045S = m7045S();
        bm5.m1577b(parcelM7045S, o13Var);
        parcelM7045S.writeString(str);
        parcelM7045S.writeInt(i);
        Parcel parcelM7043Q = m7043Q(parcelM7045S, 4);
        yn1 yn1VarM7942T = o13.m7942T(parcelM7043Q.readStrongBinder());
        parcelM7043Q.recycle();
        return yn1VarM7942T;
    }

    /* JADX INFO: renamed from: X */
    public final yn1 m9031X(o13 o13Var, String str, boolean z, long j) {
        Parcel parcelM7045S = m7045S();
        bm5.m1577b(parcelM7045S, o13Var);
        parcelM7045S.writeString(str);
        parcelM7045S.writeInt(z ? 1 : 0);
        parcelM7045S.writeLong(j);
        Parcel parcelM7043Q = m7043Q(parcelM7045S, 7);
        yn1 yn1VarM7942T = o13.m7942T(parcelM7043Q.readStrongBinder());
        parcelM7043Q.recycle();
        return yn1VarM7942T;
    }

    /* JADX INFO: renamed from: Y */
    public final yn1 m9032Y(o13 o13Var, String str, int i, o13 o13Var2) {
        Parcel parcelM7045S = m7045S();
        bm5.m1577b(parcelM7045S, o13Var);
        parcelM7045S.writeString(str);
        parcelM7045S.writeInt(i);
        bm5.m1577b(parcelM7045S, o13Var2);
        Parcel parcelM7043Q = m7043Q(parcelM7045S, 8);
        yn1 yn1VarM7942T = o13.m7942T(parcelM7043Q.readStrongBinder());
        parcelM7043Q.recycle();
        return yn1VarM7942T;
    }
}
