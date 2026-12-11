package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.zen.music.zenmusic.C1261R;
import p000.dk3;
import p000.jg1;
import p000.pd6;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class EditTextPreference extends DialogPreference {
    /* JADX WARN: Illegal instructions before constructor call */
    public EditTextPreference(Context context, AttributeSet attributeSet) {
        int iM8881t = pd6.m8881t(context, C1261R.attr.editTextPreferenceStyle, R.attr.editTextPreferenceStyle);
        super(context, attributeSet, iM8881t);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, dk3.f3756c, iM8881t, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(0, typedArrayObtainStyledAttributes.getBoolean(0, false))) {
            if (jg1.f8430x == null) {
                jg1.f8430x = new jg1(14);
            }
            this.f964v = jg1.f8430x;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: c */
    public final Object mo1141c(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }
}
