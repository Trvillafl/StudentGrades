import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/*
 *Names: Trevor Villaflor, Tyler Coleman
* netID: tvillafl, tcolem6
* G#: 01437897, 01429985
* Lecture section: 001, 001
* Lab section: 201, 201
 */
public class StudentGrades{
	private double participation;
	private double midterm;
	private double finalExam;
	private Collection<Double> labs;
	private Collection<Double> exercises;
	private Collection<Double> projects;
	private List<Double> readings;
	private double participationWeight;
	private double readingsWeight;
	private double labsWeight;
	private double exercisesWeight;
	private double projectsWeight;
	private double midtermWeight;
	private double finalExamWeight;
	
	private String studentName;
	private String gNumber;
	
	public StudentGrades(String name, String gNumber, double[] weights) {
		setStudentName(name);
		setGNumber(gNumber);
		setWeights(weights);
		labs = new ArrayList<Double>();
		exercises = new ArrayList<Double>();
		projects = new ArrayList<Double>();
		readings = new ArrayList<Double>();
	}
	
	//getters and setters
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public String getGNumber() {
		return gNumber;
	}
	public void setGNumber(String gNumber) {
		this.gNumber = gNumber;
	}
	public double getParticipation() {
		return participation;
	}
	public void setParticipation(double participation) {
		this.participation = participation;
	}
	public double getMidterm() {
		return midterm;
	}
	public void setMidterm(double midterm) {
		this.midterm = midterm;
	}
	public double getFinalExam() {
		return finalExam;
	}
	public void setFinalExam(double finalExam) {
		this.finalExam = finalExam;
	}
	//adders
	public void addReading(double d) {
		readings.add(d);
	}
	public void addLab(double d) {
		labs.add(d);
	}
	public void addExercise(double d) {
		exercises.add(d);
	}
	public void addProject(double d) {
		projects.add(d);
	}
	//Rest of Methods
	public void setWeights(double[] weights) {
		participationWeight = weights[0];
		readingsWeight = weights[1];
		labsWeight = weights[2];
		exercisesWeight = weights[3];
		projectsWeight = weights[4];
		midtermWeight = weights[5];
		finalExamWeight = weights[6];
	}
	public double unweightedReadingsScore() {
		if(readings.size()<16) {
			return 100.00;
		}
		else {
			double total = 0.0;
			readings.sort(null);
			for(int x=15; x<readings.size(); x++) {
				total = total + readings.get(x);
			}
			total = (total/(readings.size()-15));
			return total;
		}
		
	}
	
	//@TODO
	public double unweightedLabsScore() {
		if(labs.isEmpty()) {
			return 100.00;
		}
		else {
			double total = 0.0;
			for(Double val : labs) {
				total = total+val;
			}
			total = total/labs.size();
			return total;
		}
		
	}
	public double unweightedExercisesScore() {
		if(exercises.isEmpty()) {
			return 100.00;
		}
		else {
			double total = 0.0;
			for(Double val : exercises) {
				total = total+val;
			}
			total = total/exercises.size();
			return total;
		}
	}
	public double unweightedProjectsScore() {
		if(projects.isEmpty()) {
			return 100.00;
		}
		else {
			double total = 0.0;
			for(Double val : projects) {
				total += val;
			}
			total = total/projects.size();
			return total;
		}
	}
	public boolean finalReplacesMidterm() {
		if(finalExam>midterm) {
			return true;
		}
		else {
			return false;
		}
	}
	public boolean finalIsPassing() {
		if(finalExam>=60.0) {
			return true;
		}
		else {
			return false;
		}
	}
	public double totalScore() {
		double total = participation * participationWeight;
		total+=unweightedReadingsScore() * readingsWeight;
		total+=unweightedLabsScore() * labsWeight;
        total+=unweightedExercisesScore() * exercisesWeight;
        total+=unweightedProjectsScore() * projectsWeight;
        if(finalReplacesMidterm()) {
        	midterm = finalExam;
        }
        total+=midtermWeight*midterm;
        total+=finalExamWeight*finalExam;
        
        return total;
	}
	public String letterGrade() {
		double score = totalScore();
		if(!finalIsPassing()) {
			return "F";
		}
		else if(score>=98) {
			return "A+";
		}
		else if(score>=92) {
			return "A";
		}
		else if(score>=90) {
			return "A-";
		}
		else if(score>=88) {
			return "B+";
		}
		else if(score>=82) {
			return "B";
		}
		else if(score>=80) {
			return "B-";
		}
		else if(score>=78) {
			return "C+";
		}
		else if(score>=72) {
			return "C";
		}
		else if(score>=70) {
			return "C-";
		}
		else if(score>=60) {
			return "D";
		}
		else {
			return "F";
		}
	}

	public String toString(){
		String rv = "Name: "+getStudentName()+"\n";
		rv += "G#: "+getGNumber()+"\n";
		rv += "Participation: "+getParticipation()+"\n";
		rv += "Readings: "+unweightedReadingsScore()+", "+readings+"\n";
		rv += "Labs: "+unweightedLabsScore()+", "+labs+"\n";
		rv += "Exercises: "+unweightedExercisesScore()+", "+exercises+"\n";
		rv += "Projects: "+unweightedProjectsScore()+", "+projects+"\n";
		rv += "Midterm: "+getMidterm()+"\n";
		rv += "Final Exam: "+getFinalExam()+"\n";
		rv += totalScore()+", "+letterGrade()+"\n";
		return rv;
	}
}
