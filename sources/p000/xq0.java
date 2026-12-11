package p000;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xq0 extends oq0 {

    /* JADX INFO: renamed from: a */
    public final WeakReference f19118a;

    /* JADX INFO: renamed from: b */
    public final WeakReference f19119b;

    public xq0(TextView textView, yq0 yq0Var) {
        this.f19118a = new WeakReference(textView);
        this.f19119b = new WeakReference(yq0Var);
    }

    @Override // p000.oq0
    /* JADX INFO: renamed from: a */
    public final void mo3437a() throws Throwable {
        InputFilter[] filters;
        int length;
        TextView textView = (TextView) this.f19118a.get();
        InputFilter inputFilter = (InputFilter) this.f19119b.get();
        if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
            return;
        }
        for (InputFilter inputFilter2 : filters) {
            if (inputFilter2 == inputFilter) {
                if (textView.isAttachedToWindow()) {
                    CharSequence text = textView.getText();
                    qq0 qq0VarM9316a = qq0.m9316a();
                    if (text == null) {
                        length = 0;
                    } else {
                        qq0VarM9316a.getClass();
                        length = text.length();
                    }
                    CharSequence charSequenceM9320e = qq0VarM9316a.m9320e(text, 0, length);
                    if (text == charSequenceM9320e) {
                        return;
                    }
                    int selectionStart = Selection.getSelectionStart(charSequenceM9320e);
                    int selectionEnd = Selection.getSelectionEnd(charSequenceM9320e);
                    textView.setText(charSequenceM9320e);
                    if (charSequenceM9320e instanceof Spannable) {
                        Spannable spannable = (Spannable) charSequenceM9320e;
                        if (selectionStart >= 0 && selectionEnd >= 0) {
                            Selection.setSelection(spannable, selectionStart, selectionEnd);
                            return;
                        } else if (selectionStart >= 0) {
                            Selection.setSelection(spannable, selectionStart);
                            return;
                        } else {
                            if (selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionEnd);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            }
        }
    }
}
