package LeetCode.q146_LRU缓存;

/**
 * @author biyangyang79989@zto.com
 * @version 1.0
 * @date 2026-12-07
 */
class DLinkedNode {
    int key;
    int value;
    DLinkedNode prev;
    DLinkedNode next;

    public DLinkedNode() {
    }

    public DLinkedNode(int _key, int _value) {
        key = _key;
        value = _value;
    }

}
