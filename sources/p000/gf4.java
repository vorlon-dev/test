package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.PlaybackException;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gf4 implements Comparable, Parcelable {

    /* JADX INFO: renamed from: a */
    public final long f5846a;

    /* JADX INFO: renamed from: b */
    public final int f5847b;
    public static final df4 Companion = new df4();
    public static final Parcelable.Creator<gf4> CREATOR = new d65(15);

    public gf4(Date date) {
        date.getClass();
        df4 df4Var = Companion;
        df4Var.getClass();
        long time = date.getTime() / 1000;
        int time2 = (int) ((date.getTime() % 1000) * 1000000);
        c93 c93Var = time2 < 0 ? new c93(Long.valueOf(time - 1), Integer.valueOf(time2 + 1000000000)) : new c93(Long.valueOf(time), Integer.valueOf(time2));
        long jLongValue = ((Number) c93Var.f2126a).longValue();
        int iIntValue = ((Number) c93Var.f2127b).intValue();
        df4.m3075a(df4Var, jLongValue, iIntValue);
        this.f5846a = jLongValue;
        this.f5847b = iIntValue;
    }

    /* JADX INFO: renamed from: b */
    public static final gf4 m4154b() {
        Companion.getClass();
        return new gf4(new Date());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(gf4 gf4Var) {
        gf4Var.getClass();
        n91[] n91VarArr = {ef4.f4302a, ff4.f4981a};
        for (int i = 0; i < 2; i++) {
            n91 n91Var = n91VarArr[i];
            int iM11647h = yk3.m11647h((Comparable) n91Var.invoke(this), (Comparable) n91Var.invoke(gf4Var));
            if (iM11647h != 0) {
                return iM11647h;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public final Date m4156c() {
        return new Date((this.f5846a * 1000) + ((long) (this.f5847b / PlaybackException.CUSTOM_ERROR_CODE_BASE)));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof gf4) && compareTo((gf4) obj) == 0;
        }
        return true;
    }

    public final int hashCode() {
        long j = this.f5846a;
        return (((((int) j) * 1369) + ((int) (j >> 32))) * 37) + this.f5847b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Timestamp(seconds=");
        sb.append(this.f5846a);
        sb.append(", nanoseconds=");
        return ba0.m1378q(sb, this.f5847b, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeLong(this.f5846a);
        parcel.writeInt(this.f5847b);
    }

    public gf4(long j, int i) {
        df4.m3075a(Companion, j, i);
        this.f5846a = j;
        this.f5847b = i;
    }
}
