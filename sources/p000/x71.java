package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class x71 implements Parcelable {
    public static final Parcelable.Creator<x71> CREATOR = new d65(7);

    /* JADX INFO: renamed from: A */
    public final String f18762A;

    /* JADX INFO: renamed from: B */
    public final int f18763B;

    /* JADX INFO: renamed from: C */
    public final boolean f18764C;

    /* JADX INFO: renamed from: a */
    public final String f18765a;

    /* JADX INFO: renamed from: b */
    public final String f18766b;

    /* JADX INFO: renamed from: c */
    public final boolean f18767c;

    /* JADX INFO: renamed from: d */
    public final int f18768d;

    /* JADX INFO: renamed from: e */
    public final int f18769e;

    /* JADX INFO: renamed from: f */
    public final String f18770f;

    /* JADX INFO: renamed from: v */
    public final boolean f18771v;

    /* JADX INFO: renamed from: w */
    public final boolean f18772w;

    /* JADX INFO: renamed from: x */
    public final boolean f18773x;

    /* JADX INFO: renamed from: y */
    public final boolean f18774y;

    /* JADX INFO: renamed from: z */
    public final int f18775z;

    public x71(Parcel parcel) {
        this.f18765a = parcel.readString();
        this.f18766b = parcel.readString();
        this.f18767c = parcel.readInt() != 0;
        this.f18768d = parcel.readInt();
        this.f18769e = parcel.readInt();
        this.f18770f = parcel.readString();
        this.f18771v = parcel.readInt() != 0;
        this.f18772w = parcel.readInt() != 0;
        this.f18773x = parcel.readInt() != 0;
        this.f18774y = parcel.readInt() != 0;
        this.f18775z = parcel.readInt();
        this.f18762A = parcel.readString();
        this.f18763B = parcel.readInt();
        this.f18764C = parcel.readInt() != 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f18765a);
        sb.append(" (");
        sb.append(this.f18766b);
        sb.append(")}:");
        if (this.f18767c) {
            sb.append(" fromLayout");
        }
        int i = this.f18769e;
        if (i != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i));
        }
        String str = this.f18770f;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f18771v) {
            sb.append(" retainInstance");
        }
        if (this.f18772w) {
            sb.append(" removing");
        }
        if (this.f18773x) {
            sb.append(" detached");
        }
        if (this.f18774y) {
            sb.append(" hidden");
        }
        String str2 = this.f18762A;
        if (str2 != null) {
            sb.append(" targetWho=");
            sb.append(str2);
            sb.append(" targetRequestCode=");
            sb.append(this.f18763B);
        }
        if (this.f18764C) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f18765a);
        parcel.writeString(this.f18766b);
        parcel.writeInt(this.f18767c ? 1 : 0);
        parcel.writeInt(this.f18768d);
        parcel.writeInt(this.f18769e);
        parcel.writeString(this.f18770f);
        parcel.writeInt(this.f18771v ? 1 : 0);
        parcel.writeInt(this.f18772w ? 1 : 0);
        parcel.writeInt(this.f18773x ? 1 : 0);
        parcel.writeInt(this.f18774y ? 1 : 0);
        parcel.writeInt(this.f18775z);
        parcel.writeString(this.f18762A);
        parcel.writeInt(this.f18763B);
        parcel.writeInt(this.f18764C ? 1 : 0);
    }

    public x71(t61 t61Var) {
        this.f18765a = t61Var.getClass().getName();
        this.f18766b = t61Var.mWho;
        this.f18767c = t61Var.mFromLayout;
        this.f18768d = t61Var.mFragmentId;
        this.f18769e = t61Var.mContainerId;
        this.f18770f = t61Var.mTag;
        this.f18771v = t61Var.mRetainInstance;
        this.f18772w = t61Var.mRemoving;
        this.f18773x = t61Var.mDetached;
        this.f18774y = t61Var.mHidden;
        this.f18775z = t61Var.mMaxState.ordinal();
        this.f18762A = t61Var.mTargetWho;
        this.f18763B = t61Var.mTargetRequestCode;
        this.f18764C = t61Var.mUserVisibleHint;
    }
}
