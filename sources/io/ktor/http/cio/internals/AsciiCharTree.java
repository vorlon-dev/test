package io.ktor.http.cio.internals;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import p000.C0522cg;
import p000.C2954wd;
import p000.C2996xd;
import p000.ba1;
import p000.mr0;
import p000.n91;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class AsciiCharTree<T> {
    public static final Companion Companion = new Companion(null);
    private final Node<T> root;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Node<T> {
        private final Node<T>[] array;

        /* JADX INFO: renamed from: ch */
        private final char f7419ch;
        private final List<Node<T>> children;
        private final List<T> exact;

        /* JADX WARN: Multi-variable type inference failed */
        public Node(char c, List<? extends T> list, List<Node<T>> list2) {
            list.getClass();
            list2.getClass();
            this.f7419ch = c;
            this.exact = list;
            this.children = list2;
            Node<T>[] nodeArr = new Node[256];
            for (int i = 0; i < 256; i++) {
                Iterator<T> it = this.children.iterator();
                Node<T> node = null;
                boolean z = false;
                Node<T> node2 = null;
                while (true) {
                    if (!it.hasNext()) {
                        if (!z) {
                            break;
                        }
                        node = node2;
                        break;
                    } else {
                        T next = it.next();
                        if (((Node) next).f7419ch == i) {
                            if (z) {
                                break;
                            }
                            z = true;
                            node2 = next;
                        }
                    }
                }
                nodeArr[i] = node;
            }
            this.array = nodeArr;
        }

        public final Node<T>[] getArray() {
            return this.array;
        }

        public final char getCh() {
            return this.f7419ch;
        }

        public final List<Node<T>> getChildren() {
            return this.children;
        }

        public final List<T> getExact() {
            return this.exact;
        }
    }

    public AsciiCharTree(Node<T> node) {
        node.getClass();
        this.root = node;
    }

    public static /* synthetic */ List search$default(AsciiCharTree asciiCharTree, CharSequence charSequence, int i, int i2, boolean z, ba1 ba1Var, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = charSequence.length();
        }
        if ((i3 & 8) != 0) {
            z = false;
        }
        return asciiCharTree.search(charSequence, i, i2, z, ba1Var);
    }

    public final Node<T> getRoot() {
        return this.root;
    }

    public final List<T> search(CharSequence charSequence, int i, int i2, boolean z, ba1 ba1Var) {
        charSequence.getClass();
        ba1Var.getClass();
        if (charSequence.length() == 0) {
            C0522cg.m1952l("Couldn't search in char tree for empty string");
            return null;
        }
        Node<T> node = this.root;
        while (i < i2) {
            char cCharAt = charSequence.charAt(i);
            if (((Boolean) ba1Var.invoke(Character.valueOf(cCharAt), Integer.valueOf(cCharAt))).booleanValue()) {
                break;
            }
            Node<T> node2 = node.getArray()[cCharAt];
            if (node2 == null) {
                node = z ? node.getArray()[Character.toLowerCase(cCharAt)] : null;
                if (node == null) {
                    return mr0.f10746a;
                }
            } else {
                node = node2;
            }
            i++;
        }
        return node.getExact();
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        private final <T> void build(List<Node<T>> list, List<? extends T> list2, int i, int i2, n91 n91Var, ba1 ba1Var) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (T t : list2) {
                Character ch = (Character) ba1Var.invoke(t, Integer.valueOf(i2));
                ch.charValue();
                Object arrayList = linkedHashMap.get(ch);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(ch, arrayList);
                }
                ((List) arrayList).add(t);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                char cCharValue = ((Character) entry.getKey()).charValue();
                List list3 = (List) entry.getValue();
                int i3 = i2 + 1;
                ArrayList arrayList2 = new ArrayList();
                Companion companion = AsciiCharTree.Companion;
                ArrayList arrayList3 = new ArrayList();
                for (T t2 : list3) {
                    if (((Number) n91Var.invoke(t2)).intValue() > i3) {
                        arrayList3.add(t2);
                    }
                }
                int i4 = i;
                n91 n91Var2 = n91Var;
                ba1 ba1Var2 = ba1Var;
                companion.build(arrayList2, arrayList3, i4, i3, n91Var2, ba1Var2);
                arrayList2.trimToSize();
                ArrayList arrayList4 = new ArrayList();
                for (T t3 : list3) {
                    if (((Number) n91Var2.invoke(t3)).intValue() == i3) {
                        arrayList4.add(t3);
                    }
                }
                list.add(new Node<>(cCharValue, arrayList4, arrayList2));
                i = i4;
                n91Var = n91Var2;
                ba1Var = ba1Var2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int build$lambda$0(CharSequence charSequence) {
            charSequence.getClass();
            return charSequence.length();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final char build$lambda$1(CharSequence charSequence, int i) {
            charSequence.getClass();
            return charSequence.charAt(i);
        }

        private Companion() {
        }

        public final <T> AsciiCharTree<T> build(List<? extends T> list, n91 n91Var, ba1 ba1Var) {
            T next;
            list.getClass();
            n91Var.getClass();
            ba1Var.getClass();
            Iterator<T> it = list.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    Comparable comparable = (Comparable) n91Var.invoke(next);
                    do {
                        T next2 = it.next();
                        Comparable comparable2 = (Comparable) n91Var.invoke(next2);
                        if (comparable.compareTo(comparable2) < 0) {
                            next = next2;
                            comparable = comparable2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            if (next != null) {
                int iIntValue = ((Number) n91Var.invoke(next)).intValue();
                if (!list.isEmpty()) {
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((Number) n91Var.invoke(it2.next())).intValue() == 0) {
                            C0522cg.m1952l("There should be no empty entries");
                            return null;
                        }
                    }
                }
                ArrayList arrayList = new ArrayList();
                build(arrayList, list, iIntValue, 0, n91Var, ba1Var);
                arrayList.trimToSize();
                return new AsciiCharTree<>(new Node((char) 0, mr0.f10746a, arrayList));
            }
            throw new NoSuchElementException("Unable to build char tree from an empty list");
        }

        public final <T extends CharSequence> AsciiCharTree<T> build(List<? extends T> list) {
            list.getClass();
            return build(list, new C2954wd(13), new C2996xd(2));
        }
    }
}
