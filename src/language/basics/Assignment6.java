package language.basics;

public class Assignment6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String[] studentName = new String[3];
		int[] stuMarks = new int[3];
		
		//Student Names 
		
		studentName[0]="Suresh";
		studentName[1]="Mahesh";
		studentName[2]="Naresh";
		
		stuMarks[0]=60;
		stuMarks[1]=50;
		stuMarks[2]=70;
		
		
		System.out.println("Original mark obtained by  "+studentName[0]+" is " +stuMarks[0]);
		System.out.println("Original mark obtained by"+studentName[1]+" is " +stuMarks[1]);
		System.out.println("Original mark obtained by "+studentName[2]+" is " +stuMarks[2]);
	
	/*	
		//Storing the values in the same array	
		stuMarks[0]+=10;
		stuMarks[1]+=10;
		stuMarks[2]+=10;
		
		System.out.println();
		System.out.println("After adding Grace marks of 10 in existing array, new marks of "+studentName[0]+" is " +stuMarks[0]);
		System.out.println("After adding Grace marks of 10 in existing array, new marks of "+studentName[1]+" is " +stuMarks[1]);
		System.out.println("After adding Grace marks of 10 in existing array, new marks of "+studentName[2]+" is " +stuMarks[2]);

	*/
		//Storing the values in new array
		int[] newStuMarks = new int[3];
		
		newStuMarks[0]=stuMarks[0]+10;
		newStuMarks[1]=stuMarks[1]+10;
		newStuMarks[2]=stuMarks[2]+10;
		
				
		System.out.println();
		System.out.println("After adding Grace marks of 10 in new array, new marks of "+studentName[0]+" is " +newStuMarks[0]);
		System.out.println("After adding Grace marks of 10 in new array, new marks of "+studentName[1]+" is " +newStuMarks[1]);
		System.out.println("After adding Grace marks of 10 in new array, new marks of "+studentName[2]+" is " +newStuMarks[2]);
		
		
		int avgMark; 
		avgMark = (newStuMarks[0]+newStuMarks[1]+newStuMarks[2])/3;
		System.out.println();
		System.out.println("Average mark obtained by all students is " +avgMark);
		
		
		
		
		
		
		
	}

}
