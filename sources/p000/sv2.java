package p000;

import android.app.Notification;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.zen.music.zenmusic.C1261R;
import io.ktor.sse.ServerSentEventKt;
import java.text.NumberFormat;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sv2 {
    CharSequence mBigContentTitle;
    protected bv2 mBuilder;
    CharSequence mSummaryText;
    boolean mSummaryTextSet = false;

    public static sv2 constructCompatStyleByName(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "androidx.core.app.NotificationCompat$ProgressStyle":
                return new rv2();
            case "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle":
                return new gv2();
            case "androidx.core.app.NotificationCompat$BigPictureStyle":
                return new zu2();
            case "androidx.core.app.NotificationCompat$CallStyle":
                return new ev2();
            case "androidx.core.app.NotificationCompat$InboxStyle":
                return new av2(1);
            case "androidx.core.app.NotificationCompat$BigTextStyle":
                return new av2(0);
            case "androidx.core.app.NotificationCompat$MessagingStyle":
                return new nv2();
            default:
                return null;
        }
    }

    public static sv2 constructCompatStyleForBundle(Bundle bundle) {
        sv2 sv2VarConstructCompatStyleByName = constructCompatStyleByName(bundle.getString("androidx.core.app.extra.COMPAT_TEMPLATE"));
        if (sv2VarConstructCompatStyleByName != null) {
            return sv2VarConstructCompatStyleByName;
        }
        if (bundle.containsKey("android.selfDisplayName") || bundle.containsKey("android.messagingStyleUser")) {
            return new nv2();
        }
        if (bundle.containsKey("android.picture") || bundle.containsKey("android.pictureIcon")) {
            return new zu2();
        }
        if (bundle.containsKey("android.bigText")) {
            return new av2(0);
        }
        if (bundle.containsKey("android.textLines")) {
            return new av2(1);
        }
        if (bundle.containsKey("android.callType")) {
            return new ev2();
        }
        if (bundle.containsKey("android.progressSegments") || bundle.containsKey("android.progressPoints")) {
            return new rv2();
        }
        String string = bundle.getString("android.template");
        if (string == null) {
            return null;
        }
        if (string.equals(Notification.BigPictureStyle.class.getName())) {
            return new zu2();
        }
        if (string.equals(Notification.BigTextStyle.class.getName())) {
            return new av2(0);
        }
        if (string.equals(Notification.InboxStyle.class.getName())) {
            return new av2(1);
        }
        if (Build.VERSION.SDK_INT >= 36 && string.equals(Notification.ProgressStyle.class.getName())) {
            return new rv2();
        }
        if (string.equals(Notification.MessagingStyle.class.getName())) {
            return new nv2();
        }
        if (string.equals(Notification.DecoratedCustomViewStyle.class.getName())) {
            return new gv2();
        }
        return null;
    }

    public static sv2 constructStyleForExtras(Bundle bundle) {
        sv2 sv2VarConstructCompatStyleForBundle = constructCompatStyleForBundle(bundle);
        if (sv2VarConstructCompatStyleForBundle == null) {
            return null;
        }
        try {
            sv2VarConstructCompatStyleForBundle.restoreFromCompatExtras(bundle);
            return sv2VarConstructCompatStyleForBundle;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public static sv2 extractStyleFromNotification(Notification notification) {
        Bundle bundle = notification.extras;
        if (bundle == null) {
            return null;
        }
        return constructStyleForExtras(bundle);
    }

    /* JADX INFO: renamed from: a */
    public final Bitmap m9915a(IconCompat iconCompat, int i, int i2) {
        Object obj;
        Resources resourcesForApplication;
        Context context = this.mBuilder.f1767a;
        if (iconCompat.f630a == 2 && (obj = iconCompat.f631b) != null) {
            String str = (String) obj;
            if (str.contains(ServerSentEventKt.COLON)) {
                String str2 = str.split(ServerSentEventKt.COLON, -1)[1];
                String str3 = str2.split("/", -1)[0];
                String str4 = str2.split("/", -1)[1];
                String str5 = str.split(ServerSentEventKt.COLON, -1)[0];
                if ("0_resource_name_obfuscated".equals(str4)) {
                    Log.i("IconCompat", "Found obfuscated resource, not trying to update resource id for it");
                } else {
                    String strM504f = iconCompat.m504f();
                    if ("android".equals(strM504f)) {
                        resourcesForApplication = Resources.getSystem();
                    } else {
                        PackageManager packageManager = context.getPackageManager();
                        try {
                            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(strM504f, 8192);
                            resourcesForApplication = applicationInfo != null ? packageManager.getResourcesForApplication(applicationInfo) : null;
                        } catch (PackageManager.NameNotFoundException e) {
                            Log.e("IconCompat", "Unable to find pkg=" + strM504f + " for icon", e);
                        }
                    }
                    int identifier = resourcesForApplication.getIdentifier(str4, str3, str5);
                    if (iconCompat.f634e != identifier) {
                        Log.i("IconCompat", "Id has changed for " + strM504f + ServerSentEventKt.SPACE + str);
                        iconCompat.f634e = identifier;
                    }
                }
            }
        }
        Drawable drawableLoadDrawable = iconCompat.m506h(context).loadDrawable(context);
        int intrinsicWidth = i2 == 0 ? drawableLoadDrawable.getIntrinsicWidth() : i2;
        if (i2 == 0) {
            i2 = drawableLoadDrawable.getIntrinsicHeight();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, i2, Bitmap.Config.ARGB_8888);
        drawableLoadDrawable.setBounds(0, 0, intrinsicWidth, i2);
        if (i != 0) {
            drawableLoadDrawable.mutate().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        drawableLoadDrawable.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public void addCompatExtras(Bundle bundle) {
        if (this.mSummaryTextSet) {
            bundle.putCharSequence("android.summaryText", this.mSummaryText);
        }
        CharSequence charSequence = this.mBigContentTitle;
        if (charSequence != null) {
            bundle.putCharSequence("android.title.big", charSequence);
        }
        String className = getClassName();
        if (className != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", className);
        }
    }

    public abstract void apply(su2 su2Var);

    public RemoteViews applyStandardTemplate(boolean z, int i, boolean z2) {
        boolean z3;
        boolean z4;
        Resources resources = this.mBuilder.f1767a.getResources();
        RemoteViews remoteViews = new RemoteViews(this.mBuilder.f1767a.getPackageName(), i);
        bv2 bv2Var = this.mBuilder;
        if (bv2Var.f1774h != null) {
            remoteViews.setViewVisibility(C1261R.id.icon, 0);
            remoteViews.setImageViewBitmap(C1261R.id.icon, createColoredBitmap(this.mBuilder.f1774h, 0));
            if (z && this.mBuilder.f1765A.icon != 0) {
                int dimensionPixelSize = resources.getDimensionPixelSize(C1261R.dimen.notification_right_icon_size);
                int dimensionPixelSize2 = dimensionPixelSize - (resources.getDimensionPixelSize(C1261R.dimen.notification_small_icon_background_padding) * 2);
                bv2 bv2Var2 = this.mBuilder;
                remoteViews.setImageViewBitmap(C1261R.id.right_icon, m9916b(bv2Var2.f1765A.icon, dimensionPixelSize, dimensionPixelSize2, bv2Var2.f1787u));
                remoteViews.setViewVisibility(C1261R.id.right_icon, 0);
            }
        } else if (z && bv2Var.f1765A.icon != 0) {
            remoteViews.setViewVisibility(C1261R.id.icon, 0);
            int dimensionPixelSize3 = resources.getDimensionPixelSize(C1261R.dimen.notification_large_icon_width) - resources.getDimensionPixelSize(C1261R.dimen.notification_big_circle_margin);
            int dimensionPixelSize4 = resources.getDimensionPixelSize(C1261R.dimen.notification_small_icon_size_as_large);
            bv2 bv2Var3 = this.mBuilder;
            remoteViews.setImageViewBitmap(C1261R.id.icon, m9916b(bv2Var3.f1765A.icon, dimensionPixelSize3, dimensionPixelSize4, bv2Var3.f1787u));
        }
        CharSequence charSequence = this.mBuilder.f1771e;
        if (charSequence != null) {
            remoteViews.setTextViewText(C1261R.id.title, charSequence);
        }
        CharSequence charSequence2 = this.mBuilder.f1772f;
        boolean z5 = true;
        if (charSequence2 != null) {
            remoteViews.setTextViewText(C1261R.id.text, charSequence2);
            z3 = true;
        } else {
            z3 = false;
        }
        this.mBuilder.getClass();
        if (this.mBuilder.f1775i > 0) {
            if (this.mBuilder.f1775i > resources.getInteger(C1261R.integer.status_bar_notification_info_maxnum)) {
                remoteViews.setTextViewText(C1261R.id.info, resources.getString(C1261R.string.status_bar_notification_info_overflow));
            } else {
                remoteViews.setTextViewText(C1261R.id.info, NumberFormat.getIntegerInstance().format(this.mBuilder.f1775i));
            }
            remoteViews.setViewVisibility(C1261R.id.info, 0);
            z3 = true;
            z4 = true;
        } else {
            remoteViews.setViewVisibility(C1261R.id.info, 8);
            z4 = false;
        }
        CharSequence charSequence3 = this.mBuilder.f1779m;
        if (charSequence3 != null) {
            remoteViews.setTextViewText(C1261R.id.text, charSequence3);
            CharSequence charSequence4 = this.mBuilder.f1772f;
            if (charSequence4 != null) {
                remoteViews.setTextViewText(C1261R.id.text2, charSequence4);
                remoteViews.setViewVisibility(C1261R.id.text2, 0);
                if (z2) {
                    remoteViews.setTextViewTextSize(C1261R.id.text, 0, resources.getDimensionPixelSize(C1261R.dimen.notification_subtext_size));
                }
                remoteViews.setViewPadding(C1261R.id.line1, 0, 0, 0, 0);
            } else {
                remoteViews.setViewVisibility(C1261R.id.text2, 8);
            }
        }
        bv2 bv2Var4 = this.mBuilder;
        if ((bv2Var4.f1777k ? bv2Var4.f1765A.when : 0L) != 0) {
            bv2Var4.getClass();
            remoteViews.setViewVisibility(C1261R.id.time, 0);
            bv2 bv2Var5 = this.mBuilder;
            remoteViews.setLong(C1261R.id.time, "setTime", bv2Var5.f1777k ? bv2Var5.f1765A.when : 0L);
        } else {
            z5 = z4;
        }
        remoteViews.setViewVisibility(C1261R.id.right_side, z5 ? 0 : 8);
        remoteViews.setViewVisibility(C1261R.id.line3, z3 ? 0 : 8);
        return remoteViews;
    }

    /* JADX INFO: renamed from: b */
    public final Bitmap m9916b(int i, int i2, int i3, int i4) {
        if (i4 == 0) {
            i4 = 0;
        }
        Context context = this.mBuilder.f1767a;
        PorterDuff.Mode mode = IconCompat.f629k;
        context.getClass();
        Bitmap bitmapM9915a = m9915a(IconCompat.m502d(context.getResources(), context.getPackageName(), C1261R.drawable.notification_icon_background), i4, i2);
        Canvas canvas = new Canvas(bitmapM9915a);
        Drawable drawableMutate = this.mBuilder.f1767a.getResources().getDrawable(i).mutate();
        drawableMutate.setFilterBitmap(true);
        int i5 = (i2 - i3) / 2;
        int i6 = i3 + i5;
        drawableMutate.setBounds(i5, i5, i6, i6);
        drawableMutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
        drawableMutate.draw(canvas);
        return bitmapM9915a;
    }

    public Notification build() {
        bv2 bv2Var = this.mBuilder;
        if (bv2Var != null) {
            return bv2Var.m1653a();
        }
        return null;
    }

    public void buildIntoRemoteViews(RemoteViews remoteViews, RemoteViews remoteViews2) {
        remoteViews.setViewVisibility(C1261R.id.title, 8);
        remoteViews.setViewVisibility(C1261R.id.text2, 8);
        remoteViews.setViewVisibility(C1261R.id.text, 8);
        remoteViews.removeAllViews(C1261R.id.notification_main_column);
        remoteViews.addView(C1261R.id.notification_main_column, remoteViews2.clone());
        remoteViews.setViewVisibility(C1261R.id.notification_main_column, 0);
        Resources resources = this.mBuilder.f1767a.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C1261R.dimen.notification_top_pad);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C1261R.dimen.notification_top_pad_large_text);
        float f = resources.getConfiguration().fontScale;
        if (f < 1.0f) {
            f = 1.0f;
        } else if (f > 1.3f) {
            f = 1.3f;
        }
        float f2 = (f - 1.0f) / 0.29999995f;
        remoteViews.setViewPadding(C1261R.id.notification_main_column_container, 0, Math.round((f2 * dimensionPixelSize2) + ((1.0f - f2) * dimensionPixelSize)), 0, 0);
    }

    public void clearCompatExtraKeys(Bundle bundle) {
        bundle.remove("android.summaryText");
        bundle.remove("android.title.big");
        bundle.remove("androidx.core.app.extra.COMPAT_TEMPLATE");
    }

    public Bitmap createColoredBitmap(int i, int i2) {
        Context context = this.mBuilder.f1767a;
        PorterDuff.Mode mode = IconCompat.f629k;
        context.getClass();
        return m9915a(IconCompat.m502d(context.getResources(), context.getPackageName(), i), i2, 0);
    }

    public boolean displayCustomViewInline() {
        return false;
    }

    public String getClassName() {
        return null;
    }

    public RemoteViews makeBigContentView(su2 su2Var) {
        return null;
    }

    public RemoteViews makeContentView(su2 su2Var) {
        return null;
    }

    public RemoteViews makeHeadsUpContentView(su2 su2Var) {
        return null;
    }

    public void restoreFromCompatExtras(Bundle bundle) {
        if (bundle.containsKey("android.summaryText")) {
            this.mSummaryText = bundle.getCharSequence("android.summaryText");
            this.mSummaryTextSet = true;
        }
        this.mBigContentTitle = bundle.getCharSequence("android.title.big");
    }

    public void setBuilder(bv2 bv2Var) {
        if (this.mBuilder != bv2Var) {
            this.mBuilder = bv2Var;
            if (bv2Var != null) {
                bv2Var.m1658g(this);
            }
        }
    }

    public Bitmap createColoredBitmap(IconCompat iconCompat, int i) {
        return m9915a(iconCompat, i, 0);
    }
}
