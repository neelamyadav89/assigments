package assignments;

public class Assigment2_ArrayInJava {

	public static void main(String[] args) {
		// Create a 3D array to represent the following data:
		int semesters = 5;   // Sem 0 to Sem 4
        int subjects = 6;    // Subject 1 to Subject 6
        int marks = 2;     // 0: Subject Name, 1: Marks/Status

	String[][][] Result = new String[semesters][subjects][marks];
		//Assigning values to the 3D array
		
		//Semester 1
		Result [0][0][0] = "Mathematics I";
		Result [0][1][0] = "Physics";
		Result [0][2][0] = "Chemistry";
		Result [0][3][0] = "Computer";
		Result [0][4][0] = "Engineering Drawing";
		Result [0][5][0] = "Basic Electrical Eng.";
		
		//Semester 1
		
		Result [0][0][1] = "Pass(78)";
		Result [0][1][1] = "Pass(85)";
		Result [0][2][1] = "Fail(21)";
		Result [0][3][1] = "Pass(74)";
		Result [0][4][1] = "Pass(88)";
		Result [0][5][1] = "Pass(79)";
		
		// Semester 2
        Result[1][0][0] = "Mathematics II";
        Result[1][1][0] = "Mechanics"; 
        Result[1][2][0] = "Environmental Sci.";
        Result[1][3][0] = "Basic Electronics";
        Result[1][4][0] = "Engineering Physics";
        Result[1][5][0] = "Engineering Graphics";
        
        //Semester 2
        
        Result[1][0][0] = "Pass(82)";
        Result[1][1][1] = "Pass(77)"; 
        Result[1][2][1] = "Pass(93)";
        Result[1][3][1] = "Fail(19)";
        Result[1][4][1] = "Fail(24)";
        Result[1][5][1] = "Pass(90)";
        
     // Semester 3
        Result[2][0][0] = "Data Structures";
        Result[2][1][0] = "Discrete Mathematics"; 
        Result[2][2][0] = "Digital Electronics";
        Result[2][3][0] = "Operating Systems";
        Result[2][4][0] = "Signals and Systems";
        Result[2][5][0] = "Object-Oriented Prog. ";
        
        //Semester 3
        
        Result[2][0][0] = "Pass(88)";
        Result[2][1][1] = "Pass(81)"; 
        Result[2][2][1] = "Pass(76)";
        Result[2][3][1] = "Fail(32)";
        Result[2][4][1] = "Pass(85)";
        Result[2][5][1] = "Pass(78)";
        
        //Semester 4
        Result[3][0][0] = "Algorithms";
        Result[3][1][0] = "Computer Network"; 
        Result[3][2][0] = "Database Systems";
        Result[3][3][0] = "Microprocessors";
        Result[3][4][0] = "Communication Eng.";
        Result[3][5][0] = "Software Engineering.";
        
        //Semester 4
        
        Result[3][0][0] = "Pass(91)";
        Result[3][1][1] = "Pass(73)"; 
        Result[3][2][1] = "Fail(19)";
        Result[3][3][1] = "Fail(80)";
        Result[3][4][1] = "Pass(76)";
        Result[3][5][1] = "Pass(87)";
        
        
        //Semester 5
        
        Result[4][0][0] = "Probability & Stats";
        Result[4][1][0] = "Machine Learning"; 
        Result[4][2][0] = "Compiler Design";
        Result[4][3][0] = "Theory of Computation";
        Result[4][4][0] = "Embedded Systems";
        Result[4][5][0] = "Computer Graphics";
        
        //Semester 5
        
        Result[4][0][0] = "Pass(86)";
        Result[4][1][1] = "Pass(88)"; 
        Result[4][2][1] = "Pass(84)";
        Result[4][3][1] = "Pass(95)";
        Result[4][4][1] = "Pass(73)";
        Result[4][5][1] = "Pass(90)";
        
        System.out.println("Semester 2, Subject 4 Name: " + Result[1][3][0]);
        System.out.println("Semester 2, Subject 5 Name: " + Result[1][4][0]);
        System.out.println("Semester 4, Subject 3 Status/Marks: " + Result[3][2][1]);
        System.out.println("Semester 4, Subject 6 Status/Marks: " + Result[3][5][1]);
        
        
        
        
		
		
		


	}

}
