package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import p000.hr4;
import p000.ir4;
import p000.jr4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(hr4 hr4Var) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        jr4 jr4VarM4544h = remoteActionCompat.f623a;
        boolean z = true;
        if (hr4Var.mo4541e(1)) {
            jr4VarM4544h = hr4Var.m4544h();
        }
        remoteActionCompat.f623a = (IconCompat) jr4VarM4544h;
        CharSequence charSequence = remoteActionCompat.f624b;
        if (hr4Var.mo4541e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((ir4) hr4Var).f7494e);
        }
        remoteActionCompat.f624b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f625c;
        if (hr4Var.mo4541e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((ir4) hr4Var).f7494e);
        }
        remoteActionCompat.f625c = charSequence2;
        remoteActionCompat.f626d = (PendingIntent) hr4Var.m4543g(remoteActionCompat.f626d, 4);
        boolean z2 = remoteActionCompat.f627e;
        if (hr4Var.mo4541e(5)) {
            z2 = ((ir4) hr4Var).f7494e.readInt() != 0;
        }
        remoteActionCompat.f627e = z2;
        boolean z3 = remoteActionCompat.f628f;
        if (!hr4Var.mo4541e(6)) {
            z = z3;
        } else if (((ir4) hr4Var).f7494e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f628f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, hr4 hr4Var) {
        hr4Var.getClass();
        IconCompat iconCompat = remoteActionCompat.f623a;
        hr4Var.mo4545i(1);
        hr4Var.m4548l(iconCompat);
        CharSequence charSequence = remoteActionCompat.f624b;
        hr4Var.mo4545i(2);
        Parcel parcel = ((ir4) hr4Var).f7494e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f625c;
        hr4Var.mo4545i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        hr4Var.m4547k(remoteActionCompat.f626d, 4);
        boolean z = remoteActionCompat.f627e;
        hr4Var.mo4545i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f628f;
        hr4Var.mo4545i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
