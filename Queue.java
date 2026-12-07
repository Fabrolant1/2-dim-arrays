public class Queue<ContentType> {
    
    private class QueueNode{ //innere Klasse
        private ContentType content;
        private QueueNode nextNode;

        private QueueNode(ContentType pContent){
            content = pContent;
            nextNode = null;
        }
        public void setNext(QueueNode pNext){
            nextNode=pNext;
        }
        public QueueNode getNext(){
            return nextNode;
        }
        public ContentType getContent(){
            return content;
        }
    }

    private QueueNode head;
    private QueueNode tail;
    private int counter = 0;
    public Queue(){
        head = null;
    }
    public boolean isEmpty(){
        return (head==null);
    }
    public void enqueue(ContentType pContent){
        if (pContent != null){
            counter++;
            QueueNode node = new QueueNode(pContent);
            node.setNext(tail);
            tail=node;
            if (this.isEmpty()){
                head=node;   
            }
        }
    }
    public ContentType front(){
        if (!this.isEmpty()){
            return head.getContent();
        }else{
            return null ;
        }
    }
    public void dequeue(){
        if (!this.isEmpty()){
            counter--;
            head = head.getNext();
            if (this.isEmpty()){
                tail = null;
            }
        }
    }
    public int length(){
        return counter;
    }

}