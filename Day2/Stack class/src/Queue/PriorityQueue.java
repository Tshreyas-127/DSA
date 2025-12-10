package Queue;

public class PriorityQueue {
	
	//used in RTOS for preemtive based interrupt handling
	int front ,rear, MaxSize, queue[];
	void create_Queue(int size)
	{
	MaxSize=size;
	rear = -1;//init as queue starts from 0th index(Array)
	front = 0;
	queue=new int[MaxSize];	
	}
	
	
	//enqueue: entry on queue; In this rear+1 and then new entry taken
	void enqueue(int data)
	{
		queue[++rear]=data ;

		
	}
	
	
	
	//is_full:
	// if rear is at last location return true(full) else false
	boolean is_full()
	{
//	if(rear == MaxSize-1)
//	return true;
//
//	else
//
//	return false;
	return(rear == MaxSize-1);
	}
	
	
	
	//dequeue: 
	//remove and returns element from front
	//in this front+1 on every dequeue
	int dequeue()
	{
	
	return(queue[front++]);
	}
	
	
	//is_empty
	boolean is_empty()
	{
//	if(front>rear)
//	return true;
//	else
//
//	return false;
	return(front>rear);
	}
	
	
	
	
	void print_queue()// print 
	{
		for(int i=front;i<=rear ;i++)
			System.out.println(queue[i]+",");
	}	

}
