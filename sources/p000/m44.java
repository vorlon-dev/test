package p000;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class m44 extends SpannableStringBuilder {

    /* JADX INFO: renamed from: a */
    public final Class f10345a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f10346b;

    public m44(Class cls, CharSequence charSequence) {
        super(charSequence);
        this.f10346b = new ArrayList();
        t93.m9972g(cls, "watcherClass cannot be null");
        this.f10345a = cls;
    }

    /* JADX INFO: renamed from: a */
    public final void m7380a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f10346b;
            if (i >= arrayList.size()) {
                return;
            }
            ((l44) arrayList.get(i)).f9675b.incrementAndGet();
            i++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final void m7381b() {
        m7384e();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f10346b;
            if (i >= arrayList.size()) {
                return;
            }
            ((l44) arrayList.get(i)).onTextChanged(this, 0, length(), length());
            i++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final l44 m7382c(Object obj) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f10346b;
            if (i >= arrayList.size()) {
                return null;
            }
            l44 l44Var = (l44) arrayList.get(i);
            if (l44Var.f9674a == obj) {
                return l44Var;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m7383d(Object obj) {
        if (obj != null) {
            return this.f10345a == obj.getClass();
        }
        return false;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable delete(int i, int i2) {
        super.delete(i, i2);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final void m7384e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f10346b;
            if (i >= arrayList.size()) {
                return;
            }
            ((l44) arrayList.get(i)).f9675b.decrementAndGet();
            i++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanEnd(Object obj) {
        l44 l44VarM7382c;
        if (m7383d(obj) && (l44VarM7382c = m7382c(obj)) != null) {
            obj = l44VarM7382c;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanFlags(Object obj) {
        l44 l44VarM7382c;
        if (m7383d(obj) && (l44VarM7382c = m7382c(obj)) != null) {
            obj = l44VarM7382c;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanStart(Object obj) {
        l44 l44VarM7382c;
        if (m7383d(obj) && (l44VarM7382c = m7382c(obj)) != null) {
            obj = l44VarM7382c;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final Object[] getSpans(int i, int i2, Class cls) {
        if (this.f10345a != cls) {
            return super.getSpans(i, i2, cls);
        }
        l44[] l44VarArr = (l44[]) super.getSpans(i, i2, l44.class);
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) cls, l44VarArr.length);
        for (int i3 = 0; i3 < l44VarArr.length; i3++) {
            objArr[i3] = l44VarArr[i3].f9674a;
        }
        return objArr;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i, CharSequence charSequence) {
        super.insert(i, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        if (cls == null || this.f10345a == cls) {
            cls = l44.class;
        }
        return super.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void removeSpan(Object obj) {
        l44 l44VarM7382c;
        if (m7383d(obj)) {
            l44VarM7382c = m7382c(obj);
            if (l44VarM7382c != null) {
                obj = l44VarM7382c;
            }
        } else {
            l44VarM7382c = null;
        }
        super.removeSpan(obj);
        if (l44VarM7382c != null) {
            this.f10346b.remove(l44VarM7382c);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i, int i2, CharSequence charSequence) {
        m7380a();
        super.replace(i, i2, charSequence);
        m7384e();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        if (m7383d(obj)) {
            l44 l44Var = new l44(obj);
            this.f10346b.add(l44Var);
            obj = l44Var;
        }
        super.setSpan(obj, i, i2, i3);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return new m44(this.f10345a, this, i, i2);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder delete(int i, int i2) {
        super.delete(i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i, CharSequence charSequence) {
        super.insert(i, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i, CharSequence charSequence, int i2, int i3) {
        super.insert(i, charSequence, i2, i3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i, CharSequence charSequence, int i2, int i3) {
        super.insert(i, charSequence, i2, i3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i, int i2, CharSequence charSequence, int i3, int i4) {
        replace(i, i2, charSequence, i3, i4);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i, int i2, CharSequence charSequence) {
        replace(i, i2, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    public final SpannableStringBuilder append(CharSequence charSequence, Object obj, int i) {
        super.append(charSequence, obj, i);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i, int i2, CharSequence charSequence, int i3, int i4) {
        m7380a();
        super.replace(i, i2, charSequence, i3, i4);
        m7384e();
        return this;
    }

    public m44(Class cls, m44 m44Var, int i, int i2) {
        super(m44Var, i, i2);
        this.f10346b = new ArrayList();
        t93.m9972g(cls, "watcherClass cannot be null");
        this.f10345a = cls;
    }
}
