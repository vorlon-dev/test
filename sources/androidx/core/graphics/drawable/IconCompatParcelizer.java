package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import io.ktor.sse.ServerSentEventKt;
import java.nio.charset.Charset;
import p000.C0522cg;
import p000.hr4;
import p000.ir4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(hr4 hr4Var) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f630a = -1;
        iconCompat.f632c = null;
        iconCompat.f633d = null;
        iconCompat.f634e = 0;
        iconCompat.f635f = 0;
        iconCompat.f636g = null;
        iconCompat.f637h = IconCompat.f629k;
        iconCompat.f638i = null;
        iconCompat.f630a = hr4Var.m4542f(-1, 1);
        byte[] bArr = iconCompat.f632c;
        if (hr4Var.mo4541e(2)) {
            Parcel parcel = ((ir4) hr4Var).f7494e;
            int i = parcel.readInt();
            if (i < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f632c = bArr;
        iconCompat.f633d = hr4Var.m4543g(iconCompat.f633d, 3);
        iconCompat.f634e = hr4Var.m4542f(iconCompat.f634e, 4);
        iconCompat.f635f = hr4Var.m4542f(iconCompat.f635f, 5);
        iconCompat.f636g = (ColorStateList) hr4Var.m4543g(iconCompat.f636g, 6);
        String string = iconCompat.f638i;
        if (hr4Var.mo4541e(7)) {
            string = ((ir4) hr4Var).f7494e.readString();
        }
        iconCompat.f638i = string;
        String string2 = iconCompat.f639j;
        if (hr4Var.mo4541e(8)) {
            string2 = ((ir4) hr4Var).f7494e.readString();
        }
        iconCompat.f639j = string2;
        iconCompat.f637h = PorterDuff.Mode.valueOf(iconCompat.f638i);
        switch (iconCompat.f630a) {
            case -1:
                Parcelable parcelable = iconCompat.f633d;
                if (parcelable != null) {
                    iconCompat.f631b = parcelable;
                    return iconCompat;
                }
                C0522cg.m1952l("Invalid icon");
                return null;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f633d;
                if (parcelable2 != null) {
                    iconCompat.f631b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.f632c;
                iconCompat.f631b = bArr3;
                iconCompat.f630a = 3;
                iconCompat.f634e = 0;
                iconCompat.f635f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f632c, Charset.forName("UTF-16"));
                iconCompat.f631b = str;
                if (iconCompat.f630a == 2 && iconCompat.f639j == null) {
                    iconCompat.f639j = str.split(ServerSentEventKt.COLON, -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f631b = iconCompat.f632c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, hr4 hr4Var) {
        hr4Var.getClass();
        iconCompat.f638i = iconCompat.f637h.name();
        switch (iconCompat.f630a) {
            case -1:
                iconCompat.f633d = (Parcelable) iconCompat.f631b;
                break;
            case 1:
            case 5:
                iconCompat.f633d = (Parcelable) iconCompat.f631b;
                break;
            case 2:
                iconCompat.f632c = ((String) iconCompat.f631b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f632c = (byte[]) iconCompat.f631b;
                break;
            case 4:
            case 6:
                iconCompat.f632c = iconCompat.f631b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.f630a;
        if (-1 != i) {
            hr4Var.m4546j(i, 1);
        }
        byte[] bArr = iconCompat.f632c;
        if (bArr != null) {
            hr4Var.mo4545i(2);
            Parcel parcel = ((ir4) hr4Var).f7494e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f633d;
        if (parcelable != null) {
            hr4Var.m4547k(parcelable, 3);
        }
        int i2 = iconCompat.f634e;
        if (i2 != 0) {
            hr4Var.m4546j(i2, 4);
        }
        int i3 = iconCompat.f635f;
        if (i3 != 0) {
            hr4Var.m4546j(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.f636g;
        if (colorStateList != null) {
            hr4Var.m4547k(colorStateList, 6);
        }
        String str = iconCompat.f638i;
        if (str != null) {
            hr4Var.mo4545i(7);
            ((ir4) hr4Var).f7494e.writeString(str);
        }
        String str2 = iconCompat.f639j;
        if (str2 != null) {
            hr4Var.mo4545i(8);
            ((ir4) hr4Var).f7494e.writeString(str2);
        }
    }
}
