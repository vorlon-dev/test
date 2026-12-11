package p000;

import android.app.Notification;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tx2 {

    /* JADX INFO: renamed from: a */
    public final String f16543a;

    /* JADX INFO: renamed from: b */
    public final int f16544b;

    /* JADX INFO: renamed from: c */
    public final Notification f16545c;

    public tx2(String str, int i, Notification notification) {
        this.f16543a = str;
        this.f16544b = i;
        this.f16545c = notification;
    }

    /* JADX INFO: renamed from: a */
    public final void m10164a(un1 un1Var) {
        String str = this.f16543a;
        int i = this.f16544b;
        Notification notification = this.f16545c;
        sn1 sn1Var = (sn1) un1Var;
        sn1Var.getClass();
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(un1.f17089k);
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i);
            parcelObtain.writeString(null);
            parcelObtain.writeTypedObject(notification, 0);
            sn1Var.f15595a.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotifyTask[packageName:");
        sb.append(this.f16543a);
        sb.append(", id:");
        return n32.m7630f(this.f16544b, ", tag:null]", sb);
    }
}
