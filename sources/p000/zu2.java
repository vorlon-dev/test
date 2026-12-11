package p000;

import android.app.Notification;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zu2 extends sv2 {

    /* JADX INFO: renamed from: a */
    public IconCompat f20752a;

    /* JADX INFO: renamed from: b */
    public IconCompat f20753b;

    /* JADX INFO: renamed from: c */
    public boolean f20754c;

    /* JADX INFO: renamed from: d */
    public boolean f20755d;

    /* JADX INFO: renamed from: c */
    public static IconCompat m12082c(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        if (parcelable instanceof Icon) {
            return IconCompat.m500b((Icon) parcelable);
        }
        if (!(parcelable instanceof Bitmap)) {
            return null;
        }
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f631b = (Bitmap) parcelable;
        return iconCompat;
    }

    @Override // p000.sv2
    public final void apply(su2 su2Var) {
        Bitmap bitmapM501c;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(((tv2) su2Var).f16519b).setBigContentTitle(this.mBigContentTitle);
        IconCompat iconCompat = this.f20752a;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                yu2.m11754a(bigContentTitle, iconCompat.m506h(((tv2) su2Var).f16518a));
            } else {
                int iM9982q = iconCompat.f630a;
                if (iM9982q == -1) {
                    iM9982q = t93.m9982q(iconCompat.f631b);
                }
                if (iM9982q == 1) {
                    IconCompat iconCompat2 = this.f20752a;
                    int i = iconCompat2.f630a;
                    if (i == -1) {
                        Object obj = iconCompat2.f631b;
                        bitmapM501c = obj instanceof Bitmap ? (Bitmap) obj : null;
                    } else if (i == 1) {
                        bitmapM501c = (Bitmap) iconCompat2.f631b;
                    } else {
                        if (i != 5) {
                            a73.m202m(iconCompat2, "called getBitmap() on ");
                            return;
                        }
                        bitmapM501c = IconCompat.m501c(true, (Bitmap) iconCompat2.f631b);
                    }
                    bigContentTitle = bigContentTitle.bigPicture(bitmapM501c);
                }
            }
        }
        if (this.f20754c) {
            IconCompat iconCompat3 = this.f20753b;
            if (iconCompat3 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                bigContentTitle.bigLargeIcon(iconCompat3.m506h(((tv2) su2Var).f16518a));
            }
        }
        if (this.mSummaryTextSet) {
            bigContentTitle.setSummaryText(this.mSummaryText);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            yu2.m11756c(bigContentTitle, this.f20755d);
            yu2.m11755b(bigContentTitle, null);
        }
    }

    @Override // p000.sv2
    public final void clearCompatExtraKeys(Bundle bundle) {
        super.clearCompatExtraKeys(bundle);
        bundle.remove("android.largeIcon.big");
        bundle.remove("android.picture");
        bundle.remove("android.pictureIcon");
        bundle.remove("android.showBigPictureWhenCollapsed");
    }

    @Override // p000.sv2
    public final String getClassName() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }

    @Override // p000.sv2
    public final void restoreFromCompatExtras(Bundle bundle) {
        super.restoreFromCompatExtras(bundle);
        if (bundle.containsKey("android.largeIcon.big")) {
            this.f20753b = m12082c(bundle.getParcelable("android.largeIcon.big"));
            this.f20754c = true;
        }
        Parcelable parcelable = bundle.getParcelable("android.picture");
        this.f20752a = parcelable != null ? m12082c(parcelable) : m12082c(bundle.getParcelable("android.pictureIcon"));
        this.f20755d = bundle.getBoolean("android.showBigPictureWhenCollapsed");
    }
}
