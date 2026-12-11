package p000;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fr0 implements TextWatcher {

    /* JADX INFO: renamed from: a */
    public final EditText f5338a;

    /* JADX INFO: renamed from: b */
    public er0 f5339b;

    /* JADX INFO: renamed from: c */
    public boolean f5340c = true;

    public fr0(EditText editText) {
        this.f5338a = editText;
    }

    /* JADX INFO: renamed from: a */
    public static void m3852a(EditText editText, int i) {
        int length;
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            qq0 qq0VarM9316a = qq0.m9316a();
            if (editableText == null) {
                length = 0;
            } else {
                qq0VarM9316a.getClass();
                length = editableText.length();
            }
            qq0VarM9316a.m9320e(editableText, 0, length);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) throws Throwable {
        EditText editText = this.f5338a;
        if (editText.isInEditMode() || !this.f5340c || qq0.f14319k == null || i2 > i3 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iM9317b = qq0.m9316a().m9317b();
        if (iM9317b != 0) {
            if (iM9317b == 1) {
                qq0.m9316a().m9320e((Spannable) charSequence, i, i3 + i);
                return;
            } else if (iM9317b != 3) {
                return;
            }
        }
        qq0 qq0VarM9316a = qq0.m9316a();
        if (this.f5339b == null) {
            this.f5339b = new er0(editText);
        }
        qq0VarM9316a.m9321f(this.f5339b);
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
