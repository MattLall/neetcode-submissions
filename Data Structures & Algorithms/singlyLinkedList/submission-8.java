class LinkedList {
    ListNode head;

    public LinkedList() {
        this.head=null;
    }

    public int get(int index) {
        ListNode dummy = head;

        int i = 0;
        while(dummy!=null){
            
            if(i==index){
                return dummy.val;
            }
            if(dummy.next==null){
                return -1;
            }
            dummy=dummy.next;
            i++;
        }
        return -1;

    }

    public void insertHead(int val) {
        ListNode newHead = new ListNode(val,head);
        head=newHead;
        
    }

    public void insertTail(int val) {
        
        ListNode dummy = head;
        if(dummy==null){
            head=new ListNode(val);
            return;
        }

        while(dummy.next!=null){
            dummy=dummy.next;
        }
        dummy.next=new ListNode(val);
    }

    public boolean remove(int index) {
        ListNode dummy = head;
        ListNode prev = null;
        int i = 0;
        while(i!=index){
            i++;

            if(dummy==null){
                return false;
            }
            prev = dummy;
            dummy=dummy.next;
        }
        if(prev==null){
            head.next=dummy.next;
        }else{

        prev.next=dummy==null || dummy.next==null ? null : dummy.next;
        }
        return true;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> out = new ArrayList<>();
        ListNode dummy = head;
        while(dummy!=null){
            out.addLast(dummy.val);
            dummy=dummy.next;
        }
        return out;
    }
}

class ListNode{
    int val;
    ListNode next;
    public ListNode(){

    }

    public ListNode(int val){
this.val=val;
    }

    public ListNode(int val,ListNode next){
        this(val);
        this.next=next;
    }
}