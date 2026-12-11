package io.ktor.http.cio.internals;

import p000.AbstractC2606oe;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class TokenizerKt {
    public static final int findSpaceOrEnd(CharSequence charSequence, MutableRange mutableRange) {
        charSequence.getClass();
        mutableRange.getClass();
        int start = mutableRange.getStart();
        int end = mutableRange.getEnd();
        if (start < end && !AbstractC2606oe.m8055J(charSequence.charAt(start))) {
            do {
                start++;
                if (start >= end) {
                    break;
                }
            } while (!AbstractC2606oe.m8055J(charSequence.charAt(start)));
        }
        return start;
    }

    public static final CharSequence nextToken(CharSequence charSequence, MutableRange mutableRange) {
        charSequence.getClass();
        mutableRange.getClass();
        int iFindSpaceOrEnd = findSpaceOrEnd(charSequence, mutableRange);
        CharSequence charSequenceSubSequence = charSequence.subSequence(mutableRange.getStart(), iFindSpaceOrEnd);
        mutableRange.setStart(iFindSpaceOrEnd);
        return charSequenceSubSequence;
    }

    public static final void skipSpaces(CharSequence charSequence, MutableRange mutableRange) {
        charSequence.getClass();
        mutableRange.getClass();
        int start = mutableRange.getStart();
        int end = mutableRange.getEnd();
        if (start >= end || !AbstractC2606oe.m8055J(charSequence.charAt(start))) {
            return;
        }
        do {
            start++;
            if (start >= end) {
                break;
            }
        } while (AbstractC2606oe.m8055J(charSequence.charAt(start)));
        mutableRange.setStart(start);
    }

    public static final int skipSpacesAndHorizontalTabs(CharArrayBuilder charArrayBuilder, int i, int i2) {
        charArrayBuilder.getClass();
        while (i < i2) {
            char cCharAt = charArrayBuilder.charAt(i);
            if (!AbstractC2606oe.m8055J(cCharAt) && cCharAt != '\t') {
                break;
            }
            i++;
        }
        return i;
    }
}
