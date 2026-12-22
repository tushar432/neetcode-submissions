
class LRUCache {

    Map<Integer, Node> map = new HashMap<>();
    int capacity;

    Node head = null;  // MRU: moves
    Node lru = null;   // LRU: moves only when LRU node is evicted

    public LRUCache(int capacity) {
        this.capacity = capacity;
    }

    private void remove(Node node) {

        if (node.prev != null) {
            node.prev.next = node.next;
        } else {
            lru = node.next;
        }

        if (node.next != null) {
            node.next.prev = node.prev;
        } else {
            head = node.prev;
        }
    }

    private void addToMRU(Node node) {

        node.next = null;
        node.prev = head;

        if (head != null) {
            head.next = node;
        } else {
            lru = node;
        }

        head = node;
    }

    public int get(int key) {

        Node node = map.get(key);

        if (node == null) return -1;

        remove(node);
        addToMRU(node);

        return node.val;
    }

    public void put(int key, int value) {

        if (map.containsKey(key)) {

            Node node = map.get(key);
            node.val = value;

            remove(node);
            addToMRU(node);

        } else {

            if (map.size() == capacity) {

                Node toRemove = lru;

                remove(toRemove);
                map.remove(toRemove.key);
            }

            Node node = new Node(key, value);

            addToMRU(node);
            map.put(key, node);
        }
    }

    class Node {
        int key, val;
        Node prev, next;

        Node(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }
}