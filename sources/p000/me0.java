package p000;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class me0 {

    /* JADX INFO: renamed from: a */
    public final Intent f10525a;

    /* JADX INFO: renamed from: b */
    public final xp0 f10526b;

    /* JADX INFO: renamed from: c */
    public ArrayList f10527c;

    /* JADX INFO: renamed from: d */
    public ActivityOptions f10528d;

    /* JADX INFO: renamed from: e */
    public Bundle f10529e;

    /* JADX INFO: renamed from: f */
    public int f10530f;

    /* JADX INFO: renamed from: g */
    public boolean f10531g;

    public me0(te0 te0Var) {
        Intent intent = new Intent("android.intent.action.VIEW");
        this.f10525a = intent;
        this.f10526b = new xp0(13);
        this.f10530f = 0;
        this.f10531g = true;
        if (te0Var != null) {
            intent.setPackage(te0Var.f16056d.getPackageName());
            ke0 ke0Var = te0Var.f16055c;
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", ke0Var);
            intent.putExtras(bundle);
        }
    }

    /* JADX INFO: renamed from: a */
    public final ne0 m7472a() {
        Intent intent = this.f10525a;
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle);
        }
        ArrayList<? extends Parcelable> arrayList = this.f10527c;
        if (arrayList != null) {
            intent.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
        }
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f10531g);
        this.f10526b.getClass();
        intent.putExtras(new Bundle());
        Bundle bundle2 = this.f10529e;
        if (bundle2 != null) {
            intent.putExtras(bundle2);
        }
        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f10530f);
        LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
        String languageTag = adjustedDefault.size() > 0 ? adjustedDefault.get(0).toLanguageTag() : null;
        if (!TextUtils.isEmpty(languageTag)) {
            Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (!bundleExtra.containsKey("Accept-Language")) {
                bundleExtra.putString("Accept-Language", languageTag);
                intent.putExtra("com.android.browser.headers", bundleExtra);
            }
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            if (this.f10528d == null) {
                this.f10528d = ActivityOptions.makeBasic();
            }
            AbstractC3025y2.m11466i(this.f10528d);
        }
        if (i >= 36) {
            if (this.f10528d == null) {
                this.f10528d = ActivityOptions.makeBasic();
            }
            AbstractC3071z2.m11867f(this.f10528d, !intent.getBooleanExtra("androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION", false));
        }
        ActivityOptions activityOptions = this.f10528d;
        return new ne0(intent, activityOptions != null ? activityOptions.toBundle() : null);
    }

    /* JADX INFO: renamed from: b */
    public final void m7473b(int i) {
        if (i < 0 || i > 2) {
            C0522cg.m1952l("Invalid value for the shareState argument");
            return;
        }
        this.f10530f = i;
        Intent intent = this.f10525a;
        if (i == 1) {
            intent.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", true);
        } else if (i == 2) {
            intent.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", false);
        } else {
            intent.removeExtra("android.support.customtabs.extra.SHARE_MENU_ITEM");
        }
    }

    public me0() {
        this.f10525a = new Intent("android.intent.action.VIEW");
        this.f10526b = new xp0(13);
        this.f10530f = 0;
        this.f10531g = true;
    }
}
