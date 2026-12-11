package Codeforces.JazzhuundKinder;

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
    public Queue(Queue<ContentType> pQueue){
        head = null;
        tail = null;
        QueueNode node = pQueue.head;
        while (node != null) {
            enqueue(node.getContent());
            node = node.getNext();
        }
    }
    public boolean isEmpty(){
        return (head==null);
    }
    public void enqueue(ContentType pContent){
        if (pContent != null){
            QueueNode node = new QueueNode(pContent);
            if (this.isEmpty()){
                head = node;
                tail = node;
            } else {
                tail.setNext(node);
                tail = node;
            }
            counter++;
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