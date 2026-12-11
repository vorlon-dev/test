package p000;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class oo4 implements Spannable {

    /* JADX INFO: renamed from: a */
    public boolean f12817a = false;

    /* JADX INFO: renamed from: b */
    public Spannable f12818b;

    public oo4(Spannable spannable) {
        this.f12818b = spannable;
    }

    /* JADX INFO: renamed from: a */
    public final void m8554a() {
        Spannable spannable = this.f12818b;
        if (!this.f12817a) {
            if ((Build.VERSION.SDK_INT < 28 ? new jk4(1) : new no4(1)).mo6540b(spannable)) {
                this.f12818b = new SpannableString(spannable);
            }
        }
        this.f12817a = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.f12818b.charAt(i);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f12818b.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f12818b.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f12818b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f12818b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f12818b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i, int i2, Class cls) {
        return this.f12818b.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f12818b.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        return this.f12818b.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        m8554a();
        this.f12818b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        m8554a();
        this.f12818b.setSpan(obj, i, i2, i3);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return this.f12818b.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f12818b.toString();
    }
}
