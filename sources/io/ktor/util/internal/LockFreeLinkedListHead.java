package io.ktor.util.internal;

import p000.n91;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class LockFreeLinkedListHead extends LockFreeLinkedListNode {
    @Override // io.ktor.util.internal.LockFreeLinkedListNode
    public /* bridge */ /* synthetic */ AtomicDesc describeRemove() {
        return (AtomicDesc) m12247describeRemove();
    }

    public final <T extends LockFreeLinkedListNode> void forEach(n91 n91Var) {
        n91Var.getClass();
        Object next = getNext();
        next.getClass();
        if (nz1.m7903b((LockFreeLinkedListNode) next, this)) {
            return;
        }
        nz1.m7895K();
        throw null;
    }

    public final boolean isEmpty() {
        return getNext() == this;
    }

    @Override // io.ktor.util.internal.LockFreeLinkedListNode
    public final boolean remove() {
        throw new UnsupportedOperationException();
    }

    public final void validate$ktor_utils() {
        Object next = getNext();
        next.getClass();
        LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) next;
        LockFreeLinkedListNode lockFreeLinkedListNode2 = this;
        while (!nz1.m7903b(lockFreeLinkedListNode, this)) {
            LockFreeLinkedListNode nextNode = lockFreeLinkedListNode.getNextNode();
            lockFreeLinkedListNode.validateNode$ktor_utils(lockFreeLinkedListNode2, nextNode);
            lockFreeLinkedListNode2 = lockFreeLinkedListNode;
            lockFreeLinkedListNode = nextNode;
        }
        Object next2 = getNext();
        next2.getClass();
        validateNode$ktor_utils(lockFreeLinkedListNode2, (LockFreeLinkedListNode) next2);
    }

    /* JADX INFO: renamed from: describeRemove, reason: collision with other method in class */
    public final Void m12247describeRemove() {
        throw new UnsupportedOperationException();
    }
}
